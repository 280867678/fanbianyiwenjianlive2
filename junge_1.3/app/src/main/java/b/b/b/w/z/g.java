package b.b.b.w.z;

import b.b.b.i;
import b.b.b.k;
import b.b.b.l;
import b.b.b.m;
import b.b.b.n;
import b.b.b.o;
import b.b.b.q;
import b.b.b.r;
import b.b.b.t;
import b.b.b.u;
import b.b.b.w.p;
import b.b.b.w.s;
import b.b.b.y.a;
import b.b.b.y.b;
import b.b.b.y.c;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes.dex */
public final class g implements u {

    /* renamed from: b  reason: collision with root package name */
    public final b.b.b.w.g f2494b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f2495c;

    /* loaded from: classes.dex */
    public final class a<K, V> extends t<Map<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        public final t<K> f2496a;

        /* renamed from: b  reason: collision with root package name */
        public final t<V> f2497b;

        /* renamed from: c  reason: collision with root package name */
        public final s<? extends Map<K, V>> f2498c;

        public a(i iVar, Type type, t<K> tVar, Type type2, t<V> tVar2, s<? extends Map<K, V>> sVar) {
            this.f2496a = new m(iVar, tVar, type);
            this.f2497b = new m(iVar, tVar2, type2);
            this.f2498c = sVar;
        }

        @Override // b.b.b.t
        public Object a(b.b.b.y.a aVar) {
            int i;
            b T = aVar.T();
            if (T == b.NULL) {
                aVar.P();
                return null;
            }
            Map map = (Map) this.f2498c.a();
            if (T == b.BEGIN_ARRAY) {
                aVar.y();
                while (aVar.H()) {
                    aVar.y();
                    K a2 = this.f2496a.a(aVar);
                    if (map.put(a2, this.f2497b.a(aVar)) == null) {
                        aVar.C();
                    } else {
                        throw new r("duplicate key: " + a2);
                    }
                }
                aVar.C();
            } else {
                aVar.z();
                while (aVar.H()) {
                    ((a.C0053a) p.f2458a).getClass();
                    if (!(aVar instanceof e)) {
                        int i2 = aVar.i;
                        if (i2 == 0) {
                            i2 = aVar.B();
                        }
                        if (i2 == 13) {
                            i = 9;
                        } else if (i2 == 12) {
                            i = 8;
                        } else if (i2 == 14) {
                            i = 10;
                        } else {
                            StringBuilder i3 = b.a.a.a.a.i("Expected a name but was ");
                            i3.append(aVar.T());
                            i3.append(" ");
                            i3.append(" at line ");
                            i3.append(aVar.f2552g + 1);
                            i3.append(" column ");
                            i3.append(aVar.F());
                            i3.append(" path ");
                            i3.append(aVar.G());
                            throw new IllegalStateException(i3.toString());
                        }
                        aVar.i = i;
                        K a3 = this.f2496a.a(aVar);
                        if (map.put(a3, this.f2497b.a(aVar)) != null) {
                            throw new r("duplicate key: " + a3);
                        }
                    } else {
                        e eVar = (e) aVar;
                        throw null;
                    }
                }
                aVar.D();
            }
            return map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // b.b.b.t
        public void b(c cVar, Object obj) {
            String str;
            Map map = (Map) obj;
            if (map == null) {
                cVar.G();
                return;
            }
            if (!g.this.f2495c) {
                cVar.A();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.E(String.valueOf(entry.getKey()));
                    this.f2497b.b(cVar, entry.getValue());
                }
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    t<K> tVar = this.f2496a;
                    K key = entry2.getKey();
                    tVar.getClass();
                    try {
                        f fVar = new f();
                        tVar.b(fVar, key);
                        if (fVar.m.isEmpty()) {
                            l lVar = fVar.o;
                            arrayList.add(lVar);
                            arrayList2.add(entry2.getValue());
                            lVar.getClass();
                            z |= (lVar instanceof k) || (lVar instanceof o);
                        } else {
                            throw new IllegalStateException("Expected one JSON element but was " + fVar.m);
                        }
                    } catch (IOException e2) {
                        throw new m(e2);
                    }
                }
                if (z) {
                    cVar.z();
                    while (i < arrayList.size()) {
                        cVar.z();
                        b.b.a.a.a.X((l) arrayList.get(i), cVar);
                        this.f2497b.b(cVar, arrayList2.get(i));
                        cVar.C();
                        i++;
                    }
                    cVar.C();
                    return;
                }
                cVar.A();
                while (i < arrayList.size()) {
                    l lVar2 = (l) arrayList.get(i);
                    lVar2.getClass();
                    boolean z2 = lVar2 instanceof q;
                    if (z2) {
                        if (z2) {
                            q qVar = (q) lVar2;
                            Object obj2 = qVar.f2430a;
                            if (obj2 instanceof Number) {
                                str = String.valueOf(qVar.b());
                            } else if (obj2 instanceof Boolean) {
                                str = Boolean.toString(qVar.a());
                            } else if (obj2 instanceof String) {
                                str = qVar.c();
                            } else {
                                throw new AssertionError();
                            }
                        } else {
                            throw new IllegalStateException("This is not a JSON Primitive.");
                        }
                    } else if (lVar2 instanceof n) {
                        str = "null";
                    } else {
                        throw new AssertionError();
                    }
                    cVar.E(str);
                    this.f2497b.b(cVar, arrayList2.get(i));
                    i++;
                }
            }
            cVar.D();
        }
    }

    public g(b.b.b.w.g gVar, boolean z) {
        this.f2494b = gVar;
        this.f2495c = z;
    }

    @Override // b.b.b.u
    public <T> t<T> a(i iVar, b.b.b.x.a<T> aVar) {
        Type[] typeArr;
        Type type = aVar.f2545b;
        if (!Map.class.isAssignableFrom(aVar.f2544a)) {
            return null;
        }
        Class<?> e2 = b.b.b.w.a.e(type);
        if (type == Properties.class) {
            typeArr = new Type[]{String.class, String.class};
        } else {
            b.b.a.a.a.h(Map.class.isAssignableFrom(e2));
            Type f2 = b.b.b.w.a.f(type, e2, b.b.b.w.a.d(type, e2, Map.class));
            typeArr = f2 instanceof ParameterizedType ? ((ParameterizedType) f2).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type2 = typeArr[0];
        return new a(iVar, typeArr[0], (type2 == Boolean.TYPE || type2 == Boolean.class) ? n.f2526f : iVar.c(new b.b.b.x.a<>(type2)), typeArr[1], iVar.c(new b.b.b.x.a<>(typeArr[1])), this.f2494b.a(aVar));
    }
}
