// vars/greetStep.groovy
def call(body) {
    // 1. 空 Map，用来接收闭包里的配置
    def config = [:]

    // 2. 关键三行：让闭包里的赋值落到 config 上
    body.resolveStrategy = Closure.DELEGATE_FIRST
    body.delegate = config

    // 3. 执行闭包 —— 此时 config 被填充
    body()

    // 4. 给配置项设默认值（DSL 常见做法）
    def name    = config.name    ?: "World"
    def times   = config.times   ?: 1
    def loud    = config.loud    ?: false

    // 5. 打印出 config 内容，方便你直观看到"捕获"结果
    echo "DEBUG: captured config = ${config}"

    // 6. 真正干活
    for (int i = 0; i < times; i++) {
        def msg = "Hello, ${name}!"
        if (loud) {
            msg = msg.toUpperCase()
        }
        echo msg
    }
}
