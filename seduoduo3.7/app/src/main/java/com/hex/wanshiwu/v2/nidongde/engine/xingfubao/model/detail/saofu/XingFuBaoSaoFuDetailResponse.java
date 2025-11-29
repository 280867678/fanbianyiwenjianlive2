package com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.detail.saofu;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XingFuBaoSaoFuDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.xingfubao.model.detail.saofu.XingFuBaoSaoFuDetailResponse */
/* loaded from: classes2.dex */
public final class XingFuBaoSaoFuDetailResponse {
    public final int code;
    @NotNull
    public final List<Data> data;
    @NotNull
    public final String msg;

    public XingFuBaoSaoFuDetailResponse(int i, @NotNull List<Data> data, @NotNull String msg) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(msg, "msg");
        this.code = i;
        this.data = data;
        this.msg = msg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XingFuBaoSaoFuDetailResponse copy$default(XingFuBaoSaoFuDetailResponse xingFuBaoSaoFuDetailResponse, int i, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = xingFuBaoSaoFuDetailResponse.code;
        }
        if ((i2 & 2) != 0) {
            list = xingFuBaoSaoFuDetailResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = xingFuBaoSaoFuDetailResponse.msg;
        }
        return xingFuBaoSaoFuDetailResponse.copy(i, list, str);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final List<Data> component2() {
        return this.data;
    }

    @NotNull
    public final String component3() {
        return this.msg;
    }

    @NotNull
    public final XingFuBaoSaoFuDetailResponse copy(int i, @NotNull List<Data> data, @NotNull String msg) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(msg, "msg");
        return new XingFuBaoSaoFuDetailResponse(i, data, msg);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XingFuBaoSaoFuDetailResponse)) {
            return false;
        }
        XingFuBaoSaoFuDetailResponse xingFuBaoSaoFuDetailResponse = (XingFuBaoSaoFuDetailResponse) obj;
        return this.code == xingFuBaoSaoFuDetailResponse.code && Intrinsics.m3933a(this.data, xingFuBaoSaoFuDetailResponse.data) && Intrinsics.m3933a((Object) this.msg, (Object) xingFuBaoSaoFuDetailResponse.msg);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final List<Data> getData() {
        return this.data;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        return (((hashCode * 31) + this.data.hashCode()) * 31) + this.msg.hashCode();
    }

    @NotNull
    public String toString() {
        return "XingFuBaoSaoFuDetailResponse(code=" + this.code + ", data=" + this.data + ", msg=" + this.msg + ')';
    }
}
