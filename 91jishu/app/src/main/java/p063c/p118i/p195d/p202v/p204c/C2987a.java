package p063c.p118i.p195d.p202v.p204c;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import p063c.p118i.p195d.C2940j;
import p063c.p118i.p195d.C2947q;
import p063c.p118i.p195d.p199u.AbstractC2965i;
import p063c.p118i.p195d.p199u.C2958b;
import p063c.p118i.p195d.p199u.C2963g;
import p063c.p118i.p195d.p199u.p200m.C2969a;
import p063c.p118i.p195d.p199u.p200m.C2970b;

/* renamed from: c.i.d.v.c.a */
/* loaded from: classes.dex */
public final class C2987a {

    /* renamed from: a */
    private final C2958b f12597a;

    /* renamed from: b */
    private final C2970b f12598b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.d.v.c.a$b */
    /* loaded from: classes.dex */
    public static final class C2989b {

        /* renamed from: a */
        private final C2947q f12599a;

        /* renamed from: b */
        private final C2947q f12600b;

        /* renamed from: c */
        private final int f12601c;

        private C2989b(C2947q c2947q, C2947q c2947q2, int i) {
            this.f12599a = c2947q;
            this.f12600b = c2947q2;
            this.f12601c = i;
        }

        /* renamed from: a */
        C2947q m15543a() {
            return this.f12599a;
        }

        /* renamed from: b */
        C2947q m15542b() {
            return this.f12600b;
        }

        /* renamed from: c */
        int m15541c() {
            return this.f12601c;
        }

        public String toString() {
            return this.f12599a + "/" + this.f12600b + '/' + this.f12601c;
        }
    }

    /* renamed from: c.i.d.v.c.a$c */
    /* loaded from: classes.dex */
    private static final class C2990c implements Serializable, Comparator<C2989b> {
        private C2990c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(C2989b c2989b, C2989b c2989b2) {
            return c2989b.m15541c() - c2989b2.m15541c();
        }
    }

    public C2987a(C2958b c2958b) {
        this.f12597a = c2958b;
        this.f12598b = new C2970b(c2958b);
    }

    /* renamed from: a */
    private C2947q m15551a(C2947q c2947q, C2947q c2947q2, C2947q c2947q3, C2947q c2947q4, int i) {
        float f = i;
        float m15548d = m15548d(c2947q, c2947q2) / f;
        float m15548d2 = m15548d(c2947q3, c2947q4);
        C2947q c2947q5 = new C2947q(c2947q4.m15735c() + (((c2947q4.m15735c() - c2947q3.m15735c()) / m15548d2) * m15548d), c2947q4.m15734d() + (m15548d * ((c2947q4.m15734d() - c2947q3.m15734d()) / m15548d2)));
        float m15548d3 = m15548d(c2947q, c2947q3) / f;
        float m15548d4 = m15548d(c2947q2, c2947q4);
        C2947q c2947q6 = new C2947q(c2947q4.m15735c() + (((c2947q4.m15735c() - c2947q2.m15735c()) / m15548d4) * m15548d3), c2947q4.m15734d() + (m15548d3 * ((c2947q4.m15734d() - c2947q2.m15734d()) / m15548d4)));
        if (m15546f(c2947q5)) {
            return (m15546f(c2947q6) && Math.abs(m15544h(c2947q3, c2947q5).m15541c() - m15544h(c2947q2, c2947q5).m15541c()) > Math.abs(m15544h(c2947q3, c2947q6).m15541c() - m15544h(c2947q2, c2947q6).m15541c())) ? c2947q6 : c2947q5;
        } else if (!m15546f(c2947q6)) {
            return null;
        } else {
            return c2947q6;
        }
    }

