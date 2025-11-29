package com.umeng.commonsdk.statistics.proto;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.AbstractC16053ax;
import com.umeng.commonsdk.proguard.AbstractC16062g;
import com.umeng.commonsdk.proguard.AbstractC16073l;
import com.umeng.commonsdk.proguard.AbstractC16076o;
import com.umeng.commonsdk.proguard.AbstractC16077p;
import com.umeng.commonsdk.proguard.AbstractC16078q;
import com.umeng.commonsdk.proguard.AbstractC16080s;
import com.umeng.commonsdk.proguard.C16021aa;
import com.umeng.commonsdk.proguard.C16023ac;
import com.umeng.commonsdk.proguard.C16026ae;
import com.umeng.commonsdk.proguard.C16038al;
import com.umeng.commonsdk.proguard.C16042ap;
import com.umeng.commonsdk.proguard.C16043aq;
import com.umeng.commonsdk.proguard.C16056b;
import com.umeng.commonsdk.proguard.C16059d;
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

/* renamed from: com.umeng.commonsdk.statistics.proto.d */
/* loaded from: classes3.dex */
public class C16212d implements AbstractC16073l<C16212d, EnumC16218e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC16218e, C16090x> f50463d;

    /* renamed from: e */
    private static final long f50464e = 2846460275012375038L;

    /* renamed from: f */
    private static final C16074m f50465f = new C16074m("Imprint");

    /* renamed from: g */
    private static final C16056b f50466g = new C16056b("property", (byte) 13, 1);

    /* renamed from: h */
    private static final C16056b f50467h = new C16056b("version", (byte) 8, 2);

    /* renamed from: i */
    private static final C16056b f50468i = new C16056b("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC16076o>, AbstractC16077p> f50469j = new HashMap();

    /* renamed from: k */
    private static final int f50470k = 0;

    /* renamed from: a */
    public Map<String, C16219e> f50471a;

    /* renamed from: b */
    public int f50472b;

    /* renamed from: c */
    public String f50473c;

    /* renamed from: l */
    private byte f50474l;

    static {
        f50469j.put(AbstractC16078q.class, new C16215b());
        f50469j.put(AbstractC16080s.class, new C16217d());
        EnumMap enumMap = new EnumMap(EnumC16218e.class);
        enumMap.put((EnumMap) EnumC16218e.PROPERTY, (EnumC16218e) new C16090x("property", (byte) 1, new C16021aa((byte) 13, new C16091y((byte) 11), new C16023ac((byte) 12, C16219e.class))));
        enumMap.put((EnumMap) EnumC16218e.VERSION, (EnumC16218e) new C16090x("version", (byte) 1, new C16091y((byte) 8)));
        enumMap.put((EnumMap) EnumC16218e.CHECKSUM, (EnumC16218e) new C16090x("checksum", (byte) 1, new C16091y((byte) 11)));
        f50463d = Collections.unmodifiableMap(enumMap);
        C16090x.m24169a(C16212d.class, f50463d);
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$e */
    /* loaded from: classes3.dex */
    public enum EnumC16218e implements AbstractC16053ax {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        private static final Map<String, EnumC16218e> f50478d = new HashMap();

        /* renamed from: e */
        private final short f50480e;

        /* renamed from: f */
        private final String f50481f;

        static {
            Iterator it2 = EnumSet.allOf(EnumC16218e.class).iterator();
            while (it2.hasNext()) {
                EnumC16218e eVar = (EnumC16218e) it2.next();
                f50478d.put(eVar.mo23534b(), eVar);
            }
        }

        /* renamed from: a */
        public static EnumC16218e m23573a(int i) {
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
        public static EnumC16218e m23571b(int i) {
            EnumC16218e a = m23573a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        /* renamed from: a */
        public static EnumC16218e m23572a(String str) {
            return f50478d.get(str);
        }

        EnumC16218e(short s, String str) {
            this.f50480e = s;
            this.f50481f = str;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: a */
        public short mo23537a() {
            return this.f50480e;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: b */
        public String mo23534b() {
            return this.f50481f;
        }
    }

    public C16212d() {
        this.f50474l = (byte) 0;
    }

    public C16212d(Map<String, C16219e> map, int i, String str) {
        this();
        this.f50471a = map;
        this.f50472b = i;
        m23595b(true);
        this.f50473c = str;
    }

    public C16212d(C16212d dVar) {
        this.f50474l = (byte) 0;
        this.f50474l = dVar.f50474l;
        if (dVar.m23591e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, C16219e> entry : dVar.f50471a.entrySet()) {
                hashMap.put(entry.getKey(), new C16219e(entry.getValue()));
            }
            this.f50471a = hashMap;
        }
        this.f50472b = dVar.f50472b;
        if (dVar.m23585k()) {
            this.f50473c = dVar.f50473c;
        }
    }

    /* renamed from: a */
    public C16212d deepCopy() {
        return new C16212d(this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void clear() {
        this.f50471a = null;
        m23595b(false);
        this.f50472b = 0;
        this.f50473c = null;
    }

    /* renamed from: b */
    public int m23597b() {
        Map<String, C16219e> map = this.f50471a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: a */
    public void m23600a(String str, C16219e eVar) {
        if (this.f50471a == null) {
            this.f50471a = new HashMap();
        }
        this.f50471a.put(str, eVar);
    }

    /* renamed from: c */
    public Map<String, C16219e> m23594c() {
        return this.f50471a;
    }

    /* renamed from: a */
    public C16212d m23599a(Map<String, C16219e> map) {
        this.f50471a = map;
        return this;
    }

    /* renamed from: d */
    public void m23592d() {
        this.f50471a = null;
    }

    /* renamed from: e */
    public boolean m23591e() {
        return this.f50471a != null;
    }

    /* renamed from: a */
    public void m23598a(boolean z) {
        if (!z) {
            this.f50471a = null;
        }
    }

    /* renamed from: f */
    public int m23590f() {
        return this.f50472b;
    }

    /* renamed from: a */
    public C16212d m23604a(int i) {
        this.f50472b = i;
        m23595b(true);
        return this;
    }

    /* renamed from: g */
    public void m23589g() {
        this.f50474l = C16042ap.m24397b(this.f50474l, 0);
    }

    /* renamed from: h */
    public boolean m23588h() {
        return C16042ap.m24409a(this.f50474l, 0);
    }

    /* renamed from: b */
    public void m23595b(boolean z) {
        this.f50474l = C16042ap.m24408a(this.f50474l, 0, z);
    }

    /* renamed from: i */
    public String m23587i() {
        return this.f50473c;
    }

    /* renamed from: a */
    public C16212d m23601a(String str) {
        this.f50473c = str;
        return this;
    }

    /* renamed from: j */
    public void m23586j() {
        this.f50473c = null;
    }

    /* renamed from: k */
    public boolean m23585k() {
        return this.f50473c != null;
    }

    /* renamed from: c */
    public void m23593c(boolean z) {
        if (!z) {
            this.f50473c = null;
        }
    }

    /* renamed from: b */
    public EnumC16218e fieldForId(int i) {
        return EnumC16218e.m23573a(i);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void read(AbstractC16062g gVar) throws C16079r {
        f50469j.get(gVar.mo24335D()).mo23539a().mo23543a(gVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void write(AbstractC16062g gVar) throws C16079r {
        f50469j.get(gVar.mo24335D()).mo23539a().mo23541b(gVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Imprint(");
        sb.append("property:");
        Map<String, C16219e> map = this.f50471a;
        if (map == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(map);
        }
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f50472b);
        sb.append(", ");
        sb.append("checksum:");
        String str = this.f50473c;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: l */
    public void m23584l() throws C16079r {
        if (this.f50471a == null) {
            throw new C16038al("Required field 'property' was not present! Struct: " + toString());
        } else if (this.f50473c == null) {
            throw new C16038al("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    /* renamed from: a */
    private void m23602a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C16026ae(new C16081t(objectOutputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m23603a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f50474l = (byte) 0;
            read(new C16026ae(new C16081t(objectInputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$b */
    /* loaded from: classes3.dex */
    private static class C16215b implements AbstractC16077p {
        private C16215b() {
        }

        /* renamed from: b */
        public C16214a mo23539a() {
            return new C16214a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$a */
    /* loaded from: classes3.dex */
    public static class C16214a extends AbstractC16078q<C16212d> {
        private C16214a() {
        }

        /* renamed from: a */
        public void mo23543a(AbstractC16062g gVar, C16212d dVar) throws C16079r {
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
                            dVar.f50473c = gVar.mo24295z();
                            dVar.m23593c(true);
                        } else {
                            C16070i.m24216a(gVar, l.f49915b);
                        }
                    } else if (l.f49915b == 8) {
                        dVar.f50472b = gVar.mo24298w();
                        dVar.m23595b(true);
                    } else {
                        C16070i.m24216a(gVar, l.f49915b);
                    }
                } else if (l.f49915b == 13) {
                    C16059d n = gVar.mo24307n();
                    dVar.f50471a = new HashMap(n.f49924c * 2);
                    for (int i = 0; i < n.f49924c; i++) {
                        String z = gVar.mo24295z();
                        C16219e eVar = new C16219e();
                        eVar.read(gVar);
                        dVar.f50471a.put(z, eVar);
                    }
                    gVar.mo24306o();
                    dVar.m23598a(true);
                } else {
                    C16070i.m24216a(gVar, l.f49915b);
                }
                gVar.mo24308m();
            }
            gVar.mo24310k();
            if (dVar.m23588h()) {
                dVar.m23584l();
                return;
            }
            throw new C16038al("Required field 'version' was not found in serialized data! Struct: " + toString());
        }

        /* renamed from: b */
        public void mo23541b(AbstractC16062g gVar, C16212d dVar) throws C16079r {
            dVar.m23584l();
            gVar.mo24324a(C16212d.f50465f);
            if (dVar.f50471a != null) {
                gVar.mo24329a(C16212d.f50466g);
                gVar.mo24327a(new C16059d((byte) 11, (byte) 12, dVar.f50471a.size()));
                for (Map.Entry<String, C16219e> entry : dVar.f50471a.entrySet()) {
                    gVar.mo24323a(entry.getKey());
                    entry.getValue().write(gVar);
                }
                gVar.mo24316e();
                gVar.mo24318c();
            }
            gVar.mo24329a(C16212d.f50467h);
            gVar.mo24331a(dVar.f50472b);
            gVar.mo24318c();
            if (dVar.f50473c != null) {
                gVar.mo24329a(C16212d.f50468i);
                gVar.mo24323a(dVar.f50473c);
                gVar.mo24318c();
            }
            gVar.mo24317d();
            gVar.mo24319b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.d$d */
    /* loaded from: classes3.dex */
    private static class C16217d implements AbstractC16077p {
        private C16217d() {
        }

        /* renamed from: b */
        public C16216c mo23539a() {
            return new C16216c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$c */
    /* loaded from: classes3.dex */
    public static class C16216c extends AbstractC16080s<C16212d> {
        private C16216c() {
        }

        /* renamed from: a */
        public void mo23541b(AbstractC16062g gVar, C16212d dVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            aqVar.mo24331a(dVar.f50471a.size());
            for (Map.Entry<String, C16219e> entry : dVar.f50471a.entrySet()) {
                aqVar.mo24323a(entry.getKey());
                entry.getValue().write(aqVar);
            }
            aqVar.mo24331a(dVar.f50472b);
            aqVar.mo24323a(dVar.f50473c);
        }

        /* renamed from: b */
        public void mo23543a(AbstractC16062g gVar, C16212d dVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            C16059d dVar2 = new C16059d((byte) 11, (byte) 12, aqVar.mo24298w());
            dVar.f50471a = new HashMap(dVar2.f49924c * 2);
            for (int i = 0; i < dVar2.f49924c; i++) {
                String z = aqVar.mo24295z();
                C16219e eVar = new C16219e();
                eVar.read(aqVar);
                dVar.f50471a.put(z, eVar);
            }
            dVar.m23598a(true);
            dVar.f50472b = aqVar.mo24298w();
            dVar.m23595b(true);
            dVar.f50473c = aqVar.mo24295z();
            dVar.m23593c(true);
        }
    }
}
