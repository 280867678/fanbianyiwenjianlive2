package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.as;
import com.umeng.analytics.pro.av;
import com.umeng.analytics.pro.bb;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bh;
import com.umeng.analytics.pro.bi;
import com.umeng.analytics.pro.bo;
import com.umeng.analytics.pro.bp;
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

/* compiled from: IdSnapshot.java */
/* loaded from: classes6.dex */
public class b implements av<b, e>, Serializable, Cloneable {
    public static final Map<e, bh> d;
    private static final long e = -6496538196005191531L;
    private static final bz f = new bz("IdSnapshot");
    private static final bp g = new bp("identity", (byte) 11, 1);
    private static final bp h = new bp("ts", (byte) 10, 2);
    private static final bp i = new bp("version", (byte) 8, 3);
    private static final Map<Class<? extends cc>, cd> j;
    private static final int k = 0;
    private static final int l = 1;

    /* renamed from: a */
    public String f5266a;

    /* renamed from: b */
    public long f5267b;
    public int c;
    private byte m;

    static {
        HashMap hashMap = new HashMap();
        j = hashMap;
        hashMap.put(ce.class, new C0409b());
        hashMap.put(cf.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.IDENTITY, (e) new bh("identity", (byte) 1, new bi((byte) 11)));
        enumMap.put((EnumMap) e.TS, (e) new bh("ts", (byte) 1, new bi((byte) 10)));
        enumMap.put((EnumMap) e.VERSION, (e) new bh("version", (byte) 1, new bi((byte) 8)));
        Map<e, bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = unmodifiableMap;
        bh.a(b.class, unmodifiableMap);
    }

    /* compiled from: IdSnapshot.java */
    /* loaded from: classes6.dex */
    public enum e implements bc {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");
        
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
                    return TS;
                }
                if (i == 3) {
                    return VERSION;
                }
                return null;
            }
            return IDENTITY;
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

    public b() {
        this.m = (byte) 0;
    }

    public b(String str, long j2, int i2) {
        this();
        this.f5266a = str;
        this.f5267b = j2;
        b(true);
        this.c = i2;
        c(true);
    }

    public b(b bVar) {
        this.m = (byte) 0;
        this.m = bVar.m;
        if (bVar.d()) {
            this.f5266a = bVar.f5266a;
        }
        this.f5267b = bVar.f5267b;
        this.c = bVar.c;
    }

    @Override // com.umeng.analytics.pro.av
    /* renamed from: a */
    public b deepCopy() {
        return new b(this);
    }

    @Override // com.umeng.analytics.pro.av
    public void clear() {
        this.f5266a = null;
        b(false);
        this.f5267b = 0L;
        c(false);
        this.c = 0;
    }

    public String b() {
        return this.f5266a;
    }

    public b a(String str) {
        this.f5266a = str;
        return this;
    }

    public void c() {
        this.f5266a = null;
    }

    public boolean d() {
        return this.f5266a != null;
    }

    public void a(boolean z) {
        if (!z) {
            this.f5266a = null;
        }
    }

    public long e() {
        return this.f5267b;
    }

    public b a(long j2) {
        this.f5267b = j2;
        b(true);
        return this;
    }

    public void f() {
        this.m = as.b(this.m, 0);
    }

    public boolean g() {
        return as.a(this.m, 0);
    }

    public void b(boolean z) {
        this.m = as.a(this.m, 0, z);
    }

    public int h() {
        return this.c;
    }

    public b a(int i2) {
        this.c = i2;
        c(true);
        return this;
    }

    public void i() {
        this.m = as.b(this.m, 1);
    }

    public boolean j() {
        return as.a(this.m, 1);
    }

    public void c(boolean z) {
        this.m = as.a(this.m, 1, z);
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
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        String str = this.f5266a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f5267b);
        sb.append(", ");
        sb.append("version:");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }

    public void k() throws bb {
        if (this.f5266a != null) {
            return;
        }
        throw new bv("Required field 'identity' was not present! Struct: " + toString());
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
            this.m = (byte) 0;
            read(new bo(new cg(objectInputStream)));
        } catch (bb e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* compiled from: IdSnapshot.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.b$b */
    /* loaded from: classes6.dex */
    private static class C0409b implements cd {
        private C0409b() {
        }

        @Override // com.umeng.analytics.pro.cd
        /* renamed from: a */
        public a b() {
            return new a();
        }
    }

    /* compiled from: IdSnapshot.java */
    /* loaded from: classes6.dex */
    public static class a extends ce<b> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: a */
        public void b(bu buVar, b bVar) throws bb {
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
                            if (l.f5014b == 8) {
                                bVar.c = buVar.w();
                                bVar.c(true);
                            } else {
                                bx.a(buVar, l.f5014b);
                            }
                        } else {
                            bx.a(buVar, l.f5014b);
                        }
                    } else if (l.f5014b == 10) {
                        bVar.f5267b = buVar.x();
                        bVar.b(true);
                    } else {
                        bx.a(buVar, l.f5014b);
                    }
                } else if (l.f5014b == 11) {
                    bVar.f5266a = buVar.z();
                    bVar.a(true);
                } else {
                    bx.a(buVar, l.f5014b);
                }
                buVar.m();
            }
            buVar.k();
            if (!bVar.g()) {
                throw new bv("Required field 'ts' was not found in serialized data! Struct: " + toString());
            } else if (!bVar.j()) {
                throw new bv("Required field 'version' was not found in serialized data! Struct: " + toString());
            } else {
                bVar.k();
            }
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: b */
        public void a(bu buVar, b bVar) throws bb {
            bVar.k();
            buVar.a(b.f);
            if (bVar.f5266a != null) {
                buVar.a(b.g);
                buVar.a(bVar.f5266a);
                buVar.c();
            }
            buVar.a(b.h);
            buVar.a(bVar.f5267b);
            buVar.c();
            buVar.a(b.i);
            buVar.a(bVar.c);
            buVar.c();
            buVar.d();
            buVar.b();
        }
    }

    /* compiled from: IdSnapshot.java */
    /* loaded from: classes6.dex */
    private static class d implements cd {
        private d() {
        }

        @Override // com.umeng.analytics.pro.cd
        /* renamed from: a */
        public c b() {
            return new c();
        }
    }

    /* compiled from: IdSnapshot.java */
    /* loaded from: classes6.dex */
    public static class c extends cf<b> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cc
        public void a(bu buVar, b bVar) throws bb {
            ca caVar = (ca) buVar;
            caVar.a(bVar.f5266a);
            caVar.a(bVar.f5267b);
            caVar.a(bVar.c);
        }

        @Override // com.umeng.analytics.pro.cc
        public void b(bu buVar, b bVar) throws bb {
            ca caVar = (ca) buVar;
            bVar.f5266a = caVar.z();
            bVar.a(true);
            bVar.f5267b = caVar.x();
            bVar.b(true);
            bVar.c = caVar.w();
            bVar.c(true);
        }
    }
}
