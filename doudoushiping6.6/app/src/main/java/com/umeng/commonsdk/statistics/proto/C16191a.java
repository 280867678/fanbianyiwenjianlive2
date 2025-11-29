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

/* renamed from: com.umeng.commonsdk.statistics.proto.a */
/* loaded from: classes3.dex */
public class C16191a implements AbstractC16073l<C16191a, EnumC16197e>, Serializable, Cloneable {

    /* renamed from: e */
    public static final Map<EnumC16197e, C16090x> f50402e;

    /* renamed from: f */
    private static final long f50403f = 9132678615281394583L;

    /* renamed from: g */
    private static final C16074m f50404g = new C16074m("IdJournal");

    /* renamed from: h */
    private static final C16056b f50405h = new C16056b("domain", (byte) 11, 1);

    /* renamed from: i */
    private static final C16056b f50406i = new C16056b("old_id", (byte) 11, 2);

    /* renamed from: j */
    private static final C16056b f50407j = new C16056b("new_id", (byte) 11, 3);

    /* renamed from: k */
    private static final C16056b f50408k = new C16056b("ts", (byte) 10, 4);

    /* renamed from: l */
    private static final Map<Class<? extends AbstractC16076o>, AbstractC16077p> f50409l = new HashMap();

    /* renamed from: m */
    private static final int f50410m = 0;

    /* renamed from: a */
    public String f50411a;

    /* renamed from: b */
    public String f50412b;

    /* renamed from: c */
    public String f50413c;

    /* renamed from: d */
    public long f50414d;

    /* renamed from: n */
    private byte f50415n;

    /* renamed from: o */
    private EnumC16197e[] f50416o;

