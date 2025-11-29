package com.umeng.commonsdk.statistics.proto;

import com.umeng.commonsdk.proguard.EncodingUtils;
import com.umeng.commonsdk.proguard.FieldMetaData;
import com.umeng.commonsdk.proguard.FieldValueMetaData;
import com.umeng.commonsdk.proguard.IScheme;
import com.umeng.commonsdk.proguard.SchemeFactory;
import com.umeng.commonsdk.proguard.StandardScheme;
import com.umeng.commonsdk.proguard.TBase;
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
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.statistics.proto.e */
/* loaded from: classes.dex */
public class ImprintValue implements TBase<ImprintValue, EnumC0772e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC0772e, FieldMetaData> f4791d;

    /* renamed from: e */
    private static final long f4792e = 7501688097813630241L;

    /* renamed from: f */
    private static final TStruct f4793f = new TStruct("ImprintValue");

    /* renamed from: g */
    private static final TField f4794g = new TField("value", (byte) 11, 1);

    /* renamed from: h */
    private static final TField f4795h = new TField("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final TField f4796i = new TField("guid", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends IScheme>, SchemeFactory> f4797j;

    /* renamed from: k */
    private static final int f4798k = 0;

    /* renamed from: a */
    public String f4799a;

    /* renamed from: b */
    public long f4800b;

    /* renamed from: c */
    public String f4801c;

    /* renamed from: l */
    private byte f4802l;

    /* renamed from: m */
    private EnumC0772e[] f4803m;

    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$a */
    /* loaded from: classes.dex */
    public static class C0768a extends StandardScheme<ImprintValue> {
        private C0768a() {
        }

        /* renamed from: a */
        public void mo10018b(TProtocol ahVar, ImprintValue eVar) {
            ahVar.mo10724j();
            while (true) {
                TField l = ahVar.mo10722l();
                byte b = l.f4246b;
                if (b == 0) {
                    break;
                }
                short s = l.f4247c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            TProtocolUtil.m10705a(ahVar, b);
                        } else if (b == 11) {
                            eVar.f4801c = ahVar.mo10708z();
                            eVar.m10036c(true);
                        } else {
                            TProtocolUtil.m10705a(ahVar, b);
                        }
                    } else if (b == 10) {
                        eVar.f4800b = ahVar.mo10710x();
                        eVar.m10038b(true);
                    } else {
                        TProtocolUtil.m10705a(ahVar, b);
                    }
                } else if (b == 11) {
                    eVar.f4799a = ahVar.mo10708z();
                    eVar.m10041a(true);
                } else {
                    TProtocolUtil.m10705a(ahVar, b);
                }
                ahVar.mo10721m();
            }
            ahVar.mo10723k();
            if (eVar.m10032g()) {
                eVar.m10028k();
                return;
            }
            StringBuilder T = outline.m3646T("Required field 'ts' was not found in serialized data! Struct: ");
            T.append(toString());
            throw new TProtocolException(T.toString());
        }

        /* renamed from: b */
        public void mo10020a(TProtocol ahVar, ImprintValue eVar) {
            eVar.m10028k();
            ahVar.mo10737a(ImprintValue.f4793f);
            if (eVar.f4799a != null && eVar.m10035d()) {
                ahVar.mo10742a(ImprintValue.f4794g);
                ahVar.mo10736a(eVar.f4799a);
                ahVar.mo10731c();
            }
            ahVar.mo10742a(ImprintValue.f4795h);
            ahVar.mo10743a(eVar.f4800b);
            ahVar.mo10731c();
            if (eVar.f4801c != null) {
                ahVar.mo10742a(ImprintValue.f4796i);
                ahVar.mo10736a(eVar.f4801c);
                ahVar.mo10731c();
            }
            ahVar.mo10730d();
            ahVar.mo10732b();
        }
    }

    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$b */
    /* loaded from: classes.dex */
    public static class C0769b implements SchemeFactory {
        private C0769b() {
        }

        /* renamed from: a */
        public C0768a mo10015b() {
            return new C0768a();
        }
    }

    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$c */
    /* loaded from: classes.dex */
    public static class C0770c extends TupleScheme<ImprintValue> {
        private C0770c() {
        }

        /* renamed from: a */
        public void mo10020a(TProtocol ahVar, ImprintValue eVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo10743a(eVar.f4800b);
            anVar.mo10736a(eVar.f4801c);
            BitSet bitSet = new BitSet();
            if (eVar.m10035d()) {
                bitSet.set(0);
            }
            anVar.m10701a(bitSet, 1);
            if (eVar.m10035d()) {
                anVar.mo10736a(eVar.f4799a);
            }
        }

        /* renamed from: b */
        public void mo10018b(TProtocol ahVar, ImprintValue eVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            eVar.f4800b = anVar.mo10710x();
            eVar.m10038b(true);
            eVar.f4801c = anVar.mo10708z();
            eVar.m10036c(true);
            if (anVar.m10699b(1).get(0)) {
                eVar.f4799a = anVar.mo10708z();
                eVar.m10041a(true);
            }
        }
    }

    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$d */
    /* loaded from: classes.dex */
    public static class C0771d implements SchemeFactory {
        private C0771d() {
        }

        /* renamed from: a */
        public C0770c mo10015b() {
            return new C0770c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f4797j = hashMap;
        hashMap.put(StandardScheme.class, new C0769b());
        hashMap.put(TupleScheme.class, new C0771d());
        EnumMap enumMap = new EnumMap(EnumC0772e.class);
        enumMap.put((EnumMap) EnumC0772e.VALUE, (EnumC0772e) new FieldMetaData("value", (byte) 2, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0772e.TS, (EnumC0772e) new FieldMetaData("ts", (byte) 1, new FieldValueMetaData((byte) 10)));
        enumMap.put((EnumMap) EnumC0772e.GUID, (EnumC0772e) new FieldMetaData("guid", (byte) 1, new FieldValueMetaData((byte) 11)));
        Map<EnumC0772e, FieldMetaData> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f4791d = unmodifiableMap;
        FieldMetaData.m10501a(ImprintValue.class, unmodifiableMap);
    }

    public ImprintValue() {
        this.f4802l = (byte) 0;
        this.f4803m = new EnumC0772e[]{EnumC0772e.VALUE};
    }

    /* renamed from: a */
    public ImprintValue deepCopy() {
        return new ImprintValue(this);
    }

    /* renamed from: b */
    public String m10040b() {
        return this.f4799a;
    }

    /* renamed from: c */
    public void m10037c() {
        this.f4799a = null;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void clear() {
        this.f4799a = null;
        m10038b(false);
        this.f4800b = 0L;
        this.f4801c = null;
    }

    /* renamed from: d */
    public boolean m10035d() {
        return this.f4799a != null;
    }

    /* renamed from: e */
    public long m10034e() {
        return this.f4800b;
    }

    /* renamed from: f */
    public void m10033f() {
        this.f4802l = EncodingUtils.m10583b(this.f4802l, 0);
    }

    /* renamed from: g */
    public boolean m10032g() {
        return EncodingUtils.m10595a(this.f4802l, 0);
    }

    /* renamed from: h */
    public String m10031h() {
        return this.f4801c;
    }

    /* renamed from: i */
    public void m10030i() {
        this.f4801c = null;
    }

    /* renamed from: j */
    public boolean m10029j() {
        return this.f4801c != null;
    }

    /* renamed from: k */
    public void m10028k() {
        if (this.f4801c == null) {
            StringBuilder T = outline.m3646T("Required field 'guid' was not present! Struct: ");
            T.append(toString());
            throw new TProtocolException(T.toString());
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void read(TProtocol ahVar) {
        f4797j.get(ahVar.mo10702D()).mo10015b().mo10018b(ahVar, this);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (m10035d()) {
            sb.append("value:");
            String str = this.f4799a;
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
        sb.append(this.f4800b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.f4801c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void write(TProtocol ahVar) {
        f4797j.get(ahVar.mo10702D()).mo10015b().mo10020a(ahVar, this);
    }

    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$e */
    /* loaded from: classes.dex */
    public enum EnumC0772e implements TFieldIdEnum {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");
        

        /* renamed from: d */
        private static final Map<String, EnumC0772e> f4807d = new HashMap();

        /* renamed from: e */
        private final short f4809e;

        /* renamed from: f */
        private final String f4810f;

        static {
            Iterator it = EnumSet.allOf(EnumC0772e.class).iterator();
            while (it.hasNext()) {
                EnumC0772e eVar = (EnumC0772e) it.next();
                f4807d.put(eVar.mo10011b(), eVar);
            }
        }

        EnumC0772e(short s, String str) {
            this.f4809e = s;
            this.f4810f = str;
        }

        /* renamed from: a */
        public static EnumC0772e m10013a(int i) {
            if (i == 1) {
                return VALUE;
            }
            if (i == 2) {
                return TS;
            }
            if (i != 3) {
                return null;
            }
            return GUID;
        }

        /* renamed from: b */
        public static EnumC0772e m10010b(int i) {
            EnumC0772e a = m10013a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException(outline.m3591y("Field ", i, " doesn't exist!"));
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: b */
        public String mo10011b() {
            return this.f4810f;
        }

        /* renamed from: a */
        public static EnumC0772e m10012a(String str) {
            return f4807d.get(str);
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo10014a() {
            return this.f4809e;
        }
    }

    /* renamed from: a */
    public ImprintValue m10042a(String str) {
        this.f4799a = str;
        return this;
    }

    /* renamed from: b */
    public void m10038b(boolean z) {
        this.f4802l = EncodingUtils.m10594a(this.f4802l, 0, z);
    }

    /* renamed from: c */
    public void m10036c(boolean z) {
        if (!z) {
            this.f4801c = null;
        }
    }

    /* renamed from: a */
    public void m10041a(boolean z) {
        if (!z) {
            this.f4799a = null;
        }
    }

    /* renamed from: b */
    public ImprintValue m10039b(String str) {
        this.f4801c = str;
        return this;
    }

    public ImprintValue(long j, String str) {
        this();
        this.f4800b = j;
        m10038b(true);
        this.f4801c = str;
    }

    /* renamed from: a */
    public ImprintValue m10045a(long j) {
        this.f4800b = j;
        m10038b(true);
        return this;
    }

    /* renamed from: a */
    public EnumC0772e fieldForId(int i) {
        return EnumC0772e.m10013a(i);
    }

    /* renamed from: a */
    private void m10043a(ObjectOutputStream objectOutputStream) {
        try {
            write(new TCompactProtocol(new TIOStreamTransport(objectOutputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }

    public ImprintValue(ImprintValue eVar) {
        this.f4802l = (byte) 0;
        this.f4803m = new EnumC0772e[]{EnumC0772e.VALUE};
        this.f4802l = eVar.f4802l;
        if (eVar.m10035d()) {
            this.f4799a = eVar.f4799a;
        }
        this.f4800b = eVar.f4800b;
        if (eVar.m10029j()) {
            this.f4801c = eVar.f4801c;
        }
    }

    /* renamed from: a */
    private void m10044a(ObjectInputStream objectInputStream) {
        try {
            this.f4802l = (byte) 0;
            read(new TCompactProtocol(new TIOStreamTransport(objectInputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }
}
