package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class DomainDescriptionType implements Serializable {
    private String aWSAccountId;
    private String cloudFrontDistribution;
    private CustomDomainConfigType customDomainConfig;
    private String domain;
    private String s3Bucket;
    private String status;
    private String userPoolId;
    private String version;

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public DomainDescriptionType withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }

    public String getAWSAccountId() {
        return this.aWSAccountId;
    }

    public void setAWSAccountId(String str) {
        this.aWSAccountId = str;
    }

    public DomainDescriptionType withAWSAccountId(String str) {
        this.aWSAccountId = str;
        return this;
    }

    public String getDomain() {
        return this.domain;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public DomainDescriptionType withDomain(String str) {
        this.domain = str;
        return this;
    }

    public String getS3Bucket() {
        return this.s3Bucket;
    }

    public void setS3Bucket(String str) {
        this.s3Bucket = str;
    }

    public DomainDescriptionType withS3Bucket(String str) {
        this.s3Bucket = str;
        return this;
    }

    public String getCloudFrontDistribution() {
        return this.cloudFrontDistribution;
    }

    public void setCloudFrontDistribution(String str) {
        this.cloudFrontDistribution = str;
    }

    public DomainDescriptionType withCloudFrontDistribution(String str) {
        this.cloudFrontDistribution = str;
        return this;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public DomainDescriptionType withVersion(String str) {
        this.version = str;
        return this;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public DomainDescriptionType withStatus(String str) {
        this.status = str;
        return this;
    }

    public void setStatus(DomainStatusType domainStatusType) {
        this.status = domainStatusType.toString();
    }

    public DomainDescriptionType withStatus(DomainStatusType domainStatusType) {
        this.status = domainStatusType.toString();
        return this;
    }

    public CustomDomainConfigType getCustomDomainConfig() {
        return this.customDomainConfig;
    }

    public void setCustomDomainConfig(CustomDomainConfigType customDomainConfigType) {
        this.customDomainConfig = customDomainConfigType;
    }

    public DomainDescriptionType withCustomDomainConfig(CustomDomainConfigType customDomainConfigType) {
        this.customDomainConfig = customDomainConfigType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getUserPoolId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserPoolId: ");
            stringBuilder2.append(getUserPoolId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAWSAccountId() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AWSAccountId: ");
            stringBuilder2.append(getAWSAccountId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDomain() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Domain: ");
            stringBuilder2.append(getDomain());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getS3Bucket() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("S3Bucket: ");
            stringBuilder2.append(getS3Bucket());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCloudFrontDistribution() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CloudFrontDistribution: ");
            stringBuilder2.append(getCloudFrontDistribution());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getVersion() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Version: ");
            stringBuilder2.append(getVersion());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getStatus() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Status: ");
            stringBuilder2.append(getStatus());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCustomDomainConfig() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CustomDomainConfig: ");
            stringBuilder2.append(getCustomDomainConfig());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        int hashCode = ((((((((getUserPoolId() == null ? 0 : getUserPoolId().hashCode()) + 31) * 31) + (getAWSAccountId() == null ? 0 : getAWSAccountId().hashCode())) * 31) + (getDomain() == null ? 0 : getDomain().hashCode())) * 31) + (getS3Bucket() == null ? 0 : getS3Bucket().hashCode())) * 31;
        if (getCloudFrontDistribution() == null) {
            i = 0;
        } else {
            i = getCloudFrontDistribution().hashCode();
        }
        hashCode = (((((hashCode + i) * 31) + (getVersion() == null ? 0 : getVersion().hashCode())) * 31) + (getStatus() == null ? 0 : getStatus().hashCode())) * 31;
        if (getCustomDomainConfig() != null) {
            i2 = getCustomDomainConfig().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DomainDescriptionType)) {
            return false;
        }
        DomainDescriptionType domainDescriptionType = (DomainDescriptionType) obj;
        if (((domainDescriptionType.getUserPoolId() == null ? 1 : 0) ^ (getUserPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (domainDescriptionType.getUserPoolId() != null && !domainDescriptionType.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if (((domainDescriptionType.getAWSAccountId() == null ? 1 : 0) ^ (getAWSAccountId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (domainDescriptionType.getAWSAccountId() != null && !domainDescriptionType.getAWSAccountId().equals(getAWSAccountId())) {
            return false;
        }
        if (((domainDescriptionType.getDomain() == null ? 1 : 0) ^ (getDomain() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (domainDescriptionType.getDomain() != null && !domainDescriptionType.getDomain().equals(getDomain())) {
            return false;
        }
        if (((domainDescriptionType.getS3Bucket() == null ? 1 : 0) ^ (getS3Bucket() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (domainDescriptionType.getS3Bucket() != null && !domainDescriptionType.getS3Bucket().equals(getS3Bucket())) {
            return false;
        }
        if (((domainDescriptionType.getCloudFrontDistribution() == null ? 1 : 0) ^ (getCloudFrontDistribution() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (domainDescriptionType.getCloudFrontDistribution() != null && !domainDescriptionType.getCloudFrontDistribution().equals(getCloudFrontDistribution())) {
            return false;
        }
        if (((domainDescriptionType.getVersion() == null ? 1 : 0) ^ (getVersion() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (domainDescriptionType.getVersion() != null && !domainDescriptionType.getVersion().equals(getVersion())) {
            return false;
        }
        if (((domainDescriptionType.getStatus() == null ? 1 : 0) ^ (getStatus() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (domainDescriptionType.getStatus() != null && !domainDescriptionType.getStatus().equals(getStatus())) {
            return false;
        }
        if (((domainDescriptionType.getCustomDomainConfig() == null ? 1 : 0) ^ (getCustomDomainConfig() == null ? 1 : 0)) != 0) {
            return false;
        }
        return domainDescriptionType.getCustomDomainConfig() == null || domainDescriptionType.getCustomDomainConfig().equals(getCustomDomainConfig()) != null;
    }
}
