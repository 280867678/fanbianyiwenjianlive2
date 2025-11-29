package p063c.p120j.p197d.p204v.p206c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.C2971q;
import p063c.p120j.p197d.p201u.AbstractC2989i;
import p063c.p120j.p197d.p201u.C2982b;
import p063c.p120j.p197d.p201u.C2987g;
import p063c.p120j.p197d.p201u.p202m.C2993a;
import p063c.p120j.p197d.p201u.p202m.C2994b;

/* renamed from: c.j.d.v.c.a */
/* loaded from: classes.dex */
public final class C3011a {

    /* renamed from: a */
    private final C2982b f12625a;

    /* renamed from: b */
    private final C2994b f12626b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.d.v.c.a$b */
    /* loaded from: classes.dex */
    public static final class C3013b {

        /* renamed from: a */
        private final C2971q f12627a;

        /* renamed from: b */
        private final C2971q f12628b;

        /* renamed from: c */
        private final int f12629c;

        private C3013b(C2971q c2971q, C2971q c2971q2, int i) {
            this.f12627a = c2971q;
            this.f12628b = c2971q2;
            this.f12629c = i;
        }

        /* renamed from: a */
        C2971q m16550a() {
            return this.f12627a;
        }

        /* renamed from: b */
        C2971q m16549b() {
            return this.f12628b;
        }

        /* renamed from: c */
        int m16548c() {
            return this.f12629c;
        }

        public String toString() {
            return this.f12627a + "/" + this.f12628b + '/' + this.f12629c;
        }
    }

