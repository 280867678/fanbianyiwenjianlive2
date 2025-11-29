package com.google.gson.internal.p240a;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.p242b.ReflectionAccessor;
import com.google.gson.p239a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.gson.internal.a.i */
/* loaded from: classes2.dex */
public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    private final ConstructorConstructor f25413a;

    /* renamed from: b */
    private final FieldNamingStrategy f25414b;

    /* renamed from: c */
    private final Excluder f25415c;

    /* renamed from: d */
    private final JsonAdapterAnnotationTypeAdapterFactory f25416d;

    /* renamed from: e */
    private final ReflectionAccessor f25417e = ReflectionAccessor.m16182a();

    public ReflectiveTypeAdapterFactory(ConstructorConstructor cVar, FieldNamingStrategy dVar, Excluder dVar2, JsonAdapterAnnotationTypeAdapterFactory dVar3) {
        this.f25413a = cVar;
        this.f25414b = dVar;
        this.f25415c = dVar2;
        this.f25416d = dVar3;
    }

    /* renamed from: a */
    public boolean m16283a(Field field, boolean z) {
        return m16282a(field, z, this.f25415c);
    }

    /* renamed from: a */
    static boolean m16282a(Field field, boolean z, Excluder dVar) {
        return !dVar.m16166a(field.getType(), z) && !dVar.m16165a(field, z);
    }

    /* renamed from: a */
    private List<String> m16284a(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            return Collections.singletonList(this.f25414b.mo16438a(field));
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

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
        Class<? super T> a = aVar.m16464a();
        if (!Object.class.isAssignableFrom(a)) {
            return null;
        }
        return new C4546a(this.f25413a.m16177a(aVar), m16286a(eVar, (TypeToken<?>) aVar, (Class<?>) a));
    }

    /* renamed from: a */
    private AbstractC4547b m16285a(final Gson eVar, final Field field, String str, final TypeToken<?> aVar, boolean z, boolean z2) {
        final boolean a = Primitives.m16143a((Type) aVar.m16464a());
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        final TypeAdapter<?> a2 = jsonAdapter != null ? this.f25416d.m16300a(this.f25413a, eVar, aVar, jsonAdapter) : null;
        final boolean z3 = a2 != null;
        if (a2 == null) {
            a2 = eVar.m16434a((TypeToken) aVar);
        }
        return new AbstractC4547b(str, z, z2) { // from class: com.google.gson.internal.a.i.1
            @Override // com.google.gson.internal.p240a.ReflectiveTypeAdapterFactory.AbstractC4547b
            /* renamed from: a */
            void mo16280a(JsonWriter cVar, Object obj) throws IOException, IllegalAccessException {
                (z3 ? a2 : new TypeAdapterRuntimeTypeWrapper(eVar, a2, aVar.m16454b())).mo12166a(cVar, (JsonWriter) field.get(obj));
            }

            @Override // com.google.gson.internal.p240a.ReflectiveTypeAdapterFactory.AbstractC4547b
            /* renamed from: a */
            void mo16281a(JsonReader aVar2, Object obj) throws IOException, IllegalAccessException {
                Object b = a2.mo12164b(aVar2);
                if (b != null || !a) {
                    field.set(obj, b);
                }
            }

            @Override // com.google.gson.internal.p240a.ReflectiveTypeAdapterFactory.AbstractC4547b
            /* renamed from: a */
            public boolean mo16279a(Object obj) throws IOException, IllegalAccessException {
                return this.f25428i && field.get(obj) != obj;
            }
        };
    }

    /* renamed from: a */
    private Map<String, AbstractC4547b> m16286a(Gson eVar, TypeToken<?> aVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type b = aVar.m16454b();
        TypeToken<?> aVar2 = aVar;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean a = m16283a(field, true);
                boolean a2 = m16283a(field, z);
                if (a || a2) {
                    this.f25417e.mo16181a(field);
                    Type a3 = C$Gson$Types.m16198a(aVar2.m16454b(), cls2, field.getGenericType());
                    List<String> a4 = m16284a(field);
                    AbstractC4547b bVar = null;
                    int size = a4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        String str = a4.get(i2);
                        if (i2 != 0) {
                            a = false;
                        }
                        bVar = (AbstractC4547b) linkedHashMap.put(str, m16285a(eVar, field, str, TypeToken.m16452b(a3), a, a2));
                        if (bVar != null) {
                            bVar = bVar;
                        }
                        i2++;
                        a = a;
                        a4 = a4;
                        size = size;
                        field = field;
                    }
                    if (bVar != null) {
                        throw new IllegalArgumentException(b + " declares multiple JSON fields named " + bVar.f25427h);
                    }
                }
                i++;
                z = false;
            }
            aVar2 = TypeToken.m16452b(C$Gson$Types.m16198a(aVar2.m16454b(), cls2, cls2.getGenericSuperclass()));
            cls2 = aVar2.m16464a();
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: com.google.gson.internal.a.i$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC4547b {

        /* renamed from: h */
        final String f25427h;

        /* renamed from: i */
        final boolean f25428i;

        /* renamed from: j */
        final boolean f25429j;

        /* renamed from: a */
        abstract void mo16281a(JsonReader aVar, Object obj) throws IOException, IllegalAccessException;

        /* renamed from: a */
        abstract void mo16280a(JsonWriter cVar, Object obj) throws IOException, IllegalAccessException;

        /* renamed from: a */
        abstract boolean mo16279a(Object obj) throws IOException, IllegalAccessException;

        protected AbstractC4547b(String str, boolean z, boolean z2) {
            this.f25427h = str;
            this.f25428i = z;
            this.f25429j = z2;
        }
    }

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: com.google.gson.internal.a.i$a */
    /* loaded from: classes2.dex */
    public static final class C4546a<T> extends TypeAdapter<T> {

        /* renamed from: a */
        private final ObjectConstructor<T> f25425a;

        /* renamed from: b */
        private final Map<String, AbstractC4547b> f25426b;

        C4546a(ObjectConstructor<T> hVar, Map<String, AbstractC4547b> map) {
            this.f25425a = hVar;
            this.f25426b = map;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public T mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            T a = this.f25425a.mo16150a();
            try {
                aVar.mo16062c();
                while (aVar.mo16059e()) {
                    AbstractC4547b bVar = this.f25426b.get(aVar.mo16057g());
                    if (bVar != null && bVar.f25429j) {
                        bVar.mo16281a(aVar, a);
                    }
                    aVar.mo16050n();
                }
                aVar.mo16060d();
                return a;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public void mo12166a(JsonWriter cVar, T t) throws IOException {
            if (t == null) {
                cVar.mo16014f();
                return;
            }
            cVar.mo16019d();
            try {
                for (AbstractC4547b bVar : this.f25426b.values()) {
                    if (bVar.mo16279a(t)) {
                        cVar.mo16028a(bVar.f25427h);
                        bVar.mo16280a(cVar, t);
                    }
                }
                cVar.mo16016e();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }
}
