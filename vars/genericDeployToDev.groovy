// vars/genericDeployToDev.groovy
//@Grab('org.yaml:snakeyaml:1.17')
import src_sendEMail
//import org.yaml.snakeyaml.Yaml
//import org.yaml.snakeyaml.Yaml
////import org.yaml.snakeyaml.DumperOptions
//import static org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK
import java.text.SimpleDateFormat
import com.cloudbees.jenkins.plugins.changelog.*
def call(body) {
    def config = [:]
    body.resolveStrategy = Closure.DELEGATE_FIRST
    body.delegate = config
    body()

    node {
      //def server = Artifactory.newServer url: SERVER_URL, credentialsId: CREDENTIALS
      //def xmMaven = Artifactory.newMavenBuild()   
       def buildInfo
      stage ( ' stage 0: input parameter or choice ') {
         properties(
             [parameters([choice(choices: ["DEV", "UAT", "PPROD","PROD"].join("\n"),
               description: 'choice parameter for build ', 
               name: 'my_CHOICE')])])
        
      }
      stage ( 'stage 0.2 : check Yaml file') {
        
       def bar1 = new Bar()
       bar1.printClassName("test src folder ,  this class from src folder  ")
        //bar1.promote_Build_to_prod()
       // sh("git config --unset credential.username")
    //sh("git config --unset credential.helper")
     // sh("unset GIT_ASKPASS") 
          //import org.yaml.snakeyaml.Yaml
         //sh 'cat deploy.yaml '
       
       math1.power1(3,3)
        
        
       //  def yaml1 = new Yaml()
       //  def config_yaml = yaml1.load(file1.text)
        // sh 'ls -l ; echo "aaa" '
       // println(config_yaml.devServers.name)
       // println(config_yaml.stagingServers.name)
        
      }
      stage ('stage 0.5: check git changes') {
        sh "git log --oneline --decorate --graph >commit1.list; cat commit1.list"
      }
     stage ('stage 1: git check out'){
        echo " stage check out "
        
        echo "################"
        echo config.general_info.HW
        echo config.general_info.email_addr
       //bash " mkdir tmp1; cd tmp1 ;  git clone -b ${config.branch}  https://devbitbucket.xingtec.on.ca/scm/jen_001/${repo}.git "
        checkout poll: false, scm: [$class: 'GitSCM', branches: [[name: 'feature/Jenkins_dsl_demo']], doGenerateSubmoduleConfigurations: false, extensions: [[$class: 'CleanBeforeCheckout']], submoduleCfg: [], userRemoteConfigs: [[credentialsId: '8950209e-7e14-483e-9994-7ef8d48b4ee1', url: 'https://devbitbucket.xingtec.on.ca/scm/seal/epremium-web.git']]]
                                    
      }
     stage ('stage 2:mvn build ') {
        echo "stage 2, mvn build  "
        echo config.general_info.P1
        echo config.general_info.PROJECT_KEY
        echo config.devServers.address
        //xmMaven.run pom: 'pom.xml', goals: 'package', buildInfo: buildInfo
        //sh '/sys2/tomcat/apache-maven-3.6.3/bin/mvn validate'
          def file1 = new File("deploy.yaml")
        def datas = readYaml file: 'deploy.yaml'
       println(datas.devServers.deployLocation)
       println(datas.devServers.address)
      }
     stage (' stage 3: deploy  ') {
        echo " stage  hard code in lib , March 5 "
        echo " stage  hard code in lib , March 5 "
        echo config.REPO_NAME
        sayHello config.Name1
         echo config.stagingServers.deployLocation
            
        echo config.Custom
       
      }
      stage (' stage 3.5 : add tag to head of current repo') {
         def repositoryUrl = scm.userRemoteConfigs[0].url 
         def x_tag = 'test2.001'
         def repositoryTAGMessage = "test commit a tag" 
         echo " tag of current repor and push remote  "
         echo repositoryUrl
        withCredentials([[$class: 'UsernamePasswordMultiBinding', 
                  credentialsId: '8950209e-7e14-483e-9994-7ef8d48b4ee1', 
                  usernameVariable: 'GIT_USERNAME', 
                  passwordVariable: 'GIT_PASSWORD']]) {
          
          echo GIT_USERNAME 
          echo GIT_PASSWORD

  //  sh("git config user.email ${repositoryCommiterEmail}")
   // sh("git config user.name '${repositoryCommiterUsername}'")
          sh(" echo ${x_tag}")
          
          sh  ("echo  'V-${BUILD_TAG}-${BUILD_NUMBER}' ")
          
  //  sh("git config credential.username ${env.GIT_USERNAME}")
   // sh("git config credential.helper '!f() { echo password=\$GIT_PASSWORD; }; f'")
    //sh("git tag -a ${x_tag} -m '${repositoryTAGMessage}'")
   // sh("git push ${repositoryAccess}${env.GIT_USERNAME}:${env.GIT_PASSWORD}@${repositoryUrl} --tags")
   //  sh("GIT_ASKPASS=true git push origin --tags")   
  }
  // sh("git config --unset credential.username")
   // sh("git config --unset credential.helper")
    
      }
     stage ( ' stage 4 : publish to artifcatry ')  {
        echo " curl -i -X POST -H url " 
     
    }
     stage ( 'stage 5: git change since last successful') {
         methods.change_since_last_suc('./list1.txt')
        //methods.change_since_last_suc12()
         //def last_succ1 = getLastSuccess()
         //last_succ1()
       println(currentBuild)
       getAllChangeResults()
       
         sh '''
       echo "GIT_PREVIOUS_SUCCESSFUL_COMMIT " :: $GIT_PREVIOUS_SUCCESSFUL_COMMIT
        
        echo "GIT_COMMIT" :: $GIT_COMMIT 
        echo "GIT_BRANCH"  ::$GIT_BRANCH 
        '''
         sh "echo ${env.GIT_PREVIOUS_SUCCESSFUL_COMMIT}"
         sh "echo ${env.GIT_COMMIT}"
        
       def since1 = System.getenv('GIT_PREVIOUS_SUCCESSFUL_COMMIT')
       println (since1)
       def job1_url = System.getenv('JOB_URL')
       println(job1_url)
     }
     stage ( 'stage 10: email to distrubution list ') {
        echo " email here"
        echo config.general_info.email_addr
       // emailext body: '<pre> $DEFAULT_CONTENT <br> <br> <br> ${CHANGES_SINCE_LAST_SUCCESS, reverse=true, showPaths=true} <br> <br> ${BUILD_LOG, maxLines=9999, escapeHtml=false} </pre>', subject: 'Application: epreium PPD | Deployment ${BUILD_DISPLAY_NAME} has been Completed Successfully by axu', to: config.general_info.email_addr;
      sendEMail 'test of Axu'
  }
    }
}

