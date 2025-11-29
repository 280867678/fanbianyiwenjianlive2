package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class ResourceServerScopeType implements Serializable {
    private String scopeDescription;
    private String scopeName;

    public String getScopeName() {
        return this.scopeName;
    }

    public void setScopeName(String str) {
        this.scopeName = str;
    }

    public ResourceServerScopeType withScopeName(String str) {
        this.scopeName = str;
        return this;
    }

    public String getScopeDescription() {
        return this.scopeDescription;
    }

    public void setScopeDescription(String str) {
        this.scopeDescription = str;
    }

    public ResourceServerScopeType withScopeDescription(String str) {
        this.scopeDescription = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getScopeName() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ScopeName: ");
            stringBuilder2.append(getScopeName());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getScopeDescription() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ScopeDescription: ");
            stringBuilder2.append(getScopeDescription());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getScopeName() == null ? 0 : getScopeName().hashCode()) + 31) * 31;
        if (getScopeDescription() != null) {
            i = getScopeDescription().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ResourceServerScopeType)) {
            return false;
        }
        ResourceServerScopeType resourceServerScopeType = (ResourceServerScopeType) obj;
        if (((resourceServerScopeType.getScopeName() == null ? 1 : 0) ^ (getScopeName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (resourceServerScopeType.getScopeName() != null && !resourceServerScopeType.getScopeName().equals(getScopeName())) {
            return false;
        }
        if (((resourceServerScopeType.getScopeDescription() == null ? 1 : 0) ^ (getScopeDescription() == null ? 1 : 0)) != 0) {
            return false;
        }
        return resourceServerScopeType.getScopeDescription() == null || resourceServerScopeType.getScopeDescription().equals(getScopeDescription()) != null;
    }
}
