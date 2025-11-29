package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.if */
/* loaded from: classes3.dex */
public class C17049if implements AbstractC17060iq<C17049if, Object>, Serializable, Cloneable {

    /* renamed from: a */
    public int f54149a;

    /* renamed from: a */
    public long f54150a;

    /* renamed from: a */
    public EnumC17036ht f54151a;

    /* renamed from: a */
    public C17037hu f54152a;

    /* renamed from: a */
    public String f54153a;

    /* renamed from: a */
    public Map<String, String> f54155a;

    /* renamed from: b */
    public int f54157b;

    /* renamed from: b */
    public long f54158b;

    /* renamed from: b */
    public String f54159b;

    /* renamed from: c */
    public int f54161c;

    /* renamed from: c */
    public String f54162c;

    /* renamed from: d */
    public String f54164d;

    /* renamed from: e */
    public String f54165e;

    /* renamed from: f */
    public String f54166f;

    /* renamed from: g */
    public String f54167g;

    /* renamed from: h */
    public String f54168h;

    /* renamed from: i */
    public String f54169i;

    /* renamed from: j */
    public String f54170j;

    /* renamed from: k */
    public String f54171k;

    /* renamed from: l */
    public String f54172l;

    /* renamed from: m */
    public String f54173m;

    /* renamed from: n */
    public String f54174n;

    /* renamed from: o */
    public String f54175o;

    /* renamed from: p */
    public String f54176p;

    /* renamed from: q */
    public String f54177q;

    /* renamed from: r */
    public String f54178r;

    /* renamed from: s */
    private static final C17019hc f54141s = new C17019hc("XmPushActionRegistration");

    /* renamed from: t */
    private static final C17008gv f54142t = new C17008gv("", (byte) 11, 1);

    /* renamed from: u */
    private static final C17008gv f54143u = new C17008gv("", (byte) 12, 2);

    /* renamed from: v */
    private static final C17008gv f54144v = new C17008gv("", (byte) 11, 3);

    /* renamed from: w */
    private static final C17008gv f54145w = new C17008gv("", (byte) 11, 4);

    /* renamed from: x */
    private static final C17008gv f54146x = new C17008gv("", (byte) 11, 5);

    /* renamed from: y */
    private static final C17008gv f54147y = new C17008gv("", (byte) 11, 6);

    /* renamed from: z */
    private static final C17008gv f54148z = new C17008gv("", (byte) 11, 7);

    /* renamed from: A */
    private static final C17008gv f54119A = new C17008gv("", (byte) 11, 8);

    /* renamed from: B */
    private static final C17008gv f54120B = new C17008gv("", (byte) 11, 9);

    /* renamed from: C */
    private static final C17008gv f54121C = new C17008gv("", (byte) 11, 10);

    /* renamed from: D */
    private static final C17008gv f54122D = new C17008gv("", (byte) 11, 11);

    /* renamed from: E */
    private static final C17008gv f54123E = new C17008gv("", (byte) 11, 12);

    /* renamed from: F */
    private static final C17008gv f54124F = new C17008gv("", (byte) 8, 13);

    /* renamed from: G */
    private static final C17008gv f54125G = new C17008gv("", (byte) 8, 14);

    /* renamed from: H */
    private static final C17008gv f54126H = new C17008gv("", (byte) 11, 15);

    /* renamed from: I */
    private static final C17008gv f54127I = new C17008gv("", (byte) 11, 16);

    /* renamed from: J */
    private static final C17008gv f54128J = new C17008gv("", (byte) 11, 17);

    /* renamed from: K */
    private static final C17008gv f54129K = new C17008gv("", (byte) 11, 18);

    /* renamed from: L */
    private static final C17008gv f54130L = new C17008gv("", (byte) 8, 19);

    /* renamed from: M */
    private static final C17008gv f54131M = new C17008gv("", (byte) 8, 20);

    /* renamed from: N */
    private static final C17008gv f54132N = new C17008gv("", (byte) 2, 21);

    /* renamed from: O */
    private static final C17008gv f54133O = new C17008gv("", (byte) 10, 22);

    /* renamed from: P */
    private static final C17008gv f54134P = new C17008gv("", (byte) 10, 23);

    /* renamed from: Q */
    private static final C17008gv f54135Q = new C17008gv("", (byte) 11, 24);

    /* renamed from: R */
    private static final C17008gv f54136R = new C17008gv("", (byte) 11, 25);

    /* renamed from: S */
    private static final C17008gv f54137S = new C17008gv("", (byte) 2, 26);

    /* renamed from: T */
    private static final C17008gv f54138T = new C17008gv("", (byte) 13, 100);

    /* renamed from: U */
    private static final C17008gv f54139U = new C17008gv("", (byte) 2, 101);

    /* renamed from: V */
    private static final C17008gv f54140V = new C17008gv("", (byte) 11, 102);

