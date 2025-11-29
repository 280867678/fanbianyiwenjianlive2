package com.seven.movie.commonservice.pay.bean.rep;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m104d2 = {"Lcom/seven/movie/commonservice/pay/bean/rep/SVipDesp;", "", "()V", "iconResId", "", "getIconResId", "()I", "setIconResId", "(I)V", "isLouFeng", "", "()Z", "setLouFeng", "(Z)V", "isOpenSoon", "setOpenSoon", "isSSvip", "setSSvip", "isSvip", "setSvip", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SVipDesp {
    private int iconResId;
    private boolean isLouFeng;
    private boolean isOpenSoon;
    private boolean isSSvip;
    private boolean isSvip;
    @NotNull
    private String name = "";

    public final int getIconResId() {
        return this.iconResId;
    }

    public final void setIconResId(int i) {
        this.iconResId = i;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final boolean isSvip() {
        return this.isSvip;
    }

    public final void setSvip(boolean z) {
        this.isSvip = z;
    }

    public final boolean isOpenSoon() {
        return this.isOpenSoon;
    }

    public final void setOpenSoon(boolean z) {
        this.isOpenSoon = z;
    }

    public final boolean isSSvip() {
        return this.isSSvip;
    }

    public final void setSSvip(boolean z) {
        this.isSSvip = z;
    }

    public final boolean isLouFeng() {
        return this.isLouFeng;
    }

    public final void setLouFeng(boolean z) {
        this.isLouFeng = z;
    }
}
