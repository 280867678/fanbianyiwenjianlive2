package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.umeng.analytics.pro.an */
/* loaded from: classes.dex */
public class C6449an implements AbstractC6463av<C6449an, EnumC6455e>, Serializable, Cloneable {

    /* renamed from: A */
    private static final int f24064A = 2;

    /* renamed from: B */
    private static final int f24065B = 3;

    /* renamed from: k */
    public static final Map<EnumC6455e, C6485bh> f24066k;

    /* renamed from: l */
    private static final long f24067l = 420342210744516016L;

    /* renamed from: m */
    private static final C6506bz f24068m = new C6506bz("UMEnvelope");

    /* renamed from: n */
    private static final C6496bp f24069n = new C6496bp("version", (byte) 11, 1);

    /* renamed from: o */
    private static final C6496bp f24070o = new C6496bp("address", (byte) 11, 2);

    /* renamed from: p */
    private static final C6496bp f24071p = new C6496bp("signature", (byte) 11, 3);

    /* renamed from: q */
    private static final C6496bp f24072q = new C6496bp("serial_num", (byte) 8, 4);

    /* renamed from: r */
    private static final C6496bp f24073r = new C6496bp("ts_secs", (byte) 8, 5);

    /* renamed from: s */
    private static final C6496bp f24074s = new C6496bp("length", (byte) 8, 6);

    /* renamed from: t */
    private static final C6496bp f24075t = new C6496bp("entity", (byte) 11, 7);

    /* renamed from: u */
    private static final C6496bp f24076u = new C6496bp("guid", (byte) 11, 8);

    /* renamed from: v */
    private static final C6496bp f24077v = new C6496bp("checksum", (byte) 11, 9);

    /* renamed from: w */
    private static final C6496bp f24078w = new C6496bp("codex", (byte) 8, 10);

    /* renamed from: x */
    private static final Map<Class<? extends AbstractC6511cc>, AbstractC6512cd> f24079x;

    /* renamed from: y */
    private static final int f24080y = 0;

    /* renamed from: z */
    private static final int f24081z = 1;

    /* renamed from: C */
    private byte f24082C;

    /* renamed from: D */
    private EnumC6455e[] f24083D;

    /* renamed from: a */
    public String f24084a;

    /* renamed from: b */
    public String f24085b;

    /* renamed from: c */
    public String f24086c;

    /* renamed from: d */
    public int f24087d;

    /* renamed from: e */
    public int f24088e;

    /* renamed from: f */
    public int f24089f;

    /* renamed from: g */
    public ByteBuffer f24090g;

    /* renamed from: h */
    public String f24091h;

    /* renamed from: i */
    public String f24092i;

