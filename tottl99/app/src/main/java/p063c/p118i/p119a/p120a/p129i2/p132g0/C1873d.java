package p063c.p118i.p119a.p120a.p129i2.p132g0;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p063c.p118i.p119a.p120a.p129i2.C1885i;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;

/* renamed from: c.i.a.a.i2.g0.d */
/* loaded from: classes.dex */
final class C1873d extends AbstractC1874e {

    /* renamed from: b */
    private long f8104b = -9223372036854775807L;

    /* renamed from: c */
    private long[] f8105c = new long[0];

    /* renamed from: d */
    private long[] f8106d = new long[0];

    public C1873d() {
        super(new C1885i());
    }

    /* renamed from: g */
    private static Boolean m8990g(C2419b0 c2419b0) {
        boolean z = true;
        if (c2419b0.mo8853D() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: h */
    private static Object m8991h(C2419b0 c2419b0, int i) {
        if (i != 0) {
            if (i == 1) {
                return m8990g(c2419b0);
            }
            if (i == 2) {
                return m8997n(c2419b0);
            }
            if (i == 3) {
                return m8995l(c2419b0);
            }
            if (i == 8) {
                return m8994k(c2419b0);
            }
            if (i == 10) {
                return m8996m(c2419b0);
            }
            if (i == 11) {
                return m8992i(c2419b0);
            }
            return null;
        }
        return m8993j(c2419b0);
    }

    /* renamed from: i */
    private static Date m8992i(C2419b0 c2419b0) {
        Date date = new Date((long) m8993j(c2419b0).doubleValue());
        c2419b0.mo8866Q(2);
        return date;
    }

    /* renamed from: j */
    private static Double m8993j(C2419b0 c2419b0) {
        return Double.valueOf(Double.longBitsToDouble(c2419b0.mo8889w()));
    }

    /* renamed from: k */
    private static HashMap<String, Object> m8994k(C2419b0 c2419b0) {
        int mo8857H = c2419b0.mo8857H();
        HashMap<String, Object> hashMap = new HashMap<>(mo8857H);
        for (int i = 0; i < mo8857H; i++) {
            String m8997n = m8997n(c2419b0);
            Object m8991h = m8991h(c2419b0, m8998o(c2419b0));
            if (m8991h != null) {
                hashMap.put(m8997n, m8991h);
            }
        }
        return hashMap;
    }

    /* renamed from: l */
    private static HashMap<String, Object> m8995l(C2419b0 c2419b0) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String m8997n = m8997n(c2419b0);
            int m8998o = m8998o(c2419b0);
            if (m8998o == 9) {
                return hashMap;
            }
            Object m8991h = m8991h(c2419b0, m8998o);
            if (m8991h != null) {
                hashMap.put(m8997n, m8991h);
            }
        }
    }

    /* renamed from: m */
    private static ArrayList<Object> m8996m(C2419b0 c2419b0) {
        int mo8857H = c2419b0.mo8857H();
        ArrayList<Object> arrayList = new ArrayList<>(mo8857H);
        for (int i = 0; i < mo8857H; i++) {
            Object m8991h = m8991h(c2419b0, m8998o(c2419b0));
            if (m8991h != null) {
                arrayList.add(m8991h);
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    private static String m8997n(C2419b0 c2419b0) {
        int mo8859J = c2419b0.mo8859J();
        int mo8871e = c2419b0.mo8871e();
        c2419b0.mo8866Q(mo8859J);
        return new String(c2419b0.mo8870d(), mo8871e, mo8859J);
    }

    /* renamed from: o */
    private static int m8998o(C2419b0 c2419b0) {
        return c2419b0.mo8853D();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1874e
    /* renamed from: b */
    protected boolean mo7656b(C2419b0 c2419b0) {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p132g0.AbstractC1874e
    /* renamed from: c */
    protected boolean mo7657c(C2419b0 c2419b0, long j) {
        if (m8998o(c2419b0) == 2 && "onMetaData".equals(m8997n(c2419b0)) && m8998o(c2419b0) == 8) {
            HashMap<String, Object> m8994k = m8994k(c2419b0);
            Object obj = m8994k.get("duration");
            if (obj instanceof Double) {
                double doubleValue = ((Double) obj).doubleValue();
                if (doubleValue > 0.0d) {
                    this.f8104b = (long) (doubleValue * 1000000.0d);
                }
            }
            Object obj2 = m8994k.get("keyframes");
            if (obj2 instanceof Map) {
                Map map = (Map) obj2;
                Object obj3 = map.get("filepositions");
                Object obj4 = map.get("times");
                if ((obj3 instanceof List) && (obj4 instanceof List)) {
                    List list = (List) obj3;
                    List list2 = (List) obj4;
                    int size = list2.size();
                    this.f8105c = new long[size];
                    this.f8106d = new long[size];
                    for (int i = 0; i < size; i++) {
                        Object obj5 = list.get(i);
                        Object obj6 = list2.get(i);
                        if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                            this.f8105c = new long[0];
                            this.f8106d = new long[0];
                            break;
                        }
                        this.f8105c[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                        this.f8106d[i] = ((Double) obj5).longValue();
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: d */
    public long mo7658d() {
        return this.f8104b;
    }

    /* renamed from: e */
    public long[] mo7659e() {
        return this.f8106d;
    }

    /* renamed from: f */
    public long[] mo7660f() {
        return this.f8105c;
    }
}
