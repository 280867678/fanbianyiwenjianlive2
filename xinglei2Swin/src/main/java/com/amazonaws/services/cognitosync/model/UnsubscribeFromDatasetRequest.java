package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

public class UnsubscribeFromDatasetRequest extends AmazonWebServiceRequest implements Serializable {
    private String datasetName;
    private String deviceId;
    private String identityId;
    private String identityPoolId;

    public String getIdentityPoolId() {
        return this.identityPoolId;
    }

    public void setIdentityPoolId(String str) {
        this.identityPoolId = str;
    }

    public UnsubscribeFromDatasetRequest withIdentityPoolId(String str) {
        this.identityPoolId = str;
        return this;
    }

    public String getIdentityId() {
        return this.identityId;
    }

    public void setIdentityId(String str) {
        this.identityId = str;
    }

    public UnsubscribeFromDatasetRequest withIdentityId(String str) {
        this.identityId = str;
        return this;
    }

    public String getDatasetName() {
        return this.datasetName;
    }

    public void setDatasetName(String str) {
        this.datasetName = str;
    }

    public UnsubscribeFromDatasetRequest withDatasetName(String str) {
        this.datasetName = str;
        return this;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public UnsubscribeFromDatasetRequest withDeviceId(String str) {
        this.deviceId = str;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getIdentityPoolId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdentityPoolId: ");
            stringBuilder2.append(getIdentityPoolId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getIdentityId() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IdentityId: ");
            stringBuilder2.append(getIdentityId());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDatasetName() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DatasetName: ");
            stringBuilder2.append(getDatasetName());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDeviceId() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DeviceId: ");
            stringBuilder2.append(getDeviceId());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((getIdentityPoolId() == null ? 0 : getIdentityPoolId().hashCode()) + 31) * 31) + (getIdentityId() == null ? 0 : getIdentityId().hashCode())) * 31) + (getDatasetName() == null ? 0 : getDatasetName().hashCode())) * 31;
        if (getDeviceId() != null) {
            i = getDeviceId().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UnsubscribeFromDatasetRequest)) {
            return false;
        }
        UnsubscribeFromDatasetRequest unsubscribeFromDatasetRequest = (UnsubscribeFromDatasetRequest) obj;
        if (((unsubscribeFromDatasetRequest.getIdentityPoolId() == null ? 1 : 0) ^ (getIdentityPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (unsubscribeFromDatasetRequest.getIdentityPoolId() != null && !unsubscribeFromDatasetRequest.getIdentityPoolId().equals(getIdentityPoolId())) {
            return false;
        }
        if (((unsubscribeFromDatasetRequest.getIdentityId() == null ? 1 : 0) ^ (getIdentityId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (unsubscribeFromDatasetRequest.getIdentityId() != null && !unsubscribeFromDatasetRequest.getIdentityId().equals(getIdentityId())) {
            return false;
        }
        if (((unsubscribeFromDatasetRequest.getDatasetName() == null ? 1 : 0) ^ (getDatasetName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (unsubscribeFromDatasetRequest.getDatasetName() != null && !unsubscribeFromDatasetRequest.getDatasetName().equals(getDatasetName())) {
            return false;
        }
        if (((unsubscribeFromDatasetRequest.getDeviceId() == null ? 1 : 0) ^ (getDeviceId() == null ? 1 : 0)) != 0) {
            return false;
        }
        return unsubscribeFromDatasetRequest.getDeviceId() == null || unsubscribeFromDatasetRequest.getDeviceId().equals(getDeviceId()) != null;
    }
}
