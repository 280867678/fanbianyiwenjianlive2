package com.amazonaws.services.cognitoidentityprovider.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class AnalyticsMetadataType implements Serializable {
    private String analyticsEndpointId;

    public String getAnalyticsEndpointId() {
        return this.analyticsEndpointId;
    }

    public void setAnalyticsEndpointId(String str) {
        this.analyticsEndpointId = str;
    }

    public AnalyticsMetadataType withAnalyticsEndpointId(String str) {
        this.analyticsEndpointId = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getAnalyticsEndpointId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("AnalyticsEndpointId: ");
            stringBuilder2.append(getAnalyticsEndpointId());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getAnalyticsEndpointId() == null ? 0 : getAnalyticsEndpointId().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AnalyticsMetadataType)) {
            return false;
        }
        AnalyticsMetadataType analyticsMetadataType = (AnalyticsMetadataType) obj;
        if (((analyticsMetadataType.getAnalyticsEndpointId() == null ? 1 : 0) ^ (getAnalyticsEndpointId() == null ? 1 : 0)) != 0) {
            return false;
        }
        return analyticsMetadataType.getAnalyticsEndpointId() == null || analyticsMetadataType.getAnalyticsEndpointId().equals(getAnalyticsEndpointId()) != null;
    }
}
