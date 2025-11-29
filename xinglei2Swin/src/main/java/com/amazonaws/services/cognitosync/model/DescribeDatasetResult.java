package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.i;
import java.io.Serializable;

public class DescribeDatasetResult implements Serializable {
    private Dataset dataset;

    public Dataset getDataset() {
        return this.dataset;
    }

    public void setDataset(Dataset dataset) {
        this.dataset = dataset;
    }

    public DescribeDatasetResult withDataset(Dataset dataset) {
        this.dataset = dataset;
        return this;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        if (getDataset() != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Dataset: ");
            stringBuilder2.append(getDataset());
            stringBuilder.append(stringBuilder2.toString());
        }
        stringBuilder.append(i.d);
        return stringBuilder.toString();
    }

    public int hashCode() {
        return 31 + (getDataset() == null ? 0 : getDataset().hashCode());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof DescribeDatasetResult)) {
            return false;
        }
        DescribeDatasetResult describeDatasetResult = (DescribeDatasetResult) obj;
        if (((describeDatasetResult.getDataset() == null ? 1 : 0) ^ (getDataset() == null ? 1 : 0)) != 0) {
            return false;
        }
        return describeDatasetResult.getDataset() == null || describeDatasetResult.getDataset().equals(getDataset()) != null;
    }
}
