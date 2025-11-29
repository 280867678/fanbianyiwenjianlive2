package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class PasswordPolicyType implements Serializable {
    private Integer minimumLength;
    private Boolean requireLowercase;
    private Boolean requireNumbers;
    private Boolean requireSymbols;
    private Boolean requireUppercase;
    private Integer temporaryPasswordValidityDays;

    public Integer getMinimumLength() {
        return this.minimumLength;
    }

    public void setMinimumLength(Integer num) {
        this.minimumLength = num;
    }

    public PasswordPolicyType withMinimumLength(Integer num) {
        this.minimumLength = num;
        return this;
    }

    public Boolean isRequireUppercase() {
        return this.requireUppercase;
    }

    public Boolean getRequireUppercase() {
        return this.requireUppercase;
    }

    public void setRequireUppercase(Boolean bool) {
        this.requireUppercase = bool;
    }

    public PasswordPolicyType withRequireUppercase(Boolean bool) {
        this.requireUppercase = bool;
        return this;
    }

    public Boolean isRequireLowercase() {
        return this.requireLowercase;
    }

    public Boolean getRequireLowercase() {
        return this.requireLowercase;
    }

    public void setRequireLowercase(Boolean bool) {
        this.requireLowercase = bool;
    }

    public PasswordPolicyType withRequireLowercase(Boolean bool) {
        this.requireLowercase = bool;
        return this;
    }

    public Boolean isRequireNumbers() {
        return this.requireNumbers;
    }

    public Boolean getRequireNumbers() {
        return this.requireNumbers;
    }

    public void setRequireNumbers(Boolean bool) {
        this.requireNumbers = bool;
    }

    public PasswordPolicyType withRequireNumbers(Boolean bool) {
        this.requireNumbers = bool;
        return this;
    }

    public Boolean isRequireSymbols() {
        return this.requireSymbols;
    }

    public Boolean getRequireSymbols() {
        return this.requireSymbols;
    }

    public void setRequireSymbols(Boolean bool) {
        this.requireSymbols = bool;
    }

    public PasswordPolicyType withRequireSymbols(Boolean bool) {
        this.requireSymbols = bool;
        return this;
    }

    public Integer getTemporaryPasswordValidityDays() {
        return this.temporaryPasswordValidityDays;
    }

    public void setTemporaryPasswordValidityDays(Integer num) {
        this.temporaryPasswordValidityDays = num;
    }

    public PasswordPolicyType withTemporaryPasswordValidityDays(Integer num) {
        this.temporaryPasswordValidityDays = num;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getMinimumLength() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MinimumLength: ");
            stringBuilder2.append(getMinimumLength());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getRequireUppercase() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RequireUppercase: ");
            stringBuilder2.append(getRequireUppercase());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getRequireLowercase() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RequireLowercase: ");
            stringBuilder2.append(getRequireLowercase());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getRequireNumbers() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RequireNumbers: ");
            stringBuilder2.append(getRequireNumbers());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getRequireSymbols() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RequireSymbols: ");
            stringBuilder2.append(getRequireSymbols());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getTemporaryPasswordValidityDays() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TemporaryPasswordValidityDays: ");
            stringBuilder2.append(getTemporaryPasswordValidityDays());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((getMinimumLength() == null ? 0 : getMinimumLength().hashCode()) + 31) * 31) + (getRequireUppercase() == null ? 0 : getRequireUppercase().hashCode())) * 31) + (getRequireLowercase() == null ? 0 : getRequireLowercase().hashCode())) * 31) + (getRequireNumbers() == null ? 0 : getRequireNumbers().hashCode())) * 31) + (getRequireSymbols() == null ? 0 : getRequireSymbols().hashCode())) * 31;
        if (getTemporaryPasswordValidityDays() != null) {
            i = getTemporaryPasswordValidityDays().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof PasswordPolicyType)) {
            return false;
        }
        PasswordPolicyType passwordPolicyType = (PasswordPolicyType) obj;
        if (((passwordPolicyType.getMinimumLength() == null ? 1 : 0) ^ (getMinimumLength() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (passwordPolicyType.getMinimumLength() != null && !passwordPolicyType.getMinimumLength().equals(getMinimumLength())) {
            return false;
        }
        if (((passwordPolicyType.getRequireUppercase() == null ? 1 : 0) ^ (getRequireUppercase() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (passwordPolicyType.getRequireUppercase() != null && !passwordPolicyType.getRequireUppercase().equals(getRequireUppercase())) {
            return false;
        }
        if (((passwordPolicyType.getRequireLowercase() == null ? 1 : 0) ^ (getRequireLowercase() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (passwordPolicyType.getRequireLowercase() != null && !passwordPolicyType.getRequireLowercase().equals(getRequireLowercase())) {
            return false;
        }
        if (((passwordPolicyType.getRequireNumbers() == null ? 1 : 0) ^ (getRequireNumbers() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (passwordPolicyType.getRequireNumbers() != null && !passwordPolicyType.getRequireNumbers().equals(getRequireNumbers())) {
            return false;
        }
        if (((passwordPolicyType.getRequireSymbols() == null ? 1 : 0) ^ (getRequireSymbols() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (passwordPolicyType.getRequireSymbols() != null && !passwordPolicyType.getRequireSymbols().equals(getRequireSymbols())) {
            return false;
        }
        if (((passwordPolicyType.getTemporaryPasswordValidityDays() == null ? 1 : 0) ^ (getTemporaryPasswordValidityDays() == null ? 1 : 0)) != 0) {
            return false;
        }
        return passwordPolicyType.getTemporaryPasswordValidityDays() == null || passwordPolicyType.getTemporaryPasswordValidityDays().equals(getTemporaryPasswordValidityDays()) != null;
    }
}
