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
import com.umeng.analytics.pro.C6520bo;
import com.umeng.analytics.pro.C6523bp;
import com.umeng.analytics.pro.C6529bv;
import com.umeng.analytics.pro.C6531bx;
import com.umeng.analytics.pro.C6533bz;
import com.umeng.analytics.pro.C6535ca;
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

/* renamed from: com.umeng.commonsdk.statistics.proto.b */
/* loaded from: classes.dex */
public class C6771b implements AbstractC6490av<C6771b, EnumC6777e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC6777e, C6512bh> f28103d;

    /* renamed from: e */
    private static final long f28104e = -6496538196005191531L;

    /* renamed from: f */
    private static final C6533bz f28105f = new C6533bz("IdSnapshot");

    /* renamed from: g */
    private static final C6523bp f28106g = new C6523bp("identity", (byte) 11, 1);

    /* renamed from: h */
    private static final C6523bp f28107h = new C6523bp("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final C6523bp f28108i = new C6523bp("version", (byte) 8, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6538cc>, AbstractC6539cd> f28109j;

    /* renamed from: k */
    private static final int f28110k = 0;

    /* renamed from: l */
    private static final int f28111l = 1;

    /* renamed from: a */
    public String f28112a;

    /* renamed from: b */
    public long f28113b;

    /* renamed from: c */
    public int f28114c;

    /* renamed from: m */
    private byte f28115m;

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$a */
    /* loaded from: classes.dex */
    public static class C6773a extends AbstractC6540ce<C6771b> {
        private C6773a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6771b c6771b) {
            abstractC6528bu.mo3744j();
            while (true) {
                C6523bp mo3742l = abstractC6528bu.mo3742l();
                byte b = mo3742l.f26390b;
                if (b == 0) {
                    break;
                }
                short s = mo3742l.f26391c;
                if (s == 1) {
                    if (b == 11) {
                        c6771b.f28112a = abstractC6528bu.mo3728z();
                        c6771b.m2952a(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else if (s != 2) {
                    if (s == 3 && b == 8) {
                        c6771b.f28114c = abstractC6528bu.mo3731w();
                        c6771b.m2947c(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else {
                    if (b == 10) {
                        c6771b.f28113b = abstractC6528bu.mo3730x();
                        c6771b.m2949b(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                }
            }
            abstractC6528bu.mo3743k();
            if (!c6771b.m2943g()) {
                throw new C6529bv("Required field 'ts' was not found in serialized data! Struct: " + toString());
            } else if (c6771b.m2940j()) {
                c6771b.m2939k();
            } else {
                throw new C6529bv("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6771b c6771b) {
            c6771b.m2939k();
            abstractC6528bu.mo3757a(C6771b.f28105f);
            if (c6771b.f28112a != null) {
                abstractC6528bu.mo3762a(C6771b.f28106g);
                abstractC6528bu.mo3756a(c6771b.f28112a);
                abstractC6528bu.mo3751c();
            }
            abstractC6528bu.mo3762a(C6771b.f28107h);
            abstractC6528bu.mo3763a(c6771b.f28113b);
            abstractC6528bu.mo3751c();
            abstractC6528bu.mo3762a(C6771b.f28108i);
            abstractC6528bu.mo3764a(c6771b.f28114c);
            abstractC6528bu.mo3751c();
            abstractC6528bu.mo3750d();
            abstractC6528bu.mo3752b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$b */
    /* loaded from: classes.dex */
    private static class C6774b implements AbstractC6539cd {
        private C6774b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6773a mo2820b() {
            return new C6773a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$c */
    /* loaded from: classes.dex */
    public static class C6775c extends AbstractC6541cf<C6771b> {
        private C6775c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6771b c6771b) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            c6535ca.mo3756a(c6771b.f28112a);
            c6535ca.mo3763a(c6771b.f28113b);
            c6535ca.mo3764a(c6771b.f28114c);
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6771b c6771b) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            c6771b.f28112a = c6535ca.mo3728z();
            c6771b.m2952a(true);
            c6771b.f28113b = c6535ca.mo3730x();
            c6771b.m2949b(true);
            c6771b.f28114c = c6535ca.mo3731w();
            c6771b.m2947c(true);
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$d */
    /* loaded from: classes.dex */
    private static class C6776d implements AbstractC6539cd {
        private C6776d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6775c mo2820b() {
            return new C6775c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$e */
    /* loaded from: classes.dex */
    public enum EnumC6777e implements AbstractC6502bc {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");
        

        /* renamed from: d */
        private static final Map<String, EnumC6777e> f28119d = new HashMap();

        /* renamed from: e */
        private final short f28121e;

        /* renamed from: f */
        private final String f28122f;

        static {
            Iterator it = EnumSet.allOf(EnumC6777e.class).iterator();
            while (it.hasNext()) {
                EnumC6777e enumC6777e = (EnumC6777e) it.next();
                f28119d.put(enumC6777e.mo2816b(), enumC6777e);
            }
        }

        EnumC6777e(short s, String str) {
            this.f28121e = s;
            this.f28122f = str;
        }

        /* renamed from: a */
        public static EnumC6777e m2928a(int i) {
            if (i != 1) {
                if (i == 2) {
                    return TS;
                }
                if (i == 3) {
                    return VERSION;
                }
                return null;
            }
            return IDENTITY;
        }

        /* renamed from: a */
        public static EnumC6777e m2927a(String str) {
            return f28119d.get(str);
        }

        /* renamed from: b */
        public static EnumC6777e m2926b(int i) {
            EnumC6777e m2928a = m2928a(i);
            if (m2928a != null) {
                return m2928a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: a */
        public short mo2819a() {
            return this.f28121e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: b */
        public String mo2816b() {
            return this.f28122f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f28109j = hashMap;
        hashMap.put(AbstractC6540ce.class, new C6774b());
        hashMap.put(AbstractC6541cf.class, new C6776d());
        EnumMap enumMap = new EnumMap(EnumC6777e.class);
        enumMap.put((EnumMap) EnumC6777e.IDENTITY, (EnumC6777e) new C6512bh("identity", (byte) 1, new C6513bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6777e.TS, (EnumC6777e) new C6512bh("ts", (byte) 1, new C6513bi((byte) 10)));
        enumMap.put((EnumMap) EnumC6777e.VERSION, (EnumC6777e) new C6512bh("version", (byte) 1, new C6513bi((byte) 8)));
        Map<EnumC6777e, C6512bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f28103d = unmodifiableMap;
        C6512bh.m3802a(C6771b.class, unmodifiableMap);
    }

    public C6771b() {
        this.f28115m = (byte) 0;
    }

    public C6771b(C6771b c6771b) {
        this.f28115m = (byte) 0;
        this.f28115m = c6771b.f28115m;
        if (c6771b.m2946d()) {
            this.f28112a = c6771b.f28112a;
        }
        this.f28113b = c6771b.f28113b;
        this.f28114c = c6771b.f28114c;
    }

    public C6771b(String str, long j, int i) {
        this();
        this.f28112a = str;
        this.f28113b = j;
        m2949b(true);
        this.f28114c = i;
        m2947c(true);
    }

    /* renamed from: a */
    private void m2955a(ObjectInputStream objectInputStream) {
        try {
            this.f28115m = (byte) 0;
            read(new C6520bo(new C6542cg(objectInputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m2954a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6520bo(new C6542cg(objectOutputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: a */
    public C6771b deepCopy() {
        return new C6771b(this);
    }

    /* renamed from: a */
    public C6771b m2957a(int i) {
        this.f28114c = i;
        m2947c(true);
        return this;
    }

    /* renamed from: a */
    public C6771b m2956a(long j) {
        this.f28113b = j;
        m2949b(true);
        return this;
    }

    /* renamed from: a */
    public C6771b m2953a(String str) {
        this.f28112a = str;
        return this;
    }

    /* renamed from: a */
    public void m2952a(boolean z) {
        if (!z) {
            this.f28112a = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: b */
    public EnumC6777e fieldForId(int i) {
        return EnumC6777e.m2928a(i);
    }

    /* renamed from: b */
    public String m2951b() {
        return this.f28112a;
    }

    /* renamed from: b */
    public void m2949b(boolean z) {
        this.f28115m = C6487as.m3900a(this.f28115m, 0, z);
    }

    /* renamed from: c */
    public void m2948c() {
        this.f28112a = null;
    }

    /* renamed from: c */
    public void m2947c(boolean z) {
        this.f28115m = C6487as.m3900a(this.f28115m, 1, z);
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void clear() {
        this.f28112a = null;
        m2949b(false);
        this.f28113b = 0L;
        m2947c(false);
        this.f28114c = 0;
    }

    /* renamed from: d */
    public boolean m2946d() {
        return this.f28112a != null;
    }

    /* renamed from: e */
    public long m2945e() {
        return this.f28113b;
    }

    /* renamed from: f */
    public void m2944f() {
        this.f28115m = C6487as.m3889b(this.f28115m, 0);
    }

    /* renamed from: g */
    public boolean m2943g() {
        return C6487as.m3901a(this.f28115m, 0);
    }

    /* renamed from: h */
    public int m2942h() {
        return this.f28114c;
    }

    /* renamed from: i */
    public void m2941i() {
        this.f28115m = C6487as.m3889b(this.f28115m, 1);
    }

    /* renamed from: j */
    public boolean m2940j() {
        return C6487as.m3901a(this.f28115m, 1);
    }

    /* renamed from: k */
    public void m2939k() {
        if (this.f28112a != null) {
            return;
        }
        throw new C6529bv("Required field 'identity' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void read(AbstractC6528bu abstractC6528bu) {
        f28109j.get(abstractC6528bu.mo3722D()).mo2820b().mo2823b(abstractC6528bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        String str = this.f28112a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f28113b);
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f28114c);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void write(AbstractC6528bu abstractC6528bu) {
        f28109j.get(abstractC6528bu.mo3722D()).mo2820b().mo2825a(abstractC6528bu, this);
    }
}
