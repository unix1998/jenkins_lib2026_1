def printClassName(name) {
echo name
echo " test src name"
}
return this
def promote_Build_to_prod() {
  def line
    def line1
    def list  
  // this can be a parameter
    def infile = new File("/sys2home/dtomcadm/promote/compass-service-build.properties")
    def tmpFile = new File("/sys2home/dtomcadm/promote/compass-service-build.tmp")
    line1 = infile.readLines()
    println "${line1}"
    for (i = 0; i <infile.readLines().size().toInteger(); i++){
    
    line = infile.readLines().get(i)
    println i
    println "${line}"
    list = line.tokenize(",")
    if(line.startsWith( 'CommitId' ) ) {
        if (list.size().toInteger() > 10)
            {
              for (ix = 0; ix <list.size().toInteger(); ix++){
               switch (ix) {
                case 1:
                break
                default:
                 if (ix !=0 ){
                 line = line + "," + list.get(ix) 
                 println "${line}"
                 }
                 else{
                  line = list.get(ix) 
                 }
                break
                }
                } 
             line = line + ',' + "${version}"                 
            }
            else
            {
            for (ix = 0; ix <list.size().toInteger(); ix++){ 
                 if (ix !=0 ){
                 line = line + "," + list.get(ix) 
                 }
                 else{
                  line = list.get(ix) 
                 }
            }
            line = line + ',' + "${version}"
            }
            tmpFile << '\n' << line
            }
            else{
            tmpFile << '\n' << line
            }


}

//sh ' cat /sys2home/dtomcadm/promote/compass-service-build.properties'
//sh ' cat /sys2home/dtomcadm/promote/compass-service-build.tmp'
 tmpFile.renameTo( infile )
 sh 'sed -i "/^$/d" /sys2home/dtomcadm/promote/compass-service-build.properties'
}
