package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class UserPoolAddOnsType implements Serializable {
    private String advancedSecurityMode;

    public String getAdvancedSecurityMode() {
        return this.advancedSecurityMode;
    }

    public void setAdvancedSecurityMode(String str) {
        this.advancedSecurityMode = str;
    }

    public UserPoolAddOnsType withAdvancedSecurityMode(String str) {
        this.advancedSecurityMode = str;
        return this;
    }

    public void setAdvancedSecurityMode(AdvancedSecurityModeType advancedSecurityModeType) {
        this.advancedSecurityMode = advancedSecurityModeType.toString();
    }

    public UserPoolAddOnsType withAdvancedSecurityMode(AdvancedSecurityModeType advancedSecurityModeType) {
        this.advancedSecurityMode = advancedSecurityModeType.toString();
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getAdvancedSecurityMode() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AdvancedSecurityMode: ");
            stringBuilder2.append(getAdvancedSecurityMode());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getAdvancedSecurityMode() == null ? 0 : getAdvancedSecurityMode().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UserPoolAddOnsType)) {
            return false;
        }
        UserPoolAddOnsType userPoolAddOnsType = (UserPoolAddOnsType) obj;
        if (((userPoolAddOnsType.getAdvancedSecurityMode() == null ? 1 : 0) ^ (getAdvancedSecurityMode() == null ? 1 : 0)) != 0) {
            return false;
        }
        return userPoolAddOnsType.getAdvancedSecurityMode() == null || userPoolAddOnsType.getAdvancedSecurityMode().equals(getAdvancedSecurityMode()) != null;
    }
}
