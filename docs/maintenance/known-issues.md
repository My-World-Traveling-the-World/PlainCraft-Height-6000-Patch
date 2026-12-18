# 已知问题与警告

## 1. 实验性状态与存档不可逆性

- **仅限新世界**：本补丁修改了 `BlockPos.asLong()` 的位宽编码。旧存档中已保存的方块位置长整型（以及使用原版 26/26/12 位布局打包的数据）会解码为错误坐标。
- **必须双端同装且不可中途卸载**：服务端与所有客户端必须同时安装本补丁。在已创建的 6000 高度存档中卸载本补丁会导致地形加载越界或存档损坏。
- **硬编码位运算模组不兼容**：若第三方模组未通过 `BlockPos.of()` / `BlockPos.asLong()` 或 `BlockPos.PACKED_*` 常量、而是手写 `>> 38` / `& 0xFFF` 等原版魔数，将会在高海拔区域出现坐标错位。

## 2. 客户端 `TectonicConfigScreenBuilderMixin` 为强注入

- `src/main/resources/plaincraft-height-6000.mixins.json` 中设置了 `"required": true` 与 `"defaultRequire": 1`，且 `TectonicConfigScreenBuilderMixin` 标注了 `require = 1` 注入 `dev.worldgen.tectonic.client.ConfigScreenBuilder#addButtons`。
- 虽然 `fabric.mod.json` 仅将 `tectonic` 列在 `suggests` 而非 `depends`，但客户端若未安装 Tectonic 3.0.26+ 或 Tectonic 修改了 `ConfigScreenBuilder.addButtons` 中的常量 `2032`，客户端将无法通过 Mixin 校验。

## 3. 禁止使用 `plaincraft-worldgen-config-menu` 保存 Tectonic 配置

- `plaincraft-worldgen-config-menu` 的「提高世界高度」开关在保存时会把 `tectonic.json` 的 `max_y` 覆盖为 `640` 或 `320`。启用本补丁时请手动维护 `config/tectonic.json`。
