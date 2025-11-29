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
import com.umeng.commonsdk.proguard.TException;
import com.umeng.commonsdk.proguard.TField;
import com.umeng.commonsdk.proguard.TFieldIdEnum;
import com.umeng.commonsdk.proguard.TList;
import com.umeng.commonsdk.proguard.TMap;
import com.umeng.commonsdk.proguard.TProtocol;
import com.umeng.commonsdk.proguard.TProtocolException;
import com.umeng.commonsdk.proguard.TProtocolUtil;
import com.umeng.commonsdk.proguard.TStruct;
import com.umeng.commonsdk.proguard.TTupleProtocol;
import com.umeng.commonsdk.proguard.TupleScheme;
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

/* renamed from: com.umeng.commonsdk.statistics.proto.c */
/* loaded from: classes2.dex */
public class IdTracking implements TBase<IdTracking, EnumC5095e>, Serializable, Cloneable {

    /* renamed from: a */
    public static final TStruct f34947a = new TStruct("IdTracking");

    /* renamed from: b */
    public static final TField f34948b = new TField("snapshots", (byte) 13, 1);

    /* renamed from: c */
    public static final TField f34949c = new TField("journals", (byte) 15, 2);

    /* renamed from: d */
    public static final TField f34950d = new TField("checksum", (byte) 11, 3);

    /* renamed from: e */
    public static final Map<Class<? extends IScheme>, SchemeFactory> f34951e = new HashMap();

    /* renamed from: f */
    public static final Map<EnumC5095e, FieldMetaData> f34952f;

    /* renamed from: g */
    public Map<String, IdSnapshot> f34953g;

    /* renamed from: h */
    public List<IdJournal> f34954h;

    /* renamed from: i */
    public String f34955i;

    /* renamed from: j */
    public EnumC5095e[] f34956j = {EnumC5095e.JOURNALS, EnumC5095e.CHECKSUM};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IdTracking.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$a */
    /* loaded from: classes2.dex */
    public static class C5091a extends StandardScheme<IdTracking> {
        public C5091a() {
        }

