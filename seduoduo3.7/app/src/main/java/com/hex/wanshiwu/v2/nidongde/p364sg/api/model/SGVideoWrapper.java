package com.hex.wanshiwu.v2.nidongde.p364sg.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SGVideoWrapper.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.api.model.SGVideoWrapper */
/* loaded from: classes2.dex */
public final class SGVideoWrapper {
    @NotNull
    public final String cover;

    /* renamed from: id */
    public final int f31224id;
    @NotNull
    public final String url;
    @NotNull
    public final String videoName;

    public SGVideoWrapper(int i, @NotNull String videoName, @NotNull String cover, @NotNull String url) {
        Intrinsics.m3923c(videoName, "videoName");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(url, "url");
        this.f31224id = i;
        this.videoName = videoName;
        this.cover = cover;
        this.url = url;
    }

    public static /* synthetic */ SGVideoWrapper copy$default(SGVideoWrapper sGVideoWrapper, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = sGVideoWrapper.f31224id;
        }
        if ((i2 & 2) != 0) {
            str = sGVideoWrapper.videoName;
        }
        if ((i2 & 4) != 0) {
            str2 = sGVideoWrapper.cover;
        }
        if ((i2 & 8) != 0) {
            str3 = sGVideoWrapper.url;
        }
        return sGVideoWrapper.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.f31224id;
    }

    @NotNull
    public final String component2() {
        return this.videoName;
    }

    @NotNull
    public final String component3() {
        return this.cover;
    }

    @NotNull
    public final String component4() {
        return this.url;
    }

    @NotNull
    public final SGVideoWrapper copy(int i, @NotNull String videoName, @NotNull String cover, @NotNull String url) {
        Intrinsics.m3923c(videoName, "videoName");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(url, "url");
        return new SGVideoWrapper(i, videoName, cover, url);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SGVideoWrapper)) {
            return false;
        }
        SGVideoWrapper sGVideoWrapper = (SGVideoWrapper) obj;
        return this.f31224id == sGVideoWrapper.f31224id && Intrinsics.m3933a((Object) this.videoName, (Object) sGVideoWrapper.videoName) && Intrinsics.m3933a((Object) this.cover, (Object) sGVideoWrapper.cover) && Intrinsics.m3933a((Object) this.url, (Object) sGVideoWrapper.url);
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f31224id;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getVideoName() {
        return this.videoName;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f31224id).hashCode();
        return (((((hashCode * 31) + this.videoName.hashCode()) * 31) + this.cover.hashCode()) * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "SGVideoWrapper(id=" + this.f31224id + ", videoName=" + this.videoName + ", cover=" + this.cover + ", url=" + this.url + ')';
    }

    public /* synthetic */ SGVideoWrapper(int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, (i2 & 8) != 0 ? "" : str3);
    }
}
