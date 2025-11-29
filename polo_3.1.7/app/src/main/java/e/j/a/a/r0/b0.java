package e.j.a.a.r0;

import com.google.android.exoplayer2.Format;
import e.j.a.a.m0.q;
import e.j.a.a.o;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;

/* compiled from: SampleMetadataQueue.java */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: b  reason: collision with root package name */
    public int[] f9849b;

    /* renamed from: c  reason: collision with root package name */
    public long[] f9850c;

    /* renamed from: d  reason: collision with root package name */
    public int[] f9851d;

    /* renamed from: e  reason: collision with root package name */
    public int[] f9852e;

    /* renamed from: f  reason: collision with root package name */
    public long[] f9853f;

    /* renamed from: g  reason: collision with root package name */
    public q.a[] f9854g;

    /* renamed from: h  reason: collision with root package name */
    public Format[] f9855h;

    /* renamed from: i  reason: collision with root package name */
    public int f9856i;
    public int j;
    public int k;
    public int l;
    public Format q;
    public int r;

    /* renamed from: a  reason: collision with root package name */
    public int f9848a = 1000;
    public long m = Long.MIN_VALUE;
    public long n = Long.MIN_VALUE;
    public boolean p = true;
    public boolean o = true;

    /* compiled from: SampleMetadataQueue.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f9857a;

        /* renamed from: b  reason: collision with root package name */
        public long f9858b;

        /* renamed from: c  reason: collision with root package name */
        public q.a f9859c;
    }

    public b0() {
        int i2 = this.f9848a;
        this.f9849b = new int[i2];
        this.f9850c = new long[i2];
        this.f9853f = new long[i2];
        this.f9852e = new int[i2];
        this.f9851d = new int[i2];
        this.f9854g = new q.a[i2];
        this.f9855h = new Format[i2];
    }

    public void a(boolean z) {
        this.f9856i = 0;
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

    public long b(int i2) {
        int d2;
        int i3 = i() - i2;
        e.a(i3 >= 0 && i3 <= this.f9856i - this.l);
        this.f9856i -= i3;
        this.n = Math.max(this.m, c(this.f9856i));
        int i4 = this.f9856i;
        if (i4 == 0) {
            return 0L;
        }
        return this.f9850c[d(i4 - 1)] + this.f9851d[d2];
    }

    public synchronized long c() {
        if (this.l == 0) {
            return -1L;
        }
        return a(this.l);
    }

    public int d() {
        return this.j;
    }

    public synchronized long e() {
        return this.f9856i == 0 ? Long.MIN_VALUE : this.f9853f[this.k];
    }

    public void f(int i2) {
        this.r = i2;
    }

    public int g() {
        return this.j + this.l;
    }

    public synchronized Format h() {
        return this.p ? null : this.q;
    }

    public int i() {
        return this.j + this.f9856i;
    }

    public synchronized boolean j() {
        return this.l != this.f9856i;
    }

    public int k() {
        return j() ? this.f9849b[d(this.l)] : this.r;
    }

    public synchronized void l() {
        this.l = 0;
    }

    public final int d(int i2) {
        int i3 = this.k + i2;
        int i4 = this.f9848a;
        return i3 < i4 ? i3 : i3 - i4;
    }

    public synchronized boolean e(int i2) {
        if (this.j > i2 || i2 > this.j + this.f9856i) {
            return false;
        }
        this.l = i2 - this.j;
        return true;
    }

    public synchronized long f() {
        return this.n;
    }

    public final long c(int i2) {
        long j = Long.MIN_VALUE;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int d2 = d(i2 - 1);
        for (int i3 = 0; i3 < i2; i3++) {
            j = Math.max(j, this.f9853f[d2]);
            if ((this.f9852e[d2] & 1) != 0) {
                break;
            }
            d2--;
            if (d2 == -1) {
                d2 = this.f9848a - 1;
            }
        }
        return j;
    }

    public synchronized long b(long j, boolean z, boolean z2) {
        if (this.f9856i != 0 && j >= this.f9853f[this.k]) {
            int a2 = a(this.k, (!z2 || this.l == this.f9856i) ? this.f9856i : this.l + 1, j, z);
            if (a2 == -1) {
                return -1L;
            }
            return a(a2);
        }
        return -1L;
    }

    public synchronized int a(o oVar, e.j.a.a.j0.e eVar, boolean z, boolean z2, Format format, a aVar) {
        if (j()) {
            int d2 = d(this.l);
            if (!z && this.f9855h[d2] == format) {
                if (eVar.h()) {
                    return -3;
                }
                eVar.f9097e = this.f9853f[d2];
                eVar.e(this.f9852e[d2]);
                aVar.f9857a = this.f9851d[d2];
                aVar.f9858b = this.f9850c[d2];
                aVar.f9859c = this.f9854g[d2];
                this.l++;
                return -4;
            }
            oVar.f9797a = this.f9855h[d2];
            return -5;
        } else if (z2) {
            eVar.e(4);
            return -4;
        } else if (this.q == null || (!z && this.q == format)) {
            return -3;
        } else {
            oVar.f9797a = this.q;
            return -5;
        }
    }

    public synchronized long b() {
        if (this.f9856i == 0) {
            return -1L;
        }
        return a(this.f9856i);
    }

    public synchronized void b(long j) {
        this.n = Math.max(this.n, j);
    }

    public synchronized int a(long j, boolean z, boolean z2) {
        int d2 = d(this.l);
        if (j() && j >= this.f9853f[d2] && (j <= this.n || z2)) {
            int a2 = a(d2, this.f9856i - this.l, j, z);
            if (a2 == -1) {
                return -1;
            }
            this.l += a2;
            return a2;
        }
        return -1;
    }

    public synchronized int a() {
        int i2;
        i2 = this.f9856i - this.l;
        this.l = this.f9856i;
        return i2;
    }

    public synchronized boolean a(Format format) {
        if (format == null) {
            this.p = true;
            return false;
        }
        this.p = false;
        if (i0.a(format, this.q)) {
            return false;
        }
        this.q = format;
        return true;
    }

    public synchronized void a(long j, int i2, long j2, int i3, q.a aVar) {
        if (this.o) {
            if ((i2 & 1) != 0) {
                this.o = false;
            } else {
                return;
            }
        }
        e.b(!this.p);
        b(j);
        int d2 = d(this.f9856i);
        this.f9853f[d2] = j;
        this.f9850c[d2] = j2;
        this.f9851d[d2] = i3;
        this.f9852e[d2] = i2;
        this.f9854g[d2] = aVar;
        this.f9855h[d2] = this.q;
        this.f9849b[d2] = this.r;
        this.f9856i++;
        if (this.f9856i == this.f9848a) {
            int i4 = this.f9848a + 1000;
            int[] iArr = new int[i4];
            long[] jArr = new long[i4];
            long[] jArr2 = new long[i4];
            int[] iArr2 = new int[i4];
            int[] iArr3 = new int[i4];
            q.a[] aVarArr = new q.a[i4];
            Format[] formatArr = new Format[i4];
            int i5 = this.f9848a - this.k;
            System.arraycopy(this.f9850c, this.k, jArr, 0, i5);
            System.arraycopy(this.f9853f, this.k, jArr2, 0, i5);
            System.arraycopy(this.f9852e, this.k, iArr2, 0, i5);
            System.arraycopy(this.f9851d, this.k, iArr3, 0, i5);
            System.arraycopy(this.f9854g, this.k, aVarArr, 0, i5);
            System.arraycopy(this.f9855h, this.k, formatArr, 0, i5);
            System.arraycopy(this.f9849b, this.k, iArr, 0, i5);
            int i6 = this.k;
            System.arraycopy(this.f9850c, 0, jArr, i5, i6);
            System.arraycopy(this.f9853f, 0, jArr2, i5, i6);
            System.arraycopy(this.f9852e, 0, iArr2, i5, i6);
            System.arraycopy(this.f9851d, 0, iArr3, i5, i6);
            System.arraycopy(this.f9854g, 0, aVarArr, i5, i6);
            System.arraycopy(this.f9855h, 0, formatArr, i5, i6);
            System.arraycopy(this.f9849b, 0, iArr, i5, i6);
            this.f9850c = jArr;
            this.f9853f = jArr2;
            this.f9852e = iArr2;
            this.f9851d = iArr3;
            this.f9854g = aVarArr;
            this.f9855h = formatArr;
            this.f9849b = iArr;
            this.k = 0;
            this.f9856i = this.f9848a;
            this.f9848a = i4;
        }
    }

    public synchronized boolean a(long j) {
        boolean z = false;
        if (this.f9856i == 0) {
            if (j > this.m) {
                z = true;
            }
            return z;
        } else if (Math.max(this.m, c(this.l)) >= j) {
            return false;
        } else {
            int i2 = this.f9856i;
            int d2 = d(this.f9856i - 1);
            while (i2 > this.l && this.f9853f[d2] >= j) {
                i2--;
                d2--;
                if (d2 == -1) {
                    d2 = this.f9848a - 1;
                }
            }
            b(this.j + i2);
            return true;
        }
    }

    public final int a(int i2, int i3, long j, boolean z) {
        int i4 = i2;
        int i5 = -1;
        for (int i6 = 0; i6 < i3 && this.f9853f[i4] <= j; i6++) {
            if (!z || (this.f9852e[i4] & 1) != 0) {
                i5 = i6;
            }
            i4++;
            if (i4 == this.f9848a) {
                i4 = 0;
            }
        }
        return i5;
    }

    public final long a(int i2) {
        int i3;
        this.m = Math.max(this.m, c(i2));
        this.f9856i -= i2;
        this.j += i2;
        this.k += i2;
        int i4 = this.k;
        int i5 = this.f9848a;
        if (i4 >= i5) {
            this.k = i4 - i5;
        }
        this.l -= i2;
        if (this.l < 0) {
            this.l = 0;
        }
        if (this.f9856i != 0) {
            return this.f9850c[this.k];
        }
        int i6 = this.k;
        if (i6 == 0) {
            i6 = this.f9848a;
        }
        return this.f9850c[i6 - 1] + this.f9851d[i3];
    }
}
