package com.umeng.commonsdk.stateless;

import com.lody.virtual.server.p371pm.VUserManagerService;
import com.umeng.commonsdk.proguard.EncodingUtils;
import com.umeng.commonsdk.proguard.FieldMetaData;
import com.umeng.commonsdk.proguard.FieldValueMetaData;
import com.umeng.commonsdk.proguard.IScheme;
import com.umeng.commonsdk.proguard.SchemeFactory;
import com.umeng.commonsdk.proguard.StandardScheme;
import com.umeng.commonsdk.proguard.TBase;
import com.umeng.commonsdk.proguard.TBaseHelper;
import com.umeng.commonsdk.proguard.TException;
import com.umeng.commonsdk.proguard.TField;
import com.umeng.commonsdk.proguard.TFieldIdEnum;
import com.umeng.commonsdk.proguard.TProtocol;
import com.umeng.commonsdk.proguard.TProtocolException;
import com.umeng.commonsdk.proguard.TProtocolUtil;
import com.umeng.commonsdk.proguard.TStruct;
import com.umeng.commonsdk.proguard.TTupleProtocol;
import com.umeng.commonsdk.proguard.TupleScheme;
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
/* loaded from: classes2.dex */
public class UMSLEnvelope implements TBase<UMSLEnvelope, EnumC5051e>, Serializable, Cloneable {

    /* renamed from: a */
    public static final TStruct f34655a = new TStruct("UMSLEnvelope");

    /* renamed from: b */
    public static final TField f34656b = new TField(VUserManagerService.ATTR_USER_VERSION, (byte) 11, 1);

    /* renamed from: c */
    public static final TField f34657c = new TField("address", (byte) 11, 2);

    /* renamed from: d */
    public static final TField f34658d = new TField("signature", (byte) 11, 3);

    /* renamed from: e */
    public static final TField f34659e = new TField("serial_num", (byte) 8, 4);

    /* renamed from: f */
    public static final TField f34660f = new TField("ts_secs", (byte) 8, 5);

    /* renamed from: g */
    public static final TField f34661g = new TField("length", (byte) 8, 6);

    /* renamed from: h */
    public static final TField f34662h = new TField("entity", (byte) 11, 7);

    /* renamed from: i */
    public static final TField f34663i = new TField("guid", (byte) 11, 8);

    /* renamed from: j */
    public static final TField f34664j = new TField("checksum", (byte) 11, 9);

    /* renamed from: k */
    public static final TField f34665k = new TField("codex", (byte) 8, 10);

    /* renamed from: l */
    public static final Map<Class<? extends IScheme>, SchemeFactory> f34666l = new HashMap();

    /* renamed from: m */
    public static final Map<EnumC5051e, FieldMetaData> f34667m;

    /* renamed from: n */
    public String f34668n;

    /* renamed from: o */
    public String f34669o;

    /* renamed from: p */
    public String f34670p;

    /* renamed from: q */
    public int f34671q;

    /* renamed from: r */
    public int f34672r;

    /* renamed from: s */
    public int f34673s;

    /* renamed from: t */
    public ByteBuffer f34674t;

    /* renamed from: u */
    public String f34675u;

    /* renamed from: v */
    public String f34676v;

    /* renamed from: w */
    public int f34677w;

    /* renamed from: x */
    public byte f34678x = 0;

    /* renamed from: y */
    public EnumC5051e[] f34679y = {EnumC5051e.CODEX};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UMSLEnvelope.java */
    /* renamed from: com.umeng.commonsdk.stateless.b$a */
    /* loaded from: classes2.dex */
    public static class C5047a extends StandardScheme<UMSLEnvelope> {
        public C5047a() {
        }

