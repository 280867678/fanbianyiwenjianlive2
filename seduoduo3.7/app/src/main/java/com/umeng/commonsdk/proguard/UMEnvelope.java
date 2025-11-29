package com.umeng.commonsdk.proguard;

import com.lody.virtual.server.p371pm.VUserManagerService;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.proguard.e */
/* loaded from: classes2.dex */
public class UMEnvelope implements TBase<UMEnvelope, EnumC5035e>, Serializable, Cloneable {

    /* renamed from: a */
    public static final TStruct f34558a = new TStruct("UMEnvelope");

    /* renamed from: b */
    public static final TField f34559b = new TField(VUserManagerService.ATTR_USER_VERSION, (byte) 11, 1);

    /* renamed from: c */
    public static final TField f34560c = new TField("address", (byte) 11, 2);

    /* renamed from: d */
    public static final TField f34561d = new TField("signature", (byte) 11, 3);

    /* renamed from: e */
    public static final TField f34562e = new TField("serial_num", (byte) 8, 4);

    /* renamed from: f */
    public static final TField f34563f = new TField("ts_secs", (byte) 8, 5);

    /* renamed from: g */
    public static final TField f34564g = new TField("length", (byte) 8, 6);

    /* renamed from: h */
    public static final TField f34565h = new TField("entity", (byte) 11, 7);

    /* renamed from: i */
    public static final TField f34566i = new TField("guid", (byte) 11, 8);

    /* renamed from: j */
    public static final TField f34567j = new TField("checksum", (byte) 11, 9);

    /* renamed from: k */
    public static final TField f34568k = new TField("codex", (byte) 8, 10);

    /* renamed from: l */
    public static final Map<Class<? extends IScheme>, SchemeFactory> f34569l = new HashMap();

    /* renamed from: m */
    public static final Map<EnumC5035e, FieldMetaData> f34570m;

    /* renamed from: n */
    public String f34571n;

    /* renamed from: o */
    public String f34572o;

    /* renamed from: p */
    public String f34573p;

    /* renamed from: q */
    public int f34574q;

    /* renamed from: r */
    public int f34575r;

    /* renamed from: s */
    public int f34576s;

    /* renamed from: t */
    public ByteBuffer f34577t;

    /* renamed from: u */
    public String f34578u;

    /* renamed from: v */
    public String f34579v;

    /* renamed from: w */
    public int f34580w;

    /* renamed from: x */
    public byte f34581x = 0;

    /* renamed from: y */
    public EnumC5035e[] f34582y = {EnumC5035e.CODEX};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UMEnvelope.java */
    /* renamed from: com.umeng.commonsdk.proguard.e$a */
    /* loaded from: classes2.dex */
    public static class C5031a extends StandardScheme<UMEnvelope> {
        public C5031a() {
        }

