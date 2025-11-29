package com.seven.movie.commonservice.user.bean;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "", "()V", "cfName", "", "getCfName", "()Ljava/lang/String;", "setCfName", "(Ljava/lang/String;)V", "cfStatus", "", "getCfStatus", "()I", "setCfStatus", "(I)V", "id", "getId", "setId", "qaId", "getQaId", "setQaId", "select", "", "getSelect", "()Z", "setSelect", "(Z)V", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class QaCfTypeList {
    @Nullable
    private String cfName;
    private int cfStatus;

    /* renamed from: id */
    private int f1965id;
    private int qaId;
    private boolean select;

    @Nullable
    public final String getCfName() {
        return this.cfName;
    }

    public final void setCfName(@Nullable String str) {
        this.cfName = str;
    }

    public final int getCfStatus() {
        return this.cfStatus;
    }

    public final void setCfStatus(int i) {
        this.cfStatus = i;
    }

    public final int getId() {
        return this.f1965id;
    }

    public final void setId(int i) {
        this.f1965id = i;
    }

    public final int getQaId() {
        return this.qaId;
    }

    public final void setQaId(int i) {
        this.qaId = i;
    }

    public final boolean getSelect() {
        return this.select;
    }

    public final void setSelect(boolean z) {
        this.select = z;
    }
}
