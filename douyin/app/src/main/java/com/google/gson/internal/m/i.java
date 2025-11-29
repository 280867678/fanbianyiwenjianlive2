package com.google.gson.internal.m;

import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.d;
import com.google.gson.e;
import com.google.gson.internal.h;
import com.google.gson.internal.j;
import com.google.gson.s;
import com.google.gson.stream.JsonToken;
import com.google.gson.t;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ReflectiveTypeAdapterFactory.java */
/* loaded from: classes.dex */
public final class i implements t {
    private final com.google.gson.internal.c o0;
    private final d p0;
    private final com.google.gson.internal.d q0;
    private final d r0;
    private final com.google.gson.internal.n.b s0 = com.google.gson.internal.n.b.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final String f7257a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f7258b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f7259c;

        protected c(String str, boolean z, boolean z2) {
            this.f7257a = str;
            this.f7258b = z;
            this.f7259c = z2;
        }

        abstract void a(com.google.gson.stream.a aVar, Object obj) throws IOException, IllegalAccessException;

        abstract void a(com.google.gson.stream.c cVar, Object obj) throws IOException, IllegalAccessException;

        abstract boolean a(Object obj) throws IOException, IllegalAccessException;
    }

    public i(com.google.gson.internal.c cVar, d dVar, com.google.gson.internal.d dVar2, d dVar3) {
        this.o0 = cVar;
        this.p0 = dVar;
        this.q0 = dVar2;
        this.r0 = dVar3;
    }

    public boolean a(Field field, boolean z) {
        return a(field, z, this.q0);
    }

    static boolean a(Field field, boolean z, com.google.gson.internal.d dVar) {
        return !dVar.a(field.getType(), z) && !dVar.a(field, z);
    }

    private List<String> a(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            return Collections.singletonList(this.p0.a(field));
        }
        String value = serializedName.value();
        String[] alternate = serializedName.alternate();
        if (alternate.length == 0) {
            return Collections.singletonList(value);
        }
        ArrayList arrayList = new ArrayList(alternate.length + 1);
        arrayList.add(value);
        for (String str : alternate) {
            arrayList.add(str);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* loaded from: classes.dex */
    public class a extends c {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Field f7254d;
        final /* synthetic */ boolean e;
        final /* synthetic */ s f;
        final /* synthetic */ e g;
        final /* synthetic */ com.google.gson.u.a h;
        final /* synthetic */ boolean i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, boolean z, boolean z2, Field field, boolean z3, s sVar, e eVar, com.google.gson.u.a aVar, boolean z4) {
            super(str, z, z2);
            this.f7254d = field;
            this.e = z3;
            this.f = sVar;
            this.g = eVar;
            this.h = aVar;
            this.i = z4;
        }

        @Override // com.google.gson.internal.m.i.c
        void a(com.google.gson.stream.c cVar, Object obj) throws IOException, IllegalAccessException {
            (this.e ? this.f : new m(this.g, this.f, this.h.b())).a(cVar, (com.google.gson.stream.c) this.f7254d.get(obj));
        }

        @Override // com.google.gson.internal.m.i.c
        void a(com.google.gson.stream.a aVar, Object obj) throws IOException, IllegalAccessException {
            Object a2 = this.f.a(aVar);
            if (a2 != null || !this.i) {
                this.f7254d.set(obj, a2);
            }
        }

        @Override // com.google.gson.internal.m.i.c
        public boolean a(Object obj) throws IOException, IllegalAccessException {
            return this.f7258b && this.f7254d.get(obj) != obj;
        }
    }

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* loaded from: classes.dex */
    public static final class b<T> extends s<T> {

        /* renamed from: a  reason: collision with root package name */
        private final h<T> f7255a;

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, c> f7256b;

        b(h<T> hVar, Map<String, c> map) {
            this.f7255a = hVar;
            this.f7256b = map;
        }

        @Override // com.google.gson.s
        public T a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            T a2 = this.f7255a.a();
            try {
                aVar.R();
                while (aVar.V()) {
                    c cVar = this.f7256b.get(aVar.c0());
                    if (cVar != null && cVar.f7259c) {
                        cVar.a(aVar, a2);
                    }
                    aVar.g0();
                }
                aVar.U();
                return a2;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.s
        public void a(com.google.gson.stream.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.X();
                return;
            }
            cVar.R();
            try {
                for (c cVar2 : this.f7256b.values()) {
                    if (cVar2.a(t)) {
                        cVar.f(cVar2.f7257a);
                        cVar2.a(cVar, t);
                    }
                }
                cVar.T();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    @Override // com.google.gson.t
    public <T> s<T> a(e eVar, com.google.gson.u.a<T> aVar) {
        Class<? super T> a2 = aVar.a();
        if (!Object.class.isAssignableFrom(a2)) {
            return null;
        }
        return new b(this.o0.a(aVar), a(eVar, (com.google.gson.u.a<?>) aVar, (Class<?>) a2));
    }

    private c a(e eVar, Field field, String str, com.google.gson.u.a<?> aVar, boolean z, boolean z2) {
        boolean a2 = j.a((Type) aVar.a());
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        s<?> a3 = jsonAdapter != null ? this.r0.a(this.o0, eVar, aVar, jsonAdapter) : null;
        boolean z3 = a3 != null;
        if (a3 == null) {
            a3 = eVar.a((com.google.gson.u.a) aVar);
        }
        return new a(str, z, z2, field, z3, a3, eVar, aVar, a2);
    }

    private Map<String, c> a(e eVar, com.google.gson.u.a<?> aVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type b2 = aVar.b();
        com.google.gson.u.a<?> aVar2 = aVar;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean a2 = a(field, true);
                boolean a3 = a(field, z);
                if (a2 || a3) {
                    this.s0.a(field);
                    Type a4 = com.google.gson.internal.b.a(aVar2.b(), cls2, field.getGenericType());
                    List<String> a5 = a(field);
                    c cVar = null;
                    int size = a5.size();
                    int i2 = 0;
                    while (i2 < size) {
                        String str = a5.get(i2);
                        if (i2 != 0) {
                            a2 = false;
                        }
                        cVar = (c) linkedHashMap.put(str, a(eVar, field, str, com.google.gson.u.a.b(a4), a2, a3));
                        if (cVar != null) {
                            cVar = cVar;
                        }
                        i2++;
                        a2 = a2;
                        a5 = a5;
                        size = size;
                        field = field;
                    }
                    if (cVar != null) {
                        throw new IllegalArgumentException(b2 + " declares multiple JSON fields named " + cVar.f7257a);
                    }
                }
                i++;
                z = false;
            }
            aVar2 = com.google.gson.u.a.b(com.google.gson.internal.b.a(aVar2.b(), cls2, cls2.getGenericSuperclass()));
            cls2 = aVar2.a();
        }
        return linkedHashMap;
    }
}
