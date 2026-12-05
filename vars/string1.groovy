#!/usr/bin/env groovy
def strlower(String xx1) {
    xx2 = xx1[0..-4].toLowerCase()
    return xx2
    }
def lower1(String xx1) {
  xx2 = xx1.toLowerCase()
    return xx2
}
def add_web(String xx1) {
  xx2 = xx1[0..-4].toLowerCase() + '-web'
     return xx2
}
def str9_2(String xx1) {
  xx2 = xx1[9..-2]
     return xx2
}
def proj_key(String xx1) {
  xx2 = xx1[8..-3]
     return xx2
}
def createRepo(repoSlug) {
  //  git credentialsId: '8950209e-7e14-483e-9994-7ef8d48b4ee1', 
  //    url: repoUrl

  println (repoSlug)
  
    dir(path: "${repoSlug}") {     
        sh '''             
         echo "created by Jenkins $(date) " > README.md
         git add .
         git commit -m "Initial Commit" 
         git push origin master
         git checkout -b develop
         git push origin develop
      '''
    }
}
def createBB_Repo(repo_name1) {

sh """ curl --globoff -k -u ${GIT_USERNAME}:${GIT_PASSWORD} -X POST \
   -H "Content-Type: application/json" -d '{ \
   "name": "${repo_name1}", \
   "scmId": "git", \
   "forkable": true }' https://devbitbucket.xingtec.on.ca/rest/api/1.0/projects/${proj_need}/repos 
   """
}

def checkRepoExist(array1,String input1) {
  def temp_array = []
  def String temp_input1 
  println (array1)
  println (input1)
  temp_array = array1.collect{it.toLowerCase()}
  temp_input1 = input1.toLowerCase()
  
   return temp_array.contains(temp_input1)
  //return array1.findAll{input1.toLowerCase().contains(it.toLowerCase())}.any{true}
// test ssh protocal June 26 2020  
}
def checkInput2(String input1) {
  
 
 return    sh(returnStdout: true, script: " grep ${input1} repo123.list ") 
}



def send_mail(String context = 'DEFAULT VALUE') {
   echo "The Job Name is $JOB_NAME"
   echo context
        if('SUCCESS' != currentBuild.getPreviousBuild().getResult()) {
         	  	emailext body: '<pre> $DEFAULT_CONTENT <br> <br> <br> ${CHANGES_SINCE_LAST_SUCCESS, reverse=true, showPaths=true} <br> <br> ${BUILD_LOG, maxLines=9999, escapeHtml=false} </pre>', subject: '$DEFAULT_SUBJECT', to: 'Alex_Xu-Ming@xingtec.on.ca';
    	} else {
        		emailext body: '<pre> $DEFAULT_CONTENT <br> <br> <br> ${CHANGES_SINCE_LAST_SUCCESS, reverse=true, showPaths=true} <br> <br> ${BUILD_LOG, maxLines=9999, escapeHtml=false} </pre>', subject: '$DEFAULT_SUBJECT', to: 'Alex_Xu-Ming@xingtec.on.ca';
    	}
 }

def createMaDev(repoSlug) {
  //  git credentialsId: '8950209e-7e14-483e-9994-7ef8d48b4ee1', 
  //    url: repoUrl

  println (repoSlug)
  
    dir(path: "${repoSlug}") {     
        sh '''             
         echo "created by Jenkins $(date) " > README.md
         git add .
         git commit -m "Initial Commit" 
         git push origin master
         git checkout -b develop
         git push origin develop
      '''
    }
}
