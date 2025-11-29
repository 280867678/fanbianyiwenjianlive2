package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.v */
/* loaded from: classes4.dex */
public final class C6583v {

    /* renamed from: a */
    private static final int f21041a = 1000;

    /* renamed from: c */
    private int[] f21043c;

    /* renamed from: d */
    private long[] f21044d;

    /* renamed from: e */
    private int[] f21045e;

    /* renamed from: f */
    private int[] f21046f;

    /* renamed from: g */
    private long[] f21047g;

    /* renamed from: h */
    private AbstractC6234o.C6235a[] f21048h;

    /* renamed from: i */
    private Format[] f21049i;

    /* renamed from: j */
    private int f21050j;

    /* renamed from: k */
    private int f21051k;

    /* renamed from: l */
    private int f21052l;

    /* renamed from: m */
    private int f21053m;

    /* renamed from: r */
    private Format f21058r;

    /* renamed from: s */
    private int f21059s;

    /* renamed from: b */
    private int f21042b = 1000;

    /* renamed from: n */
    private long f21054n = Long.MIN_VALUE;

    /* renamed from: o */
    private long f21055o = Long.MIN_VALUE;

    /* renamed from: q */
    private boolean f21057q = true;

    /* renamed from: p */
    private boolean f21056p = true;

    /* renamed from: com.google.android.exoplayer2.source.v$a */
    /* loaded from: classes4.dex */
    public static final class C6584a {

        /* renamed from: a */
        public int f21060a;

        /* renamed from: b */
        public long f21061b;

        /* renamed from: c */
        public AbstractC6234o.C6235a f21062c;
    }

    public C6583v() {
        int i = this.f21042b;
        this.f21043c = new int[i];
        this.f21044d = new long[i];
        this.f21047g = new long[i];
        this.f21046f = new int[i];
        this.f21045e = new int[i];
        this.f21048h = new AbstractC6234o.C6235a[i];
        this.f21049i = new Format[i];
    }

    /* renamed from: a */
    public void m48834a(boolean z) {
        this.f21050j = 0;
        this.f21051k = 0;
        this.f21052l = 0;
        this.f21053m = 0;
        this.f21056p = true;
        this.f21054n = Long.MIN_VALUE;
        this.f21055o = Long.MIN_VALUE;
        if (z) {
            this.f21058r = null;
            this.f21057q = true;
        }
    }

    /* renamed from: a */
    public int m48842a() {
        return this.f21051k + this.f21050j;
    }

    /* renamed from: a */
    public long m48841a(int i) {
        int f;
        int a = m48842a() - i;
        C6808a.m47824a(a >= 0 && a <= this.f21050j - this.f21053m);
        this.f21050j -= a;
        this.f21055o = Math.max(this.f21054n, m48824e(this.f21050j));
        int i2 = this.f21050j;
        if (i2 == 0) {
            return 0L;
        }
        return this.f21044d[m48822f(i2 - 1)] + this.f21045e[f];
    }

    /* renamed from: b */
    public void m48832b(int i) {
        this.f21059s = i;
    }

    /* renamed from: b */
    public int m48833b() {
        return this.f21051k;
    }

    /* renamed from: c */
    public int m48829c() {
        return this.f21051k + this.f21053m;
    }

    /* renamed from: d */
    public int m48827d() {
        return m48825e() ? this.f21043c[m48822f(this.f21053m)] : this.f21059s;
    }

    /* renamed from: e */
    public synchronized boolean m48825e() {
        return this.f21053m != this.f21050j;
    }

    /* renamed from: f */
    public synchronized Format m48823f() {
        return this.f21057q ? null : this.f21058r;
    }

    /* renamed from: g */
    public synchronized long m48821g() {
        return this.f21055o;
    }

    /* renamed from: h */
    public synchronized long m48820h() {
        return this.f21050j == 0 ? Long.MIN_VALUE : this.f21047g[this.f21052l];
    }

    /* renamed from: i */
    public synchronized void m48819i() {
        this.f21053m = 0;
    }

