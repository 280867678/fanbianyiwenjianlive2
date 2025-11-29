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

/* renamed from: com.umeng.commonsdk.statistics.proto.a */
/* loaded from: classes.dex */
public class IdJournal implements TBase<IdJournal, EnumC0748e>, Serializable, Cloneable {

    /* renamed from: e */
    public static final Map<EnumC0748e, FieldMetaData> f4711e;

    /* renamed from: f */
    private static final long f4712f = 9132678615281394583L;

    /* renamed from: g */
    private static final TStruct f4713g = new TStruct("IdJournal");

    /* renamed from: h */
    private static final TField f4714h = new TField("domain", (byte) 11, 1);

    /* renamed from: i */
    private static final TField f4715i = new TField("old_id", (byte) 11, 2);

    /* renamed from: j */
    private static final TField f4716j = new TField("new_id", (byte) 11, 3);

    /* renamed from: k */
    private static final TField f4717k = new TField("ts", (byte) 10, 4);

    /* renamed from: l */
    private static final Map<Class<? extends IScheme>, SchemeFactory> f4718l;

    /* renamed from: m */
    private static final int f4719m = 0;

    /* renamed from: a */
    public String f4720a;

    /* renamed from: b */
    public String f4721b;

    /* renamed from: c */
    public String f4722c;

    /* renamed from: d */
    public long f4723d;

    /* renamed from: n */
    private byte f4724n;

    /* renamed from: o */
    private EnumC0748e[] f4725o;

    /* compiled from: IdJournal.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$a */
    /* loaded from: classes.dex */
    public static class C0744a extends StandardScheme<IdJournal> {
        private C0744a() {
        }

