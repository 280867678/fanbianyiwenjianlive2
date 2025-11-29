package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.v */
/* loaded from: classes.dex */
public final class SampleMetadataQueue {

    /* renamed from: a */
    private static final int f16892a = 1000;

    /* renamed from: c */
    private int[] f16894c;

    /* renamed from: d */
    private long[] f16895d;

    /* renamed from: e */
    private int[] f16896e;

    /* renamed from: f */
    private int[] f16897f;

    /* renamed from: g */
    private long[] f16898g;

    /* renamed from: h */
    private TrackOutput.C2185a[] f16899h;

    /* renamed from: i */
    private Format[] f16900i;

    /* renamed from: j */
    private int f16901j;

    /* renamed from: k */
    private int f16902k;

    /* renamed from: l */
    private int f16903l;

    /* renamed from: m */
    private int f16904m;

    /* renamed from: r */
    private Format f16909r;

    /* renamed from: s */
    private int f16910s;

    /* renamed from: b */
    private int f16893b = 1000;

    /* renamed from: n */
    private long f16905n = Long.MIN_VALUE;

    /* renamed from: o */
    private long f16906o = Long.MIN_VALUE;

    /* renamed from: q */
    private boolean f16908q = true;

    /* renamed from: p */
    private boolean f16907p = true;

    /* compiled from: SampleMetadataQueue.java */
    /* renamed from: com.google.android.exoplayer2.source.v$a */
    /* loaded from: classes.dex */
    public static final class C2396a {

        /* renamed from: a */
        public int f16911a;

        /* renamed from: b */
        public long f16912b;

        /* renamed from: c */
        public TrackOutput.C2185a f16913c;
    }

    public SampleMetadataQueue() {
        int i = this.f16893b;
        this.f16894c = new int[i];
        this.f16895d = new long[i];
        this.f16898g = new long[i];
        this.f16897f = new int[i];
        this.f16896e = new int[i];
        this.f16899h = new TrackOutput.C2185a[i];
        this.f16900i = new Format[i];
    }

    /* renamed from: a */
    public void m21409a(boolean z) {
        this.f16901j = 0;
        this.f16902k = 0;
        this.f16903l = 0;
        this.f16904m = 0;
        this.f16907p = true;
        this.f16905n = Long.MIN_VALUE;
        this.f16906o = Long.MIN_VALUE;
        if (z) {
            this.f16909r = null;
            this.f16908q = true;
        }
    }

    /* renamed from: a */
    public int m21417a() {
        return this.f16902k + this.f16901j;
    }

    /* renamed from: a */
    public long m21416a(int i) {
        int f;
        int a = m21417a() - i;
        Assertions.m20402a(a >= 0 && a <= this.f16901j - this.f16904m);
        this.f16901j -= a;
        this.f16906o = Math.max(this.f16905n, m21399e(this.f16901j));
        int i2 = this.f16901j;
        if (i2 == 0) {
            return 0L;
        }
        return this.f16895d[m21397f(i2 - 1)] + this.f16896e[f];
    }

    /* renamed from: b */
    public void m21407b(int i) {
        this.f16910s = i;
    }

    /* renamed from: b */
    public int m21408b() {
        return this.f16902k;
    }

    /* renamed from: c */
    public int m21404c() {
        return this.f16902k + this.f16904m;
    }

    /* renamed from: d */
    public int m21402d() {
        return m21400e() ? this.f16894c[m21397f(this.f16904m)] : this.f16910s;
    }

    /* renamed from: e */
    public synchronized boolean m21400e() {
        return this.f16904m != this.f16901j;
    }

    /* renamed from: f */
    public synchronized Format m21398f() {
        return this.f16908q ? null : this.f16909r;
    }

    /* renamed from: g */
    public synchronized long m21396g() {
        return this.f16906o;
    }

    /* renamed from: h */
    public synchronized long m21395h() {
        return this.f16901j == 0 ? Long.MIN_VALUE : this.f16898g[this.f16903l];
    }

    /* renamed from: i */
    public synchronized void m21394i() {
        this.f16904m = 0;
    }

