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
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.statistics.proto.a */
/* loaded from: classes2.dex */
public class C7106a implements AbstractC6832av<C7106a, EnumC7112e>, Serializable, Cloneable {

    /* renamed from: e */
    public static final Map<EnumC7112e, C6854bh> f28838e;

    /* renamed from: f */
    private static final long f28839f = 9132678615281394583L;

    /* renamed from: g */
    private static final C6875bz f28840g = new C6875bz("IdJournal");

    /* renamed from: h */
    private static final C6865bp f28841h = new C6865bp("domain", (byte) 11, 1);

    /* renamed from: i */
    private static final C6865bp f28842i = new C6865bp("old_id", (byte) 11, 2);

    /* renamed from: j */
    private static final C6865bp f28843j = new C6865bp("new_id", (byte) 11, 3);

    /* renamed from: k */
    private static final C6865bp f28844k = new C6865bp("ts", (byte) 10, 4);

    /* renamed from: l */
    private static final Map<Class<? extends AbstractC6880cc>, AbstractC6881cd> f28845l;

    /* renamed from: m */
    private static final int f28846m = 0;

    /* renamed from: a */
    public String f28847a;

    /* renamed from: b */
    public String f28848b;

    /* renamed from: c */
    public String f28849c;

    /* renamed from: d */
    public long f28850d;

    /* renamed from: n */
    private byte f28851n;

