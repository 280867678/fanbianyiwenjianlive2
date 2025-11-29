package com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model;

import androidx.room.PrimaryKey;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: YTBVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.model.YTBVideo */
/* loaded from: classes2.dex */
public final class YTBVideo {
    @PrimaryKey

    /* renamed from: a */
    public final int f31258a;
    @NotNull

    /* renamed from: b */
    public final String f31259b;

    /* renamed from: c */
    public final int f31260c;
    @NotNull

    /* renamed from: d */
    public final String f31261d;
    @NotNull

    /* renamed from: e */
    public final String f31262e;

    public YTBVideo(int i, @NotNull String videoName, int i2, @NotNull String cover, @NotNull String videoUrl) {
        Intrinsics.m3923c(videoName, "videoName");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(videoUrl, "videoUrl");
        this.f31258a = i;
        this.f31259b = videoName;
        this.f31260c = i2;
        this.f31261d = cover;
        this.f31262e = videoUrl;
    }

    @NotNull
    /* renamed from: a */
    public final String m11289a() {
        return this.f31261d;
    }

    /* renamed from: b */
    public final int m11288b() {
        return this.f31258a;
    }

    @NotNull
    /* renamed from: c */
    public final String m11287c() {
        return this.f31259b;
    }

    @NotNull
    /* renamed from: d */
    public final String m11286d() {
        return this.f31262e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YTBVideo)) {
            return false;
        }
        YTBVideo yTBVideo = (YTBVideo) obj;
        return this.f31258a == yTBVideo.f31258a && Intrinsics.m3933a((Object) this.f31259b, (Object) yTBVideo.f31259b) && this.f31260c == yTBVideo.f31260c && Intrinsics.m3933a((Object) this.f31261d, (Object) yTBVideo.f31261d) && Intrinsics.m3933a((Object) this.f31262e, (Object) yTBVideo.f31262e);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f31258a).hashCode();
        hashCode2 = Integer.valueOf(this.f31260c).hashCode();
        return (((((((hashCode * 31) + this.f31259b.hashCode()) * 31) + hashCode2) * 31) + this.f31261d.hashCode()) * 31) + this.f31262e.hashCode();
    }

    @NotNull
    public String toString() {
        return "YTBVideo(id=" + this.f31258a + ", videoName=" + this.f31259b + ", sortId=" + this.f31260c + ", cover=" + this.f31261d + ", videoUrl=" + this.f31262e + ')';
    }
}
