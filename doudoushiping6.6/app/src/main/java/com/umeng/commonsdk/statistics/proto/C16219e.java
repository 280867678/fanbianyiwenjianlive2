package com.umeng.commonsdk.statistics.proto;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.AbstractC16053ax;
import com.umeng.commonsdk.proguard.AbstractC16062g;
import com.umeng.commonsdk.proguard.AbstractC16073l;
import com.umeng.commonsdk.proguard.AbstractC16076o;
import com.umeng.commonsdk.proguard.AbstractC16077p;
import com.umeng.commonsdk.proguard.AbstractC16078q;
import com.umeng.commonsdk.proguard.AbstractC16080s;
import com.umeng.commonsdk.proguard.C16026ae;
import com.umeng.commonsdk.proguard.C16038al;
import com.umeng.commonsdk.proguard.C16042ap;
import com.umeng.commonsdk.proguard.C16043aq;
import com.umeng.commonsdk.proguard.C16056b;
import com.umeng.commonsdk.proguard.C16070i;
import com.umeng.commonsdk.proguard.C16074m;
import com.umeng.commonsdk.proguard.C16079r;
import com.umeng.commonsdk.proguard.C16081t;
import com.umeng.commonsdk.proguard.C16090x;
import com.umeng.commonsdk.proguard.C16091y;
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

