package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6463av;
import com.umeng.analytics.pro.AbstractC6475bc;
import com.umeng.analytics.pro.AbstractC6501bu;
import com.umeng.analytics.pro.AbstractC6511cc;
import com.umeng.analytics.pro.AbstractC6512cd;
import com.umeng.analytics.pro.AbstractC6513ce;
import com.umeng.analytics.pro.AbstractC6514cf;
import com.umeng.analytics.pro.C6460as;
import com.umeng.analytics.pro.C6474bb;
import com.umeng.analytics.pro.C6485bh;
import com.umeng.analytics.pro.C6486bi;
import com.umeng.analytics.pro.C6493bo;
import com.umeng.analytics.pro.C6496bp;
import com.umeng.analytics.pro.C6502bv;
import com.umeng.analytics.pro.C6504bx;
import com.umeng.analytics.pro.C6506bz;
import com.umeng.analytics.pro.C6508ca;
import com.umeng.analytics.pro.C6515cg;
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
public class C6737a implements AbstractC6463av<C6737a, EnumC6743e>, Serializable, Cloneable {

    /* renamed from: e */
    public static final Map<EnumC6743e, C6485bh> f25231e;

    /* renamed from: f */
    private static final long f25232f = 9132678615281394583L;

    /* renamed from: g */
    private static final C6506bz f25233g = new C6506bz("IdJournal");

    /* renamed from: h */
    private static final C6496bp f25234h = new C6496bp("domain", (byte) 11, 1);

    /* renamed from: i */
    private static final C6496bp f25235i = new C6496bp("old_id", (byte) 11, 2);

    /* renamed from: j */
    private static final C6496bp f25236j = new C6496bp("new_id", (byte) 11, 3);

    /* renamed from: k */
    private static final C6496bp f25237k = new C6496bp("ts", (byte) 10, 4);

    /* renamed from: l */
    private static final Map<Class<? extends AbstractC6511cc>, AbstractC6512cd> f25238l;

    /* renamed from: m */
    private static final int f25239m = 0;

    /* renamed from: a */
    public String f25240a;

    /* renamed from: b */
    public String f25241b;

    /* renamed from: c */
    public String f25242c;

    /* renamed from: d */
    public long f25243d;

    /* renamed from: n */
    private byte f25244n;

