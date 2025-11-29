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
/* loaded from: classes2.dex */
public class C6818an implements AbstractC6832av<C6818an, EnumC6824e>, Serializable, Cloneable {

    /* renamed from: A */
    private static final int f26983A = 2;

    /* renamed from: B */
    private static final int f26984B = 3;

    /* renamed from: k */
    public static final Map<EnumC6824e, C6854bh> f26985k;

    /* renamed from: l */
    private static final long f26986l = 420342210744516016L;

    /* renamed from: m */
    private static final C6875bz f26987m = new C6875bz("UMEnvelope");

    /* renamed from: n */
    private static final C6865bp f26988n = new C6865bp("version", (byte) 11, 1);

    /* renamed from: o */
    private static final C6865bp f26989o = new C6865bp("address", (byte) 11, 2);

    /* renamed from: p */
    private static final C6865bp f26990p = new C6865bp("signature", (byte) 11, 3);

    /* renamed from: q */
    private static final C6865bp f26991q = new C6865bp("serial_num", (byte) 8, 4);

    /* renamed from: r */
    private static final C6865bp f26992r = new C6865bp("ts_secs", (byte) 8, 5);

    /* renamed from: s */
    private static final C6865bp f26993s = new C6865bp("length", (byte) 8, 6);

    /* renamed from: t */
    private static final C6865bp f26994t = new C6865bp("entity", (byte) 11, 7);

    /* renamed from: u */
    private static final C6865bp f26995u = new C6865bp("guid", (byte) 11, 8);

    /* renamed from: v */
    private static final C6865bp f26996v = new C6865bp("checksum", (byte) 11, 9);

    /* renamed from: w */
    private static final C6865bp f26997w = new C6865bp("codex", (byte) 8, 10);

    /* renamed from: x */
    private static final Map<Class<? extends AbstractC6880cc>, AbstractC6881cd> f26998x;

    /* renamed from: y */
    private static final int f26999y = 0;

    /* renamed from: z */
    private static final int f27000z = 1;

    /* renamed from: C */
    private byte f27001C;

    /* renamed from: D */
    private EnumC6824e[] f27002D;

    /* renamed from: a */
    public String f27003a;

    /* renamed from: b */
    public String f27004b;

    /* renamed from: c */
    public String f27005c;

    /* renamed from: d */
    public int f27006d;

    /* renamed from: e */
    public int f27007e;

    /* renamed from: f */
    public int f27008f;

    /* renamed from: g */
    public ByteBuffer f27009g;

    /* renamed from: h */
    public String f27010h;

    /* renamed from: i */
    public String f27011i;

