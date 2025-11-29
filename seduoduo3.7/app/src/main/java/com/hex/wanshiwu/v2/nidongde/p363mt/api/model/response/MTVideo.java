package com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MTVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.api.model.response.MTVideo */
/* loaded from: classes2.dex */
public final class MTVideo {
    public final boolean is_free;
    @NotNull
    public final String pic;
    @NotNull
    public final String title;
    public final int vid;

    public MTVideo(int i, @NotNull String title, @NotNull String pic, boolean z) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(pic, "pic");
        this.vid = i;
        this.title = title;
        this.pic = pic;
        this.is_free = z;
    }

    public static /* synthetic */ MTVideo copy$default(MTVideo mTVideo, int i, String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mTVideo.vid;
        }
        if ((i2 & 2) != 0) {
            str = mTVideo.title;
        }
        if ((i2 & 4) != 0) {
            str2 = mTVideo.pic;
        }
        if ((i2 & 8) != 0) {
            z = mTVideo.is_free;
        }
        return mTVideo.copy(i, str, str2, z);
    }

    public final int component1() {
        return this.vid;
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    @NotNull
    public final String component3() {
        return this.pic;
    }

    public final boolean component4() {
        return this.is_free;
    }

    @NotNull
    public final MTVideo copy(int i, @NotNull String title, @NotNull String pic, boolean z) {
        Intrinsics.m3923c(title, "title");
        Intrinsics.m3923c(pic, "pic");
        return new MTVideo(i, title, pic, z);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MTVideo)) {
            return false;
        }
        MTVideo mTVideo = (MTVideo) obj;
        return this.vid == mTVideo.vid && Intrinsics.m3933a((Object) this.title, (Object) mTVideo.title) && Intrinsics.m3933a((Object) this.pic, (Object) mTVideo.pic) && this.is_free == mTVideo.is_free;
    }

    @NotNull
    public final String getPic() {
        return this.pic;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getVid() {
        return this.vid;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.vid).hashCode();
        int hashCode2 = ((((hashCode * 31) + this.title.hashCode()) * 31) + this.pic.hashCode()) * 31;
        boolean z = this.is_free;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return hashCode2 + i;
    }

    public final boolean is_free() {
        return this.is_free;
    }

    @NotNull
    public String toString() {
        return "MTVideo(vid=" + this.vid + ", title=" + this.title + ", pic=" + this.pic + ", is_free=" + this.is_free + ')';
    }
}
