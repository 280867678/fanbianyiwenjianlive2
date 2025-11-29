package com.fasterxml.jackson.core.p167e;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.util.InternCache;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.fasterxml.jackson.core.e.a */
/* loaded from: classes3.dex */
public final class C4796a {

    /* renamed from: a */
    static final int f14256a = 6000;

    /* renamed from: b */
    private static final int f14257b = 64;

    /* renamed from: c */
    private static final int f14258c = 65536;

    /* renamed from: d */
    private static final int f14259d = 16;

    /* renamed from: u */
    private static final int f14260u = 33;

    /* renamed from: v */
    private static final int f14261v = 65599;

    /* renamed from: w */
    private static final int f14262w = 31;

    /* renamed from: e */
    private final C4796a f14263e;

    /* renamed from: f */
    private final AtomicReference<C4797a> f14264f;

    /* renamed from: g */
    private final int f14265g;

    /* renamed from: h */
    private boolean f14266h;

    /* renamed from: i */
    private final boolean f14267i;

    /* renamed from: j */
    private int[] f14268j;

    /* renamed from: k */
    private int f14269k;

    /* renamed from: l */
    private int f14270l;

    /* renamed from: m */
    private int f14271m;

    /* renamed from: n */
    private int f14272n;

    /* renamed from: o */
    private int f14273o;

    /* renamed from: p */
    private String[] f14274p;

    /* renamed from: q */
    private int f14275q;

    /* renamed from: r */
    private int f14276r;

    /* renamed from: s */
    private transient boolean f14277s;

    /* renamed from: t */
    private boolean f14278t;

    /* renamed from: e */
    static int m54201e(int i) {
        int i2 = i >> 2;
        if (i2 < 64) {
            return 4;
        }
        if (i2 <= 256) {
            return 5;
        }
        return i2 <= 1024 ? 6 : 7;
    }

    private C4796a(int i, boolean z, int i2, boolean z2) {
        this.f14263e = null;
        this.f14265g = i2;
        this.f14266h = z;
        this.f14267i = z2;
        int i3 = 16;
        if (i >= 16) {
            if (((i - 1) & i) != 0) {
                while (i3 < i) {
                    i3 += i3;
                }
            } else {
                i3 = i;
            }
        }
        this.f14264f = new AtomicReference<>(C4797a.m54184a(i3));
    }

    private C4796a(C4796a aVar, boolean z, int i, boolean z2, C4797a aVar2) {
        this.f14263e = aVar;
        this.f14265g = i;
        this.f14266h = z;
        this.f14267i = z2;
        this.f14264f = null;
        this.f14273o = aVar2.f14280b;
        this.f14269k = aVar2.f14279a;
        this.f14270l = this.f14269k << 2;
        int i2 = this.f14270l;
        this.f14271m = i2 + (i2 >> 1);
        this.f14272n = aVar2.f14281c;
        this.f14268j = aVar2.f14282d;
        this.f14274p = aVar2.f14283e;
        this.f14275q = aVar2.f14284f;
        this.f14276r = aVar2.f14285g;
        this.f14277s = false;
        this.f14278t = true;
    }

    /* renamed from: a */
    public static C4796a m54233a() {
        long currentTimeMillis = System.currentTimeMillis();
        return m54232a((((int) currentTimeMillis) + ((int) (currentTimeMillis >>> 32))) | 1);
    }

    /* renamed from: a */
    protected static C4796a m54232a(int i) {
        return new C4796a(64, true, i, true);
    }

    /* renamed from: b */
    public C4796a m54217b(int i) {
        return new C4796a(this, JsonFactory.Feature.INTERN_FIELD_NAMES.enabledIn(i), this.f14265g, JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(i), this.f14264f.get());
    }

    /* renamed from: b */
    public void m54218b() {
        if (this.f14263e != null && m54202e()) {
            this.f14263e.m54227a(new C4797a(this));
            this.f14278t = true;
        }
    }

