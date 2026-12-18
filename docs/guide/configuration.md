# 配置与使用指南

本模组自身不生成独立配置文件，亦不提供命令或独立按键；配置通过 `config/tectonic.json` 与 Tectonic 内置配置界面完成。

## 1. 坐标布局与推荐范围

| 参数 | 原版默认 | 补丁后 | 说明 |
| --- | --- | --- | --- |
| `BlockPos` 位分配（X / Z / Y） | `26 / 26 / 12` | `25 / 25 / 14` | `BlockPosMixin` 将水平限制常量改为 `16_000_000` |
| 垂直支持坐标范围（`DimensionType`） | `-2032 .. 2031` | 约 `-8176 .. 8175` | 启动时由 `Height6000Patch` 校验 `PACKED_Y_LENGTH >= 14` |
| 水平安全打包范围（X / Z） | 约 ±30,000,000 | 约 ±16,777,216 | 不支持前往原版 3000 万格边境 |
| Tectonic `max_y` 界面上限 | `2032` | `6000` | 最高可放置方块坐标为 `Y = 5999` |

## 2. 推荐 `config/tectonic.json` 配置

在创建新世界前，设置 `config/tectonic.json` 的 `global_terrain`（`min_y` 必须按 `16` 对齐）：

```json
{
  "global_terrain": {
    "max_y": 6000,
    "min_y": -128
  }
}
```

总垂直高度跨度为 `6128` 格（`6000 - (-128)`）。

## 3. 与 PlainCraft 其他模组的联动注意

- **与 `plaincraft-autotune` 配合**：AutoTune 默认 `performanceWorldHeight=2176`（允许范围 `384..8192`），用于计算 C2ME `chunkDataCacheSoftLimit` 与 Voxy `voxyEstimatedSectionsPerChunk`。在 6000 高度世界中使用时，建议在 `config/plaincraft-chunky-autogen.properties` 中同步调整 `performanceWorldHeight=6128` 以获得充足的块数据缓存估算。
- **与 `plaincraft-worldgen-config-menu` 配合**：切勿在 `worldgen-config-menu` 界面中保存 Tectonic 设置，否则 `global_terrain.max_y` 会被回写为 `640` 或 `320`。