    /* renamed from: b */
    private C2947q m15550b(C2947q c2947q, C2947q c2947q2, C2947q c2947q3, C2947q c2947q4, int i, int i2) {
        float m15548d = m15548d(c2947q, c2947q2) / i;
        float m15548d2 = m15548d(c2947q3, c2947q4);
        C2947q c2947q5 = new C2947q(c2947q4.m15735c() + (((c2947q4.m15735c() - c2947q3.m15735c()) / m15548d2) * m15548d), c2947q4.m15734d() + (m15548d * ((c2947q4.m15734d() - c2947q3.m15734d()) / m15548d2)));
        float m15548d3 = m15548d(c2947q, c2947q3) / i2;
        float m15548d4 = m15548d(c2947q2, c2947q4);
        C2947q c2947q6 = new C2947q(c2947q4.m15735c() + (((c2947q4.m15735c() - c2947q2.m15735c()) / m15548d4) * m15548d3), c2947q4.m15734d() + (m15548d3 * ((c2947q4.m15734d() - c2947q2.m15734d()) / m15548d4)));
        if (m15546f(c2947q5)) {
            return (m15546f(c2947q6) && Math.abs(i - m15544h(c2947q3, c2947q5).m15541c()) + Math.abs(i2 - m15544h(c2947q2, c2947q5).m15541c()) > Math.abs(i - m15544h(c2947q3, c2947q6).m15541c()) + Math.abs(i2 - m15544h(c2947q2, c2947q6).m15541c())) ? c2947q6 : c2947q5;
        } else if (!m15546f(c2947q6)) {
            return null;
        } else {
            return c2947q6;
        }
    }

    /* renamed from: d */
    private static int m15548d(C2947q c2947q, C2947q c2947q2) {
        return C2969a.m15622c(C2947q.m15736b(c2947q, c2947q2));
    }

    /* renamed from: e */
    private static void m15547e(Map<C2947q, Integer> map, C2947q c2947q) {
        Integer num = map.get(c2947q);
        int i = 1;
        if (num != null) {
            i = 1 + num.intValue();
        }
        map.put(c2947q, Integer.valueOf(i));
    }

    /* renamed from: f */
    private boolean m15546f(C2947q c2947q) {
        return c2947q.m15735c() >= 0.0f && c2947q.m15735c() < ((float) this.f12597a.m15669j()) && c2947q.m15734d() > 0.0f && c2947q.m15734d() < ((float) this.f12597a.m15672g());
    }

    /* renamed from: g */
    private static C2958b m15545g(C2958b c2958b, C2947q c2947q, C2947q c2947q2, C2947q c2947q3, C2947q c2947q4, int i, int i2) {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return AbstractC2965i.m15640b().mo15639c(c2958b, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, c2947q.m15735c(), c2947q.m15734d(), c2947q4.m15735c(), c2947q4.m15734d(), c2947q3.m15735c(), c2947q3.m15734d(), c2947q2.m15735c(), c2947q2.m15734d());
    }

    /* renamed from: h */
    private C2989b m15544h(C2947q c2947q, C2947q c2947q2) {
        int m15735c = (int) c2947q.m15735c();
        int m15734d = (int) c2947q.m15734d();
        int m15735c2 = (int) c2947q2.m15735c();
        int m15734d2 = (int) c2947q2.m15734d();
        int i = 0;
        int i2 = 1;
        boolean z = Math.abs(m15734d2 - m15734d) > Math.abs(m15735c2 - m15735c);
        if (z) {
            m15734d = m15735c;
            m15735c = m15734d;
            m15734d2 = m15735c2;
            m15735c2 = m15734d2;
        }
        int abs = Math.abs(m15735c2 - m15735c);
        int abs2 = Math.abs(m15734d2 - m15734d);
        int i3 = (-abs) / 2;
        int i4 = m15734d < m15734d2 ? 1 : -1;
        if (m15735c >= m15735c2) {
            i2 = -1;
        }
        boolean m15675d = this.f12597a.m15675d(z ? m15734d : m15735c, z ? m15735c : m15734d);
        while (m15735c != m15735c2) {
            boolean m15675d2 = this.f12597a.m15675d(z ? m15734d : m15735c, z ? m15735c : m15734d);
            if (m15675d2 != m15675d) {
                i++;
                m15675d = m15675d2;
            }
            i3 += abs2;
            if (i3 > 0) {
                if (m15734d == m15734d2) {
                    break;
                }
                m15734d += i4;
                i3 -= abs;
            }
            m15735c += i2;
        }
        return new C2989b(c2947q, c2947q2, i);
    }

