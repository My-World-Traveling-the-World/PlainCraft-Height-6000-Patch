## 变更说明

请简述本次 PR 的改动目的与坐标/Mixin 变更细节。

## 影响范围

- [ ] `BlockPosMixin` 位宽与坐标边界调整
- [ ] `TectonicConfigScreenBuilderMixin` 界面滑块适配
- [ ] 验证脚本 / 文档

## 自检清单

- [ ] 已运行 `.\gradlew.bat build --offline` 与 `python verify_build.py build/libs/<jar>`
- [ ] 已确认 `Height6000Patch` 启动日志中 `PACKED_Y_LENGTH >= 14` 校验通过
- [ ] 若修改位宽或 `max_y` 范围，已同步更新 `plaincraft-height-6000-patch-manifest.json` 与文档警告
- [ ] 未提交任何 `build/` 或个人本地路径