    static {
        f50409l.put(AbstractC16078q.class, new C16194b());
        f50409l.put(AbstractC16080s.class, new C16196d());
        EnumMap enumMap = new EnumMap(EnumC16197e.class);
        enumMap.put((EnumMap) EnumC16197e.DOMAIN, (EnumC16197e) new C16090x("domain", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16197e.OLD_ID, (EnumC16197e) new C16090x("old_id", (byte) 2, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16197e.NEW_ID, (EnumC16197e) new C16090x("new_id", (byte) 1, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16197e.TS, (EnumC16197e) new C16090x("ts", (byte) 1, new C16091y((byte) 10)));
        f50402e = Collections.unmodifiableMap(enumMap);
        C16090x.m24169a(C16191a.class, f50402e);
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$e */
    /* loaded from: classes3.dex */
    public enum EnumC16197e implements AbstractC16053ax {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");
        

        /* renamed from: e */
        private static final Map<String, EnumC16197e> f50421e = new HashMap();

        /* renamed from: f */
        private final short f50423f;

        /* renamed from: g */
        private final String f50424g;

        static {
            Iterator it2 = EnumSet.allOf(EnumC16197e.class).iterator();
            while (it2.hasNext()) {
                EnumC16197e eVar = (EnumC16197e) it2.next();
                f50421e.put(eVar.mo23534b(), eVar);
            }
        }

        /* renamed from: a */
        public static EnumC16197e m23679a(int i) {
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
        public static EnumC16197e m23677b(int i) {
            EnumC16197e a = m23679a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        /* renamed from: a */
        public static EnumC16197e m23678a(String str) {
            return f50421e.get(str);
        }

        EnumC16197e(short s, String str) {
            this.f50423f = s;
            this.f50424g = str;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: a */
        public short mo23537a() {
            return this.f50423f;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: b */
        public String mo23534b() {
            return this.f50424g;
        }
    }

    public C16191a() {
        this.f50415n = (byte) 0;
        this.f50416o = new EnumC16197e[]{EnumC16197e.OLD_ID};
    }

    public C16191a(String str, String str2, long j) {
        this();
        this.f50411a = str;
        this.f50413c = str2;
        this.f50414d = j;
        m23701d(true);
    }

    public C16191a(C16191a aVar) {
        this.f50415n = (byte) 0;
        this.f50416o = new EnumC16197e[]{EnumC16197e.OLD_ID};
        this.f50415n = aVar.f50415n;
        if (aVar.m23702d()) {
            this.f50411a = aVar.f50411a;
        }
        if (aVar.m23698g()) {
            this.f50412b = aVar.f50412b;
        }
        if (aVar.m23695j()) {
            this.f50413c = aVar.f50413c;
        }
        this.f50414d = aVar.f50414d;
    }

    /* renamed from: a */
    public C16191a deepCopy() {
        return new C16191a(this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void clear() {
        this.f50411a = null;
        this.f50412b = null;
        this.f50413c = null;
        m23701d(false);
        this.f50414d = 0L;
    }

    /* renamed from: b */
    public String m23708b() {
        return this.f50411a;
    }

    /* renamed from: a */
    public C16191a m23710a(String str) {
        this.f50411a = str;
        return this;
    }

    /* renamed from: c */
    public void m23705c() {
        this.f50411a = null;
    }

    /* renamed from: d */
    public boolean m23702d() {
        return this.f50411a != null;
    }

    /* renamed from: a */
    public void m23709a(boolean z) {
        if (!z) {
            this.f50411a = null;
        }
    }

    /* renamed from: e */
    public String m23700e() {
        return this.f50412b;
    }

    /* renamed from: b */
    public C16191a m23707b(String str) {
        this.f50412b = str;
        return this;
    }

    /* renamed from: f */
    public void m23699f() {
        this.f50412b = null;
    }

    /* renamed from: g */
    public boolean m23698g() {
        return this.f50412b != null;
    }

    /* renamed from: b */
    public void m23706b(boolean z) {
        if (!z) {
            this.f50412b = null;
        }
    }

    /* renamed from: h */
    public String m23697h() {
        return this.f50413c;
    }

    /* renamed from: c */
    public C16191a m23704c(String str) {
        this.f50413c = str;
        return this;
    }

    /* renamed from: i */
    public void m23696i() {
        this.f50413c = null;
    }

    /* renamed from: j */
    public boolean m23695j() {
        return this.f50413c != null;
    }

    /* renamed from: c */
    public void m23703c(boolean z) {
        if (!z) {
            this.f50413c = null;
        }
    }

    /* renamed from: k */
    public long m23694k() {
        return this.f50414d;
    }

    /* renamed from: a */
    public C16191a m23713a(long j) {
        this.f50414d = j;
        m23701d(true);
        return this;
    }

    /* renamed from: l */
    public void m23693l() {
        this.f50415n = C16042ap.m24397b(this.f50415n, 0);
    }

    /* renamed from: m */
    public boolean m23692m() {
        return C16042ap.m24409a(this.f50415n, 0);
    }

    /* renamed from: d */
    public void m23701d(boolean z) {
        this.f50415n = C16042ap.m24408a(this.f50415n, 0, z);
    }

    /* renamed from: a */
    public EnumC16197e fieldForId(int i) {
        return EnumC16197e.m23679a(i);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void read(AbstractC16062g gVar) throws C16079r {
        f50409l.get(gVar.mo24335D()).mo23539a().mo23543a(gVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void write(AbstractC16062g gVar) throws C16079r {
        f50409l.get(gVar.mo24335D()).mo23539a().mo23541b(gVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(");
        sb.append("domain:");
        String str = this.f50411a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        if (m23698g()) {
            sb.append(", ");
            sb.append("old_id:");
            String str2 = this.f50412b;
            if (str2 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str2);
            }
        }
        sb.append(", ");
        sb.append("new_id:");
        String str3 = this.f50413c;
        if (str3 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f50414d);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: n */
    public void m23691n() throws C16079r {
        if (this.f50411a == null) {
            throw new C16038al("Required field 'domain' was not present! Struct: " + toString());
        } else if (this.f50413c == null) {
            throw new C16038al("Required field 'new_id' was not present! Struct: " + toString());
        }
    }

    /* renamed from: a */
    private void m23711a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C16026ae(new C16081t(objectOutputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m23712a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f50415n = (byte) 0;
            read(new C16026ae(new C16081t(objectInputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$b */
    /* loaded from: classes3.dex */
    private static class C16194b implements AbstractC16077p {
        private C16194b() {
        }

        /* renamed from: b */
        public C16193a mo23539a() {
            return new C16193a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$a */
    /* loaded from: classes3.dex */
    public static class C16193a extends AbstractC16078q<C16191a> {
        private C16193a() {
        }

        /* renamed from: a */
        public void mo23543a(AbstractC16062g gVar, C16191a aVar) throws C16079r {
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
                            if (s != 4) {
                                C16070i.m24216a(gVar, l.f49915b);
                            } else if (l.f49915b == 10) {
                                aVar.f50414d = gVar.mo24297x();
                                aVar.m23701d(true);
                            } else {
                                C16070i.m24216a(gVar, l.f49915b);
                            }
                        } else if (l.f49915b == 11) {
                            aVar.f50413c = gVar.mo24295z();
                            aVar.m23703c(true);
                        } else {
                            C16070i.m24216a(gVar, l.f49915b);
                        }
                    } else if (l.f49915b == 11) {
                        aVar.f50412b = gVar.mo24295z();
                        aVar.m23706b(true);
                    } else {
                        C16070i.m24216a(gVar, l.f49915b);
                    }
                } else if (l.f49915b == 11) {
                    aVar.f50411a = gVar.mo24295z();
                    aVar.m23709a(true);
                } else {
                    C16070i.m24216a(gVar, l.f49915b);
                }
                gVar.mo24308m();
            }
            gVar.mo24310k();
            if (aVar.m23692m()) {
                aVar.m23691n();
                return;
            }
            throw new C16038al("Required field 'ts' was not found in serialized data! Struct: " + toString());
        }

        /* renamed from: b */
        public void mo23541b(AbstractC16062g gVar, C16191a aVar) throws C16079r {
            aVar.m23691n();
            gVar.mo24324a(C16191a.f50404g);
            if (aVar.f50411a != null) {
                gVar.mo24329a(C16191a.f50405h);
                gVar.mo24323a(aVar.f50411a);
                gVar.mo24318c();
            }
            if (aVar.f50412b != null && aVar.m23698g()) {
                gVar.mo24329a(C16191a.f50406i);
                gVar.mo24323a(aVar.f50412b);
                gVar.mo24318c();
            }
            if (aVar.f50413c != null) {
                gVar.mo24329a(C16191a.f50407j);
                gVar.mo24323a(aVar.f50413c);
                gVar.mo24318c();
            }
            gVar.mo24329a(C16191a.f50408k);
            gVar.mo24330a(aVar.f50414d);
            gVar.mo24318c();
            gVar.mo24317d();
            gVar.mo24319b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.a$d */
    /* loaded from: classes3.dex */
    private static class C16196d implements AbstractC16077p {
        private C16196d() {
        }

        /* renamed from: b */
        public C16195c mo23539a() {
            return new C16195c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.a$c */
    /* loaded from: classes3.dex */
    public static class C16195c extends AbstractC16080s<C16191a> {
        private C16195c() {
        }

        /* renamed from: a */
        public void mo23541b(AbstractC16062g gVar, C16191a aVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            aqVar.mo24323a(aVar.f50411a);
            aqVar.mo24323a(aVar.f50413c);
            aqVar.mo24330a(aVar.f50414d);
            BitSet bitSet = new BitSet();
            if (aVar.m23698g()) {
                bitSet.set(0);
            }
            aqVar.m24393a(bitSet, 1);
            if (aVar.m23698g()) {
                aqVar.mo24323a(aVar.f50412b);
            }
        }

        /* renamed from: b */
        public void mo23543a(AbstractC16062g gVar, C16191a aVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            aVar.f50411a = aqVar.mo24295z();
            aVar.m23709a(true);
            aVar.f50413c = aqVar.mo24295z();
            aVar.m23703c(true);
            aVar.f50414d = aqVar.mo24297x();
            aVar.m23701d(true);
            if (aqVar.m24391b(1).get(0)) {
                aVar.f50412b = aqVar.mo24295z();
                aVar.m23706b(true);
            }
        }
    }
}
