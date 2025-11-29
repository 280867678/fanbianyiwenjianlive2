package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6463av;
import com.umeng.analytics.pro.AbstractC6475bc;
import com.umeng.analytics.pro.AbstractC6501bu;
import com.umeng.analytics.pro.AbstractC6511cc;
import com.umeng.analytics.pro.AbstractC6512cd;
import com.umeng.analytics.pro.AbstractC6513ce;
import com.umeng.analytics.pro.AbstractC6514cf;
import com.umeng.analytics.pro.C6474bb;
import com.umeng.analytics.pro.C6485bh;
import com.umeng.analytics.pro.C6486bi;
import com.umeng.analytics.pro.C6487bj;
import com.umeng.analytics.pro.C6488bk;
import com.umeng.analytics.pro.C6490bm;
import com.umeng.analytics.pro.C6493bo;
import com.umeng.analytics.pro.C6496bp;
import com.umeng.analytics.pro.C6497bq;
import com.umeng.analytics.pro.C6498br;
import com.umeng.analytics.pro.C6502bv;
import com.umeng.analytics.pro.C6504bx;
import com.umeng.analytics.pro.C6506bz;
import com.umeng.analytics.pro.C6508ca;
import com.umeng.analytics.pro.C6510cb;
import com.umeng.analytics.pro.C6515cg;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.statistics.proto.c */
/* loaded from: classes.dex */
public class C6751c implements AbstractC6463av<C6751c, EnumC6757e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC6757e, C6485bh> f25274d;

    /* renamed from: e */
    private static final long f25275e = -5764118265293965743L;

    /* renamed from: f */
    private static final C6506bz f25276f = new C6506bz("IdTracking");

    /* renamed from: g */
    private static final C6496bp f25277g = new C6496bp("snapshots", C6510cb.f24267k, 1);

    /* renamed from: h */
    private static final C6496bp f25278h = new C6496bp("journals", C6510cb.f24269m, 2);

    /* renamed from: i */
    private static final C6496bp f25279i = new C6496bp("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6511cc>, AbstractC6512cd> f25280j;

    /* renamed from: a */
    public Map<String, C6744b> f25281a;

    /* renamed from: b */
    public List<C6737a> f25282b;

    /* renamed from: c */
    public String f25283c;

    /* renamed from: k */
    private EnumC6757e[] f25284k;

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$a */
    /* loaded from: classes.dex */
    public static class C6753a extends AbstractC6513ce<C6751c> {
        private C6753a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6751c c6751c) {
            abstractC6501bu.mo23706j();
            while (true) {
                C6496bp mo23708l = abstractC6501bu.mo23708l();
                byte b = mo23708l.f24229b;
                if (b == 0) {
                    abstractC6501bu.mo23707k();
                    c6751c.mo24211n();
                    return;
                }
                short s = mo23708l.f24230c;
                int i = 0;
                if (s == 1) {
                    if (b == 13) {
                        C6498br mo23710n = abstractC6501bu.mo23710n();
                        c6751c.f25281a = new HashMap(mo23710n.f24235c * 2);
                        while (i < mo23710n.f24235c) {
                            String mo23722z = abstractC6501bu.mo23722z();
                            C6744b c6744b = new C6744b();
                            c6744b.read(abstractC6501bu);
                            c6751c.f25281a.put(mo23722z, c6744b);
                            i++;
                        }
                        abstractC6501bu.mo23711o();
                        c6751c.mo24196a(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else if (s != 2) {
                    if (s == 3 && b == 11) {
                        c6751c.f25283c = abstractC6501bu.mo23722z();
                        c6751c.mo24200c(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else {
                    if (b == 15) {
                        C6497bq mo23712p = abstractC6501bu.mo23712p();
                        c6751c.f25282b = new ArrayList(mo23712p.f24232b);
                        while (i < mo23712p.f24232b) {
                            C6737a c6737a = new C6737a();
                            c6737a.read(abstractC6501bu);
                            c6751c.f25282b.add(c6737a);
                            i++;
                        }
                        abstractC6501bu.mo23713q();
                        c6751c.mo24198b(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                }
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6751c c6751c) {
            c6751c.mo24211n();
            abstractC6501bu.mo23690a(C6751c.f25276f);
            if (c6751c.f25281a != null) {
                abstractC6501bu.mo23685a(C6751c.f25277g);
                abstractC6501bu.mo23687a(new C6498br((byte) 11, (byte) 12, c6751c.f25281a.size()));
                for (Map.Entry<String, C6744b> entry : c6751c.f25281a.entrySet()) {
                    abstractC6501bu.mo23691a(entry.getKey());
                    entry.getValue().write(abstractC6501bu);
                }
                abstractC6501bu.mo23701e();
                abstractC6501bu.mo23697c();
            }
            if (c6751c.f25282b != null && c6751c.mo24207j()) {
                abstractC6501bu.mo23685a(C6751c.f25278h);
                abstractC6501bu.mo23686a(new C6497bq((byte) 12, c6751c.f25282b.size()));
                for (C6737a c6737a : c6751c.f25282b) {
                    c6737a.write(abstractC6501bu);
                }
                abstractC6501bu.mo23702f();
                abstractC6501bu.mo23697c();
            }
            if (c6751c.f25283c != null && c6751c.mo24210m()) {
                abstractC6501bu.mo23685a(C6751c.f25279i);
                abstractC6501bu.mo23691a(c6751c.f25283c);
                abstractC6501bu.mo23697c();
            }
            abstractC6501bu.mo23699d();
            abstractC6501bu.mo23696b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$b */
    /* loaded from: classes.dex */
    private static class C6754b implements AbstractC6512cd {
        private C6754b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6753a mo23590b() {
            return new C6753a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$c */
    /* loaded from: classes.dex */
    public static class C6755c extends AbstractC6514cf<C6751c> {
        private C6755c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6751c c6751c) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            c6508ca.mo23683a(c6751c.f25281a.size());
            for (Map.Entry<String, C6744b> entry : c6751c.f25281a.entrySet()) {
                c6508ca.mo23691a(entry.getKey());
                entry.getValue().write(c6508ca);
            }
            BitSet bitSet = new BitSet();
            if (c6751c.mo24207j()) {
                bitSet.set(0);
            }
            if (c6751c.mo24210m()) {
                bitSet.set(1);
            }
            c6508ca.mo23737a(bitSet, 2);
            if (c6751c.mo24207j()) {
                c6508ca.mo23683a(c6751c.f25282b.size());
                for (C6737a c6737a : c6751c.f25282b) {
                    c6737a.write(c6508ca);
                }
            }
            if (c6751c.mo24210m()) {
                c6508ca.mo23691a(c6751c.f25283c);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6751c c6751c) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            C6498br c6498br = new C6498br((byte) 11, (byte) 12, c6508ca.mo23719w());
            c6751c.f25281a = new HashMap(c6498br.f24235c * 2);
            for (int i = 0; i < c6498br.f24235c; i++) {
                String mo23722z = c6508ca.mo23722z();
                C6744b c6744b = new C6744b();
                c6744b.read(c6508ca);
                c6751c.f25281a.put(mo23722z, c6744b);
            }
            c6751c.mo24196a(true);
            BitSet mo23738b = c6508ca.mo23738b(2);
            if (mo23738b.get(0)) {
                C6497bq c6497bq = new C6497bq((byte) 12, c6508ca.mo23719w());
                c6751c.f25282b = new ArrayList(c6497bq.f24232b);
                for (int i2 = 0; i2 < c6497bq.f24232b; i2++) {
                    C6737a c6737a = new C6737a();
                    c6737a.read(c6508ca);
                    c6751c.f25282b.add(c6737a);
                }
                c6751c.mo24198b(true);
            }
            if (mo23738b.get(1)) {
                c6751c.f25283c = c6508ca.mo23722z();
                c6751c.mo24200c(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$d */
    /* loaded from: classes.dex */
    private static class C6756d implements AbstractC6512cd {
        private C6756d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6755c mo23590b() {
            return new C6755c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$e */
    /* loaded from: classes.dex */
    public enum EnumC6757e implements AbstractC6475bc {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        private static final Map<String, EnumC6757e> f25288d = new HashMap();

        /* renamed from: e */
        private final short f25290e;

        /* renamed from: f */
        private final String f25291f;

        static {
            Iterator it = EnumSet.allOf(EnumC6757e.class).iterator();
            while (it.hasNext()) {
                EnumC6757e enumC6757e = (EnumC6757e) it.next();
                f25288d.put(enumC6757e.mo23595b(), enumC6757e);
            }
        }

        EnumC6757e(short s, String str) {
            this.f25290e = s;
            this.f25291f = str;
        }

        /* renamed from: a */
        public static EnumC6757e m29414a(int i) {
            if (i != 1) {
                if (i == 2) {
                    return JOURNALS;
                }
                if (i == 3) {
                    return CHECKSUM;
                }
                return null;
            }
            return SNAPSHOTS;
        }

        /* renamed from: a */
        public static EnumC6757e m29415a(String str) {
            return f25288d.get(str);
        }

        /* renamed from: b */
        public static EnumC6757e m29416b(int i) {
            EnumC6757e m29414a = m29414a(i);
            if (m29414a != null) {
                return m29414a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: a */
        public short mo23594a() {
            return this.f25290e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: b */
        public String mo23595b() {
            return this.f25291f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f25280j = hashMap;
        hashMap.put(AbstractC6513ce.class, new C6754b());
        hashMap.put(AbstractC6514cf.class, new C6756d());
        EnumMap enumMap = new EnumMap(EnumC6757e.class);
        enumMap.put((EnumMap) EnumC6757e.SNAPSHOTS, (EnumC6757e) new C6485bh("snapshots", (byte) 1, new C6488bk(C6510cb.f24267k, new C6486bi((byte) 11), new C6490bm((byte) 12, C6744b.class))));
        enumMap.put((EnumMap) EnumC6757e.JOURNALS, (EnumC6757e) new C6485bh("journals", (byte) 2, new C6487bj(C6510cb.f24269m, new C6490bm((byte) 12, C6737a.class))));
        enumMap.put((EnumMap) EnumC6757e.CHECKSUM, (EnumC6757e) new C6485bh("checksum", (byte) 2, new C6486bi((byte) 11)));
        Map<EnumC6757e, C6485bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f25274d = unmodifiableMap;
        C6485bh.m28349a(C6751c.class, unmodifiableMap);
    }

    public C6751c() {
        this.f25284k = new EnumC6757e[]{EnumC6757e.JOURNALS, EnumC6757e.CHECKSUM};
    }

    public C6751c(C6751c c6751c) {
        this.f25284k = new EnumC6757e[]{EnumC6757e.JOURNALS, EnumC6757e.CHECKSUM};
        if (c6751c.mo24202e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, C6744b> entry : c6751c.f25281a.entrySet()) {
                hashMap.put(entry.getKey(), new C6744b(entry.getValue()));
            }
            this.f25281a = hashMap;
        }
        if (c6751c.mo24207j()) {
            ArrayList arrayList = new ArrayList();
            for (C6737a c6737a : c6751c.f25282b) {
                arrayList.add(new C6737a(c6737a));
            }
            this.f25282b = arrayList;
        }
        if (c6751c.mo24210m()) {
            this.f25283c = c6751c.f25283c;
        }
    }

    public C6751c(Map<String, C6744b> map) {
        this();
        this.f25281a = map;
    }

    /* renamed from: a */
    private void m29373a(ObjectInputStream objectInputStream) {
        try {
            read(new C6493bo(new C6515cg(objectInputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m29374a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6493bo(new C6515cg(objectOutputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: a */
    public EnumC6757e fieldForId(int i) {
        return EnumC6757e.m29414a(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: a */
    public C6751c deepCopy() {
        return new C6751c(this);
    }

    /* renamed from: a */
    public C6751c mo24191a(String str) {
        this.f25283c = str;
        return this;
    }

    /* renamed from: a */
    public C6751c mo24192a(List<C6737a> list) {
        this.f25282b = list;
        return this;
    }

    /* renamed from: a */
    public C6751c mo24193a(Map<String, C6744b> map) {
        this.f25281a = map;
        return this;
    }

    /* renamed from: a */
    public void mo24194a(C6737a c6737a) {
        if (this.f25282b == null) {
            this.f25282b = new ArrayList();
        }
        this.f25282b.add(c6737a);
    }

    /* renamed from: a */
    public void mo24195a(String str, C6744b c6744b) {
        if (this.f25281a == null) {
            this.f25281a = new HashMap();
        }
        this.f25281a.put(str, c6744b);
    }

    /* renamed from: a */
    public void mo24196a(boolean z) {
        if (!z) {
            this.f25281a = null;
        }
    }

    /* renamed from: b */
    public int mo24197b() {
        Map<String, C6744b> map = this.f25281a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: b */
    public void mo24198b(boolean z) {
        if (!z) {
            this.f25282b = null;
        }
    }

    /* renamed from: c */
    public Map<String, C6744b> mo24199c() {
        return this.f25281a;
    }

    /* renamed from: c */
    public void mo24200c(boolean z) {
        if (!z) {
            this.f25283c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void clear() {
        this.f25281a = null;
        this.f25282b = null;
        this.f25283c = null;
    }

    /* renamed from: d */
    public void mo24201d() {
        this.f25281a = null;
    }

    /* renamed from: e */
    public boolean mo24202e() {
        return this.f25281a != null;
    }

    /* renamed from: f */
    public int mo24203f() {
        List<C6737a> list = this.f25282b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: g */
    public Iterator<C6737a> mo24204g() {
        List<C6737a> list = this.f25282b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    /* renamed from: h */
    public List<C6737a> mo24205h() {
        return this.f25282b;
    }

    /* renamed from: i */
    public void mo24206i() {
        this.f25282b = null;
    }

    /* renamed from: j */
    public boolean mo24207j() {
        return this.f25282b != null;
    }

    /* renamed from: k */
    public String mo24208k() {
        return this.f25283c;
    }

    /* renamed from: l */
    public void mo24209l() {
        this.f25283c = null;
    }

    /* renamed from: m */
    public boolean mo24210m() {
        return this.f25283c != null;
    }

    /* renamed from: n */
    public void mo24211n() {
        if (this.f25281a != null) {
            return;
        }
        throw new C6502bv("Required field 'snapshots' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void read(AbstractC6501bu abstractC6501bu) {
        f25280j.get(abstractC6501bu.mo23732D()).mo23590b().mo23588b(abstractC6501bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(");
        sb.append("snapshots:");
        Map<String, C6744b> map = this.f25281a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        if (mo24207j()) {
            sb.append(", ");
            sb.append("journals:");
            List<C6737a> list = this.f25282b;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (mo24210m()) {
            sb.append(", ");
            sb.append("checksum:");
            String str = this.f25283c;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void write(AbstractC6501bu abstractC6501bu) {
        f25280j.get(abstractC6501bu.mo23732D()).mo23590b().mo23586a(abstractC6501bu, this);
    }
}
