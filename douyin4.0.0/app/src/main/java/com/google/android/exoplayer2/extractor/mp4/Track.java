package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Track {

    /* renamed from: a */
    public static final int f16578a = 0;

    /* renamed from: b */
    public static final int f16579b = 1;

    /* renamed from: c */
    public final int f16580c;

    /* renamed from: d */
    public final int f16581d;

    /* renamed from: e */
    public final long f16582e;

    /* renamed from: f */
    public final long f16583f;

    /* renamed from: g */
    public final long f16584g;

    /* renamed from: h */
    public final Format f16585h;

    /* renamed from: i */
    public final int f16586i;
    @Nullable

    /* renamed from: j */
    public final long[] f16587j;
    @Nullable

    /* renamed from: k */
    public final long[] f16588k;

    /* renamed from: l */
    public final int f16589l;
    @Nullable

    /* renamed from: m */
    private final TrackEncryptionBox[] f16590m;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Transformation {
    }

    public Track(int i, int i2, long j, long j2, long j3, Format format, int i3, @Nullable TrackEncryptionBox[] gVarArr, int i4, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f16580c = i;
        this.f16581d = i2;
        this.f16582e = j;
        this.f16583f = j2;
        this.f16584g = j3;
        this.f16585h = format;
        this.f16586i = i3;
        this.f16590m = gVarArr;
        this.f16589l = i4;
        this.f16587j = jArr;
        this.f16588k = jArr2;
    }

    /* renamed from: a */
    public TrackEncryptionBox m25522a(int i) {
        TrackEncryptionBox[] gVarArr = this.f16590m;
        if (gVarArr == null) {
            return null;
        }
        return gVarArr[i];
    }
}
