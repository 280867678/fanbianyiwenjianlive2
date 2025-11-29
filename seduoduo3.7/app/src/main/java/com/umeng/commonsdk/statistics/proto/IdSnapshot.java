package com.umeng.commonsdk.statistics.proto;

import com.lody.virtual.server.p371pm.VUserManagerService;
import com.umeng.commonsdk.proguard.EncodingUtils;
import com.umeng.commonsdk.proguard.FieldMetaData;
import com.umeng.commonsdk.proguard.FieldValueMetaData;
import com.umeng.commonsdk.proguard.IScheme;
import com.umeng.commonsdk.proguard.SchemeFactory;
import com.umeng.commonsdk.proguard.StandardScheme;
import com.umeng.commonsdk.proguard.TBase;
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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.statistics.proto.b */
/* loaded from: classes2.dex */
public class IdSnapshot implements TBase<IdSnapshot, EnumC5089e>, Serializable, Cloneable {

    /* renamed from: a */
    public static final TStruct f34930a = new TStruct("IdSnapshot");

    /* renamed from: b */
    public static final TField f34931b = new TField("identity", (byte) 11, 1);

    /* renamed from: c */
    public static final TField f34932c = new TField("ts", (byte) 10, 2);

    /* renamed from: d */
    public static final TField f34933d = new TField(VUserManagerService.ATTR_USER_VERSION, (byte) 8, 3);

    /* renamed from: e */
    public static final Map<Class<? extends IScheme>, SchemeFactory> f34934e = new HashMap();

    /* renamed from: f */
    public static final Map<EnumC5089e, FieldMetaData> f34935f;

    /* renamed from: g */
    public String f34936g;

    /* renamed from: h */
    public long f34937h;

    /* renamed from: i */
    public int f34938i;

    /* renamed from: j */
    public byte f34939j = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$a */
    /* loaded from: classes2.dex */
    public static class C5085a extends StandardScheme<IdSnapshot> {
        public C5085a() {
        }

