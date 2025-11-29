package com.umeng.commonsdk.proguard;

import com.amazonaws.services.p092s3.internal.Constants;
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

/* renamed from: com.umeng.commonsdk.proguard.h */
/* loaded from: classes3.dex */
public class C16063h implements AbstractC16073l<C16063h, EnumC16069e>, Serializable, Cloneable {

    /* renamed from: A */
    private static final int f49933A = 2;

    /* renamed from: B */
    private static final int f49934B = 3;

    /* renamed from: k */
    public static final Map<EnumC16069e, C16090x> f49935k;

    /* renamed from: l */
    private static final long f49936l = 420342210744516016L;

    /* renamed from: m */
    private static final C16074m f49937m = new C16074m("UMEnvelope");

    /* renamed from: n */
    private static final C16056b f49938n = new C16056b("version", (byte) 11, 1);

    /* renamed from: o */
    private static final C16056b f49939o = new C16056b("address", (byte) 11, 2);

    /* renamed from: p */
    private static final C16056b f49940p = new C16056b("signature", (byte) 11, 3);

    /* renamed from: q */
    private static final C16056b f49941q = new C16056b("serial_num", (byte) 8, 4);

    /* renamed from: r */
    private static final C16056b f49942r = new C16056b("ts_secs", (byte) 8, 5);

    /* renamed from: s */
    private static final C16056b f49943s = new C16056b("length", (byte) 8, 6);

    /* renamed from: t */
    private static final C16056b f49944t = new C16056b("entity", (byte) 11, 7);

    /* renamed from: u */
    private static final C16056b f49945u = new C16056b("guid", (byte) 11, 8);

    /* renamed from: v */
    private static final C16056b f49946v = new C16056b("checksum", (byte) 11, 9);

    /* renamed from: w */
    private static final C16056b f49947w = new C16056b("codex", (byte) 8, 10);

    /* renamed from: x */
    private static final Map<Class<? extends AbstractC16076o>, AbstractC16077p> f49948x = new HashMap();

    /* renamed from: y */
    private static final int f49949y = 0;

    /* renamed from: z */
    private static final int f49950z = 1;

    /* renamed from: C */
    private byte f49951C;

    /* renamed from: D */
    private EnumC16069e[] f49952D;

    /* renamed from: a */
    public String f49953a;

    /* renamed from: b */
    public String f49954b;

    /* renamed from: c */
    public String f49955c;

    /* renamed from: d */
    public int f49956d;

    /* renamed from: e */
    public int f49957e;

    /* renamed from: f */
    public int f49958f;

    /* renamed from: g */
    public ByteBuffer f49959g;

    /* renamed from: h */
    public String f49960h;

    /* renamed from: i */
    public String f49961i;

    /* renamed from: j */
    public int f49962j;

