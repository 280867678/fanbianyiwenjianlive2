package com.google.android.exoplayer2.extractor.mp4;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class Track {
    public static final int l = 0;
    public static final int m = 1;

    /* renamed from: a  reason: collision with root package name */
    public final int f4780a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4781b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4782c;

    /* renamed from: d  reason: collision with root package name */
    public final long f4783d;
    public final long e;
    public final Format f;
    public final int g;
    @Nullable
    public final long[] h;
    @Nullable
    public final long[] i;
    public final int j;
    @Nullable
    private final g[] k;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Transformation {
    }

    public Track(int i, int i2, long j, long j2, long j3, Format format, int i3, @Nullable g[] gVarArr, int i4, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f4780a = i;
        this.f4781b = i2;
        this.f4782c = j;
        this.f4783d = j2;
        this.e = j3;
        this.f = format;
        this.g = i3;
        this.k = gVarArr;
        this.j = i4;
        this.h = jArr;
        this.i = jArr2;
    }

    public g a(int i) {
        g[] gVarArr = this.k;
        if (gVarArr == null) {
            return null;
        }
        return gVarArr[i];
    }
}
