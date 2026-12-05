package org.foo

def checkOutFrom(repo) {
  //git credentialsId: '8950209e-7e14-483e-9994-7ef8d48b4ee1' ,
  git url: "https://devbitbucket.xingtec.on.ca/scm/jen_001/${repo}.git"
}

return this
