def call(body) {
    def config = [:]
    body.resolveStrategy = Closure.DELEGATE_FIRST
    body.delegate = config
    body()

node ('master') {
   
    def workspace = env.WORKSPACE
stage('CheckoutRepo') {
 
	  checkout poll: false, scm: [$class: 'GitSCM', branches: [[name: '*/develop']], doGenerateSubmoduleConfigurations: false, extensions: [[$class: 'CleanBeforeCheckout']], submoduleCfg: [], userRemoteConfigs: [[credentialsId: 'e27cf5cb-815f-41f4-8815-180db0d6490b', url: 'https://bitbucket.xingtec.on.ca/scm/san/sandboxrepo.git']]]
 
    echo "my workspace is ${workspace}"
}
 
stage('Set TimeStamp') {
    withAnt(installation: 'ant-1.7.1', jdk: 'jdk1.6.0_38') {
        sh "ant -buildfile ${workspace}/modules/ant/build.xml writeBuildProperties -DBUILD_NUMBER=$BUILD_NUMBER " 
    }
}

stage ('SetupProject') {
 withAnt(installation: 'ant-1.7.1', jdk: 'jdk1.6.0_38') {			
     // Shell build step
    sh """ 
        #!/bin/sh
        ant -file ${workspace}/CM_zip_restore.xml restore-from-zip
        """ 
	}
}


stage('BuildArtifact') {
    withAnt(installation: 'ant-1.7.1', jdk: 'jdk1.6.0_38') {
        sh "ant -buildfile ${workspace}/modules/ant/build.xml build-jboss-war " 
    }
}


stage('DeployArtifact') {
    
 sshagent(['47dbf302-e95f-41f8-a58a-bf4b0ac3d8a4']) { // Login using connection ID - urm001
    // Stop server
  //   sh 'ssh -tt urm001@10.49.97.15 "cd /opt/jboss/jboss-eap-5.1/jboss-as/bin/ && sudo -u jboss ./xingtec_shutdown_Alphinat_Guidewire.sh"'
	
	//sleep for min to kill entire process
//	 sh 'sleep 1m'
	 //copy war file 
//	 sh 'scp ${workspace}/dist/war/ab.war urm001@10.49.97.15:/tmp'
//	 sh 'ssh -tt urm001@10.49.97.15 "chmod 666 /tmp/ab.war && sudo -u jboss cp /tmp/ab.war /opt/jboss/jboss-eap-5.1/jboss-as/server/Alphinat_Guidewire/deploy/"'
	 
     // Start server
//   sh 'ssh -tt urm001@10.49.97.15 "cd /opt/jboss/jboss-eap-5.1/jboss-as/bin/ && sudo -u jboss ./xingtec_run_Alphinat_Guidewire.sh"'
}

}
stage('PublishArtifact') {
    def server = Artifactory.server "Artifactory"
    def uploadSpec =
            '''{
            "files": [
                {
                    "pattern": "${workspace}/dist/war/*.war",
                    "target": "example-repo-local"
                }
            ]
        }'''
	 // Upload to Artifactory.
    def buildInfo2 = server.upload spec: uploadSpec
	
	// Publish the build to Artifactory
    server.publishBuildInfo buildInfo2
}
}
}

