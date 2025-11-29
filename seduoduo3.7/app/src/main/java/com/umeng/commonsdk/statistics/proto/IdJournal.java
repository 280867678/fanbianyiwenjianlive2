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

/* renamed from: com.umeng.commonsdk.statistics.proto.a */
/* loaded from: classes2.dex */
public class IdJournal implements TBase<IdJournal, EnumC5083e>, Serializable, Cloneable {

    /* renamed from: a */
    public static final TStruct f34909a = new TStruct("IdJournal");

    /* renamed from: b */
    public static final TField f34910b = new TField("domain", (byte) 11, 1);

    /* renamed from: c */
    public static final TField f34911c = new TField("old_id", (byte) 11, 2);

    /* renamed from: d */
    public static final TField f34912d = new TField("new_id", (byte) 11, 3);

    /* renamed from: e */
    public static final TField f34913e = new TField("ts", (byte) 10, 4);

    /* renamed from: f */
    public static final Map<Class<? extends IScheme>, SchemeFactory> f34914f = new HashMap();

    /* renamed from: g */
    public static final Map<EnumC5083e, FieldMetaData> f34915g;

    /* renamed from: h */
    public String f34916h;

    /* renamed from: i */
    public String f34917i;

    /* renamed from: j */
    public String f34918j;

    /* renamed from: k */
    public long f34919k;

    /* renamed from: l */
    public byte f34920l = 0;

    /* renamed from: m */
    public EnumC5083e[] f34921m = {EnumC5083e.OLD_ID};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IdJournal.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$a */
    /* loaded from: classes2.dex */
    public static class C5079a extends StandardScheme<IdJournal> {
        public C5079a() {
        }

