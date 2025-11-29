package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;
import java.util.Date;

public class Dataset implements Serializable {
    private Date creationDate;
    private Long dataStorage;
    private String datasetName;
    private String identityId;
    private String lastModifiedBy;
    private Date lastModifiedDate;
    private Long numRecords;

    public String getIdentityId() {
        return this.identityId;
    }

    public void setIdentityId(String str) {
        this.identityId = str;
    }

    public Dataset withIdentityId(String str) {
        this.identityId = str;
        return this;
    }

    public String getDatasetName() {
        return this.datasetName;
    }

    public void setDatasetName(String str) {
        this.datasetName = str;
    }

    public Dataset withDatasetName(String str) {
        this.datasetName = str;
        return this;
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    public void setCreationDate(Date date) {
        this.creationDate = date;
    }

    public Dataset withCreationDate(Date date) {
        this.creationDate = date;
        return this;
    }

    public Date getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public void setLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
    }

    public Dataset withLastModifiedDate(Date date) {
        this.lastModifiedDate = date;
        return this;
    }

    public String getLastModifiedBy() {
        return this.lastModifiedBy;
    }

    public void setLastModifiedBy(String str) {
        this.lastModifiedBy = str;
    }

    public Dataset withLastModifiedBy(String str) {
        this.lastModifiedBy = str;
        return this;
    }

    public Long getDataStorage() {
        return this.dataStorage;
    }

    public void setDataStorage(Long l) {
        this.dataStorage = l;
    }

    public Dataset withDataStorage(Long l) {
        this.dataStorage = l;
        return this;
    }

    public Long getNumRecords() {
        return this.numRecords;
    }

    public void setNumRecords(Long l) {
        this.numRecords = l;
    }

    public Dataset withNumRecords(Long l) {
        this.numRecords = l;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        String str = ",";
        if (getIdentityId() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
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
        if (getCreationDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CreationDate: ");
            stringBuilder2.append(getCreationDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getLastModifiedDate() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("LastModifiedDate: ");
            stringBuilder2.append(getLastModifiedDate());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getLastModifiedBy() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("LastModifiedBy: ");
            stringBuilder2.append(getLastModifiedBy());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getDataStorage() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("DataStorage: ");
            stringBuilder2.append(getDataStorage());
            stringBuilder2.append(str);
            stringBuilder.append(stringBuilder2.toString());
        }
        if (getNumRecords() != null) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("NumRecords: ");
            stringBuilder2.append(getNumRecords());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((((((((((getIdentityId() == null ? 0 : getIdentityId().hashCode()) + 31) * 31) + (getDatasetName() == null ? 0 : getDatasetName().hashCode())) * 31) + (getCreationDate() == null ? 0 : getCreationDate().hashCode())) * 31) + (getLastModifiedDate() == null ? 0 : getLastModifiedDate().hashCode())) * 31) + (getLastModifiedBy() == null ? 0 : getLastModifiedBy().hashCode())) * 31) + (getDataStorage() == null ? 0 : getDataStorage().hashCode())) * 31;
        if (getNumRecords() != null) {
            i = getNumRecords().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Dataset)) {
            return false;
        }
        Dataset dataset = (Dataset) obj;
        if (((dataset.getIdentityId() == null ? 1 : 0) ^ (getIdentityId() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (dataset.getIdentityId() != null && !dataset.getIdentityId().equals(getIdentityId())) {
            return false;
        }
        if (((dataset.getDatasetName() == null ? 1 : 0) ^ (getDatasetName() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (dataset.getDatasetName() != null && !dataset.getDatasetName().equals(getDatasetName())) {
            return false;
        }
        if (((dataset.getCreationDate() == null ? 1 : 0) ^ (getCreationDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (dataset.getCreationDate() != null && !dataset.getCreationDate().equals(getCreationDate())) {
            return false;
        }
        if (((dataset.getLastModifiedDate() == null ? 1 : 0) ^ (getLastModifiedDate() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (dataset.getLastModifiedDate() != null && !dataset.getLastModifiedDate().equals(getLastModifiedDate())) {
            return false;
        }
        if (((dataset.getLastModifiedBy() == null ? 1 : 0) ^ (getLastModifiedBy() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (dataset.getLastModifiedBy() != null && !dataset.getLastModifiedBy().equals(getLastModifiedBy())) {
            return false;
        }
        if (((dataset.getDataStorage() == null ? 1 : 0) ^ (getDataStorage() == null ? 1 : 0)) != 0) {
            return false;
        }
        if (dataset.getDataStorage() != null && !dataset.getDataStorage().equals(getDataStorage())) {
            return false;
        }
        if (((dataset.getNumRecords() == null ? 1 : 0) ^ (getNumRecords() == null ? 1 : 0)) != 0) {
            return false;
        }
        return dataset.getNumRecords() == null || dataset.getNumRecords().equals(getNumRecords()) != null;
    }
}
