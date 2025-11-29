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
import com.umeng.analytics.pro.C6488bk;
import com.umeng.analytics.pro.C6490bm;
import com.umeng.analytics.pro.C6493bo;
import com.umeng.analytics.pro.C6496bp;
import com.umeng.analytics.pro.C6498br;
import com.umeng.analytics.pro.C6502bv;
import com.umeng.analytics.pro.C6504bx;
import com.umeng.analytics.pro.C6506bz;
import com.umeng.analytics.pro.C6508ca;
import com.umeng.analytics.pro.C6510cb;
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

/* renamed from: com.umeng.commonsdk.statistics.proto.d */
/* loaded from: classes.dex */
public class C6758d implements AbstractC6463av<C6758d, EnumC6764e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC6764e, C6485bh> f25292d;

    /* renamed from: e */
    private static final long f25293e = 2846460275012375038L;

    /* renamed from: f */
    private static final C6506bz f25294f = new C6506bz("Imprint");

    /* renamed from: g */
    private static final C6496bp f25295g = new C6496bp("property", C6510cb.f24267k, 1);

    /* renamed from: h */
    private static final C6496bp f25296h = new C6496bp("version", (byte) 8, 2);

    /* renamed from: i */
    private static final C6496bp f25297i = new C6496bp("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6511cc>, AbstractC6512cd> f25298j;

    /* renamed from: k */
    private static final int f25299k = 0;

    /* renamed from: a */
    public Map<String, C6765e> f25300a;

    /* renamed from: b */
    public int f25301b;

    /* renamed from: c */
    public String f25302c;

    /* renamed from: l */
    private byte f25303l;

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$a */
    /* loaded from: classes.dex */
    public static class C6760a extends AbstractC6513ce<C6758d> {
        private C6760a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6758d c6758d) {
            abstractC6501bu.mo23706j();
            while (true) {
                C6496bp mo23708l = abstractC6501bu.mo23708l();
                byte b = mo23708l.f24229b;
                if (b == 0) {
                    break;
                }
                short s = mo23708l.f24230c;
                if (s == 1) {
                    if (b == 13) {
                        C6498br mo23710n = abstractC6501bu.mo23710n();
                        c6758d.f25300a = new HashMap(mo23710n.f24235c * 2);
                        for (int i = 0; i < mo23710n.f24235c; i++) {
                            String mo23722z = abstractC6501bu.mo23722z();
                            C6765e c6765e = new C6765e();
                            c6765e.read(abstractC6501bu);
                            c6758d.f25300a.put(mo23722z, c6765e);
                        }
                        abstractC6501bu.mo23711o();
                        c6758d.mo24224a(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else if (s != 2) {
                    if (s == 3 && b == 11) {
                        c6758d.f25302c = abstractC6501bu.mo23722z();
                        c6758d.mo24229c(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else {
                    if (b == 8) {
                        c6758d.f25301b = abstractC6501bu.mo23719w();
                        c6758d.mo24227b(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                }
            }
            abstractC6501bu.mo23707k();
            if (c6758d.mo24234h()) {
                c6758d.mo24238l();
                return;
            }
            throw new C6502bv("Required field 'version' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6758d c6758d) {
            c6758d.mo24238l();
            abstractC6501bu.mo23690a(C6758d.f25294f);
            if (c6758d.f25300a != null) {
                abstractC6501bu.mo23685a(C6758d.f25295g);
                abstractC6501bu.mo23687a(new C6498br((byte) 11, (byte) 12, c6758d.f25300a.size()));
                for (Map.Entry<String, C6765e> entry : c6758d.f25300a.entrySet()) {
                    abstractC6501bu.mo23691a(entry.getKey());
                    entry.getValue().write(abstractC6501bu);
                }
                abstractC6501bu.mo23701e();
                abstractC6501bu.mo23697c();
            }
            abstractC6501bu.mo23685a(C6758d.f25296h);
            abstractC6501bu.mo23683a(c6758d.f25301b);
            abstractC6501bu.mo23697c();
            if (c6758d.f25302c != null) {
                abstractC6501bu.mo23685a(C6758d.f25297i);
                abstractC6501bu.mo23691a(c6758d.f25302c);
                abstractC6501bu.mo23697c();
            }
            abstractC6501bu.mo23699d();
            abstractC6501bu.mo23696b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$b */
    /* loaded from: classes.dex */
    private static class C6761b implements AbstractC6512cd {
        private C6761b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6760a mo23590b() {
            return new C6760a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$c */
    /* loaded from: classes.dex */
    public static class C6762c extends AbstractC6514cf<C6758d> {
        private C6762c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6758d c6758d) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            c6508ca.mo23683a(c6758d.f25300a.size());
            for (Map.Entry<String, C6765e> entry : c6758d.f25300a.entrySet()) {
                c6508ca.mo23691a(entry.getKey());
                entry.getValue().write(c6508ca);
            }
            c6508ca.mo23683a(c6758d.f25301b);
            c6508ca.mo23691a(c6758d.f25302c);
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6758d c6758d) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            C6498br c6498br = new C6498br((byte) 11, (byte) 12, c6508ca.mo23719w());
            c6758d.f25300a = new HashMap(c6498br.f24235c * 2);
            for (int i = 0; i < c6498br.f24235c; i++) {
                String mo23722z = c6508ca.mo23722z();
                C6765e c6765e = new C6765e();
                c6765e.read(c6508ca);
                c6758d.f25300a.put(mo23722z, c6765e);
            }
            c6758d.mo24224a(true);
            c6758d.f25301b = c6508ca.mo23719w();
            c6758d.mo24227b(true);
            c6758d.f25302c = c6508ca.mo23722z();
            c6758d.mo24229c(true);
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$d */
    /* loaded from: classes.dex */
    private static class C6763d implements AbstractC6512cd {
        private C6763d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6762c mo23590b() {
            return new C6762c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$e */
    /* loaded from: classes.dex */
    public enum EnumC6764e implements AbstractC6475bc {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        private static final Map<String, EnumC6764e> f25307d = new HashMap();

        /* renamed from: e */
        private final short f25309e;

        /* renamed from: f */
        private final String f25310f;

        static {
            Iterator it = EnumSet.allOf(EnumC6764e.class).iterator();
            while (it.hasNext()) {
                EnumC6764e enumC6764e = (EnumC6764e) it.next();
                f25307d.put(enumC6764e.mo23595b(), enumC6764e);
            }
        }

        EnumC6764e(short s, String str) {
            this.f25309e = s;
            this.f25310f = str;
        }

        /* renamed from: a */
        public static EnumC6764e m29457a(int i) {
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
        public static EnumC6764e m29458a(String str) {
            return f25307d.get(str);
        }

        /* renamed from: b */
        public static EnumC6764e m29459b(int i) {
            EnumC6764e m29457a = m29457a(i);
            if (m29457a != null) {
                return m29457a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: a */
        public short mo23594a() {
            return this.f25309e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: b */
        public String mo23595b() {
            return this.f25310f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f25298j = hashMap;
        hashMap.put(AbstractC6513ce.class, new C6761b());
        hashMap.put(AbstractC6514cf.class, new C6763d());
        EnumMap enumMap = new EnumMap(EnumC6764e.class);
        enumMap.put((EnumMap) EnumC6764e.PROPERTY, (EnumC6764e) new C6485bh("property", (byte) 1, new C6488bk(C6510cb.f24267k, new C6486bi((byte) 11), new C6490bm((byte) 12, C6765e.class))));
        enumMap.put((EnumMap) EnumC6764e.VERSION, (EnumC6764e) new C6485bh("version", (byte) 1, new C6486bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6764e.CHECKSUM, (EnumC6764e) new C6485bh("checksum", (byte) 1, new C6486bi((byte) 11)));
        Map<EnumC6764e, C6485bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f25292d = unmodifiableMap;
        C6485bh.m28349a(C6758d.class, unmodifiableMap);
    }

    public C6758d() {
        this.f25303l = (byte) 0;
    }

    public C6758d(C6758d c6758d) {
        this.f25303l = (byte) 0;
        this.f25303l = c6758d.f25303l;
        if (c6758d.mo24231e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, C6765e> entry : c6758d.f25300a.entrySet()) {
                hashMap.put(entry.getKey(), new C6765e(entry.getValue()));
            }
            this.f25300a = hashMap;
        }
        this.f25301b = c6758d.f25301b;
        if (c6758d.mo24237k()) {
            this.f25302c = c6758d.f25302c;
        }
    }

    public C6758d(Map<String, C6765e> map, int i, String str) {
        this();
        this.f25300a = map;
        this.f25301b = i;
        mo24227b(true);
        this.f25302c = str;
    }

    /* renamed from: a */
    private void m29419a(ObjectInputStream objectInputStream) {
        try {
            this.f25303l = (byte) 0;
            read(new C6493bo(new C6515cg(objectInputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m29420a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6493bo(new C6515cg(objectOutputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: a */
    public C6758d deepCopy() {
        return new C6758d(this);
    }

    /* renamed from: a */
    public C6758d mo24220a(int i) {
        this.f25301b = i;
        mo24227b(true);
        return this;
    }

    /* renamed from: a */
    public C6758d mo24221a(String str) {
        this.f25302c = str;
        return this;
    }

    /* renamed from: a */
    public C6758d mo24222a(Map<String, C6765e> map) {
        this.f25300a = map;
        return this;
    }

    /* renamed from: a */
    public void mo24223a(String str, C6765e c6765e) {
        if (this.f25300a == null) {
            this.f25300a = new HashMap();
        }
        this.f25300a.put(str, c6765e);
    }

    /* renamed from: a */
    public void mo24224a(boolean z) {
        if (!z) {
            this.f25300a = null;
        }
    }

    /* renamed from: b */
    public int mo24225b() {
        Map<String, C6765e> map = this.f25300a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: b */
    public EnumC6764e fieldForId(int i) {
        return EnumC6764e.m29457a(i);
    }

    /* renamed from: b */
    public void mo24227b(boolean z) {
        this.f25303l = C6460as.m28239a(this.f25303l, 0, z);
    }

    /* renamed from: c */
    public Map<String, C6765e> mo24228c() {
        return this.f25300a;
    }

    /* renamed from: c */
    public void mo24229c(boolean z) {
        if (!z) {
            this.f25302c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void clear() {
        this.f25300a = null;
        mo24227b(false);
        this.f25301b = 0;
        this.f25302c = null;
    }

    /* renamed from: d */
    public void mo24230d() {
        this.f25300a = null;
    }

    /* renamed from: e */
    public boolean mo24231e() {
        return this.f25300a != null;
    }

    /* renamed from: f */
    public int mo24232f() {
        return this.f25301b;
    }

    /* renamed from: g */
    public void mo24233g() {
        this.f25303l = C6460as.m28251b(this.f25303l, 0);
    }

    /* renamed from: h */
    public boolean mo24234h() {
        return C6460as.m28247a(this.f25303l, 0);
    }

    /* renamed from: i */
    public String mo24235i() {
        return this.f25302c;
    }

    /* renamed from: j */
    public void mo24236j() {
        this.f25302c = null;
    }

    /* renamed from: k */
    public boolean mo24237k() {
        return this.f25302c != null;
    }

    /* renamed from: l */
    public void mo24238l() {
        if (this.f25300a == null) {
            throw new C6502bv("Required field 'property' was not present! Struct: " + toString());
        } else if (this.f25302c != null) {
        } else {
            throw new C6502bv("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void read(AbstractC6501bu abstractC6501bu) {
        f25298j.get(abstractC6501bu.mo23732D()).mo23590b().mo23588b(abstractC6501bu, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Imprint(");
        sb.append("property:");
        Map<String, C6765e> map = this.f25300a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f25301b);
        sb.append(", ");
        sb.append("checksum:");
        String str = this.f25302c;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void write(AbstractC6501bu abstractC6501bu) {
        f25298j.get(abstractC6501bu.mo23732D()).mo23590b().mo23586a(abstractC6501bu, this);
    }
}
