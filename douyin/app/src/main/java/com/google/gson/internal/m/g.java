package com.google.gson.internal.m;

import com.google.gson.JsonSyntaxException;
import com.google.gson.e;
import com.google.gson.internal.b;
import com.google.gson.internal.c;
import com.google.gson.internal.h;
import com.google.gson.k;
import com.google.gson.o;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import com.google.gson.t;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: MapTypeAdapterFactory.java */
/* loaded from: classes.dex */
public final class g implements t {
    private final c o0;
    final boolean p0;

    /* compiled from: MapTypeAdapterFactory.java */
    /* loaded from: classes.dex */
    private final class a<K, V> extends s<Map<K, V>> {

        /* renamed from: a  reason: collision with root package name */
        private final s<K> f7247a;

        /* renamed from: b  reason: collision with root package name */
        private final s<V> f7248b;

        /* renamed from: c  reason: collision with root package name */
        private final h<? extends Map<K, V>> f7249c;

        public a(e eVar, Type type, s<K> sVar, Type type2, s<V> sVar2, h<? extends Map<K, V>> hVar) {
            this.f7247a = new m(eVar, sVar, type);
            this.f7248b = new m(eVar, sVar2, type2);
            this.f7249c = hVar;
        }

        private String b(k kVar) {
            if (kVar.v()) {
                o n = kVar.n();
                if (n.x()) {
                    return String.valueOf(n.p());
                }
                if (n.w()) {
                    return Boolean.toString(n.d());
                }
                if (n.y()) {
                    return n.r();
                }
                throw new AssertionError();
            } else if (kVar.t()) {
                return "null";
            } else {
                throw new AssertionError();
            }
        }

        @Override // com.google.gson.s
        public /* bridge */ /* synthetic */ void a(com.google.gson.stream.c cVar, Object obj) throws IOException {
            a(cVar, (Map) ((Map) obj));
        }

        @Override // com.google.gson.s
        public Map<K, V> a(com.google.gson.stream.a aVar) throws IOException {
            JsonToken f0 = aVar.f0();
            if (f0 == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            Map<K, V> map = (Map) this.f7249c.a();
            if (f0 == JsonToken.BEGIN_ARRAY) {
                aVar.Q();
                while (aVar.V()) {
                    aVar.Q();
                    K a2 = this.f7247a.a(aVar);
                    if (map.put(a2, this.f7248b.a(aVar)) == null) {
                        aVar.T();
                    } else {
                        throw new JsonSyntaxException("duplicate key: " + a2);
                    }
                }
                aVar.T();
            } else {
                aVar.R();
                while (aVar.V()) {
                    com.google.gson.internal.g.f7232a.a(aVar);
                    K a3 = this.f7247a.a(aVar);
                    if (map.put(a3, this.f7248b.a(aVar)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + a3);
                    }
                }
                aVar.U();
            }
            return map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(com.google.gson.stream.c cVar, Map<K, V> map) throws IOException {
            if (map == null) {
                cVar.X();
            } else if (!g.this.p0) {
                cVar.R();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.f(String.valueOf(entry.getKey()));
                    this.f7248b.a(cVar, (com.google.gson.stream.c) entry.getValue());
                }
                cVar.T();
            } else {
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i = 0;
                boolean z = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    k b2 = this.f7247a.b(entry2.getKey());
                    arrayList.add(b2);
                    arrayList2.add(entry2.getValue());
                    z |= b2.s() || b2.u();
                }
                if (z) {
                    cVar.Q();
                    int size = arrayList.size();
                    while (i < size) {
                        cVar.Q();
                        com.google.gson.internal.k.a((k) arrayList.get(i), cVar);
                        this.f7248b.a(cVar, (com.google.gson.stream.c) arrayList2.get(i));
                        cVar.S();
                        i++;
                    }
                    cVar.S();
                    return;
                }
                cVar.R();
                int size2 = arrayList.size();
                while (i < size2) {
                    cVar.f(b((k) arrayList.get(i)));
                    this.f7248b.a(cVar, (com.google.gson.stream.c) arrayList2.get(i));
                    i++;
                }
                cVar.T();
            }
        }
    }

    public g(c cVar, boolean z) {
        this.o0 = cVar;
        this.p0 = z;
    }

    @Override // com.google.gson.t
    public <T> s<T> a(e eVar, com.google.gson.u.a<T> aVar) {
        Type b2 = aVar.b();
        if (!Map.class.isAssignableFrom(aVar.a())) {
            return null;
        }
        Type[] b3 = b.b(b2, b.e(b2));
        return new a(eVar, b3[0], a(eVar, b3[0]), b3[1], eVar.a((com.google.gson.u.a) com.google.gson.u.a.b(b3[1])), this.o0.a(aVar));
    }

    private s<?> a(e eVar, Type type) {
        if (type == Boolean.TYPE || type == Boolean.class) {
            return n.f;
        }
        return eVar.a((com.google.gson.u.a) com.google.gson.u.a.b(type));
    }
}
