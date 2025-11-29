package p063c.p118i.p195d.p202v.p204c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.p199u.AbstractC2947i;
import p063c.p118i.p195d.p199u.C2940b;
import p063c.p118i.p195d.p199u.C2945g;
import p063c.p118i.p195d.p199u.p200m.C2951a;
import p063c.p118i.p195d.p199u.p200m.C2952b;

/* renamed from: c.i.d.v.c.a */
/* loaded from: classes.dex */
public final class C2969a {

    /* renamed from: a */
    private final C2940b f12591a;

    /* renamed from: b */
    private final C2952b f12592b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.d.v.c.a$b */
    /* loaded from: classes.dex */
    public static final class C2971b {

        /* renamed from: a */
        private final C2929q f12593a;

        /* renamed from: b */
        private final C2929q f12594b;

        /* renamed from: c */
        private final int f12595c;

        private C2971b(C2929q c2929q, C2929q c2929q2, int i) {
            this.f12593a = c2929q;
            this.f12594b = c2929q2;
            this.f12595c = i;
        }

        /* renamed from: a */
        C2929q mo10271a() {
            return this.f12593a;
        }

        /* renamed from: b */
        C2929q mo10272b() {
            return this.f12594b;
        }

        /* renamed from: c */
        int mo10273c() {
            return this.f12595c;
        }

        public String toString() {
            return this.f12593a + "/" + this.f12594b + '/' + this.f12595c;
        }
    }

