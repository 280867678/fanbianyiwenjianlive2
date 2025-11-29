package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.C1047i;
import com.amazonaws.internal.ListWithAutoConstructFlag;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public class UpdateRecordsResult implements Serializable {
    private ListWithAutoConstructFlag<Record> records;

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

    public UpdateRecordsResult withRecords(Record... recordArr) {
        if (getRecords() == null) {
            setRecords(new ArrayList(recordArr.length));
        }
        for (Record record : recordArr) {
            getRecords().add(record);
        }
        return this;
    }

    public UpdateRecordsResult withRecords(Collection<Record> collection) {
        if (collection == null) {
            this.records = null;
        } else {
            ListWithAutoConstructFlag<Record> listWithAutoConstructFlag = new ListWithAutoConstructFlag<>(collection.size());
            listWithAutoConstructFlag.addAll(collection);
            this.records = listWithAutoConstructFlag;
        }
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (getRecords() != null) {
            sb.append("Records: " + getRecords());
        }
        sb.append(C1047i.f651d);
        return sb.toString();
    }

    public int hashCode() {
        return 31 + (getRecords() == null ? 0 : getRecords().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof UpdateRecordsResult)) {
            return false;
        }
        UpdateRecordsResult updateRecordsResult = (UpdateRecordsResult) obj;
        if ((updateRecordsResult.getRecords() == null) ^ (getRecords() == null)) {
            return false;
        }
        return updateRecordsResult.getRecords() == null || updateRecordsResult.getRecords().equals(getRecords());
    }
}
