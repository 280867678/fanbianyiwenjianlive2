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
public class C6476an implements AbstractC6490av<C6476an, EnumC6482e>, Serializable, Cloneable {

    /* renamed from: A */
    private static final int f26225A = 2;

    /* renamed from: B */
    private static final int f26226B = 3;

    /* renamed from: k */
    public static final Map<EnumC6482e, C6512bh> f26227k;

    /* renamed from: l */
    private static final long f26228l = 420342210744516016L;

    /* renamed from: m */
    private static final C6533bz f26229m = new C6533bz("UMEnvelope");

    /* renamed from: n */
    private static final C6523bp f26230n = new C6523bp("version", (byte) 11, 1);

    /* renamed from: o */
    private static final C6523bp f26231o = new C6523bp("address", (byte) 11, 2);

    /* renamed from: p */
    private static final C6523bp f26232p = new C6523bp("signature", (byte) 11, 3);

    /* renamed from: q */
    private static final C6523bp f26233q = new C6523bp("serial_num", (byte) 8, 4);

    /* renamed from: r */
    private static final C6523bp f26234r = new C6523bp("ts_secs", (byte) 8, 5);

    /* renamed from: s */
    private static final C6523bp f26235s = new C6523bp("length", (byte) 8, 6);

    /* renamed from: t */
    private static final C6523bp f26236t = new C6523bp("entity", (byte) 11, 7);

    /* renamed from: u */
    private static final C6523bp f26237u = new C6523bp("guid", (byte) 11, 8);

    /* renamed from: v */
    private static final C6523bp f26238v = new C6523bp("checksum", (byte) 11, 9);

    /* renamed from: w */
    private static final C6523bp f26239w = new C6523bp("codex", (byte) 8, 10);

    /* renamed from: x */
    private static final Map<Class<? extends AbstractC6538cc>, AbstractC6539cd> f26240x;

    /* renamed from: y */
    private static final int f26241y = 0;

    /* renamed from: z */
    private static final int f26242z = 1;

    /* renamed from: C */
    private byte f26243C;

    /* renamed from: D */
    private EnumC6482e[] f26244D;

    /* renamed from: a */
    public String f26245a;

    /* renamed from: b */
    public String f26246b;

    /* renamed from: c */
    public String f26247c;

    /* renamed from: d */
    public int f26248d;

    /* renamed from: e */
    public int f26249e;

    /* renamed from: f */
    public int f26250f;

    /* renamed from: g */
    public ByteBuffer f26251g;

    /* renamed from: h */
    public String f26252h;

    /* renamed from: i */
    public String f26253i;

