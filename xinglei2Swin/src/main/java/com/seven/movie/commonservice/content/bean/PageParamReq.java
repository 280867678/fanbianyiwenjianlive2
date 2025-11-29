package com.seven.movie.commonservice.content.bean;

public class PageParamReq {
    int currentPage;
    int vodId;

    public int getCurrentPage() {
        return this.currentPage;
    }

    public void setCurrentPage(int i) {
        this.currentPage = i;
    }

    public int getVodId() {
        return this.vodId;
    }

    public void setVodId(int i) {
        this.vodId = i;
    }
}
