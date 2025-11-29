package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Track {

    /* renamed from: a */
    public static final int f14552a = 0;

    /* renamed from: b */
    public static final int f14553b = 1;

    /* renamed from: c */
    public final int f14554c;

    /* renamed from: d */
    public final int f14555d;

    /* renamed from: e */
    public final long f14556e;

    /* renamed from: f */
    public final long f14557f;

    /* renamed from: g */
    public final long f14558g;

    /* renamed from: h */
    public final Format f14559h;

    /* renamed from: i */
    public final int f14560i;
    @Nullable

    /* renamed from: j */
    public final long[] f14561j;
    @Nullable

    /* renamed from: k */
    public final long[] f14562k;

    /* renamed from: l */
    public final int f14563l;
    @Nullable

    /* renamed from: m */
    private final TrackEncryptionBox[] f14564m;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Transformation {
    }

    public Track(int i, int i2, long j, long j2, long j3, Format format, int i3, @Nullable TrackEncryptionBox[] gVarArr, int i4, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f14554c = i;
        this.f14555d = i2;
        this.f14556e = j;
        this.f14557f = j2;
        this.f14558g = j3;
        this.f14559h = format;
        this.f14560i = i3;
        this.f14564m = gVarArr;
        this.f14563l = i4;
        this.f14561j = jArr;
        this.f14562k = jArr2;
    }

    /* renamed from: a */
    public TrackEncryptionBox m22937a(int i) {
        TrackEncryptionBox[] gVarArr = this.f14564m;
        if (gVarArr == null) {
            return null;
        }
        return gVarArr[i];
    }
}
