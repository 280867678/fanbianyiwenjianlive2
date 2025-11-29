package com.umeng.commonsdk.statistics.proto;

import com.lody.virtual.server.p371pm.VUserManagerService;
import com.umeng.commonsdk.proguard.EncodingUtils;
import com.umeng.commonsdk.proguard.FieldMetaData;
import com.umeng.commonsdk.proguard.FieldValueMetaData;
import com.umeng.commonsdk.proguard.IScheme;
import com.umeng.commonsdk.proguard.MapMetaData;
import com.umeng.commonsdk.proguard.SchemeFactory;
import com.umeng.commonsdk.proguard.StandardScheme;
import com.umeng.commonsdk.proguard.StructMetaData;
import com.umeng.commonsdk.proguard.TBase;
import com.umeng.commonsdk.proguard.TException;
import com.umeng.commonsdk.proguard.TField;
import com.umeng.commonsdk.proguard.TFieldIdEnum;
import com.umeng.commonsdk.proguard.TMap;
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

/* renamed from: com.umeng.commonsdk.statistics.proto.d */
/* loaded from: classes2.dex */
public class Imprint implements TBase<Imprint, EnumC5101e>, Serializable, Cloneable {

    /* renamed from: a */
    public static final TStruct f34964a = new TStruct("Imprint");

    /* renamed from: b */
    public static final TField f34965b = new TField("property", (byte) 13, 1);

    /* renamed from: c */
    public static final TField f34966c = new TField(VUserManagerService.ATTR_USER_VERSION, (byte) 8, 2);

    /* renamed from: d */
    public static final TField f34967d = new TField("checksum", (byte) 11, 3);

    /* renamed from: e */
    public static final Map<Class<? extends IScheme>, SchemeFactory> f34968e = new HashMap();

    /* renamed from: f */
    public static final Map<EnumC5101e, FieldMetaData> f34969f;

    /* renamed from: g */
    public Map<String, ImprintValue> f34970g;

    /* renamed from: h */
    public int f34971h;

    /* renamed from: i */
    public String f34972i;

    /* renamed from: j */
    public byte f34973j = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Imprint.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$a */
    /* loaded from: classes2.dex */
    public static class C5097a extends StandardScheme<Imprint> {
        public C5097a() {
        }