/* add noncps */

@NonCPS
def getAllChangeResults() {
	def result = getChangeStringForBuild(currentBuild)

	def buildToCheck = currentBuild.getPreviousBuild()
	while (buildToCheck != null && buildToCheck.result != 'SUCCESS') {
		result += "\nBuild #${buildToCheck.number} [${buildToCheck.result}]\n"
		result += getChangeStringForBuild(buildToCheck)

		buildToCheck = buildToCheck.previousBuild
	}
    println(result)
	return result
}

@NonCPS
def getChangeStringForBuild(build) {
    MAX_MSG_LEN = 60

    echo "Gathering SCM changes"
    def changeLogSets = build.changeSets
	def changeString = ""

    for (int i = 0; i < changeLogSets.size(); i++) {
        def entries = changeLogSets[i].items
        for (int j = 0; j < entries.length; j++) {
            def entry = entries[j]
            def truncated_msg = entry.msg.take(MAX_MSG_LEN)
			if (entry.msg.length() > MAX_MSG_LEN) {
				truncated_msg += "..."
			}

            changeString += "-[@${entry.author.getFullName().toLowerCase()}][${entry.commitId.take(6)}]: ${truncated_msg}\n"
        }
    }

    if (!changeString) {
        changeString = " - No new changes"
    }

    return "${changeString}"
}

