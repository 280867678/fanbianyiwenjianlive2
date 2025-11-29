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
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ImprintValue.java */
/* loaded from: classes6.dex */
public class e implements av<e, EnumC0412e>, Serializable, Cloneable {
    public static final Map<EnumC0412e, bh> d;
    private static final long e = 7501688097813630241L;
    private static final bz f = new bz("ImprintValue");
    private static final bp g = new bp("value", (byte) 11, 1);
    private static final bp h = new bp("ts", (byte) 10, 2);
    private static final bp i = new bp("guid", (byte) 11, 3);
    private static final Map<Class<? extends cc>, cd> j;
    private static final int k = 0;

    /* renamed from: a */
    public String f5278a;

    /* renamed from: b */
    public long f5279b;
    public String c;
    private byte l;
    private EnumC0412e[] m;

    public void k() throws bb {
    }

    static {
        HashMap hashMap = new HashMap();
        j = hashMap;
        hashMap.put(ce.class, new b());
        hashMap.put(cf.class, new d());
        EnumMap enumMap = new EnumMap(EnumC0412e.class);
        enumMap.put((EnumMap) EnumC0412e.VALUE, (EnumC0412e) new bh("value", (byte) 2, new bi((byte) 11)));
        enumMap.put((EnumMap) EnumC0412e.TS, (EnumC0412e) new bh("ts", (byte) 2, new bi((byte) 10)));
        enumMap.put((EnumMap) EnumC0412e.GUID, (EnumC0412e) new bh("guid", (byte) 2, new bi((byte) 11)));
        Map<EnumC0412e, bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = unmodifiableMap;
        bh.a(e.class, unmodifiableMap);
    }

    /* compiled from: ImprintValue.java */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$e */
    /* loaded from: classes6.dex */
    public enum EnumC0412e implements bc {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");
        
        private static final Map<String, EnumC0412e> d = new HashMap();
        private final short e;
        private final String f;

        static {
            Iterator it = EnumSet.allOf(EnumC0412e.class).iterator();
            while (it.hasNext()) {
                EnumC0412e enumC0412e = (EnumC0412e) it.next();
                d.put(enumC0412e.b(), enumC0412e);
            }
        }

        public static EnumC0412e a(int i) {
            if (i != 1) {
                if (i == 2) {
                    return TS;
                }
                if (i == 3) {
                    return GUID;
                }
                return null;
            }
            return VALUE;
        }

