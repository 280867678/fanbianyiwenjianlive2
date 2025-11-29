package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.util.b0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SampleMetadataQueue.java */
/* loaded from: classes.dex */
public final class v {
    private static final int s = 1000;

    /* renamed from: b  reason: collision with root package name */
    private int[] f5315b;

    /* renamed from: c  reason: collision with root package name */
    private long[] f5316c;

    /* renamed from: d  reason: collision with root package name */
    private int[] f5317d;
    private int[] e;
    private long[] f;
    private o.a[] g;
    private Format[] h;
    private int i;
    private int j;
    private int k;
    private int l;
    private Format q;
    private int r;

    /* renamed from: a  reason: collision with root package name */
    private int f5314a = 1000;
    private long m = Long.MIN_VALUE;
    private long n = Long.MIN_VALUE;
    private boolean p = true;
    private boolean o = true;

    /* compiled from: SampleMetadataQueue.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f5318a;

        /* renamed from: b  reason: collision with root package name */
        public long f5319b;

        /* renamed from: c  reason: collision with root package name */
        public o.a f5320c;
    }

    public v() {
        int i = this.f5314a;
        this.f5315b = new int[i];
        this.f5316c = new long[i];
        this.f = new long[i];
        this.e = new int[i];
        this.f5317d = new int[i];
        this.g = new o.a[i];
        this.h = new Format[i];
    }

    public void a(boolean z) {
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.o = true;
        this.m = Long.MIN_VALUE;
        this.n = Long.MIN_VALUE;
        if (z) {
            this.q = null;
            this.p = true;
        }
    }

    public synchronized boolean b(int i) {
        if (this.j > i || i > this.j + this.i) {
            return false;
        }
        this.l = i - this.j;
        return true;
    }

    public void c(int i) {
        this.r = i;
    }

    public int d() {
        return this.j;
    }

    public synchronized long e() {
        return this.i == 0 ? Long.MIN_VALUE : this.f[this.k];
    }

    public synchronized long f() {
        return this.n;
    }

    public int g() {
        return this.j + this.l;
    }

    public synchronized Format h() {
        return this.p ? null : this.q;
    }

    public int i() {
        return this.j + this.i;
    }

    public synchronized boolean j() {
        return this.l != this.i;
    }

    public int k() {
        return j() ? this.f5315b[f(this.l)] : this.r;
    }

    public synchronized void l() {
        this.l = 0;
    }

    private long d(int i) {
        int i2;
        this.m = Math.max(this.m, e(i));
        this.i -= i;
        this.j += i;
        this.k += i;
        int i3 = this.k;
        int i4 = this.f5314a;
        if (i3 >= i4) {
            this.k = i3 - i4;
        }
        this.l -= i;
        if (this.l < 0) {
            this.l = 0;
        }
        if (this.i != 0) {
            return this.f5316c[this.k];
        }
        int i5 = this.k;
        if (i5 == 0) {
            i5 = this.f5314a;
        }
        return this.f5316c[i5 - 1] + this.f5317d[i2];
    }

    private long e(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int f = f(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f[f]);
            if ((this.e[f] & 1) != 0) {
                break;
            }
            f--;
            if (f == -1) {
                f = this.f5314a - 1;
            }
        }
        return j;
    }

    private int f(int i) {
        int i2 = this.k + i;
        int i3 = this.f5314a;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public synchronized long c() {
        if (this.l == 0) {
            return -1L;
        }
        return d(this.l);
    }

    public synchronized long b(long j, boolean z, boolean z2) {
        if (this.i != 0 && j >= this.f[this.k]) {
            int a2 = a(this.k, (!z2 || this.l == this.i) ? this.i : this.l + 1, j, z);
            if (a2 == -1) {
                return -1L;
            }
            return d(a2);
        }
        return -1L;
    }

    public long a(int i) {
        int f;
        int i2 = i() - i;
        com.google.android.exoplayer2.util.a.a(i2 >= 0 && i2 <= this.i - this.l);
        this.i -= i2;
        this.n = Math.max(this.m, e(this.i));
        int i3 = this.i;
        if (i3 == 0) {
            return 0L;
        }
        return this.f5316c[f(i3 - 1)] + this.f5317d[f];
    }

    public synchronized long b() {
        if (this.i == 0) {
            return -1L;
        }
        return d(this.i);
    }

    public synchronized void b(long j) {
        this.n = Math.max(this.n, j);
    }

    public synchronized int a(l lVar, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, Format format, a aVar) {
        if (j()) {
            int f = f(this.l);
            if (!z && this.h[f] == format) {
                if (decoderInputBuffer.k()) {
                    return -3;
                }
                decoderInputBuffer.r0 = this.f[f];
                decoderInputBuffer.e(this.e[f]);
                aVar.f5318a = this.f5317d[f];
                aVar.f5319b = this.f5316c[f];
                aVar.f5320c = this.g[f];
                this.l++;
                return -4;
            }
            lVar.f4947a = this.h[f];
            return -5;
        } else if (z2) {
            decoderInputBuffer.e(4);
            return -4;
        } else if (this.q == null || (!z && this.q == format)) {
            return -3;
        } else {
            lVar.f4947a = this.q;
            return -5;
        }
    }

    public synchronized int a(long j, boolean z, boolean z2) {
        int f = f(this.l);
        if (j() && j >= this.f[f] && (j <= this.n || z2)) {
            int a2 = a(f, this.i - this.l, j, z);
            if (a2 == -1) {
                return -1;
            }
            this.l += a2;
            return a2;
        }
        return -1;
    }

    public synchronized int a() {
        int i;
        i = this.i - this.l;
        this.l = this.i;
        return i;
    }

    public synchronized boolean a(Format format) {
        if (format == null) {
            this.p = true;
            return false;
        }
        this.p = false;
        if (b0.a(format, this.q)) {
            return false;
        }
        this.q = format;
        return true;
    }

    public synchronized void a(long j, int i, long j2, int i2, o.a aVar) {
        if (this.o) {
            if ((i & 1) != 0) {
                this.o = false;
            } else {
                return;
            }
        }
        com.google.android.exoplayer2.util.a.b(!this.p);
        b(j);
        int f = f(this.i);
        this.f[f] = j;
        this.f5316c[f] = j2;
        this.f5317d[f] = i2;
        this.e[f] = i;
        this.g[f] = aVar;
        this.h[f] = this.q;
        this.f5315b[f] = this.r;
        this.i++;
        if (this.i == this.f5314a) {
            int i3 = this.f5314a + 1000;
            int[] iArr = new int[i3];
            long[] jArr = new long[i3];
            long[] jArr2 = new long[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            o.a[] aVarArr = new o.a[i3];
            Format[] formatArr = new Format[i3];
            int i4 = this.f5314a - this.k;
            System.arraycopy(this.f5316c, this.k, jArr, 0, i4);
            System.arraycopy(this.f, this.k, jArr2, 0, i4);
            System.arraycopy(this.e, this.k, iArr2, 0, i4);
            System.arraycopy(this.f5317d, this.k, iArr3, 0, i4);
            System.arraycopy(this.g, this.k, aVarArr, 0, i4);
            System.arraycopy(this.h, this.k, formatArr, 0, i4);
            System.arraycopy(this.f5315b, this.k, iArr, 0, i4);
            int i5 = this.k;
            System.arraycopy(this.f5316c, 0, jArr, i4, i5);
            System.arraycopy(this.f, 0, jArr2, i4, i5);
            System.arraycopy(this.e, 0, iArr2, i4, i5);
            System.arraycopy(this.f5317d, 0, iArr3, i4, i5);
            System.arraycopy(this.g, 0, aVarArr, i4, i5);
            System.arraycopy(this.h, 0, formatArr, i4, i5);
            System.arraycopy(this.f5315b, 0, iArr, i4, i5);
            this.f5316c = jArr;
            this.f = jArr2;
            this.e = iArr2;
            this.f5317d = iArr3;
            this.g = aVarArr;
            this.h = formatArr;
            this.f5315b = iArr;
            this.k = 0;
            this.i = this.f5314a;
            this.f5314a = i3;
        }
    }

    public synchronized boolean a(long j) {
        boolean z = false;
        if (this.i == 0) {
            if (j > this.m) {
                z = true;
            }
            return z;
        } else if (Math.max(this.m, e(this.l)) >= j) {
            return false;
        } else {
            int i = this.i;
            int f = f(this.i - 1);
            while (i > this.l && this.f[f] >= j) {
                i--;
                f--;
                if (f == -1) {
                    f = this.f5314a - 1;
                }
            }
            a(this.j + i);
            return true;
        }
    }

    private int a(int i, int i2, long j, boolean z) {
        int i3 = i;
        int i4 = -1;
        for (int i5 = 0; i5 < i2 && this.f[i3] <= j; i5++) {
            if (!z || (this.e[i3] & 1) != 0) {
                i4 = i5;
            }
            i3++;
            if (i3 == this.f5314a) {
                i3 = 0;
            }
        }
        return i4;
    }
}
