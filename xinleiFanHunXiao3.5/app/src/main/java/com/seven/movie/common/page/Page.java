package com.seven.movie.common.page;

/* loaded from: classes10.dex */
public final class Page<T> {
    long dataSize;
    T mData;
    int pageCount;
    int pageSize = 10;
    int currentPage = 1;
    int currentDataCount = 0;

    void init() {
        long j = this.dataSize;
        int i = this.pageSize;
        int i2 = (int) (j / i);
        if (j % i == 0) {
            this.pageCount = i2;
        } else {
            this.pageCount = i2 + 1;
        }
        this.mData = null;
    }

    void reset() {
        this.currentPage = 1;
    }

    void next() {
        this.currentPage++;
    }

    void previous() {
        this.currentPage--;
        if (this.currentPage < 1) {
            this.currentPage = 1;
        }
    }

    public boolean haveNextPage() {
        return this.currentDataCount >= this.pageSize;
    }

    public long getDataSize() {
        return this.dataSize;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public int getPageCount() {
        return this.pageCount;
    }

    public int getCurrentPage() {
        return this.currentPage;
    }

    public int getCurrentDataCount() {
        return this.currentDataCount;
    }

    public void setCurrentDataCount(int i) {
        this.currentDataCount = i;
    }

    public T getData() {
        return this.mData;
    }

    public void setmData(T t) {
        this.mData = t;
    }

    public Page clone() {
        Page page = new Page();
        page.currentPage = this.currentPage;
        page.dataSize = this.dataSize;
        page.mData = this.mData;
        page.pageCount = this.pageCount;
        page.pageSize = this.pageSize;
        return page;
    }
}
