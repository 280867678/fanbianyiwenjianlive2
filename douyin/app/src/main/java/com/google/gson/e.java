package com.google.gson;

import com.alipay.sdk.util.g;
import com.google.gson.internal.m.h;
import com.google.gson.internal.m.i;
import com.google.gson.internal.m.j;
import com.google.gson.internal.m.k;
import com.google.gson.internal.m.n;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: Gson.java */
/* loaded from: classes.dex */
public final class e {
    static final boolean A = false;
    static final boolean B = false;
    private static final com.google.gson.u.a<?> C = com.google.gson.u.a.b(Object.class);
    private static final String D = ")]}'\n";
    static final boolean v = false;
    static final boolean w = false;
    static final boolean x = false;
    static final boolean y = true;
    static final boolean z = false;

    /* renamed from: a  reason: collision with root package name */
    private final ThreadLocal<Map<com.google.gson.u.a<?>, f<?>>> f7182a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<com.google.gson.u.a<?>, s<?>> f7183b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.gson.internal.c f7184c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.gson.internal.m.d f7185d;
    final List<t> e;
    final com.google.gson.internal.d f;
    final com.google.gson.d g;
    final Map<Type, g<?>> h;
    final boolean i;
    final boolean j;
    final boolean k;
    final boolean l;
    final boolean m;
    final boolean n;
    final boolean o;
    final String p;
    final int q;
    final int r;
    final LongSerializationPolicy s;
    final List<t> t;
    final List<t> u;

