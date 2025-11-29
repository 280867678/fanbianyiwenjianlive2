package com.seven.movie.commonservice.lvideo.bean;

/* loaded from: classes10.dex */
public class CommentLikeResponse {
    private int operateState;
    private boolean operateType;

    public int getOperateState() {
        return this.operateState;
    }

    public void setOperateState(int i) {
        this.operateState = i;
    }

    public boolean isOperateType() {
        return this.operateType;
    }

    public void setOperateType(boolean z) {
        this.operateType = z;
    }

    public String getDesc() {
        return isOperateType() ? "点赞" : "已取消点赞";
    }
}
