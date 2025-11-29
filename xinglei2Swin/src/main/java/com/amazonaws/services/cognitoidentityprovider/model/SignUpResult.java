package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class SignUpResult implements Serializable {
    private CodeDeliveryDetailsType codeDeliveryDetails;
    private Boolean userConfirmed;
    private String userSub;

    public Boolean isUserConfirmed() {
        return this.userConfirmed;
    }

    public Boolean getUserConfirmed() {
        return this.userConfirmed;
    }

    public void setUserConfirmed(Boolean bool) {
        this.userConfirmed = bool;
    }

    public SignUpResult withUserConfirmed(Boolean bool) {
        this.userConfirmed = bool;
        return this;
    }

    public CodeDeliveryDetailsType getCodeDeliveryDetails() {
        return this.codeDeliveryDetails;
    }

    public void setCodeDeliveryDetails(CodeDeliveryDetailsType codeDeliveryDetailsType) {
        this.codeDeliveryDetails = codeDeliveryDetailsType;
    }

    public SignUpResult withCodeDeliveryDetails(CodeDeliveryDetailsType codeDeliveryDetailsType) {
        this.codeDeliveryDetails = codeDeliveryDetailsType;
        return this;
    }

    public String getUserSub() {
        return this.userSub;
    }

    public void setUserSub(String str) {
        this.userSub = str;
    }

    public SignUpResult withUserSub(String str) {
        this.userSub = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getUserConfirmed() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserConfirmed: ");
            stringBuilder2.append(getUserConfirmed());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getCodeDeliveryDetails() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CodeDeliveryDetails: ");
            stringBuilder2.append(getCodeDeliveryDetails());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getUserSub() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserSub: ");
            stringBuilder2.append(getUserSub());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((getUserConfirmed() == null ? 0 : getUserConfirmed().hashCode()) + 31) * 31) + (getCodeDeliveryDetails() == null ? 0 : getCodeDeliveryDetails().hashCode())) * 31;
        if (getUserSub() != null) {
            i = getUserSub().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SignUpResult)) {
            return false;
        }
        SignUpResult signUpResult = (SignUpResult) obj;
        if (((signUpResult.getUserConfirmed() == null ? 1 : 0) ^ (getUserConfirmed() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (signUpResult.getUserConfirmed() != null && !signUpResult.getUserConfirmed().equals(getUserConfirmed())) {
            return false;
        }
        if (((signUpResult.getCodeDeliveryDetails() == null ? 1 : 0) ^ (getCodeDeliveryDetails() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (signUpResult.getCodeDeliveryDetails() != null && !signUpResult.getCodeDeliveryDetails().equals(getCodeDeliveryDetails())) {
            return false;
        }
        if (((signUpResult.getUserSub() == null ? 1 : 0) ^ (getUserSub() == null ? 1 : 0)) != 0) {
            return false;
        }
        return signUpResult.getUserSub() == null || signUpResult.getUserSub().equals(getUserSub()) != null;
    }
}
