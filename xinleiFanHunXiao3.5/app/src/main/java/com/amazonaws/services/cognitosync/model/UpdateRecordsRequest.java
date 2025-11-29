package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.C1047i;
import com.amazonaws.AmazonWebServiceRequest;
import com.amazonaws.internal.ListWithAutoConstructFlag;
import com.seven.movie.commonres.utils.CommonUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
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
            this.recordPatches = new ListWithAutoConstructFlag<>();
            this.recordPatches.setAutoConstruct(true);
        }
        return this.recordPatches;
    }

    public void setRecordPatches(Collection<RecordPatch> collection) {
        if (collection == null) {
            this.recordPatches = null;
            return;
        }
        ListWithAutoConstructFlag<RecordPatch> listWithAutoConstructFlag = new ListWithAutoConstructFlag<>(collection.size());
        listWithAutoConstructFlag.addAll(collection);
        this.recordPatches = listWithAutoConstructFlag;
    }

    public UpdateRecordsRequest withRecordPatches(RecordPatch... recordPatchArr) {
        if (getRecordPatches() == null) {
            setRecordPatches(new ArrayList(recordPatchArr.length));
        }
        for (RecordPatch recordPatch : recordPatchArr) {
            getRecordPatches().add(recordPatch);
        }
        return this;
    }

    public UpdateRecordsRequest withRecordPatches(Collection<RecordPatch> collection) {
        if (collection == null) {
            this.recordPatches = null;
        } else {
            ListWithAutoConstructFlag<RecordPatch> listWithAutoConstructFlag = new ListWithAutoConstructFlag<>(collection.size());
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
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (getIdentityPoolId() != null) {
            sb.append("IdentityPoolId: " + getIdentityPoolId() + CommonUtils.COMMA_STR);
        }
        if (getIdentityId() != null) {
            sb.append("IdentityId: " + getIdentityId() + CommonUtils.COMMA_STR);
        }
        if (getDatasetName() != null) {
            sb.append("DatasetName: " + getDatasetName() + CommonUtils.COMMA_STR);
        }
        if (getDeviceId() != null) {
            sb.append("DeviceId: " + getDeviceId() + CommonUtils.COMMA_STR);
        }
        if (getRecordPatches() != null) {
            sb.append("RecordPatches: " + getRecordPatches() + CommonUtils.COMMA_STR);
        }
        if (getSyncSessionToken() != null) {
            sb.append("SyncSessionToken: " + getSyncSessionToken() + CommonUtils.COMMA_STR);
        }
        if (getClientContext() != null) {
            sb.append("ClientContext: " + getClientContext());
        }
        sb.append(C1047i.f651d);
        return sb.toString();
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
        if ((updateRecordsRequest.getIdentityPoolId() == null) ^ (getIdentityPoolId() == null)) {
            return false;
        }
        if (updateRecordsRequest.getIdentityPoolId() != null && !updateRecordsRequest.getIdentityPoolId().equals(getIdentityPoolId())) {
            return false;
        }
        if ((updateRecordsRequest.getIdentityId() == null) ^ (getIdentityId() == null)) {
            return false;
        }
        if (updateRecordsRequest.getIdentityId() != null && !updateRecordsRequest.getIdentityId().equals(getIdentityId())) {
            return false;
        }
        if ((updateRecordsRequest.getDatasetName() == null) ^ (getDatasetName() == null)) {
            return false;
        }
        if (updateRecordsRequest.getDatasetName() != null && !updateRecordsRequest.getDatasetName().equals(getDatasetName())) {
            return false;
        }
        if ((updateRecordsRequest.getDeviceId() == null) ^ (getDeviceId() == null)) {
            return false;
        }
        if (updateRecordsRequest.getDeviceId() != null && !updateRecordsRequest.getDeviceId().equals(getDeviceId())) {
            return false;
        }
        if ((updateRecordsRequest.getRecordPatches() == null) ^ (getRecordPatches() == null)) {
            return false;
        }
        if (updateRecordsRequest.getRecordPatches() != null && !updateRecordsRequest.getRecordPatches().equals(getRecordPatches())) {
            return false;
        }
        if ((updateRecordsRequest.getSyncSessionToken() == null) ^ (getSyncSessionToken() == null)) {
            return false;
        }
        if (updateRecordsRequest.getSyncSessionToken() != null && !updateRecordsRequest.getSyncSessionToken().equals(getSyncSessionToken())) {
            return false;
        }
        if ((updateRecordsRequest.getClientContext() == null) ^ (getClientContext() == null)) {
            return false;
        }
        return updateRecordsRequest.getClientContext() == null || updateRecordsRequest.getClientContext().equals(getClientContext());
    }
}
