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

/* renamed from: com.umeng.commonsdk.statistics.proto.e */
/* loaded from: classes.dex */
public class C6792e implements AbstractC6490av<C6792e, EnumC6798e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC6798e, C6512bh> f28160d;

    /* renamed from: e */
    private static final long f28161e = 7501688097813630241L;

    /* renamed from: f */
    private static final C6533bz f28162f = new C6533bz("ImprintValue");

    /* renamed from: g */
    private static final C6523bp f28163g = new C6523bp("value", (byte) 11, 1);

    /* renamed from: h */
    private static final C6523bp f28164h = new C6523bp("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final C6523bp f28165i = new C6523bp("guid", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6538cc>, AbstractC6539cd> f28166j;

    /* renamed from: k */
    private static final int f28167k = 0;

    /* renamed from: a */
    public String f28168a;

    /* renamed from: b */
    public long f28169b;

    /* renamed from: c */
    public String f28170c;

    /* renamed from: l */
    private byte f28171l;

    /* renamed from: m */
    private EnumC6798e[] f28172m;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$a */
    /* loaded from: classes.dex */
    public static class C6794a extends AbstractC6540ce<C6792e> {
        private C6794a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6792e c6792e) {
            abstractC6528bu.mo3744j();
            while (true) {
                C6523bp mo3742l = abstractC6528bu.mo3742l();
                byte b = mo3742l.f26390b;
                if (b == 0) {
                    abstractC6528bu.mo3743k();
                    c6792e.m2833k();
                    return;
                }
                short s = mo3742l.f26391c;
                if (s == 1) {
                    if (b == 11) {
                        c6792e.f28168a = abstractC6528bu.mo3728z();
                        c6792e.m2846a(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else if (s != 2) {
                    if (s == 3 && b == 11) {
                        c6792e.f28170c = abstractC6528bu.mo3728z();
                        c6792e.m2841c(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else {
                    if (b == 10) {
                        c6792e.f28169b = abstractC6528bu.mo3730x();
                        c6792e.m2843b(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                }
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6792e c6792e) {
            c6792e.m2833k();
            abstractC6528bu.mo3757a(C6792e.f28162f);
            if (c6792e.f28168a != null && c6792e.m2840d()) {
                abstractC6528bu.mo3762a(C6792e.f28163g);
                abstractC6528bu.mo3756a(c6792e.f28168a);
                abstractC6528bu.mo3751c();
            }
            if (c6792e.m2837g()) {
                abstractC6528bu.mo3762a(C6792e.f28164h);
                abstractC6528bu.mo3763a(c6792e.f28169b);
                abstractC6528bu.mo3751c();
            }
            if (c6792e.f28170c != null && c6792e.m2834j()) {
                abstractC6528bu.mo3762a(C6792e.f28165i);
                abstractC6528bu.mo3756a(c6792e.f28170c);
                abstractC6528bu.mo3751c();
            }
            abstractC6528bu.mo3750d();
            abstractC6528bu.mo3752b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$b */
    /* loaded from: classes.dex */
    private static class C6795b implements AbstractC6539cd {
        private C6795b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6794a mo2820b() {
            return new C6794a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$c */
    /* loaded from: classes.dex */
    public static class C6796c extends AbstractC6541cf<C6792e> {
        private C6796c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6792e c6792e) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            BitSet bitSet = new BitSet();
            if (c6792e.m2840d()) {
                bitSet.set(0);
            }
            if (c6792e.m2837g()) {
                bitSet.set(1);
            }
            if (c6792e.m2834j()) {
                bitSet.set(2);
            }
            c6535ca.m3721a(bitSet, 3);
            if (c6792e.m2840d()) {
                c6535ca.mo3756a(c6792e.f28168a);
            }
            if (c6792e.m2837g()) {
                c6535ca.mo3763a(c6792e.f28169b);
            }
            if (c6792e.m2834j()) {
                c6535ca.mo3756a(c6792e.f28170c);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6792e c6792e) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            BitSet m3719b = c6535ca.m3719b(3);
            if (m3719b.get(0)) {
                c6792e.f28168a = c6535ca.mo3728z();
                c6792e.m2846a(true);
            }
            if (m3719b.get(1)) {
                c6792e.f28169b = c6535ca.mo3730x();
                c6792e.m2843b(true);
            }
            if (m3719b.get(2)) {
                c6792e.f28170c = c6535ca.mo3728z();
                c6792e.m2841c(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$d */
    /* loaded from: classes.dex */
    private static class C6797d implements AbstractC6539cd {
        private C6797d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6796c mo2820b() {
            return new C6796c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$e */
    /* loaded from: classes.dex */
    public enum EnumC6798e implements AbstractC6502bc {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");
        

        /* renamed from: d */
        private static final Map<String, EnumC6798e> f28176d = new HashMap();

        /* renamed from: e */
        private final short f28178e;

        /* renamed from: f */
        private final String f28179f;

        static {
            Iterator it = EnumSet.allOf(EnumC6798e.class).iterator();
            while (it.hasNext()) {
                EnumC6798e enumC6798e = (EnumC6798e) it.next();
                f28176d.put(enumC6798e.mo2816b(), enumC6798e);
            }
        }

        EnumC6798e(short s, String str) {
            this.f28178e = s;
            this.f28179f = str;
        }

        /* renamed from: a */
        public static EnumC6798e m2818a(int i) {
            if (i != 1) {
                if (i == 2) {
                    return TS;
                }
                if (i == 3) {
                    return GUID;
                }
                return null;
            }
            return VALUE;
        }

        /* renamed from: a */
        public static EnumC6798e m2817a(String str) {
            return f28176d.get(str);
        }

        /* renamed from: b */
        public static EnumC6798e m2815b(int i) {
            EnumC6798e m2818a = m2818a(i);
            if (m2818a != null) {
                return m2818a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: a */
        public short mo2819a() {
            return this.f28178e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: b */
        public String mo2816b() {
            return this.f28179f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f28166j = hashMap;
        hashMap.put(AbstractC6540ce.class, new C6795b());
        hashMap.put(AbstractC6541cf.class, new C6797d());
        EnumMap enumMap = new EnumMap(EnumC6798e.class);
        enumMap.put((EnumMap) EnumC6798e.VALUE, (EnumC6798e) new C6512bh("value", (byte) 2, new C6513bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6798e.TS, (EnumC6798e) new C6512bh("ts", (byte) 2, new C6513bi((byte) 10)));
        enumMap.put((EnumMap) EnumC6798e.GUID, (EnumC6798e) new C6512bh("guid", (byte) 2, new C6513bi((byte) 11)));
        Map<EnumC6798e, C6512bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f28160d = unmodifiableMap;
        C6512bh.m3802a(C6792e.class, unmodifiableMap);
    }

    public C6792e() {
        this.f28171l = (byte) 0;
        this.f28172m = new EnumC6798e[]{EnumC6798e.VALUE, EnumC6798e.TS, EnumC6798e.GUID};
    }

    public C6792e(long j, String str) {
        this();
        this.f28169b = j;
        m2843b(true);
        this.f28170c = str;
    }

    public C6792e(C6792e c6792e) {
        this.f28171l = (byte) 0;
        this.f28172m = new EnumC6798e[]{EnumC6798e.VALUE, EnumC6798e.TS, EnumC6798e.GUID};
        this.f28171l = c6792e.f28171l;
        if (c6792e.m2840d()) {
            this.f28168a = c6792e.f28168a;
        }
        this.f28169b = c6792e.f28169b;
        if (c6792e.m2834j()) {
            this.f28170c = c6792e.f28170c;
        }
    }

    /* renamed from: a */
    private void m2849a(ObjectInputStream objectInputStream) {
        try {
            this.f28171l = (byte) 0;
            read(new C6520bo(new C6542cg(objectInputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m2848a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6520bo(new C6542cg(objectOutputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: a */
    public EnumC6798e fieldForId(int i) {
        return EnumC6798e.m2818a(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: a */
    public C6792e deepCopy() {
        return new C6792e(this);
    }

    /* renamed from: a */
    public C6792e m2850a(long j) {
        this.f28169b = j;
        m2843b(true);
        return this;
    }

    /* renamed from: a */
    public C6792e m2847a(String str) {
        this.f28168a = str;
        return this;
    }

    /* renamed from: a */
    public void m2846a(boolean z) {
        if (!z) {
            this.f28168a = null;
        }
    }

    /* renamed from: b */
    public C6792e m2844b(String str) {
        this.f28170c = str;
        return this;
    }

    /* renamed from: b */
    public String m2845b() {
        return this.f28168a;
    }

    /* renamed from: b */
    public void m2843b(boolean z) {
        this.f28171l = C6487as.m3900a(this.f28171l, 0, z);
    }

    /* renamed from: c */
    public void m2842c() {
        this.f28168a = null;
    }

    /* renamed from: c */
    public void m2841c(boolean z) {
        if (!z) {
            this.f28170c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void clear() {
        this.f28168a = null;
        m2843b(false);
        this.f28169b = 0L;
        this.f28170c = null;
    }

    /* renamed from: d */
    public boolean m2840d() {
        return this.f28168a != null;
    }

    /* renamed from: e */
    public long m2839e() {
        return this.f28169b;
    }

    /* renamed from: f */
    public void m2838f() {
        this.f28171l = C6487as.m3889b(this.f28171l, 0);
    }

    /* renamed from: g */
    public boolean m2837g() {
        return C6487as.m3901a(this.f28171l, 0);
    }

    /* renamed from: h */
    public String m2836h() {
        return this.f28170c;
    }

    /* renamed from: i */
    public void m2835i() {
        this.f28170c = null;
    }

    /* renamed from: j */
    public boolean m2834j() {
        return this.f28170c != null;
    }

    /* renamed from: k */
    public void m2833k() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void read(AbstractC6528bu abstractC6528bu) {
        f28166j.get(abstractC6528bu.mo3722D()).mo2820b().mo2823b(abstractC6528bu, this);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (m2840d()) {
            sb.append("value:");
            String str = this.f28168a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("ts:");
        sb.append(this.f28169b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.f28170c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void write(AbstractC6528bu abstractC6528bu) {
        f28166j.get(abstractC6528bu.mo3722D()).mo2820b().mo2825a(abstractC6528bu, this);
    }
}
