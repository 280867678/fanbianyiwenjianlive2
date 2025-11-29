package com.amazonaws.mobileconnectors.cognito;

import com.amazonaws.mobileconnectors.cognito.internal.util.StringUtils;
import java.util.Date;

public final class Record {
    private final Date deviceLastModifiedDate;
    private final String key;
    private final String lastModifiedBy;
    private final Date lastModifiedDate;
    private final boolean modified;
    private final long syncCount;
    private final String value;

    public static final class Builder {
        private Date deviceLastModifiedDate;
        private final String key;
        private String lastModifiedBy;
        private Date lastModifiedDate;
        private boolean modified;
        private long syncCount;
        private String value;

        public Builder(String str) {
            if (StringUtils.isEmpty(str)) {
                throw new IllegalArgumentException("key can't be empty");
            }
            this.key = str;
        }

        public Builder value(String str) {
            this.value = str;
            return this;
        }

        public Builder syncCount(long j) {
            if (j >= 0) {
                this.syncCount = j;
                return this;
            }
            throw new IllegalArgumentException("sync count can't be negative");
        }

        public Builder lastModifiedDate(Date date) {
            this.lastModifiedDate = date;
            return this;
        }

        public Builder lastModifiedBy(String str) {
            this.lastModifiedBy = str;
            return this;
        }

        public Builder deviceLastModifiedDate(Date date) {
            this.deviceLastModifiedDate = date;
            return this;
        }

        public Builder modified(boolean z) {
            this.modified = z;
            return this;
        }

        public Record build() {
            return new Record();
        }
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public long getSyncCount() {
        return this.syncCount;
    }

    public Date getLastModifiedDate() {
        return new Date(this.lastModifiedDate.getTime());
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public Date getDeviceLastModifiedDate() {
        return new Date(this.deviceLastModifiedDate.getTime());
    }

    public boolean isModified() {
        return this.modified;
    }

    public boolean isDeleted() {
        return this.value == null;
    }

    private Record(Builder builder) {
        this.key = builder.key;
        this.value = builder.value;
        this.syncCount = builder.syncCount;
        this.lastModifiedDate = builder.lastModifiedDate == null ? new Date() : new Date(builder.lastModifiedDate.getTime());
        this.lastModifiedBy = builder.lastModifiedBy;
        this.deviceLastModifiedDate = builder.deviceLastModifiedDate == null ? new Date() : new Date(builder.deviceLastModifiedDate.getTime());
        this.modified = builder.modified;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("key:[");
        stringBuilder.append(this.key);
        String str = "],";
        stringBuilder.append(str);
        stringBuilder.append("value:[");
        stringBuilder.append(this.value);
        stringBuilder.append(str);
        stringBuilder.append("sync_count:[");
        stringBuilder.append(this.syncCount);
        stringBuilder.append(str);
        stringBuilder.append("last_modified_date:[");
        stringBuilder.append(this.lastModifiedDate);
        stringBuilder.append(str);
        String str2 = "last_modified_by:[";
        stringBuilder.append(str2);
        stringBuilder.append(this.lastModifiedBy);
        stringBuilder.append(str);
        stringBuilder.append("device_last_modified_date:[");
        stringBuilder.append(this.deviceLastModifiedDate);
        stringBuilder.append(str);
        stringBuilder.append(str2);
        stringBuilder.append(this.lastModifiedBy);
        stringBuilder.append(str);
        stringBuilder.append("is_modified:[");
        stringBuilder.append(this.modified);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
