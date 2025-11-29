package com.hex.wanshiwu.v2.nidongde.qiukui.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiuKuiVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiukui.api.model.QiuKuiVideoImg */
/* loaded from: classes2.dex */
public final class QiuKuiVideoImg {
    @NotNull
    public final String url;

    public QiuKuiVideoImg(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        this.url = url;
    }

    public static /* synthetic */ QiuKuiVideoImg copy$default(QiuKuiVideoImg qiuKuiVideoImg, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qiuKuiVideoImg.url;
        }
        return qiuKuiVideoImg.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final QiuKuiVideoImg copy(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        return new QiuKuiVideoImg(url);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiuKuiVideoImg) && Intrinsics.m3933a((Object) this.url, (Object) ((QiuKuiVideoImg) obj).url);
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "QiuKuiVideoImg(url=" + this.url + ')';
    }
}