    /* renamed from: a */
    private void m54227a(C4797a aVar) {
        int i = aVar.f14280b;
        C4797a aVar2 = this.f14264f.get();
        if (i != aVar2.f14280b) {
            if (i > f14256a) {
                aVar = C4797a.m54184a(64);
            }
            this.f14264f.compareAndSet(aVar2, aVar);
        }
    }

    /* renamed from: c */
    public int m54211c() {
        AtomicReference<C4797a> atomicReference = this.f14264f;
        if (atomicReference != null) {
            return atomicReference.get().f14280b;
        }
        return this.f14273o;
    }

    /* renamed from: d */
    public int m54205d() {
        return this.f14269k;
    }

    /* renamed from: e */
    public boolean m54202e() {
        return !this.f14278t;
    }

    /* renamed from: f */
    public int m54199f() {
        return this.f14265g;
    }

    /* renamed from: g */
    public int m54196g() {
        int i = this.f14270l;
        int i2 = 0;
        for (int i3 = 3; i3 < i; i3 += 4) {
            if (this.f14268j[i3] != 0) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: h */
    public int m54193h() {
        int i = this.f14271m;
        int i2 = 0;
        for (int i3 = this.f14270l + 3; i3 < i; i3 += 4) {
            if (this.f14268j[i3] != 0) {
                i2++;
            }
        }
        return i2;
    }

    /* renamed from: i */
    public int m54192i() {
        int i = this.f14271m + 3;
        int i2 = this.f14269k + i;
        int i3 = 0;
        while (i < i2) {
            if (this.f14268j[i] != 0) {
                i3++;
            }
            i += 4;
        }
        return i3;
    }

    /* renamed from: j */
    public int m54191j() {
        return (this.f14275q - m54185p()) >> 2;
    }

    /* renamed from: k */
    public int m54190k() {
        int i = this.f14269k << 3;
        int i2 = 0;
        for (int i3 = 3; i3 < i; i3 += 4) {
            if (this.f14268j[i3] != 0) {
                i2++;
            }
        }
        return i2;
    }

    public String toString() {
        int g = m54196g();
        int h = m54193h();
        int i = m54192i();
        int j = m54191j();
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", getClass().getName(), Integer.valueOf(this.f14273o), Integer.valueOf(this.f14269k), Integer.valueOf(g), Integer.valueOf(h), Integer.valueOf(i), Integer.valueOf(j), Integer.valueOf(g + h + i + j), Integer.valueOf(m54190k()));
    }

    /* renamed from: c */
    public String m54210c(int i) {
        int f = m54198f(m54204d(i));
        int[] iArr = this.f14268j;
        int i2 = iArr[f + 3];
        if (i2 == 1) {
            if (iArr[f] == i) {
                return this.f14274p[f >> 2];
            }
        } else if (i2 == 0) {
            return null;
        }
        int i3 = this.f14270l + ((f >> 3) << 2);
        int i4 = iArr[i3 + 3];
        if (i4 == 1) {
            if (iArr[i3] == i) {
                return this.f14274p[i3 >> 2];
            }
        } else if (i4 == 0) {
            return null;
        }
        return m54209c(f, i);
    }

    /* renamed from: a */
    public String m54231a(int i, int i2) {
        int f = m54198f(m54216b(i, i2));
        int[] iArr = this.f14268j;
        int i3 = iArr[f + 3];
        if (i3 == 2) {
            if (i == iArr[f] && i2 == iArr[f + 1]) {
                return this.f14274p[f >> 2];
            }
        } else if (i3 == 0) {
            return null;
        }
        int i4 = this.f14270l + ((f >> 3) << 2);
        int i5 = iArr[i4 + 3];
        if (i5 == 2) {
            if (i == iArr[i4] && i2 == iArr[i4 + 1]) {
                return this.f14274p[i4 >> 2];
            }
        } else if (i5 == 0) {
            return null;
        }
        return m54208c(f, i, i2);
    }

    /* renamed from: a */
    public String m54230a(int i, int i2, int i3) {
        int f = m54198f(m54215b(i, i2, i3));
        int[] iArr = this.f14268j;
        int i4 = iArr[f + 3];
        if (i4 == 3) {
            if (i == iArr[f] && iArr[f + 1] == i2 && iArr[f + 2] == i3) {
                return this.f14274p[f >> 2];
            }
        } else if (i4 == 0) {
            return null;
        }
        int i5 = this.f14270l + ((f >> 3) << 2);
        int i6 = iArr[i5 + 3];
        if (i6 == 3) {
            if (i == iArr[i5] && iArr[i5 + 1] == i2 && iArr[i5 + 2] == i3) {
                return this.f14274p[i5 >> 2];
            }
        } else if (i6 == 0) {
            return null;
        }
        return m54229a(f, i, i2, i3);
    }

    /* renamed from: a */
    public String m54220a(int[] iArr, int i) {
        if (i >= 4) {
            int b = m54213b(iArr, i);
            int f = m54198f(b);
            int[] iArr2 = this.f14268j;
            int i2 = iArr2[f + 3];
            if (b == iArr2[f] && i2 == i && m54219a(iArr, i, iArr2[f + 1])) {
                return this.f14274p[f >> 2];
            }
            if (i2 == 0) {
                return null;
            }
            int i3 = this.f14270l + ((f >> 3) << 2);
            int i4 = iArr2[i3 + 3];
            if (b == iArr2[i3] && i4 == i && m54219a(iArr, i, iArr2[i3 + 1])) {
                return this.f14274p[i3 >> 2];
            }
            return m54228a(f, b, iArr, i);
        } else if (i == 1) {
            return m54210c(iArr[0]);
        } else {
            if (i != 2) {
                return i != 3 ? "" : m54230a(iArr[0], iArr[1], iArr[2]);
            }
            return m54231a(iArr[0], iArr[1]);
        }
    }

    /* renamed from: f */
    private final int m54198f(int i) {
        return (i & (this.f14269k - 1)) << 2;
    }

    /* renamed from: c */
    private String m54209c(int i, int i2) {
        int i3 = this.f14271m;
        int i4 = this.f14272n;
        int i5 = i3 + ((i >> (i4 + 2)) << i4);
        int[] iArr = this.f14268j;
        int i6 = (1 << i4) + i5;
        while (i5 < i6) {
            int i7 = iArr[i5 + 3];
            if (i2 == iArr[i5] && 1 == i7) {
                return this.f14274p[i5 >> 2];
            }
            if (i7 == 0) {
                return null;
            }
            i5 += 4;
        }
        for (int p = m54185p(); p < this.f14275q; p += 4) {
            if (i2 == iArr[p] && 1 == iArr[p + 3]) {
                return this.f14274p[p >> 2];
            }
        }
        return null;
    }

    /* renamed from: c */
    private String m54208c(int i, int i2, int i3) {
        int i4 = this.f14271m;
        int i5 = this.f14272n;
        int i6 = i4 + ((i >> (i5 + 2)) << i5);
        int[] iArr = this.f14268j;
        int i7 = (1 << i5) + i6;
        while (i6 < i7) {
            int i8 = iArr[i6 + 3];
            if (i2 == iArr[i6] && i3 == iArr[i6 + 1] && 2 == i8) {
                return this.f14274p[i6 >> 2];
            }
            if (i8 == 0) {
                return null;
            }
            i6 += 4;
        }
        for (int p = m54185p(); p < this.f14275q; p += 4) {
            if (i2 == iArr[p] && i3 == iArr[p + 1] && 2 == iArr[p + 3]) {
                return this.f14274p[p >> 2];
            }
        }
        return null;
    }

    /* renamed from: a */
    private String m54229a(int i, int i2, int i3, int i4) {
        int i5 = this.f14271m;
        int i6 = this.f14272n;
        int i7 = i5 + ((i >> (i6 + 2)) << i6);
        int[] iArr = this.f14268j;
        int i8 = (1 << i6) + i7;
        while (i7 < i8) {
            int i9 = iArr[i7 + 3];
            if (i2 == iArr[i7] && i3 == iArr[i7 + 1] && i4 == iArr[i7 + 2] && 3 == i9) {
                return this.f14274p[i7 >> 2];
            }
            if (i9 == 0) {
                return null;
            }
            i7 += 4;
        }
        for (int p = m54185p(); p < this.f14275q; p += 4) {
            if (i2 == iArr[p] && i3 == iArr[p + 1] && i4 == iArr[p + 2] && 3 == iArr[p + 3]) {
                return this.f14274p[p >> 2];
            }
        }
        return null;
    }

    /* renamed from: a */
    private String m54228a(int i, int i2, int[] iArr, int i3) {
        int i4 = this.f14271m;
        int i5 = this.f14272n;
        int i6 = i4 + ((i >> (i5 + 2)) << i5);
        int[] iArr2 = this.f14268j;
        int i7 = (1 << i5) + i6;
        while (i6 < i7) {
            int i8 = iArr2[i6 + 3];
            if (i2 == iArr2[i6] && i3 == i8 && m54219a(iArr, i3, iArr2[i6 + 1])) {
                return this.f14274p[i6 >> 2];
            }
            if (i8 == 0) {
                return null;
            }
            i6 += 4;
        }
        for (int p = m54185p(); p < this.f14275q; p += 4) {
            if (i2 == iArr2[p] && i3 == iArr2[p + 3] && m54219a(iArr, i3, iArr2[p + 1])) {
                return this.f14274p[p >> 2];
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m54219a(int[] r6, int r7, int r8) {
        /*
            r5 = this;
            int[] r0 = r5.f14268j
            r1 = 0
            r2 = 1
            switch(r7) {
                case 4: goto L42;
                case 5: goto L34;
                case 6: goto L26;
                case 7: goto L18;
                case 8: goto Lc;
                default: goto L7;
            }
        L7:
            boolean r6 = r5.m54212b(r6, r7, r8)
            return r6
        Lc:
            r7 = r6[r1]
            int r3 = r8 + 1
            r8 = r0[r8]
            if (r7 == r8) goto L15
            return r1
        L15:
            r8 = r3
            r7 = 1
            goto L19
        L18:
            r7 = 0
        L19:
            int r3 = r7 + 1
            r7 = r6[r7]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r7 == r8) goto L24
            return r1
        L24:
            r8 = r4
            goto L27
        L26:
            r3 = 0
        L27:
            int r7 = r3 + 1
            r3 = r6[r3]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r3 == r8) goto L32
            return r1
        L32:
            r8 = r4
            goto L35
        L34:
            r7 = 0
        L35:
            int r3 = r7 + 1
            r7 = r6[r7]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r7 == r8) goto L40
            return r1
        L40:
            r8 = r4
            goto L43
        L42:
            r3 = 0
        L43:
            int r7 = r3 + 1
            r3 = r6[r3]
            int r4 = r8 + 1
            r8 = r0[r8]
            if (r3 == r8) goto L4e
            return r1
        L4e:
            int r8 = r7 + 1
            r7 = r6[r7]
            int r3 = r4 + 1
            r4 = r0[r4]
            if (r7 == r4) goto L59
            return r1
        L59:
            int r7 = r8 + 1
            r8 = r6[r8]
            int r4 = r3 + 1
            r3 = r0[r3]
            if (r8 == r3) goto L64
            return r1
        L64:
            r6 = r6[r7]
            r7 = r0[r4]
            if (r6 == r7) goto L6b
            return r1
        L6b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p167e.C4796a.m54219a(int[], int, int):boolean");
    }

    /* renamed from: b */
    private boolean m54212b(int[] iArr, int i, int i2) {
        int i3 = i2;
        int i4 = 0;
        while (true) {
            int i5 = i4 + 1;
            i3++;
            if (iArr[i4] != this.f14268j[i3]) {
                return false;
            }
            if (i5 >= i) {
                return true;
            }
            i4 = i5;
        }
    }

    /* renamed from: a */
    public String m54225a(String str, int i) {
        m54187n();
        if (this.f14266h) {
            str = InternCache.instance.intern(str);
        }
        int g = m54195g(m54204d(i));
        int[] iArr = this.f14268j;
        iArr[g] = i;
        iArr[g + 3] = 1;
        this.f14274p[g >> 2] = str;
        this.f14273o++;
        m54188m();
        return str;
    }

    /* renamed from: a */
    public String m54224a(String str, int i, int i2) {
        m54187n();
        if (this.f14266h) {
            str = InternCache.instance.intern(str);
        }
        int g = m54195g(i2 == 0 ? m54204d(i) : m54216b(i, i2));
        int[] iArr = this.f14268j;
        iArr[g] = i;
        iArr[g + 1] = i2;
        iArr[g + 3] = 2;
        this.f14274p[g >> 2] = str;
        this.f14273o++;
        m54188m();
        return str;
    }

    /* renamed from: a */
    public String m54223a(String str, int i, int i2, int i3) {
        m54187n();
        if (this.f14266h) {
            str = InternCache.instance.intern(str);
        }
        int g = m54195g(m54215b(i, i2, i3));
        int[] iArr = this.f14268j;
        iArr[g] = i;
        iArr[g + 1] = i2;
        iArr[g + 2] = i3;
        iArr[g + 3] = 3;
        this.f14274p[g >> 2] = str;
        this.f14273o++;
        m54188m();
        return str;
    }

    /* renamed from: a */
    public String m54222a(String str, int[] iArr, int i) {
        int i2;
        m54187n();
        if (this.f14266h) {
            str = InternCache.instance.intern(str);
        }
        if (i == 1) {
            i2 = m54195g(m54204d(iArr[0]));
            int[] iArr2 = this.f14268j;
            iArr2[i2] = iArr[0];
            iArr2[i2 + 3] = 1;
        } else if (i == 2) {
            i2 = m54195g(m54216b(iArr[0], iArr[1]));
            int[] iArr3 = this.f14268j;
            iArr3[i2] = iArr[0];
            iArr3[i2 + 1] = iArr[1];
            iArr3[i2 + 3] = 2;
        } else if (i != 3) {
            int b = m54213b(iArr, i);
            i2 = m54195g(b);
            this.f14268j[i2] = b;
            int c = m54206c(iArr, i);
            int[] iArr4 = this.f14268j;
            iArr4[i2 + 1] = c;
            iArr4[i2 + 3] = i;
        } else {
            int g = m54195g(m54215b(iArr[0], iArr[1], iArr[2]));
            int[] iArr5 = this.f14268j;
            iArr5[g] = iArr[0];
            iArr5[g + 1] = iArr[1];
            iArr5[g + 2] = iArr[2];
            iArr5[g + 3] = 3;
            i2 = g;
        }
        this.f14274p[i2 >> 2] = str;
        this.f14273o++;
        m54188m();
        return str;
    }

    /* renamed from: m */
    private void m54188m() {
        if (this.f14273o > (this.f14269k >> 1)) {
            int p = (this.f14275q - m54185p()) >> 2;
            int i = this.f14273o;
            if (p <= ((i + 1) >> 7)) {
                double d = this.f14269k;
                Double.isNaN(d);
                if (i <= d * 0.8d) {
                    return;
                }
            }
            this.f14277s = true;
        }
    }

    /* renamed from: n */
    private void m54187n() {
        if (this.f14278t) {
            int[] iArr = this.f14268j;
            this.f14268j = Arrays.copyOf(iArr, iArr.length);
            String[] strArr = this.f14274p;
            this.f14274p = (String[]) Arrays.copyOf(strArr, strArr.length);
            this.f14278t = false;
            m54188m();
        }
        if (this.f14277s) {
            m54186o();
        }
    }

    /* renamed from: g */
    private int m54195g(int i) {
        int f = m54198f(i);
        int[] iArr = this.f14268j;
        if (iArr[f + 3] == 0) {
            return f;
        }
        int i2 = this.f14270l + ((f >> 3) << 2);
        if (iArr[i2 + 3] == 0) {
            return i2;
        }
        int i3 = this.f14271m;
        int i4 = this.f14272n;
        int i5 = i3 + ((f >> (i4 + 2)) << i4);
        int i6 = (1 << i4) + i5;
        while (i5 < i6) {
            if (iArr[i5 + 3] == 0) {
                return i5;
            }
            i5 += 4;
        }
        int i7 = this.f14275q;
        this.f14275q = i7 + 4;
        if (this.f14275q >= (this.f14269k << 3)) {
            if (this.f14267i) {
                m54189l();
            }
            this.f14277s = true;
        }
        return i7;
    }

    /* renamed from: c */
    private int m54206c(int[] iArr, int i) {
        int i2 = this.f14276r;
        int i3 = i2 + i;
        int[] iArr2 = this.f14268j;
        if (i3 > iArr2.length) {
            this.f14268j = Arrays.copyOf(this.f14268j, this.f14268j.length + Math.max(i3 - iArr2.length, Math.min(4096, this.f14269k)));
        }
        System.arraycopy(iArr, 0, this.f14268j, i2, i);
        this.f14276r += i;
        return i2;
    }

    /* renamed from: d */
    public int m54204d(int i) {
        int i2 = i ^ this.f14265g;
        int i3 = i2 + (i2 >>> 16);
        int i4 = i3 ^ (i3 << 3);
        return i4 + (i4 >>> 12);
    }

    /* renamed from: b */
    public int m54216b(int i, int i2) {
        int i3 = i + (i >>> 15);
        int i4 = ((i3 ^ (i3 >>> 9)) + (i2 * 33)) ^ this.f14265g;
        int i5 = i4 + (i4 >>> 16);
        int i6 = i5 ^ (i5 >>> 4);
        return i6 + (i6 << 3);
    }

    /* renamed from: b */
    public int m54215b(int i, int i2, int i3) {
        int i4 = i ^ this.f14265g;
        int i5 = (((i4 + (i4 >>> 9)) * 31) + i2) * 33;
        int i6 = (i5 + (i5 >>> 15)) ^ i3;
        int i7 = i6 + (i6 >>> 4);
        int i8 = i7 + (i7 >>> 15);
        return i8 ^ (i8 << 9);
    }

    /* renamed from: b */
    public int m54213b(int[] iArr, int i) {
        if (i >= 4) {
            int i2 = iArr[0] ^ this.f14265g;
            int i3 = i2 + (i2 >>> 9) + iArr[1];
            int i4 = ((i3 + (i3 >>> 15)) * 33) ^ iArr[2];
            int i5 = i4 + (i4 >>> 4);
            for (int i6 = 3; i6 < i; i6++) {
                int i7 = iArr[i6];
                i5 += i7 ^ (i7 >> 21);
            }
            int i8 = i5 * f14261v;
            int i9 = i8 + (i8 >>> 19);
            return (i9 << 5) ^ i9;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: o */
    private void m54186o() {
        this.f14277s = false;
        this.f14278t = false;
        int[] iArr = this.f14268j;
        String[] strArr = this.f14274p;
        int i = this.f14269k;
        int i2 = this.f14273o;
        int i3 = i + i;
        int i4 = this.f14275q;
        if (i3 > 65536) {
            m54221a(true);
            return;
        }
        this.f14268j = new int[iArr.length + (i << 3)];
        this.f14269k = i3;
        this.f14270l = i3 << 2;
        int i5 = this.f14270l;
        this.f14271m = i5 + (i5 >> 1);
        this.f14272n = m54201e(i3);
        this.f14274p = new String[strArr.length << 1];
        m54221a(false);
        int[] iArr2 = new int[16];
        int i6 = 0;
        for (int i7 = 0; i7 < i4; i7 += 4) {
            int i8 = iArr[i7 + 3];
            if (i8 != 0) {
                i6++;
                String str = strArr[i7 >> 2];
                if (i8 == 1) {
                    iArr2[0] = iArr[i7];
                    m54222a(str, iArr2, 1);
                } else if (i8 == 2) {
                    iArr2[0] = iArr[i7];
                    iArr2[1] = iArr[i7 + 1];
                    m54222a(str, iArr2, 2);
                } else if (i8 != 3) {
                    if (i8 > iArr2.length) {
                        iArr2 = new int[i8];
                    }
                    System.arraycopy(iArr, iArr[i7 + 1], iArr2, 0, i8);
                    m54222a(str, iArr2, i8);
                } else {
                    iArr2[0] = iArr[i7];
                    iArr2[1] = iArr[i7 + 1];
                    iArr2[2] = iArr[i7 + 2];
                    m54222a(str, iArr2, 3);
                }
            }
        }
        if (i6 != i2) {
            throw new IllegalStateException("Failed rehash(): old count=" + i2 + ", copyCount=" + i6);
        }
    }

    /* renamed from: a */
    private void m54221a(boolean z) {
        this.f14273o = 0;
        this.f14275q = m54185p();
        this.f14276r = this.f14269k << 3;
        if (z) {
            Arrays.fill(this.f14268j, 0);
            Arrays.fill(this.f14274p, (Object) null);
        }
    }

    /* renamed from: p */
    private final int m54185p() {
        int i = this.f14269k;
        return (i << 3) - i;
    }

    /* renamed from: l */
    protected void m54189l() {
        if (this.f14269k > 1024) {
            throw new IllegalStateException("Spill-over slots in symbol table with " + this.f14273o + " entries, hash area of " + this.f14269k + " slots is now full (all " + (this.f14269k >> 3) + " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.fasterxml.jackson.core.e.a$a */
    /* loaded from: classes2.dex */
    public static final class C4797a {

        /* renamed from: a */
        public final int f14279a;

        /* renamed from: b */
        public final int f14280b;

        /* renamed from: c */
        public final int f14281c;

        /* renamed from: d */
        public final int[] f14282d;

        /* renamed from: e */
        public final String[] f14283e;

        /* renamed from: f */
        public final int f14284f;

        /* renamed from: g */
        public final int f14285g;

        public C4797a(int i, int i2, int i3, int[] iArr, String[] strArr, int i4, int i5) {
            this.f14279a = i;
            this.f14280b = i2;
            this.f14281c = i3;
            this.f14282d = iArr;
            this.f14283e = strArr;
            this.f14284f = i4;
            this.f14285g = i5;
        }

        public C4797a(C4796a aVar) {
            this.f14279a = aVar.f14269k;
            this.f14280b = aVar.f14273o;
            this.f14281c = aVar.f14272n;
            this.f14282d = aVar.f14268j;
            this.f14283e = aVar.f14274p;
            this.f14284f = aVar.f14275q;
            this.f14285g = aVar.f14276r;
        }

        /* renamed from: a */
        public static C4797a m54184a(int i) {
            int i2 = i << 3;
            return new C4797a(i, 0, C4796a.m54201e(i), new int[i2], new String[i << 1], i2 - i, i2);
        }
    }
}
