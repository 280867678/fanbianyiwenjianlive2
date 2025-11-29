package com.google.gson.internal.bind;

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
import com.google.gson.internal.reflect.ReflectionAccessor;
import com.google.gson.reflect.TypeToken;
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

/* loaded from: classes2.dex */
public final class ReflectiveTypeAdapterFactory implements TypeAdapterFactory {

    /* renamed from: a */
    public final ConstructorConstructor f27794a;

    /* renamed from: b */
    public final FieldNamingStrategy f27795b;

    /* renamed from: c */
    public final Excluder f27796c;

    /* renamed from: d */
    public final JsonAdapterAnnotationTypeAdapterFactory f27797d;

    /* renamed from: e */
    public final ReflectionAccessor f27798e = ReflectionAccessor.m15228a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class BoundField {

        /* renamed from: a */
        public final String f27807a;

        /* renamed from: b */
        public final boolean f27808b;

        /* renamed from: c */
        public final boolean f27809c;

        public BoundField(String str, boolean z, boolean z2) {
            this.f27807a = str;
            this.f27808b = z;
            this.f27809c = z2;
        }

        /* renamed from: a */
        public abstract void mo15278a(JsonReader jsonReader, Object obj) throws IOException, IllegalAccessException;

        /* renamed from: a */
        public abstract void mo15277a(JsonWriter jsonWriter, Object obj) throws IOException, IllegalAccessException;

        /* renamed from: a */
        public abstract boolean mo15276a(Object obj) throws IOException, IllegalAccessException;
    }

    public ReflectiveTypeAdapterFactory(ConstructorConstructor constructorConstructor, FieldNamingStrategy fieldNamingStrategy, Excluder excluder, JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory) {
        this.f27794a = constructorConstructor;
        this.f27795b = fieldNamingStrategy;
        this.f27796c = excluder;
        this.f27797d = jsonAdapterAnnotationTypeAdapterFactory;
    }

    /* renamed from: a */
    public boolean m15280a(Field field, boolean z) {
        return m15279a(field, z, this.f27796c);
    }

    /* renamed from: a */
    public static boolean m15279a(Field field, boolean z, Excluder excluder) {
        return !excluder.m15359a(field.getType(), z) && !excluder.m15358a(field, z);
    }

    /* renamed from: a */
    public final List<String> m15281a(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        if (serializedName == null) {
            return Collections.singletonList(this.f27795b.mo15452a(field));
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

    /* loaded from: classes2.dex */
    public static final class Adapter<T> extends TypeAdapter<T> {

        /* renamed from: a */
        public final ObjectConstructor<T> f27805a;

        /* renamed from: b */
        public final Map<String, BoundField> f27806b;

        public Adapter(ObjectConstructor<T> objectConstructor, Map<String, BoundField> map) {
            this.f27805a = objectConstructor;
            this.f27806b = map;
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public T mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            T a = this.f27805a.mo15310a();
            try {
                jsonReader.mo15208b();
                while (jsonReader.mo15191h()) {
                    BoundField boundField = this.f27806b.get(jsonReader.mo15218W());
                    if (boundField != null && boundField.f27809c) {
                        boundField.mo15278a(jsonReader, a);
                    }
                    jsonReader.mo15192ga();
                }
                jsonReader.mo15193g();
                return a;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new JsonSyntaxException(e2);
            }
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public void mo15233a(JsonWriter jsonWriter, T t) throws IOException {
            if (t == null) {
                jsonWriter.mo15187S();
                return;
            }
            jsonWriter.mo15171d();
            try {
                for (BoundField boundField : this.f27806b.values()) {
                    if (boundField.mo15276a(t)) {
                        jsonWriter.mo15177a(boundField.f27807a);
                        boundField.mo15277a(jsonWriter, t);
                    }
                }
                jsonWriter.mo15166f();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        return new Adapter(this.f27794a.m15367a(typeToken), m15283a(gson, (TypeToken<?>) typeToken, (Class<?>) rawType));
    }

    /* renamed from: a */
    public final BoundField m15282a(final Gson gson, final Field field, String str, final TypeToken<?> typeToken, boolean z, boolean z2) {
        final boolean a = Primitives.m15305a((Type) typeToken.getRawType());
        JsonAdapter jsonAdapter = (JsonAdapter) field.getAnnotation(JsonAdapter.class);
        TypeAdapter<?> a2 = jsonAdapter != null ? this.f27797d.m15295a(this.f27794a, gson, typeToken, jsonAdapter) : null;
        final boolean z3 = a2 != null;
        if (a2 == null) {
            a2 = gson.m15443a((TypeToken) typeToken);
        }
        final TypeAdapter<?> typeAdapter = a2;
        return new BoundField(str, z, z2) { // from class: com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.1
            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            /* renamed from: a */
            public void mo15277a(JsonWriter jsonWriter, Object obj) throws IOException, IllegalAccessException {
                (z3 ? typeAdapter : new TypeAdapterRuntimeTypeWrapper(gson, typeAdapter, typeToken.getType())).mo15233a(jsonWriter, field.get(obj));
            }

            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            /* renamed from: a */
            public void mo15278a(JsonReader jsonReader, Object obj) throws IOException, IllegalAccessException {
                Object a3 = typeAdapter.mo15235a(jsonReader);
                if (a3 != null || !a) {
                    field.set(obj, a3);
                }
            }

            @Override // com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.BoundField
            /* renamed from: a */
            public boolean mo15276a(Object obj) throws IOException, IllegalAccessException {
                return this.f27808b && field.get(obj) != obj;
            }
        };
    }

    /* renamed from: a */
    public final Map<String, BoundField> m15283a(Gson gson, TypeToken<?> typeToken, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type type = typeToken.getType();
        TypeToken<?> typeToken2 = typeToken;
        Class<?> cls2 = cls;
        while (cls2 != Object.class) {
            Field[] declaredFields = cls2.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean a = m15280a(field, true);
                boolean a2 = m15280a(field, z);
                if (a || a2) {
                    this.f27798e.mo15227a(field);
                    Type a3 = C$Gson$Types.m15383a(typeToken2.getType(), cls2, field.getGenericType());
                    List<String> a4 = m15281a(field);
                    BoundField boundField = null;
                    int size = a4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        String str = a4.get(i2);
                        boolean z2 = i2 != 0 ? false : a;
                        BoundField boundField2 = boundField;
                        Field field2 = field;
                        int i3 = i2;
                        size = size;
                        a4 = a4;
                        field = field;
                        boundField = (BoundField) linkedHashMap.put(str, m15282a(gson, field2, str, TypeToken.get(a3), z2, a2));
                        if (boundField2 != null) {
                            boundField = boundField2;
                        }
                        i2 = i3 + 1;
                        a = z2;
                    }
                    BoundField boundField3 = boundField;
                    if (boundField3 != null) {
                        throw new IllegalArgumentException(type + " declares multiple JSON fields named " + boundField3.f27807a);
                    }
                }
                i++;
                z = false;
            }
            typeToken2 = TypeToken.get(C$Gson$Types.m15383a(typeToken2.getType(), cls2, cls2.getGenericSuperclass()));
            cls2 = typeToken2.getRawType();
        }
        return linkedHashMap;
    }
}