    /* renamed from: a */
    private BitSet f54154a = new BitSet(8);

    /* renamed from: a */
    public boolean f54156a = true;

    /* renamed from: c */
    public boolean f54163c = false;

    /* renamed from: b */
    public boolean f54160b = false;

    /* renamed from: A */
    public boolean m19943A() {
        return this.f54155a != null;
    }

    /* renamed from: B */
    public boolean m19942B() {
        return this.f54154a.get(7);
    }

    /* renamed from: C */
    public boolean m19941C() {
        return this.f54178r != null;
    }

    /* renamed from: a */
    public int compareTo(C17049if ifVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        int a11;
        int a12;
        int a13;
        int a14;
        int a15;
        int a16;
        int a17;
        int a18;
        int a19;
        int a20;
        int a21;
        int a22;
        int a23;
        int a24;
        int a25;
        int a26;
        int a27;
        int a28;
        int a29;
        if (!getClass().equals(ifVar.getClass())) {
            return getClass().getName().compareTo(ifVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19938a()).compareTo(Boolean.valueOf(ifVar.m19938a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m19938a() && (a29 = C17002gq.m20334a(this.f54153a, ifVar.f54153a)) != 0) {
            return a29;
        }
        int compareTo2 = Boolean.valueOf(m19930b()).compareTo(Boolean.valueOf(ifVar.m19930b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19930b() && (a28 = C17002gq.m20335a(this.f54152a, ifVar.f54152a)) != 0) {
            return a28;
        }
        int compareTo3 = Boolean.valueOf(m19925c()).compareTo(Boolean.valueOf(ifVar.m19925c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19925c() && (a27 = C17002gq.m20334a(this.f54159b, ifVar.f54159b)) != 0) {
            return a27;
        }
        int compareTo4 = Boolean.valueOf(m19921d()).compareTo(Boolean.valueOf(ifVar.m19921d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19921d() && (a26 = C17002gq.m20334a(this.f54162c, ifVar.f54162c)) != 0) {
            return a26;
        }
        int compareTo5 = Boolean.valueOf(m19918e()).compareTo(Boolean.valueOf(ifVar.m19918e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19918e() && (a25 = C17002gq.m20334a(this.f54164d, ifVar.f54164d)) != 0) {
            return a25;
        }
        int compareTo6 = Boolean.valueOf(m19915f()).compareTo(Boolean.valueOf(ifVar.m19915f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19915f() && (a24 = C17002gq.m20334a(this.f54165e, ifVar.f54165e)) != 0) {
            return a24;
        }
        int compareTo7 = Boolean.valueOf(m19912g()).compareTo(Boolean.valueOf(ifVar.m19912g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m19912g() && (a23 = C17002gq.m20334a(this.f54166f, ifVar.f54166f)) != 0) {
            return a23;
        }
        int compareTo8 = Boolean.valueOf(m19909h()).compareTo(Boolean.valueOf(ifVar.m19909h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m19909h() && (a22 = C17002gq.m20334a(this.f54167g, ifVar.f54167g)) != 0) {
            return a22;
        }
        int compareTo9 = Boolean.valueOf(m19906i()).compareTo(Boolean.valueOf(ifVar.m19906i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m19906i() && (a21 = C17002gq.m20334a(this.f54168h, ifVar.f54168h)) != 0) {
            return a21;
        }
        int compareTo10 = Boolean.valueOf(m19904j()).compareTo(Boolean.valueOf(ifVar.m19904j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m19904j() && (a20 = C17002gq.m20334a(this.f54169i, ifVar.f54169i)) != 0) {
            return a20;
        }
        int compareTo11 = Boolean.valueOf(m19903k()).compareTo(Boolean.valueOf(ifVar.m19903k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m19903k() && (a19 = C17002gq.m20334a(this.f54170j, ifVar.f54170j)) != 0) {
            return a19;
        }
        int compareTo12 = Boolean.valueOf(m19902l()).compareTo(Boolean.valueOf(ifVar.m19902l()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m19902l() && (a18 = C17002gq.m20334a(this.f54171k, ifVar.f54171k)) != 0) {
            return a18;
        }
        int compareTo13 = Boolean.valueOf(m19901m()).compareTo(Boolean.valueOf(ifVar.m19901m()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (m19901m() && (a17 = C17002gq.m20337a(this.f54149a, ifVar.f54149a)) != 0) {
            return a17;
        }
        int compareTo14 = Boolean.valueOf(m19900n()).compareTo(Boolean.valueOf(ifVar.m19900n()));
        if (compareTo14 != 0) {
            return compareTo14;
        }
        if (m19900n() && (a16 = C17002gq.m20337a(this.f54157b, ifVar.f54157b)) != 0) {
            return a16;
        }
        int compareTo15 = Boolean.valueOf(m19899o()).compareTo(Boolean.valueOf(ifVar.m19899o()));
        if (compareTo15 != 0) {
            return compareTo15;
        }
        if (m19899o() && (a15 = C17002gq.m20334a(this.f54172l, ifVar.f54172l)) != 0) {
            return a15;
        }
        int compareTo16 = Boolean.valueOf(m19898p()).compareTo(Boolean.valueOf(ifVar.m19898p()));
        if (compareTo16 != 0) {
            return compareTo16;
        }
        if (m19898p() && (a14 = C17002gq.m20334a(this.f54173m, ifVar.f54173m)) != 0) {
            return a14;
        }
        int compareTo17 = Boolean.valueOf(m19897q()).compareTo(Boolean.valueOf(ifVar.m19897q()));
        if (compareTo17 != 0) {
            return compareTo17;
        }
        if (m19897q() && (a13 = C17002gq.m20334a(this.f54174n, ifVar.f54174n)) != 0) {
            return a13;
        }
        int compareTo18 = Boolean.valueOf(m19896r()).compareTo(Boolean.valueOf(ifVar.m19896r()));
        if (compareTo18 != 0) {
            return compareTo18;
        }
        if (m19896r() && (a12 = C17002gq.m20334a(this.f54175o, ifVar.f54175o)) != 0) {
            return a12;
        }
        int compareTo19 = Boolean.valueOf(m19895s()).compareTo(Boolean.valueOf(ifVar.m19895s()));
        if (compareTo19 != 0) {
            return compareTo19;
        }
        if (m19895s() && (a11 = C17002gq.m20337a(this.f54161c, ifVar.f54161c)) != 0) {
            return a11;
        }
        int compareTo20 = Boolean.valueOf(m19894t()).compareTo(Boolean.valueOf(ifVar.m19894t()));
        if (compareTo20 != 0) {
            return compareTo20;
        }
        if (m19894t() && (a10 = C17002gq.m20335a(this.f54151a, ifVar.f54151a)) != 0) {
            return a10;
        }
        int compareTo21 = Boolean.valueOf(m19893u()).compareTo(Boolean.valueOf(ifVar.m19893u()));
        if (compareTo21 != 0) {
            return compareTo21;
        }
        if (m19893u() && (a9 = C17002gq.m20326a(this.f54156a, ifVar.f54156a)) != 0) {
            return a9;
        }
        int compareTo22 = Boolean.valueOf(m19892v()).compareTo(Boolean.valueOf(ifVar.m19892v()));
        if (compareTo22 != 0) {
            return compareTo22;
        }
        if (m19892v() && (a8 = C17002gq.m20336a(this.f54150a, ifVar.f54150a)) != 0) {
            return a8;
        }
        int compareTo23 = Boolean.valueOf(m19891w()).compareTo(Boolean.valueOf(ifVar.m19891w()));
        if (compareTo23 != 0) {
            return compareTo23;
        }
        if (m19891w() && (a7 = C17002gq.m20336a(this.f54158b, ifVar.f54158b)) != 0) {
            return a7;
        }
        int compareTo24 = Boolean.valueOf(m19890x()).compareTo(Boolean.valueOf(ifVar.m19890x()));
        if (compareTo24 != 0) {
            return compareTo24;
        }
        if (m19890x() && (a6 = C17002gq.m20334a(this.f54176p, ifVar.f54176p)) != 0) {
            return a6;
        }
        int compareTo25 = Boolean.valueOf(m19889y()).compareTo(Boolean.valueOf(ifVar.m19889y()));
        if (compareTo25 != 0) {
            return compareTo25;
        }
        if (m19889y() && (a5 = C17002gq.m20334a(this.f54177q, ifVar.f54177q)) != 0) {
            return a5;
        }
        int compareTo26 = Boolean.valueOf(m19888z()).compareTo(Boolean.valueOf(ifVar.m19888z()));
        if (compareTo26 != 0) {
            return compareTo26;
        }
        if (m19888z() && (a4 = C17002gq.m20326a(this.f54160b, ifVar.f54160b)) != 0) {
            return a4;
        }
        int compareTo27 = Boolean.valueOf(m19943A()).compareTo(Boolean.valueOf(ifVar.m19943A()));
        if (compareTo27 != 0) {
            return compareTo27;
        }
        if (m19943A() && (a3 = C17002gq.m20329a(this.f54155a, ifVar.f54155a)) != 0) {
            return a3;
        }
        int compareTo28 = Boolean.valueOf(m19942B()).compareTo(Boolean.valueOf(ifVar.m19942B()));
        if (compareTo28 != 0) {
            return compareTo28;
        }
        if (m19942B() && (a2 = C17002gq.m20326a(this.f54163c, ifVar.f54163c)) != 0) {
            return a2;
        }
        int compareTo29 = Boolean.valueOf(m19941C()).compareTo(Boolean.valueOf(ifVar.m19941C()));
        if (compareTo29 != 0) {
            return compareTo29;
        }
        if (!m19941C() || (a = C17002gq.m20334a(this.f54178r, ifVar.f54178r)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public C17049if m19937a(int i) {
        this.f54149a = i;
        m19932a(true);
        return this;
    }

    /* renamed from: a */
    public C17049if m19936a(EnumC17036ht htVar) {
        this.f54151a = htVar;
        return this;
    }

    /* renamed from: a */
    public C17049if m19933a(String str) {
        this.f54159b = str;
        return this;
    }

    /* renamed from: a */
    public String m19940a() {
        return this.f54159b;
    }

    /* renamed from: a */
    public void m19939a() {
        if (this.f54159b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        } else if (this.f54162c == null) {
            throw new C17074jc("Required field 'appId' was not present! Struct: " + toString());
        } else if (this.f54166f == null) {
            throw new C17074jc("Required field 'token' was not present! Struct: " + toString());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: a */
    public void mo19720a(AbstractC17015gz gzVar) {
        gzVar.mo19672f();
        while (true) {
            C17008gv h = gzVar.mo19670h();
            if (h.f53527b == 0) {
                gzVar.mo19671g();
                m19939a();
                return;
            }
            short s = h.f53528c;
            switch (s) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f54153a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f54152a = new C17037hu();
                        this.f54152a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54159b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54162c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 5:
                    if (h.f53527b == 11) {
                        this.f54164d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 11) {
                        this.f54165e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54166f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 11) {
                        this.f54167g = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 11) {
                        this.f54168h = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 11) {
                        this.f54169i = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 11:
                    if (h.f53527b == 11) {
                        this.f54170j = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 12:
                    if (h.f53527b == 11) {
                        this.f54171k = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 13:
                    if (h.f53527b == 8) {
                        this.f54149a = gzVar.mo19662s();
                        m19932a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 14:
                    if (h.f53527b == 8) {
                        this.f54157b = gzVar.mo19662s();
                        m19927b(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 15:
                    if (h.f53527b == 11) {
                        this.f54172l = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 16:
                    if (h.f53527b == 11) {
                        this.f54173m = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 17:
                    if (h.f53527b == 11) {
                        this.f54174n = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 18:
                    if (h.f53527b == 11) {
                        this.f54175o = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 19:
                    if (h.f53527b == 8) {
                        this.f54161c = gzVar.mo19662s();
                        m19922c(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 20:
                    if (h.f53527b == 8) {
                        this.f54151a = EnumC17036ht.m20143a(gzVar.mo19662s());
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 21:
                    if (h.f53527b == 2) {
                        this.f54156a = gzVar.mo19665p();
                        m19919d(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 22:
                    if (h.f53527b == 10) {
                        this.f54150a = gzVar.mo19661t();
                        m19916e(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 23:
                    if (h.f53527b == 10) {
                        this.f54158b = gzVar.mo19661t();
                        m19913f(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 24:
                    if (h.f53527b == 11) {
                        this.f54176p = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 25:
                    if (h.f53527b == 11) {
                        this.f54177q = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 26:
                    if (h.f53527b == 2) {
                        this.f54160b = gzVar.mo19665p();
                        m19910g(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                default:
                    switch (s) {
                        case 100:
                            if (h.f53527b == 13) {
                                C17014gy j = gzVar.mo19634j();
                                this.f54155a = new HashMap(j.f53538c * 2);
                                for (int i = 0; i < j.f53538c; i++) {
                                    this.f54155a.put(gzVar.mo19631v(), gzVar.mo19631v());
                                }
                                gzVar.mo19668k();
                                break;
                            }
                            break;
                        case 101:
                            if (h.f53527b == 2) {
                                this.f54163c = gzVar.mo19665p();
                                m19907h(true);
                                break;
                            }
                            break;
                        case 102:
                            if (h.f53527b == 11) {
                                this.f54178r = gzVar.mo19631v();
                                continue;
                            }
                            break;
                    }
                    gzVar.mo19669i();
                    break;
            }
            C17017ha.m20312a(gzVar, h.f53527b);
            gzVar.mo19669i();
        }
    }

    /* renamed from: a */
    public void m19932a(boolean z) {
        this.f54154a.set(0, z);
    }

    /* renamed from: a */
    public boolean m19938a() {
        return this.f54153a != null;
    }

    /* renamed from: a */
    public boolean m19934a(C17049if ifVar) {
        if (ifVar == null) {
            return false;
        }
        boolean a = m19938a();
        boolean a2 = ifVar.m19938a();
        if ((a || a2) && (!a || !a2 || !this.f54153a.equals(ifVar.f54153a))) {
            return false;
        }
        boolean b = m19930b();
        boolean b2 = ifVar.m19930b();
        if ((b || b2) && (!b || !b2 || !this.f54152a.m20139a(ifVar.f54152a))) {
            return false;
        }
        boolean c = m19925c();
        boolean c2 = ifVar.m19925c();
        if ((c || c2) && (!c || !c2 || !this.f54159b.equals(ifVar.f54159b))) {
            return false;
        }
        boolean d = m19921d();
        boolean d2 = ifVar.m19921d();
        if ((d || d2) && (!d || !d2 || !this.f54162c.equals(ifVar.f54162c))) {
            return false;
        }
        boolean e = m19918e();
        boolean e2 = ifVar.m19918e();
        if ((e || e2) && (!e || !e2 || !this.f54164d.equals(ifVar.f54164d))) {
            return false;
        }
        boolean f = m19915f();
        boolean f2 = ifVar.m19915f();
        if ((f || f2) && (!f || !f2 || !this.f54165e.equals(ifVar.f54165e))) {
            return false;
        }
        boolean g = m19912g();
        boolean g2 = ifVar.m19912g();
        if ((g || g2) && (!g || !g2 || !this.f54166f.equals(ifVar.f54166f))) {
            return false;
        }
        boolean h = m19909h();
        boolean h2 = ifVar.m19909h();
        if ((h || h2) && (!h || !h2 || !this.f54167g.equals(ifVar.f54167g))) {
            return false;
        }
        boolean i = m19906i();
        boolean i2 = ifVar.m19906i();
        if ((i || i2) && (!i || !i2 || !this.f54168h.equals(ifVar.f54168h))) {
            return false;
        }
        boolean j = m19904j();
        boolean j2 = ifVar.m19904j();
        if ((j || j2) && (!j || !j2 || !this.f54169i.equals(ifVar.f54169i))) {
            return false;
        }
        boolean k = m19903k();
        boolean k2 = ifVar.m19903k();
        if ((k || k2) && (!k || !k2 || !this.f54170j.equals(ifVar.f54170j))) {
            return false;
        }
        boolean l = m19902l();
        boolean l2 = ifVar.m19902l();
        if ((l || l2) && (!l || !l2 || !this.f54171k.equals(ifVar.f54171k))) {
            return false;
        }
        boolean m = m19901m();
        boolean m2 = ifVar.m19901m();
        if ((m || m2) && (!m || !m2 || this.f54149a != ifVar.f54149a)) {
            return false;
        }
        boolean n = m19900n();
        boolean n2 = ifVar.m19900n();
        if ((n || n2) && (!n || !n2 || this.f54157b != ifVar.f54157b)) {
            return false;
        }
        boolean o = m19899o();
        boolean o2 = ifVar.m19899o();
        if ((o || o2) && (!o || !o2 || !this.f54172l.equals(ifVar.f54172l))) {
            return false;
        }
        boolean p = m19898p();
        boolean p2 = ifVar.m19898p();
        if ((p || p2) && (!p || !p2 || !this.f54173m.equals(ifVar.f54173m))) {
            return false;
        }
        boolean q = m19897q();
        boolean q2 = ifVar.m19897q();
        if ((q || q2) && (!q || !q2 || !this.f54174n.equals(ifVar.f54174n))) {
            return false;
        }
        boolean r = m19896r();
        boolean r2 = ifVar.m19896r();
        if ((r || r2) && (!r || !r2 || !this.f54175o.equals(ifVar.f54175o))) {
            return false;
        }
        boolean s = m19895s();
        boolean s2 = ifVar.m19895s();
        if ((s || s2) && (!s || !s2 || this.f54161c != ifVar.f54161c)) {
            return false;
        }
        boolean t = m19894t();
        boolean t2 = ifVar.m19894t();
        if ((t || t2) && (!t || !t2 || !this.f54151a.equals(ifVar.f54151a))) {
            return false;
        }
        boolean u = m19893u();
        boolean u2 = ifVar.m19893u();
        if ((u || u2) && (!u || !u2 || this.f54156a != ifVar.f54156a)) {
            return false;
        }
        boolean v = m19892v();
        boolean v2 = ifVar.m19892v();
        if ((v || v2) && (!v || !v2 || this.f54150a != ifVar.f54150a)) {
            return false;
        }
        boolean w = m19891w();
        boolean w2 = ifVar.m19891w();
        if ((w || w2) && (!w || !w2 || this.f54158b != ifVar.f54158b)) {
            return false;
        }
        boolean x = m19890x();
        boolean x2 = ifVar.m19890x();
        if ((x || x2) && (!x || !x2 || !this.f54176p.equals(ifVar.f54176p))) {
            return false;
        }
        boolean y = m19889y();
        boolean y2 = ifVar.m19889y();
        if ((y || y2) && (!y || !y2 || !this.f54177q.equals(ifVar.f54177q))) {
            return false;
        }
        boolean z = m19888z();
        boolean z2 = ifVar.m19888z();
        if ((z || z2) && (!z || !z2 || this.f54160b != ifVar.f54160b)) {
            return false;
        }
        boolean A = m19943A();
        boolean A2 = ifVar.m19943A();
        if ((A || A2) && (!A || !A2 || !this.f54155a.equals(ifVar.f54155a))) {
            return false;
        }
        boolean B = m19942B();
        boolean B2 = ifVar.m19942B();
        if ((B || B2) && (!B || !B2 || this.f54163c != ifVar.f54163c)) {
            return false;
        }
        boolean C = m19941C();
        boolean C2 = ifVar.m19941C();
        if (C || C2) {
            return C && C2 && this.f54178r.equals(ifVar.f54178r);
        }
        return true;
    }

    /* renamed from: b */
    public C17049if m19929b(int i) {
        this.f54157b = i;
        m19927b(true);
        return this;
    }

    /* renamed from: b */
    public C17049if m19928b(String str) {
        this.f54162c = str;
        return this;
    }

    /* renamed from: b */
    public String m19931b() {
        return this.f54162c;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19939a();
        gzVar.mo19685a(f54141s);
        if (this.f54153a != null && m19938a()) {
            gzVar.mo19688a(f54142t);
            gzVar.mo19684a(this.f54153a);
            gzVar.mo19679b();
        }
        if (this.f54152a != null && m19930b()) {
            gzVar.mo19688a(f54143u);
            this.f54152a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54159b != null) {
            gzVar.mo19688a(f54144v);
            gzVar.mo19684a(this.f54159b);
            gzVar.mo19679b();
        }
        if (this.f54162c != null) {
            gzVar.mo19688a(f54145w);
            gzVar.mo19684a(this.f54162c);
            gzVar.mo19679b();
        }
        if (this.f54164d != null && m19918e()) {
            gzVar.mo19688a(f54146x);
            gzVar.mo19684a(this.f54164d);
            gzVar.mo19679b();
        }
        if (this.f54165e != null && m19915f()) {
            gzVar.mo19688a(f54147y);
            gzVar.mo19684a(this.f54165e);
            gzVar.mo19679b();
        }
        if (this.f54166f != null) {
            gzVar.mo19688a(f54148z);
            gzVar.mo19684a(this.f54166f);
            gzVar.mo19679b();
        }
        if (this.f54167g != null && m19909h()) {
            gzVar.mo19688a(f54119A);
            gzVar.mo19684a(this.f54167g);
            gzVar.mo19679b();
        }
        if (this.f54168h != null && m19906i()) {
            gzVar.mo19688a(f54120B);
            gzVar.mo19684a(this.f54168h);
            gzVar.mo19679b();
        }
        if (this.f54169i != null && m19904j()) {
            gzVar.mo19688a(f54121C);
            gzVar.mo19684a(this.f54169i);
            gzVar.mo19679b();
        }
        if (this.f54170j != null && m19903k()) {
            gzVar.mo19688a(f54122D);
            gzVar.mo19684a(this.f54170j);
            gzVar.mo19679b();
        }
        if (this.f54171k != null && m19902l()) {
            gzVar.mo19688a(f54123E);
            gzVar.mo19684a(this.f54171k);
            gzVar.mo19679b();
        }
        if (m19901m()) {
            gzVar.mo19688a(f54124F);
            gzVar.mo19690a(this.f54149a);
            gzVar.mo19679b();
        }
        if (m19900n()) {
            gzVar.mo19688a(f54125G);
            gzVar.mo19690a(this.f54157b);
            gzVar.mo19679b();
        }
        if (this.f54172l != null && m19899o()) {
            gzVar.mo19688a(f54126H);
            gzVar.mo19684a(this.f54172l);
            gzVar.mo19679b();
        }
        if (this.f54173m != null && m19898p()) {
            gzVar.mo19688a(f54127I);
            gzVar.mo19684a(this.f54173m);
            gzVar.mo19679b();
        }
        if (this.f54174n != null && m19897q()) {
            gzVar.mo19688a(f54128J);
            gzVar.mo19684a(this.f54174n);
            gzVar.mo19679b();
        }
        if (this.f54175o != null && m19896r()) {
            gzVar.mo19688a(f54129K);
            gzVar.mo19684a(this.f54175o);
            gzVar.mo19679b();
        }
        if (m19895s()) {
            gzVar.mo19688a(f54130L);
            gzVar.mo19690a(this.f54161c);
            gzVar.mo19679b();
        }
        if (this.f54151a != null && m19894t()) {
            gzVar.mo19688a(f54131M);
            gzVar.mo19690a(this.f54151a.m20144a());
            gzVar.mo19679b();
        }
        if (m19893u()) {
            gzVar.mo19688a(f54132N);
            gzVar.mo19681a(this.f54156a);
            gzVar.mo19679b();
        }
        if (m19892v()) {
            gzVar.mo19688a(f54133O);
            gzVar.mo19689a(this.f54150a);
            gzVar.mo19679b();
        }
        if (m19891w()) {
            gzVar.mo19688a(f54134P);
            gzVar.mo19689a(this.f54158b);
            gzVar.mo19679b();
        }
        if (this.f54176p != null && m19890x()) {
            gzVar.mo19688a(f54135Q);
            gzVar.mo19684a(this.f54176p);
            gzVar.mo19679b();
        }
        if (this.f54177q != null && m19889y()) {
            gzVar.mo19688a(f54136R);
            gzVar.mo19684a(this.f54177q);
            gzVar.mo19679b();
        }
        if (m19888z()) {
            gzVar.mo19688a(f54137S);
            gzVar.mo19681a(this.f54160b);
            gzVar.mo19679b();
        }
        if (this.f54155a != null && m19943A()) {
            gzVar.mo19688a(f54138T);
            gzVar.mo19686a(new C17014gy((byte) 11, (byte) 11, this.f54155a.size()));
            for (Map.Entry<String, String> entry : this.f54155a.entrySet()) {
                gzVar.mo19684a(entry.getKey());
                gzVar.mo19684a(entry.getValue());
            }
            gzVar.mo19675d();
            gzVar.mo19679b();
        }
        if (m19942B()) {
            gzVar.mo19688a(f54139U);
            gzVar.mo19681a(this.f54163c);
            gzVar.mo19679b();
        }
        if (this.f54178r != null && m19941C()) {
            gzVar.mo19688a(f54140V);
            gzVar.mo19684a(this.f54178r);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m19927b(boolean z) {
        this.f54154a.set(1, z);
    }

    /* renamed from: b */
    public boolean m19930b() {
        return this.f54152a != null;
    }

    /* renamed from: c */
    public C17049if m19924c(int i) {
        this.f54161c = i;
        m19922c(true);
        return this;
    }

    /* renamed from: c */
    public C17049if m19923c(String str) {
        this.f54164d = str;
        return this;
    }

    /* renamed from: c */
    public String m19926c() {
        return this.f54166f;
    }

    /* renamed from: c */
    public void m19922c(boolean z) {
        this.f54154a.set(2, z);
    }

    /* renamed from: c */
    public boolean m19925c() {
        return this.f54159b != null;
    }

    /* renamed from: d */
    public C17049if m19920d(String str) {
        this.f54165e = str;
        return this;
    }

    /* renamed from: d */
    public void m19919d(boolean z) {
        this.f54154a.set(3, z);
    }

    /* renamed from: d */
    public boolean m19921d() {
        return this.f54162c != null;
    }

    /* renamed from: e */
    public C17049if m19917e(String str) {
        this.f54166f = str;
        return this;
    }

    /* renamed from: e */
    public void m19916e(boolean z) {
        this.f54154a.set(4, z);
    }

    /* renamed from: e */
    public boolean m19918e() {
        return this.f54164d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17049if)) {
            return m19934a((C17049if) obj);
        }
        return false;
    }

    /* renamed from: f */
    public C17049if m19914f(String str) {
        this.f54167g = str;
        return this;
    }

    /* renamed from: f */
    public void m19913f(boolean z) {
        this.f54154a.set(5, z);
    }

    /* renamed from: f */
    public boolean m19915f() {
        return this.f54165e != null;
    }

    /* renamed from: g */
    public C17049if m19911g(String str) {
        this.f54168h = str;
        return this;
    }

    /* renamed from: g */
    public void m19910g(boolean z) {
        this.f54154a.set(6, z);
    }

    /* renamed from: g */
    public boolean m19912g() {
        return this.f54166f != null;
    }

    /* renamed from: h */
    public C17049if m19908h(String str) {
        this.f54171k = str;
        return this;
    }

    /* renamed from: h */
    public void m19907h(boolean z) {
        this.f54154a.set(7, z);
    }

    /* renamed from: h */
    public boolean m19909h() {
        return this.f54167g != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public C17049if m19905i(String str) {
        this.f54175o = str;
        return this;
    }

    /* renamed from: i */
    public boolean m19906i() {
        return this.f54168h != null;
    }

    /* renamed from: j */
    public boolean m19904j() {
        return this.f54169i != null;
    }

    /* renamed from: k */
    public boolean m19903k() {
        return this.f54170j != null;
    }

    /* renamed from: l */
    public boolean m19902l() {
        return this.f54171k != null;
    }

    /* renamed from: m */
    public boolean m19901m() {
        return this.f54154a.get(0);
    }

    /* renamed from: n */
    public boolean m19900n() {
        return this.f54154a.get(1);
    }

    /* renamed from: o */
    public boolean m19899o() {
        return this.f54172l != null;
    }

    /* renamed from: p */
    public boolean m19898p() {
        return this.f54173m != null;
    }

    /* renamed from: q */
    public boolean m19897q() {
        return this.f54174n != null;
    }

    /* renamed from: r */
    public boolean m19896r() {
        return this.f54175o != null;
    }

    /* renamed from: s */
    public boolean m19895s() {
        return this.f54154a.get(2);
    }

    /* renamed from: t */
    public boolean m19894t() {
        return this.f54151a != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionRegistration(");
        if (m19938a()) {
            sb.append("debug:");
            String str = this.f54153a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m19930b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f54152a;
            if (huVar == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(huVar);
            }
            z = false;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f54159b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("appId:");
        String str3 = this.f54162c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        if (m19918e()) {
            sb.append(", ");
            sb.append("appVersion:");
            String str4 = this.f54164d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m19915f()) {
            sb.append(", ");
            sb.append("packageName:");
            String str5 = this.f54165e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        sb.append(", ");
        sb.append("token:");
        String str6 = this.f54166f;
        if (str6 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str6);
        }
        if (m19909h()) {
            sb.append(", ");
            sb.append("deviceId:");
            String str7 = this.f54167g;
            if (str7 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str7);
            }
        }
        if (m19906i()) {
            sb.append(", ");
            sb.append("aliasName:");
            String str8 = this.f54168h;
            if (str8 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str8);
            }
        }
        if (m19904j()) {
            sb.append(", ");
            sb.append("sdkVersion:");
            String str9 = this.f54169i;
            if (str9 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str9);
            }
        }
        if (m19903k()) {
            sb.append(", ");
            sb.append("regId:");
            String str10 = this.f54170j;
            if (str10 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str10);
            }
        }
        if (m19902l()) {
            sb.append(", ");
            sb.append("pushSdkVersionName:");
            String str11 = this.f54171k;
            if (str11 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str11);
            }
        }
        if (m19901m()) {
            sb.append(", ");
            sb.append("pushSdkVersionCode:");
            sb.append(this.f54149a);
        }
        if (m19900n()) {
            sb.append(", ");
            sb.append("appVersionCode:");
            sb.append(this.f54157b);
        }
        if (m19899o()) {
            sb.append(", ");
            sb.append("androidId:");
            String str12 = this.f54172l;
            if (str12 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str12);
            }
        }
        if (m19898p()) {
            sb.append(", ");
            sb.append("imei:");
            String str13 = this.f54173m;
            if (str13 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str13);
            }
        }
        if (m19897q()) {
            sb.append(", ");
            sb.append("serial:");
            String str14 = this.f54174n;
            if (str14 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str14);
            }
        }
        if (m19896r()) {
            sb.append(", ");
            sb.append("imeiMd5:");
            String str15 = this.f54175o;
            if (str15 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str15);
            }
        }
        if (m19895s()) {
            sb.append(", ");
            sb.append("spaceId:");
            sb.append(this.f54161c);
        }
        if (m19894t()) {
            sb.append(", ");
            sb.append("reason:");
            EnumC17036ht htVar = this.f54151a;
            if (htVar == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(htVar);
            }
        }
        if (m19893u()) {
            sb.append(", ");
            sb.append("validateToken:");
            sb.append(this.f54156a);
        }
        if (m19892v()) {
            sb.append(", ");
            sb.append("miid:");
            sb.append(this.f54150a);
        }
        if (m19891w()) {
            sb.append(", ");
            sb.append("createdTs:");
            sb.append(this.f54158b);
        }
        if (m19890x()) {
            sb.append(", ");
            sb.append("subImei:");
            String str16 = this.f54176p;
            if (str16 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str16);
            }
        }
        if (m19889y()) {
            sb.append(", ");
            sb.append("subImeiMd5:");
            String str17 = this.f54177q;
            if (str17 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str17);
            }
        }
        if (m19888z()) {
            sb.append(", ");
            sb.append("isHybridFrame:");
            sb.append(this.f54160b);
        }
        if (m19943A()) {
            sb.append(", ");
            sb.append("connectionAttrs:");
            Map<String, String> map = this.f54155a;
            if (map == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(map);
            }
        }
        if (m19942B()) {
            sb.append(", ");
            sb.append("cleanOldRegInfo:");
            sb.append(this.f54163c);
        }
        if (m19941C()) {
            sb.append(", ");
            sb.append("oldRegId:");
            String str18 = this.f54178r;
            if (str18 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str18);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public boolean m19893u() {
        return this.f54154a.get(3);
    }

    /* renamed from: v */
    public boolean m19892v() {
        return this.f54154a.get(4);
    }

    /* renamed from: w */
    public boolean m19891w() {
        return this.f54154a.get(5);
    }

    /* renamed from: x */
    public boolean m19890x() {
        return this.f54176p != null;
    }

    /* renamed from: y */
    public boolean m19889y() {
        return this.f54177q != null;
    }

    /* renamed from: z */
    public boolean m19888z() {
        return this.f54154a.get(6);
    }
}
