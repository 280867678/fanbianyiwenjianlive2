package com.seven.movie.commonservice.api;

/* loaded from: classes10.dex */
public class BasePageReq<T> extends BaseReq<T> {
    private int currentPage = 1;
    private int pageSize = 10;

    public int getCurrentPage() {
        return this.currentPage;
    }

    public void setCurrentPage(int i) {
        this.currentPage = i;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public void reset(int i) {
        this.currentPage = i;
    }

    public void next() {
        this.currentPage++;
    }

    public void previous() {
        this.currentPage--;
        if (this.currentPage < 0) {
            this.currentPage = 0;
        }
    }
}
