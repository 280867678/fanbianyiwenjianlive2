package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class CreateUserPoolDomainResult implements Serializable {
    private String cloudFrontDomain;

    public String getCloudFrontDomain() {
        return this.cloudFrontDomain;
    }

    public void setCloudFrontDomain(String str) {
        this.cloudFrontDomain = str;
    }

    public CreateUserPoolDomainResult withCloudFrontDomain(String str) {
        this.cloudFrontDomain = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getCloudFrontDomain() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CloudFrontDomain: ");
            stringBuilder2.append(getCloudFrontDomain());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getCloudFrontDomain() == null ? 0 : getCloudFrontDomain().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CreateUserPoolDomainResult)) {
            return false;
        }
        CreateUserPoolDomainResult createUserPoolDomainResult = (CreateUserPoolDomainResult) obj;
        if (((createUserPoolDomainResult.getCloudFrontDomain() == null ? 1 : 0) ^ (getCloudFrontDomain() == null ? 1 : 0)) != 0) {
            return false;
        }
        return createUserPoolDomainResult.getCloudFrontDomain() == null || createUserPoolDomainResult.getCloudFrontDomain().equals(getCloudFrontDomain()) != null;
    }
}
