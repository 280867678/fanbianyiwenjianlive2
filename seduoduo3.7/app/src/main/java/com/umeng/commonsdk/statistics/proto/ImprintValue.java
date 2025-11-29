package com.umeng.commonsdk.statistics.proto;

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
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.statistics.proto.e */
/* loaded from: classes2.dex */
public class ImprintValue implements TBase<ImprintValue, EnumC5107e>, Serializable, Cloneable {

    /* renamed from: a */
    public static final TStruct f34981a = new TStruct("ImprintValue");

    /* renamed from: b */
    public static final TField f34982b = new TField("value", (byte) 11, 1);

    /* renamed from: c */
    public static final TField f34983c = new TField("ts", (byte) 10, 2);

    /* renamed from: d */
    public static final TField f34984d = new TField("guid", (byte) 11, 3);

    /* renamed from: e */
    public static final Map<Class<? extends IScheme>, SchemeFactory> f34985e = new HashMap();

    /* renamed from: f */
    public static final Map<EnumC5107e, FieldMetaData> f34986f;

    /* renamed from: g */
    public String f34987g;

    /* renamed from: h */
    public long f34988h;

    /* renamed from: i */
    public String f34989i;

    /* renamed from: j */
    public byte f34990j = 0;

    /* renamed from: k */
    public EnumC5107e[] f34991k = {EnumC5107e.VALUE};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$a */
    /* loaded from: classes2.dex */
    public static class C5103a extends StandardScheme<ImprintValue> {
        public C5103a() {
        }

