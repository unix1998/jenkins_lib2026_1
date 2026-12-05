import groovy.io.FileType
import hudson.plugins.accurev.*
def change_since_last_suc(String changes1) {
        def publisher = LastChanges.getLastChangesPublisher "LAST_SUCCESSFUL_BUILD", "SIDE", "LINE", true, true, "", "", "", "", ""
              publisher.publishLastChanges()
              def changes = publisher.getLastChanges()
              println(changes.getEscapedDiff())
             // def diff1 = publisher.getDiff()
              diff1 = "test 12 34 56 "
               def listfile = new File(changes1) 
               //listfile.text = '' 
               listfile.write("here is list of changes today \n") 
               //sh "pwd"
    
            //def diff = publisher.getDiff()
            def nn = 1 
           // writeFile file: 'build.diff', text: diff1
              for (commit in changes.getCommits()) {
                  println(commit)
                  println (nn)
                  nn = nn+1 
                  listfile.append(commit)
                  def commitInfo = commit.getCommitInfo()
                  println(commitInfo)
                  listfile.append(commitInfo)
                  println(commitInfo.getCommitMessage())
                  listfile.append(commitInfo.getCommitMessage())
                  println(commit.getChanges())
                  listfile.append(commit.getChanges())
              }
           println " the blow will print list "
            //sh  ("cat ./list.txt ")
           listfile.eachLine { line ->
            println line
            }
           println " the above is change list" 
          // sh " ls -l "
  }


def getAllChangeResults_old() {
	def result = getChangeStringForBuild(currentBuild)

	def buildToCheck = currentBuild.getPreviousBuild()
	while (buildToCheck != null && buildToCheck.result != 'SUCCESS') {
		result += "\nBuild #${buildToCheck.number} [${buildToCheck.result}]\n"
		result += getChangeStringForBuild(buildToCheck)

		buildToCheck = buildToCheck.previousBuild
	}

	return result
}


def getChangeStringForBuild_old(build) {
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

