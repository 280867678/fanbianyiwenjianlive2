package com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model;

import androidx.room.PrimaryKey;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: QKVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.model.QKVideo */
/* loaded from: classes2.dex */
public final class QKVideo {
    @PrimaryKey

    /* renamed from: a */
    public final int f31239a;
    @NotNull

    /* renamed from: b */
    public final String f31240b;

    /* renamed from: c */
    public final int f31241c;
    @NotNull

    /* renamed from: d */
    public final String f31242d;
    @NotNull

    /* renamed from: e */
    public final String f31243e;

    public QKVideo(int i, @NotNull String videoName, int i2, @NotNull String cover, @NotNull String videoUrl) {
        Intrinsics.m3923c(videoName, "videoName");
        Intrinsics.m3923c(cover, "cover");
        Intrinsics.m3923c(videoUrl, "videoUrl");
        this.f31239a = i;
        this.f31240b = videoName;
        this.f31241c = i2;
        this.f31242d = cover;
        this.f31243e = videoUrl;
    }

    @NotNull
    /* renamed from: a */
    public final String m11305a() {
        return this.f31242d;
    }

    /* renamed from: b */
    public final int m11304b() {
        return this.f31239a;
    }

    @NotNull
    /* renamed from: c */
    public final String m11303c() {
        return this.f31240b;
    }

    @NotNull
    /* renamed from: d */
    public final String m11302d() {
        return this.f31243e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QKVideo)) {
            return false;
        }
        QKVideo qKVideo = (QKVideo) obj;
        return this.f31239a == qKVideo.f31239a && Intrinsics.m3933a((Object) this.f31240b, (Object) qKVideo.f31240b) && this.f31241c == qKVideo.f31241c && Intrinsics.m3933a((Object) this.f31242d, (Object) qKVideo.f31242d) && Intrinsics.m3933a((Object) this.f31243e, (Object) qKVideo.f31243e);
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.f31239a).hashCode();
        hashCode2 = Integer.valueOf(this.f31241c).hashCode();
        return (((((((hashCode * 31) + this.f31240b.hashCode()) * 31) + hashCode2) * 31) + this.f31242d.hashCode()) * 31) + this.f31243e.hashCode();
    }

    @NotNull
    public String toString() {
        return "QKVideo(id=" + this.f31239a + ", videoName=" + this.f31240b + ", sortId=" + this.f31241c + ", cover=" + this.f31242d + ", videoUrl=" + this.f31243e + ')';
    }
}
