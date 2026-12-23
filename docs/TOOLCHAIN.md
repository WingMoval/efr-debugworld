# 工具链

采用 GTNH Convention 2.0.26，设置插件为 gtnhsettingsconvention 2.0.26，RetroFuturaGradle 2.0.2。Gradle Wrapper 为 9.4.0，构建使用 Zulu 25.0.5.1，游戏使用 Azul Java 8（1.8.0_514）。MCP 使用 stable 12，Forge 为 10.13.4.1614。

从 EFR 只读核对 settings.gradle、build.gradle、gradle.properties、Wrapper、仓库配置及 QA 任务。仅保留通用构建约定。禁用自动更新、Git 版本推导、Mixin、影子依赖及发布配置。测试使用 JUnit 4.13.2，Checkstyle 使用本项目配置。版本固定为 0.1.0-dev。

本机存在 `~/.gradle/dev02-maven-mirror` 时优先使用已有镜像。Forge universal 的无 POM 构件通过本地 Ivy 仓库解析。不存在镜像时使用工具链默认仓库。镜像只用于构建依赖。

任务列表通过 `tasks --all` 确认。开发运行使用 runClient、runServer，发布 JAR 使用 reobfJar。runObfClient 使用 Forge 的混淆运行环境。本机运行目录为 run/client，需将 reobfJar 生成的 JAR 复制到该目录的 mods 子目录，测试后移走副本。运行前确保没有其他游戏模组。

相较 EFR，未引入 EFR 的业务依赖、Mixin、Coremod、资源、发布任务及 QA 集成。运行目录和构建产物均由 Git 忽略。