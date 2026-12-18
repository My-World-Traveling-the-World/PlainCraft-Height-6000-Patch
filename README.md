<div align="center">

# 🏔️ 云游四海 · 6000 格世界高度实验性补丁

### PlainCraft Height 6000 Patch

修改原版 `BlockPos` 长整型位宽布局至 `25/25/14`，并将 Tectonic `max_y` 上限提升至 `6000` 的实验性 Minecraft `1.21.1` 补丁。

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-62B47A?style=flat-square)
![Fabric Loader](https://img.shields.io/badge/Fabric_Loader-%3E%3D0.16.0-DBD0B4?style=flat-square)
![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square)
![Mod ID](https://img.shields.io/badge/Mod_ID-plaincraft__height__6000__patch-4A90E2?style=flat-square)
![Version](https://img.shields.io/badge/Version-0.1.0-7B68EE?style=flat-square)
![Status](https://img.shields.io/badge/Status-%E5%AE%9E%E9%AA%8C%E6%80%A7-E05D44?style=flat-square)
![Environment](https://img.shields.io/badge/Environment-Client_%26_Server-2EA44F?style=flat-square)
![License](https://img.shields.io/badge/License-%E6%9C%AA%E5%A3%B0%E6%98%8E-lightgrey?style=flat-square)
[![GitHub Stars](https://img.shields.io/github/stars/My-World-Traveling-the-World/PlainCraft-Height-6000-Patch?style=flat-square)](https://github.com/My-World-Traveling-the-World/PlainCraft-Height-6000-Patch/stargazers)
[![GitHub Issues](https://img.shields.io/github/issues/My-World-Traveling-the-World/PlainCraft-Height-6000-Patch?style=flat-square)](https://github.com/My-World-Traveling-the-World/PlainCraft-Height-6000-Patch/issues)

[文档中心](docs/README.md) · [配置与使用指南](docs/guide/configuration.md) · [已知问题与警告](docs/maintenance/known-issues.md)

</div>

---

> [!WARNING]
> **实验性坐标布局警告（仅限新建存档）**
> 本模组改变了原版 `BlockPos.asLong()` 的位宽格式（`26/26/12` → `25/25/14`）。**严禁直接用于已存在旧存档，且服务端与所有客户端必须成对安装；在已创建的世界中移除本补丁会导致方块坐标解析错乱或存档无法加载。**

---

## 核心功能与状态

### 🧪 实验性（核心功能）

- **`BlockPos` 位宽重分配（`BlockPosMixin`）**：将 `BlockPos.<clinit>` 中的水平打包边界常量 `30_000_000` 调整为 `16_000_000`，从而将 `PACKED_Y_LENGTH` 从 `12` 位扩展至 **`14` 位**（`X25 / Z25 / Y14` 布局）。
- **垂直维度合法范围扩展**：原版推导的维度坐标范围扩展至约 **`Y = -8176 .. 8175`**，启动时由 `Height6000Patch.onInitialize()` 强制校验 `BlockPos.PACKED_Y_LENGTH >= 14`（不满足则直接抛出 `IllegalStateException`）。
- **Tectonic `max_y` 界面滑块解限（`TectonicConfigScreenBuilderMixin`）**：将 Tectonic 配置界面 `max_y` 最大值从 `2032` 提升至 `6000`（`max_y` 为开区间上界，`6000` 对应最高可放置方块 `Y = 5999`）。

### ⚠️ 已知限制

- **水平有效打包范围缩小**：X/Z 安全打包范围由原版 ±30,000,000 缩小至约 **±16,777,216**，不支持前往原版 3000 万格世界边境。
- **第三方模组兼容性风险**：任何自行硬编码 `26/26/12` 位掩码解析 `BlockPos` 长整型（而不调用 `BlockPos` 静态字段/方法）的模组会出现坐标错位。
- **客户端 Mixin 强绑定 Tectonic 界面**：`TectonicConfigScreenBuilderMixin` 设置了 `require = 1` 且 `mixins.json` 为 `required: true`，详情见 [已知问题与警告](docs/maintenance/known-issues.md)。

---

## 环境与依赖

| 项目 | 要求 / 说明 |
| --- | --- |
| 运行端 | **服务端 & 所有客户端必须同步安装**（`environment: *`） |
| Minecraft / Loader | Minecraft `1.21.1` / Fabric Loader `>=0.16.0`（构建目标 `0.19.3`）/ Java `21` |
| 必需依赖（`depends`） | `fabricloader >=0.16.0`、`minecraft 1.21.1`、`java >=21` |
| 建议配合（`suggests`） | `tectonic >=3.0.26`（客户端需要，见已知限制） |

---

## 推荐 `tectonic.json` 配置

```json
"global_terrain": {
  "max_y": 6000,
  "min_y": -128
}
```

更多参数与联调注意事项请阅读 [配置与使用指南](docs/guide/configuration.md)。

---

## 构建与校验

```powershell
.\gradlew.bat build --offline --console=plain
python verify_build.py build/libs/plaincraft-height-6000-patch-0.1.0.jar
```

> 根目录 [plaincraft-height-6000-patch-manifest.json](plaincraft-height-6000-patch-manifest.json) 记录了实验位宽参数与构建校验基准。

---

## 许可证

遵循 `src/main/resources/fabric.mod.json` 声明：**`未声明`**。
---

## 🧩 云游四海生态

本项目属于 **[云游四海（PlainCraft）](https://github.com/My-World-Traveling-the-World)** Minecraft 1.21.1 Fabric 开源模组生态：

- 🌏 **[云游四海组织主页](https://github.com/My-World-Traveling-the-World)** — 全生态 44 个公开模组/组件索引与世界生成架构总览
- 🔌 **[PlainCraft-Worldgen-API](https://github.com/My-World-Traveling-the-World/PlainCraft-Worldgen-API)** — 公共世界生成与负载协同前置契约（`roadweaver_api`）
- 🌊 **[Streams-Reflowing](https://github.com/My-World-Traveling-the-World/Streams-Reflowing)** → 🏯 **[PlainCraft-Great-Wall](https://github.com/My-World-Traveling-the-World/PlainCraft-Great-Wall)** → 🛤️ **[Roadweaver-Remastered](https://github.com/My-World-Traveling-the-World/Roadweaver-Remastered)** — 主世界严格串行生成核心三部曲
