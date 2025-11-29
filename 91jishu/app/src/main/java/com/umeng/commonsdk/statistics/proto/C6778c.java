package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6490av;
import com.umeng.analytics.pro.AbstractC6502bc;
import com.umeng.analytics.pro.AbstractC6528bu;
import com.umeng.analytics.pro.AbstractC6538cc;
import com.umeng.analytics.pro.AbstractC6539cd;
import com.umeng.analytics.pro.AbstractC6540ce;
import com.umeng.analytics.pro.AbstractC6541cf;
import com.umeng.analytics.pro.C6501bb;
import com.umeng.analytics.pro.C6512bh;
import com.umeng.analytics.pro.C6513bi;
import com.umeng.analytics.pro.C6514bj;
import com.umeng.analytics.pro.C6515bk;
import com.umeng.analytics.pro.C6517bm;
import com.umeng.analytics.pro.C6520bo;
import com.umeng.analytics.pro.C6523bp;
import com.umeng.analytics.pro.C6524bq;
import com.umeng.analytics.pro.C6525br;
import com.umeng.analytics.pro.C6529bv;
import com.umeng.analytics.pro.C6531bx;
import com.umeng.analytics.pro.C6533bz;
import com.umeng.analytics.pro.C6535ca;
import com.umeng.analytics.pro.C6537cb;
import com.umeng.analytics.pro.C6542cg;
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
public class C6778c implements AbstractC6490av<C6778c, EnumC6784e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC6784e, C6512bh> f28123d;

    /* renamed from: e */
    private static final long f28124e = -5764118265293965743L;

    /* renamed from: f */
    private static final C6533bz f28125f = new C6533bz("IdTracking");

    /* renamed from: g */
    private static final C6523bp f28126g = new C6523bp("snapshots", C6537cb.f26428k, 1);

    /* renamed from: h */
    private static final C6523bp f28127h = new C6523bp("journals", C6537cb.f26430m, 2);

    /* renamed from: i */
    private static final C6523bp f28128i = new C6523bp("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6538cc>, AbstractC6539cd> f28129j;

    /* renamed from: a */
    public Map<String, C6771b> f28130a;

    /* renamed from: b */
    public List<C6764a> f28131b;

    /* renamed from: c */
    public String f28132c;

    /* renamed from: k */
    private EnumC6784e[] f28133k;

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$a */
    /* loaded from: classes.dex */
    public static class C6780a extends AbstractC6540ce<C6778c> {
        private C6780a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6778c c6778c) {
            abstractC6528bu.mo3744j();
            while (true) {
                C6523bp mo3742l = abstractC6528bu.mo3742l();
                byte b = mo3742l.f26390b;
                if (b == 0) {
                    abstractC6528bu.mo3743k();
                    c6778c.m2901n();
                    return;
                }
                short s = mo3742l.f26391c;
                int i = 0;
                if (s == 1) {
                    if (b == 13) {
                        C6525br mo3740n = abstractC6528bu.mo3740n();
                        c6778c.f28130a = new HashMap(mo3740n.f26396c * 2);
                        while (i < mo3740n.f26396c) {
                            String mo3728z = abstractC6528bu.mo3728z();
                            C6771b c6771b = new C6771b();
                            c6771b.read(abstractC6528bu);
                            c6778c.f28130a.put(mo3728z, c6771b);
                            i++;
                        }
                        abstractC6528bu.mo3739o();
                        c6778c.m2916a(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else if (s != 2) {
                    if (s == 3 && b == 11) {
                        c6778c.f28132c = abstractC6528bu.mo3728z();
                        c6778c.m2912c(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else {
                    if (b == 15) {
                        C6524bq mo3738p = abstractC6528bu.mo3738p();
                        c6778c.f28131b = new ArrayList(mo3738p.f26393b);
                        while (i < mo3738p.f26393b) {
                            C6764a c6764a = new C6764a();
                            c6764a.read(abstractC6528bu);
                            c6778c.f28131b.add(c6764a);
                            i++;
                        }
                        abstractC6528bu.mo3737q();
                        c6778c.m2914b(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                }
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6778c c6778c) {
            c6778c.m2901n();
            abstractC6528bu.mo3757a(C6778c.f28125f);
            if (c6778c.f28130a != null) {
                abstractC6528bu.mo3762a(C6778c.f28126g);
                abstractC6528bu.mo3760a(new C6525br((byte) 11, (byte) 12, c6778c.f28130a.size()));
                for (Map.Entry<String, C6771b> entry : c6778c.f28130a.entrySet()) {
                    abstractC6528bu.mo3756a(entry.getKey());
                    entry.getValue().write(abstractC6528bu);
                }
                abstractC6528bu.mo3749e();
                abstractC6528bu.mo3751c();
            }
            if (c6778c.f28131b != null && c6778c.m2905j()) {
                abstractC6528bu.mo3762a(C6778c.f28127h);
                abstractC6528bu.mo3761a(new C6524bq((byte) 12, c6778c.f28131b.size()));
                for (C6764a c6764a : c6778c.f28131b) {
                    c6764a.write(abstractC6528bu);
                }
                abstractC6528bu.mo3748f();
                abstractC6528bu.mo3751c();
            }
            if (c6778c.f28132c != null && c6778c.m2902m()) {
                abstractC6528bu.mo3762a(C6778c.f28128i);
                abstractC6528bu.mo3756a(c6778c.f28132c);
                abstractC6528bu.mo3751c();
            }
            abstractC6528bu.mo3750d();
            abstractC6528bu.mo3752b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$b */
    /* loaded from: classes.dex */
    private static class C6781b implements AbstractC6539cd {
        private C6781b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6780a mo2820b() {
            return new C6780a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$c */
    /* loaded from: classes.dex */
    public static class C6782c extends AbstractC6541cf<C6778c> {
        private C6782c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6778c c6778c) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            c6535ca.mo3764a(c6778c.f28130a.size());
            for (Map.Entry<String, C6771b> entry : c6778c.f28130a.entrySet()) {
                c6535ca.mo3756a(entry.getKey());
                entry.getValue().write(c6535ca);
            }
            BitSet bitSet = new BitSet();
            if (c6778c.m2905j()) {
                bitSet.set(0);
            }
            if (c6778c.m2902m()) {
                bitSet.set(1);
            }
            c6535ca.m3721a(bitSet, 2);
            if (c6778c.m2905j()) {
                c6535ca.mo3764a(c6778c.f28131b.size());
                for (C6764a c6764a : c6778c.f28131b) {
                    c6764a.write(c6535ca);
                }
            }
            if (c6778c.m2902m()) {
                c6535ca.mo3756a(c6778c.f28132c);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6778c c6778c) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            C6525br c6525br = new C6525br((byte) 11, (byte) 12, c6535ca.mo3731w());
            c6778c.f28130a = new HashMap(c6525br.f26396c * 2);
            for (int i = 0; i < c6525br.f26396c; i++) {
                String mo3728z = c6535ca.mo3728z();
                C6771b c6771b = new C6771b();
                c6771b.read(c6535ca);
                c6778c.f28130a.put(mo3728z, c6771b);
            }
            c6778c.m2916a(true);
            BitSet m3719b = c6535ca.m3719b(2);
            if (m3719b.get(0)) {
                C6524bq c6524bq = new C6524bq((byte) 12, c6535ca.mo3731w());
                c6778c.f28131b = new ArrayList(c6524bq.f26393b);
                for (int i2 = 0; i2 < c6524bq.f26393b; i2++) {
                    C6764a c6764a = new C6764a();
                    c6764a.read(c6535ca);
                    c6778c.f28131b.add(c6764a);
                }
                c6778c.m2914b(true);
            }
            if (m3719b.get(1)) {
                c6778c.f28132c = c6535ca.mo3728z();
                c6778c.m2912c(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$d */
    /* loaded from: classes.dex */
    private static class C6783d implements AbstractC6539cd {
        private C6783d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6782c mo2820b() {
            return new C6782c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$e */
    /* loaded from: classes.dex */
    public enum EnumC6784e implements AbstractC6502bc {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        private static final Map<String, EnumC6784e> f28137d = new HashMap();

        /* renamed from: e */
        private final short f28139e;

        /* renamed from: f */
        private final String f28140f;

        static {
            Iterator it = EnumSet.allOf(EnumC6784e.class).iterator();
            while (it.hasNext()) {
                EnumC6784e enumC6784e = (EnumC6784e) it.next();
                f28137d.put(enumC6784e.mo2816b(), enumC6784e);
            }
        }

        EnumC6784e(short s, String str) {
            this.f28139e = s;
            this.f28140f = str;
        }

        /* renamed from: a */
        public static EnumC6784e m2890a(int i) {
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
        public static EnumC6784e m2889a(String str) {
            return f28137d.get(str);
        }

        /* renamed from: b */
        public static EnumC6784e m2888b(int i) {
            EnumC6784e m2890a = m2890a(i);
            if (m2890a != null) {
                return m2890a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: a */
        public short mo2819a() {
            return this.f28139e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: b */
        public String mo2816b() {
            return this.f28140f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f28129j = hashMap;
        hashMap.put(AbstractC6540ce.class, new C6781b());
        hashMap.put(AbstractC6541cf.class, new C6783d());
        EnumMap enumMap = new EnumMap(EnumC6784e.class);
        enumMap.put((EnumMap) EnumC6784e.SNAPSHOTS, (EnumC6784e) new C6512bh("snapshots", (byte) 1, new C6515bk(C6537cb.f26428k, new C6513bi((byte) 11), new C6517bm((byte) 12, C6771b.class))));
        enumMap.put((EnumMap) EnumC6784e.JOURNALS, (EnumC6784e) new C6512bh("journals", (byte) 2, new C6514bj(C6537cb.f26430m, new C6517bm((byte) 12, C6764a.class))));
        enumMap.put((EnumMap) EnumC6784e.CHECKSUM, (EnumC6784e) new C6512bh("checksum", (byte) 2, new C6513bi((byte) 11)));
        Map<EnumC6784e, C6512bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f28123d = unmodifiableMap;
        C6512bh.m3802a(C6778c.class, unmodifiableMap);
    }

    public C6778c() {
        this.f28133k = new EnumC6784e[]{EnumC6784e.JOURNALS, EnumC6784e.CHECKSUM};
    }

    public C6778c(C6778c c6778c) {
        this.f28133k = new EnumC6784e[]{EnumC6784e.JOURNALS, EnumC6784e.CHECKSUM};
        if (c6778c.m2910e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, C6771b> entry : c6778c.f28130a.entrySet()) {
                hashMap.put(entry.getKey(), new C6771b(entry.getValue()));
            }
            this.f28130a = hashMap;
        }
        if (c6778c.m2905j()) {
            ArrayList arrayList = new ArrayList();
            for (C6764a c6764a : c6778c.f28131b) {
                arrayList.add(new C6764a(c6764a));
            }
            this.f28131b = arrayList;
        }
        if (c6778c.m2902m()) {
            this.f28132c = c6778c.f28132c;
        }
    }

    public C6778c(Map<String, C6771b> map) {
        this();
        this.f28130a = map;
    }

    /* renamed from: a */
    private void m2922a(ObjectInputStream objectInputStream) {
        try {
            read(new C6520bo(new C6542cg(objectInputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m2921a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6520bo(new C6542cg(objectOutputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: a */
    public EnumC6784e fieldForId(int i) {
        return EnumC6784e.m2890a(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: a */
    public C6778c deepCopy() {
        return new C6778c(this);
    }

    /* renamed from: a */
    public C6778c m2920a(String str) {
        this.f28132c = str;
        return this;
    }

    /* renamed from: a */
    public C6778c m2918a(List<C6764a> list) {
        this.f28131b = list;
        return this;
    }

    /* renamed from: a */
    public C6778c m2917a(Map<String, C6771b> map) {
        this.f28130a = map;
        return this;
    }

    /* renamed from: a */
    public void m2923a(C6764a c6764a) {
        if (this.f28131b == null) {
            this.f28131b = new ArrayList();
        }
        this.f28131b.add(c6764a);
    }

    /* renamed from: a */
    public void m2919a(String str, C6771b c6771b) {
        if (this.f28130a == null) {
            this.f28130a = new HashMap();
        }
        this.f28130a.put(str, c6771b);
    }

    /* renamed from: a */
    public void m2916a(boolean z) {
        if (!z) {
            this.f28130a = null;
        }
    }

    /* renamed from: b */
    public int m2915b() {
        Map<String, C6771b> map = this.f28130a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: b */
    public void m2914b(boolean z) {
        if (!z) {
            this.f28131b = null;
        }
    }

    /* renamed from: c */
    public Map<String, C6771b> m2913c() {
        return this.f28130a;
    }

    /* renamed from: c */
    public void m2912c(boolean z) {
        if (!z) {
            this.f28132c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void clear() {
        this.f28130a = null;
        this.f28131b = null;
        this.f28132c = null;
    }

    /* renamed from: d */
    public void m2911d() {
        this.f28130a = null;
    }

    /* renamed from: e */
    public boolean m2910e() {
        return this.f28130a != null;
    }

    /* renamed from: f */
    public int m2909f() {
        List<C6764a> list = this.f28131b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: g */
    public Iterator<C6764a> m2908g() {
        List<C6764a> list = this.f28131b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    /* renamed from: h */
    public List<C6764a> m2907h() {
        return this.f28131b;
    }

    /* renamed from: i */
    public void m2906i() {
        this.f28131b = null;
    }

    /* renamed from: j */
    public boolean m2905j() {
        return this.f28131b != null;
    }

    /* renamed from: k */
    public String m2904k() {
        return this.f28132c;
    }

    /* renamed from: l */
    public void m2903l() {
        this.f28132c = null;
    }

    /* renamed from: m */
    public boolean m2902m() {
        return this.f28132c != null;
    }

    /* renamed from: n */
    public void m2901n() {
        if (this.f28130a != null) {
            return;
        }
        throw new C6529bv("Required field 'snapshots' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void read(AbstractC6528bu abstractC6528bu) {
        f28129j.get(abstractC6528bu.mo3722D()).mo2820b().mo2823b(abstractC6528bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(");
        sb.append("snapshots:");
        Map<String, C6771b> map = this.f28130a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        if (m2905j()) {
            sb.append(", ");
            sb.append("journals:");
            List<C6764a> list = this.f28131b;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m2902m()) {
            sb.append(", ");
            sb.append("checksum:");
            String str = this.f28132c;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void write(AbstractC6528bu abstractC6528bu) {
        f28129j.get(abstractC6528bu.mo3722D()).mo2820b().mo2825a(abstractC6528bu, this);
    }
}
