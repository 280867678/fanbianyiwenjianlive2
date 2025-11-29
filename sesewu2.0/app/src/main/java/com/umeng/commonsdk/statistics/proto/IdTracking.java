package com.umeng.commonsdk.statistics.proto;

import com.umeng.commonsdk.proguard.FieldMetaData;
import com.umeng.commonsdk.proguard.FieldValueMetaData;
import com.umeng.commonsdk.proguard.IScheme;
import com.umeng.commonsdk.proguard.ListMetaData;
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
import com.umeng.commonsdk.proguard.TList;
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
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.statistics.proto.c */
/* loaded from: classes.dex */
public class IdTracking implements TBase<IdTracking, EnumC0760e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC0760e, FieldMetaData> f4754d;

    /* renamed from: e */
    private static final long f4755e = -5764118265293965743L;

    /* renamed from: f */
    private static final TStruct f4756f = new TStruct("IdTracking");

    /* renamed from: g */
    private static final TField f4757g = new TField("snapshots", TType.f4283k, 1);

    /* renamed from: h */
    private static final TField f4758h = new TField("journals", TType.f4285m, 2);

    /* renamed from: i */
    private static final TField f4759i = new TField("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends IScheme>, SchemeFactory> f4760j;

    /* renamed from: a */
    public Map<String, IdSnapshot> f4761a;

    /* renamed from: b */
    public List<IdJournal> f4762b;

    /* renamed from: c */
    public String f4763c;

    /* renamed from: k */
    private EnumC0760e[] f4764k;

    /* compiled from: IdTracking.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$a */
    /* loaded from: classes.dex */
    public static class C0756a extends StandardScheme<IdTracking> {
        private C0756a() {
        }

        /* renamed from: a */
        public void mo10018b(TProtocol ahVar, IdTracking cVar) {
            ahVar.mo10724j();
            while (true) {
                TField l = ahVar.mo10722l();
                byte b = l.f4246b;
                if (b == 0) {
                    ahVar.mo10723k();
                    cVar.m10096n();
                    return;
                }
                short s = l.f4247c;
                int i = 0;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            TProtocolUtil.m10705a(ahVar, b);
                        } else if (b == 11) {
                            cVar.f4763c = ahVar.mo10708z();
                            cVar.m10107c(true);
                        } else {
                            TProtocolUtil.m10705a(ahVar, b);
                        }
                    } else if (b == 15) {
                        TList p = ahVar.mo10718p();
                        cVar.f4762b = new ArrayList(p.f4249b);
                        while (i < p.f4249b) {
                            IdJournal aVar = new IdJournal();
                            aVar.read(ahVar);
                            cVar.f4762b.add(aVar);
                            i++;
                        }
                        ahVar.mo10717q();
                        cVar.m10109b(true);
                    } else {
                        TProtocolUtil.m10705a(ahVar, b);
                    }
                } else if (b == 13) {
                    TMap n = ahVar.mo10720n();
                    cVar.f4761a = new HashMap(n.f4252c * 2);
                    while (i < n.f4252c) {
                        String z = ahVar.mo10708z();
                        IdSnapshot bVar = new IdSnapshot();
                        bVar.read(ahVar);
                        cVar.f4761a.put(z, bVar);
                        i++;
                    }
                    ahVar.mo10719o();
                    cVar.m10111a(true);
                } else {
                    TProtocolUtil.m10705a(ahVar, b);
                }
                ahVar.mo10721m();
            }
        }

        /* renamed from: b */
        public void mo10020a(TProtocol ahVar, IdTracking cVar) {
            cVar.m10096n();
            ahVar.mo10737a(IdTracking.f4756f);
            if (cVar.f4761a != null) {
                ahVar.mo10742a(IdTracking.f4757g);
                ahVar.mo10740a(new TMap((byte) 11, (byte) 12, cVar.f4761a.size()));
                for (Map.Entry<String, IdSnapshot> entry : cVar.f4761a.entrySet()) {
                    ahVar.mo10736a(entry.getKey());
                    entry.getValue().write(ahVar);
                }
                ahVar.mo10729e();
                ahVar.mo10731c();
            }
            if (cVar.f4762b != null && cVar.m10100j()) {
                ahVar.mo10742a(IdTracking.f4758h);
                ahVar.mo10741a(new TList((byte) 12, cVar.f4762b.size()));
                for (IdJournal aVar : cVar.f4762b) {
                    aVar.write(ahVar);
                }
                ahVar.mo10728f();
                ahVar.mo10731c();
            }
            if (cVar.f4763c != null && cVar.m10097m()) {
                ahVar.mo10742a(IdTracking.f4759i);
                ahVar.mo10736a(cVar.f4763c);
                ahVar.mo10731c();
            }
            ahVar.mo10730d();
            ahVar.mo10732b();
        }
    }

    /* compiled from: IdTracking.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$b */
    /* loaded from: classes.dex */
    public static class C0757b implements SchemeFactory {
        private C0757b() {
        }

        /* renamed from: a */
        public C0756a mo10015b() {
            return new C0756a();
        }
    }

    /* compiled from: IdTracking.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$c */
    /* loaded from: classes.dex */
    public static class C0758c extends TupleScheme<IdTracking> {
        private C0758c() {
        }

        /* renamed from: a */
        public void mo10020a(TProtocol ahVar, IdTracking cVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo10744a(cVar.f4761a.size());
            for (Map.Entry<String, IdSnapshot> entry : cVar.f4761a.entrySet()) {
                anVar.mo10736a(entry.getKey());
                entry.getValue().write(anVar);
            }
            BitSet bitSet = new BitSet();
            if (cVar.m10100j()) {
                bitSet.set(0);
            }
            if (cVar.m10097m()) {
                bitSet.set(1);
            }
            anVar.m10701a(bitSet, 2);
            if (cVar.m10100j()) {
                anVar.mo10744a(cVar.f4762b.size());
                for (IdJournal aVar : cVar.f4762b) {
                    aVar.write(anVar);
                }
            }
            if (cVar.m10097m()) {
                anVar.mo10736a(cVar.f4763c);
            }
        }

        /* renamed from: b */
        public void mo10018b(TProtocol ahVar, IdTracking cVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            TMap aeVar = new TMap((byte) 11, (byte) 12, anVar.mo10711w());
            cVar.f4761a = new HashMap(aeVar.f4252c * 2);
            for (int i = 0; i < aeVar.f4252c; i++) {
                String z = anVar.mo10708z();
                IdSnapshot bVar = new IdSnapshot();
                bVar.read(anVar);
                cVar.f4761a.put(z, bVar);
            }
            cVar.m10111a(true);
            BitSet b = anVar.m10699b(2);
            if (b.get(0)) {
                TList adVar = new TList((byte) 12, anVar.mo10711w());
                cVar.f4762b = new ArrayList(adVar.f4249b);
                for (int i2 = 0; i2 < adVar.f4249b; i2++) {
                    IdJournal aVar = new IdJournal();
                    aVar.read(anVar);
                    cVar.f4762b.add(aVar);
                }
                cVar.m10109b(true);
            }
            if (b.get(1)) {
                cVar.f4763c = anVar.mo10708z();
                cVar.m10107c(true);
            }
        }
    }

    /* compiled from: IdTracking.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$d */
    /* loaded from: classes.dex */
    public static class C0759d implements SchemeFactory {
        private C0759d() {
        }

        /* renamed from: a */
        public C0758c mo10015b() {
            return new C0758c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f4760j = hashMap;
        hashMap.put(StandardScheme.class, new C0757b());
        hashMap.put(TupleScheme.class, new C0759d());
        EnumMap enumMap = new EnumMap(EnumC0760e.class);
        enumMap.put((EnumMap) EnumC0760e.SNAPSHOTS, (EnumC0760e) new FieldMetaData("snapshots", (byte) 1, new MapMetaData(TType.f4283k, new FieldValueMetaData((byte) 11), new StructMetaData((byte) 12, IdSnapshot.class))));
        enumMap.put((EnumMap) EnumC0760e.JOURNALS, (EnumC0760e) new FieldMetaData("journals", (byte) 2, new ListMetaData(TType.f4285m, new StructMetaData((byte) 12, IdJournal.class))));
        enumMap.put((EnumMap) EnumC0760e.CHECKSUM, (EnumC0760e) new FieldMetaData("checksum", (byte) 2, new FieldValueMetaData((byte) 11)));
        Map<EnumC0760e, FieldMetaData> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f4754d = unmodifiableMap;
        FieldMetaData.m10501a(IdTracking.class, unmodifiableMap);
    }

    public IdTracking() {
        this.f4764k = new EnumC0760e[]{EnumC0760e.JOURNALS, EnumC0760e.CHECKSUM};
    }

    /* renamed from: a */
    public IdTracking deepCopy() {
        return new IdTracking(this);
    }

    /* renamed from: b */
    public int m10110b() {
        Map<String, IdSnapshot> map = this.f4761a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: c */
    public Map<String, IdSnapshot> m10108c() {
        return this.f4761a;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void clear() {
        this.f4761a = null;
        this.f4762b = null;
        this.f4763c = null;
    }

    /* renamed from: d */
    public void m10106d() {
        this.f4761a = null;
    }

    /* renamed from: e */
    public boolean m10105e() {
        return this.f4761a != null;
    }

    /* renamed from: f */
    public int m10104f() {
        List<IdJournal> list = this.f4762b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: g */
    public Iterator<IdJournal> m10103g() {
        List<IdJournal> list = this.f4762b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    /* renamed from: h */
    public List<IdJournal> m10102h() {
        return this.f4762b;
    }

    /* renamed from: i */
    public void m10101i() {
        this.f4762b = null;
    }

    /* renamed from: j */
    public boolean m10100j() {
        return this.f4762b != null;
    }

    /* renamed from: k */
    public String m10099k() {
        return this.f4763c;
    }

    /* renamed from: l */
    public void m10098l() {
        this.f4763c = null;
    }

    /* renamed from: m */
    public boolean m10097m() {
        return this.f4763c != null;
    }

    /* renamed from: n */
    public void m10096n() {
        if (this.f4761a == null) {
            StringBuilder T = outline.m3646T("Required field 'snapshots' was not present! Struct: ");
            T.append(toString());
            throw new TProtocolException(T.toString());
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void read(TProtocol ahVar) {
        f4760j.get(ahVar.mo10702D()).mo10015b().mo10018b(ahVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(");
        sb.append("snapshots:");
        Map<String, IdSnapshot> map = this.f4761a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        if (m10100j()) {
            sb.append(", ");
            sb.append("journals:");
            List<IdJournal> list = this.f4762b;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m10097m()) {
            sb.append(", ");
            sb.append("checksum:");
            String str = this.f4763c;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void write(TProtocol ahVar) {
        f4760j.get(ahVar.mo10702D()).mo10015b().mo10020a(ahVar, this);
    }

    /* compiled from: IdTracking.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$e */
    /* loaded from: classes.dex */
    public enum EnumC0760e implements TFieldIdEnum {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        private static final Map<String, EnumC0760e> f4768d = new HashMap();

        /* renamed from: e */
        private final short f4770e;

        /* renamed from: f */
        private final String f4771f;

        static {
            Iterator it = EnumSet.allOf(EnumC0760e.class).iterator();
            while (it.hasNext()) {
                EnumC0760e eVar = (EnumC0760e) it.next();
                f4768d.put(eVar.mo10011b(), eVar);
            }
        }

        EnumC0760e(short s, String str) {
            this.f4770e = s;
            this.f4771f = str;
        }

        /* renamed from: a */
        public static EnumC0760e m10085a(int i) {
            if (i == 1) {
                return SNAPSHOTS;
            }
            if (i == 2) {
                return JOURNALS;
            }
            if (i != 3) {
                return null;
            }
            return CHECKSUM;
        }

        /* renamed from: b */
        public static EnumC0760e m10083b(int i) {
            EnumC0760e a = m10085a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException(outline.m3591y("Field ", i, " doesn't exist!"));
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: b */
        public String mo10011b() {
            return this.f4771f;
        }

        /* renamed from: a */
        public static EnumC0760e m10084a(String str) {
            return f4768d.get(str);
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo10014a() {
            return this.f4770e;
        }
    }

    /* renamed from: a */
    public void m10114a(String str, IdSnapshot bVar) {
        if (this.f4761a == null) {
            this.f4761a = new HashMap();
        }
        this.f4761a.put(str, bVar);
    }

    /* renamed from: b */
    public void m10109b(boolean z) {
        if (!z) {
            this.f4762b = null;
        }
    }

    /* renamed from: c */
    public void m10107c(boolean z) {
        if (!z) {
            this.f4763c = null;
        }
    }

    public IdTracking(Map<String, IdSnapshot> map) {
        this();
        this.f4761a = map;
    }

    public IdTracking(IdTracking cVar) {
        this.f4764k = new EnumC0760e[]{EnumC0760e.JOURNALS, EnumC0760e.CHECKSUM};
        if (cVar.m10105e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, IdSnapshot> entry : cVar.f4761a.entrySet()) {
                hashMap.put(entry.getKey(), new IdSnapshot(entry.getValue()));
            }
            this.f4761a = hashMap;
        }
        if (cVar.m10100j()) {
            ArrayList arrayList = new ArrayList();
            for (IdJournal aVar : cVar.f4762b) {
                arrayList.add(new IdJournal(aVar));
            }
            this.f4762b = arrayList;
        }
        if (cVar.m10097m()) {
            this.f4763c = cVar.f4763c;
        }
    }

    /* renamed from: a */
    public IdTracking m10112a(Map<String, IdSnapshot> map) {
        this.f4761a = map;
        return this;
    }

    /* renamed from: a */
    public void m10111a(boolean z) {
        if (!z) {
            this.f4761a = null;
        }
    }

    /* renamed from: a */
    public void m10118a(IdJournal aVar) {
        if (this.f4762b == null) {
            this.f4762b = new ArrayList();
        }
        this.f4762b.add(aVar);
    }

    /* renamed from: a */
    public IdTracking m10113a(List<IdJournal> list) {
        this.f4762b = list;
        return this;
    }

    /* renamed from: a */
    public IdTracking m10115a(String str) {
        this.f4763c = str;
        return this;
    }

    /* renamed from: a */
    public EnumC0760e fieldForId(int i) {
        return EnumC0760e.m10085a(i);
    }

    /* renamed from: a */
    private void m10116a(ObjectOutputStream objectOutputStream) {
        try {
            write(new TCompactProtocol(new TIOStreamTransport(objectOutputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m10117a(ObjectInputStream objectInputStream) {
        try {
            read(new TCompactProtocol(new TIOStreamTransport(objectInputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }
}
