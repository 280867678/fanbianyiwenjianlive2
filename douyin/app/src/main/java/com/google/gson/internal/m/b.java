package com.google.gson.internal.m;

import com.google.gson.e;
import com.google.gson.internal.c;
import com.google.gson.internal.h;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import com.google.gson.t;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;

/* compiled from: CollectionTypeAdapterFactory.java */
/* loaded from: classes.dex */
public final class b implements t {
    private final c o0;

    /* compiled from: CollectionTypeAdapterFactory.java */
    /* loaded from: classes.dex */
    private static final class a<E> extends s<Collection<E>> {

        /* renamed from: a  reason: collision with root package name */
        private final s<E> f7243a;

        /* renamed from: b  reason: collision with root package name */
        private final h<? extends Collection<E>> f7244b;

        public a(e eVar, Type type, s<E> sVar, h<? extends Collection<E>> hVar) {
            this.f7243a = new m(eVar, sVar, type);
            this.f7244b = hVar;
        }

        @Override // com.google.gson.s
        public /* bridge */ /* synthetic */ void a(com.google.gson.stream.c cVar, Object obj) throws IOException {
            a(cVar, (Collection) ((Collection) obj));
        }

        @Override // com.google.gson.s
        public Collection<E> a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            Collection<E> collection = (Collection) this.f7244b.a();
            aVar.Q();
            while (aVar.V()) {
                collection.add(this.f7243a.a(aVar));
            }
            aVar.T();
            return collection;
        }

        public void a(com.google.gson.stream.c cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.X();
                return;
            }
            cVar.Q();
            for (E e : collection) {
                this.f7243a.a(cVar, (com.google.gson.stream.c) e);
            }
            cVar.S();
        }
    }

    public b(c cVar) {
        this.o0 = cVar;
    }

    @Override // com.google.gson.t
    public <T> s<T> a(e eVar, com.google.gson.u.a<T> aVar) {
        Type b2 = aVar.b();
        Class<? super T> a2 = aVar.a();
        if (!Collection.class.isAssignableFrom(a2)) {
            return null;
        }
        Type a3 = com.google.gson.internal.b.a(b2, (Class<?>) a2);
        return new a(eVar, a3, eVar.a((com.google.gson.u.a) com.google.gson.u.a.b(a3)), this.o0.a(aVar));
    }
}
