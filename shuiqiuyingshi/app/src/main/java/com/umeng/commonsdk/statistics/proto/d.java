package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.as;
import com.umeng.analytics.pro.av;
import com.umeng.analytics.pro.bb;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bh;
import com.umeng.analytics.pro.bi;
import com.umeng.analytics.pro.bk;
import com.umeng.analytics.pro.bm;
import com.umeng.analytics.pro.bo;
import com.umeng.analytics.pro.bp;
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
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: Imprint.java */
/* loaded from: classes6.dex */
public class d implements av<d, e>, Serializable, Cloneable {
    public static final Map<e, bh> d;
    private static final long e = 2846460275012375038L;
    private static final bz f = new bz("Imprint");
    private static final bp g = new bp("property", (byte) 13, 1);
    private static final bp h = new bp("version", (byte) 8, 2);
    private static final bp i = new bp("checksum", (byte) 11, 3);
    private static final Map<Class<? extends cc>, cd> j;
    private static final int k = 0;

    /* renamed from: a */
    public Map<String, com.umeng.commonsdk.statistics.proto.e> f5274a;

    /* renamed from: b */
    public int f5275b;
    public String c;
    private byte l;

    static {
        HashMap hashMap = new HashMap();
        j = hashMap;
        hashMap.put(ce.class, new b());
        hashMap.put(cf.class, new C0411d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.PROPERTY, (e) new bh("property", (byte) 1, new bk((byte) 13, new bi((byte) 11), new bm((byte) 12, com.umeng.commonsdk.statistics.proto.e.class))));
        enumMap.put((EnumMap) e.VERSION, (e) new bh("version", (byte) 1, new bi((byte) 8)));
        enumMap.put((EnumMap) e.CHECKSUM, (e) new bh("checksum", (byte) 1, new bi((byte) 11)));
        Map<e, bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = unmodifiableMap;
        bh.a(d.class, unmodifiableMap);
    }