        /* renamed from: a */
        public void mo6347b(TProtocol ahVar, UMEnvelope eVar) throws TException {
            ahVar.mo6918i();
            while (true) {
                TField k = ahVar.mo6916k();
                byte b = k.f34532b;
                if (b == 0) {
                    ahVar.mo6917j();
                    if (!eVar.m6843q()) {
                        throw new TProtocolException("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    } else if (!eVar.m6842r()) {
                        throw new TProtocolException("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    } else if (eVar.m6841s()) {
                        eVar.m6865d();
                        return;
                    } else {
                        throw new TProtocolException("Required field 'length' was not found in serialized data! Struct: " + toString());
                    }
                } else {
                    switch (k.f34533c) {
                        case 1:
                            if (b != 11) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                eVar.f34571n = ahVar.mo6902y();
                                eVar.m6874a(true);
                                break;
                            }
                        case 2:
                            if (b != 11) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                eVar.f34572o = ahVar.mo6902y();
                                eVar.m6871b(true);
                                break;
                            }
                        case 3:
                            if (b != 11) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                eVar.f34573p = ahVar.mo6902y();
                                eVar.m6866c(true);
                                break;
                            }
                        case 4:
                            if (b != 8) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                eVar.f34574q = ahVar.mo6905v();
                                eVar.m6862d(true);
                                break;
                            }
                        case 5:
                            if (b != 8) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                eVar.f34575r = ahVar.mo6905v();
                                eVar.m6859e(true);
                                break;
                            }
                        case 6:
                            if (b != 8) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                eVar.f34576s = ahVar.mo6905v();
                                eVar.m6857f(true);
                                break;
                            }
                        case 7:
                            if (b != 11) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                eVar.f34577t = ahVar.mo6934a();
                                eVar.m6855g(true);
                                break;
                            }
                        case 8:
                            if (b != 11) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                eVar.f34578u = ahVar.mo6902y();
                                eVar.m6853h(true);
                                break;
                            }
                        case 9:
                            if (b != 11) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                eVar.f34579v = ahVar.mo6902y();
                                eVar.m6851i(true);
                                break;
                            }
                        case 10:
                            if (b != 8) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                eVar.f34580w = ahVar.mo6905v();
                                eVar.m6849j(true);
                                break;
                            }
                        default:
                            TProtocolUtil.m6901a(ahVar, b);
                            break;
                    }
                    ahVar.mo6915l();
                }
            }
        }

        /* renamed from: b */
        public void mo6349a(TProtocol ahVar, UMEnvelope eVar) throws TException {
            eVar.m6865d();
            ahVar.mo6928a(UMEnvelope.f34558a);
            if (eVar.f34571n != null) {
                ahVar.mo6931a(UMEnvelope.f34559b);
                ahVar.mo6927a(eVar.f34571n);
                ahVar.mo6922e();
            }
            if (eVar.f34572o != null) {
                ahVar.mo6931a(UMEnvelope.f34560c);
                ahVar.mo6927a(eVar.f34572o);
                ahVar.mo6922e();
            }
            if (eVar.f34573p != null) {
                ahVar.mo6931a(UMEnvelope.f34561d);
                ahVar.mo6927a(eVar.f34573p);
                ahVar.mo6922e();
            }
            ahVar.mo6931a(UMEnvelope.f34562e);
            ahVar.mo6933a(eVar.f34574q);
            ahVar.mo6922e();
            ahVar.mo6931a(UMEnvelope.f34563f);
            ahVar.mo6933a(eVar.f34575r);
            ahVar.mo6922e();
            ahVar.mo6931a(UMEnvelope.f34564g);
            ahVar.mo6933a(eVar.f34576s);
            ahVar.mo6922e();
            if (eVar.f34577t != null) {
                ahVar.mo6931a(UMEnvelope.f34565h);
                ahVar.mo6926a(eVar.f34577t);
                ahVar.mo6922e();
            }
            if (eVar.f34578u != null) {
                ahVar.mo6931a(UMEnvelope.f34566i);
                ahVar.mo6927a(eVar.f34578u);
                ahVar.mo6922e();
            }
            if (eVar.f34579v != null) {
                ahVar.mo6931a(UMEnvelope.f34567j);
                ahVar.mo6927a(eVar.f34579v);
                ahVar.mo6922e();
            }
            if (eVar.m6869c()) {
                ahVar.mo6931a(UMEnvelope.f34568k);
                ahVar.mo6933a(eVar.f34580w);
                ahVar.mo6922e();
            }
            ahVar.mo6921f();
            ahVar.mo6923d();
        }
    }

    /* compiled from: UMEnvelope.java */
    /* renamed from: com.umeng.commonsdk.proguard.e$b */
    /* loaded from: classes2.dex */
    private static class C5032b implements SchemeFactory {
        public C5032b() {
        }

        /* renamed from: a */
        public C5031a mo6344b() {
            return new C5031a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UMEnvelope.java */
    /* renamed from: com.umeng.commonsdk.proguard.e$c */
    /* loaded from: classes2.dex */
    public static class C5033c extends TupleScheme<UMEnvelope> {
        public C5033c() {
        }

        /* renamed from: a */
        public void mo6349a(TProtocol ahVar, UMEnvelope eVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo6927a(eVar.f34571n);
            anVar.mo6927a(eVar.f34572o);
            anVar.mo6927a(eVar.f34573p);
            anVar.mo6933a(eVar.f34574q);
            anVar.mo6933a(eVar.f34575r);
            anVar.mo6933a(eVar.f34576s);
            anVar.mo6926a(eVar.f34577t);
            anVar.mo6927a(eVar.f34578u);
            anVar.mo6927a(eVar.f34579v);
            BitSet bitSet = new BitSet();
            if (eVar.m6869c()) {
                bitSet.set(0);
            }
            anVar.m6899a(bitSet, 1);
            if (eVar.m6869c()) {
                anVar.mo6933a(eVar.f34580w);
            }
        }

        /* renamed from: b */
        public void mo6347b(TProtocol ahVar, UMEnvelope eVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            eVar.f34571n = anVar.mo6902y();
            eVar.m6874a(true);
            eVar.f34572o = anVar.mo6902y();
            eVar.m6871b(true);
            eVar.f34573p = anVar.mo6902y();
            eVar.m6866c(true);
            eVar.f34574q = anVar.mo6905v();
            eVar.m6862d(true);
            eVar.f34575r = anVar.mo6905v();
            eVar.m6859e(true);
            eVar.f34576s = anVar.mo6905v();
            eVar.m6857f(true);
            eVar.f34577t = anVar.mo6934a();
            eVar.m6855g(true);
            eVar.f34578u = anVar.mo6902y();
            eVar.m6853h(true);
            eVar.f34579v = anVar.mo6902y();
            eVar.m6851i(true);
            if (anVar.mo6897b(1).get(0)) {
                eVar.f34580w = anVar.mo6905v();
                eVar.m6849j(true);
            }
        }
    }

    /* compiled from: UMEnvelope.java */
    /* renamed from: com.umeng.commonsdk.proguard.e$d */
    /* loaded from: classes2.dex */
    private static class C5034d implements SchemeFactory {
        public C5034d() {
        }

        /* renamed from: a */
        public C5033c mo6344b() {
            return new C5033c();
        }
    }

    /* compiled from: UMEnvelope.java */
    /* renamed from: com.umeng.commonsdk.proguard.e$e */
    /* loaded from: classes2.dex */
    public enum EnumC5035e implements TFieldIdEnum {
        VERSION(1, VUserManagerService.ATTR_USER_VERSION),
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
        public static final Map<String, EnumC5035e> f34593k = new HashMap();

        /* renamed from: m */
        public final short f34595m;

        /* renamed from: n */
        public final String f34596n;

        static {
            Iterator it = EnumSet.allOf(EnumC5035e.class).iterator();
            while (it.hasNext()) {
                EnumC5035e eVar = (EnumC5035e) it.next();
                f34593k.put(eVar.m6834c(), eVar);
            }
        }

        EnumC5035e(short s, String str) {
            this.f34595m = s;
            this.f34596n = str;
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo6343a() {
            return this.f34595m;
        }

        /* renamed from: c */
        public String m6834c() {
            return this.f34596n;
        }
    }

    static {
        f34569l.put(StandardScheme.class, new C5032b());
        f34569l.put(TupleScheme.class, new C5034d());
        EnumMap enumMap = new EnumMap(EnumC5035e.class);
        enumMap.put((EnumMap) EnumC5035e.VERSION, (EnumC5035e) new FieldMetaData(VUserManagerService.ATTR_USER_VERSION, (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5035e.ADDRESS, (EnumC5035e) new FieldMetaData("address", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5035e.SIGNATURE, (EnumC5035e) new FieldMetaData("signature", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5035e.SERIAL_NUM, (EnumC5035e) new FieldMetaData("serial_num", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC5035e.TS_SECS, (EnumC5035e) new FieldMetaData("ts_secs", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC5035e.LENGTH, (EnumC5035e) new FieldMetaData("length", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC5035e.ENTITY, (EnumC5035e) new FieldMetaData("entity", (byte) 1, new FieldValueMetaData((byte) 11, true)));
        enumMap.put((EnumMap) EnumC5035e.GUID, (EnumC5035e) new FieldMetaData("guid", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5035e.CHECKSUM, (EnumC5035e) new FieldMetaData("checksum", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5035e.CODEX, (EnumC5035e) new FieldMetaData("codex", (byte) 2, new FieldValueMetaData((byte) 8)));
        f34570m = Collections.unmodifiableMap(enumMap);
        FieldMetaData.m6798a(UMEnvelope.class, f34570m);
    }

    /* renamed from: a */
    public UMEnvelope m6876a(String str) {
        this.f34571n = str;
        return this;
    }

    /* renamed from: b */
    public UMEnvelope m6872b(String str) {
        this.f34572o = str;
        return this;
    }

    /* renamed from: c */
    public UMEnvelope m6867c(String str) {
        this.f34573p = str;
        return this;
    }

    /* renamed from: d */
    public void m6862d(boolean z) {
        this.f34581x = EncodingUtils.m6832a(this.f34581x, 0, z);
    }

    /* renamed from: q */
    public boolean m6843q() {
        return EncodingUtils.m6833a(this.f34581x, 0);
    }

    /* renamed from: r */
    public boolean m6842r() {
        return EncodingUtils.m6833a(this.f34581x, 1);
    }

    /* renamed from: s */
    public boolean m6841s() {
        return EncodingUtils.m6833a(this.f34581x, 2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.f34571n;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f34572o;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.f34573p;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.f34574q);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.f34575r);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f34576s);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.f34577t;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            TBaseHelper.m6820a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.f34578u;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.f34579v;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (m6869c()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.f34580w);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a */
    public void m6874a(boolean z) {
        if (!z) {
            this.f34571n = null;
        }
    }

    /* renamed from: b */
    public void m6871b(boolean z) {
        if (!z) {
            this.f34572o = null;
        }
    }

    /* renamed from: c */
    public void m6866c(boolean z) {
        if (!z) {
            this.f34573p = null;
        }
    }

    /* renamed from: d */
    public UMEnvelope m6863d(String str) {
        this.f34578u = str;
        return this;
    }

    /* renamed from: e */
    public void m6859e(boolean z) {
        this.f34581x = EncodingUtils.m6832a(this.f34581x, 1, z);
    }

    /* renamed from: f */
    public void m6857f(boolean z) {
        this.f34581x = EncodingUtils.m6832a(this.f34581x, 2, z);
    }

    /* renamed from: g */
    public void m6855g(boolean z) {
        if (!z) {
            this.f34577t = null;
        }
    }

    /* renamed from: h */
    public void m6853h(boolean z) {
        if (!z) {
            this.f34578u = null;
        }
    }

    /* renamed from: i */
    public void m6851i(boolean z) {
        if (!z) {
            this.f34579v = null;
        }
    }

    /* renamed from: j */
    public void m6849j(boolean z) {
        this.f34581x = EncodingUtils.m6832a(this.f34581x, 3, z);
    }

    /* renamed from: a */
    public UMEnvelope m6877a(int i) {
        this.f34574q = i;
        m6862d(true);
        return this;
    }

    /* renamed from: b */
    public UMEnvelope m6873b(int i) {
        this.f34575r = i;
        m6859e(true);
        return this;
    }

    /* renamed from: c */
    public UMEnvelope m6868c(int i) {
        this.f34576s = i;
        m6857f(true);
        return this;
    }

    /* renamed from: d */
    public UMEnvelope m6864d(int i) {
        this.f34580w = i;
        m6849j(true);
        return this;
    }

    /* renamed from: e */
    public UMEnvelope m6860e(String str) {
        this.f34579v = str;
        return this;
    }

    /* renamed from: a */
    public UMEnvelope m6875a(ByteBuffer byteBuffer) {
        this.f34577t = byteBuffer;
        return this;
    }

    /* renamed from: b */
    public UMEnvelope m6870b(byte[] bArr) {
        m6875a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: c */
    public boolean m6869c() {
        return EncodingUtils.m6833a(this.f34581x, 3);
    }

    /* renamed from: d */
    public void m6865d() throws TException {
        if (this.f34571n == null) {
            throw new TProtocolException("Required field 'version' was not present! Struct: " + toString());
        } else if (this.f34572o == null) {
            throw new TProtocolException("Required field 'address' was not present! Struct: " + toString());
        } else if (this.f34573p == null) {
            throw new TProtocolException("Required field 'signature' was not present! Struct: " + toString());
        } else if (this.f34577t == null) {
            throw new TProtocolException("Required field 'entity' was not present! Struct: " + toString());
        } else if (this.f34578u == null) {
            throw new TProtocolException("Required field 'guid' was not present! Struct: " + toString());
        } else if (this.f34579v == null) {
            throw new TProtocolException("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: a */
    public void mo6367a(TProtocol ahVar) throws TException {
        f34569l.get(ahVar.mo6895c()).mo6344b().mo6347b(ahVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: b */
    public void mo6365b(TProtocol ahVar) throws TException {
        f34569l.get(ahVar.mo6895c()).mo6344b().mo6349a(ahVar, this);
    }
}
