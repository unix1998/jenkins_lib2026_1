def call() {
  Map pipelineCfg = readYaml(file: "${WORKSPACE}/deploy.yaml")
  return pipelineCfg
//test yacc
}
