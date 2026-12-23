# Debug World Backport

独立的 Minecraft 1.7.10 Forge 模组，后续目标是回溯 Java 版 14w26a 引入的 Debug World。

当前仅完成工程初始化，尚未实现 Debug World 功能。使用 GTNH 现代化开发工具链，不依赖 EFR、GTNH 整合包或其他游戏模组。尚未进行第三方整合包兼容性认证。

## 开发

使用 Zulu 25 运行 Gradle 9.4.0，安装 Java 8 JDK 用于游戏运行和目标字节码编译。Windows 下运行

```powershell
.\gradlew.bat --version
.\gradlew.bat clean build reobfJar
.\gradlew.bat runClient
.\gradlew.bat runServer
```

Linux/macOS 使用 `./gradlew`。发布用重混淆 JAR 位于 `build/libs/debugworld-0.1.0-dev.jar`。首次构建需要下载开发依赖。服务端测试需遵守 Minecraft EULA。

本机已有开发镜像时构建会优先使用该镜像。发布 JAR 验证可使用 `runObfClient`，将重混淆 JAR 放入 `run/client/mods/`，并确认运行目录没有其他模组。开发运行前移走该测试副本。详见 docs/TOOLCHAIN.md。

许可证候选为 MIT，最终许可证及版权归属尚待确认。详见 docs/LICENSE_DECISION.md。项目尚未发布。