package com.amazonaws.mobileconnectors.cognito;

import java.util.Date;

public final class DatasetMetadata {
    private final Date creationDate;
    private final String datasetName;
    private final String lastModifiedBy;
    private final Date lastModifiedDate;
    private final long recordCount;
    private final long storageSizeBytes;

    public static final class Builder {
        private Date creationDate;
        private final String datasetName;
        private String lastModifiedBy;
        private Date lastModifiedDate;
        private long recordCount;
        private long storageSizeBytes;

        public Builder(String str) {
            this.datasetName = str;
        }

        public Builder creationDate(Date date) {
            this.creationDate = date;
            return this;
        }

        public Builder lastModifiedDate(Date date) {
            this.lastModifiedDate = date;
            return this;
        }

        public Builder lastModifiedBy(String str) {
            this.lastModifiedBy = str;
            return this;
        }

        public Builder storageSizeBytes(long j) {
            if (j >= 0) {
                this.storageSizeBytes = j;
                return this;
            }
            throw new IllegalArgumentException("Storage size can't be negative");
        }

        public Builder recordCount(long j) {
            if (j >= 0) {
                this.recordCount = j;
                return this;
            }
            throw new IllegalArgumentException("Number of records can't be negative");
        }

        public DatasetMetadata build() {
            return new DatasetMetadata();
        }
    }

    public String getDatasetName() {
        return this.datasetName;
    }

    public Date getCreationDate() {
        return new Date(this.creationDate.getTime());
    }

    public Date getLastModifiedDate() {
        return new Date(this.lastModifiedDate.getTime());
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public long getStorageSizeBytes() {
        return this.storageSizeBytes;
    }

    public long getRecordCount() {
        return this.recordCount;
    }

    private DatasetMetadata(Builder builder) {
        this.datasetName = builder.datasetName;
        this.lastModifiedBy = builder.lastModifiedBy;
        this.creationDate = builder.creationDate == null ? new Date(0) : new Date(builder.creationDate.getTime());
        this.lastModifiedDate = builder.lastModifiedDate == null ? new Date() : new Date(builder.lastModifiedDate.getTime());
        this.storageSizeBytes = builder.storageSizeBytes;
        this.recordCount = builder.recordCount;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("dataset_name:[");
        stringBuilder.append(this.datasetName);
        String str = "],";
        stringBuilder.append(str);
        stringBuilder.append("creation_date:[");
        stringBuilder.append(this.creationDate);
        stringBuilder.append(str);
        stringBuilder.append("last_modified_date:[");
        stringBuilder.append(this.lastModifiedDate);
        stringBuilder.append(str);
        stringBuilder.append("last_modified_by:[");
        stringBuilder.append(this.lastModifiedBy);
        stringBuilder.append(str);
        stringBuilder.append("storage_size_bytes:[");
        stringBuilder.append(this.storageSizeBytes);
        stringBuilder.append(str);
        stringBuilder.append("record_count:[");
        stringBuilder.append(this.recordCount);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
