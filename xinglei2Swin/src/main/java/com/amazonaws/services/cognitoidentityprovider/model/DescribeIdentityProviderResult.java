package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class DescribeIdentityProviderResult implements Serializable {
    private IdentityProviderType identityProvider;

    public IdentityProviderType getIdentityProvider() {
        return this.identityProvider;
    }

    public void setIdentityProvider(IdentityProviderType identityProviderType) {
        this.identityProvider = identityProviderType;
    }

    public DescribeIdentityProviderResult withIdentityProvider(IdentityProviderType identityProviderType) {
        this.identityProvider = identityProviderType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getIdentityProvider() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdentityProvider: ");
            stringBuilder2.append(getIdentityProvider());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getIdentityProvider() == null ? 0 : getIdentityProvider().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeIdentityProviderResult)) {
            return false;
        }
        DescribeIdentityProviderResult describeIdentityProviderResult = (DescribeIdentityProviderResult) obj;
        if (((describeIdentityProviderResult.getIdentityProvider() == null ? 1 : 0) ^ (getIdentityProvider() == null ? 1 : 0)) != 0) {
            return false;
        }
        return describeIdentityProviderResult.getIdentityProvider() == null || describeIdentityProviderResult.getIdentityProvider().equals(getIdentityProvider()) != null;
    }
}
