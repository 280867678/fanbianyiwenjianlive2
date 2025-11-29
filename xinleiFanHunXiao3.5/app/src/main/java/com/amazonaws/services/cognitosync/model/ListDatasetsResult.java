package com.amazonaws.services.cognitosync.model;

import com.alipay.sdk.util.C1047i;
import com.amazonaws.internal.ListWithAutoConstructFlag;
import com.seven.movie.commonres.utils.CommonUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public class ListDatasetsResult implements Serializable {
    private Integer count;
    private ListWithAutoConstructFlag<Dataset> datasets;
    private String nextToken;

    public List<Dataset> getDatasets() {
        if (this.datasets == null) {
            this.datasets = new ListWithAutoConstructFlag<>();
            this.datasets.setAutoConstruct(true);
        }
        return this.datasets;
    }

    public void setDatasets(Collection<Dataset> collection) {
        if (collection == null) {
            this.datasets = null;
            return;
        }
        ListWithAutoConstructFlag<Dataset> listWithAutoConstructFlag = new ListWithAutoConstructFlag<>(collection.size());
        listWithAutoConstructFlag.addAll(collection);
        this.datasets = listWithAutoConstructFlag;
    }

    public ListDatasetsResult withDatasets(Dataset... datasetArr) {
        if (getDatasets() == null) {
            setDatasets(new ArrayList(datasetArr.length));
        }
        for (Dataset dataset : datasetArr) {
            getDatasets().add(dataset);
        }
        return this;
    }

    public ListDatasetsResult withDatasets(Collection<Dataset> collection) {
        if (collection == null) {
            this.datasets = null;
        } else {
            ListWithAutoConstructFlag<Dataset> listWithAutoConstructFlag = new ListWithAutoConstructFlag<>(collection.size());
            listWithAutoConstructFlag.addAll(collection);
            this.datasets = listWithAutoConstructFlag;
        }
        return this;
    }

    public Integer getCount() {
        return this.count;
    }

    public void setCount(Integer num) {
        this.count = num;
    }

    public ListDatasetsResult withCount(Integer num) {
        this.count = num;
        return this;
    }

    public String getNextToken() {
        return this.nextToken;
    }

    public void setNextToken(String str) {
        this.nextToken = str;
    }

    public ListDatasetsResult withNextToken(String str) {
        this.nextToken = str;
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (getDatasets() != null) {
            sb.append("Datasets: " + getDatasets() + CommonUtils.COMMA_STR);
        }
        if (getCount() != null) {
            sb.append("Count: " + getCount() + CommonUtils.COMMA_STR);
        }
        if (getNextToken() != null) {
            sb.append("NextToken: " + getNextToken());
        }
        sb.append(C1047i.f651d);
        return sb.toString();
    }

    public int hashCode() {
        int i = 0;
        int hashCode = ((((getDatasets() == null ? 0 : getDatasets().hashCode()) + 31) * 31) + (getCount() == null ? 0 : getCount().hashCode())) * 31;
        if (getNextToken() != null) {
            i = getNextToken().hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListDatasetsResult)) {
            return false;
        }
        ListDatasetsResult listDatasetsResult = (ListDatasetsResult) obj;
        if ((listDatasetsResult.getDatasets() == null) ^ (getDatasets() == null)) {
            return false;
        }
        if (listDatasetsResult.getDatasets() != null && !listDatasetsResult.getDatasets().equals(getDatasets())) {
            return false;
        }
        if ((listDatasetsResult.getCount() == null) ^ (getCount() == null)) {
            return false;
        }
        if (listDatasetsResult.getCount() != null && !listDatasetsResult.getCount().equals(getCount())) {
            return false;
        }
        if ((listDatasetsResult.getNextToken() == null) ^ (getNextToken() == null)) {
            return false;
        }
        return listDatasetsResult.getNextToken() == null || listDatasetsResult.getNextToken().equals(getNextToken());
    }
}
