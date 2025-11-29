package com.seven.movie.commonservice.api;

/* loaded from: classes10.dex */
public class BasePageRep<T> extends BaseRep<T> {
    private int currentPage;
    private int pageSize;
    private int totalCount;
    private int totalPage;

    @Override // com.seven.movie.commonservice.api.BaseRep
    public int getCurrentPage() {
        return this.currentPage;
    }

    @Override // com.seven.movie.commonservice.api.BaseRep
    public void setCurrentPage(int i) {
        this.currentPage = i;
    }

    @Override // com.seven.movie.commonservice.api.BaseRep
    public int getPageSize() {
        return this.pageSize;
    }

    @Override // com.seven.movie.commonservice.api.BaseRep
    public void setPageSize(int i) {
        this.pageSize = i;
    }

    @Override // com.seven.movie.commonservice.api.BaseRep
    public int getTotalCount() {
        return this.totalCount;
    }

    @Override // com.seven.movie.commonservice.api.BaseRep
    public void setTotalCount(int i) {
        this.totalCount = i;
    }

    @Override // com.seven.movie.commonservice.api.BaseRep
    public int getTotalPage() {
        return this.totalPage;
    }

    @Override // com.seven.movie.commonservice.api.BaseRep
    public void setTotalPage(int i) {
        this.totalPage = i;
    }
}
