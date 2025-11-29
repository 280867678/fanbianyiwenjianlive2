package com.umeng.commonsdk.proguard;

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

/* renamed from: com.umeng.commonsdk.proguard.e */
/* loaded from: classes.dex */
public class UMEnvelope implements TBase<UMEnvelope, EnumC0700e>, Serializable, Cloneable {

    /* renamed from: A */
    private static final int f4389A = 2;

    /* renamed from: B */
    private static final int f4390B = 3;

    /* renamed from: k */
    public static final Map<EnumC0700e, FieldMetaData> f4391k;

    /* renamed from: l */
    private static final long f4392l = 420342210744516016L;

    /* renamed from: m */
    private static final TStruct f4393m = new TStruct("UMEnvelope");

    /* renamed from: n */
    private static final TField f4394n = new TField("version", (byte) 11, 1);

    /* renamed from: o */
    private static final TField f4395o = new TField("address", (byte) 11, 2);

    /* renamed from: p */
    private static final TField f4396p = new TField("signature", (byte) 11, 3);

    /* renamed from: q */
    private static final TField f4397q = new TField("serial_num", (byte) 8, 4);

    /* renamed from: r */
    private static final TField f4398r = new TField("ts_secs", (byte) 8, 5);

    /* renamed from: s */
    private static final TField f4399s = new TField("length", (byte) 8, 6);

    /* renamed from: t */
    private static final TField f4400t = new TField("entity", (byte) 11, 7);

    /* renamed from: u */
    private static final TField f4401u = new TField("guid", (byte) 11, 8);

    /* renamed from: v */
    private static final TField f4402v = new TField("checksum", (byte) 11, 9);

    /* renamed from: w */
    private static final TField f4403w = new TField("codex", (byte) 8, 10);

    /* renamed from: x */
    private static final Map<Class<? extends IScheme>, SchemeFactory> f4404x;

    /* renamed from: y */
    private static final int f4405y = 0;

    /* renamed from: z */
    private static final int f4406z = 1;

    /* renamed from: C */
    private byte f4407C;

    /* renamed from: D */
    private EnumC0700e[] f4408D;

    /* renamed from: a */
    public String f4409a;

    /* renamed from: b */
    public String f4410b;

    /* renamed from: c */
    public String f4411c;

    /* renamed from: d */
    public int f4412d;

    /* renamed from: e */
    public int f4413e;

    /* renamed from: f */
    public int f4414f;

    /* renamed from: g */
    public ByteBuffer f4415g;

    /* renamed from: h */
    public String f4416h;

    /* renamed from: i */
    public String f4417i;

    /* renamed from: j */
    public int f4418j;

    /* compiled from: UMEnvelope.java */
    /* renamed from: com.umeng.commonsdk.proguard.e$a */
    /* loaded from: classes.dex */
    public static class C0696a extends StandardScheme<UMEnvelope> {
        private C0696a() {
        }