        /* renamed from: a */
        public void mo6347b(TProtocol ahVar, IdSnapshot bVar) throws TException {
            ahVar.mo6918i();
            while (true) {
                TField k = ahVar.mo6916k();
                byte b = k.f34532b;
                if (b == 0) {
                    break;
                }
                short s = k.f34533c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            TProtocolUtil.m6901a(ahVar, b);
                        } else if (b == 8) {
                            bVar.f34938i = ahVar.mo6905v();
                            bVar.m6427c(true);
                        } else {
                            TProtocolUtil.m6901a(ahVar, b);
                        }
                    } else if (b == 10) {
                        bVar.f34937h = ahVar.mo6904w();
                        bVar.m6429b(true);
                    } else {
                        TProtocolUtil.m6901a(ahVar, b);
                    }
                } else if (b == 11) {
                    bVar.f34936g = ahVar.mo6902y();
                    bVar.m6430a(true);
                } else {
                    TProtocolUtil.m6901a(ahVar, b);
                }
                ahVar.mo6915l();
            }
            ahVar.mo6917j();
            if (!bVar.m6425e()) {
                throw new TProtocolException("Required field 'ts' was not found in serialized data! Struct: " + toString());
            } else if (bVar.m6423g()) {
                bVar.m6422h();
            } else {
                throw new TProtocolException("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
        }

        /* renamed from: b */
        public void mo6349a(TProtocol ahVar, IdSnapshot bVar) throws TException {
            bVar.m6422h();
            ahVar.mo6928a(IdSnapshot.f34930a);
            if (bVar.f34936g != null) {
                ahVar.mo6931a(IdSnapshot.f34931b);
                ahVar.mo6927a(bVar.f34936g);
                ahVar.mo6922e();
            }
            ahVar.mo6931a(IdSnapshot.f34932c);
            ahVar.mo6932a(bVar.f34937h);
            ahVar.mo6922e();
            ahVar.mo6931a(IdSnapshot.f34933d);
            ahVar.mo6933a(bVar.f34938i);
            ahVar.mo6922e();
            ahVar.mo6921f();
            ahVar.mo6923d();
        }
    }

    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$b */
    /* loaded from: classes2.dex */
    private static class C5086b implements SchemeFactory {
        public C5086b() {
        }

        /* renamed from: a */
        public C5085a mo6344b() {
            return new C5085a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$c */
    /* loaded from: classes2.dex */
    public static class C5087c extends TupleScheme<IdSnapshot> {
        public C5087c() {
        }

        /* renamed from: a */
        public void mo6349a(TProtocol ahVar, IdSnapshot bVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo6927a(bVar.f34936g);
            anVar.mo6932a(bVar.f34937h);
            anVar.mo6933a(bVar.f34938i);
        }

        /* renamed from: b */
        public void mo6347b(TProtocol ahVar, IdSnapshot bVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            bVar.f34936g = anVar.mo6902y();
            bVar.m6430a(true);
            bVar.f34937h = anVar.mo6904w();
            bVar.m6429b(true);
            bVar.f34938i = anVar.mo6905v();
            bVar.m6427c(true);
        }
    }

    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$d */
    /* loaded from: classes2.dex */
    private static class C5088d implements SchemeFactory {
        public C5088d() {
        }

        /* renamed from: a */
        public C5087c mo6344b() {
            return new C5087c();
        }
    }

    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$e */
    /* loaded from: classes2.dex */
    public enum EnumC5089e implements TFieldIdEnum {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, VUserManagerService.ATTR_USER_VERSION);
        

        /* renamed from: d */
        public static final Map<String, EnumC5089e> f34943d = new HashMap();

        /* renamed from: f */
        public final short f34945f;

        /* renamed from: g */
        public final String f34946g;

        static {
            Iterator it = EnumSet.allOf(EnumC5089e.class).iterator();
            while (it.hasNext()) {
                EnumC5089e eVar = (EnumC5089e) it.next();
                f34943d.put(eVar.m6411c(), eVar);
            }
        }

        EnumC5089e(short s, String str) {
            this.f34945f = s;
            this.f34946g = str;
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo6343a() {
            return this.f34945f;
        }

        /* renamed from: c */
        public String m6411c() {
            return this.f34946g;
        }
    }

    static {
        f34934e.put(StandardScheme.class, new C5086b());
        f34934e.put(TupleScheme.class, new C5088d());
        EnumMap enumMap = new EnumMap(EnumC5089e.class);
        enumMap.put((EnumMap) EnumC5089e.IDENTITY, (EnumC5089e) new FieldMetaData("identity", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5089e.TS, (EnumC5089e) new FieldMetaData("ts", (byte) 1, new FieldValueMetaData((byte) 10)));
        enumMap.put((EnumMap) EnumC5089e.VERSION, (EnumC5089e) new FieldMetaData(VUserManagerService.ATTR_USER_VERSION, (byte) 1, new FieldValueMetaData((byte) 8)));
        f34935f = Collections.unmodifiableMap(enumMap);
        FieldMetaData.m6798a(IdSnapshot.class, f34935f);
    }

    /* renamed from: a */
    public IdSnapshot m6431a(String str) {
        this.f34936g = str;
        return this;
    }

    /* renamed from: b */
    public void m6429b(boolean z) {
        this.f34939j = EncodingUtils.m6832a(this.f34939j, 0, z);
    }

    /* renamed from: c */
    public String m6428c() {
        return this.f34936g;
    }

    /* renamed from: d */
    public long m6426d() {
        return this.f34937h;
    }

    /* renamed from: e */
    public boolean m6425e() {
        return EncodingUtils.m6833a(this.f34939j, 0);
    }

    /* renamed from: f */
    public int m6424f() {
        return this.f34938i;
    }

    /* renamed from: g */
    public boolean m6423g() {
        return EncodingUtils.m6833a(this.f34939j, 1);
    }

    /* renamed from: h */
    public void m6422h() throws TException {
        if (this.f34936g == null) {
            throw new TProtocolException("Required field 'identity' was not present! Struct: " + toString());
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        String str = this.f34936g;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f34937h);
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f34938i);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a */
    public void m6430a(boolean z) {
        if (!z) {
            this.f34936g = null;
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: b */
    public void mo6365b(TProtocol ahVar) throws TException {
        f34934e.get(ahVar.mo6895c()).mo6344b().mo6349a(ahVar, this);
    }

    /* renamed from: c */
    public void m6427c(boolean z) {
        this.f34939j = EncodingUtils.m6832a(this.f34939j, 1, z);
    }

    /* renamed from: a */
    public IdSnapshot m6432a(long j) {
        this.f34937h = j;
        m6429b(true);
        return this;
    }

    /* renamed from: a */
    public IdSnapshot m6433a(int i) {
        this.f34938i = i;
        m6427c(true);
        return this;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: a */
    public void mo6367a(TProtocol ahVar) throws TException {
        f34934e.get(ahVar.mo6895c()).mo6344b().mo6347b(ahVar, this);
    }
}
