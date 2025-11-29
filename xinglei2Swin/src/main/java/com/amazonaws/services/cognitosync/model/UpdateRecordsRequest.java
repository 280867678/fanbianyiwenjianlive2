package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.internal.ListWithAutoConstructFlag;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class UpdateRecordsRequest extends AmazonWebServiceRequest implements Serializable {
    private String clientContext;
    private String datasetName;
    private String deviceId;
    private String identityId;
    private String identityPoolId;
    private ListWithAutoConstructFlag<RecordPatch> recordPatches;
    private String syncSessionToken;

    public String getIdentityPoolId() {
        return this.identityPoolId;
    }

    public void setIdentityPoolId(String str) {
        this.identityPoolId = str;
    }

    public UpdateRecordsRequest withIdentityPoolId(String str) {
        this.identityPoolId = str;
        return this;
    }

    public String getIdentityId() {
        return this.identityId;
    }

    public void setIdentityId(String str) {
        this.identityId = str;
    }

    public UpdateRecordsRequest withIdentityId(String str) {
        this.identityId = str;
        return this;
    }

    public String getDatasetName() {
        return this.datasetName;
    }

    public void setDatasetName(String str) {
        this.datasetName = str;
    }

    public UpdateRecordsRequest withDatasetName(String str) {
        this.datasetName = str;
        return this;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public UpdateRecordsRequest withDeviceId(String str) {
        this.deviceId = str;
        return this;
    }

    public List<RecordPatch> getRecordPatches() {
        if (this.recordPatches == null) {
            this.recordPatches = new ListWithAutoConstructFlag();
            this.recordPatches.setAutoConstruct(true);
        }
        return this.recordPatches;
    }

    public void setRecordPatches(Collection<RecordPatch> collection) {
        if (collection == null) {
            this.recordPatches = null;
            return;
        }
        ArrayList listWithAutoConstructFlag = new ListWithAutoConstructFlag(collection.size());
        listWithAutoConstructFlag.addAll(collection);
        this.recordPatches = listWithAutoConstructFlag;
    }

    public UpdateRecordsRequest withRecordPatches(RecordPatch... recordPatchArr) {
        if (getRecordPatches() == null) {
            setRecordPatches(new ArrayList(recordPatchArr.length));
        }
        for (Object add : recordPatchArr) {
            getRecordPatches().add(add);
        }
        return this;
    }

    public UpdateRecordsRequest withRecordPatches(Collection<RecordPatch> collection) {
        if (collection == null) {
            this.recordPatches = null;
        } else {
            ArrayList listWithAutoConstructFlag = new ListWithAutoConstructFlag(collection.size());
            listWithAutoConstructFlag.addAll(collection);
            this.recordPatches = listWithAutoConstructFlag;
        }
        return this;
    }

    public String getSyncSessionToken() {
        return this.syncSessionToken;
    }

    public void setSyncSessionToken(String str) {
        this.syncSessionToken = str;
    }

    public UpdateRecordsRequest withSyncSessionToken(String str) {
        this.syncSessionToken = str;
        return this;
    }

    public String getClientContext() {
        return this.clientContext;
    }

    public void setClientContext(String str) {
        this.clientContext = str;
    }

    public UpdateRecordsRequest withClientContext(String str) {
        this.clientContext = str;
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
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getRecordPatches() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("RecordPatches: ");
            stringBuilder2.append(getRecordPatches());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSyncSessionToken() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SyncSessionToken: ");
            stringBuilder2.append(getSyncSessionToken());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getClientContext() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ClientContext: ");
            stringBuilder2.append(getClientContext());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((((getIdentityPoolId() == null ? 0 : getIdentityPoolId().hashCode()) + 31) * 31) + (getIdentityId() == null ? 0 : getIdentityId().hashCode())) * 31) + (getDatasetName() == null ? 0 : getDatasetName().hashCode())) * 31) + (getDeviceId() == null ? 0 : getDeviceId().hashCode())) * 31) + (getRecordPatches() == null ? 0 : getRecordPatches().hashCode())) * 31) + (getSyncSessionToken() == null ? 0 : getSyncSessionToken().hashCode())) * 31;
        if (getClientContext() != null) {
            i = getClientContext().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UpdateRecordsRequest)) {
            return false;
        }
        UpdateRecordsRequest updateRecordsRequest = (UpdateRecordsRequest) obj;
        if (((updateRecordsRequest.getIdentityPoolId() == null ? 1 : 0) ^ (getIdentityPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateRecordsRequest.getIdentityPoolId() != null && !updateRecordsRequest.getIdentityPoolId().equals(getIdentityPoolId())) {
            return false;
        }
        if (((updateRecordsRequest.getIdentityId() == null ? 1 : 0) ^ (getIdentityId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateRecordsRequest.getIdentityId() != null && !updateRecordsRequest.getIdentityId().equals(getIdentityId())) {
            return false;
        }
        if (((updateRecordsRequest.getDatasetName() == null ? 1 : 0) ^ (getDatasetName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateRecordsRequest.getDatasetName() != null && !updateRecordsRequest.getDatasetName().equals(getDatasetName())) {
            return false;
        }
        if (((updateRecordsRequest.getDeviceId() == null ? 1 : 0) ^ (getDeviceId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateRecordsRequest.getDeviceId() != null && !updateRecordsRequest.getDeviceId().equals(getDeviceId())) {
            return false;
        }
        if (((updateRecordsRequest.getRecordPatches() == null ? 1 : 0) ^ (getRecordPatches() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateRecordsRequest.getRecordPatches() != null && !updateRecordsRequest.getRecordPatches().equals(getRecordPatches())) {
            return false;
        }
        if (((updateRecordsRequest.getSyncSessionToken() == null ? 1 : 0) ^ (getSyncSessionToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (updateRecordsRequest.getSyncSessionToken() != null && !updateRecordsRequest.getSyncSessionToken().equals(getSyncSessionToken())) {
            return false;
        }
        if (((updateRecordsRequest.getClientContext() == null ? 1 : 0) ^ (getClientContext() == null ? 1 : 0)) != 0) {
            return false;
        }
        return updateRecordsRequest.getClientContext() == null || updateRecordsRequest.getClientContext().equals(getClientContext()) != null;
    }
}
