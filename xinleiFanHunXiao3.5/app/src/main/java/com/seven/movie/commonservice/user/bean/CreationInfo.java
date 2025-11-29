package com.seven.movie.commonservice.user.bean;

import kotlin.Metadata;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001e\u001a\u00020\u0004J\u0006\u0010\u001f\u001a\u00020\u0004J\u0006\u0010 \u001a\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006!"}, m104d2 = {"Lcom/seven/movie/commonservice/user/bean/CreationInfo;", "", "()V", "createLevel", "", "getCreateLevel", "()I", "setCreateLevel", "(I)V", "createNum", "getCreateNum", "setCreateNum", "longDown", "getLongDown", "setLongDown", "longReject", "getLongReject", "setLongReject", "longUp", "getLongUp", "setLongUp", "shortDown", "getShortDown", "setShortDown", "shortReject", "getShortReject", "setShortReject", "shortUp", "getShortUp", "setShortUp", "getDownNum", "getReject", "getUpNum", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class CreationInfo {
    private int createLevel;
    private int createNum;
    private int longDown;
    private int longReject;
    private int longUp;
    private int shortDown;
    private int shortReject;
    private int shortUp;

    public final int getCreateLevel() {
        return this.createLevel;
    }

    public final void setCreateLevel(int i) {
        this.createLevel = i;
    }

    public final int getCreateNum() {
        return this.createNum;
    }

    public final void setCreateNum(int i) {
        this.createNum = i;
    }

    public final int getLongDown() {
        return this.longDown;
    }

    public final void setLongDown(int i) {
        this.longDown = i;
    }

    public final int getLongReject() {
        return this.longReject;
    }

    public final void setLongReject(int i) {
        this.longReject = i;
    }

    public final int getLongUp() {
        return this.longUp;
    }

    public final void setLongUp(int i) {
        this.longUp = i;
    }

    public final int getShortDown() {
        return this.shortDown;
    }

    public final void setShortDown(int i) {
        this.shortDown = i;
    }

    public final int getShortReject() {
        return this.shortReject;
    }

    public final void setShortReject(int i) {
        this.shortReject = i;
    }

    public final int getShortUp() {
        return this.shortUp;
    }

    public final void setShortUp(int i) {
        this.shortUp = i;
    }

    public final int getUpNum() {
        return this.longUp + this.shortUp;
    }

    public final int getDownNum() {
        return this.longDown + this.shortDown;
    }

    public final int getReject() {
        return this.longReject + this.shortReject;
    }
}
