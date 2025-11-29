package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class GetUICustomizationResult implements Serializable {
    private UICustomizationType uICustomization;

    public UICustomizationType getUICustomization() {
        return this.uICustomization;
    }

    public void setUICustomization(UICustomizationType uICustomizationType) {
        this.uICustomization = uICustomizationType;
    }

    public GetUICustomizationResult withUICustomization(UICustomizationType uICustomizationType) {
        this.uICustomization = uICustomizationType;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getUICustomization() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UICustomization: ");
            stringBuilder2.append(getUICustomization());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getUICustomization() == null ? 0 : getUICustomization().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof GetUICustomizationResult)) {
            return false;
        }
        GetUICustomizationResult getUICustomizationResult = (GetUICustomizationResult) obj;
        if (((getUICustomizationResult.getUICustomization() == null ? 1 : 0) ^ (getUICustomization() == null ? 1 : 0)) != 0) {
            return false;
        }
        return getUICustomizationResult.getUICustomization() == null || getUICustomizationResult.getUICustomization().equals(getUICustomization()) != null;
    }
}