    /* renamed from: a */
    public synchronized int m48835a(C6300n nVar, C6033e eVar, boolean z, boolean z2, Format format, C6584a aVar) {
        if (m48825e()) {
            int f = m48822f(this.f21053m);
            if (!z && this.f21049i[f] == format) {
                if (eVar.m50763f()) {
                    return -3;
                }
                eVar.f17826f = this.f21047g[f];
                eVar.m50775d_(this.f21046f[f]);
                aVar.f21060a = this.f21045e[f];
                aVar.f21061b = this.f21044d[f];
                aVar.f21062c = this.f21048h[f];
                this.f21053m++;
                return -4;
            }
            nVar.f19675a = this.f21049i[f];
            return -5;
        } else if (z2) {
            eVar.m50775d_(4);
            return -4;
        } else if (this.f21058r == null || (!z && this.f21058r == format)) {
            return -3;
        } else {
            nVar.f19675a = this.f21058r;
            return -5;
        }
    }

    /* renamed from: a */
    public synchronized int m48837a(long j, boolean z, boolean z2) {
        int f = m48822f(this.f21053m);
        if (m48825e() && j >= this.f21047g[f] && (j <= this.f21055o || z2)) {
            int a = m48840a(f, this.f21050j - this.f21053m, j, z);
            if (a == -1) {
                return -1;
            }
            this.f21053m += a;
            return a;
        }
        return -1;
    }

    /* renamed from: j */
    public synchronized int m48818j() {
        int i;
        i = this.f21050j - this.f21053m;
        this.f21053m = this.f21050j;
        return i;
    }

    /* renamed from: c */
    public synchronized boolean m48828c(int i) {
        if (this.f21051k > i || i > this.f21051k + this.f21050j) {
            return false;
        }
        this.f21053m = i - this.f21051k;
        return true;
    }

    /* renamed from: b */
    public synchronized long m48830b(long j, boolean z, boolean z2) {
        if (this.f21050j != 0 && j >= this.f21047g[this.f21052l]) {
            int a = m48840a(this.f21052l, (!z2 || this.f21053m == this.f21050j) ? this.f21050j : this.f21053m + 1, j, z);
            if (a == -1) {
                return -1L;
            }
            return m48826d(a);
        }
        return -1L;
    }

    /* renamed from: k */
    public synchronized long m48817k() {
        if (this.f21053m == 0) {
            return -1L;
        }
        return m48826d(this.f21053m);
    }

    /* renamed from: l */
    public synchronized long m48816l() {
        if (this.f21050j == 0) {
            return -1L;
        }
        return m48826d(this.f21050j);
    }

    /* renamed from: a */
    public synchronized boolean m48836a(Format format) {
        if (format == null) {
            this.f21057q = true;
            return false;
        }
        this.f21057q = false;
        if (C6812ad.m47778a(format, this.f21058r)) {
            return false;
        }
        this.f21058r = format;
        return true;
    }