    /* compiled from: Imprint.java */
    /* loaded from: classes6.dex */
    public enum e implements bc {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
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
                    return VERSION;
                }
                if (i == 3) {
                    return CHECKSUM;
                }
                return null;
            }
            return PROPERTY;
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

    public d() {
        this.l = (byte) 0;
    }

    public d(Map<String, com.umeng.commonsdk.statistics.proto.e> map, int i2, String str) {
        this();
        this.f5274a = map;
        this.f5275b = i2;
        b(true);
        this.c = str;
    }

    public d(d dVar) {
        this.l = (byte) 0;
        this.l = dVar.l;
        if (dVar.e()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f5274a.entrySet()) {
                hashMap.put(entry.getKey(), new com.umeng.commonsdk.statistics.proto.e(entry.getValue()));
            }
            this.f5274a = hashMap;
        }
        this.f5275b = dVar.f5275b;
        if (dVar.k()) {
            this.c = dVar.c;
        }
    }

    @Override // com.umeng.analytics.pro.av
    /* renamed from: a */
    public d deepCopy() {
        return new d(this);
    }

    @Override // com.umeng.analytics.pro.av
    public void clear() {
        this.f5274a = null;
        b(false);
        this.f5275b = 0;
        this.c = null;
    }

    public int b() {
        Map<String, com.umeng.commonsdk.statistics.proto.e> map = this.f5274a;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public void a(String str, com.umeng.commonsdk.statistics.proto.e eVar) {
        if (this.f5274a == null) {
            this.f5274a = new HashMap();
        }
        this.f5274a.put(str, eVar);
    }

    public Map<String, com.umeng.commonsdk.statistics.proto.e> c() {
        return this.f5274a;
    }

    public d a(Map<String, com.umeng.commonsdk.statistics.proto.e> map) {
        this.f5274a = map;
        return this;
    }

    public void d() {
        this.f5274a = null;
    }

    public boolean e() {
        return this.f5274a != null;
    }

    public void a(boolean z) {
        if (!z) {
            this.f5274a = null;
        }
    }

    public int f() {
        return this.f5275b;
    }

    public d a(int i2) {
        this.f5275b = i2;
        b(true);
        return this;
    }

    public void g() {
        this.l = as.b(this.l, 0);
    }

    public boolean h() {
        return as.a(this.l, 0);
    }

    public void b(boolean z) {
        this.l = as.a(this.l, 0, z);
    }

    public String i() {
        return this.c;
    }

    public d a(String str) {
        this.c = str;
        return this;
    }

    public void j() {
        this.c = null;
    }

    public boolean k() {
        return this.c != null;
    }

    public void c(boolean z) {
        if (!z) {
            this.c = null;
        }
    }

    @Override // com.umeng.analytics.pro.av
    /* renamed from: b */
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
        StringBuilder sb = new StringBuilder("Imprint(");
        sb.append("property:");
        Map<String, com.umeng.commonsdk.statistics.proto.e> map = this.f5274a;
        if (map == null) {
            sb.append("null");
        } else {
            sb.append(map);
        }
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f5275b);
        sb.append(", ");
        sb.append("checksum:");
        String str = this.c;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(")");
        return sb.toString();
    }

    public void l() throws bb {
        if (this.f5274a == null) {
            throw new bv("Required field 'property' was not present! Struct: " + toString());
        } else if (this.c != null) {
        } else {
            throw new bv("Required field 'checksum' was not present! Struct: " + toString());
        }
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
            this.l = (byte) 0;
            read(new bo(new cg(objectInputStream)));
        } catch (bb e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* compiled from: Imprint.java */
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

    /* compiled from: Imprint.java */
    /* loaded from: classes6.dex */
    public static class a extends ce<d> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: a */
        public void b(bu buVar, d dVar) throws bb {
            buVar.j();
            while (true) {
                bp l = buVar.l();
                if (l.f5014b == 0) {
                    break;
                }
                short s = l.c;
                if (s != 1) {
                    if (s != 2) {
                        if (s == 3) {
                            if (l.f5014b == 11) {
                                dVar.c = buVar.z();
                                dVar.c(true);
                            } else {
                                bx.a(buVar, l.f5014b);
                            }
                        } else {
                            bx.a(buVar, l.f5014b);
                        }
                    } else if (l.f5014b == 8) {
                        dVar.f5275b = buVar.w();
                        dVar.b(true);
                    } else {
                        bx.a(buVar, l.f5014b);
                    }
                } else if (l.f5014b == 13) {
                    br n = buVar.n();
                    dVar.f5274a = new HashMap(n.c * 2);
                    for (int i = 0; i < n.c; i++) {
                        String z = buVar.z();
                        com.umeng.commonsdk.statistics.proto.e eVar = new com.umeng.commonsdk.statistics.proto.e();
                        eVar.read(buVar);
                        dVar.f5274a.put(z, eVar);
                    }
                    buVar.o();
                    dVar.a(true);
                } else {
                    bx.a(buVar, l.f5014b);
                }
                buVar.m();
            }
            buVar.k();
            if (!dVar.h()) {
                throw new bv("Required field 'version' was not found in serialized data! Struct: " + toString());
            }
            dVar.l();
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: b */
        public void a(bu buVar, d dVar) throws bb {
            dVar.l();
            buVar.a(d.f);
            if (dVar.f5274a != null) {
                buVar.a(d.g);
                buVar.a(new br((byte) 11, (byte) 12, dVar.f5274a.size()));
                for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f5274a.entrySet()) {
                    buVar.a(entry.getKey());
                    entry.getValue().write(buVar);
                }
                buVar.e();
                buVar.c();
            }
            buVar.a(d.h);
            buVar.a(dVar.f5275b);
            buVar.c();
            if (dVar.c != null) {
                buVar.a(d.i);
                buVar.a(dVar.c);
                buVar.c();
            }
            buVar.d();
            buVar.b();
        }
    }

    /* compiled from: Imprint.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.d$d */
    /* loaded from: classes6.dex */
    private static class C0411d implements cd {
        private C0411d() {
        }

        @Override // com.umeng.analytics.pro.cd
        /* renamed from: a */
        public c b() {
            return new c();
        }
    }

    /* compiled from: Imprint.java */
    /* loaded from: classes6.dex */
    public static class c extends cf<d> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cc
        public void a(bu buVar, d dVar) throws bb {
            ca caVar = (ca) buVar;
            caVar.a(dVar.f5274a.size());
            for (Map.Entry<String, com.umeng.commonsdk.statistics.proto.e> entry : dVar.f5274a.entrySet()) {
                caVar.a(entry.getKey());
                entry.getValue().write(caVar);
            }
            caVar.a(dVar.f5275b);
            caVar.a(dVar.c);
        }

        @Override // com.umeng.analytics.pro.cc
        public void b(bu buVar, d dVar) throws bb {
            ca caVar = (ca) buVar;
            br brVar = new br((byte) 11, (byte) 12, caVar.w());
            dVar.f5274a = new HashMap(brVar.c * 2);
            for (int i = 0; i < brVar.c; i++) {
                String z = caVar.z();
                com.umeng.commonsdk.statistics.proto.e eVar = new com.umeng.commonsdk.statistics.proto.e();
                eVar.read(caVar);
                dVar.f5274a.put(z, eVar);
            }
            dVar.a(true);
            dVar.f5275b = caVar.w();
            dVar.b(true);
            dVar.c = caVar.z();
            dVar.c(true);
        }
    }
}
