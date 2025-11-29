package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: UMEnvelope.java */
/* loaded from: classes6.dex */
public class an implements av<an, e>, Serializable, Cloneable {
    private static final int A = 2;
    private static final int B = 3;
    public static final Map<e, bh> k;
    private static final long l = 420342210744516016L;
    private static final bz m = new bz("UMEnvelope");
    private static final bp n = new bp("version", (byte) 11, 1);
    private static final bp o = new bp("address", (byte) 11, 2);
    private static final bp p = new bp("signature", (byte) 11, 3);
    private static final bp q = new bp("serial_num", (byte) 8, 4);
    private static final bp r = new bp("ts_secs", (byte) 8, 5);
    private static final bp s = new bp("length", (byte) 8, 6);
    private static final bp t = new bp("entity", (byte) 11, 7);
    private static final bp u = new bp("guid", (byte) 11, 8);
    private static final bp v = new bp("checksum", (byte) 11, 9);
    private static final bp w = new bp("codex", (byte) 8, 10);
    private static final Map<Class<? extends cc>, cd> x;
    private static final int y = 0;
    private static final int z = 1;
    private byte C;
    private e[] D;

    /* renamed from: a */
    public String f4968a;

    /* renamed from: b */
    public String f4969b;
    public String c;
    public int d;
    public int e;
    public int f;
    public ByteBuffer g;
    public String h;
    public String i;
    public int j;