    /* renamed from: j */
    public int f24093j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.an$a */
    /* loaded from: classes.dex */
    public static class C6451a extends AbstractC6513ce<C6449an> {
        private C6451a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6449an c6449an) {
            abstractC6501bu.mo23706j();
            while (true) {
                C6496bp mo23708l = abstractC6501bu.mo23708l();
                byte b = mo23708l.f24229b;
                if (b == 0) {
                    abstractC6501bu.mo23707k();
                    if (!c6449an.mo23568m()) {
                        throw new C6502bv("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    } else if (!c6449an.mo23571p()) {
                        throw new C6502bv("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    } else if (c6449an.mo23575s()) {
                        c6449an.mo23530G();
                        return;
                    } else {
                        throw new C6502bv("Required field 'length' was not found in serialized data! Struct: " + toString());
                    }
                }
                switch (mo23708l.f24230c) {
                    case 1:
                        if (b == 11) {
                            c6449an.f24084a = abstractC6501bu.mo23722z();
                            c6449an.mo23536a(true);
                            continue;
                            abstractC6501bu.mo23709m();
                        }
                        break;
                    case 2:
                        if (b == 11) {
                            c6449an.f24085b = abstractC6501bu.mo23722z();
                            c6449an.mo23540b(true);
                            continue;
                            abstractC6501bu.mo23709m();
                        }
                        break;
                    case 3:
                        if (b == 11) {
                            c6449an.f24086c = abstractC6501bu.mo23722z();
                            c6449an.mo23544c(true);
                            continue;
                            abstractC6501bu.mo23709m();
                        }
                        break;
                    case 4:
                        if (b == 8) {
                            c6449an.f24087d = abstractC6501bu.mo23719w();
                            c6449an.mo23548d(true);
                            continue;
                            abstractC6501bu.mo23709m();
                        }
                        break;
                    case 5:
                        if (b == 8) {
                            c6449an.f24088e = abstractC6501bu.mo23719w();
                            c6449an.mo23554e(true);
                            continue;
                            abstractC6501bu.mo23709m();
                        }
                        break;
                    case 6:
                        if (b == 8) {
                            c6449an.f24089f = abstractC6501bu.mo23719w();
                            c6449an.mo23556f(true);
                            continue;
                            abstractC6501bu.mo23709m();
                        }
                        break;
                    case 7:
                        if (b == 11) {
                            c6449an.f24090g = abstractC6501bu.mo23679A();
                            c6449an.mo23558g(true);
                            continue;
                            abstractC6501bu.mo23709m();
                        }
                        break;
                    case 8:
                        if (b == 11) {
                            c6449an.f24091h = abstractC6501bu.mo23722z();
                            c6449an.mo23561h(true);
                            continue;
                            abstractC6501bu.mo23709m();
                        }
                        break;
                    case 9:
                        if (b == 11) {
                            c6449an.f24092i = abstractC6501bu.mo23722z();
                            c6449an.mo23563i(true);
                            continue;
                            abstractC6501bu.mo23709m();
                        }
                        break;
                    case 10:
                        if (b == 8) {
                            c6449an.f24093j = abstractC6501bu.mo23719w();
                            c6449an.mo23564j(true);
                            continue;
                            abstractC6501bu.mo23709m();
                        }
                        break;
                }
                C6504bx.m28514a(abstractC6501bu, b);
                abstractC6501bu.mo23709m();
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6449an c6449an) {
            c6449an.mo23530G();
            abstractC6501bu.mo23690a(C6449an.f24068m);
            if (c6449an.f24084a != null) {
                abstractC6501bu.mo23685a(C6449an.f24069n);
                abstractC6501bu.mo23691a(c6449an.f24084a);
                abstractC6501bu.mo23697c();
            }
            if (c6449an.f24085b != null) {
                abstractC6501bu.mo23685a(C6449an.f24070o);
                abstractC6501bu.mo23691a(c6449an.f24085b);
                abstractC6501bu.mo23697c();
            }
            if (c6449an.f24086c != null) {
                abstractC6501bu.mo23685a(C6449an.f24071p);
                abstractC6501bu.mo23691a(c6449an.f24086c);
                abstractC6501bu.mo23697c();
            }
            abstractC6501bu.mo23685a(C6449an.f24072q);
            abstractC6501bu.mo23683a(c6449an.f24087d);
            abstractC6501bu.mo23697c();
            abstractC6501bu.mo23685a(C6449an.f24073r);
            abstractC6501bu.mo23683a(c6449an.f24088e);
            abstractC6501bu.mo23697c();
            abstractC6501bu.mo23685a(C6449an.f24074s);
            abstractC6501bu.mo23683a(c6449an.f24089f);
            abstractC6501bu.mo23697c();
            if (c6449an.f24090g != null) {
                abstractC6501bu.mo23685a(C6449an.f24075t);
                abstractC6501bu.mo23692a(c6449an.f24090g);
                abstractC6501bu.mo23697c();
            }
            if (c6449an.f24091h != null) {
                abstractC6501bu.mo23685a(C6449an.f24076u);
                abstractC6501bu.mo23691a(c6449an.f24091h);
                abstractC6501bu.mo23697c();
            }
            if (c6449an.f24092i != null) {
                abstractC6501bu.mo23685a(C6449an.f24077v);
                abstractC6501bu.mo23691a(c6449an.f24092i);
                abstractC6501bu.mo23697c();
            }
            if (c6449an.mo23529F()) {
                abstractC6501bu.mo23685a(C6449an.f24078w);
                abstractC6501bu.mo23683a(c6449an.f24093j);
                abstractC6501bu.mo23697c();
            }
            abstractC6501bu.mo23699d();
            abstractC6501bu.mo23696b();
        }
    }

    /* renamed from: com.umeng.analytics.pro.an$b */
    /* loaded from: classes.dex */
    private static class C6452b implements AbstractC6512cd {
        private C6452b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6451a mo23590b() {
            return new C6451a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.an$c */
    /* loaded from: classes.dex */
    public static class C6453c extends AbstractC6514cf<C6449an> {
        private C6453c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6449an c6449an) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            c6508ca.mo23691a(c6449an.f24084a);
            c6508ca.mo23691a(c6449an.f24085b);
            c6508ca.mo23691a(c6449an.f24086c);
            c6508ca.mo23683a(c6449an.f24087d);
            c6508ca.mo23683a(c6449an.f24088e);
            c6508ca.mo23683a(c6449an.f24089f);
            c6508ca.mo23692a(c6449an.f24090g);
            c6508ca.mo23691a(c6449an.f24091h);
            c6508ca.mo23691a(c6449an.f24092i);
            BitSet bitSet = new BitSet();
            if (c6449an.mo23529F()) {
                bitSet.set(0);
            }
            c6508ca.mo23737a(bitSet, 1);
            if (c6449an.mo23529F()) {
                c6508ca.mo23683a(c6449an.f24093j);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6449an c6449an) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            c6449an.f24084a = c6508ca.mo23722z();
            c6449an.mo23536a(true);
            c6449an.f24085b = c6508ca.mo23722z();
            c6449an.mo23540b(true);
            c6449an.f24086c = c6508ca.mo23722z();
            c6449an.mo23544c(true);
            c6449an.f24087d = c6508ca.mo23719w();
            c6449an.mo23548d(true);
            c6449an.f24088e = c6508ca.mo23719w();
            c6449an.mo23554e(true);
            c6449an.f24089f = c6508ca.mo23719w();
            c6449an.mo23556f(true);
            c6449an.f24090g = c6508ca.mo23679A();
            c6449an.mo23558g(true);
            c6449an.f24091h = c6508ca.mo23722z();
            c6449an.mo23561h(true);
            c6449an.f24092i = c6508ca.mo23722z();
            c6449an.mo23563i(true);
            if (c6508ca.mo23738b(1).get(0)) {
                c6449an.f24093j = c6508ca.mo23719w();
                c6449an.mo23564j(true);
            }
        }
    }

    /* renamed from: com.umeng.analytics.pro.an$d */
    /* loaded from: classes.dex */
    private static class C6454d implements AbstractC6512cd {
        private C6454d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6453c mo23590b() {
            return new C6453c();
        }
    }

    /* renamed from: com.umeng.analytics.pro.an$e */
    /* loaded from: classes.dex */
    public enum EnumC6455e implements AbstractC6475bc {
        VERSION(1, "version"),
        ADDRESS(2, "address"),
        SIGNATURE(3, "signature"),
        SERIAL_NUM(4, "serial_num"),
        TS_SECS(5, "ts_secs"),
        LENGTH(6, "length"),
        ENTITY(7, "entity"),
        GUID(8, "guid"),
        CHECKSUM(9, "checksum"),
        CODEX(10, "codex");
        

        /* renamed from: k */
        private static final Map<String, EnumC6455e> f24104k = new HashMap();

        /* renamed from: l */
        private final short f24106l;

        /* renamed from: m */
        private final String f24107m;

        static {
            Iterator it = EnumSet.allOf(EnumC6455e.class).iterator();
            while (it.hasNext()) {
                EnumC6455e enumC6455e = (EnumC6455e) it.next();
                f24104k.put(enumC6455e.mo23595b(), enumC6455e);
            }
        }

        EnumC6455e(short s, String str) {
            this.f24106l = s;
            this.f24107m = str;
        }

        /* renamed from: a */
        public static EnumC6455e m28211a(int i) {
            switch (i) {
                case 1:
                    return VERSION;
                case 2:
                    return ADDRESS;
                case 3:
                    return SIGNATURE;
                case 4:
                    return SERIAL_NUM;
                case 5:
                    return TS_SECS;
                case 6:
                    return LENGTH;
                case 7:
                    return ENTITY;
                case 8:
                    return GUID;
                case 9:
                    return CHECKSUM;
                case 10:
                    return CODEX;
                default:
                    return null;
            }
        }

        /* renamed from: a */
        public static EnumC6455e m28212a(String str) {
            return f24104k.get(str);
        }

        /* renamed from: b */
        public static EnumC6455e m28213b(int i) {
            EnumC6455e m28211a = m28211a(i);
            if (m28211a != null) {
                return m28211a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: a */
        public short mo23594a() {
            return this.f24106l;
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: b */
        public String mo23595b() {
            return this.f24107m;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f24079x = hashMap;
        hashMap.put(AbstractC6513ce.class, new C6452b());
        hashMap.put(AbstractC6514cf.class, new C6454d());
        EnumMap enumMap = new EnumMap(EnumC6455e.class);
        enumMap.put((EnumMap) EnumC6455e.VERSION, (EnumC6455e) new C6485bh("version", (byte) 1, new C6486bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6455e.ADDRESS, (EnumC6455e) new C6485bh("address", (byte) 1, new C6486bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6455e.SIGNATURE, (EnumC6455e) new C6485bh("signature", (byte) 1, new C6486bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6455e.SERIAL_NUM, (EnumC6455e) new C6485bh("serial_num", (byte) 1, new C6486bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6455e.TS_SECS, (EnumC6455e) new C6485bh("ts_secs", (byte) 1, new C6486bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6455e.LENGTH, (EnumC6455e) new C6485bh("length", (byte) 1, new C6486bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6455e.ENTITY, (EnumC6455e) new C6485bh("entity", (byte) 1, new C6486bi((byte) 11, true)));
        enumMap.put((EnumMap) EnumC6455e.GUID, (EnumC6455e) new C6485bh("guid", (byte) 1, new C6486bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6455e.CHECKSUM, (EnumC6455e) new C6485bh("checksum", (byte) 1, new C6486bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6455e.CODEX, (EnumC6455e) new C6485bh("codex", (byte) 2, new C6486bi((byte) 8)));
        Map<EnumC6455e, C6485bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f24066k = unmodifiableMap;
        C6485bh.m28349a(C6449an.class, unmodifiableMap);
    }

    public C6449an() {
        this.f24082C = (byte) 0;
        this.f24083D = new EnumC6455e[]{EnumC6455e.CODEX};
    }

    public C6449an(C6449an c6449an) {
        this.f24082C = (byte) 0;
        this.f24083D = new EnumC6455e[]{EnumC6455e.CODEX};
        this.f24082C = c6449an.f24082C;
        if (c6449an.mo23549d()) {
            this.f24084a = c6449an.f24084a;
        }
        if (c6449an.mo23559g()) {
            this.f24085b = c6449an.f24085b;
        }
        if (c6449an.mo23565j()) {
            this.f24086c = c6449an.f24086c;
        }
        this.f24087d = c6449an.f24087d;
        this.f24088e = c6449an.f24088e;
        this.f24089f = c6449an.f24089f;
        if (c6449an.mo23580w()) {
            this.f24090g = C6464aw.m28283d(c6449an.f24090g);
        }
        if (c6449an.mo23584z()) {
            this.f24091h = c6449an.f24091h;
        }
        if (c6449an.mo23526C()) {
            this.f24092i = c6449an.f24092i;
        }
        this.f24093j = c6449an.f24093j;
    }

    public C6449an(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f24084a = str;
        this.f24085b = str2;
        this.f24086c = str3;
        this.f24087d = i;
        mo23548d(true);
        this.f24088e = i2;
        mo23554e(true);
        this.f24089f = i3;
        mo23556f(true);
        this.f24090g = byteBuffer;
        this.f24091h = str4;
        this.f24092i = str5;
    }

    /* renamed from: a */
    private void m28142a(ObjectInputStream objectInputStream) {
        try {
            this.f24082C = (byte) 0;
            read(new C6493bo(new C6515cg(objectInputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m28143a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6493bo(new C6515cg(objectOutputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: A */
    public String mo23524A() {
        return this.f24092i;
    }

    /* renamed from: B */
    public void mo23525B() {
        this.f24092i = null;
    }

    /* renamed from: C */
    public boolean mo23526C() {
        return this.f24092i != null;
    }

    /* renamed from: D */
    public int mo23527D() {
        return this.f24093j;
    }

    /* renamed from: E */
    public void mo23528E() {
        this.f24082C = C6460as.m28251b(this.f24082C, 3);
    }

    /* renamed from: F */
    public boolean mo23529F() {
        return C6460as.m28247a(this.f24082C, 3);
    }

    /* renamed from: G */
    public void mo23530G() {
        if (this.f24084a == null) {
            throw new C6502bv("Required field 'version' was not present! Struct: " + toString());
        } else if (this.f24085b == null) {
            throw new C6502bv("Required field 'address' was not present! Struct: " + toString());
        } else if (this.f24086c == null) {
            throw new C6502bv("Required field 'signature' was not present! Struct: " + toString());
        } else if (this.f24090g == null) {
            throw new C6502bv("Required field 'entity' was not present! Struct: " + toString());
        } else if (this.f24091h == null) {
            throw new C6502bv("Required field 'guid' was not present! Struct: " + toString());
        } else if (this.f24092i != null) {
        } else {
            throw new C6502bv("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: a */
    public C6449an deepCopy() {
        return new C6449an(this);
    }

    /* renamed from: a */
    public C6449an mo23532a(int i) {
        this.f24087d = i;
        mo23548d(true);
        return this;
    }

    /* renamed from: a */
    public C6449an mo23533a(String str) {
        this.f24084a = str;
        return this;
    }

    /* renamed from: a */
    public C6449an mo23534a(ByteBuffer byteBuffer) {
        this.f24090g = byteBuffer;
        return this;
    }

    /* renamed from: a */
    public C6449an mo23535a(byte[] bArr) {
        mo23534a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a */
    public void mo23536a(boolean z) {
        if (!z) {
            this.f24084a = null;
        }
    }

    /* renamed from: b */
    public C6449an mo23537b(int i) {
        this.f24088e = i;
        mo23554e(true);
        return this;
    }

    /* renamed from: b */
    public C6449an mo23538b(String str) {
        this.f24085b = str;
        return this;
    }

    /* renamed from: b */
    public String mo23539b() {
        return this.f24084a;
    }

    /* renamed from: b */
    public void mo23540b(boolean z) {
        if (!z) {
            this.f24085b = null;
        }
    }

    /* renamed from: c */
    public C6449an mo23541c(int i) {
        this.f24089f = i;
        mo23556f(true);
        return this;
    }

    /* renamed from: c */
    public C6449an mo23542c(String str) {
        this.f24086c = str;
        return this;
    }

    /* renamed from: c */
    public void mo23543c() {
        this.f24084a = null;
    }

    /* renamed from: c */
    public void mo23544c(boolean z) {
        if (!z) {
            this.f24086c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void clear() {
        this.f24084a = null;
        this.f24085b = null;
        this.f24086c = null;
        mo23548d(false);
        this.f24087d = 0;
        mo23554e(false);
        this.f24088e = 0;
        mo23556f(false);
        this.f24089f = 0;
        this.f24090g = null;
        this.f24091h = null;
        this.f24092i = null;
        mo23564j(false);
        this.f24093j = 0;
    }

    /* renamed from: d */
    public C6449an mo23546d(int i) {
        this.f24093j = i;
        mo23564j(true);
        return this;
    }

    /* renamed from: d */
    public C6449an mo23547d(String str) {
        this.f24091h = str;
        return this;
    }

    /* renamed from: d */
    public void mo23548d(boolean z) {
        this.f24082C = C6460as.m28239a(this.f24082C, 0, z);
    }

    /* renamed from: d */
    public boolean mo23549d() {
        return this.f24084a != null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: e */
    public EnumC6455e fieldForId(int i) {
        return EnumC6455e.m28211a(i);
    }

    /* renamed from: e */
    public C6449an mo23552e(String str) {
        this.f24092i = str;
        return this;
    }

    /* renamed from: e */
    public String mo23553e() {
        return this.f24085b;
    }

    /* renamed from: e */
    public void mo23554e(boolean z) {
        this.f24082C = C6460as.m28239a(this.f24082C, 1, z);
    }

    /* renamed from: f */
    public void mo23555f() {
        this.f24085b = null;
    }

    /* renamed from: f */
    public void mo23556f(boolean z) {
        this.f24082C = C6460as.m28239a(this.f24082C, 2, z);
    }

    /* renamed from: g */
    public void mo23558g(boolean z) {
        if (!z) {
            this.f24090g = null;
        }
    }

    /* renamed from: g */
    public boolean mo23559g() {
        return this.f24085b != null;
    }

    /* renamed from: h */
    public String mo23560h() {
        return this.f24086c;
    }

    /* renamed from: h */
    public void mo23561h(boolean z) {
        if (!z) {
            this.f24091h = null;
        }
    }

    /* renamed from: i */
    public void mo23562i() {
        this.f24086c = null;
    }

    /* renamed from: i */
    public void mo23563i(boolean z) {
        if (!z) {
            this.f24092i = null;
        }
    }

    /* renamed from: j */
    public void mo23564j(boolean z) {
        this.f24082C = C6460as.m28239a(this.f24082C, 3, z);
    }

    /* renamed from: j */
    public boolean mo23565j() {
        return this.f24086c != null;
    }

    /* renamed from: k */
    public int mo23566k() {
        return this.f24087d;
    }

    /* renamed from: l */
    public void mo23567l() {
        this.f24082C = C6460as.m28251b(this.f24082C, 0);
    }

    /* renamed from: m */
    public boolean mo23568m() {
        return C6460as.m28247a(this.f24082C, 0);
    }

    /* renamed from: n */
    public int mo23569n() {
        return this.f24088e;
    }

    /* renamed from: o */
    public void mo23570o() {
        this.f24082C = C6460as.m28251b(this.f24082C, 1);
    }

    /* renamed from: p */
    public boolean mo23571p() {
        return C6460as.m28247a(this.f24082C, 1);
    }

    /* renamed from: q */
    public int mo23572q() {
        return this.f24089f;
    }

    /* renamed from: r */
    public void mo23573r() {
        this.f24082C = C6460as.m28251b(this.f24082C, 2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void read(AbstractC6501bu abstractC6501bu) {
        f24079x.get(abstractC6501bu.mo23732D()).mo23590b().mo23588b(abstractC6501bu, this);
    }

    /* renamed from: s */
    public boolean mo23575s() {
        return C6460as.m28247a(this.f24082C, 2);
    }

    /* renamed from: t */
    public byte[] mo23576t() {
        mo23534a(C6464aw.m28282c(this.f24090g));
        ByteBuffer byteBuffer = this.f24090g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.f24084a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f24085b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.f24086c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.f24087d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.f24088e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f24089f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.f24090g;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            C6464aw.m28278a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.f24091h;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.f24092i;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (mo23529F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.f24093j);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public ByteBuffer mo23578u() {
        return this.f24090g;
    }

    /* renamed from: v */
    public void mo23579v() {
        this.f24090g = null;
    }

    /* renamed from: w */
    public boolean mo23580w() {
        return this.f24090g != null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void write(AbstractC6501bu abstractC6501bu) {
        f24079x.get(abstractC6501bu.mo23732D()).mo23590b().mo23586a(abstractC6501bu, this);
    }

    /* renamed from: x */
    public String mo23582x() {
        return this.f24091h;
    }

    /* renamed from: y */
    public void mo23583y() {
        this.f24091h = null;
    }

    /* renamed from: z */
    public boolean mo23584z() {
        return this.f24091h != null;
    }
}
