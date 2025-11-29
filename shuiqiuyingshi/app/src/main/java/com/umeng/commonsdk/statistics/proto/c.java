package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.av;
import com.umeng.analytics.pro.bb;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bh;
import com.umeng.analytics.pro.bi;
import com.umeng.analytics.pro.bj;
import com.umeng.analytics.pro.bk;
import com.umeng.analytics.pro.bm;
import com.umeng.analytics.pro.bo;
import com.umeng.analytics.pro.bp;
import com.umeng.analytics.pro.bq;
import com.umeng.analytics.pro.br;
import com.umeng.analytics.pro.bu;
import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.bx;
import com.umeng.analytics.pro.bz;
import com.umeng.analytics.pro.ca;
import com.umeng.analytics.pro.cc;
import com.umeng.analytics.pro.cd;
import com.umeng.analytics.pro.ce;
import com.umeng.analytics.pro.cf;
import com.umeng.analytics.pro.cg;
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

/* compiled from: IdTracking.java */
/* loaded from: classes6.dex */
public class c implements av<c, e>, Serializable, Cloneable {
    public static final Map<e, bh> d;
    private static final long e = -5764118265293965743L;
    private static final bz f = new bz("IdTracking");
    private static final bp g = new bp("snapshots", (byte) 13, 1);
    private static final bp h = new bp("journals", (byte) 15, 2);
    private static final bp i = new bp("checksum", (byte) 11, 3);
    private static final Map<Class<? extends cc>, cd> j;

    /* renamed from: a */
    public Map<String, com.umeng.commonsdk.statistics.proto.b> f5270a;

    /* renamed from: b */
    public List<com.umeng.commonsdk.statistics.proto.a> f5271b;
    public String c;
    private e[] k;

    static {
        HashMap hashMap = new HashMap();
        j = hashMap;
        hashMap.put(ce.class, new b());
        hashMap.put(cf.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.SNAPSHOTS, (e) new bh("snapshots", (byte) 1, new bk((byte) 13, new bi((byte) 11), new bm((byte) 12, com.umeng.commonsdk.statistics.proto.b.class))));
        enumMap.put((EnumMap) e.JOURNALS, (e) new bh("journals", (byte) 2, new bj((byte) 15, new bm((byte) 12, com.umeng.commonsdk.statistics.proto.a.class))));
        enumMap.put((EnumMap) e.CHECKSUM, (e) new bh("checksum", (byte) 2, new bi((byte) 11)));
        Map<e, bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = unmodifiableMap;
        bh.a(c.class, unmodifiableMap);
    }

    /* compiled from: IdTracking.java */
    /* loaded from: classes6.dex */
    public enum e implements bc {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");
        
        private static final Map<String, e> d = new HashMap();
        private final short e;
        private final String f;

        static {
            Iterator it = EnumSet.allOf(e.class).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                d.put(eVar.b(), eVar);
            }
        }

        public static e a(int i) {
            if (i != 1) {
                if (i == 2) {
                    return JOURNALS;
                }
                if (i == 3) {
                    return CHECKSUM;
                }
                return null;
            }
            return SNAPSHOTS;
        }

        public static e b(int i) {
            e a2 = a(i);
            if (a2 != null) {
                return a2;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        public static e a(String str) {
            return d.get(str);
        }

        e(short s, String str) {
            this.e = s;
            this.f = str;
        }

        @Override // com.umeng.analytics.pro.bc
        public short a() {
            return this.e;
        }

        @Override // com.umeng.analytics.pro.bc
        public String b() {
            return this.f;
        }
    }

    public c() {
        this.k = new e[]{e.JOURNALS, e.CHECKSUM};
    }

    public c(Map<String, com.umeng.commonsdk.statistics.proto.b> map) {
        this();
        this.f5270a = map;
    }

    public c(c cVar) {
        this.k = new e[]{e.JOURNALS, e.CHECKSUM};
        if (cVar.e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f5270a.entrySet()) {
                hashMap.put(entry.getKey(), new com.umeng.commonsdk.statistics.proto.b(entry.getValue()));
            }
            this.f5270a = hashMap;
        }
        if (cVar.j()) {
            ArrayList arrayList = new ArrayList();
            for (com.umeng.commonsdk.statistics.proto.a aVar : cVar.f5271b) {
                arrayList.add(new com.umeng.commonsdk.statistics.proto.a(aVar));
            }
            this.f5271b = arrayList;
        }
        if (cVar.m()) {
            this.c = cVar.c;
        }
    }

    @Override // com.umeng.analytics.pro.av
    /* renamed from: a */
    public c deepCopy() {
        return new c(this);
    }

