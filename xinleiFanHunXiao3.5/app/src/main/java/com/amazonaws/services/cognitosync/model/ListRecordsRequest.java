package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.C1047i;
import com.amazonaws.AmazonWebServiceRequest;
import com.seven.movie.commonres.utils.CommonUtils;
import java.io.Serializable;

/* loaded from: classes.dex */
public class ListRecordsRequest extends AmazonWebServiceRequest implements Serializable {
    private String datasetName;
    private String identityId;
    private String identityPoolId;
    private String lastSyncCount;
    private String maxResults;
    private String nextToken;
    private String syncSessionToken;

    public String getIdentityPoolId() {
        return this.identityPoolId;
    }

    public void setIdentityPoolId(String str) {
        this.identityPoolId = str;
    }

    public ListRecordsRequest withIdentityPoolId(String str) {
        this.identityPoolId = str;
        return this;
    }

    public String getIdentityId() {
        return this.identityId;
    }

    public void setIdentityId(String str) {
        this.identityId = str;
    }

    public ListRecordsRequest withIdentityId(String str) {
        this.identityId = str;
        return this;
    }

    public String getDatasetName() {
        return this.datasetName;
    }

    public void setDatasetName(String str) {
        this.datasetName = str;
    }

    public ListRecordsRequest withDatasetName(String str) {
        this.datasetName = str;
        return this;
    }

    public String getLastSyncCount() {
        return this.lastSyncCount;
    }

    public void setLastSyncCount(String str) {
        this.lastSyncCount = str;
    }

    public ListRecordsRequest withLastSyncCount(String str) {
        this.lastSyncCount = str;
        return this;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public ListRecordsRequest withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public String getMaxResults() {
        return this.maxResults;
    }

    public void setMaxResults(String str) {
        this.maxResults = str;
    }

    public ListRecordsRequest withMaxResults(String str) {
        this.maxResults = str;
        return this;
    }

    public String getSyncSessionToken() {
        return this.syncSessionToken;
    }

    public void setSyncSessionToken(String str) {
        this.syncSessionToken = str;
    }

    public ListRecordsRequest withSyncSessionToken(String str) {
        this.syncSessionToken = str;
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
        if (getLastSyncCount() != null) {
            sb.append("LastSyncCount: " + getLastSyncCount() + CommonUtils.COMMA_STR);
        }
        if (getNextToken() != null) {
            sb.append("NextToken: " + getNextToken() + CommonUtils.COMMA_STR);
        }
        if (getMaxResults() != null) {
            sb.append("MaxResults: " + getMaxResults() + CommonUtils.COMMA_STR);
        }
        if (getSyncSessionToken() != null) {
            sb.append("SyncSessionToken: " + getSyncSessionToken());
        }
        sb.append(C1047i.f651d);
        return sb.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((((getIdentityPoolId() == null ? 0 : getIdentityPoolId().hashCode()) + 31) * 31) + (getIdentityId() == null ? 0 : getIdentityId().hashCode())) * 31) + (getDatasetName() == null ? 0 : getDatasetName().hashCode())) * 31) + (getLastSyncCount() == null ? 0 : getLastSyncCount().hashCode())) * 31) + (getNextToken() == null ? 0 : getNextToken().hashCode())) * 31) + (getMaxResults() == null ? 0 : getMaxResults().hashCode())) * 31;
        if (getSyncSessionToken() != null) {
            i = getSyncSessionToken().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListRecordsRequest)) {
            return false;
        }
        ListRecordsRequest listRecordsRequest = (ListRecordsRequest) obj;
        if ((listRecordsRequest.getIdentityPoolId() == null) ^ (getIdentityPoolId() == null)) {
            return false;
        }
        if (listRecordsRequest.getIdentityPoolId() != null && !listRecordsRequest.getIdentityPoolId().equals(getIdentityPoolId())) {
            return false;
        }
        if ((listRecordsRequest.getIdentityId() == null) ^ (getIdentityId() == null)) {
            return false;
        }
        if (listRecordsRequest.getIdentityId() != null && !listRecordsRequest.getIdentityId().equals(getIdentityId())) {
            return false;
        }
        if ((listRecordsRequest.getDatasetName() == null) ^ (getDatasetName() == null)) {
            return false;
        }
        if (listRecordsRequest.getDatasetName() != null && !listRecordsRequest.getDatasetName().equals(getDatasetName())) {
            return false;
        }
        if ((listRecordsRequest.getLastSyncCount() == null) ^ (getLastSyncCount() == null)) {
            return false;
        }
        if (listRecordsRequest.getLastSyncCount() != null && !listRecordsRequest.getLastSyncCount().equals(getLastSyncCount())) {
            return false;
        }
        if ((listRecordsRequest.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        if (listRecordsRequest.getNextToken() != null && !listRecordsRequest.getNextToken().equals(getNextToken())) {
            return false;
        }
        if ((listRecordsRequest.getMaxResults() == null) ^ (getMaxResults() == null)) {
            return false;
        }
        if (listRecordsRequest.getMaxResults() != null && !listRecordsRequest.getMaxResults().equals(getMaxResults())) {
            return false;
        }
        if ((listRecordsRequest.getSyncSessionToken() == null) ^ (getSyncSessionToken() == null)) {
            return false;
        }
        return listRecordsRequest.getSyncSessionToken() == null || listRecordsRequest.getSyncSessionToken().equals(getSyncSessionToken());
    }
}
