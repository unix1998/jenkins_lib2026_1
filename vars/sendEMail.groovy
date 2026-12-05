#!/usr/bin/env groovy

def call(String context = 'DEFAULT VALUE') {
  emailext body: "${context}", subject: 'Information', to: 'Alex_Xu-Ming@xingtec.on.ca'
  echo "${context}"
  
}
