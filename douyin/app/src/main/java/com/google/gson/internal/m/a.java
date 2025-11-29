package com.google.gson.internal.m;

import com.google.gson.e;
import com.google.gson.internal.b;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.c;
import com.google.gson.t;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* compiled from: ArrayTypeAdapter.java */
/* loaded from: classes.dex */
public final class a<E> extends s<Object> {

    /* renamed from: c  reason: collision with root package name */
    public static final t f7240c = new C0247a();

    /* renamed from: a  reason: collision with root package name */
    private final Class<E> f7241a;

    /* renamed from: b  reason: collision with root package name */
    private final s<E> f7242b;

    /* compiled from: ArrayTypeAdapter.java */
    /* renamed from: com.google.gson.internal.m.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0247a implements t {
        C0247a() {
        }

        @Override // com.google.gson.t
        public <T> s<T> a(e eVar, com.google.gson.u.a<T> aVar) {
            Type b2 = aVar.b();
            if (!(b2 instanceof GenericArrayType) && (!(b2 instanceof Class) || !((Class) b2).isArray())) {
                return null;
            }
            Type d2 = b.d(b2);
            return new a(eVar, eVar.a((com.google.gson.u.a) com.google.gson.u.a.b(d2)), b.e(d2));
        }
    }

    public a(e eVar, s<E> sVar, Class<E> cls) {
        this.f7242b = new m(eVar, sVar, cls);
        this.f7241a = cls;
    }

    @Override // com.google.gson.s
    public Object a(com.google.gson.stream.a aVar) throws IOException {
        if (aVar.f0() == JsonToken.NULL) {
            aVar.d0();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.Q();
        while (aVar.V()) {
            arrayList.add(this.f7242b.a(aVar));
        }
        aVar.T();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f7241a, size);
        for (int i = 0; i < size; i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.s
    public void a(c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.X();
            return;
        }
        cVar.Q();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f7242b.a(cVar, (c) Array.get(obj, i));
        }
        cVar.S();
    }
}