        /* renamed from: a */
        public void mo6347b(TProtocol ahVar, Imprint dVar) throws TException {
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
                            dVar.f34972i = ahVar.mo6902y();
                            dVar.m6384c(true);
                        } else {
                            TProtocolUtil.m6901a(ahVar, b);
                        }
                    } else if (b == 8) {
                        dVar.f34971h = ahVar.mo6905v();
                        dVar.m6386b(true);
                    } else {
                        TProtocolUtil.m6901a(ahVar, b);
                    }
                } else if (b == 13) {
                    TMap m = ahVar.mo6914m();
                    dVar.f34970g = new HashMap(m.f34538c * 2);
                    for (int i = 0; i < m.f34538c; i++) {
                        String y = ahVar.mo6902y();
                        ImprintValue eVar = new ImprintValue();
                        eVar.mo6367a(ahVar);
                        dVar.f34970g.put(y, eVar);
                    }
                    ahVar.mo6913n();
                    dVar.m6387a(true);
                } else {
                    TProtocolUtil.m6901a(ahVar, b);
                }
                ahVar.mo6915l();
            }
            ahVar.mo6917j();
            if (dVar.m6381f()) {
                dVar.m6379h();
                return;
            }
            throw new TProtocolException("Required field 'version' was not found in serialized data! Struct: " + toString());
        }

        /* renamed from: b */
        public void mo6349a(TProtocol ahVar, Imprint dVar) throws TException {
            dVar.m6379h();
            ahVar.mo6928a(Imprint.f34964a);
            if (dVar.f34970g != null) {
                ahVar.mo6931a(Imprint.f34965b);
                ahVar.mo6929a(new TMap((byte) 11, (byte) 12, dVar.f34970g.size()));
                for (Map.Entry<String, ImprintValue> entry : dVar.f34970g.entrySet()) {
                    ahVar.mo6927a(entry.getKey());
                    entry.getValue().mo6365b(ahVar);
                }
                ahVar.mo6920g();
                ahVar.mo6922e();
            }
            ahVar.mo6931a(Imprint.f34966c);
            ahVar.mo6933a(dVar.f34971h);
            ahVar.mo6922e();
            if (dVar.f34972i != null) {
                ahVar.mo6931a(Imprint.f34967d);
                ahVar.mo6927a(dVar.f34972i);
                ahVar.mo6922e();
            }
            ahVar.mo6921f();
            ahVar.mo6923d();
        }
    }

    /* compiled from: Imprint.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$b */
    /* loaded from: classes2.dex */
    private static class C5098b implements SchemeFactory {
        public C5098b() {
        }

        /* renamed from: a */
        public C5097a mo6344b() {
            return new C5097a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Imprint.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$c */
    /* loaded from: classes2.dex */
    public static class C5099c extends TupleScheme<Imprint> {
        public C5099c() {
        }

        /* renamed from: a */
        public void mo6349a(TProtocol ahVar, Imprint dVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo6933a(dVar.f34970g.size());
            for (Map.Entry<String, ImprintValue> entry : dVar.f34970g.entrySet()) {
                anVar.mo6927a(entry.getKey());
                entry.getValue().mo6365b(anVar);
            }
            anVar.mo6933a(dVar.f34971h);
            anVar.mo6927a(dVar.f34972i);
        }

        /* renamed from: b */
        public void mo6347b(TProtocol ahVar, Imprint dVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            TMap aeVar = new TMap((byte) 11, (byte) 12, anVar.mo6905v());
            dVar.f34970g = new HashMap(aeVar.f34538c * 2);
            for (int i = 0; i < aeVar.f34538c; i++) {
                String y = anVar.mo6902y();
                ImprintValue eVar = new ImprintValue();
                eVar.mo6367a(anVar);
                dVar.f34970g.put(y, eVar);
            }
            dVar.m6387a(true);
            dVar.f34971h = anVar.mo6905v();
            dVar.m6386b(true);
            dVar.f34972i = anVar.mo6902y();
            dVar.m6384c(true);
        }
    }

    /* compiled from: Imprint.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$d */
    /* loaded from: classes2.dex */
    private static class C5100d implements SchemeFactory {
        public C5100d() {
        }

        /* renamed from: a */
        public C5099c mo6344b() {
            return new C5099c();
        }
    }

    /* compiled from: Imprint.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$e */
    /* loaded from: classes2.dex */
    public enum EnumC5101e implements TFieldIdEnum {
        PROPERTY(1, "property"),
        VERSION(2, VUserManagerService.ATTR_USER_VERSION),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        public static final Map<String, EnumC5101e> f34977d = new HashMap();

        /* renamed from: f */
        public final short f34979f;

        /* renamed from: g */
        public final String f34980g;

        static {
            Iterator it = EnumSet.allOf(EnumC5101e.class).iterator();
            while (it.hasNext()) {
                EnumC5101e eVar = (EnumC5101e) it.next();
                f34977d.put(eVar.m6368c(), eVar);
            }
        }

        EnumC5101e(short s, String str) {
            this.f34979f = s;
            this.f34980g = str;
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo6343a() {
            return this.f34979f;
        }

        /* renamed from: c */
        public String m6368c() {
            return this.f34980g;
        }
    }

    static {
        f34968e.put(StandardScheme.class, new C5098b());
        f34968e.put(TupleScheme.class, new C5100d());
        EnumMap enumMap = new EnumMap(EnumC5101e.class);
        enumMap.put((EnumMap) EnumC5101e.PROPERTY, (EnumC5101e) new FieldMetaData("property", (byte) 1, new MapMetaData((byte) 13, new FieldValueMetaData((byte) 11), new StructMetaData((byte) 12, ImprintValue.class))));
        enumMap.put((EnumMap) EnumC5101e.VERSION, (EnumC5101e) new FieldMetaData(VUserManagerService.ATTR_USER_VERSION, (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC5101e.CHECKSUM, (EnumC5101e) new FieldMetaData("checksum", (byte) 1, new FieldValueMetaData((byte) 11)));
        f34969f = Collections.unmodifiableMap(enumMap);
        FieldMetaData.m6798a(Imprint.class, f34969f);
    }

    /* renamed from: a */
    public void m6387a(boolean z) {
        if (!z) {
            this.f34970g = null;
        }
    }

    /* renamed from: b */
    public void m6386b(boolean z) {
        this.f34973j = EncodingUtils.m6832a(this.f34973j, 0, z);
    }

    /* renamed from: c */
    public Map<String, ImprintValue> m6385c() {
        return this.f34970g;
    }

    /* renamed from: d */
    public boolean m6383d() {
        return this.f34970g != null;
    }

    /* renamed from: e */
    public int m6382e() {
        return this.f34971h;
    }

    /* renamed from: f */
    public boolean m6381f() {
        return EncodingUtils.m6833a(this.f34973j, 0);
    }

    /* renamed from: g */
    public String m6380g() {
        return this.f34972i;
    }

    /* renamed from: h */
    public void m6379h() throws TException {
        if (this.f34970g == null) {
            throw new TProtocolException("Required field 'property' was not present! Struct: " + toString());
        } else if (this.f34972i == null) {
            throw new TProtocolException("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Imprint(");
        sb.append("property:");
        Map<String, ImprintValue> map = this.f34970g;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f34971h);
        sb.append(", ");
        sb.append("checksum:");
        String str = this.f34972i;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a */
    public Imprint m6389a(int i) {
        this.f34971h = i;
        m6386b(true);
        return this;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: b */
    public void mo6365b(TProtocol ahVar) throws TException {
        f34968e.get(ahVar.mo6895c()).mo6344b().mo6349a(ahVar, this);
    }

    /* renamed from: c */
    public void m6384c(boolean z) {
        if (!z) {
            this.f34972i = null;
        }
    }

    /* renamed from: a */
    public Imprint m6388a(String str) {
        this.f34972i = str;
        return this;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: a */
    public void mo6367a(TProtocol ahVar) throws TException {
        f34968e.get(ahVar.mo6895c()).mo6344b().mo6347b(ahVar, this);
    }
}