    /* renamed from: a */
    public synchronized void m48838a(long j, int i, long j2, int i2, AbstractC6234o.C6235a aVar) {
        if (this.f21056p) {
            if ((i & 1) != 0) {
                this.f21056p = false;
            } else {
                return;
            }
        }
        C6808a.m47822b(!this.f21057q);
        m48839a(j);
        int f = m48822f(this.f21050j);
        this.f21047g[f] = j;
        this.f21044d[f] = j2;
        this.f21045e[f] = i2;
        this.f21046f[f] = i;
        this.f21048h[f] = aVar;
        this.f21049i[f] = this.f21058r;
        this.f21043c[f] = this.f21059s;
        this.f21050j++;
        if (this.f21050j == this.f21042b) {
            int i3 = this.f21042b + 1000;
            int[] iArr = new int[i3];
            long[] jArr = new long[i3];
            long[] jArr2 = new long[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            AbstractC6234o.C6235a[] aVarArr = new AbstractC6234o.C6235a[i3];
            Format[] formatArr = new Format[i3];
            int i4 = this.f21042b - this.f21052l;
            System.arraycopy(this.f21044d, this.f21052l, jArr, 0, i4);
            System.arraycopy(this.f21047g, this.f21052l, jArr2, 0, i4);
            System.arraycopy(this.f21046f, this.f21052l, iArr2, 0, i4);
            System.arraycopy(this.f21045e, this.f21052l, iArr3, 0, i4);
            System.arraycopy(this.f21048h, this.f21052l, aVarArr, 0, i4);
            System.arraycopy(this.f21049i, this.f21052l, formatArr, 0, i4);
            System.arraycopy(this.f21043c, this.f21052l, iArr, 0, i4);
            int i5 = this.f21052l;
            System.arraycopy(this.f21044d, 0, jArr, i4, i5);
            System.arraycopy(this.f21047g, 0, jArr2, i4, i5);
            System.arraycopy(this.f21046f, 0, iArr2, i4, i5);
            System.arraycopy(this.f21045e, 0, iArr3, i4, i5);
            System.arraycopy(this.f21048h, 0, aVarArr, i4, i5);
            System.arraycopy(this.f21049i, 0, formatArr, i4, i5);
            System.arraycopy(this.f21043c, 0, iArr, i4, i5);
            this.f21044d = jArr;
            this.f21047g = jArr2;
            this.f21046f = iArr2;
            this.f21045e = iArr3;
            this.f21048h = aVarArr;
            this.f21049i = formatArr;
            this.f21043c = iArr;
            this.f21052l = 0;
            this.f21050j = this.f21042b;
            this.f21042b = i3;
        }
    }

    /* renamed from: a */
    public synchronized void m48839a(long j) {
        this.f21055o = Math.max(this.f21055o, j);
    }

    /* renamed from: b */
    public synchronized boolean m48831b(long j) {
        boolean z = false;
        if (this.f21050j == 0) {
            if (j > this.f21054n) {
                z = true;
            }
            return z;
        } else if (Math.max(this.f21054n, m48824e(this.f21053m)) >= j) {
            return false;
        } else {
            int i = this.f21050j;
            int f = m48822f(this.f21050j - 1);
            while (i > this.f21053m && this.f21047g[f] >= j) {
                i--;
                f--;
                if (f == -1) {
                    f = this.f21042b - 1;
                }
            }
            m48841a(this.f21051k + i);
            return true;
        }
    }

    /* renamed from: a */
    private int m48840a(int i, int i2, long j, boolean z) {
        int i3 = i;
        int i4 = -1;
        for (int i5 = 0; i5 < i2 && this.f21047g[i3] <= j; i5++) {
            if (!z || (this.f21046f[i3] & 1) != 0) {
                i4 = i5;
            }
            i3++;
            if (i3 == this.f21042b) {
                i3 = 0;
            }
        }
        return i4;
    }

    /* renamed from: d */
    private long m48826d(int i) {
        int i2;
        this.f21054n = Math.max(this.f21054n, m48824e(i));
        this.f21050j -= i;
        this.f21051k += i;
        this.f21052l += i;
        int i3 = this.f21052l;
        int i4 = this.f21042b;
        if (i3 >= i4) {
            this.f21052l = i3 - i4;
        }
        this.f21053m -= i;
        if (this.f21053m < 0) {
            this.f21053m = 0;
        }
        if (this.f21050j != 0) {
            return this.f21044d[this.f21052l];
        }
        int i5 = this.f21052l;
        if (i5 == 0) {
            i5 = this.f21042b;
        }
        return this.f21044d[i5 - 1] + this.f21045e[i2];
    }

    /* renamed from: e */
    private long m48824e(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int f = m48822f(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f21047g[f]);
            if ((this.f21046f[f] & 1) != 0) {
                break;
            }
            f--;
            if (f == -1) {
                f = this.f21042b - 1;
            }
        }
        return j;
    }

    /* renamed from: f */
    private int m48822f(int i) {
        int i2 = this.f21052l + i;
        int i3 = this.f21042b;
        return i2 < i3 ? i2 : i2 - i3;
    }
}
