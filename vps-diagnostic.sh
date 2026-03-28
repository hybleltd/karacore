#!/bin/bash
# CS 1.6 + Pterodactyl VPS Diagnostic Script
# Run as root: sudo bash vps-diagnostic.sh

set -e

echo "============================================="
echo "  CS 1.6 + Pterodactyl Diagnostic Tool"
echo "============================================="
echo ""

# Colors
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m'

section() { echo -e "\n${YELLOW}=== $1 ===${NC}\n"; }

# 1. System Info
section "1. SYSTEM INFO"
echo "Hostname: $(hostname)"
echo "OS: $(cat /etc/os-release | grep PRETTY_NAME | cut -d'"' -f2)"
echo "Kernel: $(uname -r)"
echo "CPU Cores: $(nproc)"
echo "RAM: $(free -h | awk '/Mem:/ {print $2}')"
echo "Uptime: $(uptime -p)"

# 2. Network Interfaces & IPs
section "2. NETWORK INTERFACES & IPs"
ip -4 addr show | grep -E 'inet |^[0-9]'
echo ""
echo "Default route:"
ip route show default

# 3. OVH Failover IPs check
section "3. FAILOVER IP CONFIGURATION"
echo "All configured IPs:"
ip -4 addr show | grep inet | awk '{print $2}' | sort
echo ""
echo "ARP entries:"
arp -a 2>/dev/null || ip neigh show
echo ""
echo "Network config files:"
ls -la /etc/netplan/ 2>/dev/null || echo "No netplan"
ls -la /etc/network/interfaces.d/ 2>/dev/null || echo "No interfaces.d"
cat /etc/netplan/*.yaml 2>/dev/null || true
cat /etc/network/interfaces 2>/dev/null || true

# 4. Docker Status
section "4. DOCKER STATUS"
docker --version 2>/dev/null || echo "Docker NOT installed!"
docker info 2>/dev/null | grep -E 'Server Version|Storage Driver|Network|Running|Paused|Stopped'
echo ""
echo "Docker networks:"
docker network ls
echo ""
echo "Docker network inspect bridge:"
docker network inspect bridge 2>/dev/null | python3 -m json.tool 2>/dev/null || docker network inspect bridge 2>/dev/null

# 5. Pterodactyl Wings Config
section "5. PTERODACTYL WINGS CONFIG"
if [ -f /etc/pterodactyl/config.yml ]; then
    echo "Wings config found:"
    cat /etc/pterodactyl/config.yml
else
    echo "Wings config NOT found at /etc/pterodactyl/config.yml"
    find / -name "config.yml" -path "*/pterodactyl/*" 2>/dev/null
fi

# 6. Running Containers
section "6. RUNNING CONTAINERS"
docker ps --format "table {{.ID}}\t{{.Names}}\t{{.Status}}\t{{.Ports}}\t{{.Networks}}" 2>/dev/null
echo ""
echo "Container details (network mode, IP bindings):"
for container in $(docker ps -q 2>/dev/null); do
    name=$(docker inspect --format '{{.Name}}' "$container")
    network_mode=$(docker inspect --format '{{.HostConfig.NetworkMode}}' "$container")
    ports=$(docker inspect --format '{{range $p, $conf := .HostConfig.PortBindings}}{{$p}} -> {{range $conf}}{{.HostIp}}:{{.HostPort}}{{end}} | {{end}}' "$container")
    echo -e "  ${GREEN}$name${NC}: network_mode=$network_mode, ports=$ports"
done

# 7. Port Bindings Check
section "7. PORT 27015 BINDINGS"
echo "All processes on port 27015:"
ss -tulnp | grep 27015 || netstat -tulnp | grep 27015
echo ""
echo "All UDP listeners:"
ss -ulnp | head -30

# 8. Docker Network Mode Analysis
section "8. DOCKER NETWORK MODE ANALYSIS"
echo "Checking if containers use bridge or host mode..."
for container in $(docker ps -q 2>/dev/null); do
    name=$(docker inspect --format '{{.Name}}' "$container")
    network_mode=$(docker inspect --format '{{.HostConfig.NetworkMode}}' "$container")
    if [ "$network_mode" = "bridge" ] || [ "$network_mode" = "default" ]; then
        echo -e "  ${RED}WARNING${NC}: $name uses BRIDGE mode - this can cause timeout issues!"
    elif [ "$network_mode" = "host" ]; then
        echo -e "  ${GREEN}OK${NC}: $name uses HOST mode"
    else
        echo -e "  ${YELLOW}INFO${NC}: $name uses $network_mode mode"
    fi
done

# 9. iptables / NAT rules
section "9. IPTABLES NAT RULES (Docker)"
iptables -t nat -L -n -v 2>/dev/null | head -50
echo ""
echo "FORWARD chain:"
iptables -L FORWARD -n -v 2>/dev/null | head -30

# 10. Kernel Network Parameters
section "10. KERNEL NETWORK PARAMETERS"
echo "net.core.somaxconn = $(sysctl -n net.core.somaxconn)"
echo "net.core.netdev_max_backlog = $(sysctl -n net.core.netdev_max_backlog)"
echo "net.ipv4.ip_forward = $(sysctl -n net.ipv4.ip_forward)"
echo "net.ipv4.conf.all.rp_filter = $(sysctl -n net.ipv4.conf.all.rp_filter)"
echo "net.netfilter.nf_conntrack_max = $(sysctl -n net.netfilter.nf_conntrack_max 2>/dev/null || echo 'N/A')"
echo "net.netfilter.nf_conntrack_count = $(cat /proc/sys/net/netfilter/nf_conntrack_count 2>/dev/null || echo 'N/A')"
echo "net.netfilter.nf_conntrack_udp_timeout = $(sysctl -n net.netfilter.nf_conntrack_udp_timeout 2>/dev/null || echo 'N/A')"
echo "net.netfilter.nf_conntrack_udp_timeout_stream = $(sysctl -n net.netfilter.nf_conntrack_udp_timeout_stream 2>/dev/null || echo 'N/A')"

# 11. conntrack table usage
section "11. CONNTRACK TABLE USAGE"
if command -v conntrack &>/dev/null; then
    echo "Current connections: $(conntrack -C)"
    echo "Max connections: $(sysctl -n net.netfilter.nf_conntrack_max 2>/dev/null)"
    echo ""
    echo "UDP connections on port 27015:"
    conntrack -L -p udp --dport 27015 2>/dev/null | wc -l
else
    echo "conntrack tool not installed. Install with: apt install conntrack"
    echo "Current count from proc:"
    cat /proc/sys/net/netfilter/nf_conntrack_count 2>/dev/null
    echo "Max:"
    cat /proc/sys/net/netfilter/nf_conntrack_max 2>/dev/null
fi

# 12. Pterodactyl Panel Check
section "12. PTERODACTYL SERVICES"
systemctl status wings 2>/dev/null | head -15 || echo "Wings service not found"
echo ""
systemctl status panel 2>/dev/null | head -10 || echo "Panel service not found via systemctl"
echo ""
echo "Pterodactyl panel (nginx/apache):"
systemctl status nginx 2>/dev/null | head -5 || echo "nginx not running"
systemctl status apache2 2>/dev/null | head -5 || echo "apache2 not running"

# 13. Docker daemon config
section "13. DOCKER DAEMON CONFIG"
cat /etc/docker/daemon.json 2>/dev/null || echo "No daemon.json found"

# 14. Resource Usage
section "14. RESOURCE USAGE"
echo "CPU Load: $(cat /proc/loadavg)"
echo ""
echo "Memory:"
free -h
echo ""
echo "Disk:"
df -h /
echo ""
echo "Top processes by CPU:"
ps aux --sort=-%cpu | head -10

# 15. Wings Egg/Server configs
section "15. SERVER CONFIGURATIONS"
echo "Checking Pterodactyl server data..."
WINGS_DATA="/var/lib/pterodactyl"
if [ -d "$WINGS_DATA" ]; then
    echo "Wings data directory exists: $WINGS_DATA"
    ls -la "$WINGS_DATA/volumes/" 2>/dev/null | head -20
    echo ""
    echo "Server startup configs:"
    for dir in "$WINGS_DATA/volumes/"*/; do
        if [ -d "$dir" ]; then
            server_id=$(basename "$dir")
            echo -e "\n${GREEN}Server: $server_id${NC}"
            # Check for CS 1.6 configs
            cat "$dir/server.cfg" 2>/dev/null | grep -E 'hostname|maxplayers|sv_lan|ip' | head -10 || true
            # Check startup command
            find "$dir" -name "*.cfg" -exec grep -l "27015\|hostport\|ip" {} \; 2>/dev/null | head -5
        fi
    done
else
    echo "Wings data not found at $WINGS_DATA"
    find / -path "*/pterodactyl/volumes" -type d 2>/dev/null
fi

echo ""
section "DIAGNOSTIC COMPLETE"
echo "Save this output and share it for analysis."
echo ""
echo "============================================="
echo "  PRELIMINARY RECOMMENDATIONS"
echo "============================================="
echo ""
echo "Common fixes for CS 1.6 timeout on restart:"
echo ""
echo "1. Switch Docker network mode to 'host' in Wings config:"
echo "   Edit /etc/pterodactyl/config.yml"
echo "   Set: network_mode: host (under docker section)"
echo ""
echo "2. If using bridge mode, check conntrack table overflow:"
echo "   sysctl -w net.netfilter.nf_conntrack_max=524288"
echo ""
echo "3. For OVH failover IPs, ensure proper MAC binding"
echo ""
echo "4. Check if Docker restarts the entire bridge network"
echo "   when a single container restarts"
echo ""
