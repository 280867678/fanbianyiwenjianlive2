package com.umeng.commonsdk.stateless;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.AbstractC16053ax;
import com.umeng.commonsdk.proguard.AbstractC16062g;
import com.umeng.commonsdk.proguard.AbstractC16073l;
import com.umeng.commonsdk.proguard.AbstractC16076o;
import com.umeng.commonsdk.proguard.AbstractC16077p;
import com.umeng.commonsdk.proguard.AbstractC16078q;
import com.umeng.commonsdk.proguard.AbstractC16080s;
import com.umeng.commonsdk.proguard.C16026ae;
import com.umeng.commonsdk.proguard.C16038al;
import com.umeng.commonsdk.proguard.C16042ap;
import com.umeng.commonsdk.proguard.C16043aq;
import com.umeng.commonsdk.proguard.C16046as;
import com.umeng.commonsdk.proguard.C16056b;
import com.umeng.commonsdk.proguard.C16070i;
import com.umeng.commonsdk.proguard.C16074m;
import com.umeng.commonsdk.proguard.C16079r;
import com.umeng.commonsdk.proguard.C16081t;
import com.umeng.commonsdk.proguard.C16090x;
import com.umeng.commonsdk.proguard.C16091y;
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

/* renamed from: com.umeng.commonsdk.stateless.b */
/* loaded from: classes3.dex */
public class C16094b implements AbstractC16073l<C16094b, EnumC16100e>, Serializable, Cloneable {

    /* renamed from: A */
    private static final int f50032A = 2;

    /* renamed from: B */
    private static final int f50033B = 3;

    /* renamed from: k */
    public static final Map<EnumC16100e, C16090x> f50034k;

    /* renamed from: l */
    private static final long f50035l = 420342210744516016L;

    /* renamed from: m */
    private static final C16074m f50036m = new C16074m("UMSLEnvelope");

    /* renamed from: n */
    private static final C16056b f50037n = new C16056b("version", (byte) 11, 1);

    /* renamed from: o */
    private static final C16056b f50038o = new C16056b("address", (byte) 11, 2);

    /* renamed from: p */
    private static final C16056b f50039p = new C16056b("signature", (byte) 11, 3);

    /* renamed from: q */
    private static final C16056b f50040q = new C16056b("serial_num", (byte) 8, 4);

    /* renamed from: r */
    private static final C16056b f50041r = new C16056b("ts_secs", (byte) 8, 5);

    /* renamed from: s */
    private static final C16056b f50042s = new C16056b("length", (byte) 8, 6);

    /* renamed from: t */
    private static final C16056b f50043t = new C16056b("entity", (byte) 11, 7);

    /* renamed from: u */
    private static final C16056b f50044u = new C16056b("guid", (byte) 11, 8);

    /* renamed from: v */
    private static final C16056b f50045v = new C16056b("checksum", (byte) 11, 9);

    /* renamed from: w */
    private static final C16056b f50046w = new C16056b("codex", (byte) 8, 10);

    /* renamed from: x */
    private static final Map<Class<? extends AbstractC16076o>, AbstractC16077p> f50047x = new HashMap();

    /* renamed from: y */
    private static final int f50048y = 0;

    /* renamed from: z */
    private static final int f50049z = 1;

    /* renamed from: C */
    private byte f50050C;

    /* renamed from: D */
    private EnumC16100e[] f50051D;

    /* renamed from: a */
    public String f50052a;

    /* renamed from: b */
    public String f50053b;

    /* renamed from: c */
    public String f50054c;

    /* renamed from: d */
    public int f50055d;

    /* renamed from: e */
    public int f50056e;

    /* renamed from: f */
    public int f50057f;

    /* renamed from: g */
    public ByteBuffer f50058g;

    /* renamed from: h */
    public String f50059h;

    /* renamed from: i */
    public String f50060i;

    /* renamed from: j */
    public int f50061j;

