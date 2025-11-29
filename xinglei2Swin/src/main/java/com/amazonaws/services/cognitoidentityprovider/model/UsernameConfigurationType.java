package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class UsernameConfigurationType implements Serializable {
    private Boolean caseSensitive;

    public Boolean isCaseSensitive() {
        return this.caseSensitive;
    }

    public Boolean getCaseSensitive() {
        return this.caseSensitive;
    }

    public void setCaseSensitive(Boolean bool) {
        this.caseSensitive = bool;
    }

    public UsernameConfigurationType withCaseSensitive(Boolean bool) {
        this.caseSensitive = bool;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getCaseSensitive() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CaseSensitive: ");
            stringBuilder2.append(getCaseSensitive());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getCaseSensitive() == null ? 0 : getCaseSensitive().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UsernameConfigurationType)) {
            return false;
        }
        UsernameConfigurationType usernameConfigurationType = (UsernameConfigurationType) obj;
        if (((usernameConfigurationType.getCaseSensitive() == null ? 1 : 0) ^ (getCaseSensitive() == null ? 1 : 0)) != 0) {
            return false;
        }
        return usernameConfigurationType.getCaseSensitive() == null || usernameConfigurationType.getCaseSensitive().equals(getCaseSensitive()) != null;
    }
}