    static {
        f49948x.put(AbstractC16078q.class, new C16066b());
        f49948x.put(AbstractC16080s.class, new C16068d());
        EnumMap enumMap = new EnumMap(EnumC16069e.class);
        enumMap.put((EnumMap) EnumC16069e.VERSION, (EnumC16069e) new C16090x("version", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16069e.ADDRESS, (EnumC16069e) new C16090x("address", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16069e.SIGNATURE, (EnumC16069e) new C16090x("signature", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16069e.SERIAL_NUM, (EnumC16069e) new C16090x("serial_num", (byte) 1, new C16091y((byte) 8)));
        enumMap.put((EnumMap) EnumC16069e.TS_SECS, (EnumC16069e) new C16090x("ts_secs", (byte) 1, new C16091y((byte) 8)));
        enumMap.put((EnumMap) EnumC16069e.LENGTH, (EnumC16069e) new C16090x("length", (byte) 1, new C16091y((byte) 8)));
        enumMap.put((EnumMap) EnumC16069e.ENTITY, (EnumC16069e) new C16090x("entity", (byte) 1, new C16091y((byte) 11, true)));
        enumMap.put((EnumMap) EnumC16069e.GUID, (EnumC16069e) new C16090x("guid", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16069e.CHECKSUM, (EnumC16069e) new C16090x("checksum", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16069e.CODEX, (EnumC16069e) new C16090x("codex", (byte) 2, new C16091y((byte) 8)));
        f49935k = Collections.unmodifiableMap(enumMap);
        C16090x.m24169a(C16063h.class, f49935k);
    }

    /* renamed from: com.umeng.commonsdk.proguard.h$e */
    /* loaded from: classes3.dex */
    public enum EnumC16069e implements AbstractC16053ax {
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
        private static final Map<String, EnumC16069e> f49973k = new HashMap();

        /* renamed from: l */
        private final short f49975l;

        /* renamed from: m */
        private final String f49976m;

        static {
            Iterator it2 = EnumSet.allOf(EnumC16069e.class).iterator();
            while (it2.hasNext()) {
                EnumC16069e eVar = (EnumC16069e) it2.next();
                f49973k.put(eVar.mo23534b(), eVar);
            }
        }

        /* renamed from: a */
        public static EnumC16069e m24220a(int i) {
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

        /* renamed from: b */
        public static EnumC16069e m24218b(int i) {
            EnumC16069e a = m24220a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        /* renamed from: a */
        public static EnumC16069e m24219a(String str) {
            return f49973k.get(str);
        }

        EnumC16069e(short s, String str) {
            this.f49975l = s;
            this.f49976m = str;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: a */
        public short mo23537a() {
            return this.f49975l;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: b */
        public String mo23534b() {
            return this.f49976m;
        }
    }

    public C16063h() {
        this.f49951C = (byte) 0;
        this.f49952D = new EnumC16069e[]{EnumC16069e.CODEX};
    }

    public C16063h(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f49953a = str;
        this.f49954b = str2;
        this.f49955c = str3;
        this.f49956d = i;
        m24257d(true);
        this.f49957e = i2;
        m24253e(true);
        this.f49958f = i3;
        m24251f(true);
        this.f49959g = byteBuffer;
        this.f49960h = str4;
        this.f49961i = str5;
    }

    public C16063h(C16063h hVar) {
        this.f49951C = (byte) 0;
        this.f49952D = new EnumC16069e[]{EnumC16069e.CODEX};
        this.f49951C = hVar.f49951C;
        if (hVar.m24260d()) {
            this.f49953a = hVar.f49953a;
        }
        if (hVar.m24250g()) {
            this.f49954b = hVar.f49954b;
        }
        if (hVar.m24244j()) {
            this.f49955c = hVar.f49955c;
        }
        this.f49956d = hVar.f49956d;
        this.f49957e = hVar.f49957e;
        this.f49958f = hVar.f49958f;
        if (hVar.m24230w()) {
            this.f49959g = C16046as.m24363d(hVar.f49959g);
        }
        if (hVar.m24227z()) {
            this.f49960h = hVar.f49960h;
        }
        if (hVar.m24292C()) {
            this.f49961i = hVar.f49961i;
        }
        this.f49962j = hVar.f49962j;
    }

    /* renamed from: a */
    public C16063h deepCopy() {
        return new C16063h(this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void clear() {
        this.f49953a = null;
        this.f49954b = null;
        this.f49955c = null;
        m24257d(false);
        this.f49956d = 0;
        m24253e(false);
        this.f49957e = 0;
        m24251f(false);
        this.f49958f = 0;
        this.f49959g = null;
        this.f49960h = null;
        this.f49961i = null;
        m24243j(false);
        this.f49962j = 0;
    }

    /* renamed from: b */
    public String m24268b() {
        return this.f49953a;
    }

    /* renamed from: a */
    public C16063h m24272a(String str) {
        this.f49953a = str;
        return this;
    }

    /* renamed from: c */
    public void m24264c() {
        this.f49953a = null;
    }

    /* renamed from: d */
    public boolean m24260d() {
        return this.f49953a != null;
    }

    /* renamed from: a */
    public void m24270a(boolean z) {
        if (!z) {
            this.f49953a = null;
        }
    }

    /* renamed from: e */
    public String m24256e() {
        return this.f49954b;
    }

    /* renamed from: b */
    public C16063h m24266b(String str) {
        this.f49954b = str;
        return this;
    }

    /* renamed from: f */
    public void m24252f() {
        this.f49954b = null;
    }

    /* renamed from: g */
    public boolean m24250g() {
        return this.f49954b != null;
    }

    /* renamed from: b */
    public void m24265b(boolean z) {
        if (!z) {
            this.f49954b = null;
        }
    }

    /* renamed from: h */
    public String m24248h() {
        return this.f49955c;
    }

    /* renamed from: c */
    public C16063h m24262c(String str) {
        this.f49955c = str;
        return this;
    }

    /* renamed from: i */
    public void m24246i() {
        this.f49955c = null;
    }

    /* renamed from: j */
    public boolean m24244j() {
        return this.f49955c != null;
    }

    /* renamed from: c */
    public void m24261c(boolean z) {
        if (!z) {
            this.f49955c = null;
        }
    }

    /* renamed from: k */
    public int m24242k() {
        return this.f49956d;
    }

    /* renamed from: a */
    public C16063h m24275a(int i) {
        this.f49956d = i;
        m24257d(true);
        return this;
    }

    /* renamed from: l */
    public void m24241l() {
        this.f49951C = C16042ap.m24397b(this.f49951C, 0);
    }

    /* renamed from: m */
    public boolean m24240m() {
        return C16042ap.m24409a(this.f49951C, 0);
    }

    /* renamed from: d */
    public void m24257d(boolean z) {
        this.f49951C = C16042ap.m24408a(this.f49951C, 0, z);
    }

    /* renamed from: n */
    public int m24239n() {
        return this.f49957e;
    }

    /* renamed from: b */
    public C16063h m24267b(int i) {
        this.f49957e = i;
        m24253e(true);
        return this;
    }

    /* renamed from: o */
    public void m24238o() {
        this.f49951C = C16042ap.m24397b(this.f49951C, 1);
    }

    /* renamed from: p */
    public boolean m24237p() {
        return C16042ap.m24409a(this.f49951C, 1);
    }

    /* renamed from: e */
    public void m24253e(boolean z) {
        this.f49951C = C16042ap.m24408a(this.f49951C, 1, z);
    }

    /* renamed from: q */
    public int m24236q() {
        return this.f49958f;
    }

    /* renamed from: c */
    public C16063h m24263c(int i) {
        this.f49958f = i;
        m24251f(true);
        return this;
    }

    /* renamed from: r */
    public void m24235r() {
        this.f49951C = C16042ap.m24397b(this.f49951C, 2);
    }

    /* renamed from: s */
    public boolean m24234s() {
        return C16042ap.m24409a(this.f49951C, 2);
    }

    /* renamed from: f */
    public void m24251f(boolean z) {
        this.f49951C = C16042ap.m24408a(this.f49951C, 2, z);
    }

    /* renamed from: t */
    public byte[] m24233t() {
        m24271a(C16046as.m24364c(this.f49959g));
        ByteBuffer byteBuffer = this.f49959g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    /* renamed from: u */
    public ByteBuffer m24232u() {
        return this.f49959g;
    }

    /* renamed from: a */
    public C16063h m24269a(byte[] bArr) {
        m24271a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a */
    public C16063h m24271a(ByteBuffer byteBuffer) {
        this.f49959g = byteBuffer;
        return this;
    }

    /* renamed from: v */
    public void m24231v() {
        this.f49959g = null;
    }

    /* renamed from: w */
    public boolean m24230w() {
        return this.f49959g != null;
    }

    /* renamed from: g */
    public void m24249g(boolean z) {
        if (!z) {
            this.f49959g = null;
        }
    }

    /* renamed from: x */
    public String m24229x() {
        return this.f49960h;
    }

    /* renamed from: d */
    public C16063h m24258d(String str) {
        this.f49960h = str;
        return this;
    }

    /* renamed from: y */
    public void m24228y() {
        this.f49960h = null;
    }

    /* renamed from: z */
    public boolean m24227z() {
        return this.f49960h != null;
    }

    /* renamed from: h */
    public void m24247h(boolean z) {
        if (!z) {
            this.f49960h = null;
        }
    }

    /* renamed from: A */
    public String m24294A() {
        return this.f49961i;
    }

    /* renamed from: e */
    public C16063h m24254e(String str) {
        this.f49961i = str;
        return this;
    }

    /* renamed from: B */
    public void m24293B() {
        this.f49961i = null;
    }

    /* renamed from: C */
    public boolean m24292C() {
        return this.f49961i != null;
    }

    /* renamed from: i */
    public void m24245i(boolean z) {
        if (!z) {
            this.f49961i = null;
        }
    }

    /* renamed from: D */
    public int m24291D() {
        return this.f49962j;
    }

    /* renamed from: d */
    public C16063h m24259d(int i) {
        this.f49962j = i;
        m24243j(true);
        return this;
    }

    /* renamed from: E */
    public void m24290E() {
        this.f49951C = C16042ap.m24397b(this.f49951C, 3);
    }

    /* renamed from: F */
    public boolean m24289F() {
        return C16042ap.m24409a(this.f49951C, 3);
    }

    /* renamed from: j */
    public void m24243j(boolean z) {
        this.f49951C = C16042ap.m24408a(this.f49951C, 3, z);
    }

    /* renamed from: e */
    public EnumC16069e fieldForId(int i) {
        return EnumC16069e.m24220a(i);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void read(AbstractC16062g gVar) throws C16079r {
        f49948x.get(gVar.mo24335D()).mo23539a().mo23543a(gVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void write(AbstractC16062g gVar) throws C16079r {
        f49948x.get(gVar.mo24335D()).mo23539a().mo23541b(gVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.f49953a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f49954b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.f49955c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.f49956d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.f49957e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f49958f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.f49959g;
        if (byteBuffer == null) {
            sb.append(Constants.f8361n);
        } else {
            C16046as.m24374a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.f49960h;
        if (str4 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.f49961i;
        if (str5 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str5);
        }
        if (m24289F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.f49962j);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: G */
    public void m24288G() throws C16079r {
        if (this.f49953a == null) {
            throw new C16038al("Required field 'version' was not present! Struct: " + toString());
        } else if (this.f49954b == null) {
            throw new C16038al("Required field 'address' was not present! Struct: " + toString());
        } else if (this.f49955c == null) {
            throw new C16038al("Required field 'signature' was not present! Struct: " + toString());
        } else if (this.f49959g == null) {
            throw new C16038al("Required field 'entity' was not present! Struct: " + toString());
        } else if (this.f49960h == null) {
            throw new C16038al("Required field 'guid' was not present! Struct: " + toString());
        } else if (this.f49961i == null) {
            throw new C16038al("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    /* renamed from: a */
    private void m24273a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C16026ae(new C16081t(objectOutputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m24274a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f49951C = (byte) 0;
            read(new C16026ae(new C16081t(objectInputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: com.umeng.commonsdk.proguard.h$b */
    /* loaded from: classes3.dex */
    private static class C16066b implements AbstractC16077p {
        private C16066b() {
        }

        /* renamed from: b */
        public C16065a mo23539a() {
            return new C16065a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.proguard.h$a */
    /* loaded from: classes3.dex */
    public static class C16065a extends AbstractC16078q<C16063h> {
        private C16065a() {
        }

        /* renamed from: a */
        public void mo23543a(AbstractC16062g gVar, C16063h hVar) throws C16079r {
            gVar.mo24311j();
            while (true) {
                C16056b l = gVar.mo24309l();
                if (l.f49915b == 0) {
                    gVar.mo24310k();
                    if (!hVar.m24240m()) {
                        throw new C16038al("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    } else if (!hVar.m24237p()) {
                        throw new C16038al("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    } else if (hVar.m24234s()) {
                        hVar.m24288G();
                        return;
                    } else {
                        throw new C16038al("Required field 'length' was not found in serialized data! Struct: " + toString());
                    }
                } else {
                    switch (l.f49916c) {
                        case 1:
                            if (l.f49915b != 11) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                hVar.f49953a = gVar.mo24295z();
                                hVar.m24270a(true);
                                break;
                            }
                        case 2:
                            if (l.f49915b != 11) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                hVar.f49954b = gVar.mo24295z();
                                hVar.m24265b(true);
                                break;
                            }
                        case 3:
                            if (l.f49915b != 11) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                hVar.f49955c = gVar.mo24295z();
                                hVar.m24261c(true);
                                break;
                            }
                        case 4:
                            if (l.f49915b != 8) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                hVar.f49956d = gVar.mo24298w();
                                hVar.m24257d(true);
                                break;
                            }
                        case 5:
                            if (l.f49915b != 8) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                hVar.f49957e = gVar.mo24298w();
                                hVar.m24253e(true);
                                break;
                            }
                        case 6:
                            if (l.f49915b != 8) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                hVar.f49958f = gVar.mo24298w();
                                hVar.m24251f(true);
                                break;
                            }
                        case 7:
                            if (l.f49915b != 11) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                hVar.f49959g = gVar.mo24338A();
                                hVar.m24249g(true);
                                break;
                            }
                        case 8:
                            if (l.f49915b != 11) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                hVar.f49960h = gVar.mo24295z();
                                hVar.m24247h(true);
                                break;
                            }
                        case 9:
                            if (l.f49915b != 11) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                hVar.f49961i = gVar.mo24295z();
                                hVar.m24245i(true);
                                break;
                            }
                        case 10:
                            if (l.f49915b != 8) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                hVar.f49962j = gVar.mo24298w();
                                hVar.m24243j(true);
                                break;
                            }
                        default:
                            C16070i.m24216a(gVar, l.f49915b);
                            break;
                    }
                    gVar.mo24308m();
                }
            }
        }

        /* renamed from: b */
        public void mo23541b(AbstractC16062g gVar, C16063h hVar) throws C16079r {
            hVar.m24288G();
            gVar.mo24324a(C16063h.f49937m);
            if (hVar.f49953a != null) {
                gVar.mo24329a(C16063h.f49938n);
                gVar.mo24323a(hVar.f49953a);
                gVar.mo24318c();
            }
            if (hVar.f49954b != null) {
                gVar.mo24329a(C16063h.f49939o);
                gVar.mo24323a(hVar.f49954b);
                gVar.mo24318c();
            }
            if (hVar.f49955c != null) {
                gVar.mo24329a(C16063h.f49940p);
                gVar.mo24323a(hVar.f49955c);
                gVar.mo24318c();
            }
            gVar.mo24329a(C16063h.f49941q);
            gVar.mo24331a(hVar.f49956d);
            gVar.mo24318c();
            gVar.mo24329a(C16063h.f49942r);
            gVar.mo24331a(hVar.f49957e);
            gVar.mo24318c();
            gVar.mo24329a(C16063h.f49943s);
            gVar.mo24331a(hVar.f49958f);
            gVar.mo24318c();
            if (hVar.f49959g != null) {
                gVar.mo24329a(C16063h.f49944t);
                gVar.mo24322a(hVar.f49959g);
                gVar.mo24318c();
            }
            if (hVar.f49960h != null) {
                gVar.mo24329a(C16063h.f49945u);
                gVar.mo24323a(hVar.f49960h);
                gVar.mo24318c();
            }
            if (hVar.f49961i != null) {
                gVar.mo24329a(C16063h.f49946v);
                gVar.mo24323a(hVar.f49961i);
                gVar.mo24318c();
            }
            if (hVar.m24289F()) {
                gVar.mo24329a(C16063h.f49947w);
                gVar.mo24331a(hVar.f49962j);
                gVar.mo24318c();
            }
            gVar.mo24317d();
            gVar.mo24319b();
        }
    }

    /* renamed from: com.umeng.commonsdk.proguard.h$d */
    /* loaded from: classes3.dex */
    private static class C16068d implements AbstractC16077p {
        private C16068d() {
        }

        /* renamed from: b */
        public C16067c mo23539a() {
            return new C16067c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.proguard.h$c */
    /* loaded from: classes3.dex */
    public static class C16067c extends AbstractC16080s<C16063h> {
        private C16067c() {
        }

        /* renamed from: a */
        public void mo23541b(AbstractC16062g gVar, C16063h hVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            aqVar.mo24323a(hVar.f49953a);
            aqVar.mo24323a(hVar.f49954b);
            aqVar.mo24323a(hVar.f49955c);
            aqVar.mo24331a(hVar.f49956d);
            aqVar.mo24331a(hVar.f49957e);
            aqVar.mo24331a(hVar.f49958f);
            aqVar.mo24322a(hVar.f49959g);
            aqVar.mo24323a(hVar.f49960h);
            aqVar.mo24323a(hVar.f49961i);
            BitSet bitSet = new BitSet();
            if (hVar.m24289F()) {
                bitSet.set(0);
            }
            aqVar.m24393a(bitSet, 1);
            if (hVar.m24289F()) {
                aqVar.mo24331a(hVar.f49962j);
            }
        }

        /* renamed from: b */
        public void mo23543a(AbstractC16062g gVar, C16063h hVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            hVar.f49953a = aqVar.mo24295z();
            hVar.m24270a(true);
            hVar.f49954b = aqVar.mo24295z();
            hVar.m24265b(true);
            hVar.f49955c = aqVar.mo24295z();
            hVar.m24261c(true);
            hVar.f49956d = aqVar.mo24298w();
            hVar.m24257d(true);
            hVar.f49957e = aqVar.mo24298w();
            hVar.m24253e(true);
            hVar.f49958f = aqVar.mo24298w();
            hVar.m24251f(true);
            hVar.f49959g = aqVar.mo24338A();
            hVar.m24249g(true);
            hVar.f49960h = aqVar.mo24295z();
            hVar.m24247h(true);
            hVar.f49961i = aqVar.mo24295z();
            hVar.m24245i(true);
            if (aqVar.m24391b(1).get(0)) {
                hVar.f49962j = aqVar.mo24298w();
                hVar.m24243j(true);
            }
        }
    }
}