    /* renamed from: c */
    public C2963g m15549c() {
        C2947q c2947q;
        C2958b m15545g;
        C2947q[] m15618c = this.f12598b.m15618c();
        C2947q c2947q2 = m15618c[0];
        C2947q c2947q3 = m15618c[1];
        C2947q c2947q4 = m15618c[2];
        C2947q c2947q5 = m15618c[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(m15544h(c2947q2, c2947q3));
        arrayList.add(m15544h(c2947q2, c2947q4));
        arrayList.add(m15544h(c2947q3, c2947q5));
        arrayList.add(m15544h(c2947q4, c2947q5));
        C2947q c2947q6 = null;
        Collections.sort(arrayList, new C2990c());
        C2989b c2989b = (C2989b) arrayList.get(0);
        C2989b c2989b2 = (C2989b) arrayList.get(1);
        HashMap hashMap = new HashMap();
        m15547e(hashMap, c2989b.m15543a());
        m15547e(hashMap, c2989b.m15542b());
        m15547e(hashMap, c2989b2.m15543a());
        m15547e(hashMap, c2989b2.m15542b());
        C2947q c2947q7 = null;
        C2947q c2947q8 = null;
        for (Map.Entry entry : hashMap.entrySet()) {
            C2947q c2947q9 = (C2947q) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                c2947q7 = c2947q9;
            } else if (c2947q6 == null) {
                c2947q6 = c2947q9;
            } else {
                c2947q8 = c2947q9;
            }
        }
        if (c2947q6 == null || c2947q7 == null || c2947q8 == null) {
            throw C2940j.m15749a();
        }
        C2947q[] c2947qArr = {c2947q6, c2947q7, c2947q8};
        C2947q.m15733e(c2947qArr);
        C2947q c2947q10 = c2947qArr[0];
        C2947q c2947q11 = c2947qArr[1];
        C2947q c2947q12 = c2947qArr[2];
        C2947q c2947q13 = !hashMap.containsKey(c2947q2) ? c2947q2 : !hashMap.containsKey(c2947q3) ? c2947q3 : !hashMap.containsKey(c2947q4) ? c2947q4 : c2947q5;
        int m15541c = m15544h(c2947q12, c2947q13).m15541c();
        int m15541c2 = m15544h(c2947q10, c2947q13).m15541c();
        if ((m15541c & 1) == 1) {
            m15541c++;
        }
        int i = m15541c + 2;
        if ((m15541c2 & 1) == 1) {
            m15541c2++;
        }
        int i2 = m15541c2 + 2;
        if (i * 4 >= i2 * 7 || i2 * 4 >= i * 7) {
            c2947q = c2947q12;
            C2947q m15550b = m15550b(c2947q11, c2947q10, c2947q12, c2947q13, i, i2);
            if (m15550b != null) {
                c2947q13 = m15550b;
            }
            int m15541c3 = m15544h(c2947q, c2947q13).m15541c();
            int m15541c4 = m15544h(c2947q10, c2947q13).m15541c();
            if ((m15541c3 & 1) == 1) {
                m15541c3++;
            }
            int i3 = m15541c3;
            if ((m15541c4 & 1) == 1) {
                m15541c4++;
            }
            m15545g = m15545g(this.f12597a, c2947q, c2947q11, c2947q10, c2947q13, i3, m15541c4);
        } else {
            C2947q m15551a = m15551a(c2947q11, c2947q10, c2947q12, c2947q13, Math.min(i2, i));
            if (m15551a != null) {
                c2947q13 = m15551a;
            }
            int max = Math.max(m15544h(c2947q12, c2947q13).m15541c(), m15544h(c2947q10, c2947q13).m15541c()) + 1;
            if ((max & 1) == 1) {
                max++;
            }
            int i4 = max;
            m15545g = m15545g(this.f12597a, c2947q12, c2947q11, c2947q10, c2947q13, i4, i4);
            c2947q = c2947q12;
        }
        return new C2963g(m15545g, new C2947q[]{c2947q, c2947q11, c2947q10, c2947q13});
    }
}
