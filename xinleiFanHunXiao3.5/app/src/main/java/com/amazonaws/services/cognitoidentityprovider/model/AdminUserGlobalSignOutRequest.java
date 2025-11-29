package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.C1047i;
import com.amazonaws.AmazonWebServiceRequest;
import com.seven.movie.commonres.utils.CommonUtils;
import java.io.Serializable;

/* loaded from: classes.dex */
public class AdminUserGlobalSignOutRequest extends AmazonWebServiceRequest implements Serializable {
    private String userPoolId;
    private String username;

    public String getUserPoolId() {
        return this.userPoolId;
    }

    public void setUserPoolId(String str) {
        this.userPoolId = str;
    }

    public AdminUserGlobalSignOutRequest withUserPoolId(String str) {
        this.userPoolId = str;
        return this;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public AdminUserGlobalSignOutRequest withUsername(String str) {
        this.username = str;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (getUserPoolId() != null) {
            sb.append("UserPoolId: " + getUserPoolId() + CommonUtils.COMMA_STR);
        }
        if (getUsername() != null) {
            sb.append("Username: " + getUsername());
        }
        sb.append(C1047i.f651d);
        return sb.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getUserPoolId() == null ? 0 : getUserPoolId().hashCode()) + 31) * 31;
        if (getUsername() != null) {
            i = getUsername().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AdminUserGlobalSignOutRequest)) {
            return false;
        }
        AdminUserGlobalSignOutRequest adminUserGlobalSignOutRequest = (AdminUserGlobalSignOutRequest) obj;
        if ((adminUserGlobalSignOutRequest.getUserPoolId() == null) ^ (getUserPoolId() == null)) {
            return false;
        }
        if (adminUserGlobalSignOutRequest.getUserPoolId() != null && !adminUserGlobalSignOutRequest.getUserPoolId().equals(getUserPoolId())) {
            return false;
        }
        if ((adminUserGlobalSignOutRequest.getUsername() == null) ^ (getUsername() == null)) {
            return false;
        }
        return adminUserGlobalSignOutRequest.getUsername() == null || adminUserGlobalSignOutRequest.getUsername().equals(getUsername());
    }
}