    /* renamed from: c.i.d.v.c.a$c */
    /* loaded from: classes.dex */
    private static final class C2972c implements Serializable, Comparator<C2971b> {
        private C2972c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C2971b c2971b, C2971b c2971b2) {
            return c2971b.mo10273c() - c2971b2.mo10273c();
        }
    }

    public C2969a(C2940b c2940b) {
        this.f12591a = c2940b;
        this.f12592b = new C2952b(c2940b);
    }

    /* renamed from: a */
    private C2929q m14170a(C2929q c2929q, C2929q c2929q2, C2929q c2929q3, C2929q c2929q4, int i) {
        float f = i;
        float m14172d = m14172d(c2929q, c2929q2) / f;
        float m14172d2 = m14172d(c2929q3, c2929q4);
        C2929q c2929q5 = new C2929q(c2929q4.mo10150c() + (((c2929q4.mo10150c() - c2929q3.mo10150c()) / m14172d2) * m14172d), c2929q4.mo10151d() + (m14172d * ((c2929q4.mo10151d() - c2929q3.mo10151d()) / m14172d2)));
        float m14172d3 = m14172d(c2929q, c2929q3) / f;
        float m14172d4 = m14172d(c2929q2, c2929q4);
        C2929q c2929q6 = new C2929q(c2929q4.mo10150c() + (((c2929q4.mo10150c() - c2929q2.mo10150c()) / m14172d4) * m14172d3), c2929q4.mo10151d() + (m14172d3 * ((c2929q4.mo10151d() - c2929q2.mo10151d()) / m14172d4)));
        if (m14174f(c2929q5)) {
            return (m14174f(c2929q6) && Math.abs(m14176h(c2929q3, c2929q5).mo10273c() - m14176h(c2929q2, c2929q5).mo10273c()) > Math.abs(m14176h(c2929q3, c2929q6).mo10273c() - m14176h(c2929q2, c2929q6).mo10273c())) ? c2929q6 : c2929q5;
        } else if (!m14174f(c2929q6)) {
            return null;
        } else {
            return c2929q6;
        }
    }

    /* renamed from: b */
    private C2929q m14171b(C2929q c2929q, C2929q c2929q2, C2929q c2929q3, C2929q c2929q4, int i, int i2) {
        float m14172d = m14172d(c2929q, c2929q2) / i;
        float m14172d2 = m14172d(c2929q3, c2929q4);
        C2929q c2929q5 = new C2929q(c2929q4.mo10150c() + (((c2929q4.mo10150c() - c2929q3.mo10150c()) / m14172d2) * m14172d), c2929q4.mo10151d() + (m14172d * ((c2929q4.mo10151d() - c2929q3.mo10151d()) / m14172d2)));
        float m14172d3 = m14172d(c2929q, c2929q3) / i2;
        float m14172d4 = m14172d(c2929q2, c2929q4);
        C2929q c2929q6 = new C2929q(c2929q4.mo10150c() + (((c2929q4.mo10150c() - c2929q2.mo10150c()) / m14172d4) * m14172d3), c2929q4.mo10151d() + (m14172d3 * ((c2929q4.mo10151d() - c2929q2.mo10151d()) / m14172d4)));
        if (m14174f(c2929q5)) {
            return (m14174f(c2929q6) && Math.abs(i - m14176h(c2929q3, c2929q5).mo10273c()) + Math.abs(i2 - m14176h(c2929q2, c2929q5).mo10273c()) > Math.abs(i - m14176h(c2929q3, c2929q6).mo10273c()) + Math.abs(i2 - m14176h(c2929q2, c2929q6).mo10273c())) ? c2929q6 : c2929q5;
        } else if (!m14174f(c2929q6)) {
            return null;
        } else {
            return c2929q6;
        }
    }

    /* renamed from: d */
    private static int m14172d(C2929q c2929q, C2929q c2929q2) {
        return C2951a.m14098c(C2929q.m13979b(c2929q, c2929q2));
    }

    /* renamed from: e */
    private static void m14173e(Map<C2929q, Integer> map, C2929q c2929q) {
        Integer num = map.get(c2929q);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        map.put(c2929q, Integer.valueOf(i));
    }

    /* renamed from: f */
    private boolean m14174f(C2929q c2929q) {
        return c2929q.mo10150c() >= 0.0f && c2929q.mo10150c() < ((float) this.f12591a.mo10197j()) && c2929q.mo10151d() > 0.0f && c2929q.mo10151d() < ((float) this.f12591a.mo10193g());
    }

    /* renamed from: g */
    private static C2940b m14175g(C2940b c2940b, C2929q c2929q, C2929q c2929q2, C2929q c2929q3, C2929q c2929q4, int i, int i2) {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return AbstractC2947i.m14080b().mo10222c(c2940b, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, c2929q.mo10150c(), c2929q.mo10151d(), c2929q4.mo10150c(), c2929q4.mo10151d(), c2929q3.mo10150c(), c2929q3.mo10151d(), c2929q2.mo10150c(), c2929q2.mo10151d());
    }

    /* renamed from: h */
    private C2971b m14176h(C2929q c2929q, C2929q c2929q2) {
        int mo10150c = (int) c2929q.mo10150c();
        int mo10151d = (int) c2929q.mo10151d();
        int mo10150c2 = (int) c2929q2.mo10150c();
        int mo10151d2 = (int) c2929q2.mo10151d();
        int i = 0;
        int i2 = 1;
        boolean z = Math.abs(mo10151d2 - mo10151d) > Math.abs(mo10150c2 - mo10150c);
        if (z) {
            mo10151d = mo10150c;
            mo10150c = mo10151d;
            mo10151d2 = mo10150c2;
            mo10150c2 = mo10151d2;
        }
        int abs = Math.abs(mo10150c2 - mo10150c);
        int abs2 = Math.abs(mo10151d2 - mo10151d);
        int i3 = (-abs) / 2;
        int i4 = mo10151d < mo10151d2 ? 1 : -1;
        if (mo10150c >= mo10150c2) {
            i2 = -1;
        }
        boolean mo10189d = this.f12591a.mo10189d(z ? mo10151d : mo10150c, z ? mo10150c : mo10151d);
        while (mo10150c != mo10150c2) {
            boolean mo10189d2 = this.f12591a.mo10189d(z ? mo10151d : mo10150c, z ? mo10150c : mo10151d);
            if (mo10189d2 != mo10189d) {
                i++;
                mo10189d = mo10189d2;
            }
            i3 += abs2;
            if (i3 > 0) {
                if (mo10151d == mo10151d2) {
                    break;
                }
                mo10151d += i4;
                i3 -= abs;
            }
            mo10150c += i2;
        }
        return new C2971b(c2929q, c2929q2, i);
    }

    /* renamed from: c */
    public C2945g mo10270c() {
        C2929q c2929q;
        C2940b m14175g;
        C2929q[] mo10229c = this.f12592b.mo10229c();
        C2929q c2929q2 = mo10229c[0];
        C2929q c2929q3 = mo10229c[1];
        C2929q c2929q4 = mo10229c[2];
        C2929q c2929q5 = mo10229c[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(m14176h(c2929q2, c2929q3));
        arrayList.add(m14176h(c2929q2, c2929q4));
        arrayList.add(m14176h(c2929q3, c2929q5));
        arrayList.add(m14176h(c2929q4, c2929q5));
        C2929q c2929q6 = null;
        Collections.sort(arrayList, new C2972c());
        C2971b c2971b = (C2971b) arrayList.get(0);
        C2971b c2971b2 = (C2971b) arrayList.get(1);
        HashMap hashMap = new HashMap();
        m14173e(hashMap, c2971b.mo10271a());
        m14173e(hashMap, c2971b.mo10272b());
        m14173e(hashMap, c2971b2.mo10271a());
        m14173e(hashMap, c2971b2.mo10272b());
        C2929q c2929q7 = null;
        C2929q c2929q8 = null;
        for (Map.Entry entry : hashMap.entrySet()) {
            C2929q c2929q9 = (C2929q) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                c2929q7 = c2929q9;
            } else if (c2929q6 == null) {
                c2929q6 = c2929q9;
            } else {
                c2929q8 = c2929q9;
            }
        }
        if (c2929q6 == null || c2929q7 == null || c2929q8 == null) {
            throw C2922j.m13963a();
        }
        C2929q[] c2929qArr = {c2929q6, c2929q7, c2929q8};
        C2929q.m13980e(c2929qArr);
        C2929q c2929q10 = c2929qArr[0];
        C2929q c2929q11 = c2929qArr[1];
        C2929q c2929q12 = c2929qArr[2];
        C2929q c2929q13 = !hashMap.containsKey(c2929q2) ? c2929q2 : !hashMap.containsKey(c2929q3) ? c2929q3 : !hashMap.containsKey(c2929q4) ? c2929q4 : c2929q5;
        int mo10273c = m14176h(c2929q12, c2929q13).mo10273c();
        int mo10273c2 = m14176h(c2929q10, c2929q13).mo10273c();
        if ((mo10273c & 1) == 1) {
            mo10273c++;
        }
        int i = mo10273c + 2;
        if ((mo10273c2 & 1) == 1) {
            mo10273c2++;
        }
        int i2 = mo10273c2 + 2;
        if (i * 4 >= i2 * 7 || i2 * 4 >= i * 7) {
            c2929q = c2929q12;
            C2929q m14171b = m14171b(c2929q11, c2929q10, c2929q12, c2929q13, i, i2);
            if (m14171b != null) {
                c2929q13 = m14171b;
            }
            int mo10273c3 = m14176h(c2929q, c2929q13).mo10273c();
            int mo10273c4 = m14176h(c2929q10, c2929q13).mo10273c();
            if ((mo10273c3 & 1) == 1) {
                mo10273c3++;
            }
            int i3 = mo10273c3;
            if ((mo10273c4 & 1) == 1) {
                mo10273c4++;
            }
            m14175g = m14175g(this.f12591a, c2929q, c2929q11, c2929q10, c2929q13, i3, mo10273c4);
        } else {
            C2929q m14170a = m14170a(c2929q11, c2929q10, c2929q12, c2929q13, Math.min(i2, i));
            if (m14170a != null) {
                c2929q13 = m14170a;
            }
            int max = Math.max(m14176h(c2929q12, c2929q13).mo10273c(), m14176h(c2929q10, c2929q13).mo10273c()) + 1;
            if ((max & 1) == 1) {
                max++;
            }
            int i4 = max;
            m14175g = m14175g(this.f12591a, c2929q12, c2929q11, c2929q10, c2929q13, i4, i4);
            c2929q = c2929q12;
        }
        return new C2945g(m14175g, new C2929q[]{c2929q, c2929q11, c2929q10, c2929q13});
    }
}
