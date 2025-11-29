package com.amazonaws.services.cognitoidentity.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class GetIdentityPoolRolesRequest extends AmazonWebServiceRequest implements Serializable {
    private String identityPoolId;

    public String getIdentityPoolId() {
        return this.identityPoolId;
    }

    public void setIdentityPoolId(String str) {
        this.identityPoolId = str;
    }

    public GetIdentityPoolRolesRequest withIdentityPoolId(String str) {
        this.identityPoolId = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getIdentityPoolId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdentityPoolId: ");
            stringBuilder2.append(getIdentityPoolId());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getIdentityPoolId() == null ? 0 : getIdentityPoolId().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetIdentityPoolRolesRequest)) {
            return false;
        }
        GetIdentityPoolRolesRequest getIdentityPoolRolesRequest = (GetIdentityPoolRolesRequest) obj;
        if (((getIdentityPoolRolesRequest.getIdentityPoolId() == null ? 1 : 0) ^ (getIdentityPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        return getIdentityPoolRolesRequest.getIdentityPoolId() == null || getIdentityPoolRolesRequest.getIdentityPoolId().equals(getIdentityPoolId()) != null;
    }
}
