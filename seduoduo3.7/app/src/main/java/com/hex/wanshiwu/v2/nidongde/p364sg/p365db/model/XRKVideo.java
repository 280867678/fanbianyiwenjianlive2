package com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model;

import androidx.room.PrimaryKey;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: XRKVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.model.XRKVideo */
/* loaded from: classes2.dex */
public final class XRKVideo {
    @PrimaryKey

    /* renamed from: a */
    public final int f31252a;
    @NotNull

    /* renamed from: b */
    public final String f31253b;

    /* renamed from: c */
    public final int f31254c;
    @NotNull

    /* renamed from: d */
    public final String f31255d;

    public XRKVideo(int i, @NotNull String videoName, int i2, @NotNull String cover) {
        Intrinsics.m3923c(videoName, "videoName");
        Intrinsics.m3923c(cover, "cover");
        this.f31252a = i;
        this.f31253b = videoName;
        this.f31254c = i2;
        this.f31255d = cover;
    }

    @NotNull
    /* renamed from: a */
    public final String m11294a() {
        return this.f31255d;
    }

    /* renamed from: b */
    public final int m11293b() {
        return this.f31252a;
    }

    @NotNull
    /* renamed from: c */
    public final String m11292c() {
        return this.f31253b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XRKVideo)) {
            return false;
        }
        XRKVideo xRKVideo = (XRKVideo) obj;
        return this.f31252a == xRKVideo.f31252a && Intrinsics.m3933a((Object) this.f31253b, (Object) xRKVideo.f31253b) && this.f31254c == xRKVideo.f31254c && Intrinsics.m3933a((Object) this.f31255d, (Object) xRKVideo.f31255d);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f31252a).hashCode();
        hashCode2 = Integer.valueOf(this.f31254c).hashCode();
        return (((((hashCode * 31) + this.f31253b.hashCode()) * 31) + hashCode2) * 31) + this.f31255d.hashCode();
    }

    @NotNull
    public String toString() {
        return "XRKVideo(id=" + this.f31252a + ", videoName=" + this.f31253b + ", sortId=" + this.f31254c + ", cover=" + this.f31255d + ')';
    }
}
