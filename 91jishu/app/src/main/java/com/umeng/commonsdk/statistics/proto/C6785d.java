package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6490av;
import com.umeng.analytics.pro.AbstractC6502bc;
import com.umeng.analytics.pro.AbstractC6528bu;
import com.umeng.analytics.pro.AbstractC6538cc;
import com.umeng.analytics.pro.AbstractC6539cd;
import com.umeng.analytics.pro.AbstractC6540ce;
import com.umeng.analytics.pro.AbstractC6541cf;
import com.umeng.analytics.pro.C6487as;
import com.umeng.analytics.pro.C6501bb;
import com.umeng.analytics.pro.C6512bh;
import com.umeng.analytics.pro.C6513bi;
import com.umeng.analytics.pro.C6515bk;
import com.umeng.analytics.pro.C6517bm;
import com.umeng.analytics.pro.C6520bo;
import com.umeng.analytics.pro.C6523bp;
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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.statistics.proto.d */
/* loaded from: classes.dex */
public class C6785d implements AbstractC6490av<C6785d, EnumC6791e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC6791e, C6512bh> f28141d;

    /* renamed from: e */
    private static final long f28142e = 2846460275012375038L;

    /* renamed from: f */
    private static final C6533bz f28143f = new C6533bz("Imprint");

    /* renamed from: g */
    private static final C6523bp f28144g = new C6523bp("property", C6537cb.f26428k, 1);

    /* renamed from: h */
    private static final C6523bp f28145h = new C6523bp("version", (byte) 8, 2);

    /* renamed from: i */
    private static final C6523bp f28146i = new C6523bp("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6538cc>, AbstractC6539cd> f28147j;

    /* renamed from: k */
    private static final int f28148k = 0;

    /* renamed from: a */
    public Map<String, C6792e> f28149a;

    /* renamed from: b */
    public int f28150b;

    /* renamed from: c */
    public String f28151c;

    /* renamed from: l */
    private byte f28152l;

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$a */
    /* loaded from: classes.dex */
    public static class C6787a extends AbstractC6540ce<C6785d> {
        private C6787a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6785d c6785d) {
            abstractC6528bu.mo3744j();
            while (true) {
                C6523bp mo3742l = abstractC6528bu.mo3742l();
                byte b = mo3742l.f26390b;
                if (b == 0) {
                    break;
                }
                short s = mo3742l.f26391c;
                if (s == 1) {
                    if (b == 13) {
                        C6525br mo3740n = abstractC6528bu.mo3740n();
                        c6785d.f28149a = new HashMap(mo3740n.f26396c * 2);
                        for (int i = 0; i < mo3740n.f26396c; i++) {
                            String mo3728z = abstractC6528bu.mo3728z();
                            C6792e c6792e = new C6792e();
                            c6792e.read(abstractC6528bu);
                            c6785d.f28149a.put(mo3728z, c6792e);
                        }
                        abstractC6528bu.mo3739o();
                        c6785d.m2880a(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else if (s != 2) {
                    if (s == 3 && b == 11) {
                        c6785d.f28151c = abstractC6528bu.mo3728z();
                        c6785d.m2875c(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else {
                    if (b == 8) {
                        c6785d.f28150b = abstractC6528bu.mo3731w();
                        c6785d.m2877b(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                }
            }
            abstractC6528bu.mo3743k();
            if (c6785d.m2870h()) {
                c6785d.m2866l();
                return;
            }
            throw new C6529bv("Required field 'version' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6785d c6785d) {
            c6785d.m2866l();
            abstractC6528bu.mo3757a(C6785d.f28143f);
            if (c6785d.f28149a != null) {
                abstractC6528bu.mo3762a(C6785d.f28144g);
                abstractC6528bu.mo3760a(new C6525br((byte) 11, (byte) 12, c6785d.f28149a.size()));
                for (Map.Entry<String, C6792e> entry : c6785d.f28149a.entrySet()) {
                    abstractC6528bu.mo3756a(entry.getKey());
                    entry.getValue().write(abstractC6528bu);
                }
                abstractC6528bu.mo3749e();
                abstractC6528bu.mo3751c();
            }
            abstractC6528bu.mo3762a(C6785d.f28145h);
            abstractC6528bu.mo3764a(c6785d.f28150b);
            abstractC6528bu.mo3751c();
            if (c6785d.f28151c != null) {
                abstractC6528bu.mo3762a(C6785d.f28146i);
                abstractC6528bu.mo3756a(c6785d.f28151c);
                abstractC6528bu.mo3751c();
            }
            abstractC6528bu.mo3750d();
            abstractC6528bu.mo3752b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$b */
    /* loaded from: classes.dex */
    private static class C6788b implements AbstractC6539cd {
        private C6788b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6787a mo2820b() {
            return new C6787a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$c */
    /* loaded from: classes.dex */
    public static class C6789c extends AbstractC6541cf<C6785d> {
        private C6789c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6785d c6785d) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            c6535ca.mo3764a(c6785d.f28149a.size());
            for (Map.Entry<String, C6792e> entry : c6785d.f28149a.entrySet()) {
                c6535ca.mo3756a(entry.getKey());
                entry.getValue().write(c6535ca);
            }
            c6535ca.mo3764a(c6785d.f28150b);
            c6535ca.mo3756a(c6785d.f28151c);
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6785d c6785d) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            C6525br c6525br = new C6525br((byte) 11, (byte) 12, c6535ca.mo3731w());
            c6785d.f28149a = new HashMap(c6525br.f26396c * 2);
            for (int i = 0; i < c6525br.f26396c; i++) {
                String mo3728z = c6535ca.mo3728z();
                C6792e c6792e = new C6792e();
                c6792e.read(c6535ca);
                c6785d.f28149a.put(mo3728z, c6792e);
            }
            c6785d.m2880a(true);
            c6785d.f28150b = c6535ca.mo3731w();
            c6785d.m2877b(true);
            c6785d.f28151c = c6535ca.mo3728z();
            c6785d.m2875c(true);
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$d */
    /* loaded from: classes.dex */
    private static class C6790d implements AbstractC6539cd {
        private C6790d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6789c mo2820b() {
            return new C6789c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$e */
    /* loaded from: classes.dex */
    public enum EnumC6791e implements AbstractC6502bc {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        private static final Map<String, EnumC6791e> f28156d = new HashMap();

        /* renamed from: e */
        private final short f28158e;

        /* renamed from: f */
        private final String f28159f;

        static {
            Iterator it = EnumSet.allOf(EnumC6791e.class).iterator();
            while (it.hasNext()) {
                EnumC6791e enumC6791e = (EnumC6791e) it.next();
                f28156d.put(enumC6791e.mo2816b(), enumC6791e);
            }
        }

        EnumC6791e(short s, String str) {
            this.f28158e = s;
            this.f28159f = str;
        }

        /* renamed from: a */
        public static EnumC6791e m2855a(int i) {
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
        public static EnumC6791e m2854a(String str) {
            return f28156d.get(str);
        }

        /* renamed from: b */
        public static EnumC6791e m2853b(int i) {
            EnumC6791e m2855a = m2855a(i);
            if (m2855a != null) {
                return m2855a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: a */
        public short mo2819a() {
            return this.f28158e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: b */
        public String mo2816b() {
            return this.f28159f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f28147j = hashMap;
        hashMap.put(AbstractC6540ce.class, new C6788b());
        hashMap.put(AbstractC6541cf.class, new C6790d());
        EnumMap enumMap = new EnumMap(EnumC6791e.class);
        enumMap.put((EnumMap) EnumC6791e.PROPERTY, (EnumC6791e) new C6512bh("property", (byte) 1, new C6515bk(C6537cb.f26428k, new C6513bi((byte) 11), new C6517bm((byte) 12, C6792e.class))));
        enumMap.put((EnumMap) EnumC6791e.VERSION, (EnumC6791e) new C6512bh("version", (byte) 1, new C6513bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6791e.CHECKSUM, (EnumC6791e) new C6512bh("checksum", (byte) 1, new C6513bi((byte) 11)));
        Map<EnumC6791e, C6512bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f28141d = unmodifiableMap;
        C6512bh.m3802a(C6785d.class, unmodifiableMap);
    }

    public C6785d() {
        this.f28152l = (byte) 0;
    }

    public C6785d(C6785d c6785d) {
        this.f28152l = (byte) 0;
        this.f28152l = c6785d.f28152l;
        if (c6785d.m2873e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, C6792e> entry : c6785d.f28149a.entrySet()) {
                hashMap.put(entry.getKey(), new C6792e(entry.getValue()));
            }
            this.f28149a = hashMap;
        }
        this.f28150b = c6785d.f28150b;
        if (c6785d.m2867k()) {
            this.f28151c = c6785d.f28151c;
        }
    }

    public C6785d(Map<String, C6792e> map, int i, String str) {
        this();
        this.f28149a = map;
        this.f28150b = i;
        m2877b(true);
        this.f28151c = str;
    }

    /* renamed from: a */
    private void m2885a(ObjectInputStream objectInputStream) {
        try {
            this.f28152l = (byte) 0;
            read(new C6520bo(new C6542cg(objectInputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m2884a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6520bo(new C6542cg(objectOutputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: a */
    public C6785d deepCopy() {
        return new C6785d(this);
    }

    /* renamed from: a */
    public C6785d m2886a(int i) {
        this.f28150b = i;
        m2877b(true);
        return this;
    }

    /* renamed from: a */
    public C6785d m2883a(String str) {
        this.f28151c = str;
        return this;
    }

    /* renamed from: a */
    public C6785d m2881a(Map<String, C6792e> map) {
        this.f28149a = map;
        return this;
    }

    /* renamed from: a */
    public void m2882a(String str, C6792e c6792e) {
        if (this.f28149a == null) {
            this.f28149a = new HashMap();
        }
        this.f28149a.put(str, c6792e);
    }

    /* renamed from: a */
    public void m2880a(boolean z) {
        if (!z) {
            this.f28149a = null;
        }
    }

    /* renamed from: b */
    public int m2879b() {
        Map<String, C6792e> map = this.f28149a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: b */
    public EnumC6791e fieldForId(int i) {
        return EnumC6791e.m2855a(i);
    }

    /* renamed from: b */
    public void m2877b(boolean z) {
        this.f28152l = C6487as.m3900a(this.f28152l, 0, z);
    }

    /* renamed from: c */
    public Map<String, C6792e> m2876c() {
        return this.f28149a;
    }

    /* renamed from: c */
    public void m2875c(boolean z) {
        if (!z) {
            this.f28151c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void clear() {
        this.f28149a = null;
        m2877b(false);
        this.f28150b = 0;
        this.f28151c = null;
    }

    /* renamed from: d */
    public void m2874d() {
        this.f28149a = null;
    }

    /* renamed from: e */
    public boolean m2873e() {
        return this.f28149a != null;
    }

    /* renamed from: f */
    public int m2872f() {
        return this.f28150b;
    }

    /* renamed from: g */
    public void m2871g() {
        this.f28152l = C6487as.m3889b(this.f28152l, 0);
    }

    /* renamed from: h */
    public boolean m2870h() {
        return C6487as.m3901a(this.f28152l, 0);
    }

    /* renamed from: i */
    public String m2869i() {
        return this.f28151c;
    }

    /* renamed from: j */
    public void m2868j() {
        this.f28151c = null;
    }

    /* renamed from: k */
    public boolean m2867k() {
        return this.f28151c != null;
    }

    /* renamed from: l */
    public void m2866l() {
        if (this.f28149a == null) {
            throw new C6529bv("Required field 'property' was not present! Struct: " + toString());
        } else if (this.f28151c != null) {
        } else {
            throw new C6529bv("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void read(AbstractC6528bu abstractC6528bu) {
        f28147j.get(abstractC6528bu.mo3722D()).mo2820b().mo2823b(abstractC6528bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Imprint(");
        sb.append("property:");
        Map<String, C6792e> map = this.f28149a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f28150b);
        sb.append(", ");
        sb.append("checksum:");
        String str = this.f28151c;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void write(AbstractC6528bu abstractC6528bu) {
        f28147j.get(abstractC6528bu.mo3722D()).mo2820b().mo2825a(abstractC6528bu, this);
    }
}
