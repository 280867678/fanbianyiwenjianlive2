package com.amazonaws.services.cognitoidentityprovider.model.transform;

import com.amazonaws.services.cognitoidentityprovider.model.CustomDomainConfigType;
import com.amazonaws.services.cognitoidentityprovider.model.DomainDescriptionType;
import com.amazonaws.util.json.AwsJsonWriter;

/* loaded from: classes2.dex */
class DomainDescriptionTypeJsonMarshaller {

    /* renamed from: a */
    private static DomainDescriptionTypeJsonMarshaller f7996a;

    DomainDescriptionTypeJsonMarshaller() {
    }

    /* renamed from: a */
    public void m64110a(DomainDescriptionType domainDescriptionType, AwsJsonWriter awsJsonWriter) throws Exception {
        awsJsonWriter.mo61780c();
        if (domainDescriptionType.getUserPoolId() != null) {
            String userPoolId = domainDescriptionType.getUserPoolId();
            awsJsonWriter.mo61786a("UserPoolId");
            awsJsonWriter.mo61781b(userPoolId);
        }
        if (domainDescriptionType.getAWSAccountId() != null) {
            String aWSAccountId = domainDescriptionType.getAWSAccountId();
            awsJsonWriter.mo61786a("AWSAccountId");
            awsJsonWriter.mo61781b(aWSAccountId);
        }
        if (domainDescriptionType.getDomain() != null) {
            String domain = domainDescriptionType.getDomain();
            awsJsonWriter.mo61786a("Domain");
            awsJsonWriter.mo61781b(domain);
        }
        if (domainDescriptionType.getS3Bucket() != null) {
            String s3Bucket = domainDescriptionType.getS3Bucket();
            awsJsonWriter.mo61786a("S3Bucket");
            awsJsonWriter.mo61781b(s3Bucket);
        }
        if (domainDescriptionType.getCloudFrontDistribution() != null) {
            String cloudFrontDistribution = domainDescriptionType.getCloudFrontDistribution();
            awsJsonWriter.mo61786a("CloudFrontDistribution");
            awsJsonWriter.mo61781b(cloudFrontDistribution);
        }
        if (domainDescriptionType.getVersion() != null) {
            String version = domainDescriptionType.getVersion();
            awsJsonWriter.mo61786a("Version");
            awsJsonWriter.mo61781b(version);
        }
        if (domainDescriptionType.getStatus() != null) {
            String status = domainDescriptionType.getStatus();
            awsJsonWriter.mo61786a("Status");
            awsJsonWriter.mo61781b(status);
        }
        if (domainDescriptionType.getCustomDomainConfig() != null) {
            CustomDomainConfigType customDomainConfig = domainDescriptionType.getCustomDomainConfig();
            awsJsonWriter.mo61786a("CustomDomainConfig");
            CustomDomainConfigTypeJsonMarshaller.m64160a().m64159a(customDomainConfig, awsJsonWriter);
        }
        awsJsonWriter.mo61779d();
    }

    /* renamed from: a */
    public static DomainDescriptionTypeJsonMarshaller m64111a() {
        if (f7996a == null) {
            f7996a = new DomainDescriptionTypeJsonMarshaller();
        }
        return f7996a;
    }
}