        /* renamed from: a */
        public void mo10018b(TProtocol ahVar, UMEnvelope eVar) {
            ahVar.mo10724j();
            while (true) {
                TField l = ahVar.mo10722l();
                byte b = l.f4246b;
                if (b == 0) {
                    ahVar.mo10723k();
                    if (!eVar.m10618m()) {
                        StringBuilder T = outline.m3646T("Required field 'serial_num' was not found in serialized data! Struct: ");
                        T.append(toString());
                        throw new TProtocolException(T.toString());
                    } else if (!eVar.m10615p()) {
                        StringBuilder T2 = outline.m3646T("Required field 'ts_secs' was not found in serialized data! Struct: ");
                        T2.append(toString());
                        throw new TProtocolException(T2.toString());
                    } else if (eVar.m10612s()) {
                        eVar.m10666G();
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
                                eVar.f4409a = ahVar.mo10708z();
                                eVar.m10648a(true);
                                break;
                            }
                        case 2:
                            if (b != 11) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                eVar.f4410b = ahVar.mo10708z();
                                eVar.m10643b(true);
                                break;
                            }
                        case 3:
                            if (b != 11) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                eVar.f4411c = ahVar.mo10708z();
                                eVar.m10639c(true);
                                break;
                            }
                        case 4:
                            if (b != 8) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                eVar.f4412d = ahVar.mo10711w();
                                eVar.m10635d(true);
                                break;
                            }
                        case 5:
                            if (b != 8) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                eVar.f4413e = ahVar.mo10711w();
                                eVar.m10631e(true);
                                break;
                            }
                        case 6:
                            if (b != 8) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                eVar.f4414f = ahVar.mo10711w();
                                eVar.m10629f(true);
                                break;
                            }
                        case 7:
                            if (b != 11) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                eVar.f4415g = ahVar.mo10750A();
                                eVar.m10627g(true);
                                break;
                            }
                        case 8:
                            if (b != 11) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                eVar.f4416h = ahVar.mo10708z();
                                eVar.m10625h(true);
                                break;
                            }
                        case 9:
                            if (b != 11) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                eVar.f4417i = ahVar.mo10708z();
                                eVar.m10623i(true);
                                break;
                            }
                        case 10:
                            if (b != 8) {
                                TProtocolUtil.m10705a(ahVar, b);
                                break;
                            } else {
                                eVar.f4418j = ahVar.mo10711w();
                                eVar.m10621j(true);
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
        public void mo10020a(TProtocol ahVar, UMEnvelope eVar) {
            eVar.m10666G();
            ahVar.mo10737a(UMEnvelope.f4393m);
            if (eVar.f4409a != null) {
                ahVar.mo10742a(UMEnvelope.f4394n);
                ahVar.mo10736a(eVar.f4409a);
                ahVar.mo10731c();
            }
            if (eVar.f4410b != null) {
                ahVar.mo10742a(UMEnvelope.f4395o);
                ahVar.mo10736a(eVar.f4410b);
                ahVar.mo10731c();
            }
            if (eVar.f4411c != null) {
                ahVar.mo10742a(UMEnvelope.f4396p);
                ahVar.mo10736a(eVar.f4411c);
                ahVar.mo10731c();
            }
            ahVar.mo10742a(UMEnvelope.f4397q);
            ahVar.mo10744a(eVar.f4412d);
            ahVar.mo10731c();
            ahVar.mo10742a(UMEnvelope.f4398r);
            ahVar.mo10744a(eVar.f4413e);
            ahVar.mo10731c();
            ahVar.mo10742a(UMEnvelope.f4399s);
            ahVar.mo10744a(eVar.f4414f);
            ahVar.mo10731c();
            if (eVar.f4415g != null) {
                ahVar.mo10742a(UMEnvelope.f4400t);
                ahVar.mo10735a(eVar.f4415g);
                ahVar.mo10731c();
            }
            if (eVar.f4416h != null) {
                ahVar.mo10742a(UMEnvelope.f4401u);
                ahVar.mo10736a(eVar.f4416h);
                ahVar.mo10731c();
            }
            if (eVar.f4417i != null) {
                ahVar.mo10742a(UMEnvelope.f4402v);
                ahVar.mo10736a(eVar.f4417i);
                ahVar.mo10731c();
            }
            if (eVar.m10667F()) {
                ahVar.mo10742a(UMEnvelope.f4403w);
                ahVar.mo10744a(eVar.f4418j);
                ahVar.mo10731c();
            }
            ahVar.mo10730d();
            ahVar.mo10732b();
        }
    }

    /* compiled from: UMEnvelope.java */
    /* renamed from: com.umeng.commonsdk.proguard.e$b */
    /* loaded from: classes.dex */
    public static class C0697b implements SchemeFactory {
        private C0697b() {
        }

        /* renamed from: a */
        public C0696a mo10015b() {
            return new C0696a();
        }
    }

    /* compiled from: UMEnvelope.java */
    /* renamed from: com.umeng.commonsdk.proguard.e$c */
    /* loaded from: classes.dex */
    public static class C0698c extends TupleScheme<UMEnvelope> {
        private C0698c() {
        }

        /* renamed from: a */
        public void mo10020a(TProtocol ahVar, UMEnvelope eVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo10736a(eVar.f4409a);
            anVar.mo10736a(eVar.f4410b);
            anVar.mo10736a(eVar.f4411c);
            anVar.mo10744a(eVar.f4412d);
            anVar.mo10744a(eVar.f4413e);
            anVar.mo10744a(eVar.f4414f);
            anVar.mo10735a(eVar.f4415g);
            anVar.mo10736a(eVar.f4416h);
            anVar.mo10736a(eVar.f4417i);
            BitSet bitSet = new BitSet();
            if (eVar.m10667F()) {
                bitSet.set(0);
            }
            anVar.m10701a(bitSet, 1);
            if (eVar.m10667F()) {
                anVar.mo10744a(eVar.f4418j);
            }
        }

        /* renamed from: b */
        public void mo10018b(TProtocol ahVar, UMEnvelope eVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            eVar.f4409a = anVar.mo10708z();
            eVar.m10648a(true);
            eVar.f4410b = anVar.mo10708z();
            eVar.m10643b(true);
            eVar.f4411c = anVar.mo10708z();
            eVar.m10639c(true);
            eVar.f4412d = anVar.mo10711w();
            eVar.m10635d(true);
            eVar.f4413e = anVar.mo10711w();
            eVar.m10631e(true);
            eVar.f4414f = anVar.mo10711w();
            eVar.m10629f(true);
            eVar.f4415g = anVar.mo10750A();
            eVar.m10627g(true);
            eVar.f4416h = anVar.mo10708z();
            eVar.m10625h(true);
            eVar.f4417i = anVar.mo10708z();
            eVar.m10623i(true);
            if (anVar.m10699b(1).get(0)) {
                eVar.f4418j = anVar.mo10711w();
                eVar.m10621j(true);
            }
        }
    }

    /* compiled from: UMEnvelope.java */
    /* renamed from: com.umeng.commonsdk.proguard.e$d */
    /* loaded from: classes.dex */
    public static class C0699d implements SchemeFactory {
        private C0699d() {
        }

        /* renamed from: a */
        public C0698c mo10015b() {
            return new C0698c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f4404x = hashMap;
        hashMap.put(StandardScheme.class, new C0697b());
        hashMap.put(TupleScheme.class, new C0699d());
        EnumMap enumMap = new EnumMap(EnumC0700e.class);
        enumMap.put((EnumMap) EnumC0700e.VERSION, (EnumC0700e) new FieldMetaData("version", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0700e.ADDRESS, (EnumC0700e) new FieldMetaData("address", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0700e.SIGNATURE, (EnumC0700e) new FieldMetaData("signature", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0700e.SERIAL_NUM, (EnumC0700e) new FieldMetaData("serial_num", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC0700e.TS_SECS, (EnumC0700e) new FieldMetaData("ts_secs", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC0700e.LENGTH, (EnumC0700e) new FieldMetaData("length", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC0700e.ENTITY, (EnumC0700e) new FieldMetaData("entity", (byte) 1, new FieldValueMetaData((byte) 11, true)));
        enumMap.put((EnumMap) EnumC0700e.GUID, (EnumC0700e) new FieldMetaData("guid", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0700e.CHECKSUM, (EnumC0700e) new FieldMetaData("checksum", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0700e.CODEX, (EnumC0700e) new FieldMetaData("codex", (byte) 2, new FieldValueMetaData((byte) 8)));
        Map<EnumC0700e, FieldMetaData> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f4391k = unmodifiableMap;
        FieldMetaData.m10501a(UMEnvelope.class, unmodifiableMap);
    }

    public UMEnvelope() {
        this.f4407C = (byte) 0;
        this.f4408D = new EnumC0700e[]{EnumC0700e.CODEX};
    }

    /* renamed from: A */
    public String m10672A() {
        return this.f4417i;
    }

    /* renamed from: B */
    public void m10671B() {
        this.f4417i = null;
    }

    /* renamed from: C */
    public boolean m10670C() {
        return this.f4417i != null;
    }

    /* renamed from: D */
    public int m10669D() {
        return this.f4418j;
    }

    /* renamed from: E */
    public void m10668E() {
        this.f4407C = EncodingUtils.m10583b(this.f4407C, 3);
    }

    /* renamed from: F */
    public boolean m10667F() {
        return EncodingUtils.m10595a(this.f4407C, 3);
    }

    /* renamed from: G */
    public void m10666G() {
        if (this.f4409a == null) {
            StringBuilder T = outline.m3646T("Required field 'version' was not present! Struct: ");
            T.append(toString());
            throw new TProtocolException(T.toString());
        } else if (this.f4410b == null) {
            StringBuilder T2 = outline.m3646T("Required field 'address' was not present! Struct: ");
            T2.append(toString());
            throw new TProtocolException(T2.toString());
        } else if (this.f4411c == null) {
            StringBuilder T3 = outline.m3646T("Required field 'signature' was not present! Struct: ");
            T3.append(toString());
            throw new TProtocolException(T3.toString());
        } else if (this.f4415g == null) {
            StringBuilder T4 = outline.m3646T("Required field 'entity' was not present! Struct: ");
            T4.append(toString());
            throw new TProtocolException(T4.toString());
        } else if (this.f4416h == null) {
            StringBuilder T5 = outline.m3646T("Required field 'guid' was not present! Struct: ");
            T5.append(toString());
            throw new TProtocolException(T5.toString());
        } else if (this.f4417i == null) {
            StringBuilder T6 = outline.m3646T("Required field 'checksum' was not present! Struct: ");
            T6.append(toString());
            throw new TProtocolException(T6.toString());
        }
    }

    /* renamed from: a */
    public UMEnvelope deepCopy() {
        return new UMEnvelope(this);
    }

    /* renamed from: b */
    public String m10646b() {
        return this.f4409a;
    }

    /* renamed from: c */
    public void m10642c() {
        this.f4409a = null;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void clear() {
        this.f4409a = null;
        this.f4410b = null;
        this.f4411c = null;
        m10635d(false);
        this.f4412d = 0;
        m10631e(false);
        this.f4413e = 0;
        m10629f(false);
        this.f4414f = 0;
        this.f4415g = null;
        this.f4416h = null;
        this.f4417i = null;
        m10621j(false);
        this.f4418j = 0;
    }

    /* renamed from: d */
    public boolean m10638d() {
        return this.f4409a != null;
    }

    /* renamed from: e */
    public String m10634e() {
        return this.f4410b;
    }

    /* renamed from: f */
    public void m10630f() {
        this.f4410b = null;
    }

    /* renamed from: g */
    public boolean m10628g() {
        return this.f4410b != null;
    }

    /* renamed from: h */
    public String m10626h() {
        return this.f4411c;
    }

    /* renamed from: i */
    public void m10624i() {
        this.f4411c = null;
    }

    /* renamed from: j */
    public boolean m10622j() {
        return this.f4411c != null;
    }

    /* renamed from: k */
    public int m10620k() {
        return this.f4412d;
    }

    /* renamed from: l */
    public void m10619l() {
        this.f4407C = EncodingUtils.m10583b(this.f4407C, 0);
    }

    /* renamed from: m */
    public boolean m10618m() {
        return EncodingUtils.m10595a(this.f4407C, 0);
    }

    /* renamed from: n */
    public int m10617n() {
        return this.f4413e;
    }

    /* renamed from: o */
    public void m10616o() {
        this.f4407C = EncodingUtils.m10583b(this.f4407C, 1);
    }

    /* renamed from: p */
    public boolean m10615p() {
        return EncodingUtils.m10595a(this.f4407C, 1);
    }

    /* renamed from: q */
    public int m10614q() {
        return this.f4414f;
    }

    /* renamed from: r */
    public void m10613r() {
        this.f4407C = EncodingUtils.m10583b(this.f4407C, 2);
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void read(TProtocol ahVar) {
        f4404x.get(ahVar.mo10702D()).mo10015b().mo10018b(ahVar, this);
    }

    /* renamed from: s */
    public boolean m10612s() {
        return EncodingUtils.m10595a(this.f4407C, 2);
    }

    /* renamed from: t */
    public byte[] m10611t() {
        m10649a(TBaseHelper.m10552c(this.f4415g));
        ByteBuffer byteBuffer = this.f4415g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.f4409a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f4410b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.f4411c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.f4412d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.f4413e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f4414f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.f4415g;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            TBaseHelper.m10562a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.f4416h;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.f4417i;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (m10667F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.f4418j);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: u */
    public ByteBuffer m10610u() {
        return this.f4415g;
    }

    /* renamed from: v */
    public void m10609v() {
        this.f4415g = null;
    }

    /* renamed from: w */
    public boolean m10608w() {
        return this.f4415g != null;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void write(TProtocol ahVar) {
        f4404x.get(ahVar.mo10702D()).mo10015b().mo10020a(ahVar, this);
    }

    /* renamed from: x */
    public String m10607x() {
        return this.f4416h;
    }

    /* renamed from: y */
    public void m10606y() {
        this.f4416h = null;
    }

    /* renamed from: z */
    public boolean m10605z() {
        return this.f4416h != null;
    }

    /* compiled from: UMEnvelope.java */
    /* renamed from: com.umeng.commonsdk.proguard.e$e */
    /* loaded from: classes.dex */
    public enum EnumC0700e implements TFieldIdEnum {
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
        private static final Map<String, EnumC0700e> f4429k = new HashMap();

        /* renamed from: l */
        private final short f4431l;

        /* renamed from: m */
        private final String f4432m;

        static {
            Iterator it = EnumSet.allOf(EnumC0700e.class).iterator();
            while (it.hasNext()) {
                EnumC0700e eVar = (EnumC0700e) it.next();
                f4429k.put(eVar.mo10011b(), eVar);
            }
        }

        EnumC0700e(short s, String str) {
            this.f4431l = s;
            this.f4432m = str;
        }

        /* renamed from: a */
        public static EnumC0700e m10598a(int i) {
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
        public static EnumC0700e m10596b(int i) {
            EnumC0700e a = m10598a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException(outline.m3591y("Field ", i, " doesn't exist!"));
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: b */
        public String mo10011b() {
            return this.f4432m;
        }

        /* renamed from: a */
        public static EnumC0700e m10597a(String str) {
            return f4429k.get(str);
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo10014a() {
            return this.f4431l;
        }
    }

    /* renamed from: a */
    public UMEnvelope m10650a(String str) {
        this.f4409a = str;
        return this;
    }

    /* renamed from: b */
    public UMEnvelope m10644b(String str) {
        this.f4410b = str;
        return this;
    }

    /* renamed from: c */
    public UMEnvelope m10640c(String str) {
        this.f4411c = str;
        return this;
    }

    /* renamed from: d */
    public void m10635d(boolean z) {
        this.f4407C = EncodingUtils.m10594a(this.f4407C, 0, z);
    }

    /* renamed from: e */
    public void m10631e(boolean z) {
        this.f4407C = EncodingUtils.m10594a(this.f4407C, 1, z);
    }

    /* renamed from: f */
    public void m10629f(boolean z) {
        this.f4407C = EncodingUtils.m10594a(this.f4407C, 2, z);
    }

    /* renamed from: g */
    public void m10627g(boolean z) {
        if (!z) {
            this.f4415g = null;
        }
    }

    /* renamed from: h */
    public void m10625h(boolean z) {
        if (!z) {
            this.f4416h = null;
        }
    }

    /* renamed from: i */
    public void m10623i(boolean z) {
        if (!z) {
            this.f4417i = null;
        }
    }

    /* renamed from: j */
    public void m10621j(boolean z) {
        this.f4407C = EncodingUtils.m10594a(this.f4407C, 3, z);
    }

    /* renamed from: a */
    public void m10648a(boolean z) {
        if (!z) {
            this.f4409a = null;
        }
    }

    /* renamed from: b */
    public void m10643b(boolean z) {
        if (!z) {
            this.f4410b = null;
        }
    }

    /* renamed from: c */
    public void m10639c(boolean z) {
        if (!z) {
            this.f4411c = null;
        }
    }

    /* renamed from: d */
    public UMEnvelope m10636d(String str) {
        this.f4416h = str;
        return this;
    }

    /* renamed from: e */
    public UMEnvelope m10632e(String str) {
        this.f4417i = str;
        return this;
    }

    public UMEnvelope(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f4409a = str;
        this.f4410b = str2;
        this.f4411c = str3;
        this.f4412d = i;
        m10635d(true);
        this.f4413e = i2;
        m10631e(true);
        this.f4414f = i3;
        m10629f(true);
        this.f4415g = byteBuffer;
        this.f4416h = str4;
        this.f4417i = str5;
    }

    /* renamed from: a */
    public UMEnvelope m10653a(int i) {
        this.f4412d = i;
        m10635d(true);
        return this;
    }

    /* renamed from: b */
    public UMEnvelope m10645b(int i) {
        this.f4413e = i;
        m10631e(true);
        return this;
    }

    /* renamed from: c */
    public UMEnvelope m10641c(int i) {
        this.f4414f = i;
        m10629f(true);
        return this;
    }

    /* renamed from: d */
    public UMEnvelope m10637d(int i) {
        this.f4418j = i;
        m10621j(true);
        return this;
    }

    /* renamed from: e */
    public EnumC0700e fieldForId(int i) {
        return EnumC0700e.m10598a(i);
    }

    /* renamed from: a */
    public UMEnvelope m10647a(byte[] bArr) {
        m10649a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: a */
    public UMEnvelope m10649a(ByteBuffer byteBuffer) {
        this.f4415g = byteBuffer;
        return this;
    }

    /* renamed from: a */
    private void m10651a(ObjectOutputStream objectOutputStream) {
        try {
            write(new TCompactProtocol(new TIOStreamTransport(objectOutputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m10652a(ObjectInputStream objectInputStream) {
        try {
            this.f4407C = (byte) 0;
            read(new TCompactProtocol(new TIOStreamTransport(objectInputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }

    public UMEnvelope(UMEnvelope eVar) {
        this.f4407C = (byte) 0;
        this.f4408D = new EnumC0700e[]{EnumC0700e.CODEX};
        this.f4407C = eVar.f4407C;
        if (eVar.m10638d()) {
            this.f4409a = eVar.f4409a;
        }
        if (eVar.m10628g()) {
            this.f4410b = eVar.f4410b;
        }
        if (eVar.m10622j()) {
            this.f4411c = eVar.f4411c;
        }
        this.f4412d = eVar.f4412d;
        this.f4413e = eVar.f4413e;
        this.f4414f = eVar.f4414f;
        if (eVar.m10608w()) {
            this.f4415g = TBaseHelper.m10551d(eVar.f4415g);
        }
        if (eVar.m10605z()) {
            this.f4416h = eVar.f4416h;
        }
        if (eVar.m10670C()) {
            this.f4417i = eVar.f4417i;
        }
        this.f4418j = eVar.f4418j;
    }
}
