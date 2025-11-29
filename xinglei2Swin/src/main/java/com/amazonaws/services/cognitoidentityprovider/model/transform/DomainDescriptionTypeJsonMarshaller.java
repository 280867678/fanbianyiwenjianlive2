package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.DomainDescriptionType;
import com.amazonaws.util.json.AwsJsonWriter;

class DomainDescriptionTypeJsonMarshaller {
    private static DomainDescriptionTypeJsonMarshaller instance;

    DomainDescriptionTypeJsonMarshaller() {
    }

    public void marshall(DomainDescriptionType domainDescriptionType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.beginObject();
        if (domainDescriptionType.getUserPoolId() != null) {
            String userPoolId = domainDescriptionType.getUserPoolId();
            awsJsonWriter.name("UserPoolId");
            awsJsonWriter.value(userPoolId);
        }
        if (domainDescriptionType.getAWSAccountId() != null) {
            userPoolId = domainDescriptionType.getAWSAccountId();
            awsJsonWriter.name("AWSAccountId");
            awsJsonWriter.value(userPoolId);
        }
        if (domainDescriptionType.getDomain() != null) {
            userPoolId = domainDescriptionType.getDomain();
            awsJsonWriter.name("Domain");
            awsJsonWriter.value(userPoolId);
        }
        if (domainDescriptionType.getS3Bucket() != null) {
            userPoolId = domainDescriptionType.getS3Bucket();
            awsJsonWriter.name("S3Bucket");
            awsJsonWriter.value(userPoolId);
        }
        if (domainDescriptionType.getCloudFrontDistribution() != null) {
            userPoolId = domainDescriptionType.getCloudFrontDistribution();
            awsJsonWriter.name("CloudFrontDistribution");
            awsJsonWriter.value(userPoolId);
        }
        if (domainDescriptionType.getVersion() != null) {
            userPoolId = domainDescriptionType.getVersion();
            awsJsonWriter.name("Version");
            awsJsonWriter.value(userPoolId);
        }
        if (domainDescriptionType.getStatus() != null) {
            userPoolId = domainDescriptionType.getStatus();
            awsJsonWriter.name("Status");
            awsJsonWriter.value(userPoolId);
        }
        if (domainDescriptionType.getCustomDomainConfig() != null) {
            domainDescriptionType = domainDescriptionType.getCustomDomainConfig();
            awsJsonWriter.name("CustomDomainConfig");
            CustomDomainConfigTypeJsonMarshaller.getInstance().marshall(domainDescriptionType, awsJsonWriter);
        }
        awsJsonWriter.endObject();
    }

    public static DomainDescriptionTypeJsonMarshaller getInstance() {
        if (instance == null) {
            instance = new DomainDescriptionTypeJsonMarshaller();
        }
        return instance;
    }
}
