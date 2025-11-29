package com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.detail.sigua;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XingFuBaoShaYuDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.detail.sigua.XingFuBaoShaYuDetailResponse */
/* loaded from: classes2.dex */
public final class XingFuBaoShaYuDetailResponse {
    public final int code;
    @NotNull
    public final String msg;
    @NotNull
    public final Rescont rescont;

    public XingFuBaoShaYuDetailResponse(int i, @NotNull String msg, @NotNull Rescont rescont) {
        Intrinsics.m3923c(msg, "msg");
        Intrinsics.m3923c(rescont, "rescont");
        this.code = i;
        this.msg = msg;
        this.rescont = rescont;
    }

    public static /* synthetic */ XingFuBaoShaYuDetailResponse copy$default(XingFuBaoShaYuDetailResponse xingFuBaoShaYuDetailResponse, int i, String str, Rescont rescont, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xingFuBaoShaYuDetailResponse.code;
        }
        if ((i2 & 2) != 0) {
            str = xingFuBaoShaYuDetailResponse.msg;
        }
        if ((i2 & 4) != 0) {
            rescont = xingFuBaoShaYuDetailResponse.rescont;
        }
        return xingFuBaoShaYuDetailResponse.copy(i, str, rescont);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.msg;
    }

    @NotNull
    public final Rescont component3() {
        return this.rescont;
    }

    @NotNull
    public final XingFuBaoShaYuDetailResponse copy(int i, @NotNull String msg, @NotNull Rescont rescont) {
        Intrinsics.m3923c(msg, "msg");
        Intrinsics.m3923c(rescont, "rescont");
        return new XingFuBaoShaYuDetailResponse(i, msg, rescont);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XingFuBaoShaYuDetailResponse)) {
            return false;
        }
        XingFuBaoShaYuDetailResponse xingFuBaoShaYuDetailResponse = (XingFuBaoShaYuDetailResponse) obj;
        return this.code == xingFuBaoShaYuDetailResponse.code && Intrinsics.m3933a((Object) this.msg, (Object) xingFuBaoShaYuDetailResponse.msg) && Intrinsics.m3933a(this.rescont, xingFuBaoShaYuDetailResponse.rescont);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    @NotNull
    public final Rescont getRescont() {
        return this.rescont;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        return (((hashCode * 31) + this.msg.hashCode()) * 31) + this.rescont.hashCode();
    }

    @NotNull
    public String toString() {
        return "XingFuBaoShaYuDetailResponse(code=" + this.code + ", msg=" + this.msg + ", rescont=" + this.rescont + ')';
    }
}
