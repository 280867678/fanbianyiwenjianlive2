package com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model;

import androidx.room.PrimaryKey;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SGVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.model.SGVideo */
/* loaded from: classes2.dex */
public final class SGVideo {
    @PrimaryKey

    /* renamed from: a */
    public final int f31246a;
    @NotNull

    /* renamed from: b */
    public final String f31247b;

    /* renamed from: c */
    public final int f31248c;
    @NotNull

    /* renamed from: d */
    public final String f31249d;

    public SGVideo(int i, @NotNull String videoName, int i2, @NotNull String cover) {
        Intrinsics.m3923c(videoName, "videoName");
        Intrinsics.m3923c(cover, "cover");
        this.f31246a = i;
        this.f31247b = videoName;
        this.f31248c = i2;
        this.f31249d = cover;
    }

    @NotNull
    /* renamed from: a */
    public final String m11299a() {
        return this.f31249d;
    }

    /* renamed from: b */
    public final int m11298b() {
        return this.f31246a;
    }

    @NotNull
    /* renamed from: c */
    public final String m11297c() {
        return this.f31247b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SGVideo)) {
            return false;
        }
        SGVideo sGVideo = (SGVideo) obj;
        return this.f31246a == sGVideo.f31246a && Intrinsics.m3933a((Object) this.f31247b, (Object) sGVideo.f31247b) && this.f31248c == sGVideo.f31248c && Intrinsics.m3933a((Object) this.f31249d, (Object) sGVideo.f31249d);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f31246a).hashCode();
        hashCode2 = Integer.valueOf(this.f31248c).hashCode();
        return (((((hashCode * 31) + this.f31247b.hashCode()) * 31) + hashCode2) * 31) + this.f31249d.hashCode();
    }

    @NotNull
    public String toString() {
        return "SGVideo(id=" + this.f31246a + ", videoName=" + this.f31247b + ", sortId=" + this.f31248c + ", cover=" + this.f31249d + ')';
    }
}