    /* renamed from: o */
    private EnumC6743e[] f25245o;

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$a */
    /* loaded from: classes.dex */
    public static class C6739a extends AbstractC6513ce<C6737a> {
        private C6739a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6737a c6737a) {
            abstractC6501bu.mo23706j();
            while (true) {
                C6496bp mo23708l = abstractC6501bu.mo23708l();
                byte b = mo23708l.f24229b;
                if (b == 0) {
                    break;
                }
                short s = mo23708l.f24230c;
                if (s == 1) {
                    if (b == 11) {
                        c6737a.f25240a = abstractC6501bu.mo23722z();
                        c6737a.mo24138a(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else if (s == 2) {
                    if (b == 11) {
                        c6737a.f25241b = abstractC6501bu.mo23722z();
                        c6737a.mo24141b(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else if (s != 3) {
                    if (s == 4 && b == 10) {
                        c6737a.f25243d = abstractC6501bu.mo23720x();
                        c6737a.mo24145d(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else {
                    if (b == 11) {
                        c6737a.f25242c = abstractC6501bu.mo23722z();
                        c6737a.mo24144c(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                }
            }
            abstractC6501bu.mo23707k();
            if (c6737a.mo24155m()) {
                c6737a.mo24156n();
                return;
            }
            throw new C6502bv("Required field 'ts' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6737a c6737a) {
            c6737a.mo24156n();
            abstractC6501bu.mo23690a(C6737a.f25233g);
            if (c6737a.f25240a != null) {
                abstractC6501bu.mo23685a(C6737a.f25234h);
                abstractC6501bu.mo23691a(c6737a.f25240a);
                abstractC6501bu.mo23697c();
            }
            if (c6737a.f25241b != null && c6737a.mo24149g()) {
                abstractC6501bu.mo23685a(C6737a.f25235i);
                abstractC6501bu.mo23691a(c6737a.f25241b);
                abstractC6501bu.mo23697c();
            }
            if (c6737a.f25242c != null) {
                abstractC6501bu.mo23685a(C6737a.f25236j);
                abstractC6501bu.mo23691a(c6737a.f25242c);
                abstractC6501bu.mo23697c();
            }
            abstractC6501bu.mo23685a(C6737a.f25237k);
            abstractC6501bu.mo23684a(c6737a.f25243d);
            abstractC6501bu.mo23697c();
            abstractC6501bu.mo23699d();
            abstractC6501bu.mo23696b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$b */
    /* loaded from: classes.dex */
    private static class C6740b implements AbstractC6512cd {
        private C6740b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6739a mo23590b() {
            return new C6739a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$c */
    /* loaded from: classes.dex */
    public static class C6741c extends AbstractC6514cf<C6737a> {
        private C6741c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6737a c6737a) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            c6508ca.mo23691a(c6737a.f25240a);
            c6508ca.mo23691a(c6737a.f25242c);
            c6508ca.mo23684a(c6737a.f25243d);
            BitSet bitSet = new BitSet();
            if (c6737a.mo24149g()) {
                bitSet.set(0);
            }
            c6508ca.mo23737a(bitSet, 1);
            if (c6737a.mo24149g()) {
                c6508ca.mo23691a(c6737a.f25241b);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6737a c6737a) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            c6737a.f25240a = c6508ca.mo23722z();
            c6737a.mo24138a(true);
            c6737a.f25242c = c6508ca.mo23722z();
            c6737a.mo24144c(true);
            c6737a.f25243d = c6508ca.mo23720x();
            c6737a.mo24145d(true);
            if (c6508ca.mo23738b(1).get(0)) {
                c6737a.f25241b = c6508ca.mo23722z();
                c6737a.mo24141b(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$d */
    /* loaded from: classes.dex */
    private static class C6742d implements AbstractC6512cd {
        private C6742d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6741c mo23590b() {
            return new C6741c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$e */
    /* loaded from: classes.dex */
    public enum EnumC6743e implements AbstractC6475bc {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");
        

        /* renamed from: e */
        private static final Map<String, EnumC6743e> f25250e = new HashMap();

        /* renamed from: f */
        private final short f25252f;

        /* renamed from: g */
        private final String f25253g;

        static {
            Iterator it = EnumSet.allOf(EnumC6743e.class).iterator();
            while (it.hasNext()) {
                EnumC6743e enumC6743e = (EnumC6743e) it.next();
                f25250e.put(enumC6743e.mo23595b(), enumC6743e);
            }
        }

        EnumC6743e(short s, String str) {
            this.f25252f = s;
            this.f25253g = str;
        }

        /* renamed from: a */
        public static EnumC6743e m29327a(int i) {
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
        public static EnumC6743e m29328a(String str) {
            return f25250e.get(str);
        }

        /* renamed from: b */
        public static EnumC6743e m29329b(int i) {
            EnumC6743e m29327a = m29327a(i);
            if (m29327a != null) {
                return m29327a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: a */
        public short mo23594a() {
            return this.f25252f;
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: b */
        public String mo23595b() {
            return this.f25253g;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f25238l = hashMap;
        hashMap.put(AbstractC6513ce.class, new C6740b());
        hashMap.put(AbstractC6514cf.class, new C6742d());
        EnumMap enumMap = new EnumMap(EnumC6743e.class);
        enumMap.put((EnumMap) EnumC6743e.DOMAIN, (EnumC6743e) new C6485bh("domain", (byte) 1, new C6486bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6743e.OLD_ID, (EnumC6743e) new C6485bh("old_id", (byte) 2, new C6486bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6743e.NEW_ID, (EnumC6743e) new C6485bh("new_id", (byte) 1, new C6486bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6743e.TS, (EnumC6743e) new C6485bh("ts", (byte) 1, new C6486bi((byte) 10)));
        Map<EnumC6743e, C6485bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f25231e = unmodifiableMap;
        C6485bh.m28349a(C6737a.class, unmodifiableMap);
    }

    public C6737a() {
        this.f25244n = (byte) 0;
        this.f25245o = new EnumC6743e[]{EnumC6743e.OLD_ID};
    }

    public C6737a(C6737a c6737a) {
        this.f25244n = (byte) 0;
        this.f25245o = new EnumC6743e[]{EnumC6743e.OLD_ID};
        this.f25244n = c6737a.f25244n;
        if (c6737a.mo24146d()) {
            this.f25240a = c6737a.f25240a;
        }
        if (c6737a.mo24149g()) {
            this.f25241b = c6737a.f25241b;
        }
        if (c6737a.mo24152j()) {
            this.f25242c = c6737a.f25242c;
        }
        this.f25243d = c6737a.f25243d;
    }

    public C6737a(String str, String str2, long j) {
        this();
        this.f25240a = str;
        this.f25242c = str2;
        this.f25243d = j;
        mo24145d(true);
    }

    /* renamed from: a */
    private void m29285a(ObjectInputStream objectInputStream) {
        try {
            this.f25244n = (byte) 0;
            read(new C6493bo(new C6515cg(objectInputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m29286a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6493bo(new C6515cg(objectOutputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: a */
    public EnumC6743e fieldForId(int i) {
        return EnumC6743e.m29327a(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: a */
    public C6737a deepCopy() {
        return new C6737a(this);
    }

    /* renamed from: a */
    public C6737a mo24136a(long j) {
        this.f25243d = j;
        mo24145d(true);
        return this;
    }

    /* renamed from: a */
    public C6737a mo24137a(String str) {
        this.f25240a = str;
        return this;
    }

    /* renamed from: a */
    public void mo24138a(boolean z) {
        if (!z) {
            this.f25240a = null;
        }
    }

    /* renamed from: b */
    public C6737a mo24139b(String str) {
        this.f25241b = str;
        return this;
    }

    /* renamed from: b */
    public String mo24140b() {
        return this.f25240a;
    }

    /* renamed from: b */
    public void mo24141b(boolean z) {
        if (!z) {
            this.f25241b = null;
        }
    }

    /* renamed from: c */
    public C6737a mo24142c(String str) {
        this.f25242c = str;
        return this;
    }

    /* renamed from: c */
    public void mo24143c() {
        this.f25240a = null;
    }

    /* renamed from: c */
    public void mo24144c(boolean z) {
        if (!z) {
            this.f25242c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void clear() {
        this.f25240a = null;
        this.f25241b = null;
        this.f25242c = null;
        mo24145d(false);
        this.f25243d = 0L;
    }

    /* renamed from: d */
    public void mo24145d(boolean z) {
        this.f25244n = C6460as.m28239a(this.f25244n, 0, z);
    }

    /* renamed from: d */
    public boolean mo24146d() {
        return this.f25240a != null;
    }

    /* renamed from: e */
    public String mo24147e() {
        return this.f25241b;
    }

    /* renamed from: f */
    public void mo24148f() {
        this.f25241b = null;
    }

    /* renamed from: g */
    public boolean mo24149g() {
        return this.f25241b != null;
    }

    /* renamed from: h */
    public String mo24150h() {
        return this.f25242c;
    }

    /* renamed from: i */
    public void mo24151i() {
        this.f25242c = null;
    }

    /* renamed from: j */
    public boolean mo24152j() {
        return this.f25242c != null;
    }

    /* renamed from: k */
    public long mo24153k() {
        return this.f25243d;
    }

    /* renamed from: l */
    public void mo24154l() {
        this.f25244n = C6460as.m28251b(this.f25244n, 0);
    }

    /* renamed from: m */
    public boolean mo24155m() {
        return C6460as.m28247a(this.f25244n, 0);
    }

    /* renamed from: n */
    public void mo24156n() {
        if (this.f25240a == null) {
            throw new C6502bv("Required field 'domain' was not present! Struct: " + toString());
        } else if (this.f25242c != null) {
        } else {
            throw new C6502bv("Required field 'new_id' was not present! Struct: " + toString());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void read(AbstractC6501bu abstractC6501bu) {
        f25238l.get(abstractC6501bu.mo23732D()).mo23590b().mo23588b(abstractC6501bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(");
        sb.append("domain:");
        String str = this.f25240a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (mo24149g()) {
            sb.append(", ");
            sb.append("old_id:");
            String str2 = this.f25241b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("new_id:");
        String str3 = this.f25242c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f25243d);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void write(AbstractC6501bu abstractC6501bu) {
        f25238l.get(abstractC6501bu.mo23732D()).mo23590b().mo23586a(abstractC6501bu, this);
    }
}
