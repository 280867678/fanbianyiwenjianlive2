package com.amazonaws.services.kms.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

/* loaded from: classes6.dex */
public class ConnectCustomKeyStoreResult implements Serializable {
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
        if (obj == null || !(obj instanceof ConnectCustomKeyStoreResult)) {
            return false;
        }
        ConnectCustomKeyStoreResult connectCustomKeyStoreResult = (ConnectCustomKeyStoreResult) obj;
        return true;
    }
}
