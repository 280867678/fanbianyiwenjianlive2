package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6832av;
import com.umeng.analytics.pro.AbstractC6844bc;
import com.umeng.analytics.pro.AbstractC6870bu;
import com.umeng.analytics.pro.AbstractC6880cc;
import com.umeng.analytics.pro.AbstractC6881cd;
import com.umeng.analytics.pro.AbstractC6882ce;
import com.umeng.analytics.pro.AbstractC6883cf;
import com.umeng.analytics.pro.C6829as;
import com.umeng.analytics.pro.C6843bb;
import com.umeng.analytics.pro.C6854bh;
import com.umeng.analytics.pro.C6855bi;
import com.umeng.analytics.pro.C6857bk;
import com.umeng.analytics.pro.C6859bm;
import com.umeng.analytics.pro.C6862bo;
import com.umeng.analytics.pro.C6865bp;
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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.statistics.proto.d */
/* loaded from: classes2.dex */
public class C7127d implements AbstractC6832av<C7127d, EnumC7133e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC7133e, C6854bh> f28899d;

    /* renamed from: e */
    private static final long f28900e = 2846460275012375038L;

    /* renamed from: f */
    private static final C6875bz f28901f = new C6875bz("Imprint");

    /* renamed from: g */
    private static final C6865bp f28902g = new C6865bp("property", C6879cb.f27186k, 1);

    /* renamed from: h */
    private static final C6865bp f28903h = new C6865bp("version", (byte) 8, 2);

    /* renamed from: i */
    private static final C6865bp f28904i = new C6865bp("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6880cc>, AbstractC6881cd> f28905j;

    /* renamed from: k */
    private static final int f28906k = 0;

    /* renamed from: a */
    public Map<String, C7134e> f28907a;

    /* renamed from: b */
    public int f28908b;

    /* renamed from: c */
    public String f28909c;

    /* renamed from: l */
    private byte f28910l;

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$a */
    /* loaded from: classes2.dex */
    public static class C7129a extends AbstractC6882ce<C7127d> {
        private C7129a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C7127d c7127d) {
            abstractC6870bu.mo3873j();
            while (true) {
                C6865bp mo3871l = abstractC6870bu.mo3871l();
                byte b = mo3871l.f27148b;
                if (b == 0) {
                    break;
                }
                short s = mo3871l.f27149c;
                if (s == 1) {
                    if (b == 13) {
                        C6867br mo3869n = abstractC6870bu.mo3869n();
                        c7127d.f28907a = new HashMap(mo3869n.f27154c * 2);
                        for (int i = 0; i < mo3869n.f27154c; i++) {
                            String mo3857z = abstractC6870bu.mo3857z();
                            C7134e c7134e = new C7134e();
                            c7134e.read(abstractC6870bu);
                            c7127d.f28907a.put(mo3857z, c7134e);
                        }
                        abstractC6870bu.mo3868o();
                        c7127d.m3009a(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else if (s != 2) {
                    if (s == 3 && b == 11) {
                        c7127d.f28909c = abstractC6870bu.mo3857z();
                        c7127d.m3004c(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else {
                    if (b == 8) {
                        c7127d.f28908b = abstractC6870bu.mo3860w();
                        c7127d.m3006b(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                }
            }
            abstractC6870bu.mo3872k();
            if (c7127d.m2999h()) {
                c7127d.m2995l();
                return;
            }
            throw new C6871bv("Required field 'version' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C7127d c7127d) {
            c7127d.m2995l();
            abstractC6870bu.mo3886a(C7127d.f28901f);
            if (c7127d.f28907a != null) {
                abstractC6870bu.mo3891a(C7127d.f28902g);
                abstractC6870bu.mo3889a(new C6867br((byte) 11, (byte) 12, c7127d.f28907a.size()));
                for (Map.Entry<String, C7134e> entry : c7127d.f28907a.entrySet()) {
                    abstractC6870bu.mo3885a(entry.getKey());
                    entry.getValue().write(abstractC6870bu);
                }
                abstractC6870bu.mo3878e();
                abstractC6870bu.mo3880c();
            }
            abstractC6870bu.mo3891a(C7127d.f28903h);
            abstractC6870bu.mo3893a(c7127d.f28908b);
            abstractC6870bu.mo3880c();
            if (c7127d.f28909c != null) {
                abstractC6870bu.mo3891a(C7127d.f28904i);
                abstractC6870bu.mo3885a(c7127d.f28909c);
                abstractC6870bu.mo3880c();
            }
            abstractC6870bu.mo3879d();
            abstractC6870bu.mo3881b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$b */
    /* loaded from: classes2.dex */
    private static class C7130b implements AbstractC6881cd {
        private C7130b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7129a mo2949b() {
            return new C7129a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$c */
    /* loaded from: classes2.dex */
    public static class C7131c extends AbstractC6883cf<C7127d> {
        private C7131c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C7127d c7127d) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            c6877ca.mo3893a(c7127d.f28907a.size());
            for (Map.Entry<String, C7134e> entry : c7127d.f28907a.entrySet()) {
                c6877ca.mo3885a(entry.getKey());
                entry.getValue().write(c6877ca);
            }
            c6877ca.mo3893a(c7127d.f28908b);
            c6877ca.mo3885a(c7127d.f28909c);
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C7127d c7127d) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            C6867br c6867br = new C6867br((byte) 11, (byte) 12, c6877ca.mo3860w());
            c7127d.f28907a = new HashMap(c6867br.f27154c * 2);
            for (int i = 0; i < c6867br.f27154c; i++) {
                String mo3857z = c6877ca.mo3857z();
                C7134e c7134e = new C7134e();
                c7134e.read(c6877ca);
                c7127d.f28907a.put(mo3857z, c7134e);
            }
            c7127d.m3009a(true);
            c7127d.f28908b = c6877ca.mo3860w();
            c7127d.m3006b(true);
            c7127d.f28909c = c6877ca.mo3857z();
            c7127d.m3004c(true);
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$d */
    /* loaded from: classes2.dex */
    private static class C7132d implements AbstractC6881cd {
        private C7132d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7131c mo2949b() {
            return new C7131c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$e */
    /* loaded from: classes2.dex */
    public enum EnumC7133e implements AbstractC6844bc {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        private static final Map<String, EnumC7133e> f28914d = new HashMap();

        /* renamed from: e */
        private final short f28916e;

        /* renamed from: f */
        private final String f28917f;

        static {
            Iterator it = EnumSet.allOf(EnumC7133e.class).iterator();
            while (it.hasNext()) {
                EnumC7133e enumC7133e = (EnumC7133e) it.next();
                f28914d.put(enumC7133e.mo2945b(), enumC7133e);
            }
        }

        EnumC7133e(short s, String str) {
            this.f28916e = s;
            this.f28917f = str;
        }

        /* renamed from: a */
        public static EnumC7133e m2984a(int i) {
            if (i != 1) {
                if (i == 2) {
                    return VERSION;
                }
                if (i == 3) {
                    return CHECKSUM;
                }
                return null;
            }
            return PROPERTY;
        }

        /* renamed from: a */
        public static EnumC7133e m2983a(String str) {
            return f28914d.get(str);
        }

        /* renamed from: b */
        public static EnumC7133e m2982b(int i) {
            EnumC7133e m2984a = m2984a(i);
            if (m2984a != null) {
                return m2984a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: a */
        public short mo2948a() {
            return this.f28916e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: b */
        public String mo2945b() {
            return this.f28917f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f28905j = hashMap;
        hashMap.put(AbstractC6882ce.class, new C7130b());
        hashMap.put(AbstractC6883cf.class, new C7132d());
        EnumMap enumMap = new EnumMap(EnumC7133e.class);
        enumMap.put((EnumMap) EnumC7133e.PROPERTY, (EnumC7133e) new C6854bh("property", (byte) 1, new C6857bk(C6879cb.f27186k, new C6855bi((byte) 11), new C6859bm((byte) 12, C7134e.class))));
        enumMap.put((EnumMap) EnumC7133e.VERSION, (EnumC7133e) new C6854bh("version", (byte) 1, new C6855bi((byte) 8)));
        enumMap.put((EnumMap) EnumC7133e.CHECKSUM, (EnumC7133e) new C6854bh("checksum", (byte) 1, new C6855bi((byte) 11)));
        Map<EnumC7133e, C6854bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f28899d = unmodifiableMap;
        C6854bh.m3931a(C7127d.class, unmodifiableMap);
    }

    public C7127d() {
        this.f28910l = (byte) 0;
    }

    public C7127d(C7127d c7127d) {
        this.f28910l = (byte) 0;
        this.f28910l = c7127d.f28910l;
        if (c7127d.m3002e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, C7134e> entry : c7127d.f28907a.entrySet()) {
                hashMap.put(entry.getKey(), new C7134e(entry.getValue()));
            }
            this.f28907a = hashMap;
        }
        this.f28908b = c7127d.f28908b;
        if (c7127d.m2996k()) {
            this.f28909c = c7127d.f28909c;
        }
    }

    public C7127d(Map<String, C7134e> map, int i, String str) {
        this();
        this.f28907a = map;
        this.f28908b = i;
        m3006b(true);
        this.f28909c = str;
    }

    /* renamed from: a */
    private void m3014a(ObjectInputStream objectInputStream) {
        try {
            this.f28910l = (byte) 0;
            read(new C6862bo(new C6884cg(objectInputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m3013a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6862bo(new C6884cg(objectOutputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: a */
    public C7127d deepCopy() {
        return new C7127d(this);
    }

    /* renamed from: a */
    public C7127d m3015a(int i) {
        this.f28908b = i;
        m3006b(true);
        return this;
    }

    /* renamed from: a */
    public C7127d m3012a(String str) {
        this.f28909c = str;
        return this;
    }

    /* renamed from: a */
    public C7127d m3010a(Map<String, C7134e> map) {
        this.f28907a = map;
        return this;
    }

    /* renamed from: a */
    public void m3011a(String str, C7134e c7134e) {
        if (this.f28907a == null) {
            this.f28907a = new HashMap();
        }
        this.f28907a.put(str, c7134e);
    }

    /* renamed from: a */
    public void m3009a(boolean z) {
        if (!z) {
            this.f28907a = null;
        }
    }

    /* renamed from: b */
    public int m3008b() {
        Map<String, C7134e> map = this.f28907a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: b */
    public EnumC7133e fieldForId(int i) {
        return EnumC7133e.m2984a(i);
    }

    /* renamed from: b */
    public void m3006b(boolean z) {
        this.f28910l = C6829as.m4029a(this.f28910l, 0, z);
    }

    /* renamed from: c */
    public Map<String, C7134e> m3005c() {
        return this.f28907a;
    }

    /* renamed from: c */
    public void m3004c(boolean z) {
        if (!z) {
            this.f28909c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void clear() {
        this.f28907a = null;
        m3006b(false);
        this.f28908b = 0;
        this.f28909c = null;
    }

    /* renamed from: d */
    public void m3003d() {
        this.f28907a = null;
    }

    /* renamed from: e */
    public boolean m3002e() {
        return this.f28907a != null;
    }

    /* renamed from: f */
    public int m3001f() {
        return this.f28908b;
    }

    /* renamed from: g */
    public void m3000g() {
        this.f28910l = C6829as.m4018b(this.f28910l, 0);
    }

    /* renamed from: h */
    public boolean m2999h() {
        return C6829as.m4030a(this.f28910l, 0);
    }

    /* renamed from: i */
    public String m2998i() {
        return this.f28909c;
    }

    /* renamed from: j */
    public void m2997j() {
        this.f28909c = null;
    }

    /* renamed from: k */
    public boolean m2996k() {
        return this.f28909c != null;
    }

    /* renamed from: l */
    public void m2995l() {
        if (this.f28907a == null) {
            throw new C6871bv("Required field 'property' was not present! Struct: " + toString());
        } else if (this.f28909c != null) {
        } else {
            throw new C6871bv("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void read(AbstractC6870bu abstractC6870bu) {
        f28905j.get(abstractC6870bu.mo3851D()).mo2949b().mo2952b(abstractC6870bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Imprint(");
        sb.append("property:");
        Map<String, C7134e> map = this.f28907a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f28908b);
        sb.append(", ");
        sb.append("checksum:");
        String str = this.f28909c;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void write(AbstractC6870bu abstractC6870bu) {
        f28905j.get(abstractC6870bu.mo3851D()).mo2949b().mo2954a(abstractC6870bu, this);
    }
}
