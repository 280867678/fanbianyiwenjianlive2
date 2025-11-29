package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class SoftwareTokenMfaSettingsType implements Serializable {
    private Boolean enabled;
    private Boolean preferredMfa;

    public Boolean isEnabled() {
        return this.enabled;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public SoftwareTokenMfaSettingsType withEnabled(Boolean bool) {
        this.enabled = bool;
        return this;
    }

    public Boolean isPreferredMfa() {
        return this.preferredMfa;
    }

    public Boolean getPreferredMfa() {
        return this.preferredMfa;
    }

    public void setPreferredMfa(Boolean bool) {
        this.preferredMfa = bool;
    }

    public SoftwareTokenMfaSettingsType withPreferredMfa(Boolean bool) {
        this.preferredMfa = bool;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getEnabled() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Enabled: ");
            stringBuilder2.append(getEnabled());
            stringBuilder2.append(",");
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getPreferredMfa() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PreferredMfa: ");
            stringBuilder2.append(getPreferredMfa());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((getEnabled() == null ? 0 : getEnabled().hashCode()) + 31) * 31;
        if (getPreferredMfa() != null) {
            i = getPreferredMfa().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SoftwareTokenMfaSettingsType)) {
            return false;
        }
        SoftwareTokenMfaSettingsType softwareTokenMfaSettingsType = (SoftwareTokenMfaSettingsType) obj;
        if (((softwareTokenMfaSettingsType.getEnabled() == null ? 1 : 0) ^ (getEnabled() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (softwareTokenMfaSettingsType.getEnabled() != null && !softwareTokenMfaSettingsType.getEnabled().equals(getEnabled())) {
            return false;
        }
        if (((softwareTokenMfaSettingsType.getPreferredMfa() == null ? 1 : 0) ^ (getPreferredMfa() == null ? 1 : 0)) != 0) {
            return false;
        }
        return softwareTokenMfaSettingsType.getPreferredMfa() == null || softwareTokenMfaSettingsType.getPreferredMfa().equals(getPreferredMfa()) != null;
    }
}
