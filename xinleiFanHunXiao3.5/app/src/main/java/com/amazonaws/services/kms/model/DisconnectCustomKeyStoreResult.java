package com.amazonaws.services.kms.model;

import com.alipay.sdk.util.C1047i;
import java.io.Serializable;

/* loaded from: classes7.dex */
public class DisconnectCustomKeyStoreResult implements Serializable {
    public int hashCode() {
        return 1;
    }

    public String toString() {
        return "{" + C1047i.f651d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DisconnectCustomKeyStoreResult)) {
            return false;
        }
        DisconnectCustomKeyStoreResult disconnectCustomKeyStoreResult = (DisconnectCustomKeyStoreResult) obj;
        return true;
    }
}
