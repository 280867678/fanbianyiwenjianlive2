package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.C1047i;
import com.amazonaws.internal.ListWithAutoConstructFlag;
import com.seven.movie.commonres.utils.CommonUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public class ListRecordsResult implements Serializable {
    private Integer count;
    private Boolean datasetDeletedAfterRequestedSyncCount;
    private Boolean datasetExists;
    private Long datasetSyncCount;
    private String lastModifiedBy;
    private ListWithAutoConstructFlag<String> mergedDatasetNames;
    private String nextToken;
    private ListWithAutoConstructFlag<Record> records;
    private String syncSessionToken;

    public List<Record> getRecords() {
        if (this.records == null) {
            this.records = new ListWithAutoConstructFlag<>();
            this.records.setAutoConstruct(true);
        }
        return this.records;
    }

    public void setRecords(Collection<Record> collection) {
        if (collection == null) {
            this.records = null;
            return;
        }
        ListWithAutoConstructFlag<Record> listWithAutoConstructFlag = new ListWithAutoConstructFlag<>(collection.size());
        listWithAutoConstructFlag.addAll(collection);
        this.records = listWithAutoConstructFlag;
    }

    public ListRecordsResult withRecords(Record... recordArr) {
        if (getRecords() == null) {
            setRecords(new ArrayList(recordArr.length));
        }
        for (Record record : recordArr) {
            getRecords().add(record);
        }
        return this;
    }

    public ListRecordsResult withRecords(Collection<Record> collection) {
        if (collection == null) {
            this.records = null;
        } else {
            ListWithAutoConstructFlag<Record> listWithAutoConstructFlag = new ListWithAutoConstructFlag<>(collection.size());
            listWithAutoConstructFlag.addAll(collection);
            this.records = listWithAutoConstructFlag;
        }
        return this;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public ListRecordsResult withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public Integer getCount() {
        return this.count;
    }

    public void setCount(Integer num) {
        this.count = num;
    }

    public ListRecordsResult withCount(Integer num) {
        this.count = num;
        return this;
    }

    public Long getDatasetSyncCount() {
        return this.datasetSyncCount;
    }

    public void setDatasetSyncCount(Long l) {
        this.datasetSyncCount = l;
    }

    public ListRecordsResult withDatasetSyncCount(Long l) {
        this.datasetSyncCount = l;
        return this;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public void setLastModifiedBy(String str) {
        this.lastModifiedBy = str;
    }

    public ListRecordsResult withLastModifiedBy(String str) {
        this.lastModifiedBy = str;
        return this;
    }

    public List<String> getMergedDatasetNames() {
        if (this.mergedDatasetNames == null) {
            this.mergedDatasetNames = new ListWithAutoConstructFlag<>();
            this.mergedDatasetNames.setAutoConstruct(true);
        }
        return this.mergedDatasetNames;
    }

    public void setMergedDatasetNames(Collection<String> collection) {
        if (collection == null) {
            this.mergedDatasetNames = null;
            return;
        }
        ListWithAutoConstructFlag<String> listWithAutoConstructFlag = new ListWithAutoConstructFlag<>(collection.size());
        listWithAutoConstructFlag.addAll(collection);
        this.mergedDatasetNames = listWithAutoConstructFlag;
    }

    public ListRecordsResult withMergedDatasetNames(String... strArr) {
        if (getMergedDatasetNames() == null) {
            setMergedDatasetNames(new ArrayList(strArr.length));
        }
        for (String str : strArr) {
            getMergedDatasetNames().add(str);
        }
        return this;
    }

    public ListRecordsResult withMergedDatasetNames(Collection<String> collection) {
        if (collection == null) {
            this.mergedDatasetNames = null;
        } else {
            ListWithAutoConstructFlag<String> listWithAutoConstructFlag = new ListWithAutoConstructFlag<>(collection.size());
            listWithAutoConstructFlag.addAll(collection);
            this.mergedDatasetNames = listWithAutoConstructFlag;
        }
        return this;
    }

    public Boolean isDatasetExists() {
        return this.datasetExists;
    }

    public void setDatasetExists(Boolean bool) {
        this.datasetExists = bool;
    }

    public ListRecordsResult withDatasetExists(Boolean bool) {
        this.datasetExists = bool;
        return this;
    }

    public Boolean getDatasetExists() {
        return this.datasetExists;
    }

    public Boolean isDatasetDeletedAfterRequestedSyncCount() {
        return this.datasetDeletedAfterRequestedSyncCount;
    }

    public void setDatasetDeletedAfterRequestedSyncCount(Boolean bool) {
        this.datasetDeletedAfterRequestedSyncCount = bool;
    }

    public ListRecordsResult withDatasetDeletedAfterRequestedSyncCount(Boolean bool) {
        this.datasetDeletedAfterRequestedSyncCount = bool;
        return this;
    }

    public Boolean getDatasetDeletedAfterRequestedSyncCount() {
        return this.datasetDeletedAfterRequestedSyncCount;
    }

    public String getSyncSessionToken() {
        return this.syncSessionToken;
    }

    public void setSyncSessionToken(String str) {
        this.syncSessionToken = str;
    }

    public ListRecordsResult withSyncSessionToken(String str) {
        this.syncSessionToken = str;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (getRecords() != null) {
            sb.append("Records: " + getRecords() + CommonUtils.COMMA_STR);
        }
        if (getNextToken() != null) {
            sb.append("NextToken: " + getNextToken() + CommonUtils.COMMA_STR);
        }
        if (getCount() != null) {
            sb.append("Count: " + getCount() + CommonUtils.COMMA_STR);
        }
        if (getDatasetSyncCount() != null) {
            sb.append("DatasetSyncCount: " + getDatasetSyncCount() + CommonUtils.COMMA_STR);
        }
        if (getLastModifiedBy() != null) {
            sb.append("LastModifiedBy: " + getLastModifiedBy() + CommonUtils.COMMA_STR);
        }
        if (getMergedDatasetNames() != null) {
            sb.append("MergedDatasetNames: " + getMergedDatasetNames() + CommonUtils.COMMA_STR);
        }
        if (isDatasetExists() != null) {
            sb.append("DatasetExists: " + isDatasetExists() + CommonUtils.COMMA_STR);
        }
        if (isDatasetDeletedAfterRequestedSyncCount() != null) {
            sb.append("DatasetDeletedAfterRequestedSyncCount: " + isDatasetDeletedAfterRequestedSyncCount() + CommonUtils.COMMA_STR);
        }
        if (getSyncSessionToken() != null) {
            sb.append("SyncSessionToken: " + getSyncSessionToken());
        }
        sb.append(C1047i.f651d);
        return sb.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((((((((getRecords() == null ? 0 : getRecords().hashCode()) + 31) * 31) + (getNextToken() == null ? 0 : getNextToken().hashCode())) * 31) + (getCount() == null ? 0 : getCount().hashCode())) * 31) + (getDatasetSyncCount() == null ? 0 : getDatasetSyncCount().hashCode())) * 31) + (getLastModifiedBy() == null ? 0 : getLastModifiedBy().hashCode())) * 31) + (getMergedDatasetNames() == null ? 0 : getMergedDatasetNames().hashCode())) * 31) + (isDatasetExists() == null ? 0 : isDatasetExists().hashCode())) * 31) + (isDatasetDeletedAfterRequestedSyncCount() == null ? 0 : isDatasetDeletedAfterRequestedSyncCount().hashCode())) * 31;
        if (getSyncSessionToken() != null) {
            i = getSyncSessionToken().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListRecordsResult)) {
            return false;
        }
        ListRecordsResult listRecordsResult = (ListRecordsResult) obj;
        if ((listRecordsResult.getRecords() == null) ^ (getRecords() == null)) {
            return false;
        }
        if (listRecordsResult.getRecords() != null && !listRecordsResult.getRecords().equals(getRecords())) {
            return false;
        }
        if ((listRecordsResult.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        if (listRecordsResult.getNextToken() != null && !listRecordsResult.getNextToken().equals(getNextToken())) {
            return false;
        }
        if ((listRecordsResult.getCount() == null) ^ (getCount() == null)) {
            return false;
        }
        if (listRecordsResult.getCount() != null && !listRecordsResult.getCount().equals(getCount())) {
            return false;
        }
        if ((listRecordsResult.getDatasetSyncCount() == null) ^ (getDatasetSyncCount() == null)) {
            return false;
        }
        if (listRecordsResult.getDatasetSyncCount() != null && !listRecordsResult.getDatasetSyncCount().equals(getDatasetSyncCount())) {
            return false;
        }
        if ((listRecordsResult.getLastModifiedBy() == null) ^ (getLastModifiedBy() == null)) {
            return false;
        }
        if (listRecordsResult.getLastModifiedBy() != null && !listRecordsResult.getLastModifiedBy().equals(getLastModifiedBy())) {
            return false;
        }
        if ((listRecordsResult.getMergedDatasetNames() == null) ^ (getMergedDatasetNames() == null)) {
            return false;
        }
        if (listRecordsResult.getMergedDatasetNames() != null && !listRecordsResult.getMergedDatasetNames().equals(getMergedDatasetNames())) {
            return false;
        }
        if ((listRecordsResult.isDatasetExists() == null) ^ (isDatasetExists() == null)) {
            return false;
        }
        if (listRecordsResult.isDatasetExists() != null && !listRecordsResult.isDatasetExists().equals(isDatasetExists())) {
            return false;
        }
        if ((listRecordsResult.isDatasetDeletedAfterRequestedSyncCount() == null) ^ (isDatasetDeletedAfterRequestedSyncCount() == null)) {
            return false;
        }
        if (listRecordsResult.isDatasetDeletedAfterRequestedSyncCount() != null && !listRecordsResult.isDatasetDeletedAfterRequestedSyncCount().equals(isDatasetDeletedAfterRequestedSyncCount())) {
            return false;
        }
        if ((listRecordsResult.getSyncSessionToken() == null) ^ (getSyncSessionToken() == null)) {
            return false;
        }
        return listRecordsResult.getSyncSessionToken() == null || listRecordsResult.getSyncSessionToken().equals(getSyncSessionToken());
    }
}
