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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.statistics.proto.b */
/* loaded from: classes3.dex */
public class C16198b implements AbstractC16073l<C16198b, EnumC16204e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC16204e, C16090x> f50425d;

    /* renamed from: e */
    private static final long f50426e = -6496538196005191531L;

    /* renamed from: f */
    private static final C16074m f50427f = new C16074m("IdSnapshot");

    /* renamed from: g */
    private static final C16056b f50428g = new C16056b("identity", (byte) 11, 1);

    /* renamed from: h */
    private static final C16056b f50429h = new C16056b("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final C16056b f50430i = new C16056b("version", (byte) 8, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC16076o>, AbstractC16077p> f50431j = new HashMap();

    /* renamed from: k */
    private static final int f50432k = 0;

    /* renamed from: l */
    private static final int f50433l = 1;

    /* renamed from: a */
    public String f50434a;

    /* renamed from: b */
    public long f50435b;

    /* renamed from: c */
    public int f50436c;

    /* renamed from: m */
    private byte f50437m;

    static {
        f50431j.put(AbstractC16078q.class, new C16201b());
        f50431j.put(AbstractC16080s.class, new C16203d());
        EnumMap enumMap = new EnumMap(EnumC16204e.class);
        enumMap.put((EnumMap) EnumC16204e.IDENTITY, (EnumC16204e) new C16090x("identity", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16204e.TS, (EnumC16204e) new C16090x("ts", (byte) 1, new C16091y((byte) 10)));
        enumMap.put((EnumMap) EnumC16204e.VERSION, (EnumC16204e) new C16090x("version", (byte) 1, new C16091y((byte) 8)));
        f50425d = Collections.unmodifiableMap(enumMap);
        C16090x.m24169a(C16198b.class, f50425d);
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$e */
    /* loaded from: classes3.dex */
    public enum EnumC16204e implements AbstractC16053ax {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");
        

        /* renamed from: d */
        private static final Map<String, EnumC16204e> f50441d = new HashMap();

        /* renamed from: e */
        private final short f50443e;

        /* renamed from: f */
        private final String f50444f;

        static {
            Iterator it2 = EnumSet.allOf(EnumC16204e.class).iterator();
            while (it2.hasNext()) {
                EnumC16204e eVar = (EnumC16204e) it2.next();
                f50441d.put(eVar.mo23534b(), eVar);
            }
        }

        /* renamed from: a */
        public static EnumC16204e m23646a(int i) {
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
        public static EnumC16204e m23644b(int i) {
            EnumC16204e a = m23646a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        /* renamed from: a */
        public static EnumC16204e m23645a(String str) {
            return f50441d.get(str);
        }

        EnumC16204e(short s, String str) {
            this.f50443e = s;
            this.f50444f = str;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: a */
        public short mo23537a() {
            return this.f50443e;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: b */
        public String mo23534b() {
            return this.f50444f;
        }
    }

    public C16198b() {
        this.f50437m = (byte) 0;
    }

    public C16198b(String str, long j, int i) {
        this();
        this.f50434a = str;
        this.f50435b = j;
        m23667b(true);
        this.f50436c = i;
        m23665c(true);
    }

    public C16198b(C16198b bVar) {
        this.f50437m = (byte) 0;
        this.f50437m = bVar.f50437m;
        if (bVar.m23664d()) {
            this.f50434a = bVar.f50434a;
        }
        this.f50435b = bVar.f50435b;
        this.f50436c = bVar.f50436c;
    }

    /* renamed from: a */
    public C16198b deepCopy() {
        return new C16198b(this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void clear() {
        this.f50434a = null;
        m23667b(false);
        this.f50435b = 0L;
        m23665c(false);
        this.f50436c = 0;
    }

    /* renamed from: b */
    public String m23669b() {
        return this.f50434a;
    }

    /* renamed from: a */
    public C16198b m23671a(String str) {
        this.f50434a = str;
        return this;
    }

    /* renamed from: c */
    public void m23666c() {
        this.f50434a = null;
    }

    /* renamed from: d */
    public boolean m23664d() {
        return this.f50434a != null;
    }

    /* renamed from: a */
    public void m23670a(boolean z) {
        if (!z) {
            this.f50434a = null;
        }
    }

    /* renamed from: e */
    public long m23663e() {
        return this.f50435b;
    }

    /* renamed from: a */
    public C16198b m23674a(long j) {
        this.f50435b = j;
        m23667b(true);
        return this;
    }

    /* renamed from: f */
    public void m23662f() {
        this.f50437m = C16042ap.m24397b(this.f50437m, 0);
    }

    /* renamed from: g */
    public boolean m23661g() {
        return C16042ap.m24409a(this.f50437m, 0);
    }

    /* renamed from: b */
    public void m23667b(boolean z) {
        this.f50437m = C16042ap.m24408a(this.f50437m, 0, z);
    }

    /* renamed from: h */
    public int m23660h() {
        return this.f50436c;
    }

    /* renamed from: a */
    public C16198b m23675a(int i) {
        this.f50436c = i;
        m23665c(true);
        return this;
    }

    /* renamed from: i */
    public void m23659i() {
        this.f50437m = C16042ap.m24397b(this.f50437m, 1);
    }

    /* renamed from: j */
    public boolean m23658j() {
        return C16042ap.m24409a(this.f50437m, 1);
    }

    /* renamed from: c */
    public void m23665c(boolean z) {
        this.f50437m = C16042ap.m24408a(this.f50437m, 1, z);
    }

    /* renamed from: b */
    public EnumC16204e fieldForId(int i) {
        return EnumC16204e.m23646a(i);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void read(AbstractC16062g gVar) throws C16079r {
        f50431j.get(gVar.mo24335D()).mo23539a().mo23543a(gVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void write(AbstractC16062g gVar) throws C16079r {
        f50431j.get(gVar.mo24335D()).mo23539a().mo23541b(gVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        String str = this.f50434a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f50435b);
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f50436c);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: k */
    public void m23657k() throws C16079r {
        if (this.f50434a == null) {
            throw new C16038al("Required field 'identity' was not present! Struct: " + toString());
        }
    }

    /* renamed from: a */
    private void m23672a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C16026ae(new C16081t(objectOutputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m23673a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f50437m = (byte) 0;
            read(new C16026ae(new C16081t(objectInputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$b */
    /* loaded from: classes3.dex */
    private static class C16201b implements AbstractC16077p {
        private C16201b() {
        }

        /* renamed from: b */
        public C16200a mo23539a() {
            return new C16200a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$a */
    /* loaded from: classes3.dex */
    public static class C16200a extends AbstractC16078q<C16198b> {
        private C16200a() {
        }

        /* renamed from: a */
        public void mo23543a(AbstractC16062g gVar, C16198b bVar) throws C16079r {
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
                        } else if (l.f49915b == 8) {
                            bVar.f50436c = gVar.mo24298w();
                            bVar.m23665c(true);
                        } else {
                            C16070i.m24216a(gVar, l.f49915b);
                        }
                    } else if (l.f49915b == 10) {
                        bVar.f50435b = gVar.mo24297x();
                        bVar.m23667b(true);
                    } else {
                        C16070i.m24216a(gVar, l.f49915b);
                    }
                } else if (l.f49915b == 11) {
                    bVar.f50434a = gVar.mo24295z();
                    bVar.m23670a(true);
                } else {
                    C16070i.m24216a(gVar, l.f49915b);
                }
                gVar.mo24308m();
            }
            gVar.mo24310k();
            if (!bVar.m23661g()) {
                throw new C16038al("Required field 'ts' was not found in serialized data! Struct: " + toString());
            } else if (bVar.m23658j()) {
                bVar.m23657k();
            } else {
                throw new C16038al("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
        }

        /* renamed from: b */
        public void mo23541b(AbstractC16062g gVar, C16198b bVar) throws C16079r {
            bVar.m23657k();
            gVar.mo24324a(C16198b.f50427f);
            if (bVar.f50434a != null) {
                gVar.mo24329a(C16198b.f50428g);
                gVar.mo24323a(bVar.f50434a);
                gVar.mo24318c();
            }
            gVar.mo24329a(C16198b.f50429h);
            gVar.mo24330a(bVar.f50435b);
            gVar.mo24318c();
            gVar.mo24329a(C16198b.f50430i);
            gVar.mo24331a(bVar.f50436c);
            gVar.mo24318c();
            gVar.mo24317d();
            gVar.mo24319b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.b$d */
    /* loaded from: classes3.dex */
    private static class C16203d implements AbstractC16077p {
        private C16203d() {
        }

        /* renamed from: b */
        public C16202c mo23539a() {
            return new C16202c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$c */
    /* loaded from: classes3.dex */
    public static class C16202c extends AbstractC16080s<C16198b> {
        private C16202c() {
        }

        /* renamed from: a */
        public void mo23541b(AbstractC16062g gVar, C16198b bVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            aqVar.mo24323a(bVar.f50434a);
            aqVar.mo24330a(bVar.f50435b);
            aqVar.mo24331a(bVar.f50436c);
        }

        /* renamed from: b */
        public void mo23543a(AbstractC16062g gVar, C16198b bVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            bVar.f50434a = aqVar.mo24295z();
            bVar.m23670a(true);
            bVar.f50435b = aqVar.mo24297x();
            bVar.m23667b(true);
            bVar.f50436c = aqVar.mo24298w();
            bVar.m23665c(true);
        }
    }
}