        /* renamed from: a */
        public void mo6347b(TProtocol ahVar, IdTracking cVar) throws TException {
            ahVar.mo6918i();
            while (true) {
                TField k = ahVar.mo6916k();
                byte b = k.f34532b;
                if (b == 0) {
                    ahVar.mo6917j();
                    cVar.m6401g();
                    return;
                }
                short s = k.f34533c;
                int i = 0;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            TProtocolUtil.m6901a(ahVar, b);
                        } else if (b == 11) {
                            cVar.f34955i = ahVar.mo6902y();
                            cVar.m6405c(true);
                        } else {
                            TProtocolUtil.m6901a(ahVar, b);
                        }
                    } else if (b == 15) {
                        TList o = ahVar.mo6912o();
                        cVar.f34954h = new ArrayList(o.f34535b);
                        while (i < o.f34535b) {
                            IdJournal aVar = new IdJournal();
                            aVar.mo6367a(ahVar);
                            cVar.f34954h.add(aVar);
                            i++;
                        }
                        ahVar.mo6911p();
                        cVar.m6407b(true);
                    } else {
                        TProtocolUtil.m6901a(ahVar, b);
                    }
                } else if (b == 13) {
                    TMap m = ahVar.mo6914m();
                    cVar.f34953g = new HashMap(m.f34538c * 2);
                    while (i < m.f34538c) {
                        String y = ahVar.mo6902y();
                        IdSnapshot bVar = new IdSnapshot();
                        bVar.mo6367a(ahVar);
                        cVar.f34953g.put(y, bVar);
                        i++;
                    }
                    ahVar.mo6913n();
                    cVar.m6408a(true);
                } else {
                    TProtocolUtil.m6901a(ahVar, b);
                }
                ahVar.mo6915l();
            }
        }

        /* renamed from: b */
        public void mo6349a(TProtocol ahVar, IdTracking cVar) throws TException {
            cVar.m6401g();
            ahVar.mo6928a(IdTracking.f34947a);
            if (cVar.f34953g != null) {
                ahVar.mo6931a(IdTracking.f34948b);
                ahVar.mo6929a(new TMap((byte) 11, (byte) 12, cVar.f34953g.size()));
                for (Map.Entry<String, IdSnapshot> entry : cVar.f34953g.entrySet()) {
                    ahVar.mo6927a(entry.getKey());
                    entry.getValue().mo6365b(ahVar);
                }
                ahVar.mo6920g();
                ahVar.mo6922e();
            }
            if (cVar.f34954h != null && cVar.m6403e()) {
                ahVar.mo6931a(IdTracking.f34949c);
                ahVar.mo6930a(new TList((byte) 12, cVar.f34954h.size()));
                for (IdJournal aVar : cVar.f34954h) {
                    aVar.mo6365b(ahVar);
                }
                ahVar.mo6919h();
                ahVar.mo6922e();
            }
            if (cVar.f34955i != null && cVar.m6402f()) {
                ahVar.mo6931a(IdTracking.f34950d);
                ahVar.mo6927a(cVar.f34955i);
                ahVar.mo6922e();
            }
            ahVar.mo6921f();
            ahVar.mo6923d();
        }
    }

    /* compiled from: IdTracking.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$b */
    /* loaded from: classes2.dex */
    private static class C5092b implements SchemeFactory {
        public C5092b() {
        }

        /* renamed from: a */
        public C5091a mo6344b() {
            return new C5091a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IdTracking.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$c */
    /* loaded from: classes2.dex */
    public static class C5093c extends TupleScheme<IdTracking> {
        public C5093c() {
        }

        /* renamed from: a */
        public void mo6349a(TProtocol ahVar, IdTracking cVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo6933a(cVar.f34953g.size());
            for (Map.Entry<String, IdSnapshot> entry : cVar.f34953g.entrySet()) {
                anVar.mo6927a(entry.getKey());
                entry.getValue().mo6365b(anVar);
            }
            BitSet bitSet = new BitSet();
            if (cVar.m6403e()) {
                bitSet.set(0);
            }
            if (cVar.m6402f()) {
                bitSet.set(1);
            }
            anVar.m6899a(bitSet, 2);
            if (cVar.m6403e()) {
                anVar.mo6933a(cVar.f34954h.size());
                for (IdJournal aVar : cVar.f34954h) {
                    aVar.mo6365b(anVar);
                }
            }
            if (cVar.m6402f()) {
                anVar.mo6927a(cVar.f34955i);
            }
        }

        /* renamed from: b */
        public void mo6347b(TProtocol ahVar, IdTracking cVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            TMap aeVar = new TMap((byte) 11, (byte) 12, anVar.mo6905v());
            cVar.f34953g = new HashMap(aeVar.f34538c * 2);
            for (int i = 0; i < aeVar.f34538c; i++) {
                String y = anVar.mo6902y();
                IdSnapshot bVar = new IdSnapshot();
                bVar.mo6367a(anVar);
                cVar.f34953g.put(y, bVar);
            }
            cVar.m6408a(true);
            BitSet b = anVar.mo6897b(2);
            if (b.get(0)) {
                TList adVar = new TList((byte) 12, anVar.mo6905v());
                cVar.f34954h = new ArrayList(adVar.f34535b);
                for (int i2 = 0; i2 < adVar.f34535b; i2++) {
                    IdJournal aVar = new IdJournal();
                    aVar.mo6367a(anVar);
                    cVar.f34954h.add(aVar);
                }
                cVar.m6407b(true);
            }
            if (b.get(1)) {
                cVar.f34955i = anVar.mo6902y();
                cVar.m6405c(true);
            }
        }
    }

    /* compiled from: IdTracking.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$d */
    /* loaded from: classes2.dex */
    private static class C5094d implements SchemeFactory {
        public C5094d() {
        }

        /* renamed from: a */
        public C5093c mo6344b() {
            return new C5093c();
        }
    }

    /* compiled from: IdTracking.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$e */
    /* loaded from: classes2.dex */
    public enum EnumC5095e implements TFieldIdEnum {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        public static final Map<String, EnumC5095e> f34960d = new HashMap();

        /* renamed from: f */
        public final short f34962f;

        /* renamed from: g */
        public final String f34963g;

        static {
            Iterator it = EnumSet.allOf(EnumC5095e.class).iterator();
            while (it.hasNext()) {
                EnumC5095e eVar = (EnumC5095e) it.next();
                f34960d.put(eVar.m6390c(), eVar);
            }
        }

        EnumC5095e(short s, String str) {
            this.f34962f = s;
            this.f34963g = str;
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo6343a() {
            return this.f34962f;
        }

        /* renamed from: c */
        public String m6390c() {
            return this.f34963g;
        }
    }

    static {
        f34951e.put(StandardScheme.class, new C5092b());
        f34951e.put(TupleScheme.class, new C5094d());
        EnumMap enumMap = new EnumMap(EnumC5095e.class);
        enumMap.put((EnumMap) EnumC5095e.SNAPSHOTS, (EnumC5095e) new FieldMetaData("snapshots", (byte) 1, new MapMetaData((byte) 13, new FieldValueMetaData((byte) 11), new StructMetaData((byte) 12, IdSnapshot.class))));
        enumMap.put((EnumMap) EnumC5095e.JOURNALS, (EnumC5095e) new FieldMetaData("journals", (byte) 2, new ListMetaData((byte) 15, new StructMetaData((byte) 12, IdJournal.class))));
        enumMap.put((EnumMap) EnumC5095e.CHECKSUM, (EnumC5095e) new FieldMetaData("checksum", (byte) 2, new FieldValueMetaData((byte) 11)));
        f34952f = Collections.unmodifiableMap(enumMap);
        FieldMetaData.m6798a(IdTracking.class, f34952f);
    }

    /* renamed from: a */
    public IdTracking m6409a(Map<String, IdSnapshot> map) {
        this.f34953g = map;
        return this;
    }

    /* renamed from: b */
    public void m6407b(boolean z) {
        if (!z) {
            this.f34954h = null;
        }
    }

    /* renamed from: c */
    public Map<String, IdSnapshot> m6406c() {
        return this.f34953g;
    }

    /* renamed from: d */
    public List<IdJournal> m6404d() {
        return this.f34954h;
    }

    /* renamed from: e */
    public boolean m6403e() {
        return this.f34954h != null;
    }

    /* renamed from: f */
    public boolean m6402f() {
        return this.f34955i != null;
    }

    /* renamed from: g */
    public void m6401g() throws TException {
        if (this.f34953g == null) {
            throw new TProtocolException("Required field 'snapshots' was not present! Struct: " + toString());
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(");
        sb.append("snapshots:");
        Map<String, IdSnapshot> map = this.f34953g;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        if (m6403e()) {
            sb.append(", ");
            sb.append("journals:");
            List<IdJournal> list = this.f34954h;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m6402f()) {
            sb.append(", ");
            sb.append("checksum:");
            String str = this.f34955i;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a */
    public void m6408a(boolean z) {
        if (!z) {
            this.f34953g = null;
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: b */
    public void mo6365b(TProtocol ahVar) throws TException {
        f34951e.get(ahVar.mo6895c()).mo6344b().mo6349a(ahVar, this);
    }

    /* renamed from: c */
    public void m6405c(boolean z) {
        if (!z) {
            this.f34955i = null;
        }
    }

    /* renamed from: a */
    public IdTracking m6410a(List<IdJournal> list) {
        this.f34954h = list;
        return this;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: a */
    public void mo6367a(TProtocol ahVar) throws TException {
        f34951e.get(ahVar.mo6895c()).mo6344b().mo6347b(ahVar, this);
    }
}
