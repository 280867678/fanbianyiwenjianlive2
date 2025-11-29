package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class UpdateResourceServerRequest extends AmazonWebServiceRequest implements Serializable {
    private String identifier;
    private String name;
    private List<ResourceServerScopeType> scopes;
    private String userPoolId;

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public UpdateResourceServerRequest withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public void setIdentifier(String str) {
        this.identifier = str;
    }

    public UpdateResourceServerRequest withIdentifier(String str) {
        this.identifier = str;
        return this;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public UpdateResourceServerRequest withName(String str) {
        this.name = str;
        return this;
    }

    public List<ResourceServerScopeType> getScopes() {
        return this.scopes;
    }

    public void setScopes(Collection<ResourceServerScopeType> collection) {
        if (collection == null) {
            this.scopes = null;
        } else {
            this.scopes = new ArrayList(collection);
        }
    }

    public UpdateResourceServerRequest withScopes(ResourceServerScopeType... resourceServerScopeTypeArr) {
        if (getScopes() == null) {
            this.scopes = new ArrayList(resourceServerScopeTypeArr.length);
        }
        for (Object add : resourceServerScopeTypeArr) {
            this.scopes.add(add);
        }
        return this;
    }

    public UpdateResourceServerRequest withScopes(Collection<ResourceServerScopeType> collection) {
        setScopes(collection);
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
        if (getIdentifier() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Identifier: ");
            stringBuilder2.append(getIdentifier());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Name: ");
            stringBuilder2.append(getName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getScopes() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Scopes: ");
            stringBuilder2.append(getScopes());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((getUserPoolId() == null ? 0 : getUserPoolId().hashCode()) + 31) * 31) + (getIdentifier() == null ? 0 : getIdentifier().hashCode())) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31;
        if (getScopes() != null) {
            i = getScopes().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UpdateResourceServerRequest)) {
            return false;
        }
        UpdateResourceServerRequest updateResourceServerRequest = (UpdateResourceServerRequest) obj;
        if (((updateResourceServerRequest.getUserPoolId() == null ? 1 : 0) ^ (getUserPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateResourceServerRequest.getUserPoolId() != null && !updateResourceServerRequest.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if (((updateResourceServerRequest.getIdentifier() == null ? 1 : 0) ^ (getIdentifier() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateResourceServerRequest.getIdentifier() != null && !updateResourceServerRequest.getIdentifier().equals(getIdentifier())) {
            return false;
        }
        if (((updateResourceServerRequest.getName() == null ? 1 : 0) ^ (getName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateResourceServerRequest.getName() != null && !updateResourceServerRequest.getName().equals(getName())) {
            return false;
        }
        if (((updateResourceServerRequest.getScopes() == null ? 1 : 0) ^ (getScopes() == null ? 1 : 0)) != 0) {
            return false;
        }
        return updateResourceServerRequest.getScopes() == null || updateResourceServerRequest.getScopes().equals(getScopes()) != null;
    }
}