        public static EnumC0412e b(int i) {
            EnumC0412e a2 = a(i);
            if (a2 != null) {
                return a2;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        public static EnumC0412e a(String str) {
            return d.get(str);
        }

        EnumC0412e(short s, String str) {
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

    public e() {
        this.l = (byte) 0;
        this.m = new EnumC0412e[]{EnumC0412e.VALUE, EnumC0412e.TS, EnumC0412e.GUID};
    }

    public e(long j2, String str) {
        this();
        this.f5279b = j2;
        b(true);
        this.c = str;
    }

    public e(e eVar) {
        this.l = (byte) 0;
        this.m = new EnumC0412e[]{EnumC0412e.VALUE, EnumC0412e.TS, EnumC0412e.GUID};
        this.l = eVar.l;
        if (eVar.d()) {
            this.f5278a = eVar.f5278a;
        }
        this.f5279b = eVar.f5279b;
        if (eVar.j()) {
            this.c = eVar.c;
        }
    }

    @Override // com.umeng.analytics.pro.av
    /* renamed from: a */
    public e deepCopy() {
        return new e(this);
    }

    @Override // com.umeng.analytics.pro.av
    public void clear() {
        this.f5278a = null;
        b(false);
        this.f5279b = 0L;
        this.c = null;
    }

    public String b() {
        return this.f5278a;
    }

    public e a(String str) {
        this.f5278a = str;
        return this;
    }

    public void c() {
        this.f5278a = null;
    }

    public boolean d() {
        return this.f5278a != null;
    }

    public void a(boolean z) {
        if (!z) {
            this.f5278a = null;
        }
    }

    public long e() {
        return this.f5279b;
    }

    public e a(long j2) {
        this.f5279b = j2;
        b(true);
        return this;
    }

    public void f() {
        this.l = as.b(this.l, 0);
    }

    public boolean g() {
        return as.a(this.l, 0);
    }

    public void b(boolean z) {
        this.l = as.a(this.l, 0, z);
    }

    public String h() {
        return this.c;
    }

    public e b(String str) {
        this.c = str;
        return this;
    }

    public void i() {
        this.c = null;
    }

    public boolean j() {
        return this.c != null;
    }

    public void c(boolean z) {
        if (!z) {
            this.c = null;
        }
    }

    @Override // com.umeng.analytics.pro.av
    /* renamed from: a */
    public EnumC0412e fieldForId(int i2) {
        return EnumC0412e.a(i2);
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
        boolean z;
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (d()) {
            sb.append("value:");
            String str = this.f5278a;
            if (str == null) {
                sb.append("null");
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
        sb.append(this.f5279b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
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

    /* compiled from: ImprintValue.java */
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

    /* compiled from: ImprintValue.java */
    /* loaded from: classes6.dex */
    public static class a extends ce<e> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: a */
        public void b(bu buVar, e eVar) throws bb {
            buVar.j();
            while (true) {
                bp l = buVar.l();
                if (l.f5014b != 0) {
                    short s = l.c;
                    if (s != 1) {
                        if (s != 2) {
                            if (s == 3) {
                                if (l.f5014b == 11) {
                                    eVar.c = buVar.z();
                                    eVar.c(true);
                                } else {
                                    bx.a(buVar, l.f5014b);
                                }
                            } else {
                                bx.a(buVar, l.f5014b);
                            }
                        } else if (l.f5014b == 10) {
                            eVar.f5279b = buVar.x();
                            eVar.b(true);
                        } else {
                            bx.a(buVar, l.f5014b);
                        }
                    } else if (l.f5014b == 11) {
                        eVar.f5278a = buVar.z();
                        eVar.a(true);
                    } else {
                        bx.a(buVar, l.f5014b);
                    }
                    buVar.m();
                } else {
                    buVar.k();
                    eVar.k();
                    return;
                }
            }
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: b */
        public void a(bu buVar, e eVar) throws bb {
            eVar.k();
            buVar.a(e.f);
            if (eVar.f5278a != null && eVar.d()) {
                buVar.a(e.g);
                buVar.a(eVar.f5278a);
                buVar.c();
            }
            if (eVar.g()) {
                buVar.a(e.h);
                buVar.a(eVar.f5279b);
                buVar.c();
            }
            if (eVar.c != null && eVar.j()) {
                buVar.a(e.i);
                buVar.a(eVar.c);
                buVar.c();
            }
            buVar.d();
            buVar.b();
        }
    }

    /* compiled from: ImprintValue.java */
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

    /* compiled from: ImprintValue.java */
    /* loaded from: classes6.dex */
    public static class c extends cf<e> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cc
        public void a(bu buVar, e eVar) throws bb {
            ca caVar = (ca) buVar;
            BitSet bitSet = new BitSet();
            if (eVar.d()) {
                bitSet.set(0);
            }
            if (eVar.g()) {
                bitSet.set(1);
            }
            if (eVar.j()) {
                bitSet.set(2);
            }
            caVar.a(bitSet, 3);
            if (eVar.d()) {
                caVar.a(eVar.f5278a);
            }
            if (eVar.g()) {
                caVar.a(eVar.f5279b);
            }
            if (eVar.j()) {
                caVar.a(eVar.c);
            }
        }

        @Override // com.umeng.analytics.pro.cc
        public void b(bu buVar, e eVar) throws bb {
            ca caVar = (ca) buVar;
            BitSet b2 = caVar.b(3);
            if (b2.get(0)) {
                eVar.f5278a = caVar.z();
                eVar.a(true);
            }
            if (b2.get(1)) {
                eVar.f5279b = caVar.x();
                eVar.b(true);
            }
            if (b2.get(2)) {
                eVar.c = caVar.z();
                eVar.c(true);
            }
        }
    }
}
