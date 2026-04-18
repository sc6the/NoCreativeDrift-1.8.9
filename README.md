# NoCreativeDrift 1.8.9

Forge 1.8.9 port of [DarkPred/NoCreativeDrift](https://github.com/DarkPred/NoCreativeDrift).

Removes momentum/drift during creative flight. When you stop pressing movement keys, horizontal motion stops instantly. Optional vertical cancel on jump/sneak release.

## Build

```
JAVA_HOME=<path to Zulu 8> ./gradlew build
```

Output: `build/libs/NoCreativeDrift-1.8.9-1.0.jar`

## Config

`config/nocreativedrift.cfg`:
- `disableVerticalDrift` (default true) — kill Y motion on jump/sneak release
- `disableNonCreativeDrift` (default true) — also apply during non-creative flight

## License

GPL-3.0 (matches upstream).
