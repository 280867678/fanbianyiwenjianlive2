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
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.statistics.proto.a */
/* loaded from: classes.dex */
public class C6764a implements AbstractC6490av<C6764a, EnumC6770e>, Serializable, Cloneable {

    /* renamed from: e */
    public static final Map<EnumC6770e, C6512bh> f28080e;

    /* renamed from: f */
    private static final long f28081f = 9132678615281394583L;

    /* renamed from: g */
    private static final C6533bz f28082g = new C6533bz("IdJournal");

    /* renamed from: h */
    private static final C6523bp f28083h = new C6523bp("domain", (byte) 11, 1);

    /* renamed from: i */
    private static final C6523bp f28084i = new C6523bp("old_id", (byte) 11, 2);

    /* renamed from: j */
    private static final C6523bp f28085j = new C6523bp("new_id", (byte) 11, 3);

    /* renamed from: k */
    private static final C6523bp f28086k = new C6523bp("ts", (byte) 10, 4);

    /* renamed from: l */
    private static final Map<Class<? extends AbstractC6538cc>, AbstractC6539cd> f28087l;

    /* renamed from: m */
    private static final int f28088m = 0;

    /* renamed from: a */
    public String f28089a;

    /* renamed from: b */
    public String f28090b;

    /* renamed from: c */
    public String f28091c;

    /* renamed from: d */
    public long f28092d;

    /* renamed from: n */
    private byte f28093n;

