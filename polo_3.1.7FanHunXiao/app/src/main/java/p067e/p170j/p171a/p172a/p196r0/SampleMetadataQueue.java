package p067e.p170j.p171a.p172a.p196r0;

import com.google.android.exoplayer2.Format;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.b0 */
/* loaded from: classes.dex */
public final class SampleMetadataQueue {

    /* renamed from: b */
    public int[] f14886b;

    /* renamed from: c */
    public long[] f14887c;

    /* renamed from: d */
    public int[] f14888d;

    /* renamed from: e */
    public int[] f14889e;

    /* renamed from: f */
    public long[] f14890f;

    /* renamed from: g */
    public TrackOutput.C4411a[] f14891g;

    /* renamed from: h */
    public Format[] f14892h;

    /* renamed from: i */
    public int f14893i;

    /* renamed from: j */
    public int f14894j;

    /* renamed from: k */
    public int f14895k;

    /* renamed from: l */
    public int f14896l;

    /* renamed from: q */
    public Format f14901q;

    /* renamed from: r */
    public int f14902r;

    /* renamed from: a */
    public int f14885a = 1000;

    /* renamed from: m */
    public long f14897m = Long.MIN_VALUE;

    /* renamed from: n */
    public long f14898n = Long.MIN_VALUE;

    /* renamed from: p */
    public boolean f14900p = true;

    /* renamed from: o */
    public boolean f14899o = true;

    /* compiled from: SampleMetadataQueue.java */
    /* renamed from: e.j.a.a.r0.b0$a */
    /* loaded from: classes.dex */
    public static final class C4488a {

        /* renamed from: a */
        public int f14903a;

        /* renamed from: b */
        public long f14904b;

        /* renamed from: c */
        public TrackOutput.C4411a f14905c;
    }

    public SampleMetadataQueue() {
        int i = this.f14885a;
        this.f14886b = new int[i];
        this.f14887c = new long[i];
        this.f14890f = new long[i];
        this.f14889e = new int[i];
        this.f14888d = new int[i];
        this.f14891g = new TrackOutput.C4411a[i];
        this.f14892h = new Format[i];
    }

    /* renamed from: a */
    public void m7635a(boolean z) {
        this.f14893i = 0;
        this.f14894j = 0;
        this.f14895k = 0;
        this.f14896l = 0;
        this.f14899o = true;
        this.f14897m = Long.MIN_VALUE;
        this.f14898n = Long.MIN_VALUE;
        if (z) {
            this.f14901q = null;
            this.f14900p = true;
        }
    }

    /* renamed from: b */
    public long m7633b(int i) {
        int d;
        int i2 = m7620i() - i;
        Assertions.m6343a(i2 >= 0 && i2 <= this.f14893i - this.f14896l);
        this.f14893i -= i2;
        this.f14898n = Math.max(this.f14897m, m7629c(this.f14893i));
        int i3 = this.f14893i;
        if (i3 == 0) {
            return 0L;
        }
        return this.f14887c[m7627d(i3 - 1)] + this.f14888d[d];
    }

    /* renamed from: c */
    public synchronized long m7630c() {
        if (this.f14896l == 0) {
            return -1L;
        }
        return m7642a(this.f14896l);
    }

    /* renamed from: d */
    public int m7628d() {
        return this.f14894j;
    }

    /* renamed from: e */
    public synchronized long m7626e() {
        return this.f14893i == 0 ? Long.MIN_VALUE : this.f14890f[this.f14895k];
    }

    /* renamed from: f */
    public void m7623f(int i) {
        this.f14902r = i;
    }

    /* renamed from: g */
    public int m7622g() {
        return this.f14894j + this.f14896l;
    }

    /* renamed from: h */
    public synchronized Format m7621h() {
        return this.f14900p ? null : this.f14901q;
    }

    /* renamed from: i */
    public int m7620i() {
        return this.f14894j + this.f14893i;
    }

    /* renamed from: j */
    public synchronized boolean m7619j() {
        return this.f14896l != this.f14893i;
    }

