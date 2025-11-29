package com.fasterxml.jackson.core.p167e;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.util.InternCache;
import java.util.Arrays;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.fasterxml.jackson.core.e.b */
/* loaded from: classes3.dex */
public final class C4798b {

    /* renamed from: a */
    public static final int f14286a = 33;

    /* renamed from: b */
    static final int f14287b = 12000;

    /* renamed from: c */
    static final int f14288c = 100;

    /* renamed from: d */
    private static final int f14289d = 64;

    /* renamed from: e */
    private static final int f14290e = 65536;

    /* renamed from: f */
    private final C4798b f14291f;

    /* renamed from: g */
    private final AtomicReference<C4800b> f14292g;

    /* renamed from: h */
    private final int f14293h;

    /* renamed from: i */
    private final int f14294i;

    /* renamed from: j */
    private boolean f14295j;

    /* renamed from: k */
    private String[] f14296k;

    /* renamed from: l */
    private C4799a[] f14297l;

    /* renamed from: m */
    private int f14298m;

    /* renamed from: n */
    private int f14299n;

    /* renamed from: o */
    private int f14300o;

    /* renamed from: p */
    private int f14301p;

    /* renamed from: q */
    private boolean f14302q;

    /* renamed from: r */
    private BitSet f14303r;

    /* renamed from: e */
    private static int m54163e(int i) {
        return i - (i >> 2);
    }

    private C4798b(int i) {
        this.f14291f = null;
        this.f14293h = i;
        this.f14295j = true;
        this.f14294i = -1;
        this.f14302q = false;
        this.f14301p = 0;
        this.f14292g = new AtomicReference<>(C4800b.m54156a(64));
    }

    private C4798b(C4798b bVar, int i, int i2, C4800b bVar2) {
        this.f14291f = bVar;
        this.f14293h = i2;
        this.f14292g = null;
        this.f14294i = i;
        this.f14295j = JsonFactory.Feature.CANONICALIZE_FIELD_NAMES.enabledIn(i);
        this.f14296k = bVar2.f14309c;
        this.f14297l = bVar2.f14310d;
        this.f14298m = bVar2.f14307a;
        this.f14301p = bVar2.f14308b;
        int length = this.f14296k.length;
        this.f14299n = m54163e(length);
        this.f14300o = length - 1;
        this.f14302q = true;
    }

    /* renamed from: a */
    public static C4798b m54183a() {
        long currentTimeMillis = System.currentTimeMillis();
        return m54182a((((int) currentTimeMillis) + ((int) (currentTimeMillis >>> 32))) | 1);
    }

    /* renamed from: a */
    protected static C4798b m54182a(int i) {
        return new C4798b(i);
    }

    /* renamed from: b */
    public C4798b m54172b(int i) {
        return new C4798b(this, i, this.f14293h, this.f14292g.get());
    }

    /* renamed from: b */
    public void m54173b() {
        C4798b bVar;
        if (m54164e() && (bVar = this.f14291f) != null && this.f14295j) {
            bVar.m54180a(new C4800b(this));
            this.f14302q = true;
        }
    }

    /* renamed from: a */
    private void m54180a(C4800b bVar) {
        int i = bVar.f14307a;
        C4800b bVar2 = this.f14292g.get();
        if (i != bVar2.f14307a) {
            if (i > f14287b) {
                bVar = C4800b.m54156a(64);
            }
            this.f14292g.compareAndSet(bVar2, bVar);
        }
    }

    /* renamed from: c */
    public int m54170c() {
        AtomicReference<C4800b> atomicReference = this.f14292g;
        if (atomicReference != null) {
            return atomicReference.get().f14307a;
        }
        return this.f14298m;
    }

    /* renamed from: d */
    public int m54167d() {
        return this.f14296k.length;
    }

    /* renamed from: e */
    public boolean m54164e() {
        return !this.f14302q;
    }

    /* renamed from: f */
    public int m54162f() {
        return this.f14293h;
    }

    /* renamed from: g */
    public int m54161g() {
        C4799a[] aVarArr;
        int i = 0;
        for (C4799a aVar : this.f14297l) {
            if (aVar != null) {
                i += aVar.f14306c;
            }
        }
        return i;
    }