    /* renamed from: o */
    private EnumC7112e[] f28852o;

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$a */
    /* loaded from: classes2.dex */
    public static class C7108a extends AbstractC6882ce<C7106a> {
        private C7108a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C7106a c7106a) {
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
                        c7106a.f28847a = abstractC6870bu.mo3857z();
                        c7106a.m3120a(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else if (s == 2) {
                    if (b == 11) {
                        c7106a.f28848b = abstractC6870bu.mo3857z();
                        c7106a.m3117b(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else if (s != 3) {
                    if (s == 4 && b == 10) {
                        c7106a.f28850d = abstractC6870bu.mo3859x();
                        c7106a.m3112d(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else {
                    if (b == 11) {
                        c7106a.f28849c = abstractC6870bu.mo3857z();
                        c7106a.m3114c(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                }
            }
            abstractC6870bu.mo3872k();
            if (c7106a.m3103m()) {
                c7106a.m3102n();
                return;
            }
            throw new C6871bv("Required field 'ts' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C7106a c7106a) {
            c7106a.m3102n();
            abstractC6870bu.mo3886a(C7106a.f28840g);
            if (c7106a.f28847a != null) {
                abstractC6870bu.mo3891a(C7106a.f28841h);
                abstractC6870bu.mo3885a(c7106a.f28847a);
                abstractC6870bu.mo3880c();
            }
            if (c7106a.f28848b != null && c7106a.m3109g()) {
                abstractC6870bu.mo3891a(C7106a.f28842i);
                abstractC6870bu.mo3885a(c7106a.f28848b);
                abstractC6870bu.mo3880c();
            }
            if (c7106a.f28849c != null) {
                abstractC6870bu.mo3891a(C7106a.f28843j);
                abstractC6870bu.mo3885a(c7106a.f28849c);
                abstractC6870bu.mo3880c();
            }
            abstractC6870bu.mo3891a(C7106a.f28844k);
            abstractC6870bu.mo3892a(c7106a.f28850d);
            abstractC6870bu.mo3880c();
            abstractC6870bu.mo3879d();
            abstractC6870bu.mo3881b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$b */
    /* loaded from: classes2.dex */
    private static class C7109b implements AbstractC6881cd {
        private C7109b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7108a mo2949b() {
            return new C7108a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$c */
    /* loaded from: classes2.dex */
    public static class C7110c extends AbstractC6883cf<C7106a> {
        private C7110c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C7106a c7106a) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            c6877ca.mo3885a(c7106a.f28847a);
            c6877ca.mo3885a(c7106a.f28849c);
            c6877ca.mo3892a(c7106a.f28850d);
            BitSet bitSet = new BitSet();
            if (c7106a.m3109g()) {
                bitSet.set(0);
            }
            c6877ca.m3850a(bitSet, 1);
            if (c7106a.m3109g()) {
                c6877ca.mo3885a(c7106a.f28848b);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C7106a c7106a) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            c7106a.f28847a = c6877ca.mo3857z();
            c7106a.m3120a(true);
            c7106a.f28849c = c6877ca.mo3857z();
            c7106a.m3114c(true);
            c7106a.f28850d = c6877ca.mo3859x();
            c7106a.m3112d(true);
            if (c6877ca.m3848b(1).get(0)) {
                c7106a.f28848b = c6877ca.mo3857z();
                c7106a.m3117b(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$d */
    /* loaded from: classes2.dex */
    private static class C7111d implements AbstractC6881cd {
        private C7111d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7110c mo2949b() {
            return new C7110c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$e */
    /* loaded from: classes2.dex */
    public enum EnumC7112e implements AbstractC6844bc {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");
        

        /* renamed from: e */
        private static final Map<String, EnumC7112e> f28857e = new HashMap();

        /* renamed from: f */
        private final short f28859f;

        /* renamed from: g */
        private final String f28860g;

        static {
            Iterator it = EnumSet.allOf(EnumC7112e.class).iterator();
            while (it.hasNext()) {
                EnumC7112e enumC7112e = (EnumC7112e) it.next();
                f28857e.put(enumC7112e.mo2945b(), enumC7112e);
            }
        }

        EnumC7112e(short s, String str) {
            this.f28859f = s;
            this.f28860g = str;
        }

        /* renamed from: a */
        public static EnumC7112e m3090a(int i) {
            if (i != 1) {
                if (i == 2) {
                    return OLD_ID;
                }
                if (i == 3) {
                    return NEW_ID;
                }
                if (i == 4) {
                    return TS;
                }
                return null;
            }
            return DOMAIN;
        }

        /* renamed from: a */
        public static EnumC7112e m3089a(String str) {
            return f28857e.get(str);
        }

        /* renamed from: b */
        public static EnumC7112e m3088b(int i) {
            EnumC7112e m3090a = m3090a(i);
            if (m3090a != null) {
                return m3090a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: a */
        public short mo2948a() {
            return this.f28859f;
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: b */
        public String mo2945b() {
            return this.f28860g;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f28845l = hashMap;
        hashMap.put(AbstractC6882ce.class, new C7109b());
        hashMap.put(AbstractC6883cf.class, new C7111d());
        EnumMap enumMap = new EnumMap(EnumC7112e.class);
        enumMap.put((EnumMap) EnumC7112e.DOMAIN, (EnumC7112e) new C6854bh("domain", (byte) 1, new C6855bi((byte) 11)));
        enumMap.put((EnumMap) EnumC7112e.OLD_ID, (EnumC7112e) new C6854bh("old_id", (byte) 2, new C6855bi((byte) 11)));
        enumMap.put((EnumMap) EnumC7112e.NEW_ID, (EnumC7112e) new C6854bh("new_id", (byte) 1, new C6855bi((byte) 11)));
        enumMap.put((EnumMap) EnumC7112e.TS, (EnumC7112e) new C6854bh("ts", (byte) 1, new C6855bi((byte) 10)));
        Map<EnumC7112e, C6854bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f28838e = unmodifiableMap;
        C6854bh.m3931a(C7106a.class, unmodifiableMap);
    }

    public C7106a() {
        this.f28851n = (byte) 0;
        this.f28852o = new EnumC7112e[]{EnumC7112e.OLD_ID};
    }

    public C7106a(C7106a c7106a) {
        this.f28851n = (byte) 0;
        this.f28852o = new EnumC7112e[]{EnumC7112e.OLD_ID};
        this.f28851n = c7106a.f28851n;
        if (c7106a.m3113d()) {
            this.f28847a = c7106a.f28847a;
        }
        if (c7106a.m3109g()) {
            this.f28848b = c7106a.f28848b;
        }
        if (c7106a.m3106j()) {
            this.f28849c = c7106a.f28849c;
        }
        this.f28850d = c7106a.f28850d;
    }

    public C7106a(String str, String str2, long j) {
        this();
        this.f28847a = str;
        this.f28849c = str2;
        this.f28850d = j;
        m3112d(true);
    }

    /* renamed from: a */
    private void m3123a(ObjectInputStream objectInputStream) {
        try {
            this.f28851n = (byte) 0;
            read(new C6862bo(new C6884cg(objectInputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m3122a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6862bo(new C6884cg(objectOutputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: a */
    public EnumC7112e fieldForId(int i) {
        return EnumC7112e.m3090a(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: a */
    public C7106a deepCopy() {
        return new C7106a(this);
    }

    /* renamed from: a */
    public C7106a m3124a(long j) {
        this.f28850d = j;
        m3112d(true);
        return this;
    }

    /* renamed from: a */
    public C7106a m3121a(String str) {
        this.f28847a = str;
        return this;
    }

    /* renamed from: a */
    public void m3120a(boolean z) {
        if (!z) {
            this.f28847a = null;
        }
    }

    /* renamed from: b */
    public C7106a m3118b(String str) {
        this.f28848b = str;
        return this;
    }

    /* renamed from: b */
    public String m3119b() {
        return this.f28847a;
    }

    /* renamed from: b */
    public void m3117b(boolean z) {
        if (!z) {
            this.f28848b = null;
        }
    }

    /* renamed from: c */
    public C7106a m3115c(String str) {
        this.f28849c = str;
        return this;
    }

    /* renamed from: c */
    public void m3116c() {
        this.f28847a = null;
    }

    /* renamed from: c */
    public void m3114c(boolean z) {
        if (!z) {
            this.f28849c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void clear() {
        this.f28847a = null;
        this.f28848b = null;
        this.f28849c = null;
        m3112d(false);
        this.f28850d = 0L;
    }

    /* renamed from: d */
    public void m3112d(boolean z) {
        this.f28851n = C6829as.m4029a(this.f28851n, 0, z);
    }

    /* renamed from: d */
    public boolean m3113d() {
        return this.f28847a != null;
    }

    /* renamed from: e */
    public String m3111e() {
        return this.f28848b;
    }

    /* renamed from: f */
    public void m3110f() {
        this.f28848b = null;
    }

    /* renamed from: g */
    public boolean m3109g() {
        return this.f28848b != null;
    }

    /* renamed from: h */
    public String m3108h() {
        return this.f28849c;
    }

    /* renamed from: i */
    public void m3107i() {
        this.f28849c = null;
    }

    /* renamed from: j */
    public boolean m3106j() {
        return this.f28849c != null;
    }

    /* renamed from: k */
    public long m3105k() {
        return this.f28850d;
    }

    /* renamed from: l */
    public void m3104l() {
        this.f28851n = C6829as.m4018b(this.f28851n, 0);
    }

    /* renamed from: m */
    public boolean m3103m() {
        return C6829as.m4030a(this.f28851n, 0);
    }

    /* renamed from: n */
    public void m3102n() {
        if (this.f28847a == null) {
            throw new C6871bv("Required field 'domain' was not present! Struct: " + toString());
        } else if (this.f28849c != null) {
        } else {
            throw new C6871bv("Required field 'new_id' was not present! Struct: " + toString());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void read(AbstractC6870bu abstractC6870bu) {
        f28845l.get(abstractC6870bu.mo3851D()).mo2949b().mo2952b(abstractC6870bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(");
        sb.append("domain:");
        String str = this.f28847a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (m3109g()) {
            sb.append(", ");
            sb.append("old_id:");
            String str2 = this.f28848b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("new_id:");
        String str3 = this.f28849c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f28850d);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void write(AbstractC6870bu abstractC6870bu) {
        f28845l.get(abstractC6870bu.mo3851D()).mo2949b().mo2954a(abstractC6870bu, this);
    }
}
