package com.seven.movie.commonservice.content.bean;

import kotlin.Metadata;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/commonservice/content/bean/CommentLikeq;", "", "commentType", "", "id", "objId", "opeType", "(IIII)V", "getCommentType", "()I", "setCommentType", "(I)V", "getId", "setId", "getObjId", "setObjId", "getOpeType", "setOpeType", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class CommentLikeq {
    private int commentType;

    /* renamed from: id */
    private int f1923id;
    private int objId;
    private int opeType;

    public CommentLikeq(int i, int i2, int i3, int i4) {
        this.commentType = i;
        this.f1923id = i2;
        this.objId = i3;
        this.opeType = i4;
    }

    public final int getCommentType() {
        return this.commentType;
    }

    public final void setCommentType(int i) {
        this.commentType = i;
    }

    public final int getId() {
        return this.f1923id;
    }

    public final void setId(int i) {
        this.f1923id = i;
    }

    public final int getObjId() {
        return this.objId;
    }

    public final void setObjId(int i) {
        this.objId = i;
    }

    public final int getOpeType() {
        return this.opeType;
    }

    public final void setOpeType(int i) {
        this.opeType = i;
    }
}
