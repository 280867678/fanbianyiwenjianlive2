package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6832av;
import com.umeng.analytics.pro.AbstractC6844bc;
import com.umeng.analytics.pro.AbstractC6870bu;
import com.umeng.analytics.pro.AbstractC6880cc;
import com.umeng.analytics.pro.AbstractC6881cd;
import com.umeng.analytics.pro.AbstractC6882ce;
import com.umeng.analytics.pro.AbstractC6883cf;
import com.umeng.analytics.pro.C6843bb;
import com.umeng.analytics.pro.C6854bh;
import com.umeng.analytics.pro.C6855bi;
import com.umeng.analytics.pro.C6856bj;
import com.umeng.analytics.pro.C6857bk;
import com.umeng.analytics.pro.C6859bm;
import com.umeng.analytics.pro.C6862bo;
import com.umeng.analytics.pro.C6865bp;
import com.umeng.analytics.pro.C6866bq;
import com.umeng.analytics.pro.C6867br;
import com.umeng.analytics.pro.C6871bv;
import com.umeng.analytics.pro.C6873bx;
import com.umeng.analytics.pro.C6875bz;
import com.umeng.analytics.pro.C6877ca;
import com.umeng.analytics.pro.C6879cb;
import com.umeng.analytics.pro.C6884cg;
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
/* loaded from: classes2.dex */
public class C7120c implements AbstractC6832av<C7120c, EnumC7126e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC7126e, C6854bh> f28881d;

    /* renamed from: e */
    private static final long f28882e = -5764118265293965743L;

    /* renamed from: f */
    private static final C6875bz f28883f = new C6875bz("IdTracking");

    /* renamed from: g */
    private static final C6865bp f28884g = new C6865bp("snapshots", C6879cb.f27186k, 1);

    /* renamed from: h */
    private static final C6865bp f28885h = new C6865bp("journals", C6879cb.f27188m, 2);

    /* renamed from: i */
    private static final C6865bp f28886i = new C6865bp("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6880cc>, AbstractC6881cd> f28887j;

    /* renamed from: a */
    public Map<String, C7113b> f28888a;

    /* renamed from: b */
    public List<C7106a> f28889b;

    /* renamed from: c */
    public String f28890c;

    /* renamed from: k */
    private EnumC7126e[] f28891k;

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$a */
    /* loaded from: classes2.dex */
    public static class C7122a extends AbstractC6882ce<C7120c> {
        private C7122a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C7120c c7120c) {
            abstractC6870bu.mo3873j();
            while (true) {
                C6865bp mo3871l = abstractC6870bu.mo3871l();
                byte b = mo3871l.f27148b;
                if (b == 0) {
                    abstractC6870bu.mo3872k();
                    c7120c.m3030n();
                    return;
                }
                short s = mo3871l.f27149c;
                int i = 0;
                if (s == 1) {
                    if (b == 13) {
                        C6867br mo3869n = abstractC6870bu.mo3869n();
                        c7120c.f28888a = new HashMap(mo3869n.f27154c * 2);
                        while (i < mo3869n.f27154c) {
                            String mo3857z = abstractC6870bu.mo3857z();
                            C7113b c7113b = new C7113b();
                            c7113b.read(abstractC6870bu);
                            c7120c.f28888a.put(mo3857z, c7113b);
                            i++;
                        }
                        abstractC6870bu.mo3868o();
                        c7120c.m3045a(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else if (s != 2) {
                    if (s == 3 && b == 11) {
                        c7120c.f28890c = abstractC6870bu.mo3857z();
                        c7120c.m3041c(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else {
                    if (b == 15) {
                        C6866bq mo3867p = abstractC6870bu.mo3867p();
                        c7120c.f28889b = new ArrayList(mo3867p.f27151b);
                        while (i < mo3867p.f27151b) {
                            C7106a c7106a = new C7106a();
                            c7106a.read(abstractC6870bu);
                            c7120c.f28889b.add(c7106a);
                            i++;
                        }
                        abstractC6870bu.mo3866q();
                        c7120c.m3043b(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                }
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C7120c c7120c) {
            c7120c.m3030n();
            abstractC6870bu.mo3886a(C7120c.f28883f);
            if (c7120c.f28888a != null) {
                abstractC6870bu.mo3891a(C7120c.f28884g);
                abstractC6870bu.mo3889a(new C6867br((byte) 11, (byte) 12, c7120c.f28888a.size()));
                for (Map.Entry<String, C7113b> entry : c7120c.f28888a.entrySet()) {
                    abstractC6870bu.mo3885a(entry.getKey());
                    entry.getValue().write(abstractC6870bu);
                }
                abstractC6870bu.mo3878e();
                abstractC6870bu.mo3880c();
            }
            if (c7120c.f28889b != null && c7120c.m3034j()) {
                abstractC6870bu.mo3891a(C7120c.f28885h);
                abstractC6870bu.mo3890a(new C6866bq((byte) 12, c7120c.f28889b.size()));
                for (C7106a c7106a : c7120c.f28889b) {
                    c7106a.write(abstractC6870bu);
                }
                abstractC6870bu.mo3877f();
                abstractC6870bu.mo3880c();
            }
            if (c7120c.f28890c != null && c7120c.m3031m()) {
                abstractC6870bu.mo3891a(C7120c.f28886i);
                abstractC6870bu.mo3885a(c7120c.f28890c);
                abstractC6870bu.mo3880c();
            }
            abstractC6870bu.mo3879d();
            abstractC6870bu.mo3881b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$b */
    /* loaded from: classes2.dex */
    private static class C7123b implements AbstractC6881cd {
        private C7123b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7122a mo2949b() {
            return new C7122a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$c */
    /* loaded from: classes2.dex */
    public static class C7124c extends AbstractC6883cf<C7120c> {
        private C7124c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C7120c c7120c) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            c6877ca.mo3893a(c7120c.f28888a.size());
            for (Map.Entry<String, C7113b> entry : c7120c.f28888a.entrySet()) {
                c6877ca.mo3885a(entry.getKey());
                entry.getValue().write(c6877ca);
            }
            BitSet bitSet = new BitSet();
            if (c7120c.m3034j()) {
                bitSet.set(0);
            }
            if (c7120c.m3031m()) {
                bitSet.set(1);
            }
            c6877ca.m3850a(bitSet, 2);
            if (c7120c.m3034j()) {
                c6877ca.mo3893a(c7120c.f28889b.size());
                for (C7106a c7106a : c7120c.f28889b) {
                    c7106a.write(c6877ca);
                }
            }
            if (c7120c.m3031m()) {
                c6877ca.mo3885a(c7120c.f28890c);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C7120c c7120c) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            C6867br c6867br = new C6867br((byte) 11, (byte) 12, c6877ca.mo3860w());
            c7120c.f28888a = new HashMap(c6867br.f27154c * 2);
            for (int i = 0; i < c6867br.f27154c; i++) {
                String mo3857z = c6877ca.mo3857z();
                C7113b c7113b = new C7113b();
                c7113b.read(c6877ca);
                c7120c.f28888a.put(mo3857z, c7113b);
            }
            c7120c.m3045a(true);
            BitSet m3848b = c6877ca.m3848b(2);
            if (m3848b.get(0)) {
                C6866bq c6866bq = new C6866bq((byte) 12, c6877ca.mo3860w());
                c7120c.f28889b = new ArrayList(c6866bq.f27151b);
                for (int i2 = 0; i2 < c6866bq.f27151b; i2++) {
                    C7106a c7106a = new C7106a();
                    c7106a.read(c6877ca);
                    c7120c.f28889b.add(c7106a);
                }
                c7120c.m3043b(true);
            }
            if (m3848b.get(1)) {
                c7120c.f28890c = c6877ca.mo3857z();
                c7120c.m3041c(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$d */
    /* loaded from: classes2.dex */
    private static class C7125d implements AbstractC6881cd {
        private C7125d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7124c mo2949b() {
            return new C7124c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$e */
    /* loaded from: classes2.dex */
    public enum EnumC7126e implements AbstractC6844bc {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        private static final Map<String, EnumC7126e> f28895d = new HashMap();

        /* renamed from: e */
        private final short f28897e;

        /* renamed from: f */
        private final String f28898f;

        static {
            Iterator it = EnumSet.allOf(EnumC7126e.class).iterator();
            while (it.hasNext()) {
                EnumC7126e enumC7126e = (EnumC7126e) it.next();
                f28895d.put(enumC7126e.mo2945b(), enumC7126e);
            }
        }

        EnumC7126e(short s, String str) {
            this.f28897e = s;
            this.f28898f = str;
        }

        /* renamed from: a */
        public static EnumC7126e m3019a(int i) {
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
        public static EnumC7126e m3018a(String str) {
            return f28895d.get(str);
        }

        /* renamed from: b */
        public static EnumC7126e m3017b(int i) {
            EnumC7126e m3019a = m3019a(i);
            if (m3019a != null) {
                return m3019a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: a */
        public short mo2948a() {
            return this.f28897e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: b */
        public String mo2945b() {
            return this.f28898f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f28887j = hashMap;
        hashMap.put(AbstractC6882ce.class, new C7123b());
        hashMap.put(AbstractC6883cf.class, new C7125d());
        EnumMap enumMap = new EnumMap(EnumC7126e.class);
        enumMap.put((EnumMap) EnumC7126e.SNAPSHOTS, (EnumC7126e) new C6854bh("snapshots", (byte) 1, new C6857bk(C6879cb.f27186k, new C6855bi((byte) 11), new C6859bm((byte) 12, C7113b.class))));
        enumMap.put((EnumMap) EnumC7126e.JOURNALS, (EnumC7126e) new C6854bh("journals", (byte) 2, new C6856bj(C6879cb.f27188m, new C6859bm((byte) 12, C7106a.class))));
        enumMap.put((EnumMap) EnumC7126e.CHECKSUM, (EnumC7126e) new C6854bh("checksum", (byte) 2, new C6855bi((byte) 11)));
        Map<EnumC7126e, C6854bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f28881d = unmodifiableMap;
        C6854bh.m3931a(C7120c.class, unmodifiableMap);
    }

    public C7120c() {
        this.f28891k = new EnumC7126e[]{EnumC7126e.JOURNALS, EnumC7126e.CHECKSUM};
    }

    public C7120c(C7120c c7120c) {
        this.f28891k = new EnumC7126e[]{EnumC7126e.JOURNALS, EnumC7126e.CHECKSUM};
        if (c7120c.m3039e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, C7113b> entry : c7120c.f28888a.entrySet()) {
                hashMap.put(entry.getKey(), new C7113b(entry.getValue()));
            }
            this.f28888a = hashMap;
        }
        if (c7120c.m3034j()) {
            ArrayList arrayList = new ArrayList();
            for (C7106a c7106a : c7120c.f28889b) {
                arrayList.add(new C7106a(c7106a));
            }
            this.f28889b = arrayList;
        }
        if (c7120c.m3031m()) {
            this.f28890c = c7120c.f28890c;
        }
    }

    public C7120c(Map<String, C7113b> map) {
        this();
        this.f28888a = map;
    }

    /* renamed from: a */
    private void m3051a(ObjectInputStream objectInputStream) {
        try {
            read(new C6862bo(new C6884cg(objectInputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m3050a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6862bo(new C6884cg(objectOutputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: a */
    public EnumC7126e fieldForId(int i) {
        return EnumC7126e.m3019a(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: a */
    public C7120c deepCopy() {
        return new C7120c(this);
    }

    /* renamed from: a */
    public C7120c m3049a(String str) {
        this.f28890c = str;
        return this;
    }

    /* renamed from: a */
    public C7120c m3047a(List<C7106a> list) {
        this.f28889b = list;
        return this;
    }

    /* renamed from: a */
    public C7120c m3046a(Map<String, C7113b> map) {
        this.f28888a = map;
        return this;
    }

    /* renamed from: a */
    public void m3052a(C7106a c7106a) {
        if (this.f28889b == null) {
            this.f28889b = new ArrayList();
        }
        this.f28889b.add(c7106a);
    }

    /* renamed from: a */
    public void m3048a(String str, C7113b c7113b) {
        if (this.f28888a == null) {
            this.f28888a = new HashMap();
        }
        this.f28888a.put(str, c7113b);
    }

    /* renamed from: a */
    public void m3045a(boolean z) {
        if (!z) {
            this.f28888a = null;
        }
    }

    /* renamed from: b */
    public int m3044b() {
        Map<String, C7113b> map = this.f28888a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: b */
    public void m3043b(boolean z) {
        if (!z) {
            this.f28889b = null;
        }
    }

    /* renamed from: c */
    public Map<String, C7113b> m3042c() {
        return this.f28888a;
    }

    /* renamed from: c */
    public void m3041c(boolean z) {
        if (!z) {
            this.f28890c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void clear() {
        this.f28888a = null;
        this.f28889b = null;
        this.f28890c = null;
    }

    /* renamed from: d */
    public void m3040d() {
        this.f28888a = null;
    }

    /* renamed from: e */
    public boolean m3039e() {
        return this.f28888a != null;
    }

    /* renamed from: f */
    public int m3038f() {
        List<C7106a> list = this.f28889b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: g */
    public Iterator<C7106a> m3037g() {
        List<C7106a> list = this.f28889b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    /* renamed from: h */
    public List<C7106a> m3036h() {
        return this.f28889b;
    }

    /* renamed from: i */
    public void m3035i() {
        this.f28889b = null;
    }

    /* renamed from: j */
    public boolean m3034j() {
        return this.f28889b != null;
    }

    /* renamed from: k */
    public String m3033k() {
        return this.f28890c;
    }

    /* renamed from: l */
    public void m3032l() {
        this.f28890c = null;
    }

    /* renamed from: m */
    public boolean m3031m() {
        return this.f28890c != null;
    }

    /* renamed from: n */
    public void m3030n() {
        if (this.f28888a != null) {
            return;
        }
        throw new C6871bv("Required field 'snapshots' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void read(AbstractC6870bu abstractC6870bu) {
        f28887j.get(abstractC6870bu.mo3851D()).mo2949b().mo2952b(abstractC6870bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(");
        sb.append("snapshots:");
        Map<String, C7113b> map = this.f28888a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        if (m3034j()) {
            sb.append(", ");
            sb.append("journals:");
            List<C7106a> list = this.f28889b;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m3031m()) {
            sb.append(", ");
            sb.append("checksum:");
            String str = this.f28890c;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void write(AbstractC6870bu abstractC6870bu) {
        f28887j.get(abstractC6870bu.mo3851D()).mo2949b().mo2954a(abstractC6870bu, this);
    }
}