    /* renamed from: a */
    public synchronized int m21410a(FormatHolder mVar, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, Format format, C2396a aVar) {
        if (m21400e()) {
            int f = m21397f(this.f16904m);
            if (!z && this.f16900i[f] == format) {
                if (decoderInputBuffer.m23415f()) {
                    return -3;
                }
                decoderInputBuffer.f13670f = this.f16898g[f];
                decoderInputBuffer.m23410b_(this.f16897f[f]);
                aVar.f16911a = this.f16896e[f];
                aVar.f16912b = this.f16895d[f];
                aVar.f16913c = this.f16899h[f];
                this.f16904m++;
                return -4;
            }
            mVar.f15307a = this.f16900i[f];
            return -5;
        } else if (z2) {
            decoderInputBuffer.m23410b_(4);
            return -4;
        } else if (this.f16909r == null || (!z && this.f16909r == format)) {
            return -3;
        } else {
            mVar.f15307a = this.f16909r;
            return -5;
        }
    }

    /* renamed from: a */
    public synchronized int m21412a(long j, boolean z, boolean z2) {
        int f = m21397f(this.f16904m);
        if (m21400e() && j >= this.f16898g[f] && (j <= this.f16906o || z2)) {
            int a = m21415a(f, this.f16901j - this.f16904m, j, z);
            if (a == -1) {
                return -1;
            }
            this.f16904m += a;
            return a;
        }
        return -1;
    }

    /* renamed from: j */
    public synchronized int m21393j() {
        int i;
        i = this.f16901j - this.f16904m;
        this.f16904m = this.f16901j;
        return i;
    }

    /* renamed from: c */
    public synchronized boolean m21403c(int i) {
        if (this.f16902k > i || i > this.f16902k + this.f16901j) {
            return false;
        }
        this.f16904m = i - this.f16902k;
        return true;
    }

    /* renamed from: b */
    public synchronized long m21405b(long j, boolean z, boolean z2) {
        if (this.f16901j != 0 && j >= this.f16898g[this.f16903l]) {
            int a = m21415a(this.f16903l, (!z2 || this.f16904m == this.f16901j) ? this.f16901j : this.f16904m + 1, j, z);
            if (a == -1) {
                return -1L;
            }
            return m21401d(a);
        }
        return -1L;
    }

    /* renamed from: k */
    public synchronized long m21392k() {
        if (this.f16904m == 0) {
            return -1L;
        }
        return m21401d(this.f16904m);
    }

    /* renamed from: l */
    public synchronized long m21391l() {
        if (this.f16901j == 0) {
            return -1L;
        }
        return m21401d(this.f16901j);
    }

    /* renamed from: a */
    public synchronized boolean m21411a(Format format) {
        if (format == null) {
            this.f16908q = true;
            return false;
        }
        this.f16908q = false;
        if (C2493ab.m20370a(format, this.f16909r)) {
            return false;
        }
        this.f16909r = format;
        return true;
    }