    /* renamed from: h */
    public int m54160h() {
        return this.f14301p;
    }

    /* renamed from: a */
    public String m54176a(char[] cArr, int i, int i2, int i3) {
        if (i2 < 1) {
            return "";
        }
        if (!this.f14295j) {
            return new String(cArr, i, i2);
        }
        int c = m54169c(i3);
        String str = this.f14296k[c];
        if (str != null) {
            if (str.length() == i2) {
                int i4 = 0;
                while (str.charAt(i4) == cArr[i + i4]) {
                    i4++;
                    if (i4 == i2) {
                        return str;
                    }
                }
            }
            C4799a aVar = this.f14297l[c >> 1];
            if (aVar != null) {
                String a = aVar.m54157a(cArr, i, i2);
                if (a != null) {
                    return a;
                }
                String a2 = m54174a(cArr, i, i2, aVar.f14305b);
                if (a2 != null) {
                    return a2;
                }
            }
        }
        return m54175a(cArr, i, i2, i3, c);
    }

    /* renamed from: a */
    private String m54174a(char[] cArr, int i, int i2, C4799a aVar) {
        while (aVar != null) {
            String a = aVar.m54157a(cArr, i, i2);
            if (a != null) {
                return a;
            }
            aVar = aVar.f14305b;
        }
        return null;
    }

    /* renamed from: a */
    private String m54175a(char[] cArr, int i, int i2, int i3, int i4) {
        if (this.f14302q) {
            m54159i();
            this.f14302q = false;
        } else if (this.f14298m >= this.f14299n) {
            m54158j();
            i4 = m54169c(m54177a(cArr, i, i2));
        }
        String str = new String(cArr, i, i2);
        if (JsonFactory.Feature.INTERN_FIELD_NAMES.enabledIn(this.f14294i)) {
            str = InternCache.instance.intern(str);
        }
        this.f14298m++;
        String[] strArr = this.f14296k;
        if (strArr[i4] == null) {
            strArr[i4] = str;
        } else {
            int i5 = i4 >> 1;
            C4799a aVar = new C4799a(str, this.f14297l[i5]);
            int i6 = aVar.f14306c;
            if (i6 > 100) {
                m54181a(i5, aVar);
            } else {
                this.f14297l[i5] = aVar;
                this.f14301p = Math.max(i6, this.f14301p);
            }
        }
        return str;
    }

    /* renamed from: a */
    private void m54181a(int i, C4799a aVar) {
        BitSet bitSet = this.f14303r;
        if (bitSet == null) {
            this.f14303r = new BitSet();
            this.f14303r.set(i);
        } else if (bitSet.get(i)) {
            if (JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(this.f14294i)) {
                m54166d(100);
            }
            this.f14295j = false;
        } else {
            this.f14303r.set(i);
        }
        this.f14296k[i + i] = aVar.f14304a;
        this.f14297l[i] = null;
        this.f14298m -= aVar.f14306c;
        this.f14301p = -1;
    }

    /* renamed from: c */
    public int m54169c(int i) {
        int i2 = i + (i >>> 15);
        int i3 = i2 ^ (i2 << 7);
        return (i3 + (i3 >>> 3)) & this.f14300o;
    }

    /* renamed from: a */
    public int m54177a(char[] cArr, int i, int i2) {
        int i3 = this.f14293h;
        int i4 = i2 + i;
        while (i < i4) {
            i3 = (i3 * 33) + cArr[i];
            i++;
        }
        if (i3 == 0) {
            return 1;
        }
        return i3;
    }

