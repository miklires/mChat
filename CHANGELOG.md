# Changelog

## 1.0.2 - 2026-12-18

- Build against the stable Paper 26.3 API.
- Resolve mention sounds through the registry while retaining legacy Bukkit sound names.

## 1.0.1 - 2026-10-10

- Added Minecraft 26.3 compatibility and verified the clean build and automated test suite against Paper API 26.3.

## 1.0.0 - 2026-08-21

### Added

- Configuration-driven local, global, and staff channels.
- Private messages, replies, mentions, interactive tags, ignore lists, and social spy.
- Caps, flood, advertising, Zalgo, duplicate, cooldown, and custom regex filters.
- Paper Commands API registration and bounded inventory snapshots.
- LuckPerms prefixes, optional PlaceholderAPI support, and bStats telemetry.

### Changed

- Migrated the project to `io.github.miklires.mchat`, Java 25, and Paper 26.2.
- Reworked local recipient lookup to avoid scanning Bukkit's online-player collection per message.