    /* renamed from: j */
    public int f27012j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.an$a */
    /* loaded from: classes2.dex */
    public static class C6820a extends AbstractC6882ce<C6818an> {
        private C6820a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C6818an c6818an) {
            abstractC6870bu.mo3873j();
            while (true) {
                C6865bp mo3871l = abstractC6870bu.mo3871l();
                byte b = mo3871l.f27148b;
                if (b == 0) {
                    abstractC6870bu.mo3872k();
                    if (!c6818an.m4066m()) {
                        throw new C6871bv("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    } else if (!c6818an.m4063p()) {
                        throw new C6871bv("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    } else if (c6818an.m4060s()) {
                        c6818an.m4114G();
                        return;
                    } else {
                        throw new C6871bv("Required field 'length' was not found in serialized data! Struct: " + toString());
                    }
                }
                switch (mo3871l.f27149c) {
                    case 1:
                        if (b == 11) {
                            c6818an.f27003a = abstractC6870bu.mo3857z();
                            c6818an.m4096a(true);
                            continue;
                            abstractC6870bu.mo3870m();
                        }
                        break;
                    case 2:
                        if (b == 11) {
                            c6818an.f27004b = abstractC6870bu.mo3857z();
                            c6818an.m4091b(true);
                            continue;
                            abstractC6870bu.mo3870m();
                        }
                        break;
                    case 3:
                        if (b == 11) {
                            c6818an.f27005c = abstractC6870bu.mo3857z();
                            c6818an.m4087c(true);
                            continue;
                            abstractC6870bu.mo3870m();
                        }
                        break;
                    case 4:
                        if (b == 8) {
                            c6818an.f27006d = abstractC6870bu.mo3860w();
                            c6818an.m4083d(true);
                            continue;
                            abstractC6870bu.mo3870m();
                        }
                        break;
                    case 5:
                        if (b == 8) {
                            c6818an.f27007e = abstractC6870bu.mo3860w();
                            c6818an.m4079e(true);
                            continue;
                            abstractC6870bu.mo3870m();
                        }
                        break;
                    case 6:
                        if (b == 8) {
                            c6818an.f27008f = abstractC6870bu.mo3860w();
                            c6818an.m4077f(true);
                            continue;
                            abstractC6870bu.mo3870m();
                        }
                        break;
                    case 7:
                        if (b == 11) {
                            c6818an.f27009g = abstractC6870bu.mo3899A();
                            c6818an.m4075g(true);
                            continue;
                            abstractC6870bu.mo3870m();
                        }
                        break;
                    case 8:
                        if (b == 11) {
                            c6818an.f27010h = abstractC6870bu.mo3857z();
                            c6818an.m4073h(true);
                            continue;
                            abstractC6870bu.mo3870m();
                        }
                        break;
                    case 9:
                        if (b == 11) {
                            c6818an.f27011i = abstractC6870bu.mo3857z();
                            c6818an.m4071i(true);
                            continue;
                            abstractC6870bu.mo3870m();
                        }
                        break;
                    case 10:
                        if (b == 8) {
                            c6818an.f27012j = abstractC6870bu.mo3860w();
                            c6818an.m4069j(true);
                            continue;
                            abstractC6870bu.mo3870m();
                        }
                        break;
                }
                C6873bx.m3854a(abstractC6870bu, b);
                abstractC6870bu.mo3870m();
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C6818an c6818an) {
            c6818an.m4114G();
            abstractC6870bu.mo3886a(C6818an.f26987m);
            if (c6818an.f27003a != null) {
                abstractC6870bu.mo3891a(C6818an.f26988n);
                abstractC6870bu.mo3885a(c6818an.f27003a);
                abstractC6870bu.mo3880c();
            }
            if (c6818an.f27004b != null) {
                abstractC6870bu.mo3891a(C6818an.f26989o);
                abstractC6870bu.mo3885a(c6818an.f27004b);
                abstractC6870bu.mo3880c();
            }
            if (c6818an.f27005c != null) {
                abstractC6870bu.mo3891a(C6818an.f26990p);
                abstractC6870bu.mo3885a(c6818an.f27005c);
                abstractC6870bu.mo3880c();
            }
            abstractC6870bu.mo3891a(C6818an.f26991q);
            abstractC6870bu.mo3893a(c6818an.f27006d);
            abstractC6870bu.mo3880c();
            abstractC6870bu.mo3891a(C6818an.f26992r);
            abstractC6870bu.mo3893a(c6818an.f27007e);
            abstractC6870bu.mo3880c();
            abstractC6870bu.mo3891a(C6818an.f26993s);
            abstractC6870bu.mo3893a(c6818an.f27008f);
            abstractC6870bu.mo3880c();
            if (c6818an.f27009g != null) {
                abstractC6870bu.mo3891a(C6818an.f26994t);
                abstractC6870bu.mo3884a(c6818an.f27009g);
                abstractC6870bu.mo3880c();
            }
            if (c6818an.f27010h != null) {
                abstractC6870bu.mo3891a(C6818an.f26995u);
                abstractC6870bu.mo3885a(c6818an.f27010h);
                abstractC6870bu.mo3880c();
            }
            if (c6818an.f27011i != null) {
                abstractC6870bu.mo3891a(C6818an.f26996v);
                abstractC6870bu.mo3885a(c6818an.f27011i);
                abstractC6870bu.mo3880c();
            }
            if (c6818an.m4115F()) {
                abstractC6870bu.mo3891a(C6818an.f26997w);
                abstractC6870bu.mo3893a(c6818an.f27012j);
                abstractC6870bu.mo3880c();
            }
            abstractC6870bu.mo3879d();
            abstractC6870bu.mo3881b();
        }
    }

    /* renamed from: com.umeng.analytics.pro.an$b */
    /* loaded from: classes2.dex */
    private static class C6821b implements AbstractC6881cd {
        private C6821b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C6820a mo2949b() {
            return new C6820a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.an$c */
    /* loaded from: classes2.dex */
    public static class C6822c extends AbstractC6883cf<C6818an> {
        private C6822c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2954a(AbstractC6870bu abstractC6870bu, C6818an c6818an) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            c6877ca.mo3885a(c6818an.f27003a);
            c6877ca.mo3885a(c6818an.f27004b);
            c6877ca.mo3885a(c6818an.f27005c);
            c6877ca.mo3893a(c6818an.f27006d);
            c6877ca.mo3893a(c6818an.f27007e);
            c6877ca.mo3893a(c6818an.f27008f);
            c6877ca.mo3884a(c6818an.f27009g);
            c6877ca.mo3885a(c6818an.f27010h);
            c6877ca.mo3885a(c6818an.f27011i);
            BitSet bitSet = new BitSet();
            if (c6818an.m4115F()) {
                bitSet.set(0);
            }
            c6877ca.m3850a(bitSet, 1);
            if (c6818an.m4115F()) {
                c6877ca.mo3893a(c6818an.f27012j);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2952b(AbstractC6870bu abstractC6870bu, C6818an c6818an) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            c6818an.f27003a = c6877ca.mo3857z();
            c6818an.m4096a(true);
            c6818an.f27004b = c6877ca.mo3857z();
            c6818an.m4091b(true);
            c6818an.f27005c = c6877ca.mo3857z();
            c6818an.m4087c(true);
            c6818an.f27006d = c6877ca.mo3860w();
            c6818an.m4083d(true);
            c6818an.f27007e = c6877ca.mo3860w();
            c6818an.m4079e(true);
            c6818an.f27008f = c6877ca.mo3860w();
            c6818an.m4077f(true);
            c6818an.f27009g = c6877ca.mo3899A();
            c6818an.m4075g(true);
            c6818an.f27010h = c6877ca.mo3857z();
            c6818an.m4073h(true);
            c6818an.f27011i = c6877ca.mo3857z();
            c6818an.m4071i(true);
            if (c6877ca.m3848b(1).get(0)) {
                c6818an.f27012j = c6877ca.mo3860w();
                c6818an.m4069j(true);
            }
        }
    }

    /* renamed from: com.umeng.analytics.pro.an$d */
    /* loaded from: classes2.dex */
    private static class C6823d implements AbstractC6881cd {
        private C6823d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C6822c mo2949b() {
            return new C6822c();
        }
    }

    /* renamed from: com.umeng.analytics.pro.an$e */
    /* loaded from: classes2.dex */
    public enum EnumC6824e implements AbstractC6844bc {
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
        private static final Map<String, EnumC6824e> f27023k = new HashMap();

        /* renamed from: l */
        private final short f27025l;

        /* renamed from: m */
        private final String f27026m;

        static {
            Iterator it = EnumSet.allOf(EnumC6824e.class).iterator();
            while (it.hasNext()) {
                EnumC6824e enumC6824e = (EnumC6824e) it.next();
                f27023k.put(enumC6824e.mo2945b(), enumC6824e);
            }
        }

        EnumC6824e(short s, String str) {
            this.f27025l = s;
            this.f27026m = str;
        }

        /* renamed from: a */
        public static EnumC6824e m4046a(int i) {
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
        public static EnumC6824e m4045a(String str) {
            return f27023k.get(str);
        }

        /* renamed from: b */
        public static EnumC6824e m4044b(int i) {
            EnumC6824e m4046a = m4046a(i);
            if (m4046a != null) {
                return m4046a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: a */
        public short mo2948a() {
            return this.f27025l;
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: b */
        public String mo2945b() {
            return this.f27026m;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f26998x = hashMap;
        hashMap.put(AbstractC6882ce.class, new C6821b());
        hashMap.put(AbstractC6883cf.class, new C6823d());
        EnumMap enumMap = new EnumMap(EnumC6824e.class);
        enumMap.put((EnumMap) EnumC6824e.VERSION, (EnumC6824e) new C6854bh("version", (byte) 1, new C6855bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6824e.ADDRESS, (EnumC6824e) new C6854bh("address", (byte) 1, new C6855bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6824e.SIGNATURE, (EnumC6824e) new C6854bh("signature", (byte) 1, new C6855bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6824e.SERIAL_NUM, (EnumC6824e) new C6854bh("serial_num", (byte) 1, new C6855bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6824e.TS_SECS, (EnumC6824e) new C6854bh("ts_secs", (byte) 1, new C6855bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6824e.LENGTH, (EnumC6824e) new C6854bh("length", (byte) 1, new C6855bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6824e.ENTITY, (EnumC6824e) new C6854bh("entity", (byte) 1, new C6855bi((byte) 11, true)));
        enumMap.put((EnumMap) EnumC6824e.GUID, (EnumC6824e) new C6854bh("guid", (byte) 1, new C6855bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6824e.CHECKSUM, (EnumC6824e) new C6854bh("checksum", (byte) 1, new C6855bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6824e.CODEX, (EnumC6824e) new C6854bh("codex", (byte) 2, new C6855bi((byte) 8)));
        Map<EnumC6824e, C6854bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f26985k = unmodifiableMap;
        C6854bh.m3931a(C6818an.class, unmodifiableMap);
    }

    public C6818an() {
        this.f27001C = (byte) 0;
        this.f27002D = new EnumC6824e[]{EnumC6824e.CODEX};
    }

    public C6818an(C6818an c6818an) {
        this.f27001C = (byte) 0;
        this.f27002D = new EnumC6824e[]{EnumC6824e.CODEX};
        this.f27001C = c6818an.f27001C;
        if (c6818an.m4086d()) {
            this.f27003a = c6818an.f27003a;
        }
        if (c6818an.m4076g()) {
            this.f27004b = c6818an.f27004b;
        }
        if (c6818an.m4070j()) {
            this.f27005c = c6818an.f27005c;
        }
        this.f27006d = c6818an.f27006d;
        this.f27007e = c6818an.f27007e;
        this.f27008f = c6818an.f27008f;
        if (c6818an.m4056w()) {
            this.f27009g = C6833aw.m3986d(c6818an.f27009g);
        }
        if (c6818an.m4053z()) {
            this.f27010h = c6818an.f27010h;
        }
        if (c6818an.m4118C()) {
            this.f27011i = c6818an.f27011i;
        }
        this.f27012j = c6818an.f27012j;
    }

    public C6818an(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f27003a = str;
        this.f27004b = str2;
        this.f27005c = str3;
        this.f27006d = i;
        m4083d(true);
        this.f27007e = i2;
        m4079e(true);
        this.f27008f = i3;
        m4077f(true);
        this.f27009g = byteBuffer;
        this.f27010h = str4;
        this.f27011i = str5;
    }

    /* renamed from: a */
    private void m4100a(ObjectInputStream objectInputStream) {
        try {
            this.f27001C = (byte) 0;
            read(new C6862bo(new C6884cg(objectInputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m4099a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6862bo(new C6884cg(objectOutputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: A */
    public String m4120A() {
        return this.f27011i;
    }

    /* renamed from: B */
    public void m4119B() {
        this.f27011i = null;
    }

    /* renamed from: C */
    public boolean m4118C() {
        return this.f27011i != null;
    }

    /* renamed from: D */
    public int m4117D() {
        return this.f27012j;
    }

    /* renamed from: E */
    public void m4116E() {
        this.f27001C = C6829as.m4018b(this.f27001C, 3);
    }

    /* renamed from: F */
    public boolean m4115F() {
        return C6829as.m4030a(this.f27001C, 3);
    }

    /* renamed from: G */
    public void m4114G() {
        if (this.f27003a == null) {
            throw new C6871bv("Required field 'version' was not present! Struct: " + toString());
        } else if (this.f27004b == null) {
            throw new C6871bv("Required field 'address' was not present! Struct: " + toString());
        } else if (this.f27005c == null) {
            throw new C6871bv("Required field 'signature' was not present! Struct: " + toString());
        } else if (this.f27009g == null) {
            throw new C6871bv("Required field 'entity' was not present! Struct: " + toString());
        } else if (this.f27010h == null) {
            throw new C6871bv("Required field 'guid' was not present! Struct: " + toString());
        } else if (this.f27011i != null) {
        } else {
            throw new C6871bv("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: a */
    public C6818an deepCopy() {
        return new C6818an(this);
    }

    /* renamed from: a */
    public C6818an m4101a(int i) {
        this.f27006d = i;
        m4083d(true);
        return this;
    }

    /* renamed from: a */
    public C6818an m4098a(String str) {
        this.f27003a = str;
        return this;
    }

    /* renamed from: a */
    public C6818an m4097a(ByteBuffer byteBuffer) {
        this.f27009g = byteBuffer;
        return this;
    }

    /* renamed from: a */
    public C6818an m4095a(byte[] bArr) {
        m4097a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a */
    public void m4096a(boolean z) {
        if (!z) {
            this.f27003a = null;
        }
    }

    /* renamed from: b */
    public C6818an m4093b(int i) {
        this.f27007e = i;
        m4079e(true);
        return this;
    }

    /* renamed from: b */
    public C6818an m4092b(String str) {
        this.f27004b = str;
        return this;
    }

    /* renamed from: b */
    public String m4094b() {
        return this.f27003a;
    }

    /* renamed from: b */
    public void m4091b(boolean z) {
        if (!z) {
            this.f27004b = null;
        }
    }

    /* renamed from: c */
    public C6818an m4089c(int i) {
        this.f27008f = i;
        m4077f(true);
        return this;
    }

    /* renamed from: c */
    public C6818an m4088c(String str) {
        this.f27005c = str;
        return this;
    }

    /* renamed from: c */
    public void m4090c() {
        this.f27003a = null;
    }

    /* renamed from: c */
    public void m4087c(boolean z) {
        if (!z) {
            this.f27005c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void clear() {
        this.f27003a = null;
        this.f27004b = null;
        this.f27005c = null;
        m4083d(false);
        this.f27006d = 0;
        m4079e(false);
        this.f27007e = 0;
        m4077f(false);
        this.f27008f = 0;
        this.f27009g = null;
        this.f27010h = null;
        this.f27011i = null;
        m4069j(false);
        this.f27012j = 0;
    }

    /* renamed from: d */
    public C6818an m4085d(int i) {
        this.f27012j = i;
        m4069j(true);
        return this;
    }

    /* renamed from: d */
    public C6818an m4084d(String str) {
        this.f27010h = str;
        return this;
    }

    /* renamed from: d */
    public void m4083d(boolean z) {
        this.f27001C = C6829as.m4029a(this.f27001C, 0, z);
    }

    /* renamed from: d */
    public boolean m4086d() {
        return this.f27003a != null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    /* renamed from: e */
    public EnumC6824e fieldForId(int i) {
        return EnumC6824e.m4046a(i);
    }

    /* renamed from: e */
    public C6818an m4080e(String str) {
        this.f27011i = str;
        return this;
    }

    /* renamed from: e */
    public String m4082e() {
        return this.f27004b;
    }

    /* renamed from: e */
    public void m4079e(boolean z) {
        this.f27001C = C6829as.m4029a(this.f27001C, 1, z);
    }

    /* renamed from: f */
    public void m4078f() {
        this.f27004b = null;
    }

    /* renamed from: f */
    public void m4077f(boolean z) {
        this.f27001C = C6829as.m4029a(this.f27001C, 2, z);
    }

    /* renamed from: g */
    public void m4075g(boolean z) {
        if (!z) {
            this.f27009g = null;
        }
    }

    /* renamed from: g */
    public boolean m4076g() {
        return this.f27004b != null;
    }

    /* renamed from: h */
    public String m4074h() {
        return this.f27005c;
    }

    /* renamed from: h */
    public void m4073h(boolean z) {
        if (!z) {
            this.f27010h = null;
        }
    }

    /* renamed from: i */
    public void m4072i() {
        this.f27005c = null;
    }

    /* renamed from: i */
    public void m4071i(boolean z) {
        if (!z) {
            this.f27011i = null;
        }
    }

    /* renamed from: j */
    public void m4069j(boolean z) {
        this.f27001C = C6829as.m4029a(this.f27001C, 3, z);
    }

    /* renamed from: j */
    public boolean m4070j() {
        return this.f27005c != null;
    }

    /* renamed from: k */
    public int m4068k() {
        return this.f27006d;
    }

    /* renamed from: l */
    public void m4067l() {
        this.f27001C = C6829as.m4018b(this.f27001C, 0);
    }

    /* renamed from: m */
    public boolean m4066m() {
        return C6829as.m4030a(this.f27001C, 0);
    }

    /* renamed from: n */
    public int m4065n() {
        return this.f27007e;
    }

    /* renamed from: o */
    public void m4064o() {
        this.f27001C = C6829as.m4018b(this.f27001C, 1);
    }

    /* renamed from: p */
    public boolean m4063p() {
        return C6829as.m4030a(this.f27001C, 1);
    }

    /* renamed from: q */
    public int m4062q() {
        return this.f27008f;
    }

    /* renamed from: r */
    public void m4061r() {
        this.f27001C = C6829as.m4018b(this.f27001C, 2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void read(AbstractC6870bu abstractC6870bu) {
        f26998x.get(abstractC6870bu.mo3851D()).mo2949b().mo2952b(abstractC6870bu, this);
    }

    /* renamed from: s */
    public boolean m4060s() {
        return C6829as.m4030a(this.f27001C, 2);
    }

    /* renamed from: t */
    public byte[] m4059t() {
        m4097a(C6833aw.m3987c(this.f27009g));
        ByteBuffer byteBuffer = this.f27009g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.f27003a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f27004b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.f27005c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.f27006d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.f27007e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f27008f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.f27009g;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            C6833aw.m3997a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.f27010h;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.f27011i;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (m4115F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.f27012j);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public ByteBuffer m4058u() {
        return this.f27009g;
    }

    /* renamed from: v */
    public void m4057v() {
        this.f27009g = null;
    }

    /* renamed from: w */
    public boolean m4056w() {
        return this.f27009g != null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void write(AbstractC6870bu abstractC6870bu) {
        f26998x.get(abstractC6870bu.mo3851D()).mo2949b().mo2954a(abstractC6870bu, this);
    }

    /* renamed from: x */
    public String m4055x() {
        return this.f27010h;
    }

    /* renamed from: y */
    public void m4054y() {
        this.f27010h = null;
    }

    /* renamed from: z */
    public boolean m4053z() {
        return this.f27010h != null;
    }
}
