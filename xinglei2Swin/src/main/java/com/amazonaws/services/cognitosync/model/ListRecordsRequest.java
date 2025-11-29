package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.i;
import com.amazonaws.AmazonWebServiceRequest;
import java.io.Serializable;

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
        if (getLastSyncCount() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("LastSyncCount: ");
            stringBuilder2.append(getLastSyncCount());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getNextToken() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("NextToken: ");
            stringBuilder2.append(getNextToken());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getMaxResults() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("MaxResults: ");
            stringBuilder2.append(getMaxResults());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getSyncSessionToken() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("SyncSessionToken: ");
            stringBuilder2.append(getSyncSessionToken());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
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
        if (((listRecordsRequest.getIdentityPoolId() == null ? 1 : 0) ^ (getIdentityPoolId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (listRecordsRequest.getIdentityPoolId() != null && !listRecordsRequest.getIdentityPoolId().equals(getIdentityPoolId())) {
            return false;
        }
        if (((listRecordsRequest.getIdentityId() == null ? 1 : 0) ^ (getIdentityId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (listRecordsRequest.getIdentityId() != null && !listRecordsRequest.getIdentityId().equals(getIdentityId())) {
            return false;
        }
        if (((listRecordsRequest.getDatasetName() == null ? 1 : 0) ^ (getDatasetName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (listRecordsRequest.getDatasetName() != null && !listRecordsRequest.getDatasetName().equals(getDatasetName())) {
            return false;
        }
        if (((listRecordsRequest.getLastSyncCount() == null ? 1 : 0) ^ (getLastSyncCount() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (listRecordsRequest.getLastSyncCount() != null && !listRecordsRequest.getLastSyncCount().equals(getLastSyncCount())) {
            return false;
        }
        if (((listRecordsRequest.getNextToken() == null ? 1 : 0) ^ (getNextToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (listRecordsRequest.getNextToken() != null && !listRecordsRequest.getNextToken().equals(getNextToken())) {
            return false;
        }
        if (((listRecordsRequest.getMaxResults() == null ? 1 : 0) ^ (getMaxResults() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (listRecordsRequest.getMaxResults() != null && !listRecordsRequest.getMaxResults().equals(getMaxResults())) {
            return false;
        }
        if (((listRecordsRequest.getSyncSessionToken() == null ? 1 : 0) ^ (getSyncSessionToken() == null ? 1 : 0)) != 0) {
            return false;
        }
        return listRecordsRequest.getSyncSessionToken() == null || listRecordsRequest.getSyncSessionToken().equals(getSyncSessionToken()) != null;
    }
}
