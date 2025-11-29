package com.seven.movie.comment.mvp.model.entity;

/* loaded from: classes9.dex */
public class PLikeComment {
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

    public boolean isOperate() {
        return this.operateState == 1;
    }
}
