package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class ConfirmDeviceResult implements Serializable {
    private Boolean userConfirmationNecessary;

    public Boolean isUserConfirmationNecessary() {
        return this.userConfirmationNecessary;
    }

    public Boolean getUserConfirmationNecessary() {
        return this.userConfirmationNecessary;
    }

    public void setUserConfirmationNecessary(Boolean bool) {
        this.userConfirmationNecessary = bool;
    }

    public ConfirmDeviceResult withUserConfirmationNecessary(Boolean bool) {
        this.userConfirmationNecessary = bool;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getUserConfirmationNecessary() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UserConfirmationNecessary: ");
            stringBuilder2.append(getUserConfirmationNecessary());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i;
        if (getUserConfirmationNecessary() == null) {
            i = 0;
        } else {
            i = getUserConfirmationNecessary().hashCode();
        }
        return 31 + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ConfirmDeviceResult)) {
            return false;
        }
        ConfirmDeviceResult confirmDeviceResult = (ConfirmDeviceResult) obj;
        if (((confirmDeviceResult.getUserConfirmationNecessary() == null ? 1 : 0) ^ (getUserConfirmationNecessary() == null ? 1 : 0)) != 0) {
            return false;
        }
        return confirmDeviceResult.getUserConfirmationNecessary() == null || confirmDeviceResult.getUserConfirmationNecessary().equals(getUserConfirmationNecessary()) != null;
    }
}