        /* renamed from: a */
        public void mo6347b(TProtocol ahVar, IdJournal aVar) throws TException {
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
                            if (s != 4) {
                                TProtocolUtil.m6901a(ahVar, b);
                            } else if (b == 10) {
                                aVar.f34919k = ahVar.mo6904w();
                                aVar.m6447d(true);
                            } else {
                                TProtocolUtil.m6901a(ahVar, b);
                            }
                        } else if (b == 11) {
                            aVar.f34918j = ahVar.mo6902y();
                            aVar.m6449c(true);
                        } else {
                            TProtocolUtil.m6901a(ahVar, b);
                        }
                    } else if (b == 11) {
                        aVar.f34917i = ahVar.mo6902y();
                        aVar.m6452b(true);
                    } else {
                        TProtocolUtil.m6901a(ahVar, b);
                    }
                } else if (b == 11) {
                    aVar.f34916h = ahVar.mo6902y();
                    aVar.m6454a(true);
                } else {
                    TProtocolUtil.m6901a(ahVar, b);
                }
                ahVar.mo6915l();
            }
            ahVar.mo6917j();
            if (aVar.m6448d()) {
                aVar.m6446e();
                return;
            }
            throw new TProtocolException("Required field 'ts' was not found in serialized data! Struct: " + toString());
        }

        /* renamed from: b */
        public void mo6349a(TProtocol ahVar, IdJournal aVar) throws TException {
            aVar.m6446e();
            ahVar.mo6928a(IdJournal.f34909a);
            if (aVar.f34916h != null) {
                ahVar.mo6931a(IdJournal.f34910b);
                ahVar.mo6927a(aVar.f34916h);
                ahVar.mo6922e();
            }
            if (aVar.f34917i != null && aVar.m6451c()) {
                ahVar.mo6931a(IdJournal.f34911c);
                ahVar.mo6927a(aVar.f34917i);
                ahVar.mo6922e();
            }
            if (aVar.f34918j != null) {
                ahVar.mo6931a(IdJournal.f34912d);
                ahVar.mo6927a(aVar.f34918j);
                ahVar.mo6922e();
            }
            ahVar.mo6931a(IdJournal.f34913e);
            ahVar.mo6932a(aVar.f34919k);
            ahVar.mo6922e();
            ahVar.mo6921f();
            ahVar.mo6923d();
        }
    }

    /* compiled from: IdJournal.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$b */
    /* loaded from: classes2.dex */
    private static class C5080b implements SchemeFactory {
        public C5080b() {
        }

        /* renamed from: a */
        public C5079a mo6344b() {
            return new C5079a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IdJournal.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$c */
    /* loaded from: classes2.dex */
    public static class C5081c extends TupleScheme<IdJournal> {
        public C5081c() {
        }

        /* renamed from: a */
        public void mo6349a(TProtocol ahVar, IdJournal aVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo6927a(aVar.f34916h);
            anVar.mo6927a(aVar.f34918j);
            anVar.mo6932a(aVar.f34919k);
            BitSet bitSet = new BitSet();
            if (aVar.m6451c()) {
                bitSet.set(0);
            }
            anVar.m6899a(bitSet, 1);
            if (aVar.m6451c()) {
                anVar.mo6927a(aVar.f34917i);
            }
        }

        /* renamed from: b */
        public void mo6347b(TProtocol ahVar, IdJournal aVar) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            aVar.f34916h = anVar.mo6902y();
            aVar.m6454a(true);
            aVar.f34918j = anVar.mo6902y();
            aVar.m6449c(true);
            aVar.f34919k = anVar.mo6904w();
            aVar.m6447d(true);
            if (anVar.mo6897b(1).get(0)) {
                aVar.f34917i = anVar.mo6902y();
                aVar.m6452b(true);
            }
        }
    }

    /* compiled from: IdJournal.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$d */
    /* loaded from: classes2.dex */
    private static class C5082d implements SchemeFactory {
        public C5082d() {
        }

        /* renamed from: a */
        public C5081c mo6344b() {
            return new C5081c();
        }
    }

    /* compiled from: IdJournal.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$e */
    /* loaded from: classes2.dex */
    public enum EnumC5083e implements TFieldIdEnum {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");
        

        /* renamed from: e */
        public static final Map<String, EnumC5083e> f34926e = new HashMap();

        /* renamed from: g */
        public final short f34928g;

        /* renamed from: h */
        public final String f34929h;

        static {
            Iterator it = EnumSet.allOf(EnumC5083e.class).iterator();
            while (it.hasNext()) {
                EnumC5083e eVar = (EnumC5083e) it.next();
                f34926e.put(eVar.m6434c(), eVar);
            }
        }

        EnumC5083e(short s, String str) {
            this.f34928g = s;
            this.f34929h = str;
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo6343a() {
            return this.f34928g;
        }

        /* renamed from: c */
        public String m6434c() {
            return this.f34929h;
        }
    }

    static {
        f34914f.put(StandardScheme.class, new C5080b());
        f34914f.put(TupleScheme.class, new C5082d());
        EnumMap enumMap = new EnumMap(EnumC5083e.class);
        enumMap.put((EnumMap) EnumC5083e.DOMAIN, (EnumC5083e) new FieldMetaData("domain", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5083e.OLD_ID, (EnumC5083e) new FieldMetaData("old_id", (byte) 2, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5083e.NEW_ID, (EnumC5083e) new FieldMetaData("new_id", (byte) 1, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5083e.TS, (EnumC5083e) new FieldMetaData("ts", (byte) 1, new FieldValueMetaData((byte) 10)));
        f34915g = Collections.unmodifiableMap(enumMap);
        FieldMetaData.m6798a(IdJournal.class, f34915g);
    }

    /* renamed from: a */
    public IdJournal m6455a(String str) {
        this.f34916h = str;
        return this;
    }

    /* renamed from: b */
    public IdJournal m6453b(String str) {
        this.f34917i = str;
        return this;
    }

    /* renamed from: c */
    public boolean m6451c() {
        return this.f34917i != null;
    }

    /* renamed from: d */
    public boolean m6448d() {
        return EncodingUtils.m6833a(this.f34920l, 0);
    }

    /* renamed from: e */
    public void m6446e() throws TException {
        if (this.f34916h == null) {
            throw new TProtocolException("Required field 'domain' was not present! Struct: " + toString());
        } else if (this.f34918j == null) {
            throw new TProtocolException("Required field 'new_id' was not present! Struct: " + toString());
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(");
        sb.append("domain:");
        String str = this.f34916h;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        if (m6451c()) {
            sb.append(", ");
            sb.append("old_id:");
            String str2 = this.f34917i;
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("new_id:");
        String str3 = this.f34918j;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f34919k);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: a */
    public void m6454a(boolean z) {
        if (!z) {
            this.f34916h = null;
        }
    }

    /* renamed from: b */
    public void m6452b(boolean z) {
        if (!z) {
            this.f34917i = null;
        }
    }

    /* renamed from: c */
    public IdJournal m6450c(String str) {
        this.f34918j = str;
        return this;
    }

    /* renamed from: d */
    public void m6447d(boolean z) {
        this.f34920l = EncodingUtils.m6832a(this.f34920l, 0, z);
    }

    /* renamed from: a */
    public IdJournal m6456a(long j) {
        this.f34919k = j;
        m6447d(true);
        return this;
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: b */
    public void mo6365b(TProtocol ahVar) throws TException {
        f34914f.get(ahVar.mo6895c()).mo6344b().mo6349a(ahVar, this);
    }

    /* renamed from: c */
    public void m6449c(boolean z) {
        if (!z) {
            this.f34918j = null;
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: a */
    public void mo6367a(TProtocol ahVar) throws TException {
        f34914f.get(ahVar.mo6895c()).mo6344b().mo6347b(ahVar, this);
    }
}
