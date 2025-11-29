package b.b.b;

import b.b.b.w.g;
import b.b.b.w.o;
import b.b.b.w.z.b;
import b.b.b.w.z.d;
import b.b.b.w.z.h;
import b.b.b.w.z.j;
import b.b.b.w.z.k;
import b.b.b.w.z.l;
import b.b.b.w.z.n;
import b.b.b.w.z.p;
import b.b.b.y.c;
import java.io.IOException;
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
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: c  reason: collision with root package name */
    public final List<u> f2422c;

    /* renamed from: d  reason: collision with root package name */
    public final g f2423d;

    /* renamed from: a  reason: collision with root package name */
    public final ThreadLocal<Map<b.b.b.x.a<?>, a<?>>> f2420a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    public final Map<b.b.b.x.a<?>, t<?>> f2421b = Collections.synchronizedMap(new HashMap());

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2424e = true;

    /* loaded from: classes.dex */
    public static class a<T> extends t<T> {

        /* renamed from: a  reason: collision with root package name */
        public t<T> f2425a;

        @Override // b.b.b.t
        public T a(b.b.b.y.a aVar) {
            t<T> tVar = this.f2425a;
            if (tVar != null) {
                return tVar.a(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // b.b.b.t
        public void b(c cVar, T t) {
            t<T> tVar = this.f2425a;
            if (tVar != null) {
                tVar.b(cVar, t);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public i() {
        o oVar = o.f2449d;
        c cVar = c.f2412b;
        Map emptyMap = Collections.emptyMap();
        List emptyList = Collections.emptyList();
        g gVar = new g(emptyMap);
        this.f2423d = gVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(n.Y);
        arrayList.add(h.f2500b);
        arrayList.add(oVar);
        arrayList.addAll(emptyList);
        arrayList.add(n.D);
        arrayList.add(n.m);
        arrayList.add(n.f2527g);
        arrayList.add(n.i);
        arrayList.add(n.k);
        t<Number> tVar = n.t;
        arrayList.add(new p(Long.TYPE, Long.class, tVar));
        arrayList.add(new p(Double.TYPE, Double.class, new e(this)));
        arrayList.add(new p(Float.TYPE, Float.class, new f(this)));
        arrayList.add(n.x);
        arrayList.add(n.o);
        arrayList.add(n.q);
        arrayList.add(new b.b.b.w.z.o(AtomicLong.class, new s(new g(tVar))));
        arrayList.add(new b.b.b.w.z.o(AtomicLongArray.class, new s(new h(tVar))));
        arrayList.add(n.s);
        arrayList.add(n.z);
        arrayList.add(n.F);
        arrayList.add(n.H);
        arrayList.add(new b.b.b.w.z.o(BigDecimal.class, n.B));
        arrayList.add(new b.b.b.w.z.o(BigInteger.class, n.C));
        arrayList.add(n.J);
        arrayList.add(n.L);
        arrayList.add(n.P);
        arrayList.add(n.R);
        arrayList.add(n.W);
        arrayList.add(n.N);
        arrayList.add(n.f2524d);
        arrayList.add(b.b.b.w.z.c.f2490c);
        arrayList.add(n.U);
        arrayList.add(l.f2516b);
        arrayList.add(k.f2514b);
        arrayList.add(n.S);
        arrayList.add(b.b.b.w.z.a.f2484c);
        arrayList.add(n.f2522b);
        arrayList.add(new b(gVar));
        arrayList.add(new b.b.b.w.z.g(gVar, false));
        arrayList.add(new d(gVar));
        arrayList.add(n.Z);
        arrayList.add(new j(gVar, cVar, oVar));
        this.f2422c = Collections.unmodifiableList(arrayList);
    }

    public static void a(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> T b(java.lang.String r5, java.lang.Class<T> r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L_0x0004
            goto L_0x0060
        L_0x0004:
            java.io.StringReader r1 = new java.io.StringReader
            r1.<init>(r5)
            b.b.b.y.a r5 = new b.b.b.y.a
            r5.<init>(r1)
            r1 = 0
            r5.f2548c = r1
            r2 = 1
            r5.f2548c = r2
            r5.T()     // Catch: all -> 0x0028, IOException -> 0x002a, IllegalStateException -> 0x0031, EOFException -> 0x0038
            b.b.b.x.a r2 = new b.b.b.x.a     // Catch: EOFException -> 0x0025, all -> 0x0028, IOException -> 0x002a, IllegalStateException -> 0x0031
            r2.<init>(r6)     // Catch: EOFException -> 0x0025, all -> 0x0028, IOException -> 0x002a, IllegalStateException -> 0x0031
            b.b.b.t r2 = r4.c(r2)     // Catch: EOFException -> 0x0025, all -> 0x0028, IOException -> 0x002a, IllegalStateException -> 0x0031
            java.lang.Object r0 = r2.a(r5)     // Catch: EOFException -> 0x0025, all -> 0x0028, IOException -> 0x002a, IllegalStateException -> 0x0031
            goto L_0x003d
        L_0x0025:
            r2 = move-exception
            r3 = 0
            goto L_0x003b
        L_0x0028:
            r6 = move-exception
            goto L_0x0077
        L_0x002a:
            r6 = move-exception
            b.b.b.r r0 = new b.b.b.r     // Catch: all -> 0x0028
            r0.<init>(r6)     // Catch: all -> 0x0028
            throw r0     // Catch: all -> 0x0028
        L_0x0031:
            r6 = move-exception
            b.b.b.r r0 = new b.b.b.r     // Catch: all -> 0x0028
            r0.<init>(r6)     // Catch: all -> 0x0028
            throw r0     // Catch: all -> 0x0028
        L_0x0038:
            r3 = move-exception
            r2 = r3
            r3 = 1
        L_0x003b:
            if (r3 == 0) goto L_0x0071
        L_0x003d:
            r5.f2548c = r1
            if (r0 == 0) goto L_0x0060
            b.b.b.y.b r5 = r5.T()     // Catch: IOException -> 0x0052, d -> 0x0059
            b.b.b.y.b r1 = b.b.b.y.b.END_DOCUMENT     // Catch: IOException -> 0x0052, d -> 0x0059
            if (r5 != r1) goto L_0x004a
            goto L_0x0060
        L_0x004a:
            b.b.b.m r5 = new b.b.b.m     // Catch: IOException -> 0x0052, d -> 0x0059
            java.lang.String r6 = "JSON document was not fully consumed."
            r5.<init>(r6)     // Catch: IOException -> 0x0052, d -> 0x0059
            throw r5     // Catch: IOException -> 0x0052, d -> 0x0059
        L_0x0052:
            r5 = move-exception
            b.b.b.m r6 = new b.b.b.m
            r6.<init>(r5)
            throw r6
        L_0x0059:
            r5 = move-exception
            b.b.b.r r6 = new b.b.b.r
            r6.<init>(r5)
            throw r6
        L_0x0060:
            java.util.Map<java.lang.Class<?>, java.lang.Class<?>> r5 = b.b.b.w.t.f2478a
            java.lang.Object r5 = r5.get(r6)
            java.lang.Class r5 = (java.lang.Class) r5
            if (r5 != 0) goto L_0x006b
            goto L_0x006c
        L_0x006b:
            r6 = r5
        L_0x006c:
            java.lang.Object r5 = r6.cast(r0)
            return r5
        L_0x0071:
            b.b.b.r r6 = new b.b.b.r     // Catch: all -> 0x0028
            r6.<init>(r2)     // Catch: all -> 0x0028
            throw r6     // Catch: all -> 0x0028
        L_0x0077:
            r5.f2548c = r1
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.b.i.b(java.lang.String, java.lang.Class):java.lang.Object");
    }

    public <T> t<T> c(b.b.b.x.a<T> aVar) {
        t<T> tVar = (t<T>) this.f2421b.get(aVar);
        if (tVar != null) {
            return tVar;
        }
        Map<b.b.b.x.a<?>, a<?>> map = this.f2420a.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.f2420a.set(map);
            z = true;
        }
        a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            a<?> aVar3 = new a<>();
            map.put(aVar, aVar3);
            for (u uVar : this.f2422c) {
                t<T> a2 = uVar.a(this, aVar);
                if (a2 != null) {
                    if (aVar3.f2425a == null) {
                        aVar3.f2425a = a2;
                        this.f2421b.put(aVar, a2);
                        return a2;
                    }
                    throw new AssertionError();
                }
            }
            throw new IllegalArgumentException("GSON cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z) {
                this.f2420a.remove();
            }
        }
    }

    public c d(Writer writer) {
        c cVar = new c(writer);
        cVar.j = false;
        return cVar;
    }

    public String e(Object obj) {
        if (obj == null) {
            l lVar = n.f2427a;
            StringWriter stringWriter = new StringWriter();
            try {
                f(lVar, d(stringWriter));
                return stringWriter.toString();
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } else {
            Type type = obj.getClass();
            StringWriter stringWriter2 = new StringWriter();
            try {
                g(obj, type, d(stringWriter2));
                return stringWriter2.toString();
            } catch (IOException e3) {
                throw new m(e3);
            }
        }
    }

    public void f(l lVar, c cVar) {
        boolean z = cVar.f2564g;
        cVar.f2564g = true;
        boolean z2 = cVar.h;
        cVar.h = this.f2424e;
        boolean z3 = cVar.j;
        cVar.j = false;
        try {
            try {
                n.X.b(cVar, lVar);
            } catch (IOException e2) {
                throw new m(e2);
            }
        } finally {
            cVar.f2564g = z;
            cVar.h = z2;
            cVar.j = z3;
        }
    }

    public void g(Object obj, Type type, c cVar) {
        t c2 = c(new b.b.b.x.a(type));
        boolean z = cVar.f2564g;
        cVar.f2564g = true;
        boolean z2 = cVar.h;
        cVar.h = this.f2424e;
        boolean z3 = cVar.j;
        cVar.j = false;
        try {
            try {
                c2.b(cVar, obj);
            } catch (IOException e2) {
                throw new m(e2);
            }
        } finally {
            cVar.f2564g = z;
            cVar.h = z2;
            cVar.j = z3;
        }
    }

    public String toString() {
        return "{serializeNulls:falsefactories:" + this.f2422c + ",instanceCreators:" + this.f2423d + "}";
    }
}