    static {
        HashMap hashMap = new HashMap();
        x = hashMap;
        hashMap.put(ce.class, new b());
        hashMap.put(cf.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put((EnumMap) e.VERSION, (e) new bh("version", (byte) 1, new bi((byte) 11)));
        enumMap.put((EnumMap) e.ADDRESS, (e) new bh("address", (byte) 1, new bi((byte) 11)));
        enumMap.put((EnumMap) e.SIGNATURE, (e) new bh("signature", (byte) 1, new bi((byte) 11)));
        enumMap.put((EnumMap) e.SERIAL_NUM, (e) new bh("serial_num", (byte) 1, new bi((byte) 8)));
        enumMap.put((EnumMap) e.TS_SECS, (e) new bh("ts_secs", (byte) 1, new bi((byte) 8)));
        enumMap.put((EnumMap) e.LENGTH, (e) new bh("length", (byte) 1, new bi((byte) 8)));
        enumMap.put((EnumMap) e.ENTITY, (e) new bh("entity", (byte) 1, new bi((byte) 11, true)));
        enumMap.put((EnumMap) e.GUID, (e) new bh("guid", (byte) 1, new bi((byte) 11)));
        enumMap.put((EnumMap) e.CHECKSUM, (e) new bh("checksum", (byte) 1, new bi((byte) 11)));
        enumMap.put((EnumMap) e.CODEX, (e) new bh("codex", (byte) 2, new bi((byte) 8)));
        Map<e, bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        k = unmodifiableMap;
        bh.a(an.class, unmodifiableMap);
    }

    /* compiled from: UMEnvelope.java */
    /* loaded from: classes6.dex */
    public enum e implements bc {
        VERSION(1, "version"),
        ADDRESS(2, "address"),
        SIGNATURE(3, "signature"),
        SERIAL_NUM(4, "serial_num"),
        TS_SECS(5, "ts_secs"),
        LENGTH(6, "length"),
        ENTITY(7, "entity"),
        GUID(8, "guid"),
        CHECKSUM(9, "checksum"),
        CODEX(10, "codex");
        
        private static final Map<String, e> k = new HashMap();
        private final short l;
        private final String m;

        static {
            Iterator it = EnumSet.allOf(e.class).iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                k.put(eVar.b(), eVar);
            }
        }

        public static e a(int i) {
            switch (i) {
                case 1:
                    return VERSION;
                case 2:
                    return ADDRESS;
                case 3:
                    return SIGNATURE;
                case 4:
                    return SERIAL_NUM;
                case 5:
                    return TS_SECS;
                case 6:
                    return LENGTH;
                case 7:
                    return ENTITY;
                case 8:
                    return GUID;
                case 9:
                    return CHECKSUM;
                case 10:
                    return CODEX;
                default:
                    return null;
            }
        }

        public static e b(int i) {
            e a2 = a(i);
            if (a2 != null) {
                return a2;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        public static e a(String str) {
            return k.get(str);
        }

        e(short s, String str) {
            this.l = s;
            this.m = str;
        }

        @Override // com.umeng.analytics.pro.bc
        public short a() {
            return this.l;
        }

        @Override // com.umeng.analytics.pro.bc
        public String b() {
            return this.m;
        }
    }

    public an() {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
    }

    public an(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f4968a = str;
        this.f4969b = str2;
        this.c = str3;
        this.d = i;
        d(true);
        this.e = i2;
        e(true);
        this.f = i3;
        f(true);
        this.g = byteBuffer;
        this.h = str4;
        this.i = str5;
    }

    public an(an anVar) {
        this.C = (byte) 0;
        this.D = new e[]{e.CODEX};
        this.C = anVar.C;
        if (anVar.d()) {
            this.f4968a = anVar.f4968a;
        }
        if (anVar.g()) {
            this.f4969b = anVar.f4969b;
        }
        if (anVar.j()) {
            this.c = anVar.c;
        }
        this.d = anVar.d;
        this.e = anVar.e;
        this.f = anVar.f;
        if (anVar.w()) {
            this.g = aw.d(anVar.g);
        }
        if (anVar.z()) {
            this.h = anVar.h;
        }
        if (anVar.C()) {
            this.i = anVar.i;
        }
        this.j = anVar.j;
    }

    @Override // com.umeng.analytics.pro.av
    /* renamed from: a */
    public an deepCopy() {
        return new an(this);
    }

    @Override // com.umeng.analytics.pro.av
    public void clear() {
        this.f4968a = null;
        this.f4969b = null;
        this.c = null;
        d(false);
        this.d = 0;
        e(false);
        this.e = 0;
        f(false);
        this.f = 0;
        this.g = null;
        this.h = null;
        this.i = null;
        j(false);
        this.j = 0;
    }

    public String b() {
        return this.f4968a;
    }

    public an a(String str) {
        this.f4968a = str;
        return this;
    }

    public void c() {
        this.f4968a = null;
    }

    public boolean d() {
        return this.f4968a != null;
    }

    public void a(boolean z2) {
        if (!z2) {
            this.f4968a = null;
        }
    }

    public String e() {
        return this.f4969b;
    }

    public an b(String str) {
        this.f4969b = str;
        return this;
    }

    public void f() {
        this.f4969b = null;
    }

    public boolean g() {
        return this.f4969b != null;
    }

    public void b(boolean z2) {
        if (!z2) {
            this.f4969b = null;
        }
    }

    public String h() {
        return this.c;
    }

    public an c(String str) {
        this.c = str;
        return this;
    }

    public void i() {
        this.c = null;
    }

    public boolean j() {
        return this.c != null;
    }

    public void c(boolean z2) {
        if (!z2) {
            this.c = null;
        }
    }

    public int k() {
        return this.d;
    }

    public an a(int i) {
        this.d = i;
        d(true);
        return this;
    }

    public void l() {
        this.C = as.b(this.C, 0);
    }

    public boolean m() {
        return as.a(this.C, 0);
    }

    public void d(boolean z2) {
        this.C = as.a(this.C, 0, z2);
    }

    public int n() {
        return this.e;
    }

    public an b(int i) {
        this.e = i;
        e(true);
        return this;
    }

    public void o() {
        this.C = as.b(this.C, 1);
    }

    public boolean p() {
        return as.a(this.C, 1);
    }

    public void e(boolean z2) {
        this.C = as.a(this.C, 1, z2);
    }

    public int q() {
        return this.f;
    }

    public an c(int i) {
        this.f = i;
        f(true);
        return this;
    }

    public void r() {
        this.C = as.b(this.C, 2);
    }

    public boolean s() {
        return as.a(this.C, 2);
    }

    public void f(boolean z2) {
        this.C = as.a(this.C, 2, z2);
    }

    public byte[] t() {
        a(aw.c(this.g));
        ByteBuffer byteBuffer = this.g;
        if (byteBuffer == null) {
            return null;
        }
        return byteBuffer.array();
    }

    public ByteBuffer u() {
        return this.g;
    }

    public an a(byte[] bArr) {
        a(bArr == null ? null : ByteBuffer.wrap(bArr));
        return this;
    }

    public an a(ByteBuffer byteBuffer) {
        this.g = byteBuffer;
        return this;
    }

    public void v() {
        this.g = null;
    }

    public boolean w() {
        return this.g != null;
    }

    public void g(boolean z2) {
        if (!z2) {
            this.g = null;
        }
    }

    public String x() {
        return this.h;
    }

    public an d(String str) {
        this.h = str;
        return this;
    }

    public void y() {
        this.h = null;
    }

    public boolean z() {
        return this.h != null;
    }

    public void h(boolean z2) {
        if (!z2) {
            this.h = null;
        }
    }

    public String A() {
        return this.i;
    }

    public an e(String str) {
        this.i = str;
        return this;
    }

    public void B() {
        this.i = null;
    }

    public boolean C() {
        return this.i != null;
    }

    public void i(boolean z2) {
        if (!z2) {
            this.i = null;
        }
    }

    public int D() {
        return this.j;
    }

    public an d(int i) {
        this.j = i;
        j(true);
        return this;
    }

    public void E() {
        this.C = as.b(this.C, 3);
    }

    public boolean F() {
        return as.a(this.C, 3);
    }

    public void j(boolean z2) {
        this.C = as.a(this.C, 3, z2);
    }

    @Override // com.umeng.analytics.pro.av
    /* renamed from: e */
    public e fieldForId(int i) {
        return e.a(i);
    }

    @Override // com.umeng.analytics.pro.av
    public void read(bu buVar) throws bb {
        x.get(buVar.D()).b().b(buVar, this);
    }

    @Override // com.umeng.analytics.pro.av
    public void write(bu buVar) throws bb {
        x.get(buVar.D()).b().a(buVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        String str = this.f4968a;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("address:");
        String str2 = this.f4969b;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(", ");
        sb.append("signature:");
        String str3 = this.c;
        if (str3 == null) {
            sb.append("null");
        } else {
            sb.append(str3);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f);
        sb.append(", ");
        sb.append("entity:");
        ByteBuffer byteBuffer = this.g;
        if (byteBuffer == null) {
            sb.append("null");
        } else {
            aw.a(byteBuffer, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        String str4 = this.h;
        if (str4 == null) {
            sb.append("null");
        } else {
            sb.append(str4);
        }
        sb.append(", ");
        sb.append("checksum:");
        String str5 = this.i;
        if (str5 == null) {
            sb.append("null");
        } else {
            sb.append(str5);
        }
        if (F()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.j);
        }
        sb.append(")");
        return sb.toString();
    }

    public void G() throws bb {
        if (this.f4968a == null) {
            throw new bv("Required field 'version' was not present! Struct: " + toString());
        } else if (this.f4969b == null) {
            throw new bv("Required field 'address' was not present! Struct: " + toString());
        } else if (this.c == null) {
            throw new bv("Required field 'signature' was not present! Struct: " + toString());
        } else if (this.g == null) {
            throw new bv("Required field 'entity' was not present! Struct: " + toString());
        } else if (this.h == null) {
            throw new bv("Required field 'guid' was not present! Struct: " + toString());
        } else if (this.i != null) {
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
            this.C = (byte) 0;
            read(new bo(new cg(objectInputStream)));
        } catch (bb e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* compiled from: UMEnvelope.java */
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

    /* compiled from: UMEnvelope.java */
    /* loaded from: classes6.dex */
    public static class a extends ce<an> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: a */
        public void b(bu buVar, an anVar) throws bb {
            buVar.j();
            while (true) {
                bp l = buVar.l();
                if (l.f5014b != 0) {
                    switch (l.c) {
                        case 1:
                            if (l.f5014b == 11) {
                                anVar.f4968a = buVar.z();
                                anVar.a(true);
                                break;
                            } else {
                                bx.a(buVar, l.f5014b);
                                break;
                            }
                        case 2:
                            if (l.f5014b == 11) {
                                anVar.f4969b = buVar.z();
                                anVar.b(true);
                                break;
                            } else {
                                bx.a(buVar, l.f5014b);
                                break;
                            }
                        case 3:
                            if (l.f5014b == 11) {
                                anVar.c = buVar.z();
                                anVar.c(true);
                                break;
                            } else {
                                bx.a(buVar, l.f5014b);
                                break;
                            }
                        case 4:
                            if (l.f5014b == 8) {
                                anVar.d = buVar.w();
                                anVar.d(true);
                                break;
                            } else {
                                bx.a(buVar, l.f5014b);
                                break;
                            }
                        case 5:
                            if (l.f5014b == 8) {
                                anVar.e = buVar.w();
                                anVar.e(true);
                                break;
                            } else {
                                bx.a(buVar, l.f5014b);
                                break;
                            }
                        case 6:
                            if (l.f5014b == 8) {
                                anVar.f = buVar.w();
                                anVar.f(true);
                                break;
                            } else {
                                bx.a(buVar, l.f5014b);
                                break;
                            }
                        case 7:
                            if (l.f5014b == 11) {
                                anVar.g = buVar.A();
                                anVar.g(true);
                                break;
                            } else {
                                bx.a(buVar, l.f5014b);
                                break;
                            }
                        case 8:
                            if (l.f5014b == 11) {
                                anVar.h = buVar.z();
                                anVar.h(true);
                                break;
                            } else {
                                bx.a(buVar, l.f5014b);
                                break;
                            }
                        case 9:
                            if (l.f5014b == 11) {
                                anVar.i = buVar.z();
                                anVar.i(true);
                                break;
                            } else {
                                bx.a(buVar, l.f5014b);
                                break;
                            }
                        case 10:
                            if (l.f5014b == 8) {
                                anVar.j = buVar.w();
                                anVar.j(true);
                                break;
                            } else {
                                bx.a(buVar, l.f5014b);
                                break;
                            }
                        default:
                            bx.a(buVar, l.f5014b);
                            break;
                    }
                    buVar.m();
                } else {
                    buVar.k();
                    if (!anVar.m()) {
                        throw new bv("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    } else if (!anVar.p()) {
                        throw new bv("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    } else if (!anVar.s()) {
                        throw new bv("Required field 'length' was not found in serialized data! Struct: " + toString());
                    } else {
                        anVar.G();
                        return;
                    }
                }
            }
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: b */
        public void a(bu buVar, an anVar) throws bb {
            anVar.G();
            buVar.a(an.m);
            if (anVar.f4968a != null) {
                buVar.a(an.n);
                buVar.a(anVar.f4968a);
                buVar.c();
            }
            if (anVar.f4969b != null) {
                buVar.a(an.o);
                buVar.a(anVar.f4969b);
                buVar.c();
            }
            if (anVar.c != null) {
                buVar.a(an.p);
                buVar.a(anVar.c);
                buVar.c();
            }
            buVar.a(an.q);
            buVar.a(anVar.d);
            buVar.c();
            buVar.a(an.r);
            buVar.a(anVar.e);
            buVar.c();
            buVar.a(an.s);
            buVar.a(anVar.f);
            buVar.c();
            if (anVar.g != null) {
                buVar.a(an.t);
                buVar.a(anVar.g);
                buVar.c();
            }
            if (anVar.h != null) {
                buVar.a(an.u);
                buVar.a(anVar.h);
                buVar.c();
            }
            if (anVar.i != null) {
                buVar.a(an.v);
                buVar.a(anVar.i);
                buVar.c();
            }
            if (anVar.F()) {
                buVar.a(an.w);
                buVar.a(anVar.j);
                buVar.c();
            }
            buVar.d();
            buVar.b();
        }
    }

    /* compiled from: UMEnvelope.java */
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

    /* compiled from: UMEnvelope.java */
    /* loaded from: classes6.dex */
    public static class c extends cf<an> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cc
        public void a(bu buVar, an anVar) throws bb {
            ca caVar = (ca) buVar;
            caVar.a(anVar.f4968a);
            caVar.a(anVar.f4969b);
            caVar.a(anVar.c);
            caVar.a(anVar.d);
            caVar.a(anVar.e);
            caVar.a(anVar.f);
            caVar.a(anVar.g);
            caVar.a(anVar.h);
            caVar.a(anVar.i);
            BitSet bitSet = new BitSet();
            if (anVar.F()) {
                bitSet.set(0);
            }
            caVar.a(bitSet, 1);
            if (anVar.F()) {
                caVar.a(anVar.j);
            }
        }

        @Override // com.umeng.analytics.pro.cc
        public void b(bu buVar, an anVar) throws bb {
            ca caVar = (ca) buVar;
            anVar.f4968a = caVar.z();
            anVar.a(true);
            anVar.f4969b = caVar.z();
            anVar.b(true);
            anVar.c = caVar.z();
            anVar.c(true);
            anVar.d = caVar.w();
            anVar.d(true);
            anVar.e = caVar.w();
            anVar.e(true);
            anVar.f = caVar.w();
            anVar.f(true);
            anVar.g = caVar.A();
            anVar.g(true);
            anVar.h = caVar.z();
            anVar.h(true);
            anVar.i = caVar.z();
            anVar.i(true);
            if (caVar.b(1).get(0)) {
                anVar.j = caVar.w();
                anVar.j(true);
            }
        }
    }
}
