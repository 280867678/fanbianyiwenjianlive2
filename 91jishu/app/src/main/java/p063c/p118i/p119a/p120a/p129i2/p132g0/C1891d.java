package p063c.p118i.p119a.p120a.p129i2.p132g0;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p129i2.C1903i;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;

/* renamed from: c.i.a.a.i2.g0.d */
/* loaded from: classes.dex */
final class C1891d extends AbstractC1892e {

    /* renamed from: b */
    private long f8110b = -9223372036854775807L;

    /* renamed from: c */
    private long[] f8111c = new long[0];

    /* renamed from: d */
    private long[] f8112d = new long[0];

    public C1891d() {
        super(new C1903i());
    }

    /* renamed from: g */
    private static Boolean m19477g(C2437b0 c2437b0) {
        boolean z = true;
        if (c2437b0.m17621D() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: h */
    private static Object m19476h(C2437b0 c2437b0, int i) {
        if (i != 0) {
            if (i == 1) {
                return m19477g(c2437b0);
            }
            if (i == 2) {
                return m19470n(c2437b0);
            }
            if (i == 3) {
                return m19472l(c2437b0);
            }
            if (i == 8) {
                return m19473k(c2437b0);
            }
            if (i == 10) {
                return m19471m(c2437b0);
            }
            if (i == 11) {
                return m19475i(c2437b0);
            }
            return null;
        }
        return m19474j(c2437b0);
    }

    /* renamed from: i */
    private static Date m19475i(C2437b0 c2437b0) {
        Date date = new Date((long) m19474j(c2437b0).doubleValue());
        c2437b0.m17608Q(2);
        return date;
    }

    /* renamed from: j */
    private static Double m19474j(C2437b0 c2437b0) {
        return Double.valueOf(Double.longBitsToDouble(c2437b0.m17585w()));
    }

    /* renamed from: k */
    private static HashMap<String, Object> m19473k(C2437b0 c2437b0) {
        int m17617H = c2437b0.m17617H();
        HashMap<String, Object> hashMap = new HashMap<>(m17617H);
        for (int i = 0; i < m17617H; i++) {
            String m19470n = m19470n(c2437b0);
            Object m19476h = m19476h(c2437b0, m19469o(c2437b0));
            if (m19476h != null) {
                hashMap.put(m19470n, m19476h);
            }
        }
        return hashMap;
    }

    /* renamed from: l */
    private static HashMap<String, Object> m19472l(C2437b0 c2437b0) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String m19470n = m19470n(c2437b0);
            int m19469o = m19469o(c2437b0);
            if (m19469o == 9) {
                return hashMap;
            }
            Object m19476h = m19476h(c2437b0, m19469o);
            if (m19476h != null) {
                hashMap.put(m19470n, m19476h);
            }
        }
    }

    /* renamed from: m */
    private static ArrayList<Object> m19471m(C2437b0 c2437b0) {
        int m17617H = c2437b0.m17617H();
        ArrayList<Object> arrayList = new ArrayList<>(m17617H);
        for (int i = 0; i < m17617H; i++) {
            Object m19476h = m19476h(c2437b0, m19469o(c2437b0));
            if (m19476h != null) {
                arrayList.add(m19476h);
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    private static String m19470n(C2437b0 c2437b0) {
        int m17615J = c2437b0.m17615J();
        int m17603e = c2437b0.m17603e();
        c2437b0.m17608Q(m17615J);
        return new String(c2437b0.m17604d(), m17603e, m17615J);
    }

    /* renamed from: o */
    private static int m19469o(C2437b0 c2437b0) {
        return c2437b0.m17621D();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1892e
    /* renamed from: b */
    protected boolean mo19467b(C2437b0 c2437b0) {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1892e
    /* renamed from: c */
    protected boolean mo19466c(C2437b0 c2437b0, long j) {
        if (m19469o(c2437b0) == 2 && "onMetaData".equals(m19470n(c2437b0)) && m19469o(c2437b0) == 8) {
            HashMap<String, Object> m19473k = m19473k(c2437b0);
            Object obj = m19473k.get("duration");
            if (obj instanceof Double) {
                double doubleValue = ((Double) obj).doubleValue();
                if (doubleValue > 0.0d) {
                    this.f8110b = (long) (doubleValue * 1000000.0d);
                }
            }
            Object obj2 = m19473k.get("keyframes");
            if (obj2 instanceof Map) {
                Map map = (Map) obj2;
                Object obj3 = map.get("filepositions");
                Object obj4 = map.get("times");
                if ((obj3 instanceof List) && (obj4 instanceof List)) {
                    List list = (List) obj3;
                    List list2 = (List) obj4;
                    int size = list2.size();
                    this.f8111c = new long[size];
                    this.f8112d = new long[size];
                    for (int i = 0; i < size; i++) {
                        Object obj5 = list.get(i);
                        Object obj6 = list2.get(i);
                        if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                            this.f8111c = new long[0];
                            this.f8112d = new long[0];
                            break;
                        }
                        this.f8111c[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.f8112d[i] = ((Double) obj5).longValue();
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: d */
    public long m19480d() {
        return this.f8110b;
    }

    /* renamed from: e */
    public long[] m19479e() {
        return this.f8112d;
    }

    /* renamed from: f */
    public long[] m19478f() {
        return this.f8111c;
    }
}