    /* renamed from: a */
    public int m54178a(String str) {
        int length = str.length();
        int i = this.f14293h;
        for (int i2 = 0; i2 < length; i2++) {
            i = (i * 33) + str.charAt(i2);
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    /* renamed from: i */
    private void m54159i() {
        String[] strArr = this.f14296k;
        this.f14296k = (String[]) Arrays.copyOf(strArr, strArr.length);
        C4799a[] aVarArr = this.f14297l;
        this.f14297l = (C4799a[]) Arrays.copyOf(aVarArr, aVarArr.length);
    }

    /* renamed from: j */
    private void m54158j() {
        String[] strArr = this.f14296k;
        int length = strArr.length;
        int i = length + length;
        if (i > 65536) {
            this.f14298m = 0;
            this.f14295j = false;
            this.f14296k = new String[64];
            this.f14297l = new C4799a[32];
            this.f14300o = 63;
            this.f14302q = false;
            return;
        }
        C4799a[] aVarArr = this.f14297l;
        this.f14296k = new String[i];
        this.f14297l = new C4799a[i >> 1];
        this.f14300o = i - 1;
        this.f14299n = m54163e(i);
        int i2 = 0;
        int i3 = 0;
        for (String str : strArr) {
            if (str != null) {
                i2++;
                int c = m54169c(m54178a(str));
                String[] strArr2 = this.f14296k;
                if (strArr2[c] == null) {
                    strArr2[c] = str;
                } else {
                    int i4 = c >> 1;
                    C4799a aVar = new C4799a(str, this.f14297l[i4]);
                    this.f14297l[i4] = aVar;
                    i3 = Math.max(i3, aVar.f14306c);
                }
            }
        }
        int i5 = length >> 1;
        for (int i6 = 0; i6 < i5; i6++) {
            for (C4799a aVar2 = aVarArr[i6]; aVar2 != null; aVar2 = aVar2.f14305b) {
                i2++;
                String str2 = aVar2.f14304a;
                int c2 = m54169c(m54178a(str2));
                String[] strArr3 = this.f14296k;
                if (strArr3[c2] == null) {
                    strArr3[c2] = str2;
                } else {
                    int i7 = c2 >> 1;
                    C4799a aVar3 = new C4799a(str2, this.f14297l[i7]);
                    this.f14297l[i7] = aVar3;
                    i3 = Math.max(i3, aVar3.f14306c);
                }
            }
        }
        this.f14301p = i3;
        this.f14303r = null;
        int i8 = this.f14298m;
        if (i2 != i8) {
            throw new IllegalStateException(String.format("Internal error on SymbolTable.rehash(): had %d entries; now have %d", Integer.valueOf(i8), Integer.valueOf(i2)));
        }
    }

    /* renamed from: d */
    protected void m54166d(int i) {
        throw new IllegalStateException("Longest collision chain in symbol table (of size " + this.f14298m + ") now exceeds maximum, " + i + " -- suspect a DoS attack based on hash collisions");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.core.e.b$a */
    /* loaded from: classes3.dex */
    public static final class C4799a {

        /* renamed from: a */
        public final String f14304a;

        /* renamed from: b */
        public final C4799a f14305b;

        /* renamed from: c */
        public final int f14306c;

        public C4799a(String str, C4799a aVar) {
            this.f14304a = str;
            this.f14305b = aVar;
            this.f14306c = aVar != null ? 1 + aVar.f14306c : 1;
        }

        /* renamed from: a */
        public String m54157a(char[] cArr, int i, int i2) {
            if (this.f14304a.length() != i2) {
                return null;
            }
            int i3 = 0;
            while (this.f14304a.charAt(i3) == cArr[i + i3]) {
                i3++;
                if (i3 >= i2) {
                    return this.f14304a;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.fasterxml.jackson.core.e.b$b */
    /* loaded from: classes3.dex */
    public static final class C4800b {

        /* renamed from: a */
        final int f14307a;

        /* renamed from: b */
        final int f14308b;

        /* renamed from: c */
        final String[] f14309c;

        /* renamed from: d */
        final C4799a[] f14310d;

        public C4800b(int i, int i2, String[] strArr, C4799a[] aVarArr) {
            this.f14307a = i;
            this.f14308b = i2;
            this.f14309c = strArr;
            this.f14310d = aVarArr;
        }

        public C4800b(C4798b bVar) {
            this.f14307a = bVar.f14298m;
            this.f14308b = bVar.f14301p;
            this.f14309c = bVar.f14296k;
            this.f14310d = bVar.f14297l;
        }

        /* renamed from: a */
        public static C4800b m54156a(int i) {
            return new C4800b(0, 0, new String[i], new C4799a[i >> 1]);
        }
    }
}
