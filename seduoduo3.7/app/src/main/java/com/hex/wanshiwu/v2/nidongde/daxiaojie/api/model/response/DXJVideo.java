package com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DXJVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.daxiaojie.api.model.response.DXJVideo */
/* loaded from: classes2.dex */
public final class DXJVideo {
    @NotNull
    public final String coverimg;

    /* renamed from: id */
    public final int f29574id;
    @NotNull
    public final String title;
    @NotNull
    public final String vurl;

    public DXJVideo(int i, @NotNull String coverimg, @NotNull String vurl, @NotNull String title) {
        Intrinsics.m3923c(coverimg, "coverimg");
        Intrinsics.m3923c(vurl, "vurl");
        Intrinsics.m3923c(title, "title");
        this.f29574id = i;
        this.coverimg = coverimg;
        this.vurl = vurl;
        this.title = title;
    }

    public static /* synthetic */ DXJVideo copy$default(DXJVideo dXJVideo, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = dXJVideo.f29574id;
        }
        if ((i2 & 2) != 0) {
            str = dXJVideo.coverimg;
        }
        if ((i2 & 4) != 0) {
            str2 = dXJVideo.vurl;
        }
        if ((i2 & 8) != 0) {
            str3 = dXJVideo.title;
        }
        return dXJVideo.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.f29574id;
    }

    @NotNull
    public final String component2() {
        return this.coverimg;
    }

    @NotNull
    public final String component3() {
        return this.vurl;
    }

    @NotNull
    public final String component4() {
        return this.title;
    }

    @NotNull
    public final DXJVideo copy(int i, @NotNull String coverimg, @NotNull String vurl, @NotNull String title) {
        Intrinsics.m3923c(coverimg, "coverimg");
        Intrinsics.m3923c(vurl, "vurl");
        Intrinsics.m3923c(title, "title");
        return new DXJVideo(i, coverimg, vurl, title);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DXJVideo)) {
            return false;
        }
        DXJVideo dXJVideo = (DXJVideo) obj;
        return this.f29574id == dXJVideo.f29574id && Intrinsics.m3933a((Object) this.coverimg, (Object) dXJVideo.coverimg) && Intrinsics.m3933a((Object) this.vurl, (Object) dXJVideo.vurl) && Intrinsics.m3933a((Object) this.title, (Object) dXJVideo.title);
    }

    @NotNull
    public final String getCoverimg() {
        return this.coverimg;
    }

    public final int getId() {
        return this.f29574id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getVurl() {
        return this.vurl;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f29574id).hashCode();
        return (((((hashCode * 31) + this.coverimg.hashCode()) * 31) + this.vurl.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "DXJVideo(id=" + this.f29574id + ", coverimg=" + this.coverimg + ", vurl=" + this.vurl + ", title=" + this.title + ')';
    }
}
