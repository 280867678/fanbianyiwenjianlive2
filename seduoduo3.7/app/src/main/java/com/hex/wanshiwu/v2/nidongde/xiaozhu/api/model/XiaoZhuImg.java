package com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XiaoZhuVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.model.XiaoZhuImg */
/* loaded from: classes2.dex */
public final class XiaoZhuImg {
    @NotNull
    public final String data_url;

    public XiaoZhuImg(@NotNull String data_url) {
        Intrinsics.m3923c(data_url, "data_url");
        this.data_url = data_url;
    }

    public static /* synthetic */ XiaoZhuImg copy$default(XiaoZhuImg xiaoZhuImg, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = xiaoZhuImg.data_url;
        }
        return xiaoZhuImg.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.data_url;
    }

    @NotNull
    public final XiaoZhuImg copy(@NotNull String data_url) {
        Intrinsics.m3923c(data_url, "data_url");
        return new XiaoZhuImg(data_url);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XiaoZhuImg) && Intrinsics.m3933a((Object) this.data_url, (Object) ((XiaoZhuImg) obj).data_url);
    }

    @NotNull
    public final String getData_url() {
        return this.data_url;
    }

    public int hashCode() {
        return this.data_url.hashCode();
    }

    @NotNull
    public String toString() {
        return "XiaoZhuImg(data_url=" + this.data_url + ')';
    }
}