        /* renamed from: a */
        public void mo10018b(TProtocol ahVar, IdJournal aVar) {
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
                            if (s != 4) {
                                TProtocolUtil.m10705a(ahVar, b);
                            } else if (b == 10) {
                                aVar.f4723d = ahVar.mo10710x();
                                aVar.m10178d(true);
                            } else {
                                TProtocolUtil.m10705a(ahVar, b);
                            }
                        } else if (b == 11) {
                            aVar.f4722c = ahVar.mo10708z();
                            aVar.m10180c(true);
                        } else {
                            TProtocolUtil.m10705a(ahVar, b);
                        }
                    } else if (b == 11) {
                        aVar.f4721b = ahVar.mo10708z();
                        aVar.m10183b(true);
                    } else {
                        TProtocolUtil.m10705a(ahVar, b);
                    }
                } else if (b == 11) {
                    aVar.f4720a = ahVar.mo10708z();
                    aVar.m10186a(true);
                } else {
                    TProtocolUtil.m10705a(ahVar, b);
                }
                ahVar.mo10721m();
            }
            ahVar.mo10723k();
            if (aVar.m10169m()) {
                aVar.m10168n();
                return;
            }
            StringBuilder T = outline.m3646T("Required field 'ts' was not found in serialized data! Struct: ");
            T.append(toString());
            throw new TProtocolException(T.toString());
        }

        /* renamed from: b */
        public void mo10020a(TProtocol ahVar, IdJournal aVar) {
            aVar.m10168n();
            ahVar.mo10737a(IdJournal.f4713g);
            if (aVar.f4720a != null) {
                ahVar.mo10742a(IdJournal.f4714h);
                ahVar.mo10736a(aVar.f4720a);
                ahVar.mo10731c();
            }
            if (aVar.f4721b != null && aVar.m10175g()) {
                ahVar.mo10742a(IdJournal.f4715i);
                ahVar.mo10736a(aVar.f4721b);
                ahVar.mo10731c();
            }
            if (aVar.f4722c != null) {
                ahVar.mo10742a(IdJournal.f4716j);
                ahVar.mo10736a(aVar.f4722c);
                ahVar.mo10731c();
            }
            ahVar.mo10742a(IdJournal.f4717k);
            ahVar.mo10743a(aVar.f4723d);
            ahVar.mo10731c();
            ahVar.mo10730d();
            ahVar.mo10732b();
        }
    }

    /* compiled from: IdJournal.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$b */
    /* loaded from: classes.dex */
    public static class C0745b implements SchemeFactory {
        private C0745b() {
        }

        /* renamed from: a */
        public C0744a mo10015b() {
            return new C0744a();
        }
    }

    /* compiled from: IdJournal.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$c */
    /* loaded from: classes.dex */
    public static class C0746c extends TupleScheme<IdJournal> {
        private C0746c() {
        }

        /* renamed from: a */
        public void mo10020a(TProtocol ahVar, IdJournal aVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo10736a(aVar.f4720a);
            anVar.mo10736a(aVar.f4722c);
            anVar.mo10743a(aVar.f4723d);
            BitSet bitSet = new BitSet();
            if (aVar.m10175g()) {
                bitSet.set(0);
            }
            anVar.m10701a(bitSet, 1);
            if (aVar.m10175g()) {
                anVar.mo10736a(aVar.f4721b);
            }
        }

        /* renamed from: b */
        public void mo10018b(TProtocol ahVar, IdJournal aVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            aVar.f4720a = anVar.mo10708z();
            aVar.m10186a(true);
            aVar.f4722c = anVar.mo10708z();
            aVar.m10180c(true);
            aVar.f4723d = anVar.mo10710x();
            aVar.m10178d(true);
            if (anVar.m10699b(1).get(0)) {
                aVar.f4721b = anVar.mo10708z();
                aVar.m10183b(true);
            }
        }
    }

    /* compiled from: IdJournal.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$d */
    /* loaded from: classes.dex */
    public static class C0747d implements SchemeFactory {
        private C0747d() {
        }

        /* renamed from: a */
        public C0746c mo10015b() {
            return new C0746c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f4718l = hashMap;
        hashMap.put(StandardScheme.class, new C0745b());
        hashMap.put(TupleScheme.class, new C0747d());
        EnumMap enumMap = new EnumMap(EnumC0748e.class);
        enumMap.put((EnumMap) EnumC0748e.DOMAIN, (EnumC0748e) new FieldMetaData("domain", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0748e.OLD_ID, (EnumC0748e) new FieldMetaData("old_id", (byte) 2, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0748e.NEW_ID, (EnumC0748e) new FieldMetaData("new_id", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0748e.TS, (EnumC0748e) new FieldMetaData("ts", (byte) 1, new FieldValueMetaData((byte) 10)));
        Map<EnumC0748e, FieldMetaData> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f4711e = unmodifiableMap;
        FieldMetaData.m10501a(IdJournal.class, unmodifiableMap);
    }

    public IdJournal() {
        this.f4724n = (byte) 0;
        this.f4725o = new EnumC0748e[]{EnumC0748e.OLD_ID};
    }

    /* renamed from: a */
    public IdJournal deepCopy() {
        return new IdJournal(this);
    }

    /* renamed from: b */
    public String m10185b() {
        return this.f4720a;
    }

    /* renamed from: c */
    public void m10182c() {
        this.f4720a = null;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void clear() {
        this.f4720a = null;
        this.f4721b = null;
        this.f4722c = null;
        m10178d(false);
        this.f4723d = 0L;
    }

    /* renamed from: d */
    public boolean m10179d() {
        return this.f4720a != null;
    }

    /* renamed from: e */
    public String m10177e() {
        return this.f4721b;
    }

    /* renamed from: f */
    public void m10176f() {
        this.f4721b = null;
    }

    /* renamed from: g */
    public boolean m10175g() {
        return this.f4721b != null;
    }

    /* renamed from: h */
    public String m10174h() {
        return this.f4722c;
    }

    /* renamed from: i */
    public void m10173i() {
        this.f4722c = null;
    }

    /* renamed from: j */
    public boolean m10172j() {
        return this.f4722c != null;
    }

    /* renamed from: k */
    public long m10171k() {
        return this.f4723d;
    }

    /* renamed from: l */
    public void m10170l() {
        this.f4724n = EncodingUtils.m10583b(this.f4724n, 0);
    }

    /* renamed from: m */
    public boolean m10169m() {
        return EncodingUtils.m10595a(this.f4724n, 0);
    }

    /* renamed from: n */
    public void m10168n() {
        if (this.f4720a == null) {
            StringBuilder T = outline.m3646T("Required field 'domain' was not present! Struct: ");
            T.append(toString());
            throw new TProtocolException(T.toString());
        } else if (this.f4722c == null) {
            StringBuilder T2 = outline.m3646T("Required field 'new_id' was not present! Struct: ");
            T2.append(toString());
            throw new TProtocolException(T2.toString());
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void read(TProtocol ahVar) {
        f4718l.get(ahVar.mo10702D()).mo10015b().mo10018b(ahVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(");
        sb.append("domain:");
        String str = this.f4720a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (m10175g()) {
            sb.append(", ");
            sb.append("old_id:");
            String str2 = this.f4721b;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("new_id:");
        String str3 = this.f4722c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f4723d);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void write(TProtocol ahVar) {
        f4718l.get(ahVar.mo10702D()).mo10015b().mo10020a(ahVar, this);
    }

    /* compiled from: IdJournal.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$e */
    /* loaded from: classes.dex */
    public enum EnumC0748e implements TFieldIdEnum {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");
        

        /* renamed from: e */
        private static final Map<String, EnumC0748e> f4730e = new HashMap();

        /* renamed from: f */
        private final short f4732f;

        /* renamed from: g */
        private final String f4733g;

        static {
            Iterator it = EnumSet.allOf(EnumC0748e.class).iterator();
            while (it.hasNext()) {
                EnumC0748e eVar = (EnumC0748e) it.next();
                f4730e.put(eVar.mo10011b(), eVar);
            }
        }

        EnumC0748e(short s, String str) {
            this.f4732f = s;
            this.f4733g = str;
        }

        /* renamed from: a */
        public static EnumC0748e m10156a(int i) {
            if (i == 1) {
                return DOMAIN;
            }
            if (i == 2) {
                return OLD_ID;
            }
            if (i == 3) {
                return NEW_ID;
            }
            if (i != 4) {
                return null;
            }
            return TS;
        }

        /* renamed from: b */
        public static EnumC0748e m10154b(int i) {
            EnumC0748e a = m10156a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException(outline.m3591y("Field ", i, " doesn't exist!"));
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: b */
        public String mo10011b() {
            return this.f4733g;
        }

        /* renamed from: a */
        public static EnumC0748e m10155a(String str) {
            return f4730e.get(str);
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo10014a() {
            return this.f4732f;
        }
    }

    /* renamed from: a */
    public IdJournal m10187a(String str) {
        this.f4720a = str;
        return this;
    }

    /* renamed from: b */
    public IdJournal m10184b(String str) {
        this.f4721b = str;
        return this;
    }

    /* renamed from: c */
    public IdJournal m10181c(String str) {
        this.f4722c = str;
        return this;
    }

    /* renamed from: d */
    public void m10178d(boolean z) {
        this.f4724n = EncodingUtils.m10594a(this.f4724n, 0, z);
    }

    /* renamed from: a */
    public void m10186a(boolean z) {
        if (!z) {
            this.f4720a = null;
        }
    }

    /* renamed from: b */
    public void m10183b(boolean z) {
        if (!z) {
            this.f4721b = null;
        }
    }

    /* renamed from: c */
    public void m10180c(boolean z) {
        if (!z) {
            this.f4722c = null;
        }
    }

    public IdJournal(String str, String str2, long j) {
        this();
        this.f4720a = str;
        this.f4722c = str2;
        this.f4723d = j;
        m10178d(true);
    }

    /* renamed from: a */
    public IdJournal m10190a(long j) {
        this.f4723d = j;
        m10178d(true);
        return this;
    }

    /* renamed from: a */
    public EnumC0748e fieldForId(int i) {
        return EnumC0748e.m10156a(i);
    }

    /* renamed from: a */
    private void m10188a(ObjectOutputStream objectOutputStream) {
        try {
            write(new TCompactProtocol(new TIOStreamTransport(objectOutputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }

    public IdJournal(IdJournal aVar) {
        this.f4724n = (byte) 0;
        this.f4725o = new EnumC0748e[]{EnumC0748e.OLD_ID};
        this.f4724n = aVar.f4724n;
        if (aVar.m10179d()) {
            this.f4720a = aVar.f4720a;
        }
        if (aVar.m10175g()) {
            this.f4721b = aVar.f4721b;
        }
        if (aVar.m10172j()) {
            this.f4722c = aVar.f4722c;
        }
        this.f4723d = aVar.f4723d;
    }

    /* renamed from: a */
    private void m10189a(ObjectInputStream objectInputStream) {
        try {
            this.f4724n = (byte) 0;
            read(new TCompactProtocol(new TIOStreamTransport(objectInputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }
}
