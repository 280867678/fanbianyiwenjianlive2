package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.v */
/* loaded from: classes.dex */
public final class SampleMetadataQueue {

    /* renamed from: a */
    private static final int f18918a = 1000;

    /* renamed from: c */
    private int[] f18920c;

    /* renamed from: d */
    private long[] f18921d;

    /* renamed from: e */
    private int[] f18922e;

    /* renamed from: f */
    private int[] f18923f;

    /* renamed from: g */
    private long[] f18924g;

    /* renamed from: h */
    private TrackOutput.C2547a[] f18925h;

    /* renamed from: i */
    private Format[] f18926i;

    /* renamed from: j */
    private int f18927j;

    /* renamed from: k */
    private int f18928k;

    /* renamed from: l */
    private int f18929l;

    /* renamed from: m */
    private int f18930m;

    /* renamed from: r */
    private Format f18935r;

    /* renamed from: s */
    private int f18936s;

    /* renamed from: b */
    private int f18919b = 1000;

    /* renamed from: n */
    private long f18931n = Long.MIN_VALUE;

    /* renamed from: o */
    private long f18932o = Long.MIN_VALUE;

    /* renamed from: q */
    private boolean f18934q = true;

    /* renamed from: p */
    private boolean f18933p = true;

    /* compiled from: SampleMetadataQueue.java */
    /* renamed from: com.google.android.exoplayer2.source.v$a */
    /* loaded from: classes.dex */
    public static final class C2758a {

        /* renamed from: a */
        public int f18937a;

        /* renamed from: b */
        public long f18938b;

        /* renamed from: c */
        public TrackOutput.C2547a f18939c;
    }

    public SampleMetadataQueue() {
        int i = this.f18919b;
        this.f18920c = new int[i];
        this.f18921d = new long[i];
        this.f18924g = new long[i];
        this.f18923f = new int[i];
        this.f18922e = new int[i];
        this.f18925h = new TrackOutput.C2547a[i];
        this.f18926i = new Format[i];
    }

    /* renamed from: a */
    public void m23994a(boolean z) {
        this.f18927j = 0;
        this.f18928k = 0;
        this.f18929l = 0;
        this.f18930m = 0;
        this.f18933p = true;
        this.f18931n = Long.MIN_VALUE;
        this.f18932o = Long.MIN_VALUE;
        if (z) {
            this.f18935r = null;
            this.f18934q = true;
        }
    }

    /* renamed from: a */
    public int m24002a() {
        return this.f18928k + this.f18927j;
    }

    /* renamed from: a */
    public long m24001a(int i) {
        int f;
        int a = m24002a() - i;
        Assertions.m22987a(a >= 0 && a <= this.f18927j - this.f18930m);
        this.f18927j -= a;
        this.f18932o = Math.max(this.f18931n, m23984e(this.f18927j));
        int i2 = this.f18927j;
        if (i2 == 0) {
            return 0L;
        }
        return this.f18921d[m23982f(i2 - 1)] + this.f18922e[f];
    }

    /* renamed from: b */
    public void m23992b(int i) {
        this.f18936s = i;
    }

    /* renamed from: b */
    public int m23993b() {
        return this.f18928k;
    }

    /* renamed from: c */
    public int m23989c() {
        return this.f18928k + this.f18930m;
    }

    /* renamed from: d */
    public int m23987d() {
        return m23985e() ? this.f18920c[m23982f(this.f18930m)] : this.f18936s;
    }

    /* renamed from: e */
    public synchronized boolean m23985e() {
        return this.f18930m != this.f18927j;
    }

    /* renamed from: f */
    public synchronized Format m23983f() {
        return this.f18934q ? null : this.f18935r;
    }

    /* renamed from: g */
    public synchronized long m23981g() {
        return this.f18932o;
    }

    /* renamed from: h */
    public synchronized long m23980h() {
        return this.f18927j == 0 ? Long.MIN_VALUE : this.f18924g[this.f18929l];
    }

    /* renamed from: i */
    public synchronized void m23979i() {
        this.f18930m = 0;
    }