/* renamed from: com.umeng.commonsdk.statistics.proto.e */
/* loaded from: classes3.dex */
public class C16219e implements AbstractC16073l<C16219e, EnumC16225e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC16225e, C16090x> f50482d;

    /* renamed from: e */
    private static final long f50483e = 7501688097813630241L;

    /* renamed from: f */
    private static final C16074m f50484f = new C16074m("ImprintValue");

    /* renamed from: g */
    private static final C16056b f50485g = new C16056b("value", (byte) 11, 1);

    /* renamed from: h */
    private static final C16056b f50486h = new C16056b("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final C16056b f50487i = new C16056b("guid", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC16076o>, AbstractC16077p> f50488j = new HashMap();

    /* renamed from: k */
    private static final int f50489k = 0;

    /* renamed from: a */
    public String f50490a;

    /* renamed from: b */
    public long f50491b;

    /* renamed from: c */
    public String f50492c;

    /* renamed from: l */
    private byte f50493l;

    /* renamed from: m */
    private EnumC16225e[] f50494m;

    static {
        f50488j.put(AbstractC16078q.class, new C16222b());
        f50488j.put(AbstractC16080s.class, new C16224d());
        EnumMap enumMap = new EnumMap(EnumC16225e.class);
        enumMap.put((EnumMap) EnumC16225e.VALUE, (EnumC16225e) new C16090x("value", (byte) 2, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16225e.TS, (EnumC16225e) new C16090x("ts", (byte) 1, new C16091y((byte) 10)));
        enumMap.put((EnumMap) EnumC16225e.GUID, (EnumC16225e) new C16090x("guid", (byte) 1, new C16091y((byte) 11)));
        f50482d = Collections.unmodifiableMap(enumMap);
        C16090x.m24169a(C16219e.class, f50482d);
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$e */
    /* loaded from: classes3.dex */
    public enum EnumC16225e implements AbstractC16053ax {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");
        

        /* renamed from: d */
        private static final Map<String, EnumC16225e> f50498d = new HashMap();

        /* renamed from: e */
        private final short f50500e;

        /* renamed from: f */
        private final String f50501f;

        static {
            Iterator it2 = EnumSet.allOf(EnumC16225e.class).iterator();
            while (it2.hasNext()) {
                EnumC16225e eVar = (EnumC16225e) it2.next();
                f50498d.put(eVar.mo23534b(), eVar);
            }
        }

        /* renamed from: a */
        public static EnumC16225e m23536a(int i) {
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
        public static EnumC16225e m23533b(int i) {
            EnumC16225e a = m23536a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        /* renamed from: a */
        public static EnumC16225e m23535a(String str) {
            return f50498d.get(str);
        }

        EnumC16225e(short s, String str) {
            this.f50500e = s;
            this.f50501f = str;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: a */
        public short mo23537a() {
            return this.f50500e;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: b */
        public String mo23534b() {
            return this.f50501f;
        }
    }

    public C16219e() {
        this.f50493l = (byte) 0;
        this.f50494m = new EnumC16225e[]{EnumC16225e.VALUE};
    }

    public C16219e(long j, String str) {
        this();
        this.f50491b = j;
        m23561b(true);
        this.f50492c = str;
    }

    public C16219e(C16219e eVar) {
        this.f50493l = (byte) 0;
        this.f50494m = new EnumC16225e[]{EnumC16225e.VALUE};
        this.f50493l = eVar.f50493l;
        if (eVar.m23558d()) {
            this.f50490a = eVar.f50490a;
        }
        this.f50491b = eVar.f50491b;
        if (eVar.m23552j()) {
            this.f50492c = eVar.f50492c;
        }
    }

    /* renamed from: a */
    public C16219e deepCopy() {
        return new C16219e(this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void clear() {
        this.f50490a = null;
        m23561b(false);
        this.f50491b = 0L;
        this.f50492c = null;
    }

    /* renamed from: b */
    public String m23563b() {
        return this.f50490a;
    }

    /* renamed from: a */
    public C16219e m23565a(String str) {
        this.f50490a = str;
        return this;
    }

    /* renamed from: c */
    public void m23560c() {
        this.f50490a = null;
    }

    /* renamed from: d */
    public boolean m23558d() {
        return this.f50490a != null;
    }

    /* renamed from: a */
    public void m23564a(boolean z) {
        if (!z) {
            this.f50490a = null;
        }
    }

    /* renamed from: e */
    public long m23557e() {
        return this.f50491b;
    }

    /* renamed from: a */
    public C16219e m23568a(long j) {
        this.f50491b = j;
        m23561b(true);
        return this;
    }

    /* renamed from: f */
    public void m23556f() {
        this.f50493l = C16042ap.m24397b(this.f50493l, 0);
    }

    /* renamed from: g */
    public boolean m23555g() {
        return C16042ap.m24409a(this.f50493l, 0);
    }

    /* renamed from: b */
    public void m23561b(boolean z) {
        this.f50493l = C16042ap.m24408a(this.f50493l, 0, z);
    }

    /* renamed from: h */
    public String m23554h() {
        return this.f50492c;
    }

    /* renamed from: b */
    public C16219e m23562b(String str) {
        this.f50492c = str;
        return this;
    }

    /* renamed from: i */
    public void m23553i() {
        this.f50492c = null;
    }

    /* renamed from: j */
    public boolean m23552j() {
        return this.f50492c != null;
    }

    /* renamed from: c */
    public void m23559c(boolean z) {
        if (!z) {
            this.f50492c = null;
        }
    }

    /* renamed from: a */
    public EnumC16225e fieldForId(int i) {
        return EnumC16225e.m23536a(i);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void read(AbstractC16062g gVar) throws C16079r {
        f50488j.get(gVar.mo24335D()).mo23539a().mo23543a(gVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void write(AbstractC16062g gVar) throws C16079r {
        f50488j.get(gVar.mo24335D()).mo23539a().mo23541b(gVar, this);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (m23558d()) {
            sb.append("value:");
            String str = this.f50490a;
            if (str == null) {
                sb.append(Constants.f8361n);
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
        sb.append(this.f50491b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.f50492c;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: k */
    public void m23551k() throws C16079r {
        if (this.f50492c == null) {
            throw new C16038al("Required field 'guid' was not present! Struct: " + toString());
        }
    }

    /* renamed from: a */
    private void m23566a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C16026ae(new C16081t(objectOutputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m23567a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f50493l = (byte) 0;
            read(new C16026ae(new C16081t(objectInputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$b */
    /* loaded from: classes3.dex */
    private static class C16222b implements AbstractC16077p {
        private C16222b() {
        }

        /* renamed from: b */
        public C16221a mo23539a() {
            return new C16221a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$a */
    /* loaded from: classes3.dex */
    public static class C16221a extends AbstractC16078q<C16219e> {
        private C16221a() {
        }

        /* renamed from: a */
        public void mo23543a(AbstractC16062g gVar, C16219e eVar) throws C16079r {
            gVar.mo24311j();
            while (true) {
                C16056b l = gVar.mo24309l();
                if (l.f49915b == 0) {
                    break;
                }
                short s = l.f49916c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            C16070i.m24216a(gVar, l.f49915b);
                        } else if (l.f49915b == 11) {
                            eVar.f50492c = gVar.mo24295z();
                            eVar.m23559c(true);
                        } else {
                            C16070i.m24216a(gVar, l.f49915b);
                        }
                    } else if (l.f49915b == 10) {
                        eVar.f50491b = gVar.mo24297x();
                        eVar.m23561b(true);
                    } else {
                        C16070i.m24216a(gVar, l.f49915b);
                    }
                } else if (l.f49915b == 11) {
                    eVar.f50490a = gVar.mo24295z();
                    eVar.m23564a(true);
                } else {
                    C16070i.m24216a(gVar, l.f49915b);
                }
                gVar.mo24308m();
            }
            gVar.mo24310k();
            if (eVar.m23555g()) {
                eVar.m23551k();
                return;
            }
            throw new C16038al("Required field 'ts' was not found in serialized data! Struct: " + toString());
        }

        /* renamed from: b */
        public void mo23541b(AbstractC16062g gVar, C16219e eVar) throws C16079r {
            eVar.m23551k();
            gVar.mo24324a(C16219e.f50484f);
            if (eVar.f50490a != null && eVar.m23558d()) {
                gVar.mo24329a(C16219e.f50485g);
                gVar.mo24323a(eVar.f50490a);
                gVar.mo24318c();
            }
            gVar.mo24329a(C16219e.f50486h);
            gVar.mo24330a(eVar.f50491b);
            gVar.mo24318c();
            if (eVar.f50492c != null) {
                gVar.mo24329a(C16219e.f50487i);
                gVar.mo24323a(eVar.f50492c);
                gVar.mo24318c();
            }
            gVar.mo24317d();
            gVar.mo24319b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$d */
    /* loaded from: classes3.dex */
    private static class C16224d implements AbstractC16077p {
        private C16224d() {
        }

        /* renamed from: b */
        public C16223c mo23539a() {
            return new C16223c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$c */
    /* loaded from: classes3.dex */
    public static class C16223c extends AbstractC16080s<C16219e> {
        private C16223c() {
        }

        /* renamed from: a */
        public void mo23541b(AbstractC16062g gVar, C16219e eVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            aqVar.mo24330a(eVar.f50491b);
            aqVar.mo24323a(eVar.f50492c);
            BitSet bitSet = new BitSet();
            if (eVar.m23558d()) {
                bitSet.set(0);
            }
            aqVar.m24393a(bitSet, 1);
            if (eVar.m23558d()) {
                aqVar.mo24323a(eVar.f50490a);
            }
        }

        /* renamed from: b */
        public void mo23543a(AbstractC16062g gVar, C16219e eVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            eVar.f50491b = aqVar.mo24297x();
            eVar.m23561b(true);
            eVar.f50492c = aqVar.mo24295z();
            eVar.m23559c(true);
            if (aqVar.m24391b(1).get(0)) {
                eVar.f50490a = aqVar.mo24295z();
                eVar.m23564a(true);
            }
        }
    }
}