    static {
        f50047x.put(AbstractC16078q.class, new C16097b());
        f50047x.put(AbstractC16080s.class, new C16099d());
        EnumMap enumMap = new EnumMap(EnumC16100e.class);
        enumMap.put((EnumMap) EnumC16100e.VERSION, (EnumC16100e) new C16090x("version", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16100e.ADDRESS, (EnumC16100e) new C16090x("address", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16100e.SIGNATURE, (EnumC16100e) new C16090x("signature", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16100e.SERIAL_NUM, (EnumC16100e) new C16090x("serial_num", (byte) 1, new C16091y((byte) 8)));
        enumMap.put((EnumMap) EnumC16100e.TS_SECS, (EnumC16100e) new C16090x("ts_secs", (byte) 1, new C16091y((byte) 8)));
        enumMap.put((EnumMap) EnumC16100e.LENGTH, (EnumC16100e) new C16090x("length", (byte) 1, new C16091y((byte) 8)));
        enumMap.put((EnumMap) EnumC16100e.ENTITY, (EnumC16100e) new C16090x("entity", (byte) 1, new C16091y((byte) 11, true)));
        enumMap.put((EnumMap) EnumC16100e.GUID, (EnumC16100e) new C16090x("guid", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16100e.CHECKSUM, (EnumC16100e) new C16090x("checksum", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16100e.CODEX, (EnumC16100e) new C16090x("codex", (byte) 2, new C16091y((byte) 8)));
        f50034k = Collections.unmodifiableMap(enumMap);
        C16090x.m24169a(C16094b.class, f50034k);
    }

    /* renamed from: com.umeng.commonsdk.stateless.b$e */
    /* loaded from: classes3.dex */
    public enum EnumC16100e implements AbstractC16053ax {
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
        private static final Map<String, EnumC16100e> f50072k = new HashMap();

        /* renamed from: l */
        private final short f50074l;

        /* renamed from: m */
        private final String f50075m;

        static {
            Iterator it2 = EnumSet.allOf(EnumC16100e.class).iterator();
            while (it2.hasNext()) {
                EnumC16100e eVar = (EnumC16100e) it2.next();
                f50072k.put(eVar.mo23534b(), eVar);
            }
        }

        /* renamed from: a */
        public static EnumC16100e m24084a(int i) {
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
        public static EnumC16100e m24082b(int i) {
            EnumC16100e a = m24084a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        /* renamed from: a */
        public static EnumC16100e m24083a(String str) {
            return f50072k.get(str);
        }

        EnumC16100e(short s, String str) {
            this.f50074l = s;
            this.f50075m = str;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: a */
        public short mo23537a() {
            return this.f50074l;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: b */
        public String mo23534b() {
            return this.f50075m;
        }
    }

    public C16094b() {
        this.f50050C = (byte) 0;
        this.f50051D = new EnumC16100e[]{EnumC16100e.CODEX};
    }

    public C16094b(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f50052a = str;
        this.f50053b = str2;
        this.f50054c = str3;
        this.f50055d = i;
        m24121d(true);
        this.f50056e = i2;
        m24117e(true);
        this.f50057f = i3;
        m24115f(true);
        this.f50058g = byteBuffer;
        this.f50059h = str4;
        this.f50060i = str5;
    }

    public C16094b(C16094b bVar) {
        this.f50050C = (byte) 0;
        this.f50051D = new EnumC16100e[]{EnumC16100e.CODEX};
        this.f50050C = bVar.f50050C;
        if (bVar.m24124d()) {
            this.f50052a = bVar.f50052a;
        }
        if (bVar.m24114g()) {
            this.f50053b = bVar.f50053b;
        }
        if (bVar.m24108j()) {
            this.f50054c = bVar.f50054c;
        }
        this.f50055d = bVar.f50055d;
        this.f50056e = bVar.f50056e;
        this.f50057f = bVar.f50057f;
        if (bVar.m24094w()) {
            this.f50058g = C16046as.m24363d(bVar.f50058g);
        }
        if (bVar.m24091z()) {
            this.f50059h = bVar.f50059h;
        }
        if (bVar.m24156C()) {
            this.f50060i = bVar.f50060i;
        }
        this.f50061j = bVar.f50061j;
    }

    /* renamed from: a */
    public C16094b deepCopy() {
        return new C16094b(this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void clear() {
        this.f50052a = null;
        this.f50053b = null;
        this.f50054c = null;
        m24121d(false);
        this.f50055d = 0;
        m24117e(false);
        this.f50056e = 0;
        m24115f(false);
        this.f50057f = 0;
        this.f50058g = null;
        this.f50059h = null;
        this.f50060i = null;
        m24107j(false);
        this.f50061j = 0;
    }

    /* renamed from: b */
    public String m24132b() {
        return this.f50052a;
    }

    /* renamed from: a */
    public C16094b m24136a(String str) {
        this.f50052a = str;
        return this;
    }

    /* renamed from: c */
    public void m24128c() {
        this.f50052a = null;
    }

    /* renamed from: d */
    public boolean m24124d() {
        return this.f50052a != null;
    }

    /* renamed from: a */
    public void m24134a(boolean z) {
        if (!z) {
            this.f50052a = null;
        }
    }

    /* renamed from: e */
    public String m24120e() {
        return this.f50053b;
    }

    /* renamed from: b */
    public C16094b m24130b(String str) {
        this.f50053b = str;
        return this;
    }

    /* renamed from: f */
    public void m24116f() {
        this.f50053b = null;
    }

    /* renamed from: g */
    public boolean m24114g() {
        return this.f50053b != null;
    }

    /* renamed from: b */
    public void m24129b(boolean z) {
        if (!z) {
            this.f50053b = null;
        }
    }

    /* renamed from: h */
    public String m24112h() {
        return this.f50054c;
    }

    /* renamed from: c */
    public C16094b m24126c(String str) {
        this.f50054c = str;
        return this;
    }

    /* renamed from: i */
    public void m24110i() {
        this.f50054c = null;
    }

    /* renamed from: j */
    public boolean m24108j() {
        return this.f50054c != null;
    }

    /* renamed from: c */
    public void m24125c(boolean z) {
        if (!z) {
            this.f50054c = null;
        }
    }

    /* renamed from: k */
    public int m24106k() {
        return this.f50055d;
    }

    /* renamed from: a */
    public C16094b m24139a(int i) {
        this.f50055d = i;
        m24121d(true);
        return this;
    }

    /* renamed from: l */
    public void m24105l() {
        this.f50050C = C16042ap.m24397b(this.f50050C, 0);
    }

    /* renamed from: m */
    public boolean m24104m() {
        return C16042ap.m24409a(this.f50050C, 0);
    }

    /* renamed from: d */
    public void m24121d(boolean z) {
        this.f50050C = C16042ap.m24408a(this.f50050C, 0, z);
    }

    /* renamed from: n */
    public int m24103n() {
        return this.f50056e;
    }

    /* renamed from: b */
    public C16094b m24131b(int i) {
        this.f50056e = i;
        m24117e(true);
        return this;
    }

    /* renamed from: o */
    public void m24102o() {
        this.f50050C = C16042ap.m24397b(this.f50050C, 1);
    }

    /* renamed from: p */
    public boolean m24101p() {
        return C16042ap.m24409a(this.f50050C, 1);
    }

    /* renamed from: e */
    public void m24117e(boolean z) {
        this.f50050C = C16042ap.m24408a(this.f50050C, 1, z);
    }

    /* renamed from: q */
    public int m24100q() {
        return this.f50057f;
    }

    /* renamed from: c */
    public C16094b m24127c(int i) {
        this.f50057f = i;
        m24115f(true);
        return this;
    }

    /* renamed from: r */
    public void m24099r() {
        this.f50050C = C16042ap.m24397b(this.f50050C, 2);
    }

    /* renamed from: s */
    public boolean m24098s() {
        return C16042ap.m24409a(this.f50050C, 2);
    }

    /* renamed from: f */
    public void m24115f(boolean z) {
        this.f50050C = C16042ap.m24408a(this.f50050C, 2, z);
    }

    /* renamed from: t */
    public byte[] m24097t() {
        m24135a(C16046as.m24364c(this.f50058g));
        ByteBuffer byteBuffer = this.f50058g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    /* renamed from: u */
    public ByteBuffer m24096u() {
        return this.f50058g;
    }

    /* renamed from: a */
    public C16094b m24133a(byte[] bArr) {
        m24135a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a */
    public C16094b m24135a(ByteBuffer byteBuffer) {
        this.f50058g = byteBuffer;
        return this;
    }

    /* renamed from: v */
    public void m24095v() {
        this.f50058g = null;
    }

    /* renamed from: w */
    public boolean m24094w() {
        return this.f50058g != null;
    }

    /* renamed from: g */
    public void m24113g(boolean z) {
        if (!z) {
            this.f50058g = null;
        }
    }

    /* renamed from: x */
    public String m24093x() {
        return this.f50059h;
    }

    /* renamed from: d */
    public C16094b m24122d(String str) {
        this.f50059h = str;
        return this;
    }

    /* renamed from: y */
    public void m24092y() {
        this.f50059h = null;
    }

    /* renamed from: z */
    public boolean m24091z() {
        return this.f50059h != null;
    }

    /* renamed from: h */
    public void m24111h(boolean z) {
        if (!z) {
            this.f50059h = null;
        }
    }

    /* renamed from: A */
    public String m24158A() {
        return this.f50060i;
    }

    /* renamed from: e */
    public C16094b m24118e(String str) {
        this.f50060i = str;
        return this;
    }

    /* renamed from: B */
    public void m24157B() {
        this.f50060i = null;
    }

    /* renamed from: C */
    public boolean m24156C() {
        return this.f50060i != null;
    }

    /* renamed from: i */
    public void m24109i(boolean z) {
        if (!z) {
            this.f50060i = null;
        }
    }

    /* renamed from: D */
    public int m24155D() {
        return this.f50061j;
    }

    /* renamed from: d */
    public C16094b m24123d(int i) {
        this.f50061j = i;
        m24107j(true);
        return this;
    }

    /* renamed from: E */
    public void m24154E() {
        this.f50050C = C16042ap.m24397b(this.f50050C, 3);
    }

    /* renamed from: F */
    public boolean m24153F() {
        return C16042ap.m24409a(this.f50050C, 3);
    }

    /* renamed from: j */
    public void m24107j(boolean z) {
        this.f50050C = C16042ap.m24408a(this.f50050C, 3, z);
    }

    /* renamed from: e */
    public EnumC16100e fieldForId(int i) {
        return EnumC16100e.m24084a(i);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void read(AbstractC16062g gVar) throws C16079r {
        f50047x.get(gVar.mo24335D()).mo23539a().mo23543a(gVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void write(AbstractC16062g gVar) throws C16079r {
        f50047x.get(gVar.mo24335D()).mo23539a().mo23541b(gVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMSLEnvelope(");
        sb.append("version:");
        String str = this.f50052a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f50053b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.f50054c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.f50055d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.f50056e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f50057f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.f50058g;
        if (byteBuffer == null) {
            sb.append(Constants.f8361n);
        } else {
            C16046as.m24374a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.f50059h;
        if (str4 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.f50060i;
        if (str5 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str5);
        }
        if (m24153F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.f50061j);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: G */
    public void m24152G() throws C16079r {
        if (this.f50052a == null) {
            throw new C16038al("Required field 'version' was not present! Struct: " + toString());
        } else if (this.f50053b == null) {
            throw new C16038al("Required field 'address' was not present! Struct: " + toString());
        } else if (this.f50054c == null) {
            throw new C16038al("Required field 'signature' was not present! Struct: " + toString());
        } else if (this.f50058g == null) {
            throw new C16038al("Required field 'entity' was not present! Struct: " + toString());
        } else if (this.f50059h == null) {
            throw new C16038al("Required field 'guid' was not present! Struct: " + toString());
        } else if (this.f50060i == null) {
            throw new C16038al("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    /* renamed from: a */
    private void m24137a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C16026ae(new C16081t(objectOutputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m24138a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f50050C = (byte) 0;
            read(new C16026ae(new C16081t(objectInputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: com.umeng.commonsdk.stateless.b$b */
    /* loaded from: classes3.dex */
    private static class C16097b implements AbstractC16077p {
        private C16097b() {
        }

        /* renamed from: b */
        public C16096a mo23539a() {
            return new C16096a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.stateless.b$a */
    /* loaded from: classes3.dex */
    public static class C16096a extends AbstractC16078q<C16094b> {
        private C16096a() {
        }

        /* renamed from: a */
        public void mo23543a(AbstractC16062g gVar, C16094b bVar) throws C16079r {
            gVar.mo24311j();
            while (true) {
                C16056b l = gVar.mo24309l();
                if (l.f49915b == 0) {
                    gVar.mo24310k();
                    if (!bVar.m24104m()) {
                        throw new C16038al("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    } else if (!bVar.m24101p()) {
                        throw new C16038al("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    } else if (bVar.m24098s()) {
                        bVar.m24152G();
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
                                bVar.f50052a = gVar.mo24295z();
                                bVar.m24134a(true);
                                break;
                            }
                        case 2:
                            if (l.f49915b != 11) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                bVar.f50053b = gVar.mo24295z();
                                bVar.m24129b(true);
                                break;
                            }
                        case 3:
                            if (l.f49915b != 11) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                bVar.f50054c = gVar.mo24295z();
                                bVar.m24125c(true);
                                break;
                            }
                        case 4:
                            if (l.f49915b != 8) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                bVar.f50055d = gVar.mo24298w();
                                bVar.m24121d(true);
                                break;
                            }
                        case 5:
                            if (l.f49915b != 8) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                bVar.f50056e = gVar.mo24298w();
                                bVar.m24117e(true);
                                break;
                            }
                        case 6:
                            if (l.f49915b != 8) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                bVar.f50057f = gVar.mo24298w();
                                bVar.m24115f(true);
                                break;
                            }
                        case 7:
                            if (l.f49915b != 11) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                bVar.f50058g = gVar.mo24338A();
                                bVar.m24113g(true);
                                break;
                            }
                        case 8:
                            if (l.f49915b != 11) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                bVar.f50059h = gVar.mo24295z();
                                bVar.m24111h(true);
                                break;
                            }
                        case 9:
                            if (l.f49915b != 11) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                bVar.f50060i = gVar.mo24295z();
                                bVar.m24109i(true);
                                break;
                            }
                        case 10:
                            if (l.f49915b != 8) {
                                C16070i.m24216a(gVar, l.f49915b);
                                break;
                            } else {
                                bVar.f50061j = gVar.mo24298w();
                                bVar.m24107j(true);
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
        public void mo23541b(AbstractC16062g gVar, C16094b bVar) throws C16079r {
            bVar.m24152G();
            gVar.mo24324a(C16094b.f50036m);
            if (bVar.f50052a != null) {
                gVar.mo24329a(C16094b.f50037n);
                gVar.mo24323a(bVar.f50052a);
                gVar.mo24318c();
            }
            if (bVar.f50053b != null) {
                gVar.mo24329a(C16094b.f50038o);
                gVar.mo24323a(bVar.f50053b);
                gVar.mo24318c();
            }
            if (bVar.f50054c != null) {
                gVar.mo24329a(C16094b.f50039p);
                gVar.mo24323a(bVar.f50054c);
                gVar.mo24318c();
            }
            gVar.mo24329a(C16094b.f50040q);
            gVar.mo24331a(bVar.f50055d);
            gVar.mo24318c();
            gVar.mo24329a(C16094b.f50041r);
            gVar.mo24331a(bVar.f50056e);
            gVar.mo24318c();
            gVar.mo24329a(C16094b.f50042s);
            gVar.mo24331a(bVar.f50057f);
            gVar.mo24318c();
            if (bVar.f50058g != null) {
                gVar.mo24329a(C16094b.f50043t);
                gVar.mo24322a(bVar.f50058g);
                gVar.mo24318c();
            }
            if (bVar.f50059h != null) {
                gVar.mo24329a(C16094b.f50044u);
                gVar.mo24323a(bVar.f50059h);
                gVar.mo24318c();
            }
            if (bVar.f50060i != null) {
                gVar.mo24329a(C16094b.f50045v);
                gVar.mo24323a(bVar.f50060i);
                gVar.mo24318c();
            }
            if (bVar.m24153F()) {
                gVar.mo24329a(C16094b.f50046w);
                gVar.mo24331a(bVar.f50061j);
                gVar.mo24318c();
            }
            gVar.mo24317d();
            gVar.mo24319b();
        }
    }

    /* renamed from: com.umeng.commonsdk.stateless.b$d */
    /* loaded from: classes3.dex */
    private static class C16099d implements AbstractC16077p {
        private C16099d() {
        }

        /* renamed from: b */
        public C16098c mo23539a() {
            return new C16098c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.stateless.b$c */
    /* loaded from: classes3.dex */
    public static class C16098c extends AbstractC16080s<C16094b> {
        private C16098c() {
        }

        /* renamed from: a */
        public void mo23541b(AbstractC16062g gVar, C16094b bVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            aqVar.mo24323a(bVar.f50052a);
            aqVar.mo24323a(bVar.f50053b);
            aqVar.mo24323a(bVar.f50054c);
            aqVar.mo24331a(bVar.f50055d);
            aqVar.mo24331a(bVar.f50056e);
            aqVar.mo24331a(bVar.f50057f);
            aqVar.mo24322a(bVar.f50058g);
            aqVar.mo24323a(bVar.f50059h);
            aqVar.mo24323a(bVar.f50060i);
            BitSet bitSet = new BitSet();
            if (bVar.m24153F()) {
                bitSet.set(0);
            }
            aqVar.m24393a(bitSet, 1);
            if (bVar.m24153F()) {
                aqVar.mo24331a(bVar.f50061j);
            }
        }

        /* renamed from: b */
        public void mo23543a(AbstractC16062g gVar, C16094b bVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            bVar.f50052a = aqVar.mo24295z();
            bVar.m24134a(true);
            bVar.f50053b = aqVar.mo24295z();
            bVar.m24129b(true);
            bVar.f50054c = aqVar.mo24295z();
            bVar.m24125c(true);
            bVar.f50055d = aqVar.mo24298w();
            bVar.m24121d(true);
            bVar.f50056e = aqVar.mo24298w();
            bVar.m24117e(true);
            bVar.f50057f = aqVar.mo24298w();
            bVar.m24115f(true);
            bVar.f50058g = aqVar.mo24338A();
            bVar.m24113g(true);
            bVar.f50059h = aqVar.mo24295z();
            bVar.m24111h(true);
            bVar.f50060i = aqVar.mo24295z();
            bVar.m24109i(true);
            if (aqVar.m24391b(1).get(0)) {
                bVar.f50061j = aqVar.mo24298w();
                bVar.m24107j(true);
            }
        }
    }
}
