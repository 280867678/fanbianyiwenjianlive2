package p451h.p452k0.p465n;

import p426f.p429c0.C7463o;
import p426f.p429c0.C7464p;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.C7914v;
import p451h.p452k0.C7687b;

/* renamed from: h.k0.n.e */
/* loaded from: classes2.dex */
public final class C7882e {

    /* renamed from: a */
    public static final C7883a f30944a = new C7883a(null);

    /* renamed from: b */
    public final boolean f30945b;

    /* renamed from: c */
    public final Integer f30946c;

    /* renamed from: d */
    public final boolean f30947d;

    /* renamed from: e */
    public final Integer f30948e;

    /* renamed from: f */
    public final boolean f30949f;

    /* renamed from: g */
    public final boolean f30950g;

    /* renamed from: h.k0.n.e$a */
    /* loaded from: classes2.dex */
    public static final class C7883a {
        private C7883a() {
        }

        public /* synthetic */ C7883a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7882e m930a(C7914v c7914v) {
            boolean m2271m;
            boolean m2271m2;
            boolean m2271m3;
            boolean m2271m4;
            boolean m2271m5;
            boolean m2271m6;
            Integer m2276i;
            Integer m2276i2;
            C7603l.m1980e(c7914v, "responseHeaders");
            int size = c7914v.size();
            boolean z = false;
            Integer num = null;
            boolean z2 = false;
            Integer num2 = null;
            boolean z3 = false;
            boolean z4 = false;
            for (int i = 0; i < size; i++) {
                m2271m = C7464p.m2271m(c7914v.m848c(i), "Sec-WebSocket-Extensions", true);
                if (m2271m) {
                    String m845f = c7914v.m845f(i);
                    int i2 = 0;
                    while (i2 < m845f.length()) {
                        int m1603o = C7687b.m1603o(m845f, ',', i2, 0, 4, null);
                        int m1605m = C7687b.m1605m(m845f, ';', i2, m1603o);
                        String m1621U = C7687b.m1621U(m845f, i2, m1605m);
                        int i3 = m1605m + 1;
                        m2271m2 = C7464p.m2271m(m1621U, "permessage-deflate", true);
                        if (m2271m2) {
                            if (z) {
                                z4 = true;
                            }
                            while (i3 < m1603o) {
                                int m1605m2 = C7687b.m1605m(m845f, ';', i3, m1603o);
                                int m1605m3 = C7687b.m1605m(m845f, '=', i3, m1605m2);
                                String m1621U2 = C7687b.m1621U(m845f, i3, m1605m3);
                                String m2226g0 = m1605m3 < m1605m2 ? C7465q.m2226g0(C7687b.m1621U(m845f, m1605m3 + 1, m1605m2), "\"") : null;
                                int i4 = m1605m2 + 1;
                                m2271m3 = C7464p.m2271m(m1621U2, "client_max_window_bits", true);
                                if (m2271m3) {
                                    if (num != null) {
                                        z4 = true;
                                    }
                                    if (m2226g0 != null) {
                                        m2276i2 = C7463o.m2276i(m2226g0);
                                        num = m2276i2;
                                    } else {
                                        num = null;
                                    }
                                    if (num != null) {
                                        i3 = i4;
                                    }
                                    z4 = true;
                                    i3 = i4;
                                } else {
                                    m2271m4 = C7464p.m2271m(m1621U2, "client_no_context_takeover", true);
                                    if (m2271m4) {
                                        if (z2) {
                                            z4 = true;
                                        }
                                        if (m2226g0 != null) {
                                            z4 = true;
                                        }
                                        z2 = true;
                                    } else {
                                        m2271m5 = C7464p.m2271m(m1621U2, "server_max_window_bits", true);
                                        if (m2271m5) {
                                            if (num2 != null) {
                                                z4 = true;
                                            }
                                            if (m2226g0 != null) {
                                                m2276i = C7463o.m2276i(m2226g0);
                                                num2 = m2276i;
                                            } else {
                                                num2 = null;
                                            }
                                            if (num2 != null) {
                                            }
                                            z4 = true;
                                        } else {
                                            m2271m6 = C7464p.m2271m(m1621U2, "server_no_context_takeover", true);
                                            if (m2271m6) {
                                                if (z3) {
                                                    z4 = true;
                                                }
                                                if (m2226g0 != null) {
                                                    z4 = true;
                                                }
                                                z3 = true;
                                            }
                                            z4 = true;
                                        }
                                    }
                                    i3 = i4;
                                }
                            }
                            i2 = i3;
                            z = true;
                        } else {
                            i2 = i3;
                            z4 = true;
                        }
                    }
                }
            }
            return new C7882e(z, num, z2, num2, z3, z4);
        }
    }

    public C7882e() {
        this(false, null, false, null, false, false, 63, null);
    }

    public C7882e(boolean z, Integer num, boolean z2, Integer num2, boolean z3, boolean z4) {
        this.f30945b = z;
        this.f30946c = num;
        this.f30947d = z2;
        this.f30948e = num2;
        this.f30949f = z3;
        this.f30950g = z4;
    }

    public /* synthetic */ C7882e(boolean z, Integer num, boolean z2, Integer num2, boolean z3, boolean z4, int i, C7598g c7598g) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : num, (i & 4) != 0 ? false : z2, (i & 8) == 0 ? num2 : null, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4);
    }

    /* renamed from: a */
    public final boolean m931a(boolean z) {
        return z ? this.f30947d : this.f30949f;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof C7882e)) {
                return false;
            }
            C7882e c7882e = (C7882e) obj;
            return this.f30945b == c7882e.f30945b && C7603l.m1984a(this.f30946c, c7882e.f30946c) && this.f30947d == c7882e.f30947d && C7603l.m1984a(this.f30948e, c7882e.f30948e) && this.f30949f == c7882e.f30949f && this.f30950g == c7882e.f30950g;
        }
        return true;
    }

    public int hashCode() {
        boolean z = this.f30945b;
        int i = 1;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = i2 * 31;
        Integer num = this.f30946c;
        int i5 = 0;
        int hashCode = (i4 + (num != null ? num.hashCode() : 0)) * 31;
        boolean z2 = this.f30947d;
        if (z2) {
            z2 = true;
        }
        int i6 = z2 ? 1 : 0;
        int i7 = z2 ? 1 : 0;
        int i8 = (hashCode + i6) * 31;
        Integer num2 = this.f30948e;
        if (num2 != null) {
            i5 = num2.hashCode();
        }
        int i9 = (i8 + i5) * 31;
        boolean z3 = this.f30949f;
        if (z3) {
            z3 = true;
        }
        int i10 = z3 ? 1 : 0;
        int i11 = z3 ? 1 : 0;
        int i12 = (i9 + i10) * 31;
        boolean z4 = this.f30950g;
        if (!z4) {
            i = z4 ? 1 : 0;
        }
        return i12 + i;
    }

    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.f30945b + ", clientMaxWindowBits=" + this.f30946c + ", clientNoContextTakeover=" + this.f30947d + ", serverMaxWindowBits=" + this.f30948e + ", serverNoContextTakeover=" + this.f30949f + ", unknownValues=" + this.f30950g + ")";
    }
}
