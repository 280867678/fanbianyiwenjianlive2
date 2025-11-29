package com.hex.wanshiwu.v2.nidongde.engine.yaboyule.model.search;

import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yaboyule.model.search.Result */
/* loaded from: classes2.dex */
public class Result {
    public long currentPage;
    public List<Datum> data;
    public String firstPageUrl;
    public long from;
    public long lastPage;
    public String lastPageUrl;
    public String nextPageUrl;
    public String path;
    public long perPage;
    public Object prevPageUrl;

    /* renamed from: to */
    public long f29702to;
    public long total;

    public long getCurrentPage() {
        return this.currentPage;
    }

    public List<Datum> getData() {
        return this.data;
    }

    public String getFirstPageUrl() {
        return this.firstPageUrl;
    }

    public long getFrom() {
        return this.from;
    }

    public long getLastPage() {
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

    public long getPerPage() {
        return this.perPage;
    }

    public Object getPrevPageUrl() {
        return this.prevPageUrl;
    }

    public long getTo() {
        return this.f29702to;
    }

    public long getTotal() {
        return this.total;
    }

    public void setCurrentPage(long j) {
        this.currentPage = j;
    }

    public void setData(List<Datum> list) {
        this.data = list;
    }

    public void setFirstPageUrl(String str) {
        this.firstPageUrl = str;
    }

    public void setFrom(long j) {
        this.from = j;
    }

    public void setLastPage(long j) {
        this.lastPage = j;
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

    public void setPerPage(long j) {
        this.perPage = j;
    }

    public void setPrevPageUrl(Object obj) {
        this.prevPageUrl = obj;
    }

    public void setTo(long j) {
        this.f29702to = j;
    }

    public void setTotal(long j) {
        this.total = j;
    }
}
