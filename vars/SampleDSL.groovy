// vars/sampleDSL.groovy
def call(body) {
    def config = [:]
    body.resolveStrategy = Closure.DELEGATE_FIRST
    body.delegate = config
    body()

    node {
      stage ('input when need ') {
    def userInput = input(
     id: 'userInput', message: 'Let\'s promote?', parameters: [
    [$class: 'TextParameterDefinition', defaultValue: 'uat', description: 'Environment', name: 'env'],
    [$class: 'TextParameterDefinition', defaultValue: 'uat1', description: 'Target', name: 'target']
    ])
    echo ("Env: "+userInput['env'])
    env.Env_name1 = userInput['env']
    echo ("Target: "+userInput['target'])
    echo env.Env_name1
        
    }
      
     stage ('hardware info'){
        echo " step1 "
        echo " step1 "
       //  echo ("Env: "+userInput['env'])
        echo " step1 "
        echo " step1 "
        echo env.Env_name1
        echo "################"
       // echo ("Target: "+userInput['target'])
        echo config.HW
      }
     stage ('config info') {
        echo "stage 2 "
        echo config.P1
        echo "stage 3 , March "
      }
     stage ('3rd stage ') {
        echo " stage  hard code in lib , March 5 "
        echo " stage  hard code in lib , March 5 "
        echo " stage  hard code in lib , March 5 "
        echo " stage  hard code in lib , March 5 "
        echo " stage  hard code in lib ,May 19  "

        sayHello config.Name1
            
        echo config.Custom
      }
    }
}
