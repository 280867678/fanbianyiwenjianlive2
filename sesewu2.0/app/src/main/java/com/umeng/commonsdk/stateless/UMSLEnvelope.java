package com.umeng.commonsdk.stateless;

import com.umeng.commonsdk.proguard.EncodingUtils;
import com.umeng.commonsdk.proguard.FieldMetaData;
import com.umeng.commonsdk.proguard.FieldValueMetaData;
import com.umeng.commonsdk.proguard.IScheme;
import com.umeng.commonsdk.proguard.SchemeFactory;
import com.umeng.commonsdk.proguard.StandardScheme;
import com.umeng.commonsdk.proguard.TBase;
import com.umeng.commonsdk.proguard.TBaseHelper;
import com.umeng.commonsdk.proguard.TCompactProtocol;
import com.umeng.commonsdk.proguard.TException;
import com.umeng.commonsdk.proguard.TField;
import com.umeng.commonsdk.proguard.TFieldIdEnum;
import com.umeng.commonsdk.proguard.TIOStreamTransport;
import com.umeng.commonsdk.proguard.TProtocol;
import com.umeng.commonsdk.proguard.TProtocolException;
import com.umeng.commonsdk.proguard.TProtocolUtil;
import com.umeng.commonsdk.proguard.TStruct;
import com.umeng.commonsdk.proguard.TTupleProtocol;
import com.umeng.commonsdk.proguard.TupleScheme;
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
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.stateless.b */
/* loaded from: classes.dex */
public class UMSLEnvelope implements TBase<UMSLEnvelope, EnumC0716e>, Serializable, Cloneable {

    /* renamed from: A */
    private static final int f4494A = 2;

    /* renamed from: B */
    private static final int f4495B = 3;

    /* renamed from: k */
    public static final Map<EnumC0716e, FieldMetaData> f4496k;

    /* renamed from: l */
    private static final long f4497l = 420342210744516016L;

    /* renamed from: m */
    private static final TStruct f4498m = new TStruct("UMSLEnvelope");

    /* renamed from: n */
    private static final TField f4499n = new TField("version", (byte) 11, 1);

    /* renamed from: o */
    private static final TField f4500o = new TField("address", (byte) 11, 2);

    /* renamed from: p */
    private static final TField f4501p = new TField("signature", (byte) 11, 3);

    /* renamed from: q */
    private static final TField f4502q = new TField("serial_num", (byte) 8, 4);

    /* renamed from: r */
    private static final TField f4503r = new TField("ts_secs", (byte) 8, 5);

    /* renamed from: s */
    private static final TField f4504s = new TField("length", (byte) 8, 6);

    /* renamed from: t */
    private static final TField f4505t = new TField("entity", (byte) 11, 7);

    /* renamed from: u */
    private static final TField f4506u = new TField("guid", (byte) 11, 8);

    /* renamed from: v */
    private static final TField f4507v = new TField("checksum", (byte) 11, 9);

    /* renamed from: w */
    private static final TField f4508w = new TField("codex", (byte) 8, 10);

    /* renamed from: x */
    private static final Map<Class<? extends IScheme>, SchemeFactory> f4509x;

    /* renamed from: y */
    private static final int f4510y = 0;

    /* renamed from: z */
    private static final int f4511z = 1;

    /* renamed from: C */
    private byte f4512C;

    /* renamed from: D */
    private EnumC0716e[] f4513D;

    /* renamed from: a */
    public String f4514a;

    /* renamed from: b */
    public String f4515b;

    /* renamed from: c */
    public String f4516c;

    /* renamed from: d */
    public int f4517d;

    /* renamed from: e */
    public int f4518e;

    /* renamed from: f */
    public int f4519f;

    /* renamed from: g */
    public ByteBuffer f4520g;

    /* renamed from: h */
    public String f4521h;

    /* renamed from: i */
    public String f4522i;

    /* renamed from: j */
    public int f4523j;

    /* compiled from: UMSLEnvelope.java */
    /* renamed from: com.umeng.commonsdk.stateless.b$a */
    /* loaded from: classes.dex */
    public static class C0712a extends StandardScheme<UMSLEnvelope> {
        private C0712a() {
        }

