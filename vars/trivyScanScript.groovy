def vulnerability(Map args = [:]) {
    loadScript(name: 'trivy.sh')
    sh "./trivy.sh ${args.imageName} ${args.imageTag} ${args.severity} ${args.exitCode}"
}

def reportsConverter() {
    sh '''
        trivy convert \
            --format template --template "@/usr/local/share/trivy/templates/junit.tpl" \
            -o trivy-MEDIUM-IMAGE-report.xml trivy-image-MEDIUM-report.json 
        trivy convert \
            --format template --template "@/usr/local/share/trivy/templates/junit.tpl" \
            -o trivy-CRITICAL-IMAGE-report.xml trivy-image-CRITICAL-report.json
        trivy convert \
            --format template --template "@/usr/local/share/trivy/templates/html.tpl" \
            -o trivy-MEDIUM-IMAGE-report.html trivy-image-MEDIUM-report.json
        trivy convert \
            --format template --template "@/usr/local/share/trivy/templates/html.tpl" \
            -o trivy-CRITICAL-IMAGE-report.html trivy-image-CRITICAL-report.json                        
    '''
}