package e.j.a.a.m0.v;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* compiled from: Track.java */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final int f9443a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9444b;

    /* renamed from: c  reason: collision with root package name */
    public final long f9445c;

    /* renamed from: d  reason: collision with root package name */
    public final long f9446d;

    /* renamed from: e  reason: collision with root package name */
    public final long f9447e;

    /* renamed from: f  reason: collision with root package name */
    public final Format f9448f;

    /* renamed from: g  reason: collision with root package name */
    public final int f9449g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public final long[] f9450h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public final long[] f9451i;
    public final int j;
    @Nullable
    public final m[] k;

    public l(int i2, int i3, long j, long j2, long j3, Format format, int i4, @Nullable m[] mVarArr, int i5, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f9443a = i2;
        this.f9444b = i3;
        this.f9445c = j;
        this.f9446d = j2;
        this.f9447e = j3;
        this.f9448f = format;
        this.f9449g = i4;
        this.k = mVarArr;
        this.j = i5;
        this.f9450h = jArr;
        this.f9451i = jArr2;
    }

    public m a(int i2) {
        m[] mVarArr = this.k;
        if (mVarArr == null) {
            return null;
        }
        return mVarArr[i2];
    }
}