    /* renamed from: a */
    public synchronized void m21413a(long j, int i, long j2, int i2, TrackOutput.C2185a aVar) {
        if (this.f16907p) {
            if ((i & 1) != 0) {
                this.f16907p = false;
            } else {
                return;
            }
        }
        Assertions.m20400b(!this.f16908q);
        m21414a(j);
        int f = m21397f(this.f16901j);
        this.f16898g[f] = j;
        this.f16895d[f] = j2;
        this.f16896e[f] = i2;
        this.f16897f[f] = i;
        this.f16899h[f] = aVar;
        this.f16900i[f] = this.f16909r;
        this.f16894c[f] = this.f16910s;
        this.f16901j++;
        if (this.f16901j == this.f16893b) {
            int i3 = this.f16893b + 1000;
            int[] iArr = new int[i3];
            long[] jArr = new long[i3];
            long[] jArr2 = new long[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            TrackOutput.C2185a[] aVarArr = new TrackOutput.C2185a[i3];
            Format[] formatArr = new Format[i3];
            int i4 = this.f16893b - this.f16903l;
            System.arraycopy(this.f16895d, this.f16903l, jArr, 0, i4);
            System.arraycopy(this.f16898g, this.f16903l, jArr2, 0, i4);
            System.arraycopy(this.f16897f, this.f16903l, iArr2, 0, i4);
            System.arraycopy(this.f16896e, this.f16903l, iArr3, 0, i4);
            System.arraycopy(this.f16899h, this.f16903l, aVarArr, 0, i4);
            System.arraycopy(this.f16900i, this.f16903l, formatArr, 0, i4);
            System.arraycopy(this.f16894c, this.f16903l, iArr, 0, i4);
            int i5 = this.f16903l;
            System.arraycopy(this.f16895d, 0, jArr, i4, i5);
            System.arraycopy(this.f16898g, 0, jArr2, i4, i5);
            System.arraycopy(this.f16897f, 0, iArr2, i4, i5);
            System.arraycopy(this.f16896e, 0, iArr3, i4, i5);
            System.arraycopy(this.f16899h, 0, aVarArr, i4, i5);
            System.arraycopy(this.f16900i, 0, formatArr, i4, i5);
            System.arraycopy(this.f16894c, 0, iArr, i4, i5);
            this.f16895d = jArr;
            this.f16898g = jArr2;
            this.f16897f = iArr2;
            this.f16896e = iArr3;
            this.f16899h = aVarArr;
            this.f16900i = formatArr;
            this.f16894c = iArr;
            this.f16903l = 0;
            this.f16901j = this.f16893b;
            this.f16893b = i3;
        }
    }

    /* renamed from: a */
    public synchronized void m21414a(long j) {
        this.f16906o = Math.max(this.f16906o, j);
    }

    /* renamed from: b */
    public synchronized boolean m21406b(long j) {
        boolean z = false;
        if (this.f16901j == 0) {
            if (j > this.f16905n) {
                z = true;
            }
            return z;
        } else if (Math.max(this.f16905n, m21399e(this.f16904m)) >= j) {
            return false;
        } else {
            int i = this.f16901j;
            int f = m21397f(this.f16901j - 1);
            while (i > this.f16904m && this.f16898g[f] >= j) {
                i--;
                f--;
                if (f == -1) {
                    f = this.f16893b - 1;
                }
            }
            m21416a(this.f16902k + i);
            return true;
        }
    }

    /* renamed from: a */
    private int m21415a(int i, int i2, long j, boolean z) {
        int i3 = i;
        int i4 = -1;
        for (int i5 = 0; i5 < i2 && this.f16898g[i3] <= j; i5++) {
            if (!z || (this.f16897f[i3] & 1) != 0) {
                i4 = i5;
            }
            i3++;
            if (i3 == this.f16893b) {
                i3 = 0;
            }
        }
        return i4;
    }

    /* renamed from: d */
    private long m21401d(int i) {
        int i2;
        this.f16905n = Math.max(this.f16905n, m21399e(i));
        this.f16901j -= i;
        this.f16902k += i;
        this.f16903l += i;
        int i3 = this.f16903l;
        int i4 = this.f16893b;
        if (i3 >= i4) {
            this.f16903l = i3 - i4;
        }
        this.f16904m -= i;
        if (this.f16904m < 0) {
            this.f16904m = 0;
        }
        if (this.f16901j != 0) {
            return this.f16895d[this.f16903l];
        }
        int i5 = this.f16903l;
        if (i5 == 0) {
            i5 = this.f16893b;
        }
        return this.f16895d[i5 - 1] + this.f16896e[i2];
    }

    /* renamed from: e */
    private long m21399e(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int f = m21397f(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f16898g[f]);
            if ((this.f16897f[f] & 1) != 0) {
                break;
            }
            f--;
            if (f == -1) {
                f = this.f16893b - 1;
            }
        }
        return j;
    }

    /* renamed from: f */
    private int m21397f(int i) {
        int i2 = this.f16903l + i;
        int i3 = this.f16893b;
        return i2 < i3 ? i2 : i2 - i3;
    }
}
