package com.amazonaws.services.cognitoidentity.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class RoleMapping implements Serializable {
    private String ambiguousRoleResolution;
    private RulesConfigurationType rulesConfiguration;
    private String type;

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public RoleMapping withType(String str) {
        this.type = str;
        return this;
    }

    public void setType(RoleMappingType roleMappingType) {
        this.type = roleMappingType.toString();
    }

    public RoleMapping withType(RoleMappingType roleMappingType) {
        this.type = roleMappingType.toString();
        return this;
    }

    public String getAmbiguousRoleResolution() {
        return this.ambiguousRoleResolution;
    }

    public void setAmbiguousRoleResolution(String str) {
        this.ambiguousRoleResolution = str;
    }

    public RoleMapping withAmbiguousRoleResolution(String str) {
        this.ambiguousRoleResolution = str;
        return this;
    }

    public void setAmbiguousRoleResolution(AmbiguousRoleResolutionType ambiguousRoleResolutionType) {
        this.ambiguousRoleResolution = ambiguousRoleResolutionType.toString();
    }

    public RoleMapping withAmbiguousRoleResolution(AmbiguousRoleResolutionType ambiguousRoleResolutionType) {
        this.ambiguousRoleResolution = ambiguousRoleResolutionType.toString();
        return this;
    }

    public RulesConfigurationType getRulesConfiguration() {
        return this.rulesConfiguration;
    }

    public void setRulesConfiguration(RulesConfigurationType rulesConfigurationType) {
        this.rulesConfiguration = rulesConfigurationType;
    }

    public RoleMapping withRulesConfiguration(RulesConfigurationType rulesConfigurationType) {
        this.rulesConfiguration = rulesConfigurationType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getType() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Type: ");
            stringBuilder2.append(getType());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getAmbiguousRoleResolution() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AmbiguousRoleResolution: ");
            stringBuilder2.append(getAmbiguousRoleResolution());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getRulesConfiguration() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RulesConfiguration: ");
            stringBuilder2.append(getRulesConfiguration());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        int i2 = 0;
        int hashCode = ((getType() == null ? 0 : getType().hashCode()) + 31) * 31;
        if (getAmbiguousRoleResolution() == null) {
            i = 0;
        } else {
            i = getAmbiguousRoleResolution().hashCode();
        }
        hashCode = (hashCode + i) * 31;
        if (getRulesConfiguration() != null) {
            i2 = getRulesConfiguration().hashCode();
        }
        return hashCode + i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof RoleMapping)) {
            return false;
        }
        RoleMapping roleMapping = (RoleMapping) obj;
        if (((roleMapping.getType() == null ? 1 : 0) ^ (getType() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (roleMapping.getType() != null && !roleMapping.getType().equals(getType())) {
            return false;
        }
        if (((roleMapping.getAmbiguousRoleResolution() == null ? 1 : 0) ^ (getAmbiguousRoleResolution() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (roleMapping.getAmbiguousRoleResolution() != null && !roleMapping.getAmbiguousRoleResolution().equals(getAmbiguousRoleResolution())) {
            return false;
        }
        if (((roleMapping.getRulesConfiguration() == null ? 1 : 0) ^ (getRulesConfiguration() == null ? 1 : 0)) != 0) {
            return false;
        }
        return roleMapping.getRulesConfiguration() == null || roleMapping.getRulesConfiguration().equals(getRulesConfiguration()) != null;
    }
}
