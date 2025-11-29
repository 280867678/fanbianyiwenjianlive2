package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class UnsubscribeFromDatasetResult implements Serializable {
    public int hashCode() {
        return 1;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UnsubscribeFromDatasetResult)) {
            return false;
        }
        UnsubscribeFromDatasetResult unsubscribeFromDatasetResult = (UnsubscribeFromDatasetResult) obj;
        return true;
    }
}
