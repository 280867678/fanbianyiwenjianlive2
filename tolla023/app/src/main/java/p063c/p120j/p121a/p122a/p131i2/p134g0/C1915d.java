package p063c.p120j.p121a.p122a.p131i2.p134g0;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p120j.p121a.p122a.p131i2.C1927i;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.i2.g0.d */
/* loaded from: classes.dex */
final class C1915d extends AbstractC1916e {

    /* renamed from: b */
    private long f8138b = -9223372036854775807L;

    /* renamed from: c */
    private long[] f8139c = new long[0];

    /* renamed from: d */
    private long[] f8140d = new long[0];

    public C1915d() {
        super(new C1927i());
    }

    /* renamed from: g */
    private static Boolean m20484g(C2461b0 c2461b0) {
        boolean z = true;
        if (c2461b0.m18628D() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: h */
    private static Object m20483h(C2461b0 c2461b0, int i) {
        if (i != 0) {
            if (i == 1) {
                return m20484g(c2461b0);
            }
            if (i == 2) {
                return m20477n(c2461b0);
            }
            if (i == 3) {
                return m20479l(c2461b0);
            }
            if (i == 8) {
                return m20480k(c2461b0);
            }
            if (i == 10) {
                return m20478m(c2461b0);
            }
            if (i == 11) {
                return m20482i(c2461b0);
            }
            return null;
        }
        return m20481j(c2461b0);
    }

    /* renamed from: i */
    private static Date m20482i(C2461b0 c2461b0) {
        Date date = new Date((long) m20481j(c2461b0).doubleValue());
        c2461b0.m18615Q(2);
        return date;
    }

    /* renamed from: j */
    private static Double m20481j(C2461b0 c2461b0) {
        return Double.valueOf(Double.longBitsToDouble(c2461b0.m18592w()));
    }

    /* renamed from: k */
    private static HashMap<String, Object> m20480k(C2461b0 c2461b0) {
        int m18624H = c2461b0.m18624H();
        HashMap<String, Object> hashMap = new HashMap<>(m18624H);
        for (int i = 0; i < m18624H; i++) {
            String m20477n = m20477n(c2461b0);
            Object m20483h = m20483h(c2461b0, m20476o(c2461b0));
            if (m20483h != null) {
                hashMap.put(m20477n, m20483h);
            }
        }
        return hashMap;
    }

    /* renamed from: l */
    private static HashMap<String, Object> m20479l(C2461b0 c2461b0) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String m20477n = m20477n(c2461b0);
            int m20476o = m20476o(c2461b0);
            if (m20476o == 9) {
                return hashMap;
            }
            Object m20483h = m20483h(c2461b0, m20476o);
            if (m20483h != null) {
                hashMap.put(m20477n, m20483h);
            }
        }
    }

    /* renamed from: m */
    private static ArrayList<Object> m20478m(C2461b0 c2461b0) {
        int m18624H = c2461b0.m18624H();
        ArrayList<Object> arrayList = new ArrayList<>(m18624H);
        for (int i = 0; i < m18624H; i++) {
            Object m20483h = m20483h(c2461b0, m20476o(c2461b0));
            if (m20483h != null) {
                arrayList.add(m20483h);
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    private static String m20477n(C2461b0 c2461b0) {
        int m18622J = c2461b0.m18622J();
        int m18610e = c2461b0.m18610e();
        c2461b0.m18615Q(m18622J);
        return new String(c2461b0.m18611d(), m18610e, m18622J);
    }

    /* renamed from: o */
    private static int m20476o(C2461b0 c2461b0) {
        return c2461b0.m18628D();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p134g0.AbstractC1916e
    /* renamed from: b */
    protected boolean mo20474b(C2461b0 c2461b0) {
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p134g0.AbstractC1916e
    /* renamed from: c */
    protected boolean mo20473c(C2461b0 c2461b0, long j) {
        if (m20476o(c2461b0) == 2 && "onMetaData".equals(m20477n(c2461b0)) && m20476o(c2461b0) == 8) {
            HashMap<String, Object> m20480k = m20480k(c2461b0);
            Object obj = m20480k.get("duration");
            if (obj instanceof Double) {
                double doubleValue = ((Double) obj).doubleValue();
                if (doubleValue > 0.0d) {
                    this.f8138b = (long) (doubleValue * 1000000.0d);
                }
            }
            Object obj2 = m20480k.get("keyframes");
            if (obj2 instanceof Map) {
                Map map = (Map) obj2;
                Object obj3 = map.get("filepositions");
                Object obj4 = map.get("times");
                if ((obj3 instanceof List) && (obj4 instanceof List)) {
                    List list = (List) obj3;
                    List list2 = (List) obj4;
                    int size = list2.size();
                    this.f8139c = new long[size];
                    this.f8140d = new long[size];
                    for (int i = 0; i < size; i++) {
                        Object obj5 = list.get(i);
                        Object obj6 = list2.get(i);
                        if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                            this.f8139c = new long[0];
                            this.f8140d = new long[0];
                            break;
                        }
                        this.f8139c[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.f8140d[i] = ((Double) obj5).longValue();
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: d */
    public long m20487d() {
        return this.f8138b;
    }

    /* renamed from: e */
    public long[] m20486e() {
        return this.f8140d;
    }

    /* renamed from: f */
    public long[] m20485f() {
        return this.f8139c;
    }
}
