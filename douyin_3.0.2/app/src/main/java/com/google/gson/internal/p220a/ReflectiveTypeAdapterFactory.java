package com.google.gson.internal.p220a;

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
import com.google.gson.internal.p222b.ReflectionAccessor;
import com.google.gson.p219a.TypeToken;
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
/* loaded from: classes.dex */
public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    private final ConstructorConstructor f23387a;

    /* renamed from: b */
    private final FieldNamingStrategy f23388b;

    /* renamed from: c */
    private final Excluder f23389c;

    /* renamed from: d */
    private final JsonAdapterAnnotationTypeAdapterFactory f23390d;

    /* renamed from: e */
    private final ReflectionAccessor f23391e = ReflectionAccessor.m13597a();

    public ReflectiveTypeAdapterFactory(ConstructorConstructor cVar, FieldNamingStrategy dVar, Excluder dVar2, JsonAdapterAnnotationTypeAdapterFactory dVar3) {
        this.f23387a = cVar;
        this.f23388b = dVar;
        this.f23389c = dVar2;
        this.f23390d = dVar3;
    }

    /* renamed from: a */
    public boolean m13698a(Field field, boolean z) {
        return m13697a(field, z, this.f23389c);
    }

    /* renamed from: a */
    static boolean m13697a(Field field, boolean z, Excluder dVar) {
        return !dVar.m13581a(field.getType(), z) && !dVar.m13580a(field, z);
    }

    /* renamed from: a */
    private List<String> m13699a(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            return Collections.singletonList(this.f23388b.mo13853a(field));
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
    public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
        Class<? super T> a = aVar.m13879a();
        if (!Object.class.isAssignableFrom(a)) {
            return null;
        }
        return new C4183a(this.f23387a.m13592a(aVar), m13701a(eVar, (TypeToken<?>) aVar, (Class<?>) a));
    }

    /* renamed from: a */
    private AbstractC4184b m13700a(final Gson eVar, final Field field, String str, final TypeToken<?> aVar, boolean z, boolean z2) {
        final boolean a = Primitives.m13558a((Type) aVar.m13879a());
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        final TypeAdapter<?> a2 = jsonAdapter != null ? this.f23390d.m13715a(this.f23387a, eVar, aVar, jsonAdapter) : null;
        final boolean z3 = a2 != null;
        if (a2 == null) {
            a2 = eVar.m13849a((TypeToken) aVar);
        }
        return new AbstractC4184b(str, z, z2) { // from class: com.google.gson.internal.a.i.1
            @Override // com.google.gson.internal.p220a.ReflectiveTypeAdapterFactory.AbstractC4184b
            /* renamed from: a */
            void mo13695a(JsonWriter cVar, Object obj) throws IOException, IllegalAccessException {
                (z3 ? a2 : new TypeAdapterRuntimeTypeWrapper(eVar, a2, aVar.m13869b())).mo9776a(cVar, (JsonWriter) field.get(obj));
            }

            @Override // com.google.gson.internal.p220a.ReflectiveTypeAdapterFactory.AbstractC4184b
            /* renamed from: a */
            void mo13696a(JsonReader aVar2, Object obj) throws IOException, IllegalAccessException {
                Object b = a2.mo9774b(aVar2);
                if (b != null || !a) {
                    field.set(obj, b);
                }
            }

            @Override // com.google.gson.internal.p220a.ReflectiveTypeAdapterFactory.AbstractC4184b
            /* renamed from: a */
            public boolean mo13694a(Object obj) throws IOException, IllegalAccessException {
                return this.f23402i && field.get(obj) != obj;
            }
        };
    }

    /* renamed from: a */
    private Map<String, AbstractC4184b> m13701a(Gson eVar, TypeToken<?> aVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type b = aVar.m13869b();
        TypeToken<?> aVar2 = aVar;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean a = m13698a(field, true);
                boolean a2 = m13698a(field, z);
                if (a || a2) {
                    this.f23391e.mo13596a(field);
                    Type a3 = C$Gson$Types.m13613a(aVar2.m13869b(), cls2, field.getGenericType());
                    List<String> a4 = m13699a(field);
                    AbstractC4184b bVar = null;
                    int size = a4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        String str = a4.get(i2);
                        if (i2 != 0) {
                            a = false;
                        }
                        bVar = (AbstractC4184b) linkedHashMap.put(str, m13700a(eVar, field, str, TypeToken.m13867b(a3), a, a2));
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
                        throw new IllegalArgumentException(b + " declares multiple JSON fields named " + bVar.f23401h);
                    }
                }
                i++;
                z = false;
            }
            aVar2 = TypeToken.m13867b(C$Gson$Types.m13613a(aVar2.m13869b(), cls2, cls2.getGenericSuperclass()));
            cls2 = aVar2.m13879a();
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: com.google.gson.internal.a.i$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4184b {

        /* renamed from: h */
        final String f23401h;

        /* renamed from: i */
        final boolean f23402i;

        /* renamed from: j */
        final boolean f23403j;

        /* renamed from: a */
        abstract void mo13696a(JsonReader aVar, Object obj) throws IOException, IllegalAccessException;

        /* renamed from: a */
        abstract void mo13695a(JsonWriter cVar, Object obj) throws IOException, IllegalAccessException;

        /* renamed from: a */
        abstract boolean mo13694a(Object obj) throws IOException, IllegalAccessException;

        protected AbstractC4184b(String str, boolean z, boolean z2) {
            this.f23401h = str;
            this.f23402i = z;
            this.f23403j = z2;
        }
    }

    /* compiled from: ReflectiveTypeAdapterFactory.java */
    /* renamed from: com.google.gson.internal.a.i$a */
    /* loaded from: classes.dex */
    public static final class C4183a<T> extends TypeAdapter<T> {

        /* renamed from: a */
        private final ObjectConstructor<T> f23399a;

        /* renamed from: b */
        private final Map<String, AbstractC4184b> f23400b;

        C4183a(ObjectConstructor<T> hVar, Map<String, AbstractC4184b> map) {
            this.f23399a = hVar;
            this.f23400b = map;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public T mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            T a = this.f23399a.mo13565a();
            try {
                aVar.mo13477c();
                while (aVar.mo13474e()) {
                    AbstractC4184b bVar = this.f23400b.get(aVar.mo13472g());
                    if (bVar != null && bVar.f23403j) {
                        bVar.mo13696a(aVar, a);
                    }
                    aVar.mo13465n();
                }
                aVar.mo13475d();
                return a;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public void mo9776a(JsonWriter cVar, T t) throws IOException {
            if (t == null) {
                cVar.mo13429f();
                return;
            }
            cVar.mo13434d();
            try {
                for (AbstractC4184b bVar : this.f23400b.values()) {
                    if (bVar.mo13694a(t)) {
                        cVar.mo13443a(bVar.f23401h);
                        bVar.mo13695a(cVar, t);
                    }
                }
                cVar.mo13431e();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }
}
