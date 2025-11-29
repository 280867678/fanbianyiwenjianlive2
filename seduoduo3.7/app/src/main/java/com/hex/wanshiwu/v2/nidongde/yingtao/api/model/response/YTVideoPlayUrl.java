package com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YTVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.model.response.YTVideoPlayUrl */
/* loaded from: classes2.dex */
public final class YTVideoPlayUrl {
    @NotNull
    public final String url;

    public YTVideoPlayUrl(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        this.url = url;
    }

    public static /* synthetic */ YTVideoPlayUrl copy$default(YTVideoPlayUrl yTVideoPlayUrl, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = yTVideoPlayUrl.url;
        }
        return yTVideoPlayUrl.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.url;
    }

    @NotNull
    public final YTVideoPlayUrl copy(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        return new YTVideoPlayUrl(url);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof YTVideoPlayUrl) && Intrinsics.m3933a((Object) this.url, (Object) ((YTVideoPlayUrl) obj).url);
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
        return "YTVideoPlayUrl(url=" + this.url + ')';
    }
}
