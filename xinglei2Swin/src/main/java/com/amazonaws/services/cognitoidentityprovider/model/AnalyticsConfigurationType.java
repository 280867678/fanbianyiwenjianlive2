package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class AnalyticsConfigurationType implements Serializable {
    private String applicationId;
    private String externalId;
    private String roleArn;
    private Boolean userDataShared;

    public String getApplicationId() {
        return this.applicationId;
    }

    public void setApplicationId(String str) {
        this.applicationId = str;
    }

    public AnalyticsConfigurationType withApplicationId(String str) {
        this.applicationId = str;
        return this;
    }

    public String getRoleArn() {
        return this.roleArn;
    }

    public void setRoleArn(String str) {
        this.roleArn = str;
    }

    public AnalyticsConfigurationType withRoleArn(String str) {
        this.roleArn = str;
        return this;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public void setExternalId(String str) {
        this.externalId = str;
    }

    public AnalyticsConfigurationType withExternalId(String str) {
        this.externalId = str;
        return this;
    }

    public Boolean isUserDataShared() {
        return this.userDataShared;
    }

    public Boolean getUserDataShared() {
        return this.userDataShared;
    }

    public void setUserDataShared(Boolean bool) {
        this.userDataShared = bool;
    }

    public AnalyticsConfigurationType withUserDataShared(Boolean bool) {
        this.userDataShared = bool;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getApplicationId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ApplicationId: ");
            stringBuilder2.append(getApplicationId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getRoleArn() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RoleArn: ");
            stringBuilder2.append(getRoleArn());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getExternalId() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ExternalId: ");
            stringBuilder2.append(getExternalId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUserDataShared() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserDataShared: ");
            stringBuilder2.append(getUserDataShared());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((getApplicationId() == null ? 0 : getApplicationId().hashCode()) + 31) * 31) + (getRoleArn() == null ? 0 : getRoleArn().hashCode())) * 31) + (getExternalId() == null ? 0 : getExternalId().hashCode())) * 31;
        if (getUserDataShared() != null) {
            i = getUserDataShared().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AnalyticsConfigurationType)) {
            return false;
        }
        AnalyticsConfigurationType analyticsConfigurationType = (AnalyticsConfigurationType) obj;
        if (((analyticsConfigurationType.getApplicationId() == null ? 1 : 0) ^ (getApplicationId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (analyticsConfigurationType.getApplicationId() != null && !analyticsConfigurationType.getApplicationId().equals(getApplicationId())) {
            return false;
        }
        if (((analyticsConfigurationType.getRoleArn() == null ? 1 : 0) ^ (getRoleArn() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (analyticsConfigurationType.getRoleArn() != null && !analyticsConfigurationType.getRoleArn().equals(getRoleArn())) {
            return false;
        }
        if (((analyticsConfigurationType.getExternalId() == null ? 1 : 0) ^ (getExternalId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (analyticsConfigurationType.getExternalId() != null && !analyticsConfigurationType.getExternalId().equals(getExternalId())) {
            return false;
        }
        if (((analyticsConfigurationType.getUserDataShared() == null ? 1 : 0) ^ (getUserDataShared() == null ? 1 : 0)) != 0) {
            return false;
        }
        return analyticsConfigurationType.getUserDataShared() == null || analyticsConfigurationType.getUserDataShared().equals(getUserDataShared()) != null;
    }
}