        /* renamed from: a */
        public void mo10018b(TProtocol ahVar, UMSLEnvelope bVar) {
            ahVar.mo10724j();
            while (true) {
                TField l = ahVar.mo10722l();
                byte b = l.f4246b;
                if (b == 0) {
                    ahVar.mo10723k();
                    if (!bVar.m10440m()) {
                        StringBuilder T = outline.m3646T("Required field 'serial_num' was not found in serialized data! Struct: ");
                        T.append(toString());
                        throw new TProtocolException(T.toString());
                    } else if (!bVar.m10437p()) {
                        StringBuilder T2 = outline.m3646T("Required field 'ts_secs' was not found in serialized data! Struct: ");
                        T2.append(toString());
                        throw new TProtocolException(T2.toString());
                    } else if (bVar.m10434s()) {
                        bVar.m10488G();
                        return;
                    } else {
                        StringBuilder T3 = outline.m3646T("Required field 'length' was not found in serialized data! Struct: ");
                        T3.append(toString());
                        throw new TProtocolException(T3.toString());
                    }
                } else {
                    switch (l.f4247c) {
                        case 1:
                            if (b != 11) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                bVar.f4514a = ahVar.mo10708z();
                                bVar.m10470a(true);
                                break;
                            }
                        case 2:
                            if (b != 11) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                bVar.f4515b = ahVar.mo10708z();
                                bVar.m10465b(true);
                                break;
                            }
                        case 3:
                            if (b != 11) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                bVar.f4516c = ahVar.mo10708z();
                                bVar.m10461c(true);
                                break;
                            }
                        case 4:
                            if (b != 8) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                bVar.f4517d = ahVar.mo10711w();
                                bVar.m10457d(true);
                                break;
                            }
                        case 5:
                            if (b != 8) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                bVar.f4518e = ahVar.mo10711w();
                                bVar.m10453e(true);
                                break;
                            }
                        case 6:
                            if (b != 8) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                bVar.f4519f = ahVar.mo10711w();
                                bVar.m10451f(true);
                                break;
                            }
                        case 7:
                            if (b != 11) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                bVar.f4520g = ahVar.mo10750A();
                                bVar.m10449g(true);
                                break;
                            }
                        case 8:
                            if (b != 11) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                bVar.f4521h = ahVar.mo10708z();
                                bVar.m10447h(true);
                                break;
                            }
                        case 9:
                            if (b != 11) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                bVar.f4522i = ahVar.mo10708z();
                                bVar.m10445i(true);
                                break;
                            }
                        case 10:
                            if (b != 8) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                bVar.f4523j = ahVar.mo10711w();
                                bVar.m10443j(true);
                                break;
                            }
                        default:
                            TProtocolUtil.m10705a(ahVar, b);
                            break;
                    }
                    ahVar.mo10721m();
                }
            }
        }

        /* renamed from: b */
        public void mo10020a(TProtocol ahVar, UMSLEnvelope bVar) {
            bVar.m10488G();
            ahVar.mo10737a(UMSLEnvelope.f4498m);
            if (bVar.f4514a != null) {
                ahVar.mo10742a(UMSLEnvelope.f4499n);
                ahVar.mo10736a(bVar.f4514a);
                ahVar.mo10731c();
            }
            if (bVar.f4515b != null) {
                ahVar.mo10742a(UMSLEnvelope.f4500o);
                ahVar.mo10736a(bVar.f4515b);
                ahVar.mo10731c();
            }
            if (bVar.f4516c != null) {
                ahVar.mo10742a(UMSLEnvelope.f4501p);
                ahVar.mo10736a(bVar.f4516c);
                ahVar.mo10731c();
            }
            ahVar.mo10742a(UMSLEnvelope.f4502q);
            ahVar.mo10744a(bVar.f4517d);
            ahVar.mo10731c();
            ahVar.mo10742a(UMSLEnvelope.f4503r);
            ahVar.mo10744a(bVar.f4518e);
            ahVar.mo10731c();
            ahVar.mo10742a(UMSLEnvelope.f4504s);
            ahVar.mo10744a(bVar.f4519f);
            ahVar.mo10731c();
            if (bVar.f4520g != null) {
                ahVar.mo10742a(UMSLEnvelope.f4505t);
                ahVar.mo10735a(bVar.f4520g);
                ahVar.mo10731c();
            }
            if (bVar.f4521h != null) {
                ahVar.mo10742a(UMSLEnvelope.f4506u);
                ahVar.mo10736a(bVar.f4521h);
                ahVar.mo10731c();
            }
            if (bVar.f4522i != null) {
                ahVar.mo10742a(UMSLEnvelope.f4507v);
                ahVar.mo10736a(bVar.f4522i);
                ahVar.mo10731c();
            }
            if (bVar.m10489F()) {
                ahVar.mo10742a(UMSLEnvelope.f4508w);
                ahVar.mo10744a(bVar.f4523j);
                ahVar.mo10731c();
            }
            ahVar.mo10730d();
            ahVar.mo10732b();
        }
    }

    /* compiled from: UMSLEnvelope.java */
    /* renamed from: com.umeng.commonsdk.stateless.b$b */
    /* loaded from: classes.dex */
    public static class C0713b implements SchemeFactory {
        private C0713b() {
        }

        /* renamed from: a */
        public C0712a mo10015b() {
            return new C0712a();
        }
    }

    /* compiled from: UMSLEnvelope.java */
    /* renamed from: com.umeng.commonsdk.stateless.b$c */
    /* loaded from: classes.dex */
    public static class C0714c extends TupleScheme<UMSLEnvelope> {
        private C0714c() {
        }

        /* renamed from: a */
        public void mo10020a(TProtocol ahVar, UMSLEnvelope bVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo10736a(bVar.f4514a);
            anVar.mo10736a(bVar.f4515b);
            anVar.mo10736a(bVar.f4516c);
            anVar.mo10744a(bVar.f4517d);
            anVar.mo10744a(bVar.f4518e);
            anVar.mo10744a(bVar.f4519f);
            anVar.mo10735a(bVar.f4520g);
            anVar.mo10736a(bVar.f4521h);
            anVar.mo10736a(bVar.f4522i);
            BitSet bitSet = new BitSet();
            if (bVar.m10489F()) {
                bitSet.set(0);
            }
            anVar.m10701a(bitSet, 1);
            if (bVar.m10489F()) {
                anVar.mo10744a(bVar.f4523j);
            }
        }

        /* renamed from: b */
        public void mo10018b(TProtocol ahVar, UMSLEnvelope bVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            bVar.f4514a = anVar.mo10708z();
            bVar.m10470a(true);
            bVar.f4515b = anVar.mo10708z();
            bVar.m10465b(true);
            bVar.f4516c = anVar.mo10708z();
            bVar.m10461c(true);
            bVar.f4517d = anVar.mo10711w();
            bVar.m10457d(true);
            bVar.f4518e = anVar.mo10711w();
            bVar.m10453e(true);
            bVar.f4519f = anVar.mo10711w();
            bVar.m10451f(true);
            bVar.f4520g = anVar.mo10750A();
            bVar.m10449g(true);
            bVar.f4521h = anVar.mo10708z();
            bVar.m10447h(true);
            bVar.f4522i = anVar.mo10708z();
            bVar.m10445i(true);
            if (anVar.m10699b(1).get(0)) {
                bVar.f4523j = anVar.mo10711w();
                bVar.m10443j(true);
            }
        }
    }

    /* compiled from: UMSLEnvelope.java */
    /* renamed from: com.umeng.commonsdk.stateless.b$d */
    /* loaded from: classes.dex */
    public static class C0715d implements SchemeFactory {
        private C0715d() {
        }

        /* renamed from: a */
        public C0714c mo10015b() {
            return new C0714c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f4509x = hashMap;
        hashMap.put(StandardScheme.class, new C0713b());
        hashMap.put(TupleScheme.class, new C0715d());
        EnumMap enumMap = new EnumMap(EnumC0716e.class);
        enumMap.put((EnumMap) EnumC0716e.VERSION, (EnumC0716e) new FieldMetaData("version", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0716e.ADDRESS, (EnumC0716e) new FieldMetaData("address", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0716e.SIGNATURE, (EnumC0716e) new FieldMetaData("signature", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0716e.SERIAL_NUM, (EnumC0716e) new FieldMetaData("serial_num", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC0716e.TS_SECS, (EnumC0716e) new FieldMetaData("ts_secs", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC0716e.LENGTH, (EnumC0716e) new FieldMetaData("length", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC0716e.ENTITY, (EnumC0716e) new FieldMetaData("entity", (byte) 1, new FieldValueMetaData((byte) 11, true)));
        enumMap.put((EnumMap) EnumC0716e.GUID, (EnumC0716e) new FieldMetaData("guid", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0716e.CHECKSUM, (EnumC0716e) new FieldMetaData("checksum", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0716e.CODEX, (EnumC0716e) new FieldMetaData("codex", (byte) 2, new FieldValueMetaData((byte) 8)));
        Map<EnumC0716e, FieldMetaData> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f4496k = unmodifiableMap;
        FieldMetaData.m10501a(UMSLEnvelope.class, unmodifiableMap);
    }

    public UMSLEnvelope() {
        this.f4512C = (byte) 0;
        this.f4513D = new EnumC0716e[]{EnumC0716e.CODEX};
    }

    /* renamed from: A */
    public String m10494A() {
        return this.f4522i;
    }

    /* renamed from: B */
    public void m10493B() {
        this.f4522i = null;
    }

    /* renamed from: C */
    public boolean m10492C() {
        return this.f4522i != null;
    }

    /* renamed from: D */
    public int m10491D() {
        return this.f4523j;
    }

    /* renamed from: E */
    public void m10490E() {
        this.f4512C = EncodingUtils.m10583b(this.f4512C, 3);
    }

    /* renamed from: F */
    public boolean m10489F() {
        return EncodingUtils.m10595a(this.f4512C, 3);
    }

    /* renamed from: G */
    public void m10488G() {
        if (this.f4514a == null) {
            StringBuilder T = outline.m3646T("Required field 'version' was not present! Struct: ");
            T.append(toString());
            throw new TProtocolException(T.toString());
        } else if (this.f4515b == null) {
            StringBuilder T2 = outline.m3646T("Required field 'address' was not present! Struct: ");
            T2.append(toString());
            throw new TProtocolException(T2.toString());
        } else if (this.f4516c == null) {
            StringBuilder T3 = outline.m3646T("Required field 'signature' was not present! Struct: ");
            T3.append(toString());
            throw new TProtocolException(T3.toString());
        } else if (this.f4520g == null) {
            StringBuilder T4 = outline.m3646T("Required field 'entity' was not present! Struct: ");
            T4.append(toString());
            throw new TProtocolException(T4.toString());
        } else if (this.f4521h == null) {
            StringBuilder T5 = outline.m3646T("Required field 'guid' was not present! Struct: ");
            T5.append(toString());
            throw new TProtocolException(T5.toString());
        } else if (this.f4522i == null) {
            StringBuilder T6 = outline.m3646T("Required field 'checksum' was not present! Struct: ");
            T6.append(toString());
            throw new TProtocolException(T6.toString());
        }
    }

    /* renamed from: a */
    public UMSLEnvelope deepCopy() {
        return new UMSLEnvelope(this);
    }

    /* renamed from: b */
    public String m10468b() {
        return this.f4514a;
    }

    /* renamed from: c */
    public void m10464c() {
        this.f4514a = null;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void clear() {
        this.f4514a = null;
        this.f4515b = null;
        this.f4516c = null;
        m10457d(false);
        this.f4517d = 0;
        m10453e(false);
        this.f4518e = 0;
        m10451f(false);
        this.f4519f = 0;
        this.f4520g = null;
        this.f4521h = null;
        this.f4522i = null;
        m10443j(false);
        this.f4523j = 0;
    }

    /* renamed from: d */
    public boolean m10460d() {
        return this.f4514a != null;
    }

    /* renamed from: e */
    public String m10456e() {
        return this.f4515b;
    }

    /* renamed from: f */
    public void m10452f() {
        this.f4515b = null;
    }

    /* renamed from: g */
    public boolean m10450g() {
        return this.f4515b != null;
    }

    /* renamed from: h */
    public String m10448h() {
        return this.f4516c;
    }

    /* renamed from: i */
    public void m10446i() {
        this.f4516c = null;
    }

    /* renamed from: j */
    public boolean m10444j() {
        return this.f4516c != null;
    }

    /* renamed from: k */
    public int m10442k() {
        return this.f4517d;
    }

    /* renamed from: l */
    public void m10441l() {
        this.f4512C = EncodingUtils.m10583b(this.f4512C, 0);
    }

    /* renamed from: m */
    public boolean m10440m() {
        return EncodingUtils.m10595a(this.f4512C, 0);
    }

    /* renamed from: n */
    public int m10439n() {
        return this.f4518e;
    }

    /* renamed from: o */
    public void m10438o() {
        this.f4512C = EncodingUtils.m10583b(this.f4512C, 1);
    }

    /* renamed from: p */
    public boolean m10437p() {
        return EncodingUtils.m10595a(this.f4512C, 1);
    }

    /* renamed from: q */
    public int m10436q() {
        return this.f4519f;
    }

    /* renamed from: r */
    public void m10435r() {
        this.f4512C = EncodingUtils.m10583b(this.f4512C, 2);
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void read(TProtocol ahVar) {
        f4509x.get(ahVar.mo10702D()).mo10015b().mo10018b(ahVar, this);
    }

    /* renamed from: s */
    public boolean m10434s() {
        return EncodingUtils.m10595a(this.f4512C, 2);
    }

    /* renamed from: t */
    public byte[] m10433t() {
        m10471a(TBaseHelper.m10552c(this.f4520g));
        ByteBuffer byteBuffer = this.f4520g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMSLEnvelope(");
        sb.append("version:");
        String str = this.f4514a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f4515b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.f4516c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.f4517d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.f4518e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f4519f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.f4520g;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            TBaseHelper.m10562a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.f4521h;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.f4522i;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (m10489F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.f4523j);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public ByteBuffer m10432u() {
        return this.f4520g;
    }

    /* renamed from: v */
    public void m10431v() {
        this.f4520g = null;
    }

    /* renamed from: w */
    public boolean m10430w() {
        return this.f4520g != null;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void write(TProtocol ahVar) {
        f4509x.get(ahVar.mo10702D()).mo10015b().mo10020a(ahVar, this);
    }

    /* renamed from: x */
    public String m10429x() {
        return this.f4521h;
    }

    /* renamed from: y */
    public void m10428y() {
        this.f4521h = null;
    }

    /* renamed from: z */
    public boolean m10427z() {
        return this.f4521h != null;
    }

    /* compiled from: UMSLEnvelope.java */
    /* renamed from: com.umeng.commonsdk.stateless.b$e */
    /* loaded from: classes.dex */
    public enum EnumC0716e implements TFieldIdEnum {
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
        private static final Map<String, EnumC0716e> f4534k = new HashMap();

        /* renamed from: l */
        private final short f4536l;

        /* renamed from: m */
        private final String f4537m;

        static {
            Iterator it = EnumSet.allOf(EnumC0716e.class).iterator();
            while (it.hasNext()) {
                EnumC0716e eVar = (EnumC0716e) it.next();
                f4534k.put(eVar.mo10011b(), eVar);
            }
        }

        EnumC0716e(short s, String str) {
            this.f4536l = s;
            this.f4537m = str;
        }

        /* renamed from: a */
        public static EnumC0716e m10420a(int i) {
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
        public static EnumC0716e m10418b(int i) {
            EnumC0716e a = m10420a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException(outline.m3591y("Field ", i, " doesn't exist!"));
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: b */
        public String mo10011b() {
            return this.f4537m;
        }

        /* renamed from: a */
        public static EnumC0716e m10419a(String str) {
            return f4534k.get(str);
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo10014a() {
            return this.f4536l;
        }
    }

    /* renamed from: a */
    public UMSLEnvelope m10472a(String str) {
        this.f4514a = str;
        return this;
    }

    /* renamed from: b */
    public UMSLEnvelope m10466b(String str) {
        this.f4515b = str;
        return this;
    }

    /* renamed from: c */
    public UMSLEnvelope m10462c(String str) {
        this.f4516c = str;
        return this;
    }

    /* renamed from: d */
    public void m10457d(boolean z) {
        this.f4512C = EncodingUtils.m10594a(this.f4512C, 0, z);
    }

    /* renamed from: e */
    public void m10453e(boolean z) {
        this.f4512C = EncodingUtils.m10594a(this.f4512C, 1, z);
    }

    /* renamed from: f */
    public void m10451f(boolean z) {
        this.f4512C = EncodingUtils.m10594a(this.f4512C, 2, z);
    }

    /* renamed from: g */
    public void m10449g(boolean z) {
        if (!z) {
            this.f4520g = null;
        }
    }

    /* renamed from: h */
    public void m10447h(boolean z) {
        if (!z) {
            this.f4521h = null;
        }
    }

    /* renamed from: i */
    public void m10445i(boolean z) {
        if (!z) {
            this.f4522i = null;
        }
    }

    /* renamed from: j */
    public void m10443j(boolean z) {
        this.f4512C = EncodingUtils.m10594a(this.f4512C, 3, z);
    }

    /* renamed from: a */
    public void m10470a(boolean z) {
        if (!z) {
            this.f4514a = null;
        }
    }

    /* renamed from: b */
    public void m10465b(boolean z) {
        if (!z) {
            this.f4515b = null;
        }
    }

    /* renamed from: c */
    public void m10461c(boolean z) {
        if (!z) {
            this.f4516c = null;
        }
    }

    /* renamed from: d */
    public UMSLEnvelope m10458d(String str) {
        this.f4521h = str;
        return this;
    }

    /* renamed from: e */
    public UMSLEnvelope m10454e(String str) {
        this.f4522i = str;
        return this;
    }

    public UMSLEnvelope(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f4514a = str;
        this.f4515b = str2;
        this.f4516c = str3;
        this.f4517d = i;
        m10457d(true);
        this.f4518e = i2;
        m10453e(true);
        this.f4519f = i3;
        m10451f(true);
        this.f4520g = byteBuffer;
        this.f4521h = str4;
        this.f4522i = str5;
    }

    /* renamed from: a */
    public UMSLEnvelope m10475a(int i) {
        this.f4517d = i;
        m10457d(true);
        return this;
    }

    /* renamed from: b */
    public UMSLEnvelope m10467b(int i) {
        this.f4518e = i;
        m10453e(true);
        return this;
    }

    /* renamed from: c */
    public UMSLEnvelope m10463c(int i) {
        this.f4519f = i;
        m10451f(true);
        return this;
    }

    /* renamed from: d */
    public UMSLEnvelope m10459d(int i) {
        this.f4523j = i;
        m10443j(true);
        return this;
    }

    /* renamed from: e */
    public EnumC0716e fieldForId(int i) {
        return EnumC0716e.m10420a(i);
    }

    /* renamed from: a */
    public UMSLEnvelope m10469a(byte[] bArr) {
        m10471a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a */
    public UMSLEnvelope m10471a(ByteBuffer byteBuffer) {
        this.f4520g = byteBuffer;
        return this;
    }

    /* renamed from: a */
    private void m10473a(ObjectOutputStream objectOutputStream) {
        try {
            write(new TCompactProtocol(new TIOStreamTransport(objectOutputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m10474a(ObjectInputStream objectInputStream) {
        try {
            this.f4512C = (byte) 0;
            read(new TCompactProtocol(new TIOStreamTransport(objectInputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }

    public UMSLEnvelope(UMSLEnvelope bVar) {
        this.f4512C = (byte) 0;
        this.f4513D = new EnumC0716e[]{EnumC0716e.CODEX};
        this.f4512C = bVar.f4512C;
        if (bVar.m10460d()) {
            this.f4514a = bVar.f4514a;
        }
        if (bVar.m10450g()) {
            this.f4515b = bVar.f4515b;
        }
        if (bVar.m10444j()) {
            this.f4516c = bVar.f4516c;
        }
        this.f4517d = bVar.f4517d;
        this.f4518e = bVar.f4518e;
        this.f4519f = bVar.f4519f;
        if (bVar.m10430w()) {
            this.f4520g = TBaseHelper.m10551d(bVar.f4520g);
        }
        if (bVar.m10427z()) {
            this.f4521h = bVar.f4521h;
        }
        if (bVar.m10492C()) {
            this.f4522i = bVar.f4522i;
        }
        this.f4523j = bVar.f4523j;
    }
}
