package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class ForgotPasswordResult implements Serializable {
    private CodeDeliveryDetailsType codeDeliveryDetails;

    public CodeDeliveryDetailsType getCodeDeliveryDetails() {
        return this.codeDeliveryDetails;
    }

    public void setCodeDeliveryDetails(CodeDeliveryDetailsType codeDeliveryDetailsType) {
        this.codeDeliveryDetails = codeDeliveryDetailsType;
    }

    public ForgotPasswordResult withCodeDeliveryDetails(CodeDeliveryDetailsType codeDeliveryDetailsType) {
        this.codeDeliveryDetails = codeDeliveryDetailsType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getCodeDeliveryDetails() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CodeDeliveryDetails: ");
            stringBuilder2.append(getCodeDeliveryDetails());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getCodeDeliveryDetails() == null ? 0 : getCodeDeliveryDetails().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ForgotPasswordResult)) {
            return false;
        }
        ForgotPasswordResult forgotPasswordResult = (ForgotPasswordResult) obj;
        if (((forgotPasswordResult.getCodeDeliveryDetails() == null ? 1 : 0) ^ (getCodeDeliveryDetails() == null ? 1 : 0)) != 0) {
            return false;
        }
        return forgotPasswordResult.getCodeDeliveryDetails() == null || forgotPasswordResult.getCodeDeliveryDetails().equals(getCodeDeliveryDetails()) != null;
    }
}