    /* renamed from: o */
    private EnumC6770e[] f28094o;

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$a */
    /* loaded from: classes.dex */
    public static class C6766a extends AbstractC6540ce<C6764a> {
        private C6766a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6764a c6764a) {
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
                        c6764a.f28089a = abstractC6528bu.mo3728z();
                        c6764a.m2991a(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else if (s == 2) {
                    if (b == 11) {
                        c6764a.f28090b = abstractC6528bu.mo3728z();
                        c6764a.m2988b(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else if (s != 3) {
                    if (s == 4 && b == 10) {
                        c6764a.f28092d = abstractC6528bu.mo3730x();
                        c6764a.m2983d(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else {
                    if (b == 11) {
                        c6764a.f28091c = abstractC6528bu.mo3728z();
                        c6764a.m2985c(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                }
            }
            abstractC6528bu.mo3743k();
            if (c6764a.m2974m()) {
                c6764a.m2973n();
                return;
            }
            throw new C6529bv("Required field 'ts' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6764a c6764a) {
            c6764a.m2973n();
            abstractC6528bu.mo3757a(C6764a.f28082g);
            if (c6764a.f28089a != null) {
                abstractC6528bu.mo3762a(C6764a.f28083h);
                abstractC6528bu.mo3756a(c6764a.f28089a);
                abstractC6528bu.mo3751c();
            }
            if (c6764a.f28090b != null && c6764a.m2980g()) {
                abstractC6528bu.mo3762a(C6764a.f28084i);
                abstractC6528bu.mo3756a(c6764a.f28090b);
                abstractC6528bu.mo3751c();
            }
            if (c6764a.f28091c != null) {
                abstractC6528bu.mo3762a(C6764a.f28085j);
                abstractC6528bu.mo3756a(c6764a.f28091c);
                abstractC6528bu.mo3751c();
            }
            abstractC6528bu.mo3762a(C6764a.f28086k);
            abstractC6528bu.mo3763a(c6764a.f28092d);
            abstractC6528bu.mo3751c();
            abstractC6528bu.mo3750d();
            abstractC6528bu.mo3752b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$b */
    /* loaded from: classes.dex */
    private static class C6767b implements AbstractC6539cd {
        private C6767b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6766a mo2820b() {
            return new C6766a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$c */
    /* loaded from: classes.dex */
    public static class C6768c extends AbstractC6541cf<C6764a> {
        private C6768c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6764a c6764a) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            c6535ca.mo3756a(c6764a.f28089a);
            c6535ca.mo3756a(c6764a.f28091c);
            c6535ca.mo3763a(c6764a.f28092d);
            BitSet bitSet = new BitSet();
            if (c6764a.m2980g()) {
                bitSet.set(0);
            }
            c6535ca.m3721a(bitSet, 1);
            if (c6764a.m2980g()) {
                c6535ca.mo3756a(c6764a.f28090b);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6764a c6764a) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            c6764a.f28089a = c6535ca.mo3728z();
            c6764a.m2991a(true);
            c6764a.f28091c = c6535ca.mo3728z();
            c6764a.m2985c(true);
            c6764a.f28092d = c6535ca.mo3730x();
            c6764a.m2983d(true);
            if (c6535ca.m3719b(1).get(0)) {
                c6764a.f28090b = c6535ca.mo3728z();
                c6764a.m2988b(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$d */
    /* loaded from: classes.dex */
    private static class C6769d implements AbstractC6539cd {
        private C6769d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6768c mo2820b() {
            return new C6768c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$e */
    /* loaded from: classes.dex */
    public enum EnumC6770e implements AbstractC6502bc {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");
        

        /* renamed from: e */
        private static final Map<String, EnumC6770e> f28099e = new HashMap();

        /* renamed from: f */
        private final short f28101f;

        /* renamed from: g */
        private final String f28102g;

        static {
            Iterator it = EnumSet.allOf(EnumC6770e.class).iterator();
            while (it.hasNext()) {
                EnumC6770e enumC6770e = (EnumC6770e) it.next();
                f28099e.put(enumC6770e.mo2816b(), enumC6770e);
            }
        }

        EnumC6770e(short s, String str) {
            this.f28101f = s;
            this.f28102g = str;
        }

        /* renamed from: a */
        public static EnumC6770e m2961a(int i) {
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
        public static EnumC6770e m2960a(String str) {
            return f28099e.get(str);
        }

        /* renamed from: b */
        public static EnumC6770e m2959b(int i) {
            EnumC6770e m2961a = m2961a(i);
            if (m2961a != null) {
                return m2961a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: a */
        public short mo2819a() {
            return this.f28101f;
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: b */
        public String mo2816b() {
            return this.f28102g;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f28087l = hashMap;
        hashMap.put(AbstractC6540ce.class, new C6767b());
        hashMap.put(AbstractC6541cf.class, new C6769d());
        EnumMap enumMap = new EnumMap(EnumC6770e.class);
        enumMap.put((EnumMap) EnumC6770e.DOMAIN, (EnumC6770e) new C6512bh("domain", (byte) 1, new C6513bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6770e.OLD_ID, (EnumC6770e) new C6512bh("old_id", (byte) 2, new C6513bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6770e.NEW_ID, (EnumC6770e) new C6512bh("new_id", (byte) 1, new C6513bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6770e.TS, (EnumC6770e) new C6512bh("ts", (byte) 1, new C6513bi((byte) 10)));
        Map<EnumC6770e, C6512bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f28080e = unmodifiableMap;
        C6512bh.m3802a(C6764a.class, unmodifiableMap);
    }

    public C6764a() {
        this.f28093n = (byte) 0;
        this.f28094o = new EnumC6770e[]{EnumC6770e.OLD_ID};
    }

    public C6764a(C6764a c6764a) {
        this.f28093n = (byte) 0;
        this.f28094o = new EnumC6770e[]{EnumC6770e.OLD_ID};
        this.f28093n = c6764a.f28093n;
        if (c6764a.m2984d()) {
            this.f28089a = c6764a.f28089a;
        }
        if (c6764a.m2980g()) {
            this.f28090b = c6764a.f28090b;
        }
        if (c6764a.m2977j()) {
            this.f28091c = c6764a.f28091c;
        }
        this.f28092d = c6764a.f28092d;
    }

    public C6764a(String str, String str2, long j) {
        this();
        this.f28089a = str;
        this.f28091c = str2;
        this.f28092d = j;
        m2983d(true);
    }

    /* renamed from: a */
    private void m2994a(ObjectInputStream objectInputStream) {
        try {
            this.f28093n = (byte) 0;
            read(new C6520bo(new C6542cg(objectInputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m2993a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6520bo(new C6542cg(objectOutputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: a */
    public EnumC6770e fieldForId(int i) {
        return EnumC6770e.m2961a(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: a */
    public C6764a deepCopy() {
        return new C6764a(this);
    }

    /* renamed from: a */
    public C6764a m2995a(long j) {
        this.f28092d = j;
        m2983d(true);
        return this;
    }

    /* renamed from: a */
    public C6764a m2992a(String str) {
        this.f28089a = str;
        return this;
    }

    /* renamed from: a */
    public void m2991a(boolean z) {
        if (!z) {
            this.f28089a = null;
        }
    }

    /* renamed from: b */
    public C6764a m2989b(String str) {
        this.f28090b = str;
        return this;
    }

    /* renamed from: b */
    public String m2990b() {
        return this.f28089a;
    }

    /* renamed from: b */
    public void m2988b(boolean z) {
        if (!z) {
            this.f28090b = null;
        }
    }

    /* renamed from: c */
    public C6764a m2986c(String str) {
        this.f28091c = str;
        return this;
    }

    /* renamed from: c */
    public void m2987c() {
        this.f28089a = null;
    }

    /* renamed from: c */
    public void m2985c(boolean z) {
        if (!z) {
            this.f28091c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void clear() {
        this.f28089a = null;
        this.f28090b = null;
        this.f28091c = null;
        m2983d(false);
        this.f28092d = 0L;
    }

    /* renamed from: d */
    public void m2983d(boolean z) {
        this.f28093n = C6487as.m3900a(this.f28093n, 0, z);
    }

    /* renamed from: d */
    public boolean m2984d() {
        return this.f28089a != null;
    }

    /* renamed from: e */
    public String m2982e() {
        return this.f28090b;
    }

    /* renamed from: f */
    public void m2981f() {
        this.f28090b = null;
    }

    /* renamed from: g */
    public boolean m2980g() {
        return this.f28090b != null;
    }

    /* renamed from: h */
    public String m2979h() {
        return this.f28091c;
    }

    /* renamed from: i */
    public void m2978i() {
        this.f28091c = null;
    }

    /* renamed from: j */
    public boolean m2977j() {
        return this.f28091c != null;
    }

    /* renamed from: k */
    public long m2976k() {
        return this.f28092d;
    }

    /* renamed from: l */
    public void m2975l() {
        this.f28093n = C6487as.m3889b(this.f28093n, 0);
    }

    /* renamed from: m */
    public boolean m2974m() {
        return C6487as.m3901a(this.f28093n, 0);
    }

    /* renamed from: n */
    public void m2973n() {
        if (this.f28089a == null) {
            throw new C6529bv("Required field 'domain' was not present! Struct: " + toString());
        } else if (this.f28091c != null) {
        } else {
            throw new C6529bv("Required field 'new_id' was not present! Struct: " + toString());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void read(AbstractC6528bu abstractC6528bu) {
        f28087l.get(abstractC6528bu.mo3722D()).mo2820b().mo2823b(abstractC6528bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(");
        sb.append("domain:");
        String str = this.f28089a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (m2980g()) {
            sb.append(", ");
            sb.append("old_id:");
            String str2 = this.f28090b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("new_id:");
        String str3 = this.f28091c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f28092d);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void write(AbstractC6528bu abstractC6528bu) {
        f28087l.get(abstractC6528bu.mo3722D()).mo2820b().mo2825a(abstractC6528bu, this);
    }
}
