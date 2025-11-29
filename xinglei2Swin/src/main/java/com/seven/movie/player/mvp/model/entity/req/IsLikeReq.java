package com.seven.movie.player.mvp.model.entity.req;

public class IsLikeReq {
    private int infoId;
    private int operateType;

    public int getInfoId() {
        return this.infoId;
    }

    public void setInfoId(int i) {
        this.infoId = i;
    }

    public int getOperateType() {
        return this.operateType;
    }

    public void setOperateType(int i) {
        this.operateType = i;
    }
}
