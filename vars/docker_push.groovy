def call(String Project, String ImageTag, String dockerhubuser){
  withCredentials([usernamePassword(credentialsId: 'docker', passwordVariable: 'dockerhubpass', usernameVariable: 'dockerhubuser')]) {
    
        sh '''
            echo "$dockerhubpass" | docker login \
            -u "$dockerUsername" \
            --password-stdin
        '''

  }
  sh "docker push ${dockerhubuser}/${Project}:${ImageTag}"
}
