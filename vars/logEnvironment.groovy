def call(String serviceName, String branchName, String imageTag) {
    echo "Shared library message"
    echo "Service: ${serviceName}"
    echo "Branch: ${branchName}"
    echo "Image tag: ${imageTag}"
}