    /* renamed from: k */
    public int m7618k() {
        return m7619j() ? this.f14886b[m7627d(this.f14896l)] : this.f14902r;
    }

    /* renamed from: l */
    public synchronized void m7617l() {
        this.f14896l = 0;
    }

    /* renamed from: d */
    public final int m7627d(int i) {
        int i2 = this.f14895k + i;
        int i3 = this.f14885a;
        return i2 < i3 ? i2 : i2 - i3;
    }

    /* renamed from: e */
    public synchronized boolean m7625e(int i) {
        if (this.f14894j > i || i > this.f14894j + this.f14893i) {
            return false;
        }
        this.f14896l = i - this.f14894j;
        return true;
    }

    /* renamed from: f */
    public synchronized long m7624f() {
        return this.f14898n;
    }

    /* renamed from: c */
    public final long m7629c(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int d = m7627d(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f14890f[d]);
            if ((this.f14889e[d] & 1) != 0) {
                break;
            }
            d--;
            if (d == -1) {
                d = this.f14885a - 1;
            }
        }
        return j;
    }

    /* renamed from: b */
    public synchronized long m7631b(long j, boolean z, boolean z2) {
        if (this.f14893i != 0 && j >= this.f14890f[this.f14895k]) {
            int a = m7641a(this.f14895k, (!z2 || this.f14896l == this.f14893i) ? this.f14893i : this.f14896l + 1, j, z);
            if (a == -1) {
                return -1L;
            }
            return m7642a(a);
        }
        return -1L;
    }

    /* renamed from: a */
    public synchronized int m7636a(FormatHolder oVar, DecoderInputBuffer eVar, boolean z, boolean z2, Format format, C4488a aVar) {
        if (m7619j()) {
            int d = m7627d(this.f14896l);
            if (!z && this.f14892h[d] == format) {
                if (eVar.m8506h()) {
                    return -3;
                }
                eVar.f13669e = this.f14890f[d];
                eVar.m8518e(this.f14889e[d]);
                aVar.f14903a = this.f14888d[d];
                aVar.f14904b = this.f14887c[d];
                aVar.f14905c = this.f14891g[d];
                this.f14896l++;
                return -4;
            }
            oVar.f14817a = this.f14892h[d];
            return -5;
        } else if (z2) {
            eVar.m8518e(4);
            return -4;
        } else if (this.f14901q == null || (!z && this.f14901q == format)) {
            return -3;
        } else {
            oVar.f14817a = this.f14901q;
            return -5;
        }
    }

    /* renamed from: b */
    public synchronized long m7634b() {
        if (this.f14893i == 0) {
            return -1L;
        }
        return m7642a(this.f14893i);
    }

    /* renamed from: b */
    public synchronized void m7632b(long j) {
        this.f14898n = Math.max(this.f14898n, j);
    }

    /* renamed from: a */
    public synchronized int m7638a(long j, boolean z, boolean z2) {
        int d = m7627d(this.f14896l);
        if (m7619j() && j >= this.f14890f[d] && (j <= this.f14898n || z2)) {
            int a = m7641a(d, this.f14893i - this.f14896l, j, z);
            if (a == -1) {
                return -1;
            }
            this.f14896l += a;
            return a;
        }
        return -1;
    }

    /* renamed from: a */
    public synchronized int m7643a() {
        int i;
        i = this.f14893i - this.f14896l;
        this.f14896l = this.f14893i;
        return i;
    }

    /* renamed from: a */
    public synchronized boolean m7637a(Format format) {
        if (format == null) {
            this.f14900p = true;
            return false;
        }
        this.f14900p = false;
        if (C4643i0.m6264a(format, this.f14901q)) {
            return false;
        }
        this.f14901q = format;
        return true;
    }

    /* renamed from: a */
    public synchronized void m7639a(long j, int i, long j2, int i2, TrackOutput.C4411a aVar) {
        if (this.f14899o) {
            if ((i & 1) != 0) {
                this.f14899o = false;
            } else {
                return;
            }
        }
        Assertions.m6341b(!this.f14900p);
        m7632b(j);
        int d = m7627d(this.f14893i);
        this.f14890f[d] = j;
        this.f14887c[d] = j2;
        this.f14888d[d] = i2;
        this.f14889e[d] = i;
        this.f14891g[d] = aVar;
        this.f14892h[d] = this.f14901q;
        this.f14886b[d] = this.f14902r;
        this.f14893i++;
        if (this.f14893i == this.f14885a) {
            int i3 = this.f14885a + 1000;
            int[] iArr = new int[i3];
            long[] jArr = new long[i3];
            long[] jArr2 = new long[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            TrackOutput.C4411a[] aVarArr = new TrackOutput.C4411a[i3];
            Format[] formatArr = new Format[i3];
            int i4 = this.f14885a - this.f14895k;
            System.arraycopy(this.f14887c, this.f14895k, jArr, 0, i4);
            System.arraycopy(this.f14890f, this.f14895k, jArr2, 0, i4);
            System.arraycopy(this.f14889e, this.f14895k, iArr2, 0, i4);
            System.arraycopy(this.f14888d, this.f14895k, iArr3, 0, i4);
            System.arraycopy(this.f14891g, this.f14895k, aVarArr, 0, i4);
            System.arraycopy(this.f14892h, this.f14895k, formatArr, 0, i4);
            System.arraycopy(this.f14886b, this.f14895k, iArr, 0, i4);
            int i5 = this.f14895k;
            System.arraycopy(this.f14887c, 0, jArr, i4, i5);
            System.arraycopy(this.f14890f, 0, jArr2, i4, i5);
            System.arraycopy(this.f14889e, 0, iArr2, i4, i5);
            System.arraycopy(this.f14888d, 0, iArr3, i4, i5);
            System.arraycopy(this.f14891g, 0, aVarArr, i4, i5);
            System.arraycopy(this.f14892h, 0, formatArr, i4, i5);
            System.arraycopy(this.f14886b, 0, iArr, i4, i5);
            this.f14887c = jArr;
            this.f14890f = jArr2;
            this.f14889e = iArr2;
            this.f14888d = iArr3;
            this.f14891g = aVarArr;
            this.f14892h = formatArr;
            this.f14886b = iArr;
            this.f14895k = 0;
            this.f14893i = this.f14885a;
            this.f14885a = i3;
        }
    }

    /* renamed from: a */
    public synchronized boolean m7640a(long j) {
        boolean z = false;
        if (this.f14893i == 0) {
            if (j > this.f14897m) {
                z = true;
            }
            return z;
        } else if (Math.max(this.f14897m, m7629c(this.f14896l)) >= j) {
            return false;
        } else {
            int i = this.f14893i;
            int d = m7627d(this.f14893i - 1);
            while (i > this.f14896l && this.f14890f[d] >= j) {
                i--;
                d--;
                if (d == -1) {
                    d = this.f14885a - 1;
                }
            }
            m7633b(this.f14894j + i);
            return true;
        }
    }

    /* renamed from: a */
    public final int m7641a(int i, int i2, long j, boolean z) {
        int i3 = i;
        int i4 = -1;
        for (int i5 = 0; i5 < i2 && this.f14890f[i3] <= j; i5++) {
            if (!z || (this.f14889e[i3] & 1) != 0) {
                i4 = i5;
            }
            i3++;
            if (i3 == this.f14885a) {
                i3 = 0;
            }
        }
        return i4;
    }

    /* renamed from: a */
    public final long m7642a(int i) {
        int i2;
        this.f14897m = Math.max(this.f14897m, m7629c(i));
        this.f14893i -= i;
        this.f14894j += i;
        this.f14895k += i;
        int i3 = this.f14895k;
        int i4 = this.f14885a;
        if (i3 >= i4) {
            this.f14895k = i3 - i4;
        }
        this.f14896l -= i;
        if (this.f14896l < 0) {
            this.f14896l = 0;
        }
        if (this.f14893i != 0) {
            return this.f14887c[this.f14895k];
        }
        int i5 = this.f14895k;
        if (i5 == 0) {
            i5 = this.f14885a;
        }
        return this.f14887c[i5 - 1] + this.f14888d[i2];
    }
}
