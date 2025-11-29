package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

/* loaded from: classes.dex */
public class ConfirmForgotPasswordResult implements Serializable {
    public int hashCode() {
        return 1;
    }

    public String toString() {
        return "{" + i.d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ConfirmForgotPasswordResult)) {
            return false;
        }
        ConfirmForgotPasswordResult confirmForgotPasswordResult = (ConfirmForgotPasswordResult) obj;
        return true;
    }
}
