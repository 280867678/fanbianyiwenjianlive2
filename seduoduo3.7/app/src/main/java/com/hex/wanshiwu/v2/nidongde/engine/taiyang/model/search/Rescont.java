package com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.search;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.search.Rescont */
/* loaded from: classes2.dex */
public class Rescont {
    @SerializedName("current_page")
    public Long currentPage;
    @Expose
    public List<Datum> data;
    @SerializedName("first_page_url")
    public String firstPageUrl;
    @Expose
    public Long from;
    @SerializedName("last_page")
    public Long lastPage;
    @SerializedName("last_page_url")
    public String lastPageUrl;
    @SerializedName("next_page_url")
    public String nextPageUrl;
    @Expose
    public String path;
    @SerializedName("per_page")
    public Long perPage;
    @SerializedName("prev_page_url")
    public String prevPageUrl;
    @Expose

    /* renamed from: to */
    public Long f29674to;
    @Expose
    public Long total;

    public Long getCurrentPage() {
        return this.currentPage;
    }

    public List<Datum> getData() {
        return this.data;
    }

    public String getFirstPageUrl() {
        return this.firstPageUrl;
    }

    public Long getFrom() {
        return this.from;
    }

    public Long getLastPage() {
        return this.lastPage;
    }

    public String getLastPageUrl() {
        return this.lastPageUrl;
    }

    public String getNextPageUrl() {
        return this.nextPageUrl;
    }

    public String getPath() {
        return this.path;
    }

    public Long getPerPage() {
        return this.perPage;
    }

    public String getPrevPageUrl() {
        return this.prevPageUrl;
    }

    public Long getTo() {
        return this.f29674to;
    }

    public Long getTotal() {
        return this.total;
    }

    public void setCurrentPage(Long l) {
        this.currentPage = l;
    }

    public void setData(List<Datum> list) {
        this.data = list;
    }

    public void setFirstPageUrl(String str) {
        this.firstPageUrl = str;
    }

    public void setFrom(Long l) {
        this.from = l;
    }

    public void setLastPage(Long l) {
        this.lastPage = l;
    }

    public void setLastPageUrl(String str) {
        this.lastPageUrl = str;
    }

    public void setNextPageUrl(String str) {
        this.nextPageUrl = str;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setPerPage(Long l) {
        this.perPage = l;
    }

    public void setPrevPageUrl(String str) {
        this.prevPageUrl = str;
    }

    public void setTo(Long l) {
        this.f29674to = l;
    }

    public void setTotal(Long l) {
        this.total = l;
    }
}