        /* renamed from: a */
        public void mo6347b(TProtocol ahVar, ImprintValue eVar) throws TException {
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
                        } else if (b == 11) {
                            eVar.f34989i = ahVar.mo6902y();
                            eVar.m6362c(true);
                        } else {
                            TProtocolUtil.m6901a(ahVar, b);
                        }
                    } else if (b == 10) {
                        eVar.f34988h = ahVar.mo6904w();
                        eVar.m6364b(true);
                    } else {
                        TProtocolUtil.m6901a(ahVar, b);
                    }
                } else if (b == 11) {
                    eVar.f34987g = ahVar.mo6902y();
                    eVar.m6366a(true);
                } else {
                    TProtocolUtil.m6901a(ahVar, b);
                }
                ahVar.mo6915l();
            }
            ahVar.mo6917j();
            if (eVar.m6359f()) {
                eVar.m6357h();
                return;
            }
            throw new TProtocolException("Required field 'ts' was not found in serialized data! Struct: " + toString());
        }

        /* renamed from: b */
        public void mo6349a(TProtocol ahVar, ImprintValue eVar) throws TException {
            eVar.m6357h();
            ahVar.mo6928a(ImprintValue.f34981a);
            if (eVar.f34987g != null && eVar.m6361d()) {
                ahVar.mo6931a(ImprintValue.f34982b);
                ahVar.mo6927a(eVar.f34987g);
                ahVar.mo6922e();
            }
            ahVar.mo6931a(ImprintValue.f34983c);
            ahVar.mo6932a(eVar.f34988h);
            ahVar.mo6922e();
            if (eVar.f34989i != null) {
                ahVar.mo6931a(ImprintValue.f34984d);
                ahVar.mo6927a(eVar.f34989i);
                ahVar.mo6922e();
            }
            ahVar.mo6921f();
            ahVar.mo6923d();
        }
    }

    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$b */
    /* loaded from: classes2.dex */
    private static class C5104b implements SchemeFactory {
        public C5104b() {
        }

        /* renamed from: a */
        public C5103a mo6344b() {
            return new C5103a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$c */
    /* loaded from: classes2.dex */
    public static class C5105c extends TupleScheme<ImprintValue> {
        public C5105c() {
        }

        /* renamed from: a */
        public void mo6349a(TProtocol ahVar, ImprintValue eVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo6932a(eVar.f34988h);
            anVar.mo6927a(eVar.f34989i);
            BitSet bitSet = new BitSet();
            if (eVar.m6361d()) {
                bitSet.set(0);
            }
            anVar.m6899a(bitSet, 1);
            if (eVar.m6361d()) {
                anVar.mo6927a(eVar.f34987g);
            }
        }

        /* renamed from: b */
        public void mo6347b(TProtocol ahVar, ImprintValue eVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            eVar.f34988h = anVar.mo6904w();
            eVar.m6364b(true);
            eVar.f34989i = anVar.mo6902y();
            eVar.m6362c(true);
            if (anVar.mo6897b(1).get(0)) {
                eVar.f34987g = anVar.mo6902y();
                eVar.m6366a(true);
            }
        }
    }

    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$d */
    /* loaded from: classes2.dex */
    private static class C5106d implements SchemeFactory {
        public C5106d() {
        }

        /* renamed from: a */
        public C5105c mo6344b() {
            return new C5105c();
        }
    }

    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$e */
    /* loaded from: classes2.dex */
    public enum EnumC5107e implements TFieldIdEnum {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");
        

        /* renamed from: d */
        public static final Map<String, EnumC5107e> f34995d = new HashMap();

        /* renamed from: f */
        public final short f34997f;

        /* renamed from: g */
        public final String f34998g;

        static {
            Iterator it = EnumSet.allOf(EnumC5107e.class).iterator();
            while (it.hasNext()) {
                EnumC5107e eVar = (EnumC5107e) it.next();
                f34995d.put(eVar.m6342c(), eVar);
            }
        }

        EnumC5107e(short s, String str) {
            this.f34997f = s;
            this.f34998g = str;
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo6343a() {
            return this.f34997f;
        }

        /* renamed from: c */
        public String m6342c() {
            return this.f34998g;
        }
    }

    static {
        f34985e.put(StandardScheme.class, new C5104b());
        f34985e.put(TupleScheme.class, new C5106d());
        EnumMap enumMap = new EnumMap(EnumC5107e.class);
        enumMap.put((EnumMap) EnumC5107e.VALUE, (EnumC5107e) new FieldMetaData("value", (byte) 2, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5107e.TS, (EnumC5107e) new FieldMetaData("ts", (byte) 1, new FieldValueMetaData((byte) 10)));
        enumMap.put((EnumMap) EnumC5107e.GUID, (EnumC5107e) new FieldMetaData("guid", (byte) 1, new FieldValueMetaData((byte) 11)));
        f34986f = Collections.unmodifiableMap(enumMap);
        FieldMetaData.m6798a(ImprintValue.class, f34986f);
    }

    /* renamed from: a */
    public void m6366a(boolean z) {
        if (!z) {
            this.f34987g = null;
        }
    }

    /* renamed from: b */
    public void m6364b(boolean z) {
        this.f34990j = EncodingUtils.m6832a(this.f34990j, 0, z);
    }

    /* renamed from: c */
    public String m6363c() {
        return this.f34987g;
    }

    /* renamed from: d */
    public boolean m6361d() {
        return this.f34987g != null;
    }

    /* renamed from: e */
    public long m6360e() {
        return this.f34988h;
    }

    /* renamed from: f */
    public boolean m6359f() {
        return EncodingUtils.m6833a(this.f34990j, 0);
    }

    /* renamed from: g */
    public String m6358g() {
        return this.f34989i;
    }

    /* renamed from: h */
    public void m6357h() throws TException {
        if (this.f34989i == null) {
            throw new TProtocolException("Required field 'guid' was not present! Struct: " + toString());
        }
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (m6361d()) {
            sb.append("value:");
            String str = this.f34987g;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("ts:");
        sb.append(this.f34988h);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.f34989i;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: a */
    public void mo6367a(TProtocol ahVar) throws TException {
        f34985e.get(ahVar.mo6895c()).mo6344b().mo6347b(ahVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: b */
    public void mo6365b(TProtocol ahVar) throws TException {
        f34985e.get(ahVar.mo6895c()).mo6344b().mo6349a(ahVar, this);
    }

    /* renamed from: c */
    public void m6362c(boolean z) {
        if (!z) {
            this.f34989i = null;
        }
    }
}
