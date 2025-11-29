package p067e.p170j.p171a.p172a.p179m0.p184v;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* renamed from: e.j.a.a.m0.v.l */
/* loaded from: classes.dex */
public final class Track {

    /* renamed from: a */
    public final int f14341a;

    /* renamed from: b */
    public final int f14342b;

    /* renamed from: c */
    public final long f14343c;

    /* renamed from: d */
    public final long f14344d;

    /* renamed from: e */
    public final long f14345e;

    /* renamed from: f */
    public final Format f14346f;

    /* renamed from: g */
    public final int f14347g;
    @Nullable

    /* renamed from: h */
    public final long[] f14348h;
    @Nullable

    /* renamed from: i */
    public final long[] f14349i;

    /* renamed from: j */
    public final int f14350j;
    @Nullable

    /* renamed from: k */
    public final TrackEncryptionBox[] f14351k;

    public Track(int i, int i2, long j, long j2, long j3, Format format, int i3, @Nullable TrackEncryptionBox[] mVarArr, int i4, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.f14341a = i;
        this.f14342b = i2;
        this.f14343c = j;
        this.f14344d = j2;
        this.f14345e = j3;
        this.f14346f = format;
        this.f14347g = i3;
        this.f14351k = mVarArr;
        this.f14350j = i4;
        this.f14348h = jArr;
        this.f14349i = jArr2;
    }

    /* renamed from: a */
    public TrackEncryptionBox m8056a(int i) {
        TrackEncryptionBox[] mVarArr = this.f14351k;
        if (mVarArr == null) {
            return null;
        }
        return mVarArr[i];
    }
}