        /* renamed from: a */
        public void mo6347b(TProtocol ahVar, UMSLEnvelope bVar) throws TException {
            ahVar.mo6918i();
            while (true) {
                TField k = ahVar.mo6916k();
                byte b = k.f34532b;
                if (b == 0) {
                    ahVar.mo6917j();
                    if (!bVar.m6753q()) {
                        throw new TProtocolException("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    } else if (!bVar.m6752r()) {
                        throw new TProtocolException("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    } else if (bVar.m6751s()) {
                        bVar.m6775d();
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
                                bVar.f34668n = ahVar.mo6902y();
                                bVar.m6784a(true);
                                break;
                            }
                        case 2:
                            if (b != 11) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                bVar.f34669o = ahVar.mo6902y();
                                bVar.m6781b(true);
                                break;
                            }
                        case 3:
                            if (b != 11) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                bVar.f34670p = ahVar.mo6902y();
                                bVar.m6776c(true);
                                break;
                            }
                        case 4:
                            if (b != 8) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                bVar.f34671q = ahVar.mo6905v();
                                bVar.m6772d(true);
                                break;
                            }
                        case 5:
                            if (b != 8) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                bVar.f34672r = ahVar.mo6905v();
                                bVar.m6769e(true);
                                break;
                            }
                        case 6:
                            if (b != 8) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                bVar.f34673s = ahVar.mo6905v();
                                bVar.m6767f(true);
                                break;
                            }
                        case 7:
                            if (b != 11) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                bVar.f34674t = ahVar.mo6934a();
                                bVar.m6765g(true);
                                break;
                            }
                        case 8:
                            if (b != 11) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                bVar.f34675u = ahVar.mo6902y();
                                bVar.m6763h(true);
                                break;
                            }
                        case 9:
                            if (b != 11) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                bVar.f34676v = ahVar.mo6902y();
                                bVar.m6761i(true);
                                break;
                            }
                        case 10:
                            if (b != 8) {
                                TProtocolUtil.m6901a(ahVar, b);
                                break;
                            } else {
                                bVar.f34677w = ahVar.mo6905v();
                                bVar.m6759j(true);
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
        public void mo6349a(TProtocol ahVar, UMSLEnvelope bVar) throws TException {
            bVar.m6775d();
            ahVar.mo6928a(UMSLEnvelope.f34655a);
            if (bVar.f34668n != null) {
                ahVar.mo6931a(UMSLEnvelope.f34656b);
                ahVar.mo6927a(bVar.f34668n);
                ahVar.mo6922e();
            }
            if (bVar.f34669o != null) {
                ahVar.mo6931a(UMSLEnvelope.f34657c);
                ahVar.mo6927a(bVar.f34669o);
                ahVar.mo6922e();
            }
            if (bVar.f34670p != null) {
                ahVar.mo6931a(UMSLEnvelope.f34658d);
                ahVar.mo6927a(bVar.f34670p);
                ahVar.mo6922e();
            }
            ahVar.mo6931a(UMSLEnvelope.f34659e);
            ahVar.mo6933a(bVar.f34671q);
            ahVar.mo6922e();
            ahVar.mo6931a(UMSLEnvelope.f34660f);
            ahVar.mo6933a(bVar.f34672r);
            ahVar.mo6922e();
            ahVar.mo6931a(UMSLEnvelope.f34661g);
            ahVar.mo6933a(bVar.f34673s);
            ahVar.mo6922e();
            if (bVar.f34674t != null) {
                ahVar.mo6931a(UMSLEnvelope.f34662h);
                ahVar.mo6926a(bVar.f34674t);
                ahVar.mo6922e();
            }
            if (bVar.f34675u != null) {
                ahVar.mo6931a(UMSLEnvelope.f34663i);
                ahVar.mo6927a(bVar.f34675u);
                ahVar.mo6922e();
            }
            if (bVar.f34676v != null) {
                ahVar.mo6931a(UMSLEnvelope.f34664j);
                ahVar.mo6927a(bVar.f34676v);
                ahVar.mo6922e();
            }
            if (bVar.m6779c()) {
                ahVar.mo6931a(UMSLEnvelope.f34665k);
                ahVar.mo6933a(bVar.f34677w);
                ahVar.mo6922e();
            }
            ahVar.mo6921f();
            ahVar.mo6923d();
        }
    }

    /* compiled from: UMSLEnvelope.java */
    /* renamed from: com.umeng.commonsdk.stateless.b$b */
    /* loaded from: classes2.dex */
    private static class C5048b implements SchemeFactory {
        public C5048b() {
        }

        /* renamed from: a */
        public C5047a mo6344b() {
            return new C5047a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UMSLEnvelope.java */
    /* renamed from: com.umeng.commonsdk.stateless.b$c */
    /* loaded from: classes2.dex */
    public static class C5049c extends TupleScheme<UMSLEnvelope> {
        public C5049c() {
        }

        /* renamed from: a */
        public void mo6349a(TProtocol ahVar, UMSLEnvelope bVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo6927a(bVar.f34668n);
            anVar.mo6927a(bVar.f34669o);
            anVar.mo6927a(bVar.f34670p);
            anVar.mo6933a(bVar.f34671q);
            anVar.mo6933a(bVar.f34672r);
            anVar.mo6933a(bVar.f34673s);
            anVar.mo6926a(bVar.f34674t);
            anVar.mo6927a(bVar.f34675u);
            anVar.mo6927a(bVar.f34676v);
            BitSet bitSet = new BitSet();
            if (bVar.m6779c()) {
                bitSet.set(0);
            }
            anVar.m6899a(bitSet, 1);
            if (bVar.m6779c()) {
                anVar.mo6933a(bVar.f34677w);
            }
        }

        /* renamed from: b */
        public void mo6347b(TProtocol ahVar, UMSLEnvelope bVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            bVar.f34668n = anVar.mo6902y();
            bVar.m6784a(true);
            bVar.f34669o = anVar.mo6902y();
            bVar.m6781b(true);
            bVar.f34670p = anVar.mo6902y();
            bVar.m6776c(true);
            bVar.f34671q = anVar.mo6905v();
            bVar.m6772d(true);
            bVar.f34672r = anVar.mo6905v();
            bVar.m6769e(true);
            bVar.f34673s = anVar.mo6905v();
            bVar.m6767f(true);
            bVar.f34674t = anVar.mo6934a();
            bVar.m6765g(true);
            bVar.f34675u = anVar.mo6902y();
            bVar.m6763h(true);
            bVar.f34676v = anVar.mo6902y();
            bVar.m6761i(true);
            if (anVar.mo6897b(1).get(0)) {
                bVar.f34677w = anVar.mo6905v();
                bVar.m6759j(true);
            }
        }
    }

    /* compiled from: UMSLEnvelope.java */
    /* renamed from: com.umeng.commonsdk.stateless.b$d */
    /* loaded from: classes2.dex */
    private static class C5050d implements SchemeFactory {
        public C5050d() {
        }

        /* renamed from: a */
        public C5049c mo6344b() {
            return new C5049c();
        }
    }

    /* compiled from: UMSLEnvelope.java */
    /* renamed from: com.umeng.commonsdk.stateless.b$e */
    /* loaded from: classes2.dex */
    public enum EnumC5051e implements TFieldIdEnum {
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
        public static final Map<String, EnumC5051e> f34690k = new HashMap();

        /* renamed from: m */
        public final short f34692m;

        /* renamed from: n */
        public final String f34693n;

        static {
            Iterator it = EnumSet.allOf(EnumC5051e.class).iterator();
            while (it.hasNext()) {
                EnumC5051e eVar = (EnumC5051e) it.next();
                f34690k.put(eVar.m6744c(), eVar);
            }
        }

        EnumC5051e(short s, String str) {
            this.f34692m = s;
            this.f34693n = str;
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo6343a() {
            return this.f34692m;
        }

        /* renamed from: c */
        public String m6744c() {
            return this.f34693n;
        }
    }

    static {
        f34666l.put(StandardScheme.class, new C5048b());
        f34666l.put(TupleScheme.class, new C5050d());
        EnumMap enumMap = new EnumMap(EnumC5051e.class);
        enumMap.put((EnumMap) EnumC5051e.VERSION, (EnumC5051e) new FieldMetaData(VUserManagerService.ATTR_USER_VERSION, (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5051e.ADDRESS, (EnumC5051e) new FieldMetaData("address", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5051e.SIGNATURE, (EnumC5051e) new FieldMetaData("signature", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5051e.SERIAL_NUM, (EnumC5051e) new FieldMetaData("serial_num", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC5051e.TS_SECS, (EnumC5051e) new FieldMetaData("ts_secs", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC5051e.LENGTH, (EnumC5051e) new FieldMetaData("length", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC5051e.ENTITY, (EnumC5051e) new FieldMetaData("entity", (byte) 1, new FieldValueMetaData((byte) 11, true)));
        enumMap.put((EnumMap) EnumC5051e.GUID, (EnumC5051e) new FieldMetaData("guid", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5051e.CHECKSUM, (EnumC5051e) new FieldMetaData("checksum", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5051e.CODEX, (EnumC5051e) new FieldMetaData("codex", (byte) 2, new FieldValueMetaData((byte) 8)));
        f34667m = Collections.unmodifiableMap(enumMap);
        FieldMetaData.m6798a(UMSLEnvelope.class, f34667m);
    }

    /* renamed from: a */
    public UMSLEnvelope m6786a(String str) {
        this.f34668n = str;
        return this;
    }

    /* renamed from: b */
    public UMSLEnvelope m6782b(String str) {
        this.f34669o = str;
        return this;
    }

    /* renamed from: c */
    public UMSLEnvelope m6777c(String str) {
        this.f34670p = str;
        return this;
    }

    /* renamed from: d */
    public void m6772d(boolean z) {
        this.f34678x = EncodingUtils.m6832a(this.f34678x, 0, z);
    }

    /* renamed from: q */
    public boolean m6753q() {
        return EncodingUtils.m6833a(this.f34678x, 0);
    }

    /* renamed from: r */
    public boolean m6752r() {
        return EncodingUtils.m6833a(this.f34678x, 1);
    }

    /* renamed from: s */
    public boolean m6751s() {
        return EncodingUtils.m6833a(this.f34678x, 2);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMSLEnvelope(");
        sb.append("version:");
        String str = this.f34668n;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f34669o;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.f34670p;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.f34671q);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.f34672r);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f34673s);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.f34674t;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            TBaseHelper.m6820a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.f34675u;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.f34676v;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (m6779c()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.f34677w);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a */
    public void m6784a(boolean z) {
        if (!z) {
            this.f34668n = null;
        }
    }

    /* renamed from: b */
    public void m6781b(boolean z) {
        if (!z) {
            this.f34669o = null;
        }
    }

    /* renamed from: c */
    public void m6776c(boolean z) {
        if (!z) {
            this.f34670p = null;
        }
    }

    /* renamed from: d */
    public UMSLEnvelope m6773d(String str) {
        this.f34675u = str;
        return this;
    }

    /* renamed from: e */
    public void m6769e(boolean z) {
        this.f34678x = EncodingUtils.m6832a(this.f34678x, 1, z);
    }

    /* renamed from: f */
    public void m6767f(boolean z) {
        this.f34678x = EncodingUtils.m6832a(this.f34678x, 2, z);
    }

    /* renamed from: g */
    public void m6765g(boolean z) {
        if (!z) {
            this.f34674t = null;
        }
    }

    /* renamed from: h */
    public void m6763h(boolean z) {
        if (!z) {
            this.f34675u = null;
        }
    }

    /* renamed from: i */
    public void m6761i(boolean z) {
        if (!z) {
            this.f34676v = null;
        }
    }

    /* renamed from: j */
    public void m6759j(boolean z) {
        this.f34678x = EncodingUtils.m6832a(this.f34678x, 3, z);
    }

    /* renamed from: a */
    public UMSLEnvelope m6787a(int i) {
        this.f34671q = i;
        m6772d(true);
        return this;
    }

    /* renamed from: b */
    public UMSLEnvelope m6783b(int i) {
        this.f34672r = i;
        m6769e(true);
        return this;
    }

    /* renamed from: c */
    public UMSLEnvelope m6778c(int i) {
        this.f34673s = i;
        m6767f(true);
        return this;
    }

    /* renamed from: d */
    public UMSLEnvelope m6774d(int i) {
        this.f34677w = i;
        m6759j(true);
        return this;
    }

    /* renamed from: e */
    public UMSLEnvelope m6770e(String str) {
        this.f34676v = str;
        return this;
    }

    /* renamed from: a */
    public UMSLEnvelope m6785a(ByteBuffer byteBuffer) {
        this.f34674t = byteBuffer;
        return this;
    }

    /* renamed from: b */
    public UMSLEnvelope m6780b(byte[] bArr) {
        m6785a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* renamed from: c */
    public boolean m6779c() {
        return EncodingUtils.m6833a(this.f34678x, 3);
    }

    /* renamed from: d */
    public void m6775d() throws TException {
        if (this.f34668n == null) {
            throw new TProtocolException("Required field 'version' was not present! Struct: " + toString());
        } else if (this.f34669o == null) {
            throw new TProtocolException("Required field 'address' was not present! Struct: " + toString());
        } else if (this.f34670p == null) {
            throw new TProtocolException("Required field 'signature' was not present! Struct: " + toString());
        } else if (this.f34674t == null) {
            throw new TProtocolException("Required field 'entity' was not present! Struct: " + toString());
        } else if (this.f34675u == null) {
            throw new TProtocolException("Required field 'guid' was not present! Struct: " + toString());
        } else if (this.f34676v == null) {
            throw new TProtocolException("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: a */
    public void mo6367a(TProtocol ahVar) throws TException {
        f34666l.get(ahVar.mo6895c()).mo6344b().mo6347b(ahVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: b */
    public void mo6365b(TProtocol ahVar) throws TException {
        f34666l.get(ahVar.mo6895c()).mo6344b().mo6349a(ahVar, this);
    }
}