    public e() {
        this(com.google.gson.internal.d.v0, FieldNamingPolicy.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, LongSerializationPolicy.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    public com.google.gson.internal.d a() {
        return this.f;
    }

    public com.google.gson.d b() {
        return this.g;
    }

    public boolean c() {
        return this.l;
    }

    public com.google.gson.f d() {
        return new com.google.gson.f(this);
    }

    public boolean e() {
        return this.i;
    }

    public String toString() {
        return "{serializeNulls:" + this.i + ",factories:" + this.e + ",instanceCreators:" + this.f7184c + g.f3195d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Gson.java */
    /* loaded from: classes.dex */
    public class a extends s<Number> {
        a() {
        }

        @Override // com.google.gson.s
        /* renamed from: a */
        public Number a2(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return Double.valueOf(aVar.Z());
            }
            aVar.d0();
            return null;
        }

        public void a(com.google.gson.stream.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.X();
                return;
            }
            e.a(number.doubleValue());
            cVar.a(number);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Gson.java */
    /* loaded from: classes.dex */
    public class b extends s<Number> {
        b() {
        }

        @Override // com.google.gson.s
        /* renamed from: a */
        public Number a2(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return Float.valueOf((float) aVar.Z());
            }
            aVar.d0();
            return null;
        }

        public void a(com.google.gson.stream.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.X();
                return;
            }
            e.a(number.floatValue());
            cVar.a(number);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Gson.java */
    /* loaded from: classes.dex */
    public static class c extends s<Number> {
        c() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Number a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return Long.valueOf(aVar.b0());
            }
            aVar.d0();
            return null;
        }

        public void a(com.google.gson.stream.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.X();
            } else {
                cVar.h(number.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Gson.java */
    /* loaded from: classes.dex */
    public static class d extends s<AtomicLong> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s f7188a;

        d(s sVar) {
            this.f7188a = sVar;
        }

        public void a(com.google.gson.stream.c cVar, AtomicLong atomicLong) throws IOException {
            this.f7188a.a(cVar, (com.google.gson.stream.c) Long.valueOf(atomicLong.get()));
        }

        @Override // com.google.gson.s
        public AtomicLong a(com.google.gson.stream.a aVar) throws IOException {
            return new AtomicLong(((Number) this.f7188a.a(aVar)).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Gson.java */
    /* renamed from: com.google.gson.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0243e extends s<AtomicLongArray> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ s f7189a;

        C0243e(s sVar) {
            this.f7189a = sVar;
        }

        public void a(com.google.gson.stream.c cVar, AtomicLongArray atomicLongArray) throws IOException {
            cVar.Q();
            int length = atomicLongArray.length();
            for (int i = 0; i < length; i++) {
                this.f7189a.a(cVar, (com.google.gson.stream.c) Long.valueOf(atomicLongArray.get(i)));
            }
            cVar.S();
        }

        @Override // com.google.gson.s
        public AtomicLongArray a(com.google.gson.stream.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.Q();
            while (aVar.V()) {
                arrayList.add(Long.valueOf(((Number) this.f7189a.a(aVar)).longValue()));
            }
            aVar.T();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i = 0; i < size; i++) {
                atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
            }
            return atomicLongArray;
        }
    }

    private s<Number> a(boolean z2) {
        if (z2) {
            return n.v;
        }
        return new a();
    }

    private s<Number> b(boolean z2) {
        if (z2) {
            return n.u;
        }
        return new b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Gson.java */
    /* loaded from: classes.dex */
    public static class f<T> extends s<T> {

        /* renamed from: a  reason: collision with root package name */
        private s<T> f7190a;

        f() {
        }

        public void a(s<T> sVar) {
            if (this.f7190a == null) {
                this.f7190a = sVar;
                return;
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.s
        public T a(com.google.gson.stream.a aVar) throws IOException {
            s<T> sVar = this.f7190a;
            if (sVar != null) {
                return sVar.a(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // com.google.gson.s
        public void a(com.google.gson.stream.c cVar, T t) throws IOException {
            s<T> sVar = this.f7190a;
            if (sVar != null) {
                sVar.a(cVar, (com.google.gson.stream.c) t);
                return;
            }
            throw new IllegalStateException();
        }
    }

    static void a(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private static s<AtomicLongArray> b(s<Number> sVar) {
        return new C0243e(sVar).a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(com.google.gson.internal.d dVar, com.google.gson.d dVar2, Map<Type, g<?>> map, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, LongSerializationPolicy longSerializationPolicy, String str, int i, int i2, List<t> list, List<t> list2, List<t> list3) {
        this.f7182a = new ThreadLocal<>();
        this.f7183b = new ConcurrentHashMap();
        this.f = dVar;
        this.g = dVar2;
        this.h = map;
        this.f7184c = new com.google.gson.internal.c(map);
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = z5;
        this.m = z6;
        this.n = z7;
        this.o = z8;
        this.s = longSerializationPolicy;
        this.p = str;
        this.q = i;
        this.r = i2;
        this.t = list;
        this.u = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(n.Y);
        arrayList.add(h.f7251b);
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(n.D);
        arrayList.add(n.m);
        arrayList.add(n.g);
        arrayList.add(n.i);
        arrayList.add(n.k);
        s<Number> a2 = a(longSerializationPolicy);
        arrayList.add(n.a(Long.TYPE, Long.class, a2));
        arrayList.add(n.a(Double.TYPE, Double.class, a(z8)));
        arrayList.add(n.a(Float.TYPE, Float.class, b(z8)));
        arrayList.add(n.x);
        arrayList.add(n.o);
        arrayList.add(n.q);
        arrayList.add(n.a(AtomicLong.class, a(a2)));
        arrayList.add(n.a(AtomicLongArray.class, b(a2)));
        arrayList.add(n.s);
        arrayList.add(n.z);
        arrayList.add(n.F);
        arrayList.add(n.H);
        arrayList.add(n.a(BigDecimal.class, n.B));
        arrayList.add(n.a(BigInteger.class, n.C));
        arrayList.add(n.J);
        arrayList.add(n.L);
        arrayList.add(n.P);
        arrayList.add(n.R);
        arrayList.add(n.W);
        arrayList.add(n.N);
        arrayList.add(n.f7275d);
        arrayList.add(com.google.gson.internal.m.c.f7245b);
        arrayList.add(n.U);
        arrayList.add(k.f7262b);
        arrayList.add(j.f7260b);
        arrayList.add(n.S);
        arrayList.add(com.google.gson.internal.m.a.f7240c);
        arrayList.add(n.f7273b);
        arrayList.add(new com.google.gson.internal.m.b(this.f7184c));
        arrayList.add(new com.google.gson.internal.m.g(this.f7184c, z3));
        this.f7185d = new com.google.gson.internal.m.d(this.f7184c);
        arrayList.add(this.f7185d);
        arrayList.add(n.Z);
        arrayList.add(new i(this.f7184c, dVar2, dVar, this.f7185d));
        this.e = Collections.unmodifiableList(arrayList);
    }

    private static s<Number> a(LongSerializationPolicy longSerializationPolicy) {
        if (longSerializationPolicy == LongSerializationPolicy.DEFAULT) {
            return n.t;
        }
        return new c();
    }

    public k b(Object obj) {
        if (obj == null) {
            return l.f7293a;
        }
        return b(obj, obj.getClass());
    }

    public k b(Object obj, Type type) {
        com.google.gson.internal.m.f fVar = new com.google.gson.internal.m.f();
        a(obj, type, fVar);
        return fVar.Y();
    }

    private static s<AtomicLong> a(s<Number> sVar) {
        return new d(sVar).a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> s<T> a(com.google.gson.u.a<T> aVar) {
        s<T> sVar = (s<T>) this.f7183b.get(aVar == null ? C : aVar);
        if (sVar != null) {
            return sVar;
        }
        Map<com.google.gson.u.a<?>, f<?>> map = this.f7182a.get();
        boolean z2 = false;
        if (map == null) {
            map = new HashMap<>();
            this.f7182a.set(map);
            z2 = true;
        }
        f<?> fVar = map.get(aVar);
        if (fVar != null) {
            return fVar;
        }
        try {
            f<?> fVar2 = new f<>();
            map.put(aVar, fVar2);
            for (t tVar : this.e) {
                s sVar2 = (s<T>) tVar.a(this, aVar);
                if (sVar2 != null) {
                    fVar2.a((s<?>) sVar2);
                    this.f7183b.put(aVar, sVar2);
                    return sVar2;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.5) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z2) {
                this.f7182a.remove();
            }
        }
    }

    public <T> s<T> a(t tVar, com.google.gson.u.a<T> aVar) {
        if (!this.e.contains(tVar)) {
            tVar = this.f7185d;
        }
        boolean z2 = false;
        for (t tVar2 : this.e) {
            if (z2) {
                s<T> a2 = tVar2.a(this, aVar);
                if (a2 != null) {
                    return a2;
                }
            } else if (tVar2 == tVar) {
                z2 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public <T> s<T> a(Class<T> cls) {
        return a((com.google.gson.u.a) com.google.gson.u.a.b((Class) cls));
    }

    public String a(Object obj) {
        if (obj == null) {
            return a((k) l.f7293a);
        }
        return a(obj, obj.getClass());
    }

    public String a(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        a(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void a(Object obj, Appendable appendable) throws JsonIOException {
        if (obj != null) {
            a(obj, obj.getClass(), appendable);
        } else {
            a((k) l.f7293a, appendable);
        }
    }

    public void a(Object obj, Type type, Appendable appendable) throws JsonIOException {
        try {
            a(obj, type, a(com.google.gson.internal.k.a(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public void a(Object obj, Type type, com.google.gson.stream.c cVar) throws JsonIOException {
        s a2 = a((com.google.gson.u.a) com.google.gson.u.a.b(type));
        boolean W = cVar.W();
        cVar.d(true);
        boolean V = cVar.V();
        cVar.c(this.l);
        boolean U = cVar.U();
        cVar.e(this.i);
        try {
            try {
                a2.a(cVar, (com.google.gson.stream.c) obj);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            cVar.d(W);
            cVar.c(V);
            cVar.e(U);
        }
    }

    public String a(k kVar) {
        StringWriter stringWriter = new StringWriter();
        a(kVar, (Appendable) stringWriter);
        return stringWriter.toString();
    }

    public void a(k kVar, Appendable appendable) throws JsonIOException {
        try {
            a(kVar, a(com.google.gson.internal.k.a(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    public com.google.gson.stream.c a(Writer writer) throws IOException {
        if (this.k) {
            writer.write(D);
        }
        com.google.gson.stream.c cVar = new com.google.gson.stream.c(writer);
        if (this.m) {
            cVar.g("  ");
        }
        cVar.e(this.i);
        return cVar;
    }

    public com.google.gson.stream.a a(Reader reader) {
        com.google.gson.stream.a aVar = new com.google.gson.stream.a(reader);
        aVar.c(this.n);
        return aVar;
    }

    public void a(k kVar, com.google.gson.stream.c cVar) throws JsonIOException {
        boolean W = cVar.W();
        cVar.d(true);
        boolean V = cVar.V();
        cVar.c(this.l);
        boolean U = cVar.U();
        cVar.e(this.i);
        try {
            try {
                com.google.gson.internal.k.a(kVar, cVar);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            cVar.d(W);
            cVar.c(V);
            cVar.e(U);
        }
    }

    public <T> T a(String str, Class<T> cls) throws JsonSyntaxException {
        return (T) com.google.gson.internal.j.b((Class) cls).cast(a(str, (Type) cls));
    }

    public <T> T a(String str, Type type) throws JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return (T) a((Reader) new StringReader(str), type);
    }

    public <T> T a(Reader reader, Class<T> cls) throws JsonSyntaxException, JsonIOException {
        com.google.gson.stream.a a2 = a(reader);
        Object a3 = a(a2, (Type) cls);
        a(a3, a2);
        return (T) com.google.gson.internal.j.b((Class) cls).cast(a3);
    }

    public <T> T a(Reader reader, Type type) throws JsonIOException, JsonSyntaxException {
        com.google.gson.stream.a a2 = a(reader);
        T t = (T) a(a2, type);
        a(t, a2);
        return t;
    }

    private static void a(Object obj, com.google.gson.stream.a aVar) {
        if (obj != null) {
            try {
                if (aVar.f0() != JsonToken.END_DOCUMENT) {
                    throw new JsonIOException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e) {
                throw new JsonSyntaxException(e);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            }
        }
    }

    public <T> T a(com.google.gson.stream.a aVar, Type type) throws JsonIOException, JsonSyntaxException {
        boolean W = aVar.W();
        boolean z2 = true;
        aVar.c(true);
        try {
            try {
                try {
                    aVar.f0();
                    z2 = false;
                    T a2 = a((com.google.gson.u.a) com.google.gson.u.a.b(type)).a(aVar);
                    aVar.c(W);
                    return a2;
                } catch (IOException e) {
                    throw new JsonSyntaxException(e);
                } catch (IllegalStateException e2) {
                    throw new JsonSyntaxException(e2);
                }
            } catch (EOFException e3) {
                if (z2) {
                    aVar.c(W);
                    return null;
                }
                throw new JsonSyntaxException(e3);
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e4.getMessage(), e4);
            }
        } catch (Throwable th) {
            aVar.c(W);
            throw th;
        }
    }

    public <T> T a(k kVar, Class<T> cls) throws JsonSyntaxException {
        return (T) com.google.gson.internal.j.b((Class) cls).cast(a(kVar, (Type) cls));
    }

    public <T> T a(k kVar, Type type) throws JsonSyntaxException {
        if (kVar == null) {
            return null;
        }
        return (T) a((com.google.gson.stream.a) new com.google.gson.internal.m.e(kVar), type);
    }
}
