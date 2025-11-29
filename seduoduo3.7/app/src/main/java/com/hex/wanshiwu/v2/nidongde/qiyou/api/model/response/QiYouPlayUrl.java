package com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QiYouPlayUrl.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.api.model.response.QiYouPlayUrl */
/* loaded from: classes2.dex */
public final class QiYouPlayUrl {
    @NotNull
    public final String playUrl;

    public QiYouPlayUrl(@NotNull String playUrl) {
        Intrinsics.m3923c(playUrl, "playUrl");
        this.playUrl = playUrl;
    }

    public static /* synthetic */ QiYouPlayUrl copy$default(QiYouPlayUrl qiYouPlayUrl, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = qiYouPlayUrl.playUrl;
        }
        return qiYouPlayUrl.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.playUrl;
    }

    @NotNull
    public final QiYouPlayUrl copy(@NotNull String playUrl) {
        Intrinsics.m3923c(playUrl, "playUrl");
        return new QiYouPlayUrl(playUrl);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QiYouPlayUrl) && Intrinsics.m3933a((Object) this.playUrl, (Object) ((QiYouPlayUrl) obj).playUrl);
    }

    @NotNull
    public final String getPlayUrl() {
        return this.playUrl;
    }

    public int hashCode() {
        return this.playUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "QiYouPlayUrl(playUrl=" + this.playUrl + ')';
    }
}