    /* renamed from: j */
    public int f26254j;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.an$a */
    /* loaded from: classes.dex */
    public static class C6478a extends AbstractC6540ce<C6476an> {
        private C6478a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6476an c6476an) {
            abstractC6528bu.mo3744j();
            while (true) {
                C6523bp mo3742l = abstractC6528bu.mo3742l();
                byte b = mo3742l.f26390b;
                if (b == 0) {
                    abstractC6528bu.mo3743k();
                    if (!c6476an.m3937m()) {
                        throw new C6529bv("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    } else if (!c6476an.m3934p()) {
                        throw new C6529bv("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    } else if (c6476an.m3931s()) {
                        c6476an.m3985G();
                        return;
                    } else {
                        throw new C6529bv("Required field 'length' was not found in serialized data! Struct: " + toString());
                    }
                }
                switch (mo3742l.f26391c) {
                    case 1:
                        if (b == 11) {
                            c6476an.f26245a = abstractC6528bu.mo3728z();
                            c6476an.m3967a(true);
                            continue;
                            abstractC6528bu.mo3741m();
                        }
                        break;
                    case 2:
                        if (b == 11) {
                            c6476an.f26246b = abstractC6528bu.mo3728z();
                            c6476an.m3962b(true);
                            continue;
                            abstractC6528bu.mo3741m();
                        }
                        break;
                    case 3:
                        if (b == 11) {
                            c6476an.f26247c = abstractC6528bu.mo3728z();
                            c6476an.m3958c(true);
                            continue;
                            abstractC6528bu.mo3741m();
                        }
                        break;
                    case 4:
                        if (b == 8) {
                            c6476an.f26248d = abstractC6528bu.mo3731w();
                            c6476an.m3954d(true);
                            continue;
                            abstractC6528bu.mo3741m();
                        }
                        break;
                    case 5:
                        if (b == 8) {
                            c6476an.f26249e = abstractC6528bu.mo3731w();
                            c6476an.m3950e(true);
                            continue;
                            abstractC6528bu.mo3741m();
                        }
                        break;
                    case 6:
                        if (b == 8) {
                            c6476an.f26250f = abstractC6528bu.mo3731w();
                            c6476an.m3948f(true);
                            continue;
                            abstractC6528bu.mo3741m();
                        }
                        break;
                    case 7:
                        if (b == 11) {
                            c6476an.f26251g = abstractC6528bu.mo3770A();
                            c6476an.m3946g(true);
                            continue;
                            abstractC6528bu.mo3741m();
                        }
                        break;
                    case 8:
                        if (b == 11) {
                            c6476an.f26252h = abstractC6528bu.mo3728z();
                            c6476an.m3944h(true);
                            continue;
                            abstractC6528bu.mo3741m();
                        }
                        break;
                    case 9:
                        if (b == 11) {
                            c6476an.f26253i = abstractC6528bu.mo3728z();
                            c6476an.m3942i(true);
                            continue;
                            abstractC6528bu.mo3741m();
                        }
                        break;
                    case 10:
                        if (b == 8) {
                            c6476an.f26254j = abstractC6528bu.mo3731w();
                            c6476an.m3940j(true);
                            continue;
                            abstractC6528bu.mo3741m();
                        }
                        break;
                }
                C6531bx.m3725a(abstractC6528bu, b);
                abstractC6528bu.mo3741m();
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6476an c6476an) {
            c6476an.m3985G();
            abstractC6528bu.mo3757a(C6476an.f26229m);
            if (c6476an.f26245a != null) {
                abstractC6528bu.mo3762a(C6476an.f26230n);
                abstractC6528bu.mo3756a(c6476an.f26245a);
                abstractC6528bu.mo3751c();
            }
            if (c6476an.f26246b != null) {
                abstractC6528bu.mo3762a(C6476an.f26231o);
                abstractC6528bu.mo3756a(c6476an.f26246b);
                abstractC6528bu.mo3751c();
            }
            if (c6476an.f26247c != null) {
                abstractC6528bu.mo3762a(C6476an.f26232p);
                abstractC6528bu.mo3756a(c6476an.f26247c);
                abstractC6528bu.mo3751c();
            }
            abstractC6528bu.mo3762a(C6476an.f26233q);
            abstractC6528bu.mo3764a(c6476an.f26248d);
            abstractC6528bu.mo3751c();
            abstractC6528bu.mo3762a(C6476an.f26234r);
            abstractC6528bu.mo3764a(c6476an.f26249e);
            abstractC6528bu.mo3751c();
            abstractC6528bu.mo3762a(C6476an.f26235s);
            abstractC6528bu.mo3764a(c6476an.f26250f);
            abstractC6528bu.mo3751c();
            if (c6476an.f26251g != null) {
                abstractC6528bu.mo3762a(C6476an.f26236t);
                abstractC6528bu.mo3755a(c6476an.f26251g);
                abstractC6528bu.mo3751c();
            }
            if (c6476an.f26252h != null) {
                abstractC6528bu.mo3762a(C6476an.f26237u);
                abstractC6528bu.mo3756a(c6476an.f26252h);
                abstractC6528bu.mo3751c();
            }
            if (c6476an.f26253i != null) {
                abstractC6528bu.mo3762a(C6476an.f26238v);
                abstractC6528bu.mo3756a(c6476an.f26253i);
                abstractC6528bu.mo3751c();
            }
            if (c6476an.m3986F()) {
                abstractC6528bu.mo3762a(C6476an.f26239w);
                abstractC6528bu.mo3764a(c6476an.f26254j);
                abstractC6528bu.mo3751c();
            }
            abstractC6528bu.mo3750d();
            abstractC6528bu.mo3752b();
        }
    }

    /* renamed from: com.umeng.analytics.pro.an$b */
    /* loaded from: classes.dex */
    private static class C6479b implements AbstractC6539cd {
        private C6479b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6478a mo2820b() {
            return new C6478a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.analytics.pro.an$c */
    /* loaded from: classes.dex */
    public static class C6480c extends AbstractC6541cf<C6476an> {
        private C6480c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2825a(AbstractC6528bu abstractC6528bu, C6476an c6476an) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            c6535ca.mo3756a(c6476an.f26245a);
            c6535ca.mo3756a(c6476an.f26246b);
            c6535ca.mo3756a(c6476an.f26247c);
            c6535ca.mo3764a(c6476an.f26248d);
            c6535ca.mo3764a(c6476an.f26249e);
            c6535ca.mo3764a(c6476an.f26250f);
            c6535ca.mo3755a(c6476an.f26251g);
            c6535ca.mo3756a(c6476an.f26252h);
            c6535ca.mo3756a(c6476an.f26253i);
            BitSet bitSet = new BitSet();
            if (c6476an.m3986F()) {
                bitSet.set(0);
            }
            c6535ca.m3721a(bitSet, 1);
            if (c6476an.m3986F()) {
                c6535ca.mo3764a(c6476an.f26254j);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2823b(AbstractC6528bu abstractC6528bu, C6476an c6476an) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            c6476an.f26245a = c6535ca.mo3728z();
            c6476an.m3967a(true);
            c6476an.f26246b = c6535ca.mo3728z();
            c6476an.m3962b(true);
            c6476an.f26247c = c6535ca.mo3728z();
            c6476an.m3958c(true);
            c6476an.f26248d = c6535ca.mo3731w();
            c6476an.m3954d(true);
            c6476an.f26249e = c6535ca.mo3731w();
            c6476an.m3950e(true);
            c6476an.f26250f = c6535ca.mo3731w();
            c6476an.m3948f(true);
            c6476an.f26251g = c6535ca.mo3770A();
            c6476an.m3946g(true);
            c6476an.f26252h = c6535ca.mo3728z();
            c6476an.m3944h(true);
            c6476an.f26253i = c6535ca.mo3728z();
            c6476an.m3942i(true);
            if (c6535ca.m3719b(1).get(0)) {
                c6476an.f26254j = c6535ca.mo3731w();
                c6476an.m3940j(true);
            }
        }
    }

    /* renamed from: com.umeng.analytics.pro.an$d */
    /* loaded from: classes.dex */
    private static class C6481d implements AbstractC6539cd {
        private C6481d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6480c mo2820b() {
            return new C6480c();
        }
    }

    /* renamed from: com.umeng.analytics.pro.an$e */
    /* loaded from: classes.dex */
    public enum EnumC6482e implements AbstractC6502bc {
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
        private static final Map<String, EnumC6482e> f26265k = new HashMap();

        /* renamed from: l */
        private final short f26267l;

        /* renamed from: m */
        private final String f26268m;

        static {
            Iterator it = EnumSet.allOf(EnumC6482e.class).iterator();
            while (it.hasNext()) {
                EnumC6482e enumC6482e = (EnumC6482e) it.next();
                f26265k.put(enumC6482e.mo2816b(), enumC6482e);
            }
        }

        EnumC6482e(short s, String str) {
            this.f26267l = s;
            this.f26268m = str;
        }

        /* renamed from: a */
        public static EnumC6482e m3917a(int i) {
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
        public static EnumC6482e m3916a(String str) {
            return f26265k.get(str);
        }

        /* renamed from: b */
        public static EnumC6482e m3915b(int i) {
            EnumC6482e m3917a = m3917a(i);
            if (m3917a != null) {
                return m3917a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: a */
        public short mo2819a() {
            return this.f26267l;
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: b */
        public String mo2816b() {
            return this.f26268m;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f26240x = hashMap;
        hashMap.put(AbstractC6540ce.class, new C6479b());
        hashMap.put(AbstractC6541cf.class, new C6481d());
        EnumMap enumMap = new EnumMap(EnumC6482e.class);
        enumMap.put((EnumMap) EnumC6482e.VERSION, (EnumC6482e) new C6512bh("version", (byte) 1, new C6513bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6482e.ADDRESS, (EnumC6482e) new C6512bh("address", (byte) 1, new C6513bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6482e.SIGNATURE, (EnumC6482e) new C6512bh("signature", (byte) 1, new C6513bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6482e.SERIAL_NUM, (EnumC6482e) new C6512bh("serial_num", (byte) 1, new C6513bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6482e.TS_SECS, (EnumC6482e) new C6512bh("ts_secs", (byte) 1, new C6513bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6482e.LENGTH, (EnumC6482e) new C6512bh("length", (byte) 1, new C6513bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6482e.ENTITY, (EnumC6482e) new C6512bh("entity", (byte) 1, new C6513bi((byte) 11, true)));
        enumMap.put((EnumMap) EnumC6482e.GUID, (EnumC6482e) new C6512bh("guid", (byte) 1, new C6513bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6482e.CHECKSUM, (EnumC6482e) new C6512bh("checksum", (byte) 1, new C6513bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6482e.CODEX, (EnumC6482e) new C6512bh("codex", (byte) 2, new C6513bi((byte) 8)));
        Map<EnumC6482e, C6512bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f26227k = unmodifiableMap;
        C6512bh.m3802a(C6476an.class, unmodifiableMap);
    }

    public C6476an() {
        this.f26243C = (byte) 0;
        this.f26244D = new EnumC6482e[]{EnumC6482e.CODEX};
    }

    public C6476an(C6476an c6476an) {
        this.f26243C = (byte) 0;
        this.f26244D = new EnumC6482e[]{EnumC6482e.CODEX};
        this.f26243C = c6476an.f26243C;
        if (c6476an.m3957d()) {
            this.f26245a = c6476an.f26245a;
        }
        if (c6476an.m3947g()) {
            this.f26246b = c6476an.f26246b;
        }
        if (c6476an.m3941j()) {
            this.f26247c = c6476an.f26247c;
        }
        this.f26248d = c6476an.f26248d;
        this.f26249e = c6476an.f26249e;
        this.f26250f = c6476an.f26250f;
        if (c6476an.m3927w()) {
            this.f26251g = C6491aw.m3857d(c6476an.f26251g);
        }
        if (c6476an.m3924z()) {
            this.f26252h = c6476an.f26252h;
        }
        if (c6476an.m3989C()) {
            this.f26253i = c6476an.f26253i;
        }
        this.f26254j = c6476an.f26254j;
    }

    public C6476an(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f26245a = str;
        this.f26246b = str2;
        this.f26247c = str3;
        this.f26248d = i;
        m3954d(true);
        this.f26249e = i2;
        m3950e(true);
        this.f26250f = i3;
        m3948f(true);
        this.f26251g = byteBuffer;
        this.f26252h = str4;
        this.f26253i = str5;
    }

    /* renamed from: a */
    private void m3971a(ObjectInputStream objectInputStream) {
        try {
            this.f26243C = (byte) 0;
            read(new C6520bo(new C6542cg(objectInputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m3970a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6520bo(new C6542cg(objectOutputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: A */
    public String m3991A() {
        return this.f26253i;
    }

    /* renamed from: B */
    public void m3990B() {
        this.f26253i = null;
    }

    /* renamed from: C */
    public boolean m3989C() {
        return this.f26253i != null;
    }

    /* renamed from: D */
    public int m3988D() {
        return this.f26254j;
    }

    /* renamed from: E */
    public void m3987E() {
        this.f26243C = C6487as.m3889b(this.f26243C, 3);
    }

    /* renamed from: F */
    public boolean m3986F() {
        return C6487as.m3901a(this.f26243C, 3);
    }

    /* renamed from: G */
    public void m3985G() {
        if (this.f26245a == null) {
            throw new C6529bv("Required field 'version' was not present! Struct: " + toString());
        } else if (this.f26246b == null) {
            throw new C6529bv("Required field 'address' was not present! Struct: " + toString());
        } else if (this.f26247c == null) {
            throw new C6529bv("Required field 'signature' was not present! Struct: " + toString());
        } else if (this.f26251g == null) {
            throw new C6529bv("Required field 'entity' was not present! Struct: " + toString());
        } else if (this.f26252h == null) {
            throw new C6529bv("Required field 'guid' was not present! Struct: " + toString());
        } else if (this.f26253i != null) {
        } else {
            throw new C6529bv("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: a */
    public C6476an deepCopy() {
        return new C6476an(this);
    }

    /* renamed from: a */
    public C6476an m3972a(int i) {
        this.f26248d = i;
        m3954d(true);
        return this;
    }

    /* renamed from: a */
    public C6476an m3969a(String str) {
        this.f26245a = str;
        return this;
    }

    /* renamed from: a */
    public C6476an m3968a(ByteBuffer byteBuffer) {
        this.f26251g = byteBuffer;
        return this;
    }

    /* renamed from: a */
    public C6476an m3966a(byte[] bArr) {
        m3968a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a */
    public void m3967a(boolean z) {
        if (!z) {
            this.f26245a = null;
        }
    }

    /* renamed from: b */
    public C6476an m3964b(int i) {
        this.f26249e = i;
        m3950e(true);
        return this;
    }

    /* renamed from: b */
    public C6476an m3963b(String str) {
        this.f26246b = str;
        return this;
    }

    /* renamed from: b */
    public String m3965b() {
        return this.f26245a;
    }

    /* renamed from: b */
    public void m3962b(boolean z) {
        if (!z) {
            this.f26246b = null;
        }
    }

    /* renamed from: c */
    public C6476an m3960c(int i) {
        this.f26250f = i;
        m3948f(true);
        return this;
    }

    /* renamed from: c */
    public C6476an m3959c(String str) {
        this.f26247c = str;
        return this;
    }

    /* renamed from: c */
    public void m3961c() {
        this.f26245a = null;
    }

    /* renamed from: c */
    public void m3958c(boolean z) {
        if (!z) {
            this.f26247c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void clear() {
        this.f26245a = null;
        this.f26246b = null;
        this.f26247c = null;
        m3954d(false);
        this.f26248d = 0;
        m3950e(false);
        this.f26249e = 0;
        m3948f(false);
        this.f26250f = 0;
        this.f26251g = null;
        this.f26252h = null;
        this.f26253i = null;
        m3940j(false);
        this.f26254j = 0;
    }

    /* renamed from: d */
    public C6476an m3956d(int i) {
        this.f26254j = i;
        m3940j(true);
        return this;
    }

    /* renamed from: d */
    public C6476an m3955d(String str) {
        this.f26252h = str;
        return this;
    }

    /* renamed from: d */
    public void m3954d(boolean z) {
        this.f26243C = C6487as.m3900a(this.f26243C, 0, z);
    }

    /* renamed from: d */
    public boolean m3957d() {
        return this.f26245a != null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    /* renamed from: e */
    public EnumC6482e fieldForId(int i) {
        return EnumC6482e.m3917a(i);
    }

    /* renamed from: e */
    public C6476an m3951e(String str) {
        this.f26253i = str;
        return this;
    }

    /* renamed from: e */
    public String m3953e() {
        return this.f26246b;
    }

    /* renamed from: e */
    public void m3950e(boolean z) {
        this.f26243C = C6487as.m3900a(this.f26243C, 1, z);
    }

    /* renamed from: f */
    public void m3949f() {
        this.f26246b = null;
    }

    /* renamed from: f */
    public void m3948f(boolean z) {
        this.f26243C = C6487as.m3900a(this.f26243C, 2, z);
    }

    /* renamed from: g */
    public void m3946g(boolean z) {
        if (!z) {
            this.f26251g = null;
        }
    }

    /* renamed from: g */
    public boolean m3947g() {
        return this.f26246b != null;
    }

    /* renamed from: h */
    public String m3945h() {
        return this.f26247c;
    }

    /* renamed from: h */
    public void m3944h(boolean z) {
        if (!z) {
            this.f26252h = null;
        }
    }

    /* renamed from: i */
    public void m3943i() {
        this.f26247c = null;
    }

    /* renamed from: i */
    public void m3942i(boolean z) {
        if (!z) {
            this.f26253i = null;
        }
    }

    /* renamed from: j */
    public void m3940j(boolean z) {
        this.f26243C = C6487as.m3900a(this.f26243C, 3, z);
    }

    /* renamed from: j */
    public boolean m3941j() {
        return this.f26247c != null;
    }

    /* renamed from: k */
    public int m3939k() {
        return this.f26248d;
    }

    /* renamed from: l */
    public void m3938l() {
        this.f26243C = C6487as.m3889b(this.f26243C, 0);
    }

    /* renamed from: m */
    public boolean m3937m() {
        return C6487as.m3901a(this.f26243C, 0);
    }

    /* renamed from: n */
    public int m3936n() {
        return this.f26249e;
    }

    /* renamed from: o */
    public void m3935o() {
        this.f26243C = C6487as.m3889b(this.f26243C, 1);
    }

    /* renamed from: p */
    public boolean m3934p() {
        return C6487as.m3901a(this.f26243C, 1);
    }

    /* renamed from: q */
    public int m3933q() {
        return this.f26250f;
    }

    /* renamed from: r */
    public void m3932r() {
        this.f26243C = C6487as.m3889b(this.f26243C, 2);
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void read(AbstractC6528bu abstractC6528bu) {
        f26240x.get(abstractC6528bu.mo3722D()).mo2820b().mo2823b(abstractC6528bu, this);
    }

    /* renamed from: s */
    public boolean m3931s() {
        return C6487as.m3901a(this.f26243C, 2);
    }

    /* renamed from: t */
    public byte[] m3930t() {
        m3968a(C6491aw.m3858c(this.f26251g));
        ByteBuffer byteBuffer = this.f26251g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.f26245a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f26246b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.f26247c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.f26248d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.f26249e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f26250f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.f26251g;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            C6491aw.m3868a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.f26252h;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.f26253i;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (m3986F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.f26254j);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public ByteBuffer m3929u() {
        return this.f26251g;
    }

    /* renamed from: v */
    public void m3928v() {
        this.f26251g = null;
    }

    /* renamed from: w */
    public boolean m3927w() {
        return this.f26251g != null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void write(AbstractC6528bu abstractC6528bu) {
        f26240x.get(abstractC6528bu.mo3722D()).mo2820b().mo2825a(abstractC6528bu, this);
    }

    /* renamed from: x */
    public String m3926x() {
        return this.f26252h;
    }

    /* renamed from: y */
    public void m3925y() {
        this.f26252h = null;
    }

    /* renamed from: z */
    public boolean m3924z() {
        return this.f26252h != null;
    }
}
