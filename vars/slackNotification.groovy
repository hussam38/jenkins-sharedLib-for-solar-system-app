def call(String ch, String buildStatus = 'STARTED', String domain, String token) {
    buildStatus = buildStatus ?: 'SUCCESS'
     
    def color
    switch (buildStatus) {
        case 'SUCCESS':
            color = '#42f56c' // Green
            break
        case 'FAILURE':
            color = '#f54245' // Red
            break
        case 'UNSTABLE':
            color = '#f2f542' // Yellow
            break
        default:
            color = '#FFFFFF' // White
    }

    def msg = "Job ${env.JOB_NAME} ${env.BUILD_NUMBER} (<${env.BUILD_URL}|Open>) is ${buildStatus}"



    slackSend botUser: true, channel: ch, color: color, message: msg, teamDomain: domain, tokenCredentialId: token
}