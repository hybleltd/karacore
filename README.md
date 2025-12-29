<div align="center">

# KaraCore

**High-Performance Multi-Threaded Minecraft Server**

[![Build](https://img.shields.io/github/actions/workflow/status/hybleltd/karacore/build.yml?branch=main)](https://github.com/hybleltd/karacore/actions)
[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.11-brightgreen)](https://www.minecraft.net/)
[![Discord](https://img.shields.io/discord/YOUR_DISCORD_ID?label=Discord&logo=discord)](https://discord.gg/hyble)
[![License](https://img.shields.io/badge/License-Custom-blue)](LICENSE)

*Powered by Hyble*

[Features](#features) • [Performance](#performance) • [Modes](#server-modes) • [Building](#building) • [License](#license)

</div>

---

## About

**KaraCore** is a high-performance Minecraft server fork developed by **Hyble**, designed for large-scale networks with **500+ concurrent players**. Built on regionized multi-threading technology, KaraCore delivers exceptional performance by utilizing all available CPU cores.

KaraCore combines cutting-edge optimizations including SIMD operations, asynchronous mob spawning, distance-based AI throttling, and native chunk serialization to provide the smoothest gameplay experience possible.

### Key Highlights

- **Multi-Core Scaling** - Utilize all CPU cores (tested up to 32 threads)
- **500+ Players** - Designed for large-scale networks
- **Skyblock Optimized** - Island isolation with parallel processing
- **Bedrock Support** - Optimized for Geyser/Floodgate

---

## Features

### Performance
- Multi-threaded regionized server architecture
- SIMD optimizations for 8x faster map rendering
- Asynchronous mob spawning (+15% performance gain)
- DAB System (Distance-based AI throttling)
- Native chunk serialization (+50% I/O speed)

### Server Modes
- **Skyblock** - Island isolation, 16 parallel region threads
- **Hub** - Lobby optimization, packet reduction, smooth experience

### Developer Features
- Region-aware scheduler APIs
- Extensive configuration options
- Built-in performance profiler
- Folia-compatible plugin support

### Hyble Features
- Advanced MOTD system with multi-language support
- Built-in security layer
- Performance metrics and monitoring
- Anti-cheat integration

---

## Server Modes

### Skyblock Mode
Optimized for skyblock servers with isolated islands.

```yaml
Mode: SKYBLOCK
Players: 500+
Region Threads: 16 (parallel island processing)
Features: Island isolation, aggressive chunk preloading
Config: configs/skyblock.yml
```

### Hub Mode
Optimized for lobby/hub servers with clustered players.

```yaml
Mode: HUB
Players: 200+
Region Threads: 4 (clustered optimization)
Features: Packet reduction, entity optimization
Config: configs/hub.yml
```

---

## Performance Benchmarks

| Scenario | Standard Server | KaraCore | Improvement |
|----------|-----------------|----------|-------------|
| 500 Players (Skyblock) | 12 TPS | 20 TPS | **+67%** |
| MSPT (500 players) | 80ms | 12ms | **-85%** |
| Chunk Loading (1000 chunks) | 45s | 15s | **3x faster** |
| Map Rendering | Baseline | 8x faster | **SIMD** |
| CPU Utilization | 20% | 85% | **4x better** |

*Tested on: AMD Ryzen 9 5950X (16c/32t), 128GB RAM*

---

## Requirements

- **Java:** 21 or higher
- **RAM:** Minimum 8GB, recommended 16GB+
- **CPU:** Multi-core processor (8+ cores recommended)
- **OS:** Linux (recommended), Windows, macOS

---

## Building

### Prerequisites
- Java 21 JDK
- Git
- Gradle (wrapper included)

### Quick Start

```bash
git clone git@github.com:hybleltd/karacore.git
cd karacore
./gradlew applyPatches
./gradlew createMojmapBundlerJar
```

The output JAR will be in `build/libs/`.

### Building Native Modules

```bash
cd karacore-native
mkdir build && cd build
cmake ..
make
```

See [BUILDING.md](docs/BUILDING.md) for detailed instructions.

---

## Configuration

### Main Configuration
```yaml
# karacore.yml
server-mode: SKYBLOCK  # or HUB

core:
  multi-threading:
    enabled: true
    region-thread-count: auto

  optimizations:
    simd: true
    async-mob-spawning: true
    dab-system: true
    native-chunks: true
```

### Mode-Specific Configs
- `configs/skyblock.yml` - Skyblock mode settings
- `configs/hub.yml` - Hub mode settings

See [docs/CONFIGURATION.md](docs/CONFIGURATION.md) for full reference.

---

## Commands

| Command | Permission | Description |
|---------|------------|-------------|
| `/karacore` | karacore.info | Show version info |
| `/karacore perf` | karacore.admin | Performance dashboard |
| `/karacore credits` | - | Show credits |
| `/karacore reload` | karacore.admin | Reload configuration |

---

## Documentation

- [Building Guide](docs/BUILDING.md)
- [Configuration Reference](docs/CONFIGURATION.md)
- [Skyblock Mode Guide](docs/SKYBLOCK.md)
- [Hub Mode Guide](docs/HUB.md)
- [Performance Tuning](docs/PERFORMANCE.md)
- [Plugin Development](docs/PLUGINS.md)

---

## License

KaraCore is dual-licensed:

- **Non-Commercial (AGPL-3.0):** Free for educational and personal use with restrictions
- **Commercial License:** Required for revenue-generating servers, networks, and 100+ players

See [LICENSE](LICENSE) for full terms.

**Commercial licensing:** license@hyble.net

---

## Community

- **Discord:** [discord.gg/hyble](https://discord.gg/hyble)
- **Website:** [hyble.net](https://hyble.net)
- **Issues:** [GitHub Issues](https://github.com/hybleltd/karacore/issues)

---

## Contributing

We welcome contributions! Please read our [Contributing Guidelines](CONTRIBUTING.md) before submitting pull requests.

All contributors must sign our [Contributor License Agreement](CLA.md).

---

## Credits

**Developer:** Hyble Ltd.

Special thanks to the open-source Minecraft server community.

---

<div align="center">

**Powered by [Hyble](https://hyble.net)**

*High-Performance Minecraft Infrastructure*

</div>
