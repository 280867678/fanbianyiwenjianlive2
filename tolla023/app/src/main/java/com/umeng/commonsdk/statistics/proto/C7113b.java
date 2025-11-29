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
import com.umeng.analytics.pro.C6862bo;
import com.umeng.analytics.pro.C6865bp;
import com.umeng.analytics.pro.C6871bv;
import com.umeng.analytics.pro.C6873bx;
import com.umeng.analytics.pro.C6875bz;
import com.umeng.analytics.pro.C6877ca;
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

/* renamed from: com.umeng.commonsdk.statistics.proto.b */
/* loaded from: classes2.dex */
public class C7113b implements AbstractC6832av<C7113b, EnumC7119e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC7119e, C6854bh> f28861d;

    /* renamed from: e */
    private static final long f28862e = -6496538196005191531L;

    /* renamed from: f */
    private static final C6875bz f28863f = new C6875bz("IdSnapshot");

    /* renamed from: g */
    private static final C6865bp f28864g = new C6865bp("identity", (byte) 11, 1);

    /* renamed from: h */
    private static final C6865bp f28865h = new C6865bp("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final C6865bp f28866i = new C6865bp("version", (byte) 8, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6880cc>, AbstractC6881cd> f28867j;

    /* renamed from: k */
    private static final int f28868k = 0;

    /* renamed from: l */
    private static final int f28869l = 1;

    /* renamed from: a */
    public String f28870a;

    /* renamed from: b */
    public long f28871b;

    /* renamed from: c */
    public int f28872c;

    /* renamed from: m */
    private byte f28873m;

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$a */
    /* loaded from: classes2.dex */
    public static class C7115a extends AbstractC6882ce<C7113b> {
        private C7115a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C7113b c7113b) {
            abstractC6870bu.mo3873j();
            while (true) {
                C6865bp mo3871l = abstractC6870bu.mo3871l();
                byte b = mo3871l.f27148b;
                if (b == 0) {
                    break;
                }
                short s = mo3871l.f27149c;
                if (s == 1) {
                    if (b == 11) {
                        c7113b.f28870a = abstractC6870bu.mo3857z();
                        c7113b.m3081a(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else if (s != 2) {
                    if (s == 3 && b == 8) {
                        c7113b.f28872c = abstractC6870bu.mo3860w();
                        c7113b.m3076c(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else {
                    if (b == 10) {
                        c7113b.f28871b = abstractC6870bu.mo3859x();
                        c7113b.m3078b(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                }
            }
            abstractC6870bu.mo3872k();
            if (!c7113b.m3072g()) {
                throw new C6871bv("Required field 'ts' was not found in serialized data! Struct: " + toString());
            } else if (c7113b.m3069j()) {
                c7113b.m3068k();
            } else {
                throw new C6871bv("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C7113b c7113b) {
            c7113b.m3068k();
            abstractC6870bu.mo3886a(C7113b.f28863f);
            if (c7113b.f28870a != null) {
                abstractC6870bu.mo3891a(C7113b.f28864g);
                abstractC6870bu.mo3885a(c7113b.f28870a);
                abstractC6870bu.mo3880c();
            }
            abstractC6870bu.mo3891a(C7113b.f28865h);
            abstractC6870bu.mo3892a(c7113b.f28871b);
            abstractC6870bu.mo3880c();
            abstractC6870bu.mo3891a(C7113b.f28866i);
            abstractC6870bu.mo3893a(c7113b.f28872c);
            abstractC6870bu.mo3880c();
            abstractC6870bu.mo3879d();
            abstractC6870bu.mo3881b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$b */
    /* loaded from: classes2.dex */
    private static class C7116b implements AbstractC6881cd {
        private C7116b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7115a mo2949b() {
            return new C7115a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$c */
    /* loaded from: classes2.dex */
    public static class C7117c extends AbstractC6883cf<C7113b> {
        private C7117c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C7113b c7113b) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            c6877ca.mo3885a(c7113b.f28870a);
            c6877ca.mo3892a(c7113b.f28871b);
            c6877ca.mo3893a(c7113b.f28872c);
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C7113b c7113b) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            c7113b.f28870a = c6877ca.mo3857z();
            c7113b.m3081a(true);
            c7113b.f28871b = c6877ca.mo3859x();
            c7113b.m3078b(true);
            c7113b.f28872c = c6877ca.mo3860w();
            c7113b.m3076c(true);
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$d */
    /* loaded from: classes2.dex */
    private static class C7118d implements AbstractC6881cd {
        private C7118d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7117c mo2949b() {
            return new C7117c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$e */
    /* loaded from: classes2.dex */
    public enum EnumC7119e implements AbstractC6844bc {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");
        

        /* renamed from: d */
        private static final Map<String, EnumC7119e> f28877d = new HashMap();

        /* renamed from: e */
        private final short f28879e;

        /* renamed from: f */
        private final String f28880f;

        static {
            Iterator it = EnumSet.allOf(EnumC7119e.class).iterator();
            while (it.hasNext()) {
                EnumC7119e enumC7119e = (EnumC7119e) it.next();
                f28877d.put(enumC7119e.mo2945b(), enumC7119e);
            }
        }

        EnumC7119e(short s, String str) {
            this.f28879e = s;
            this.f28880f = str;
        }

        /* renamed from: a */
        public static EnumC7119e m3057a(int i) {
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
        public static EnumC7119e m3056a(String str) {
            return f28877d.get(str);
        }

        /* renamed from: b */
        public static EnumC7119e m3055b(int i) {
            EnumC7119e m3057a = m3057a(i);
            if (m3057a != null) {
                return m3057a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: a */
        public short mo2948a() {
            return this.f28879e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: b */
        public String mo2945b() {
            return this.f28880f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f28867j = hashMap;
        hashMap.put(AbstractC6882ce.class, new C7116b());
        hashMap.put(AbstractC6883cf.class, new C7118d());
        EnumMap enumMap = new EnumMap(EnumC7119e.class);
        enumMap.put((EnumMap) EnumC7119e.IDENTITY, (EnumC7119e) new C6854bh("identity", (byte) 1, new C6855bi((byte) 11)));
        enumMap.put((EnumMap) EnumC7119e.TS, (EnumC7119e) new C6854bh("ts", (byte) 1, new C6855bi((byte) 10)));
        enumMap.put((EnumMap) EnumC7119e.VERSION, (EnumC7119e) new C6854bh("version", (byte) 1, new C6855bi((byte) 8)));
        Map<EnumC7119e, C6854bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f28861d = unmodifiableMap;
        C6854bh.m3931a(C7113b.class, unmodifiableMap);
    }

    public C7113b() {
        this.f28873m = (byte) 0;
    }

    public C7113b(C7113b c7113b) {
        this.f28873m = (byte) 0;
        this.f28873m = c7113b.f28873m;
        if (c7113b.m3075d()) {
            this.f28870a = c7113b.f28870a;
        }
        this.f28871b = c7113b.f28871b;
        this.f28872c = c7113b.f28872c;
    }

    public C7113b(String str, long j, int i) {
        this();
        this.f28870a = str;
        this.f28871b = j;
        m3078b(true);
        this.f28872c = i;
        m3076c(true);
    }

    /* renamed from: a */
    private void m3084a(ObjectInputStream objectInputStream) {
        try {
            this.f28873m = (byte) 0;
            read(new C6862bo(new C6884cg(objectInputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m3083a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6862bo(new C6884cg(objectOutputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: a */
    public C7113b deepCopy() {
        return new C7113b(this);
    }

    /* renamed from: a */
    public C7113b m3086a(int i) {
        this.f28872c = i;
        m3076c(true);
        return this;
    }

    /* renamed from: a */
    public C7113b m3085a(long j) {
        this.f28871b = j;
        m3078b(true);
        return this;
    }

    /* renamed from: a */
    public C7113b m3082a(String str) {
        this.f28870a = str;
        return this;
    }

    /* renamed from: a */
    public void m3081a(boolean z) {
        if (!z) {
            this.f28870a = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: b */
    public EnumC7119e fieldForId(int i) {
        return EnumC7119e.m3057a(i);
    }

    /* renamed from: b */
    public String m3080b() {
        return this.f28870a;
    }

    /* renamed from: b */
    public void m3078b(boolean z) {
        this.f28873m = C6829as.m4029a(this.f28873m, 0, z);
    }

    /* renamed from: c */
    public void m3077c() {
        this.f28870a = null;
    }

    /* renamed from: c */
    public void m3076c(boolean z) {
        this.f28873m = C6829as.m4029a(this.f28873m, 1, z);
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void clear() {
        this.f28870a = null;
        m3078b(false);
        this.f28871b = 0L;
        m3076c(false);
        this.f28872c = 0;
    }

    /* renamed from: d */
    public boolean m3075d() {
        return this.f28870a != null;
    }

    /* renamed from: e */
    public long m3074e() {
        return this.f28871b;
    }

    /* renamed from: f */
    public void m3073f() {
        this.f28873m = C6829as.m4018b(this.f28873m, 0);
    }

    /* renamed from: g */
    public boolean m3072g() {
        return C6829as.m4030a(this.f28873m, 0);
    }

    /* renamed from: h */
    public int m3071h() {
        return this.f28872c;
    }

    /* renamed from: i */
    public void m3070i() {
        this.f28873m = C6829as.m4018b(this.f28873m, 1);
    }

    /* renamed from: j */
    public boolean m3069j() {
        return C6829as.m4030a(this.f28873m, 1);
    }

    /* renamed from: k */
    public void m3068k() {
        if (this.f28870a != null) {
            return;
        }
        throw new C6871bv("Required field 'identity' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void read(AbstractC6870bu abstractC6870bu) {
        f28867j.get(abstractC6870bu.mo3851D()).mo2949b().mo2952b(abstractC6870bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        String str = this.f28870a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f28871b);
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f28872c);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void write(AbstractC6870bu abstractC6870bu) {
        f28867j.get(abstractC6870bu.mo3851D()).mo2949b().mo2954a(abstractC6870bu, this);
    }
}
