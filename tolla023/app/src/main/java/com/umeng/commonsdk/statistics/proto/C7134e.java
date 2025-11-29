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

/* renamed from: com.umeng.commonsdk.statistics.proto.e */
/* loaded from: classes2.dex */
public class C7134e implements AbstractC6832av<C7134e, EnumC7140e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC7140e, C6854bh> f28918d;

    /* renamed from: e */
    private static final long f28919e = 7501688097813630241L;

    /* renamed from: f */
    private static final C6875bz f28920f = new C6875bz("ImprintValue");

    /* renamed from: g */
    private static final C6865bp f28921g = new C6865bp("value", (byte) 11, 1);

    /* renamed from: h */
    private static final C6865bp f28922h = new C6865bp("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final C6865bp f28923i = new C6865bp("guid", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6880cc>, AbstractC6881cd> f28924j;

    /* renamed from: k */
    private static final int f28925k = 0;

    /* renamed from: a */
    public String f28926a;

    /* renamed from: b */
    public long f28927b;

    /* renamed from: c */
    public String f28928c;

    /* renamed from: l */
    private byte f28929l;

    /* renamed from: m */
    private EnumC7140e[] f28930m;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$a */
    /* loaded from: classes2.dex */
    public static class C7136a extends AbstractC6882ce<C7134e> {
        private C7136a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C7134e c7134e) {
            abstractC6870bu.mo3873j();
            while (true) {
                C6865bp mo3871l = abstractC6870bu.mo3871l();
                byte b = mo3871l.f27148b;
                if (b == 0) {
                    abstractC6870bu.mo3872k();
                    c7134e.m2962k();
                    return;
                }
                short s = mo3871l.f27149c;
                if (s == 1) {
                    if (b == 11) {
                        c7134e.f28926a = abstractC6870bu.mo3857z();
                        c7134e.m2975a(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else if (s != 2) {
                    if (s == 3 && b == 11) {
                        c7134e.f28928c = abstractC6870bu.mo3857z();
                        c7134e.m2970c(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else {
                    if (b == 10) {
                        c7134e.f28927b = abstractC6870bu.mo3859x();
                        c7134e.m2972b(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                }
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C7134e c7134e) {
            c7134e.m2962k();
            abstractC6870bu.mo3886a(C7134e.f28920f);
            if (c7134e.f28926a != null && c7134e.m2969d()) {
                abstractC6870bu.mo3891a(C7134e.f28921g);
                abstractC6870bu.mo3885a(c7134e.f28926a);
                abstractC6870bu.mo3880c();
            }
            if (c7134e.m2966g()) {
                abstractC6870bu.mo3891a(C7134e.f28922h);
                abstractC6870bu.mo3892a(c7134e.f28927b);
                abstractC6870bu.mo3880c();
            }
            if (c7134e.f28928c != null && c7134e.m2963j()) {
                abstractC6870bu.mo3891a(C7134e.f28923i);
                abstractC6870bu.mo3885a(c7134e.f28928c);
                abstractC6870bu.mo3880c();
            }
            abstractC6870bu.mo3879d();
            abstractC6870bu.mo3881b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$b */
    /* loaded from: classes2.dex */
    private static class C7137b implements AbstractC6881cd {
        private C7137b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7136a mo2949b() {
            return new C7136a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$c */
    /* loaded from: classes2.dex */
    public static class C7138c extends AbstractC6883cf<C7134e> {
        private C7138c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C7134e c7134e) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            BitSet bitSet = new BitSet();
            if (c7134e.m2969d()) {
                bitSet.set(0);
            }
            if (c7134e.m2966g()) {
                bitSet.set(1);
            }
            if (c7134e.m2963j()) {
                bitSet.set(2);
            }
            c6877ca.m3850a(bitSet, 3);
            if (c7134e.m2969d()) {
                c6877ca.mo3885a(c7134e.f28926a);
            }
            if (c7134e.m2966g()) {
                c6877ca.mo3892a(c7134e.f28927b);
            }
            if (c7134e.m2963j()) {
                c6877ca.mo3885a(c7134e.f28928c);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C7134e c7134e) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            BitSet m3848b = c6877ca.m3848b(3);
            if (m3848b.get(0)) {
                c7134e.f28926a = c6877ca.mo3857z();
                c7134e.m2975a(true);
            }
            if (m3848b.get(1)) {
                c7134e.f28927b = c6877ca.mo3859x();
                c7134e.m2972b(true);
            }
            if (m3848b.get(2)) {
                c7134e.f28928c = c6877ca.mo3857z();
                c7134e.m2970c(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$d */
    /* loaded from: classes2.dex */
    private static class C7139d implements AbstractC6881cd {
        private C7139d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7138c mo2949b() {
            return new C7138c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$e */
    /* loaded from: classes2.dex */
    public enum EnumC7140e implements AbstractC6844bc {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");
        

        /* renamed from: d */
        private static final Map<String, EnumC7140e> f28934d = new HashMap();

        /* renamed from: e */
        private final short f28936e;

        /* renamed from: f */
        private final String f28937f;

        static {
            Iterator it = EnumSet.allOf(EnumC7140e.class).iterator();
            while (it.hasNext()) {
                EnumC7140e enumC7140e = (EnumC7140e) it.next();
                f28934d.put(enumC7140e.mo2945b(), enumC7140e);
            }
        }

        EnumC7140e(short s, String str) {
            this.f28936e = s;
            this.f28937f = str;
        }

        /* renamed from: a */
        public static EnumC7140e m2947a(int i) {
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
        public static EnumC7140e m2946a(String str) {
            return f28934d.get(str);
        }

        /* renamed from: b */
        public static EnumC7140e m2944b(int i) {
            EnumC7140e m2947a = m2947a(i);
            if (m2947a != null) {
                return m2947a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: a */
        public short mo2948a() {
            return this.f28936e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: b */
        public String mo2945b() {
            return this.f28937f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f28924j = hashMap;
        hashMap.put(AbstractC6882ce.class, new C7137b());
        hashMap.put(AbstractC6883cf.class, new C7139d());
        EnumMap enumMap = new EnumMap(EnumC7140e.class);
        enumMap.put((EnumMap) EnumC7140e.VALUE, (EnumC7140e) new C6854bh("value", (byte) 2, new C6855bi((byte) 11)));
        enumMap.put((EnumMap) EnumC7140e.TS, (EnumC7140e) new C6854bh("ts", (byte) 2, new C6855bi((byte) 10)));
        enumMap.put((EnumMap) EnumC7140e.GUID, (EnumC7140e) new C6854bh("guid", (byte) 2, new C6855bi((byte) 11)));
        Map<EnumC7140e, C6854bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f28918d = unmodifiableMap;
        C6854bh.m3931a(C7134e.class, unmodifiableMap);
    }

    public C7134e() {
        this.f28929l = (byte) 0;
        this.f28930m = new EnumC7140e[]{EnumC7140e.VALUE, EnumC7140e.TS, EnumC7140e.GUID};
    }

    public C7134e(long j, String str) {
        this();
        this.f28927b = j;
        m2972b(true);
        this.f28928c = str;
    }

    public C7134e(C7134e c7134e) {
        this.f28929l = (byte) 0;
        this.f28930m = new EnumC7140e[]{EnumC7140e.VALUE, EnumC7140e.TS, EnumC7140e.GUID};
        this.f28929l = c7134e.f28929l;
        if (c7134e.m2969d()) {
            this.f28926a = c7134e.f28926a;
        }
        this.f28927b = c7134e.f28927b;
        if (c7134e.m2963j()) {
            this.f28928c = c7134e.f28928c;
        }
    }

    /* renamed from: a */
    private void m2978a(ObjectInputStream objectInputStream) {
        try {
            this.f28929l = (byte) 0;
            read(new C6862bo(new C6884cg(objectInputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m2977a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6862bo(new C6884cg(objectOutputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: a */
    public EnumC7140e fieldForId(int i) {
        return EnumC7140e.m2947a(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: a */
    public C7134e deepCopy() {
        return new C7134e(this);
    }

    /* renamed from: a */
    public C7134e m2979a(long j) {
        this.f28927b = j;
        m2972b(true);
        return this;
    }

    /* renamed from: a */
    public C7134e m2976a(String str) {
        this.f28926a = str;
        return this;
    }

    /* renamed from: a */
    public void m2975a(boolean z) {
        if (!z) {
            this.f28926a = null;
        }
    }

    /* renamed from: b */
    public C7134e m2973b(String str) {
        this.f28928c = str;
        return this;
    }

    /* renamed from: b */
    public String m2974b() {
        return this.f28926a;
    }

    /* renamed from: b */
    public void m2972b(boolean z) {
        this.f28929l = C6829as.m4029a(this.f28929l, 0, z);
    }

    /* renamed from: c */
    public void m2971c() {
        this.f28926a = null;
    }

    /* renamed from: c */
    public void m2970c(boolean z) {
        if (!z) {
            this.f28928c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void clear() {
        this.f28926a = null;
        m2972b(false);
        this.f28927b = 0L;
        this.f28928c = null;
    }

    /* renamed from: d */
    public boolean m2969d() {
        return this.f28926a != null;
    }

    /* renamed from: e */
    public long m2968e() {
        return this.f28927b;
    }

    /* renamed from: f */
    public void m2967f() {
        this.f28929l = C6829as.m4018b(this.f28929l, 0);
    }

    /* renamed from: g */
    public boolean m2966g() {
        return C6829as.m4030a(this.f28929l, 0);
    }

    /* renamed from: h */
    public String m2965h() {
        return this.f28928c;
    }

    /* renamed from: i */
    public void m2964i() {
        this.f28928c = null;
    }

    /* renamed from: j */
    public boolean m2963j() {
        return this.f28928c != null;
    }

    /* renamed from: k */
    public void m2962k() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void read(AbstractC6870bu abstractC6870bu) {
        f28924j.get(abstractC6870bu.mo3851D()).mo2949b().mo2952b(abstractC6870bu, this);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (m2969d()) {
            sb.append("value:");
            String str = this.f28926a;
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
        sb.append(this.f28927b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.f28928c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void write(AbstractC6870bu abstractC6870bu) {
        f28924j.get(abstractC6870bu.mo3851D()).mo2949b().mo2954a(abstractC6870bu, this);
    }
}
