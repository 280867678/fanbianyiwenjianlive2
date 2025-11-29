package com.amazonaws.mobileconnectors.cognito;

import com.amazonaws.mobileconnectors.cognito.Record.Builder;
import java.util.Date;

public class SyncConflict {
    private final String key;
    private final Record localRecord;
    private final Record remoteRecord;

    public SyncConflict(Record record, Record record2) {
        if (record == null || record2 == null) {
            throw new IllegalArgumentException("record can't be null");
        } else if (record.getKey().equals(record2.getKey())) {
            this.key = record.getKey();
            this.remoteRecord = record;
            this.localRecord = record2;
        } else {
            throw new IllegalArgumentException("the keys of remote record and local record don't match");
        }
    }

    public String getKey() {
        return this.key;
    }

    public Record getRemoteRecord() {
        return this.remoteRecord;
    }

    public Record getLocalRecord() {
        return this.localRecord;
    }

    public Record resolveWithRemoteRecord() {
        return new Builder(this.key).value(this.remoteRecord.getValue()).syncCount(this.remoteRecord.getSyncCount()).lastModifiedDate(this.remoteRecord.getLastModifiedDate()).lastModifiedBy(this.remoteRecord.getLastModifiedBy()).deviceLastModifiedDate(this.remoteRecord.getDeviceLastModifiedDate()).modified(false).build();
    }

    public Record resolveWithLocalRecord() {
        return new Builder(this.key).value(this.localRecord.getValue()).syncCount(this.remoteRecord.getSyncCount()).lastModifiedDate(this.localRecord.getLastModifiedDate()).lastModifiedBy(this.localRecord.getLastModifiedBy()).deviceLastModifiedDate(this.localRecord.getDeviceLastModifiedDate()).modified(true).build();
    }

    public Record resolveWithValue(String str) {
        Date date = new Date();
        return new Builder(this.key).value(str).syncCount(this.remoteRecord.getSyncCount()).lastModifiedDate(date).lastModifiedBy(this.localRecord.getLastModifiedBy()).deviceLastModifiedDate(date).modified(true).build();
    }

    public Record resolveWithLastWriterWins() {
        return this.remoteRecord.getLastModifiedDate().after(this.localRecord.getLastModifiedDate()) ? resolveWithRemoteRecord() : resolveWithLocalRecord();
    }
}
