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
import com.umeng.commonsdk.proguard.C16043aq;
import com.umeng.commonsdk.proguard.C16056b;
import com.umeng.commonsdk.proguard.C16058c;
import com.umeng.commonsdk.proguard.C16059d;
import com.umeng.commonsdk.proguard.C16070i;
import com.umeng.commonsdk.proguard.C16074m;
import com.umeng.commonsdk.proguard.C16075n;
import com.umeng.commonsdk.proguard.C16079r;
import com.umeng.commonsdk.proguard.C16081t;
import com.umeng.commonsdk.proguard.C16090x;
import com.umeng.commonsdk.proguard.C16091y;
import com.umeng.commonsdk.proguard.C16092z;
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

/* renamed from: com.umeng.commonsdk.statistics.proto.c */
/* loaded from: classes3.dex */
public class C16205c implements AbstractC16073l<C16205c, EnumC16211e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC16211e, C16090x> f50445d;

    /* renamed from: e */
    private static final long f50446e = -5764118265293965743L;

    /* renamed from: f */
    private static final C16074m f50447f = new C16074m("IdTracking");

    /* renamed from: g */
    private static final C16056b f50448g = new C16056b("snapshots", (byte) 13, 1);

    /* renamed from: h */
    private static final C16056b f50449h = new C16056b("journals", C16075n.f50006m, 2);

    /* renamed from: i */
    private static final C16056b f50450i = new C16056b("checksum", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC16076o>, AbstractC16077p> f50451j = new HashMap();

    /* renamed from: a */
    public Map<String, C16198b> f50452a;

    /* renamed from: b */
    public List<C16191a> f50453b;

    /* renamed from: c */
    public String f50454c;

    /* renamed from: k */
    private EnumC16211e[] f50455k;

    static {
        f50451j.put(AbstractC16078q.class, new C16208b());
        f50451j.put(AbstractC16080s.class, new C16210d());
        EnumMap enumMap = new EnumMap(EnumC16211e.class);
        enumMap.put((EnumMap) EnumC16211e.SNAPSHOTS, (EnumC16211e) new C16090x("snapshots", (byte) 1, new C16021aa((byte) 13, new C16091y((byte) 11), new C16023ac((byte) 12, C16198b.class))));
        enumMap.put((EnumMap) EnumC16211e.JOURNALS, (EnumC16211e) new C16090x("journals", (byte) 2, new C16092z(C16075n.f50006m, new C16023ac((byte) 12, C16191a.class))));
        enumMap.put((EnumMap) EnumC16211e.CHECKSUM, (EnumC16211e) new C16090x("checksum", (byte) 2, new C16091y((byte) 11)));
        f50445d = Collections.unmodifiableMap(enumMap);
        C16090x.m24169a(C16205c.class, f50445d);
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$e */
    /* loaded from: classes2.dex */
    public enum EnumC16211e implements AbstractC16053ax {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");
        

        /* renamed from: d */
        private static final Map<String, EnumC16211e> f50459d = new HashMap();

        /* renamed from: e */
        private final short f50461e;

        /* renamed from: f */
        private final String f50462f;

        static {
            Iterator it2 = EnumSet.allOf(EnumC16211e.class).iterator();
            while (it2.hasNext()) {
                EnumC16211e eVar = (EnumC16211e) it2.next();
                f50459d.put(eVar.mo23534b(), eVar);
            }
        }

        /* renamed from: a */
        public static EnumC16211e m23608a(int i) {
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
        public static EnumC16211e m23606b(int i) {
            EnumC16211e a = m23608a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        /* renamed from: a */
        public static EnumC16211e m23607a(String str) {
            return f50459d.get(str);
        }

        EnumC16211e(short s, String str) {
            this.f50461e = s;
            this.f50462f = str;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: a */
        public short mo23537a() {
            return this.f50461e;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: b */
        public String mo23534b() {
            return this.f50462f;
        }
    }

    public C16205c() {
        this.f50455k = new EnumC16211e[]{EnumC16211e.JOURNALS, EnumC16211e.CHECKSUM};
    }

    public C16205c(Map<String, C16198b> map) {
        this();
        this.f50452a = map;
    }

    public C16205c(C16205c cVar) {
        this.f50455k = new EnumC16211e[]{EnumC16211e.JOURNALS, EnumC16211e.CHECKSUM};
        if (cVar.m23628e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, C16198b> entry : cVar.f50452a.entrySet()) {
                hashMap.put(entry.getKey(), new C16198b(entry.getValue()));
            }
            this.f50452a = hashMap;
        }
        if (cVar.m23623j()) {
            ArrayList arrayList = new ArrayList();
            for (C16191a aVar : cVar.f50453b) {
                arrayList.add(new C16191a(aVar));
            }
            this.f50453b = arrayList;
        }
        if (cVar.m23620m()) {
            this.f50454c = cVar.f50454c;
        }
    }

    /* renamed from: a */
    public C16205c deepCopy() {
        return new C16205c(this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void clear() {
        this.f50452a = null;
        this.f50453b = null;
        this.f50454c = null;
    }

    /* renamed from: b */
    public int m23633b() {
        Map<String, C16198b> map = this.f50452a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: a */
    public void m23637a(String str, C16198b bVar) {
        if (this.f50452a == null) {
            this.f50452a = new HashMap();
        }
        this.f50452a.put(str, bVar);
    }

    /* renamed from: c */
    public Map<String, C16198b> m23631c() {
        return this.f50452a;
    }

    /* renamed from: a */
    public C16205c m23635a(Map<String, C16198b> map) {
        this.f50452a = map;
        return this;
    }

    /* renamed from: d */
    public void m23629d() {
        this.f50452a = null;
    }

    /* renamed from: e */
    public boolean m23628e() {
        return this.f50452a != null;
    }

    /* renamed from: a */
    public void m23634a(boolean z) {
        if (!z) {
            this.f50452a = null;
        }
    }

    /* renamed from: f */
    public int m23627f() {
        List<C16191a> list = this.f50453b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: g */
    public Iterator<C16191a> m23626g() {
        List<C16191a> list = this.f50453b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    /* renamed from: a */
    public void m23641a(C16191a aVar) {
        if (this.f50453b == null) {
            this.f50453b = new ArrayList();
        }
        this.f50453b.add(aVar);
    }

    /* renamed from: h */
    public List<C16191a> m23625h() {
        return this.f50453b;
    }

    /* renamed from: a */
    public C16205c m23636a(List<C16191a> list) {
        this.f50453b = list;
        return this;
    }

    /* renamed from: i */
    public void m23624i() {
        this.f50453b = null;
    }

    /* renamed from: j */
    public boolean m23623j() {
        return this.f50453b != null;
    }

    /* renamed from: b */
    public void m23632b(boolean z) {
        if (!z) {
            this.f50453b = null;
        }
    }

    /* renamed from: k */
    public String m23622k() {
        return this.f50454c;
    }

    /* renamed from: a */
    public C16205c m23638a(String str) {
        this.f50454c = str;
        return this;
    }

    /* renamed from: l */
    public void m23621l() {
        this.f50454c = null;
    }

    /* renamed from: m */
    public boolean m23620m() {
        return this.f50454c != null;
    }

    /* renamed from: c */
    public void m23630c(boolean z) {
        if (!z) {
            this.f50454c = null;
        }
    }

    /* renamed from: a */
    public EnumC16211e fieldForId(int i) {
        return EnumC16211e.m23608a(i);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void read(AbstractC16062g gVar) throws C16079r {
        f50451j.get(gVar.mo24335D()).mo23539a().mo23543a(gVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void write(AbstractC16062g gVar) throws C16079r {
        f50451j.get(gVar.mo24335D()).mo23539a().mo23541b(gVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(");
        sb.append("snapshots:");
        Map<String, C16198b> map = this.f50452a;
        if (map == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(map);
        }
        if (m23623j()) {
            sb.append(", ");
            sb.append("journals:");
            List<C16191a> list = this.f50453b;
            if (list == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(list);
            }
        }
        if (m23620m()) {
            sb.append(", ");
            sb.append("checksum:");
            String str = this.f50454c;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: n */
    public void m23619n() throws C16079r {
        if (this.f50452a == null) {
            throw new C16038al("Required field 'snapshots' was not present! Struct: " + toString());
        }
    }

    /* renamed from: a */
    private void m23639a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C16026ae(new C16081t(objectOutputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m23640a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            read(new C16026ae(new C16081t(objectInputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$b */
    /* loaded from: classes2.dex */
    private static class C16208b implements AbstractC16077p {
        private C16208b() {
        }

        /* renamed from: b */
        public C16207a mo23539a() {
            return new C16207a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$a */
    /* loaded from: classes3.dex */
    public static class C16207a extends AbstractC16078q<C16205c> {
        private C16207a() {
        }

        /* renamed from: a */
        public void mo23543a(AbstractC16062g gVar, C16205c cVar) throws C16079r {
            gVar.mo24311j();
            while (true) {
                C16056b l = gVar.mo24309l();
                if (l.f49915b == 0) {
                    gVar.mo24310k();
                    cVar.m23619n();
                    return;
                }
                short s = l.f49916c;
                int i = 0;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            C16070i.m24216a(gVar, l.f49915b);
                        } else if (l.f49915b == 11) {
                            cVar.f50454c = gVar.mo24295z();
                            cVar.m23630c(true);
                        } else {
                            C16070i.m24216a(gVar, l.f49915b);
                        }
                    } else if (l.f49915b == 15) {
                        C16058c p = gVar.mo24305p();
                        cVar.f50453b = new ArrayList(p.f49921b);
                        while (i < p.f49921b) {
                            C16191a aVar = new C16191a();
                            aVar.read(gVar);
                            cVar.f50453b.add(aVar);
                            i++;
                        }
                        gVar.mo24304q();
                        cVar.m23632b(true);
                    } else {
                        C16070i.m24216a(gVar, l.f49915b);
                    }
                } else if (l.f49915b == 13) {
                    C16059d n = gVar.mo24307n();
                    cVar.f50452a = new HashMap(n.f49924c * 2);
                    while (i < n.f49924c) {
                        String z = gVar.mo24295z();
                        C16198b bVar = new C16198b();
                        bVar.read(gVar);
                        cVar.f50452a.put(z, bVar);
                        i++;
                    }
                    gVar.mo24306o();
                    cVar.m23634a(true);
                } else {
                    C16070i.m24216a(gVar, l.f49915b);
                }
                gVar.mo24308m();
            }
        }

        /* renamed from: b */
        public void mo23541b(AbstractC16062g gVar, C16205c cVar) throws C16079r {
            cVar.m23619n();
            gVar.mo24324a(C16205c.f50447f);
            if (cVar.f50452a != null) {
                gVar.mo24329a(C16205c.f50448g);
                gVar.mo24327a(new C16059d((byte) 11, (byte) 12, cVar.f50452a.size()));
                for (Map.Entry<String, C16198b> entry : cVar.f50452a.entrySet()) {
                    gVar.mo24323a(entry.getKey());
                    entry.getValue().write(gVar);
                }
                gVar.mo24316e();
                gVar.mo24318c();
            }
            if (cVar.f50453b != null && cVar.m23623j()) {
                gVar.mo24329a(C16205c.f50449h);
                gVar.mo24328a(new C16058c((byte) 12, cVar.f50453b.size()));
                for (C16191a aVar : cVar.f50453b) {
                    aVar.write(gVar);
                }
                gVar.mo24315f();
                gVar.mo24318c();
            }
            if (cVar.f50454c != null && cVar.m23620m()) {
                gVar.mo24329a(C16205c.f50450i);
                gVar.mo24323a(cVar.f50454c);
                gVar.mo24318c();
            }
            gVar.mo24317d();
            gVar.mo24319b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.c$d */
    /* loaded from: classes2.dex */
    private static class C16210d implements AbstractC16077p {
        private C16210d() {
        }

        /* renamed from: b */
        public C16209c mo23539a() {
            return new C16209c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$c */
    /* loaded from: classes2.dex */
    public static class C16209c extends AbstractC16080s<C16205c> {
        private C16209c() {
        }

        /* renamed from: a */
        public void mo23541b(AbstractC16062g gVar, C16205c cVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            aqVar.mo24331a(cVar.f50452a.size());
            for (Map.Entry<String, C16198b> entry : cVar.f50452a.entrySet()) {
                aqVar.mo24323a(entry.getKey());
                entry.getValue().write(aqVar);
            }
            BitSet bitSet = new BitSet();
            if (cVar.m23623j()) {
                bitSet.set(0);
            }
            if (cVar.m23620m()) {
                bitSet.set(1);
            }
            aqVar.m24393a(bitSet, 2);
            if (cVar.m23623j()) {
                aqVar.mo24331a(cVar.f50453b.size());
                for (C16191a aVar : cVar.f50453b) {
                    aVar.write(aqVar);
                }
            }
            if (cVar.m23620m()) {
                aqVar.mo24323a(cVar.f50454c);
            }
        }

        /* renamed from: b */
        public void mo23543a(AbstractC16062g gVar, C16205c cVar) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            C16059d dVar = new C16059d((byte) 11, (byte) 12, aqVar.mo24298w());
            cVar.f50452a = new HashMap(dVar.f49924c * 2);
            for (int i = 0; i < dVar.f49924c; i++) {
                String z = aqVar.mo24295z();
                C16198b bVar = new C16198b();
                bVar.read(aqVar);
                cVar.f50452a.put(z, bVar);
            }
            cVar.m23634a(true);
            BitSet b = aqVar.m24391b(2);
            if (b.get(0)) {
                C16058c cVar2 = new C16058c((byte) 12, aqVar.mo24298w());
                cVar.f50453b = new ArrayList(cVar2.f49921b);
                for (int i2 = 0; i2 < cVar2.f49921b; i2++) {
                    C16191a aVar = new C16191a();
                    aVar.read(aqVar);
                    cVar.f50453b.add(aVar);
                }
                cVar.m23632b(true);
            }
            if (b.get(1)) {
                cVar.f50454c = aqVar.mo24295z();
                cVar.m23630c(true);
            }
        }
    }
}
