package com.umeng.analytics.pro;

import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bf;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: TUnion.java */
/* loaded from: classes6.dex */
public abstract class bf<T extends bf<?, ?>, F extends bc> implements av<T, F> {
    private static final Map<Class<? extends cc>, cd> c;

    /* renamed from: a  reason: collision with root package name */
    protected Object f4993a;

    /* renamed from: b  reason: collision with root package name */
    protected F f4994b;

    protected abstract F a(short s);

    protected abstract Object a(bu buVar, bp bpVar) throws bb;

    protected abstract Object a(bu buVar, short s) throws bb;

    protected abstract void a(bu buVar) throws bb;

    protected abstract void b(F f, Object obj) throws ClassCastException;

    protected abstract void b(bu buVar) throws bb;

    protected abstract bp c(F f);

    protected abstract bz d();

    protected bf() {
        this.f4994b = null;
        this.f4993a = null;
    }

    static {
        HashMap hashMap = new HashMap();
        c = hashMap;
        hashMap.put(ce.class, new b());
        hashMap.put(cf.class, new d());
    }

    protected bf(F f, Object obj) {
        a((bf<T, F>) f, obj);
    }

    protected bf(bf<T, F> bfVar) {
        if (!bfVar.getClass().equals(getClass())) {
            throw new ClassCastException();
        }
        this.f4994b = bfVar.f4994b;
        this.f4993a = a(bfVar.f4993a);
    }

    private static Object a(Object obj) {
        if (obj instanceof av) {
            return ((av) obj).deepCopy();
        }
        if (obj instanceof ByteBuffer) {
            return aw.d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return a((List) obj);
        }
        if (obj instanceof Set) {
            return a((Set) obj);
        }
        return obj instanceof Map ? a((Map<Object, Object>) obj) : obj;
    }

    private static Map a(Map<Object, Object> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            hashMap.put(a(entry.getKey()), a(entry.getValue()));
        }
        return hashMap;
    }

    private static Set a(Set set) {
        HashSet hashSet = new HashSet();
        for (Object obj : set) {
            hashSet.add(a(obj));
        }
        return hashSet;
    }

    private static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            arrayList.add(a(obj));
        }
        return arrayList;
    }

    public F a() {
        return this.f4994b;
    }

    public Object b() {
        return this.f4993a;
    }

    public Object a(F f) {
        if (f != this.f4994b) {
            throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.f4994b);
        }
        return b();
    }

    public Object a(int i) {
        return a((bf<T, F>) a((short) i));
    }

    public boolean c() {
        return this.f4994b != null;
    }

    public boolean b(F f) {
        return this.f4994b == f;
    }

    public boolean b(int i) {
        return b((bf<T, F>) a((short) i));
    }

    @Override // com.umeng.analytics.pro.av
    public void read(bu buVar) throws bb {
        c.get(buVar.D()).b().b(buVar, this);
    }

    public void a(F f, Object obj) {
        b(f, obj);
        this.f4994b = f;
        this.f4993a = obj;
    }

    public void a(int i, Object obj) {
        a((bf<T, F>) a((short) i), obj);
    }

    @Override // com.umeng.analytics.pro.av
    public void write(bu buVar) throws bb {
        c.get(buVar.D()).b().a(buVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        if (a() != null) {
            Object b2 = b();
            sb.append(c(a()).f5013a);
            sb.append(":");
            if (b2 instanceof ByteBuffer) {
                aw.a((ByteBuffer) b2, sb);
            } else {
                sb.append(b2.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.av
    public final void clear() {
        this.f4994b = null;
        this.f4993a = null;
    }

    /* compiled from: TUnion.java */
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TUnion.java */
    /* loaded from: classes6.dex */
    public static class a extends ce<bf> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: a */
        public void b(bu buVar, bf bfVar) throws bb {
            bfVar.f4994b = null;
            bfVar.f4993a = null;
            buVar.j();
            bp l = buVar.l();
            bfVar.f4993a = bfVar.a(buVar, l);
            if (bfVar.f4993a != null) {
                bfVar.f4994b = (F) bfVar.a(l.c);
            }
            buVar.m();
            buVar.l();
            buVar.k();
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: b */
        public void a(bu buVar, bf bfVar) throws bb {
            if (bfVar.a() == null || bfVar.b() == null) {
                throw new bv("Cannot write a TUnion with no set value!");
            }
            buVar.a(bfVar.d());
            buVar.a(bfVar.c(bfVar.f4994b));
            bfVar.a(buVar);
            buVar.c();
            buVar.d();
            buVar.b();
        }
    }

    /* compiled from: TUnion.java */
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TUnion.java */
    /* loaded from: classes6.dex */
    public static class c extends cf<bf> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: a */
        public void b(bu buVar, bf bfVar) throws bb {
            bfVar.f4994b = null;
            bfVar.f4993a = null;
            short v = buVar.v();
            bfVar.f4993a = bfVar.a(buVar, v);
            if (bfVar.f4993a != null) {
                bfVar.f4994b = (F) bfVar.a(v);
            }
        }

        @Override // com.umeng.analytics.pro.cc
        /* renamed from: b */
        public void a(bu buVar, bf bfVar) throws bb {
            if (bfVar.a() == null || bfVar.b() == null) {
                throw new bv("Cannot write a TUnion with no set value!");
            }
            buVar.a(bfVar.f4994b.a());
            bfVar.b(buVar);
        }
    }
}
