package com.google.android.exoplayer2.extractor.mp4;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.Format;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.i */
/* loaded from: classes4.dex */
public final class C6228i {

    /* renamed from: a */
    public static final int f19246a = 0;

    /* renamed from: b */
    public static final int f19247b = 1;

    /* renamed from: c */
    public final int f19248c;

    /* renamed from: d */
    public final int f19249d;

    /* renamed from: e */
    public final long f19250e;

    /* renamed from: f */
    public final long f19251f;

    /* renamed from: g */
    public final long f19252g;

    /* renamed from: h */
    public final Format f19253h;

    /* renamed from: i */
    public final int f19254i;
    @AbstractC0209ag

    /* renamed from: j */
    public final long[] f19255j;
    @AbstractC0209ag

    /* renamed from: k */
    public final long[] f19256k;

    /* renamed from: l */
    public final int f19257l;
    @AbstractC0209ag

    /* renamed from: m */
    private final C6230j[] f19258m;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.i$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6229a {
    }

    public C6228i(int i, int i2, long j, long j2, long j3, Format format, int i3, @AbstractC0209ag C6230j[] jVarArr, int i4, @AbstractC0209ag long[] jArr, @AbstractC0209ag long[] jArr2) {
        this.f19248c = i;
        this.f19249d = i2;
        this.f19250e = j;
        this.f19251f = j2;
        this.f19252g = j3;
        this.f19253h = format;
        this.f19254i = i3;
        this.f19258m = jVarArr;
        this.f19257l = i4;
        this.f19255j = jArr;
        this.f19256k = jArr2;
    }

    /* renamed from: a */
    public C6230j m50160a(int i) {
        C6230j[] jVarArr = this.f19258m;
        if (jVarArr == null) {
            return null;
        }
        return jVarArr[i];
    }
}