    /* renamed from: a */
    public synchronized int m23995a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, Format format, C2758a aVar) {
        if (m23985e()) {
            int f = m23982f(this.f18930m);
            if (!z && this.f18926i[f] == format) {
                if (decoderInputBuffer.m26000f()) {
                    return -3;
                }
                decoderInputBuffer.f15696f = this.f18924g[f];
                decoderInputBuffer.m25991d_(this.f18923f[f]);
                aVar.f18937a = this.f18922e[f];
                aVar.f18938b = this.f18921d[f];
                aVar.f18939c = this.f18925h[f];
                this.f18930m++;
                return -4;
            }
            mVar.f17333a = this.f18926i[f];
            return -5;
        } else if (z2) {
            decoderInputBuffer.m25991d_(4);
            return -4;
        } else if (this.f18935r == null || (!z && this.f18935r == format)) {
            return -3;
        } else {
            mVar.f17333a = this.f18935r;
            return -5;
        }
    }

    /* renamed from: a */
    public synchronized int m23997a(long j, boolean z, boolean z2) {
        int f = m23982f(this.f18930m);
        if (m23985e() && j >= this.f18924g[f] && (j <= this.f18932o || z2)) {
            int a = m24000a(f, this.f18927j - this.f18930m, j, z);
            if (a == -1) {
                return -1;
            }
            this.f18930m += a;
            return a;
        }
        return -1;
    }

    /* renamed from: j */
    public synchronized int m23978j() {
        int i;
        i = this.f18927j - this.f18930m;
        this.f18930m = this.f18927j;
        return i;
    }

    /* renamed from: c */
    public synchronized boolean m23988c(int i) {
        if (this.f18928k > i || i > this.f18928k + this.f18927j) {
            return false;
        }
        this.f18930m = i - this.f18928k;
        return true;
    }

    /* renamed from: b */
    public synchronized long m23990b(long j, boolean z, boolean z2) {
        if (this.f18927j != 0 && j >= this.f18924g[this.f18929l]) {
            int a = m24000a(this.f18929l, (!z2 || this.f18930m == this.f18927j) ? this.f18927j : this.f18930m + 1, j, z);
            if (a == -1) {
                return -1L;
            }
            return m23986d(a);
        }
        return -1L;
    }

    /* renamed from: k */
    public synchronized long m23977k() {
        if (this.f18930m == 0) {
            return -1L;
        }
        return m23986d(this.f18930m);
    }

    /* renamed from: l */
    public synchronized long m23976l() {
        if (this.f18927j == 0) {
            return -1L;
        }
        return m23986d(this.f18927j);
    }

    /* renamed from: a */
    public synchronized boolean m23996a(Format format) {
        if (format == null) {
            this.f18934q = true;
            return false;
        }
        this.f18934q = false;
        if (C2855ab.m22955a(format, this.f18935r)) {
            return false;
        }
        this.f18935r = format;
        return true;
    }

    /* renamed from: a */
    public synchronized void m23998a(long j, int i, long j2, int i2, TrackOutput.C2547a aVar) {
        if (this.f18933p) {
            if ((i & 1) != 0) {
                this.f18933p = false;
            } else {
                return;
            }
        }
        Assertions.m22985b(!this.f18934q);
        m23999a(j);
        int f = m23982f(this.f18927j);
        this.f18924g[f] = j;
        this.f18921d[f] = j2;
        this.f18922e[f] = i2;
        this.f18923f[f] = i;
        this.f18925h[f] = aVar;
        this.f18926i[f] = this.f18935r;
        this.f18920c[f] = this.f18936s;
        this.f18927j++;
        if (this.f18927j == this.f18919b) {
            int i3 = this.f18919b + 1000;
            int[] iArr = new int[i3];
            long[] jArr = new long[i3];
            long[] jArr2 = new long[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            TrackOutput.C2547a[] aVarArr = new TrackOutput.C2547a[i3];
            Format[] formatArr = new Format[i3];
            int i4 = this.f18919b - this.f18929l;
            System.arraycopy(this.f18921d, this.f18929l, jArr, 0, i4);
            System.arraycopy(this.f18924g, this.f18929l, jArr2, 0, i4);
            System.arraycopy(this.f18923f, this.f18929l, iArr2, 0, i4);
            System.arraycopy(this.f18922e, this.f18929l, iArr3, 0, i4);
            System.arraycopy(this.f18925h, this.f18929l, aVarArr, 0, i4);
            System.arraycopy(this.f18926i, this.f18929l, formatArr, 0, i4);
            System.arraycopy(this.f18920c, this.f18929l, iArr, 0, i4);
            int i5 = this.f18929l;
            System.arraycopy(this.f18921d, 0, jArr, i4, i5);
            System.arraycopy(this.f18924g, 0, jArr2, i4, i5);
            System.arraycopy(this.f18923f, 0, iArr2, i4, i5);
            System.arraycopy(this.f18922e, 0, iArr3, i4, i5);
            System.arraycopy(this.f18925h, 0, aVarArr, i4, i5);
            System.arraycopy(this.f18926i, 0, formatArr, i4, i5);
            System.arraycopy(this.f18920c, 0, iArr, i4, i5);
            this.f18921d = jArr;
            this.f18924g = jArr2;
            this.f18923f = iArr2;
            this.f18922e = iArr3;
            this.f18925h = aVarArr;
            this.f18926i = formatArr;
            this.f18920c = iArr;
            this.f18929l = 0;
            this.f18927j = this.f18919b;
            this.f18919b = i3;
        }
    }

    /* renamed from: a */
    public synchronized void m23999a(long j) {
        this.f18932o = Math.max(this.f18932o, j);
    }

    /* renamed from: b */
    public synchronized boolean m23991b(long j) {
        boolean z = false;
        if (this.f18927j == 0) {
            if (j > this.f18931n) {
                z = true;
            }
            return z;
        } else if (Math.max(this.f18931n, m23984e(this.f18930m)) >= j) {
            return false;
        } else {
            int i = this.f18927j;
            int f = m23982f(this.f18927j - 1);
            while (i > this.f18930m && this.f18924g[f] >= j) {
                i--;
                f--;
                if (f == -1) {
                    f = this.f18919b - 1;
                }
            }
            m24001a(this.f18928k + i);
            return true;
        }
    }

    /* renamed from: a */
    private int m24000a(int i, int i2, long j, boolean z) {
        int i3 = i;
        int i4 = -1;
        for (int i5 = 0; i5 < i2 && this.f18924g[i3] <= j; i5++) {
            if (!z || (this.f18923f[i3] & 1) != 0) {
                i4 = i5;
            }
            i3++;
            if (i3 == this.f18919b) {
                i3 = 0;
            }
        }
        return i4;
    }

    /* renamed from: d */
    private long m23986d(int i) {
        int i2;
        this.f18931n = Math.max(this.f18931n, m23984e(i));
        this.f18927j -= i;
        this.f18928k += i;
        this.f18929l += i;
        int i3 = this.f18929l;
        int i4 = this.f18919b;
        if (i3 >= i4) {
            this.f18929l = i3 - i4;
        }
        this.f18930m -= i;
        if (this.f18930m < 0) {
            this.f18930m = 0;
        }
        if (this.f18927j != 0) {
            return this.f18921d[this.f18929l];
        }
        int i5 = this.f18929l;
        if (i5 == 0) {
            i5 = this.f18919b;
        }
        return this.f18921d[i5 - 1] + this.f18922e[i2];
    }

    /* renamed from: e */
    private long m23984e(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int f = m23982f(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f18924g[f]);
            if ((this.f18923f[f] & 1) != 0) {
                break;
            }
            f--;
            if (f == -1) {
                f = this.f18919b - 1;
            }
        }
        return j;
    }

    /* renamed from: f */
    private int m23982f(int i) {
        int i2 = this.f18929l + i;
        int i3 = this.f18919b;
        return i2 < i3 ? i2 : i2 - i3;
    }
}
