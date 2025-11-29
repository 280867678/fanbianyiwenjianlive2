package com.hex.wanshiwu.v2.nidongde.yaojing.api.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YJVideoDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yaojing.api.response.YJPlayInfo */
/* loaded from: classes2.dex */
public final class YJPlayInfo {
    @NotNull
    public final String title;
    @NotNull
    public final String url;
    public final int vip;

    public YJPlayInfo(@NotNull String title, @NotNull String url, int i) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(url, "url");
        this.title = title;
        this.url = url;
        this.vip = i;
    }

    public static /* synthetic */ YJPlayInfo copy$default(YJPlayInfo yJPlayInfo, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = yJPlayInfo.title;
        }
        if ((i2 & 2) != 0) {
            str2 = yJPlayInfo.url;
        }
        if ((i2 & 4) != 0) {
            i = yJPlayInfo.vip;
        }
        return yJPlayInfo.copy(str, str2, i);
    }

    @NotNull
    public final String component1() {
        return this.title;
    }

    @NotNull
    public final String component2() {
        return this.url;
    }

    public final int component3() {
        return this.vip;
    }

    @NotNull
    public final YJPlayInfo copy(@NotNull String title, @NotNull String url, int i) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(url, "url");
        return new YJPlayInfo(title, url, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJPlayInfo)) {
            return false;
        }
        YJPlayInfo yJPlayInfo = (YJPlayInfo) obj;
        return Intrinsics.m3933a((Object) this.title, (Object) yJPlayInfo.title) && Intrinsics.m3933a((Object) this.url, (Object) yJPlayInfo.url) && this.vip == yJPlayInfo.vip;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final int getVip() {
        return this.vip;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.vip).hashCode();
        return (((this.title.hashCode() * 31) + this.url.hashCode()) * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "YJPlayInfo(title=" + this.title + ", url=" + this.url + ", vip=" + this.vip + ')';
    }
}
