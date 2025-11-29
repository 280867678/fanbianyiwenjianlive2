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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import tencent.p583s1.outline;

/* renamed from: com.umeng.commonsdk.statistics.proto.b */
/* loaded from: classes.dex */
public class IdSnapshot implements TBase<IdSnapshot, EnumC0754e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC0754e, FieldMetaData> f4734d;

    /* renamed from: e */
    private static final long f4735e = -6496538196005191531L;

    /* renamed from: f */
    private static final TStruct f4736f = new TStruct("IdSnapshot");

    /* renamed from: g */
    private static final TField f4737g = new TField("identity", (byte) 11, 1);

    /* renamed from: h */
    private static final TField f4738h = new TField("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final TField f4739i = new TField("version", (byte) 8, 3);

    /* renamed from: j */
    private static final Map<Class<? extends IScheme>, SchemeFactory> f4740j;

    /* renamed from: k */
    private static final int f4741k = 0;

    /* renamed from: l */
    private static final int f4742l = 1;

    /* renamed from: a */
    public String f4743a;

    /* renamed from: b */
    public long f4744b;

    /* renamed from: c */
    public int f4745c;

    /* renamed from: m */
    private byte f4746m;

    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$a */
    /* loaded from: classes.dex */
    public static class C0750a extends StandardScheme<IdSnapshot> {
        private C0750a() {
        }

        /* renamed from: a */
        public void mo10018b(TProtocol ahVar, IdSnapshot bVar) {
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
                        } else if (b == 8) {
                            bVar.f4745c = ahVar.mo10711w();
                            bVar.m10142c(true);
                        } else {
                            TProtocolUtil.m10705a(ahVar, b);
                        }
                    } else if (b == 10) {
                        bVar.f4744b = ahVar.mo10710x();
                        bVar.m10144b(true);
                    } else {
                        TProtocolUtil.m10705a(ahVar, b);
                    }
                } else if (b == 11) {
                    bVar.f4743a = ahVar.mo10708z();
                    bVar.m10147a(true);
                } else {
                    TProtocolUtil.m10705a(ahVar, b);
                }
                ahVar.mo10721m();
            }
            ahVar.mo10723k();
            if (!bVar.m10138g()) {
                StringBuilder T = outline.m3646T("Required field 'ts' was not found in serialized data! Struct: ");
                T.append(toString());
                throw new TProtocolException(T.toString());
            } else if (bVar.m10135j()) {
                bVar.m10134k();
            } else {
                StringBuilder T2 = outline.m3646T("Required field 'version' was not found in serialized data! Struct: ");
                T2.append(toString());
                throw new TProtocolException(T2.toString());
            }
        }

        /* renamed from: b */
        public void mo10020a(TProtocol ahVar, IdSnapshot bVar) {
            bVar.m10134k();
            ahVar.mo10737a(IdSnapshot.f4736f);
            if (bVar.f4743a != null) {
                ahVar.mo10742a(IdSnapshot.f4737g);
                ahVar.mo10736a(bVar.f4743a);
                ahVar.mo10731c();
            }
            ahVar.mo10742a(IdSnapshot.f4738h);
            ahVar.mo10743a(bVar.f4744b);
            ahVar.mo10731c();
            ahVar.mo10742a(IdSnapshot.f4739i);
            ahVar.mo10744a(bVar.f4745c);
            ahVar.mo10731c();
            ahVar.mo10730d();
            ahVar.mo10732b();
        }
    }

    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$b */
    /* loaded from: classes.dex */
    public static class C0751b implements SchemeFactory {
        private C0751b() {
        }

        /* renamed from: a */
        public C0750a mo10015b() {
            return new C0750a();
        }
    }

    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$c */
    /* loaded from: classes.dex */
    public static class C0752c extends TupleScheme<IdSnapshot> {
        private C0752c() {
        }

        /* renamed from: a */
        public void mo10020a(TProtocol ahVar, IdSnapshot bVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo10736a(bVar.f4743a);
            anVar.mo10743a(bVar.f4744b);
            anVar.mo10744a(bVar.f4745c);
        }

        /* renamed from: b */
        public void mo10018b(TProtocol ahVar, IdSnapshot bVar) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            bVar.f4743a = anVar.mo10708z();
            bVar.m10147a(true);
            bVar.f4744b = anVar.mo10710x();
            bVar.m10144b(true);
            bVar.f4745c = anVar.mo10711w();
            bVar.m10142c(true);
        }
    }

    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$d */
    /* loaded from: classes.dex */
    public static class C0753d implements SchemeFactory {
        private C0753d() {
        }

        /* renamed from: a */
        public C0752c mo10015b() {
            return new C0752c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f4740j = hashMap;
        hashMap.put(StandardScheme.class, new C0751b());
        hashMap.put(TupleScheme.class, new C0753d());
        EnumMap enumMap = new EnumMap(EnumC0754e.class);
        enumMap.put((EnumMap) EnumC0754e.IDENTITY, (EnumC0754e) new FieldMetaData("identity", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0754e.TS, (EnumC0754e) new FieldMetaData("ts", (byte) 1, new FieldValueMetaData((byte) 10)));
        enumMap.put((EnumMap) EnumC0754e.VERSION, (EnumC0754e) new FieldMetaData("version", (byte) 1, new FieldValueMetaData((byte) 8)));
        Map<EnumC0754e, FieldMetaData> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f4734d = unmodifiableMap;
        FieldMetaData.m10501a(IdSnapshot.class, unmodifiableMap);
    }

    public IdSnapshot() {
        this.f4746m = (byte) 0;
    }

    /* renamed from: a */
    public IdSnapshot deepCopy() {
        return new IdSnapshot(this);
    }

    /* renamed from: b */
    public String m10146b() {
        return this.f4743a;
    }

    /* renamed from: c */
    public void m10143c() {
        this.f4743a = null;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void clear() {
        this.f4743a = null;
        m10144b(false);
        this.f4744b = 0L;
        m10142c(false);
        this.f4745c = 0;
    }

    /* renamed from: d */
    public boolean m10141d() {
        return this.f4743a != null;
    }

    /* renamed from: e */
    public long m10140e() {
        return this.f4744b;
    }

    /* renamed from: f */
    public void m10139f() {
        this.f4746m = EncodingUtils.m10583b(this.f4746m, 0);
    }

    /* renamed from: g */
    public boolean m10138g() {
        return EncodingUtils.m10595a(this.f4746m, 0);
    }

    /* renamed from: h */
    public int m10137h() {
        return this.f4745c;
    }

    /* renamed from: i */
    public void m10136i() {
        this.f4746m = EncodingUtils.m10583b(this.f4746m, 1);
    }

    /* renamed from: j */
    public boolean m10135j() {
        return EncodingUtils.m10595a(this.f4746m, 1);
    }

    /* renamed from: k */
    public void m10134k() {
        if (this.f4743a == null) {
            StringBuilder T = outline.m3646T("Required field 'identity' was not present! Struct: ");
            T.append(toString());
            throw new TProtocolException(T.toString());
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void read(TProtocol ahVar) {
        f4740j.get(ahVar.mo10702D()).mo10015b().mo10018b(ahVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        String str = this.f4743a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f4744b);
        sb.append(", ");
        sb.append("version:");
        return outline.m3656J(sb, this.f4745c, ")");
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void write(TProtocol ahVar) {
        f4740j.get(ahVar.mo10702D()).mo10015b().mo10020a(ahVar, this);
    }

    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$e */
    /* loaded from: classes.dex */
    public enum EnumC0754e implements TFieldIdEnum {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");
        

        /* renamed from: d */
        private static final Map<String, EnumC0754e> f4750d = new HashMap();

        /* renamed from: e */
        private final short f4752e;

        /* renamed from: f */
        private final String f4753f;

        static {
            Iterator it = EnumSet.allOf(EnumC0754e.class).iterator();
            while (it.hasNext()) {
                EnumC0754e eVar = (EnumC0754e) it.next();
                f4750d.put(eVar.mo10011b(), eVar);
            }
        }

        EnumC0754e(short s, String str) {
            this.f4752e = s;
            this.f4753f = str;
        }

        /* renamed from: a */
        public static EnumC0754e m10123a(int i) {
            if (i == 1) {
                return IDENTITY;
            }
            if (i == 2) {
                return TS;
            }
            if (i != 3) {
                return null;
            }
            return VERSION;
        }

        /* renamed from: b */
        public static EnumC0754e m10121b(int i) {
            EnumC0754e a = m10123a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException(outline.m3591y("Field ", i, " doesn't exist!"));
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: b */
        public String mo10011b() {
            return this.f4753f;
        }

        /* renamed from: a */
        public static EnumC0754e m10122a(String str) {
            return f4750d.get(str);
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo10014a() {
            return this.f4752e;
        }
    }

    /* renamed from: a */
    public IdSnapshot m10148a(String str) {
        this.f4743a = str;
        return this;
    }

    /* renamed from: b */
    public void m10144b(boolean z) {
        this.f4746m = EncodingUtils.m10594a(this.f4746m, 0, z);
    }

    /* renamed from: c */
    public void m10142c(boolean z) {
        this.f4746m = EncodingUtils.m10594a(this.f4746m, 1, z);
    }

    public IdSnapshot(String str, long j, int i) {
        this();
        this.f4743a = str;
        this.f4744b = j;
        m10144b(true);
        this.f4745c = i;
        m10142c(true);
    }

    /* renamed from: a */
    public void m10147a(boolean z) {
        if (!z) {
            this.f4743a = null;
        }
    }

    /* renamed from: b */
    public EnumC0754e fieldForId(int i) {
        return EnumC0754e.m10123a(i);
    }

    /* renamed from: a */
    public IdSnapshot m10151a(long j) {
        this.f4744b = j;
        m10144b(true);
        return this;
    }

    /* renamed from: a */
    public IdSnapshot m10152a(int i) {
        this.f4745c = i;
        m10142c(true);
        return this;
    }

    /* renamed from: a */
    private void m10149a(ObjectOutputStream objectOutputStream) {
        try {
            write(new TCompactProtocol(new TIOStreamTransport(objectOutputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }

    public IdSnapshot(IdSnapshot bVar) {
        this.f4746m = (byte) 0;
        this.f4746m = bVar.f4746m;
        if (bVar.m10141d()) {
            this.f4743a = bVar.f4743a;
        }
        this.f4744b = bVar.f4744b;
        this.f4745c = bVar.f4745c;
    }

    /* renamed from: a */
    private void m10150a(ObjectInputStream objectInputStream) {
        try {
            this.f4746m = (byte) 0;
            read(new TCompactProtocol(new TIOStreamTransport(objectInputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }
}
