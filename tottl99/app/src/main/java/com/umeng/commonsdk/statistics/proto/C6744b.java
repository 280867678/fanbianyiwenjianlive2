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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.statistics.proto.b */
/* loaded from: classes.dex */
public class C6744b implements AbstractC6463av<C6744b, EnumC6750e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC6750e, C6485bh> f25254d;

    /* renamed from: e */
    private static final long f25255e = -6496538196005191531L;

    /* renamed from: f */
    private static final C6506bz f25256f = new C6506bz("IdSnapshot");

    /* renamed from: g */
    private static final C6496bp f25257g = new C6496bp("identity", (byte) 11, 1);

    /* renamed from: h */
    private static final C6496bp f25258h = new C6496bp("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final C6496bp f25259i = new C6496bp("version", (byte) 8, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6511cc>, AbstractC6512cd> f25260j;

    /* renamed from: k */
    private static final int f25261k = 0;

    /* renamed from: l */
    private static final int f25262l = 1;

    /* renamed from: a */
    public String f25263a;

    /* renamed from: b */
    public long f25264b;

    /* renamed from: c */
    public int f25265c;

    /* renamed from: m */
    private byte f25266m;

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$a */
    /* loaded from: classes.dex */
    public static class C6746a extends AbstractC6513ce<C6744b> {
        private C6746a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6744b c6744b) {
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
                        c6744b.f25263a = abstractC6501bu.mo23722z();
                        c6744b.mo24168a(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else if (s != 2) {
                    if (s == 3 && b == 8) {
                        c6744b.f25265c = abstractC6501bu.mo23719w();
                        c6744b.mo24173c(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else {
                    if (b == 10) {
                        c6744b.f25264b = abstractC6501bu.mo23720x();
                        c6744b.mo24171b(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                }
            }
            abstractC6501bu.mo23707k();
            if (!c6744b.mo24177g()) {
                throw new C6502bv("Required field 'ts' was not found in serialized data! Struct: " + toString());
            } else if (c6744b.mo24180j()) {
                c6744b.mo24181k();
            } else {
                throw new C6502bv("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6744b c6744b) {
            c6744b.mo24181k();
            abstractC6501bu.mo23690a(C6744b.f25256f);
            if (c6744b.f25263a != null) {
                abstractC6501bu.mo23685a(C6744b.f25257g);
                abstractC6501bu.mo23691a(c6744b.f25263a);
                abstractC6501bu.mo23697c();
            }
            abstractC6501bu.mo23685a(C6744b.f25258h);
            abstractC6501bu.mo23684a(c6744b.f25264b);
            abstractC6501bu.mo23697c();
            abstractC6501bu.mo23685a(C6744b.f25259i);
            abstractC6501bu.mo23683a(c6744b.f25265c);
            abstractC6501bu.mo23697c();
            abstractC6501bu.mo23699d();
            abstractC6501bu.mo23696b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$b */
    /* loaded from: classes.dex */
    private static class C6747b implements AbstractC6512cd {
        private C6747b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6746a mo23590b() {
            return new C6746a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$c */
    /* loaded from: classes.dex */
    public static class C6748c extends AbstractC6514cf<C6744b> {
        private C6748c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6744b c6744b) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            c6508ca.mo23691a(c6744b.f25263a);
            c6508ca.mo23684a(c6744b.f25264b);
            c6508ca.mo23683a(c6744b.f25265c);
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6744b c6744b) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            c6744b.f25263a = c6508ca.mo23722z();
            c6744b.mo24168a(true);
            c6744b.f25264b = c6508ca.mo23720x();
            c6744b.mo24171b(true);
            c6744b.f25265c = c6508ca.mo23719w();
            c6744b.mo24173c(true);
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$d */
    /* loaded from: classes.dex */
    private static class C6749d implements AbstractC6512cd {
        private C6749d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6748c mo23590b() {
            return new C6748c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$e */
    /* loaded from: classes.dex */
    public enum EnumC6750e implements AbstractC6475bc {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");
        

        /* renamed from: d */
        private static final Map<String, EnumC6750e> f25270d = new HashMap();

        /* renamed from: e */
        private final short f25272e;

        /* renamed from: f */
        private final String f25273f;

        static {
            Iterator it = EnumSet.allOf(EnumC6750e.class).iterator();
            while (it.hasNext()) {
                EnumC6750e enumC6750e = (EnumC6750e) it.next();
                f25270d.put(enumC6750e.mo23595b(), enumC6750e);
            }
        }

        EnumC6750e(short s, String str) {
            this.f25272e = s;
            this.f25273f = str;
        }

        /* renamed from: a */
        public static EnumC6750e m29368a(int i) {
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
        public static EnumC6750e m29369a(String str) {
            return f25270d.get(str);
        }

        /* renamed from: b */
        public static EnumC6750e m29370b(int i) {
            EnumC6750e m29368a = m29368a(i);
            if (m29368a != null) {
                return m29368a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: a */
        public short mo23594a() {
            return this.f25272e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: b */
        public String mo23595b() {
            return this.f25273f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f25260j = hashMap;
        hashMap.put(AbstractC6513ce.class, new C6747b());
        hashMap.put(AbstractC6514cf.class, new C6749d());
        EnumMap enumMap = new EnumMap(EnumC6750e.class);
        enumMap.put((EnumMap) EnumC6750e.IDENTITY, (EnumC6750e) new C6485bh("identity", (byte) 1, new C6486bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6750e.TS, (EnumC6750e) new C6485bh("ts", (byte) 1, new C6486bi((byte) 10)));
        enumMap.put((EnumMap) EnumC6750e.VERSION, (EnumC6750e) new C6485bh("version", (byte) 1, new C6486bi((byte) 8)));
        Map<EnumC6750e, C6485bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f25254d = unmodifiableMap;
        C6485bh.m28349a(C6744b.class, unmodifiableMap);
    }

    public C6744b() {
        this.f25266m = (byte) 0;
    }

    public C6744b(C6744b c6744b) {
        this.f25266m = (byte) 0;
        this.f25266m = c6744b.f25266m;
        if (c6744b.mo24174d()) {
            this.f25263a = c6744b.f25263a;
        }
        this.f25264b = c6744b.f25264b;
        this.f25265c = c6744b.f25265c;
    }

    public C6744b(String str, long j, int i) {
        this();
        this.f25263a = str;
        this.f25264b = j;
        mo24171b(true);
        this.f25265c = i;
        mo24173c(true);
    }

    /* renamed from: a */
    private void m29332a(ObjectInputStream objectInputStream) {
        try {
            this.f25266m = (byte) 0;
            read(new C6493bo(new C6515cg(objectInputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m29333a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6493bo(new C6515cg(objectOutputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: a */
    public C6744b deepCopy() {
        return new C6744b(this);
    }

    /* renamed from: a */
    public C6744b mo24165a(int i) {
        this.f25265c = i;
        mo24173c(true);
        return this;
    }

    /* renamed from: a */
    public C6744b mo24166a(long j) {
        this.f25264b = j;
        mo24171b(true);
        return this;
    }

    /* renamed from: a */
    public C6744b mo24167a(String str) {
        this.f25263a = str;
        return this;
    }

    /* renamed from: a */
    public void mo24168a(boolean z) {
        if (!z) {
            this.f25263a = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: b */
    public EnumC6750e fieldForId(int i) {
        return EnumC6750e.m29368a(i);
    }

    /* renamed from: b */
    public String mo24170b() {
        return this.f25263a;
    }

    /* renamed from: b */
    public void mo24171b(boolean z) {
        this.f25266m = C6460as.m28239a(this.f25266m, 0, z);
    }

    /* renamed from: c */
    public void mo24172c() {
        this.f25263a = null;
    }

    /* renamed from: c */
    public void mo24173c(boolean z) {
        this.f25266m = C6460as.m28239a(this.f25266m, 1, z);
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void clear() {
        this.f25263a = null;
        mo24171b(false);
        this.f25264b = 0L;
        mo24173c(false);
        this.f25265c = 0;
    }

    /* renamed from: d */
    public boolean mo24174d() {
        return this.f25263a != null;
    }

    /* renamed from: e */
    public long mo24175e() {
        return this.f25264b;
    }

    /* renamed from: f */
    public void mo24176f() {
        this.f25266m = C6460as.m28251b(this.f25266m, 0);
    }

    /* renamed from: g */
    public boolean mo24177g() {
        return C6460as.m28247a(this.f25266m, 0);
    }

    /* renamed from: h */
    public int mo24178h() {
        return this.f25265c;
    }

    /* renamed from: i */
    public void mo24179i() {
        this.f25266m = C6460as.m28251b(this.f25266m, 1);
    }

    /* renamed from: j */
    public boolean mo24180j() {
        return C6460as.m28247a(this.f25266m, 1);
    }

    /* renamed from: k */
    public void mo24181k() {
        if (this.f25263a != null) {
            return;
        }
        throw new C6502bv("Required field 'identity' was not present! Struct: " + toString());
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void read(AbstractC6501bu abstractC6501bu) {
        f25260j.get(abstractC6501bu.mo23732D()).mo23590b().mo23588b(abstractC6501bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        String str = this.f25263a;
        if (str == null) {
            str = "null";
        }
        sb.append(str);
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f25264b);
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f25265c);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void write(AbstractC6501bu abstractC6501bu) {
        f25260j.get(abstractC6501bu.mo23732D()).mo23590b().mo23586a(abstractC6501bu, this);
    }
}
