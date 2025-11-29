package com.seven.movie.commonservice.svideo.bean;

public class QVideoInfo {
    private int isOnly;
    private int vodId;

    public int getVodId() {
        return this.vodId;
    }

    public void setVodId(int i) {
        this.vodId = i;
    }

    public int getIsOnly() {
        return this.isOnly;
    }

    public boolean isOnlySame() {
        return this.isOnly == 1;
    }

    public void setIsOnly(int i) {
        this.isOnly = i;
    }
}
