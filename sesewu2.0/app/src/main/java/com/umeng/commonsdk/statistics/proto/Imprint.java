package com.umeng.commonsdk.statistics.proto;

import com.umeng.commonsdk.proguard.EncodingUtils;
import com.umeng.commonsdk.proguard.FieldMetaData;
import com.umeng.commonsdk.proguard.FieldValueMetaData;
import com.umeng.commonsdk.proguard.IScheme;
import com.umeng.commonsdk.proguard.MapMetaData;
import com.umeng.commonsdk.proguard.SchemeFactory;
import com.umeng.commonsdk.proguard.StandardScheme;
import com.umeng.commonsdk.proguard.StructMetaData;
import com.umeng.commonsdk.proguard.TBase;
import com.umeng.commonsdk.proguard.TCompactProtocol;
import com.umeng.commonsdk.proguard.TException;
import com.umeng.commonsdk.proguard.TField;
import com.umeng.commonsdk.proguard.TFieldIdEnum;
import com.umeng.commonsdk.proguard.TIOStreamTransport;
import com.umeng.commonsdk.proguard.TMap;
import com.umeng.commonsdk.proguard.TProtocol;
import com.umeng.commonsdk.proguard.TProtocolException;
import com.umeng.commonsdk.proguard.TProtocolUtil;
import com.umeng.commonsdk.proguard.TStruct;
import com.umeng.commonsdk.proguard.TTupleProtocol;
import com.umeng.commonsdk.proguard.TType;
import com.umeng.commonsdk.proguard.TupleScheme;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.statistics.proto.d */
/* loaded from: classes.dex */
public class Imprint implements TBase<Imprint, EnumC0766e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC0766e, FieldMetaData> f4772d;

    /* renamed from: e */
    private static final long f4773e = 2846460275012375038L;

    /* renamed from: f */
    private static final TStruct f4774f = new TStruct("Imprint");

    /* renamed from: g */
    private static final TField f4775g = new TField("property", TType.f4283k, 1);

    /* renamed from: h */
    private static final TField f4776h = new TField("version", (byte) 8, 2);

    /* renamed from: i */
    private static final TField f4777i = new TField("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends IScheme>, SchemeFactory> f4778j;

    /* renamed from: k */
    private static final int f4779k = 0;

    /* renamed from: a */
    public Map<String, ImprintValue> f4780a;

    /* renamed from: b */
    public int f4781b;

    /* renamed from: c */
    public String f4782c;

    /* renamed from: l */
    private byte f4783l;

    /* compiled from: Imprint.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$a */
    /* loaded from: classes.dex */
    public static class C0762a extends StandardScheme<Imprint> {
        private C0762a() {
        }

        /* renamed from: a */
        public void mo10018b(TProtocol ahVar, Imprint dVar) {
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
                            dVar.f4782c = ahVar.mo10708z();
                            dVar.m10070c(true);
                        } else {
                            TProtocolUtil.m10705a(ahVar, b);
                        }
                    } else if (b == 8) {
                        dVar.f4781b = ahVar.mo10711w();
                        dVar.m10072b(true);
                    } else {
                        TProtocolUtil.m10705a(ahVar, b);
                    }
                } else if (b == 13) {
                    TMap n = ahVar.mo10720n();
                    dVar.f4780a = new HashMap(n.f4252c * 2);
                    for (int i = 0; i < n.f4252c; i++) {
                        String z = ahVar.mo10708z();
                        ImprintValue eVar = new ImprintValue();
                        eVar.read(ahVar);
                        dVar.f4780a.put(z, eVar);
                    }
                    ahVar.mo10719o();
                    dVar.m10075a(true);
                } else {
                    TProtocolUtil.m10705a(ahVar, b);
                }
                ahVar.mo10721m();
            }
            ahVar.mo10723k();
            if (dVar.m10065h()) {
                dVar.m10061l();
                return;
            }
            StringBuilder T = outline.m3646T("Required field 'version' was not found in serialized data! Struct: ");
            T.append(toString());
            throw new TProtocolException(T.toString());
        }

        /* renamed from: b */
        public void mo10020a(TProtocol ahVar, Imprint dVar) {
            dVar.m10061l();
            ahVar.mo10737a(Imprint.f4774f);
            if (dVar.f4780a != null) {
                ahVar.mo10742a(Imprint.f4775g);
                ahVar.mo10740a(new TMap((byte) 11, (byte) 12, dVar.f4780a.size()));
                for (Map.Entry<String, ImprintValue> entry : dVar.f4780a.entrySet()) {
                    ahVar.mo10736a(entry.getKey());
                    entry.getValue().write(ahVar);
                }
                ahVar.mo10729e();
                ahVar.mo10731c();
            }
            ahVar.mo10742a(Imprint.f4776h);
            ahVar.mo10744a(dVar.f4781b);
            ahVar.mo10731c();
            if (dVar.f4782c != null) {
                ahVar.mo10742a(Imprint.f4777i);
                ahVar.mo10736a(dVar.f4782c);
                ahVar.mo10731c();
            }
            ahVar.mo10730d();
            ahVar.mo10732b();
        }
    }

    /* compiled from: Imprint.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$b */
    /* loaded from: classes.dex */
    public static class C0763b implements SchemeFactory {
        private C0763b() {
        }

        /* renamed from: a */
        public C0762a mo10015b() {
            return new C0762a();
        }
    }

    /* compiled from: Imprint.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$c */
    /* loaded from: classes.dex */
    public static class C0764c extends TupleScheme<Imprint> {
        private C0764c() {
        }

        /* renamed from: a */
        public void mo10020a(TProtocol ahVar, Imprint dVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo10744a(dVar.f4780a.size());
            for (Map.Entry<String, ImprintValue> entry : dVar.f4780a.entrySet()) {
                anVar.mo10736a(entry.getKey());
                entry.getValue().write(anVar);
            }
            anVar.mo10744a(dVar.f4781b);
            anVar.mo10736a(dVar.f4782c);
        }

        /* renamed from: b */
        public void mo10018b(TProtocol ahVar, Imprint dVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            TMap aeVar = new TMap((byte) 11, (byte) 12, anVar.mo10711w());
            dVar.f4780a = new HashMap(aeVar.f4252c * 2);
            for (int i = 0; i < aeVar.f4252c; i++) {
                String z = anVar.mo10708z();
                ImprintValue eVar = new ImprintValue();
                eVar.read(anVar);
                dVar.f4780a.put(z, eVar);
            }
            dVar.m10075a(true);
            dVar.f4781b = anVar.mo10711w();
            dVar.m10072b(true);
            dVar.f4782c = anVar.mo10708z();
            dVar.m10070c(true);
        }
    }

    /* compiled from: Imprint.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$d */
    /* loaded from: classes.dex */
    public static class C0765d implements SchemeFactory {
        private C0765d() {
        }

        /* renamed from: a */
        public C0764c mo10015b() {
            return new C0764c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f4778j = hashMap;
        hashMap.put(StandardScheme.class, new C0763b());
        hashMap.put(TupleScheme.class, new C0765d());
        EnumMap enumMap = new EnumMap(EnumC0766e.class);
        enumMap.put((EnumMap) EnumC0766e.PROPERTY, (EnumC0766e) new FieldMetaData("property", (byte) 1, new MapMetaData(TType.f4283k, new FieldValueMetaData((byte) 11), new StructMetaData((byte) 12, ImprintValue.class))));
        enumMap.put((EnumMap) EnumC0766e.VERSION, (EnumC0766e) new FieldMetaData("version", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC0766e.CHECKSUM, (EnumC0766e) new FieldMetaData("checksum", (byte) 1, new FieldValueMetaData((byte) 11)));
        Map<EnumC0766e, FieldMetaData> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f4772d = unmodifiableMap;
        FieldMetaData.m10501a(Imprint.class, unmodifiableMap);
    }

    public Imprint() {
        this.f4783l = (byte) 0;
    }

    /* renamed from: a */
    public Imprint deepCopy() {
        return new Imprint(this);
    }

    /* renamed from: b */
    public int m10074b() {
        Map<String, ImprintValue> map = this.f4780a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: c */
    public Map<String, ImprintValue> m10071c() {
        return this.f4780a;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void clear() {
        this.f4780a = null;
        m10072b(false);
        this.f4781b = 0;
        this.f4782c = null;
    }

    /* renamed from: d */
    public void m10069d() {
        this.f4780a = null;
    }

    /* renamed from: e */
    public boolean m10068e() {
        return this.f4780a != null;
    }

    /* renamed from: f */
    public int m10067f() {
        return this.f4781b;
    }

    /* renamed from: g */
    public void m10066g() {
        this.f4783l = EncodingUtils.m10583b(this.f4783l, 0);
    }

    /* renamed from: h */
    public boolean m10065h() {
        return EncodingUtils.m10595a(this.f4783l, 0);
    }

    /* renamed from: i */
    public String m10064i() {
        return this.f4782c;
    }

    /* renamed from: j */
    public void m10063j() {
        this.f4782c = null;
    }

    /* renamed from: k */
    public boolean m10062k() {
        return this.f4782c != null;
    }

    /* renamed from: l */
    public void m10061l() {
        if (this.f4780a == null) {
            StringBuilder T = outline.m3646T("Required field 'property' was not present! Struct: ");
            T.append(toString());
            throw new TProtocolException(T.toString());
        } else if (this.f4782c == null) {
            StringBuilder T2 = outline.m3646T("Required field 'checksum' was not present! Struct: ");
            T2.append(toString());
            throw new TProtocolException(T2.toString());
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void read(TProtocol ahVar) {
        f4778j.get(ahVar.mo10702D()).mo10015b().mo10018b(ahVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Imprint(");
        sb.append("property:");
        Map<String, ImprintValue> map = this.f4780a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f4781b);
        sb.append(", ");
        sb.append("checksum:");
        String str = this.f4782c;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void write(TProtocol ahVar) {
        f4778j.get(ahVar.mo10702D()).mo10015b().mo10020a(ahVar, this);
    }

    /* compiled from: Imprint.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$e */
    /* loaded from: classes.dex */
    public enum EnumC0766e implements TFieldIdEnum {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        private static final Map<String, EnumC0766e> f4787d = new HashMap();

        /* renamed from: e */
        private final short f4789e;

        /* renamed from: f */
        private final String f4790f;

        static {
            Iterator it = EnumSet.allOf(EnumC0766e.class).iterator();
            while (it.hasNext()) {
                EnumC0766e eVar = (EnumC0766e) it.next();
                f4787d.put(eVar.mo10011b(), eVar);
            }
        }

        EnumC0766e(short s, String str) {
            this.f4789e = s;
            this.f4790f = str;
        }

        /* renamed from: a */
        public static EnumC0766e m10050a(int i) {
            if (i == 1) {
                return PROPERTY;
            }
            if (i == 2) {
                return VERSION;
            }
            if (i != 3) {
                return null;
            }
            return CHECKSUM;
        }

        /* renamed from: b */
        public static EnumC0766e m10048b(int i) {
            EnumC0766e a = m10050a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException(outline.m3591y("Field ", i, " doesn't exist!"));
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: b */
        public String mo10011b() {
            return this.f4790f;
        }

        /* renamed from: a */
        public static EnumC0766e m10049a(String str) {
            return f4787d.get(str);
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo10014a() {
            return this.f4789e;
        }
    }

    /* renamed from: a */
    public void m10077a(String str, ImprintValue eVar) {
        if (this.f4780a == null) {
            this.f4780a = new HashMap();
        }
        this.f4780a.put(str, eVar);
    }

    /* renamed from: b */
    public void m10072b(boolean z) {
        this.f4783l = EncodingUtils.m10594a(this.f4783l, 0, z);
    }

    /* renamed from: c */
    public void m10070c(boolean z) {
        if (!z) {
            this.f4782c = null;
        }
    }

    public Imprint(Map<String, ImprintValue> map, int i, String str) {
        this();
        this.f4780a = map;
        this.f4781b = i;
        m10072b(true);
        this.f4782c = str;
    }

    /* renamed from: b */
    public EnumC0766e fieldForId(int i) {
        return EnumC0766e.m10050a(i);
    }

    /* renamed from: a */
    public Imprint m10076a(Map<String, ImprintValue> map) {
        this.f4780a = map;
        return this;
    }

    /* renamed from: a */
    public void m10075a(boolean z) {
        if (!z) {
            this.f4780a = null;
        }
    }

    /* renamed from: a */
    public Imprint m10081a(int i) {
        this.f4781b = i;
        m10072b(true);
        return this;
    }

    public Imprint(Imprint dVar) {
        this.f4783l = (byte) 0;
        this.f4783l = dVar.f4783l;
        if (dVar.m10068e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, ImprintValue> entry : dVar.f4780a.entrySet()) {
                hashMap.put(entry.getKey(), new ImprintValue(entry.getValue()));
            }
            this.f4780a = hashMap;
        }
        this.f4781b = dVar.f4781b;
        if (dVar.m10062k()) {
            this.f4782c = dVar.f4782c;
        }
    }

    /* renamed from: a */
    public Imprint m10078a(String str) {
        this.f4782c = str;
        return this;
    }

    /* renamed from: a */
    private void m10079a(ObjectOutputStream objectOutputStream) {
        try {
            write(new TCompactProtocol(new TIOStreamTransport(objectOutputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m10080a(ObjectInputStream objectInputStream) {
        try {
            this.f4783l = (byte) 0;
            read(new TCompactProtocol(new TIOStreamTransport(objectInputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }
}