    /* renamed from: c.j.d.v.c.a$c */
    /* loaded from: classes.dex */
    private static final class C3014c implements Serializable, Comparator<C3013b> {
        private C3014c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C3013b c3013b, C3013b c3013b2) {
            return c3013b.m16548c() - c3013b2.m16548c();
        }
    }

    public C3011a(C2982b c2982b) {
        this.f12625a = c2982b;
        this.f12626b = new C2994b(c2982b);
    }

    /* renamed from: a */
    private C2971q m16558a(C2971q c2971q, C2971q c2971q2, C2971q c2971q3, C2971q c2971q4, int i) {
        float f = i;
        float m16555d = m16555d(c2971q, c2971q2) / f;
        float m16555d2 = m16555d(c2971q3, c2971q4);
        C2971q c2971q5 = new C2971q(c2971q4.m16742c() + (((c2971q4.m16742c() - c2971q3.m16742c()) / m16555d2) * m16555d), c2971q4.m16741d() + (m16555d * ((c2971q4.m16741d() - c2971q3.m16741d()) / m16555d2)));
        float m16555d3 = m16555d(c2971q, c2971q3) / f;
        float m16555d4 = m16555d(c2971q2, c2971q4);
        C2971q c2971q6 = new C2971q(c2971q4.m16742c() + (((c2971q4.m16742c() - c2971q2.m16742c()) / m16555d4) * m16555d3), c2971q4.m16741d() + (m16555d3 * ((c2971q4.m16741d() - c2971q2.m16741d()) / m16555d4)));
        if (m16553f(c2971q5)) {
            return (m16553f(c2971q6) && Math.abs(m16551h(c2971q3, c2971q5).m16548c() - m16551h(c2971q2, c2971q5).m16548c()) > Math.abs(m16551h(c2971q3, c2971q6).m16548c() - m16551h(c2971q2, c2971q6).m16548c())) ? c2971q6 : c2971q5;
        } else if (!m16553f(c2971q6)) {
            return null;
        } else {
            return c2971q6;
        }
    }

    /* renamed from: b */
    private C2971q m16557b(C2971q c2971q, C2971q c2971q2, C2971q c2971q3, C2971q c2971q4, int i, int i2) {
        float m16555d = m16555d(c2971q, c2971q2) / i;
        float m16555d2 = m16555d(c2971q3, c2971q4);
        C2971q c2971q5 = new C2971q(c2971q4.m16742c() + (((c2971q4.m16742c() - c2971q3.m16742c()) / m16555d2) * m16555d), c2971q4.m16741d() + (m16555d * ((c2971q4.m16741d() - c2971q3.m16741d()) / m16555d2)));
        float m16555d3 = m16555d(c2971q, c2971q3) / i2;
        float m16555d4 = m16555d(c2971q2, c2971q4);
        C2971q c2971q6 = new C2971q(c2971q4.m16742c() + (((c2971q4.m16742c() - c2971q2.m16742c()) / m16555d4) * m16555d3), c2971q4.m16741d() + (m16555d3 * ((c2971q4.m16741d() - c2971q2.m16741d()) / m16555d4)));
        if (m16553f(c2971q5)) {
            return (m16553f(c2971q6) && Math.abs(i - m16551h(c2971q3, c2971q5).m16548c()) + Math.abs(i2 - m16551h(c2971q2, c2971q5).m16548c()) > Math.abs(i - m16551h(c2971q3, c2971q6).m16548c()) + Math.abs(i2 - m16551h(c2971q2, c2971q6).m16548c())) ? c2971q6 : c2971q5;
        } else if (!m16553f(c2971q6)) {
            return null;
        } else {
            return c2971q6;
        }
    }

    /* renamed from: d */
    private static int m16555d(C2971q c2971q, C2971q c2971q2) {
        return C2993a.m16629c(C2971q.m16743b(c2971q, c2971q2));
    }

    /* renamed from: e */
    private static void m16554e(Map<C2971q, Integer> map, C2971q c2971q) {
        Integer num = map.get(c2971q);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        map.put(c2971q, Integer.valueOf(i));
    }

    /* renamed from: f */
    private boolean m16553f(C2971q c2971q) {
        return c2971q.m16742c() >= 0.0f && c2971q.m16742c() < ((float) this.f12625a.m16676j()) && c2971q.m16741d() > 0.0f && c2971q.m16741d() < ((float) this.f12625a.m16679g());
    }

    /* renamed from: g */
    private static C2982b m16552g(C2982b c2982b, C2971q c2971q, C2971q c2971q2, C2971q c2971q3, C2971q c2971q4, int i, int i2) {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return AbstractC2989i.m16647b().mo16646c(c2982b, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, c2971q.m16742c(), c2971q.m16741d(), c2971q4.m16742c(), c2971q4.m16741d(), c2971q3.m16742c(), c2971q3.m16741d(), c2971q2.m16742c(), c2971q2.m16741d());
    }

    /* renamed from: h */
    private C3013b m16551h(C2971q c2971q, C2971q c2971q2) {
        int m16742c = (int) c2971q.m16742c();
        int m16741d = (int) c2971q.m16741d();
        int m16742c2 = (int) c2971q2.m16742c();
        int m16741d2 = (int) c2971q2.m16741d();
        int i = 0;
        int i2 = 1;
        boolean z = Math.abs(m16741d2 - m16741d) > Math.abs(m16742c2 - m16742c);
        if (z) {
            m16741d = m16742c;
            m16742c = m16741d;
            m16741d2 = m16742c2;
            m16742c2 = m16741d2;
        }
        int abs = Math.abs(m16742c2 - m16742c);
        int abs2 = Math.abs(m16741d2 - m16741d);
        int i3 = (-abs) / 2;
        int i4 = m16741d < m16741d2 ? 1 : -1;
        if (m16742c >= m16742c2) {
            i2 = -1;
        }
        boolean m16682d = this.f12625a.m16682d(z ? m16741d : m16742c, z ? m16742c : m16741d);
        while (m16742c != m16742c2) {
            boolean m16682d2 = this.f12625a.m16682d(z ? m16741d : m16742c, z ? m16742c : m16741d);
            if (m16682d2 != m16682d) {
                i++;
                m16682d = m16682d2;
            }
            i3 += abs2;
            if (i3 > 0) {
                if (m16741d == m16741d2) {
                    break;
                }
                m16741d += i4;
                i3 -= abs;
            }
            m16742c += i2;
        }
        return new C3013b(c2971q, c2971q2, i);
    }

    /* renamed from: c */
    public C2987g m16556c() {
        C2971q c2971q;
        C2982b m16552g;
        C2971q[] m16625c = this.f12626b.m16625c();
        C2971q c2971q2 = m16625c[0];
        C2971q c2971q3 = m16625c[1];
        C2971q c2971q4 = m16625c[2];
        C2971q c2971q5 = m16625c[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(m16551h(c2971q2, c2971q3));
        arrayList.add(m16551h(c2971q2, c2971q4));
        arrayList.add(m16551h(c2971q3, c2971q5));
        arrayList.add(m16551h(c2971q4, c2971q5));
        C2971q c2971q6 = null;
        Collections.sort(arrayList, new C3014c());
        C3013b c3013b = (C3013b) arrayList.get(0);
        C3013b c3013b2 = (C3013b) arrayList.get(1);
        HashMap hashMap = new HashMap();
        m16554e(hashMap, c3013b.m16550a());
        m16554e(hashMap, c3013b.m16549b());
        m16554e(hashMap, c3013b2.m16550a());
        m16554e(hashMap, c3013b2.m16549b());
        C2971q c2971q7 = null;
        C2971q c2971q8 = null;
        for (Map.Entry entry : hashMap.entrySet()) {
            C2971q c2971q9 = (C2971q) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                c2971q7 = c2971q9;
            } else if (c2971q6 == null) {
                c2971q6 = c2971q9;
            } else {
                c2971q8 = c2971q9;
            }
        }
        if (c2971q6 == null || c2971q7 == null || c2971q8 == null) {
            throw C2964j.m16756a();
        }
        C2971q[] c2971qArr = {c2971q6, c2971q7, c2971q8};
        C2971q.m16740e(c2971qArr);
        C2971q c2971q10 = c2971qArr[0];
        C2971q c2971q11 = c2971qArr[1];
        C2971q c2971q12 = c2971qArr[2];
        C2971q c2971q13 = !hashMap.containsKey(c2971q2) ? c2971q2 : !hashMap.containsKey(c2971q3) ? c2971q3 : !hashMap.containsKey(c2971q4) ? c2971q4 : c2971q5;
        int m16548c = m16551h(c2971q12, c2971q13).m16548c();
        int m16548c2 = m16551h(c2971q10, c2971q13).m16548c();
        if ((m16548c & 1) == 1) {
            m16548c++;
        }
        int i = m16548c + 2;
        if ((m16548c2 & 1) == 1) {
            m16548c2++;
        }
        int i2 = m16548c2 + 2;
        if (i * 4 >= i2 * 7 || i2 * 4 >= i * 7) {
            c2971q = c2971q12;
            C2971q m16557b = m16557b(c2971q11, c2971q10, c2971q12, c2971q13, i, i2);
            if (m16557b != null) {
                c2971q13 = m16557b;
            }
            int m16548c3 = m16551h(c2971q, c2971q13).m16548c();
            int m16548c4 = m16551h(c2971q10, c2971q13).m16548c();
            if ((m16548c3 & 1) == 1) {
                m16548c3++;
            }
            int i3 = m16548c3;
            if ((m16548c4 & 1) == 1) {
                m16548c4++;
            }
            m16552g = m16552g(this.f12625a, c2971q, c2971q11, c2971q10, c2971q13, i3, m16548c4);
        } else {
            C2971q m16558a = m16558a(c2971q11, c2971q10, c2971q12, c2971q13, Math.min(i2, i));
            if (m16558a != null) {
                c2971q13 = m16558a;
            }
            int max = Math.max(m16551h(c2971q12, c2971q13).m16548c(), m16551h(c2971q10, c2971q13).m16548c()) + 1;
            if ((max & 1) == 1) {
                max++;
            }
            int i4 = max;
            m16552g = m16552g(this.f12625a, c2971q12, c2971q11, c2971q10, c2971q13, i4, i4);
            c2971q = c2971q12;
        }
        return new C2987g(m16552g, new C2971q[]{c2971q, c2971q11, c2971q10, c2971q13});
    }
}