    @Override // com.umeng.analytics.pro.av
    public void clear() {
        this.f5270a = null;
        this.f5271b = null;
        this.c = null;
    }

    public int b() {
        Map<String, com.umeng.commonsdk.statistics.proto.b> map = this.f5270a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public void a(String str, com.umeng.commonsdk.statistics.proto.b bVar) {
        if (this.f5270a == null) {
            this.f5270a = new HashMap();
        }
        this.f5270a.put(str, bVar);
    }

    public Map<String, com.umeng.commonsdk.statistics.proto.b> c() {
        return this.f5270a;
    }

    public c a(Map<String, com.umeng.commonsdk.statistics.proto.b> map) {
        this.f5270a = map;
        return this;
    }

    public void d() {
        this.f5270a = null;
    }

    public boolean e() {
        return this.f5270a != null;
    }

    public void a(boolean z) {
        if (!z) {
            this.f5270a = null;
        }
    }

    public int f() {
        List<com.umeng.commonsdk.statistics.proto.a> list = this.f5271b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Iterator<com.umeng.commonsdk.statistics.proto.a> g() {
        List<com.umeng.commonsdk.statistics.proto.a> list = this.f5271b;
        if (list == null) {
            return null;
        }
        return list.iterator();
    }

    public void a(com.umeng.commonsdk.statistics.proto.a aVar) {
        if (this.f5271b == null) {
            this.f5271b = new ArrayList();
        }
        this.f5271b.add(aVar);
    }

    public List<com.umeng.commonsdk.statistics.proto.a> h() {
        return this.f5271b;
    }

    public c a(List<com.umeng.commonsdk.statistics.proto.a> list) {
        this.f5271b = list;
        return this;
    }

    public void i() {
        this.f5271b = null;
    }

    public boolean j() {
        return this.f5271b != null;
    }

    public void b(boolean z) {
        if (!z) {
            this.f5271b = null;
        }
    }

    public String k() {
        return this.c;
    }

    public c a(String str) {
        this.c = str;
        return this;
    }

    public void l() {
        this.c = null;
    }

    public boolean m() {
        return this.c != null;
    }

    public void c(boolean z) {
        if (!z) {
            this.c = null;
        }
    }

    @Override // com.umeng.analytics.pro.av
    /* renamed from: a */
    public e fieldForId(int i2) {
        return e.a(i2);
    }

    @Override // com.umeng.analytics.pro.av
    public void read(bu buVar) throws bb {
        j.get(buVar.D()).b().b(buVar, this);
    }

    @Override // com.umeng.analytics.pro.av
    public void write(bu buVar) throws bb {
        j.get(buVar.D()).b().a(buVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(");
        sb.append("snapshots:");
        Map<String, com.umeng.commonsdk.statistics.proto.b> map = this.f5270a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        if (j()) {
            sb.append(", ");
            sb.append("journals:");
            List<com.umeng.commonsdk.statistics.proto.a> list = this.f5271b;
            if (list == null) {
                sb.append("null");
            } else {
                sb.append(list);
            }
        }
        if (m()) {
            sb.append(", ");
            sb.append("checksum:");
            String str = this.c;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void n() throws bb {
        if (this.f5270a != null) {
            return;
        }
        throw new bv("Required field 'snapshots' was not present! Struct: " + toString());
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new bo(new cg(objectOutputStream)));
        } catch (bb e2) {
            throw new IOException(e2.getMessage());
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            read(new bo(new cg(objectInputStream)));
        } catch (bb e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* compiled from: IdTracking.java */
    /* loaded from: classes6.dex */
    private static class b implements cd {
        private b() {
        }

        @Override // com.umeng.analytics.pro.cd
        /* renamed from: a */
        public a b() {
            return new a();
        }
    }

    /* compiled from: IdTracking.java */
    /* loaded from: classes6.dex */
    public static class a extends ce<c> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: a */
        public void b(bu buVar, c cVar) throws bb {
            buVar.j();
            while (true) {
                bp l = buVar.l();
                if (l.f5014b != 0) {
                    short s = l.c;
                    int i = 0;
                    if (s != 1) {
                        if (s != 2) {
                            if (s == 3) {
                                if (l.f5014b == 11) {
                                    cVar.c = buVar.z();
                                    cVar.c(true);
                                } else {
                                    bx.a(buVar, l.f5014b);
                                }
                            } else {
                                bx.a(buVar, l.f5014b);
                            }
                        } else if (l.f5014b == 15) {
                            bq p = buVar.p();
                            cVar.f5271b = new ArrayList(p.f5016b);
                            while (i < p.f5016b) {
                                com.umeng.commonsdk.statistics.proto.a aVar = new com.umeng.commonsdk.statistics.proto.a();
                                aVar.read(buVar);
                                cVar.f5271b.add(aVar);
                                i++;
                            }
                            buVar.q();
                            cVar.b(true);
                        } else {
                            bx.a(buVar, l.f5014b);
                        }
                    } else if (l.f5014b == 13) {
                        br n = buVar.n();
                        cVar.f5270a = new HashMap(n.c * 2);
                        while (i < n.c) {
                            String z = buVar.z();
                            com.umeng.commonsdk.statistics.proto.b bVar = new com.umeng.commonsdk.statistics.proto.b();
                            bVar.read(buVar);
                            cVar.f5270a.put(z, bVar);
                            i++;
                        }
                        buVar.o();
                        cVar.a(true);
                    } else {
                        bx.a(buVar, l.f5014b);
                    }
                    buVar.m();
                } else {
                    buVar.k();
                    cVar.n();
                    return;
                }
            }
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: b */
        public void a(bu buVar, c cVar) throws bb {
            cVar.n();
            buVar.a(c.f);
            if (cVar.f5270a != null) {
                buVar.a(c.g);
                buVar.a(new br((byte) 11, (byte) 12, cVar.f5270a.size()));
                for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f5270a.entrySet()) {
                    buVar.a(entry.getKey());
                    entry.getValue().write(buVar);
                }
                buVar.e();
                buVar.c();
            }
            if (cVar.f5271b != null && cVar.j()) {
                buVar.a(c.h);
                buVar.a(new bq((byte) 12, cVar.f5271b.size()));
                for (com.umeng.commonsdk.statistics.proto.a aVar : cVar.f5271b) {
                    aVar.write(buVar);
                }
                buVar.f();
                buVar.c();
            }
            if (cVar.c != null && cVar.m()) {
                buVar.a(c.i);
                buVar.a(cVar.c);
                buVar.c();
            }
            buVar.d();
            buVar.b();
        }
    }

    /* compiled from: IdTracking.java */
    /* loaded from: classes6.dex */
    private static class d implements cd {
        private d() {
        }

        @Override // com.umeng.analytics.pro.cd
        /* renamed from: a */
        public C0410c b() {
            return new C0410c();
        }
    }

    /* compiled from: IdTracking.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.c$c */
    /* loaded from: classes6.dex */
    public static class C0410c extends cf<c> {
        private C0410c() {
        }

        @Override // com.umeng.analytics.pro.cc
        public void a(bu buVar, c cVar) throws bb {
            ca caVar = (ca) buVar;
            caVar.a(cVar.f5270a.size());
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.b> entry : cVar.f5270a.entrySet()) {
                caVar.a(entry.getKey());
                entry.getValue().write(caVar);
            }
            BitSet bitSet = new BitSet();
            if (cVar.j()) {
                bitSet.set(0);
            }
            if (cVar.m()) {
                bitSet.set(1);
            }
            caVar.a(bitSet, 2);
            if (cVar.j()) {
                caVar.a(cVar.f5271b.size());
                for (com.umeng.commonsdk.statistics.proto.a aVar : cVar.f5271b) {
                    aVar.write(caVar);
                }
            }
            if (cVar.m()) {
                caVar.a(cVar.c);
            }
        }

        @Override // com.umeng.analytics.pro.cc
        public void b(bu buVar, c cVar) throws bb {
            ca caVar = (ca) buVar;
            br brVar = new br((byte) 11, (byte) 12, caVar.w());
            cVar.f5270a = new HashMap(brVar.c * 2);
            for (int i = 0; i < brVar.c; i++) {
                String z = caVar.z();
                com.umeng.commonsdk.statistics.proto.b bVar = new com.umeng.commonsdk.statistics.proto.b();
                bVar.read(caVar);
                cVar.f5270a.put(z, bVar);
            }
            cVar.a(true);
            BitSet b2 = caVar.b(2);
            if (b2.get(0)) {
                bq bqVar = new bq((byte) 12, caVar.w());
                cVar.f5271b = new ArrayList(bqVar.f5016b);
                for (int i2 = 0; i2 < bqVar.f5016b; i2++) {
                    com.umeng.commonsdk.statistics.proto.a aVar = new com.umeng.commonsdk.statistics.proto.a();
                    aVar.read(caVar);
                    cVar.f5271b.add(aVar);
                }
                cVar.b(true);
            }
            if (b2.get(1)) {
                cVar.c = caVar.z();
                cVar.c(true);
            }
        }
    }
}
