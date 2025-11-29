package com.google.gson;

import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.bind.SqlDateTypeAdapter;
import com.google.gson.internal.bind.TimeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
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

/* loaded from: classes2.dex */
public final class Gson {

    /* renamed from: a */
    public static final TypeToken<?> f27630a = TypeToken.get(Object.class);

    /* renamed from: b */
    public final ThreadLocal<Map<TypeToken<?>, FutureTypeAdapter<?>>> f27631b;

    /* renamed from: c */
    public final Map<TypeToken<?>, TypeAdapter<?>> f27632c;

    /* renamed from: d */
    public final ConstructorConstructor f27633d;

    /* renamed from: e */
    public final JsonAdapterAnnotationTypeAdapterFactory f27634e;

    /* renamed from: f */
    public final List<TypeAdapterFactory> f27635f;

    /* renamed from: g */
    public final Excluder f27636g;

    /* renamed from: h */
    public final FieldNamingStrategy f27637h;

    /* renamed from: i */
    public final Map<Type, InstanceCreator<?>> f27638i;

    /* renamed from: j */
    public final boolean f27639j;

    /* renamed from: k */
    public final boolean f27640k;

    /* renamed from: l */
    public final boolean f27641l;

    /* renamed from: m */
    public final boolean f27642m;

    /* renamed from: n */
    public final boolean f27643n;

    /* renamed from: o */
    public final boolean f27644o;

    /* renamed from: p */
    public final boolean f27645p;

    /* renamed from: q */
    public final String f27646q;

    /* renamed from: r */
    public final int f27647r;

    /* renamed from: s */
    public final int f27648s;

    /* renamed from: t */
    public final LongSerializationPolicy f27649t;

    /* renamed from: u */
    public final List<TypeAdapterFactory> f27650u;

    /* renamed from: v */
    public final List<TypeAdapterFactory> f27651v;

    public Gson() {
        this(Excluder.f27698a, FieldNamingPolicy.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, LongSerializationPolicy.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    /* renamed from: a */
    public final TypeAdapter<Number> m15430a(boolean z) {
        if (z) {
            return TypeAdapters.f27876v;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.Gson.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: a */
            public Number mo15235a(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo15209aa() != JsonToken.NULL) {
                    return Double.valueOf(jsonReader.mo15221T());
                }
                jsonReader.mo15217X();
                return null;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo15233a(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo15187S();
                    return;
                }
                Gson.m15451a(number.doubleValue());
                jsonWriter.mo15178a(number);
            }
        };
    }

    /* renamed from: b */
    public final TypeAdapter<Number> m15428b(boolean z) {
        if (z) {
            return TypeAdapters.f27875u;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.Gson.2
            @Override // com.google.gson.TypeAdapter
            /* renamed from: a */
            public Number mo15235a(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo15209aa() != JsonToken.NULL) {
                    return Float.valueOf((float) jsonReader.mo15221T());
                }
                jsonReader.mo15217X();
                return null;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo15233a(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo15187S();
                    return;
                }
                Gson.m15451a(number.floatValue());
                jsonWriter.mo15178a(number);
            }
        };
    }

    public String toString() {
        return "{serializeNulls:" + this.f27639j + ",factories:" + this.f27635f + ",instanceCreators:" + this.f27633d + "}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class FutureTypeAdapter<T> extends TypeAdapter<T> {

        /* renamed from: a */
        public TypeAdapter<T> f27654a;

        /* renamed from: a */
        public void m15422a(TypeAdapter<T> typeAdapter) {
            if (this.f27654a == null) {
                this.f27654a = typeAdapter;
                return;
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public T mo15235a(JsonReader jsonReader) throws IOException {
            TypeAdapter<T> typeAdapter = this.f27654a;
            if (typeAdapter != null) {
                return typeAdapter.mo15235a(jsonReader);
            }
            throw new IllegalStateException();
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public void mo15233a(JsonWriter jsonWriter, T t) throws IOException {
            TypeAdapter<T> typeAdapter = this.f27654a;
            if (typeAdapter != null) {
                typeAdapter.mo15233a(jsonWriter, t);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public static void m15451a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: b */
    public static TypeAdapter<AtomicLongArray> m15429b(final TypeAdapter<Number> typeAdapter) {
        return new TypeAdapter<AtomicLongArray>() { // from class: com.google.gson.Gson.5
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo15233a(JsonWriter jsonWriter, AtomicLongArray atomicLongArray) throws IOException {
                jsonWriter.mo15173c();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    TypeAdapter.this.mo15233a(jsonWriter, Long.valueOf(atomicLongArray.get(i)));
                }
                jsonWriter.mo15169e();
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public AtomicLongArray mo15235a(JsonReader jsonReader) throws IOException {
                ArrayList arrayList = new ArrayList();
                jsonReader.mo15214a();
                while (jsonReader.mo15191h()) {
                    arrayList.add(Long.valueOf(((Number) TypeAdapter.this.mo15235a(jsonReader)).longValue()));
                }
                jsonReader.mo15195f();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            }
        }.m15392a();
    }

    /* renamed from: a */
    public static TypeAdapter<Number> m15446a(LongSerializationPolicy longSerializationPolicy) {
        if (longSerializationPolicy == LongSerializationPolicy.DEFAULT) {
            return TypeAdapters.f27874t;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.Gson.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.gson.TypeAdapter
            /* renamed from: a */
            public Number mo15235a(JsonReader jsonReader) throws IOException {
                if (jsonReader.mo15209aa() != JsonToken.NULL) {
                    return Long.valueOf(jsonReader.mo15219V());
                }
                jsonReader.mo15217X();
                return null;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo15233a(JsonWriter jsonWriter, Number number) throws IOException {
                if (number == null) {
                    jsonWriter.mo15187S();
                } else {
                    jsonWriter.mo15163g(number.toString());
                }
            }
        };
    }

    public Gson(Excluder excluder, FieldNamingStrategy fieldNamingStrategy, Map<Type, InstanceCreator<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, LongSerializationPolicy longSerializationPolicy, String str, int i, int i2, List<TypeAdapterFactory> list, List<TypeAdapterFactory> list2, List<TypeAdapterFactory> list3) {
        this.f27631b = new ThreadLocal<>();
        this.f27632c = new ConcurrentHashMap();
        this.f27636g = excluder;
        this.f27637h = fieldNamingStrategy;
        this.f27638i = map;
        this.f27633d = new ConstructorConstructor(map);
        this.f27639j = z;
        this.f27640k = z2;
        this.f27641l = z3;
        this.f27642m = z4;
        this.f27643n = z5;
        this.f27644o = z6;
        this.f27645p = z7;
        this.f27649t = longSerializationPolicy;
        this.f27646q = str;
        this.f27647r = i;
        this.f27648s = i2;
        this.f27650u = list;
        this.f27651v = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.f27853Y);
        arrayList.add(ObjectTypeAdapter.f27791a);
        arrayList.add(excluder);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.f27832D);
        arrayList.add(TypeAdapters.f27867m);
        arrayList.add(TypeAdapters.f27861g);
        arrayList.add(TypeAdapters.f27863i);
        arrayList.add(TypeAdapters.f27865k);
        TypeAdapter<Number> a = m15446a(longSerializationPolicy);
        arrayList.add(TypeAdapters.m15268a(Long.TYPE, Long.class, a));
        arrayList.add(TypeAdapters.m15268a(Double.TYPE, Double.class, m15430a(z7)));
        arrayList.add(TypeAdapters.m15268a(Float.TYPE, Float.class, m15428b(z7)));
        arrayList.add(TypeAdapters.f27878x);
        arrayList.add(TypeAdapters.f27869o);
        arrayList.add(TypeAdapters.f27871q);
        arrayList.add(TypeAdapters.m15269a(AtomicLong.class, m15445a(a)));
        arrayList.add(TypeAdapters.m15269a(AtomicLongArray.class, m15429b(a)));
        arrayList.add(TypeAdapters.f27873s);
        arrayList.add(TypeAdapters.f27880z);
        arrayList.add(TypeAdapters.f27834F);
        arrayList.add(TypeAdapters.f27836H);
        arrayList.add(TypeAdapters.m15269a(BigDecimal.class, TypeAdapters.f27830B));
        arrayList.add(TypeAdapters.m15269a(BigInteger.class, TypeAdapters.f27831C));
        arrayList.add(TypeAdapters.f27838J);
        arrayList.add(TypeAdapters.f27840L);
        arrayList.add(TypeAdapters.f27844P);
        arrayList.add(TypeAdapters.f27846R);
        arrayList.add(TypeAdapters.f27851W);
        arrayList.add(TypeAdapters.f27842N);
        arrayList.add(TypeAdapters.f27858d);
        arrayList.add(DateTypeAdapter.f27772a);
        arrayList.add(TypeAdapters.f27849U);
        arrayList.add(TimeTypeAdapter.f27812a);
        arrayList.add(SqlDateTypeAdapter.f27810a);
        arrayList.add(TypeAdapters.f27847S);
        arrayList.add(ArrayTypeAdapter.f27766a);
        arrayList.add(TypeAdapters.f27856b);
        arrayList.add(new CollectionTypeAdapterFactory(this.f27633d));
        arrayList.add(new MapTypeAdapterFactory(this.f27633d, z2));
        this.f27634e = new JsonAdapterAnnotationTypeAdapterFactory(this.f27633d);
        arrayList.add(this.f27634e);
        arrayList.add(TypeAdapters.f27854Z);
        arrayList.add(new ReflectiveTypeAdapterFactory(this.f27633d, fieldNamingStrategy, excluder, this.f27634e));
        this.f27635f = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public static TypeAdapter<AtomicLong> m15445a(final TypeAdapter<Number> typeAdapter) {
        return new TypeAdapter<AtomicLong>() { // from class: com.google.gson.Gson.4
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo15233a(JsonWriter jsonWriter, AtomicLong atomicLong) throws IOException {
                TypeAdapter.this.mo15233a(jsonWriter, Long.valueOf(atomicLong.get()));
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public AtomicLong mo15235a(JsonReader jsonReader) throws IOException {
                return new AtomicLong(((Number) TypeAdapter.this.mo15235a(jsonReader)).longValue());
            }
        }.m15392a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T> TypeAdapter<T> m15443a(TypeToken<T> typeToken) {
        TypeAdapter<T> typeAdapter = (TypeAdapter<T>) this.f27632c.get(typeToken == null ? f27630a : typeToken);
        if (typeAdapter != null) {
            return typeAdapter;
        }
        Map<TypeToken<?>, FutureTypeAdapter<?>> map = this.f27631b.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.f27631b.set(map);
            z = true;
        }
        FutureTypeAdapter<?> futureTypeAdapter = map.get(typeToken);
        if (futureTypeAdapter != null) {
            return futureTypeAdapter;
        }
        try {
            FutureTypeAdapter<?> futureTypeAdapter2 = new FutureTypeAdapter<>();
            map.put(typeToken, futureTypeAdapter2);
            for (TypeAdapterFactory typeAdapterFactory : this.f27635f) {
                TypeAdapter typeAdapter2 = (TypeAdapter<T>) typeAdapterFactory.mo15242a(this, typeToken);
                if (typeAdapter2 != null) {
                    futureTypeAdapter2.m15422a((TypeAdapter<?>) typeAdapter2);
                    this.f27632c.put(typeToken, typeAdapter2);
                    return typeAdapter2;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + typeToken);
        } finally {
            map.remove(typeToken);
            if (z) {
                this.f27631b.remove();
            }
        }
    }

    /* renamed from: a */
    public <T> TypeAdapter<T> m15444a(TypeAdapterFactory typeAdapterFactory, TypeToken<T> typeToken) {
        if (!this.f27635f.contains(typeAdapterFactory)) {
            typeAdapterFactory = this.f27634e;
        }
        boolean z = false;
        for (TypeAdapterFactory typeAdapterFactory2 : this.f27635f) {
            if (z) {
                TypeAdapter<T> a = typeAdapterFactory2.mo15242a(this, typeToken);
                if (a != null) {
                    return a;
                }
            } else if (typeAdapterFactory2 == typeAdapterFactory) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + typeToken);
    }

    /* renamed from: a */
    public <T> TypeAdapter<T> m15438a(Class<T> cls) {
        return m15443a((TypeToken) TypeToken.get((Class) cls));
    }

    /* renamed from: a */
    public String m15437a(Object obj) {
        if (obj == null) {
            return m15450a((JsonElement) JsonNull.f27672a);
        }
        return m15435a(obj, obj.getClass());
    }

    /* renamed from: a */
    public String m15435a(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m15433a(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    public void m15433a(Object obj, Type type, Appendable appendable) throws JsonIOException {
        try {
            m15434a(obj, type, m15439a(Streams.m15302a(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    /* renamed from: a */
    public void m15434a(Object obj, Type type, JsonWriter jsonWriter) throws JsonIOException {
        TypeAdapter a = m15443a((TypeToken) TypeToken.get(type));
        boolean i = jsonWriter.m15161i();
        jsonWriter.m15174b(true);
        boolean h = jsonWriter.m15162h();
        jsonWriter.m15176a(this.f27642m);
        boolean g = jsonWriter.m15164g();
        jsonWriter.m15172c(this.f27639j);
        try {
            try {
                a.mo15233a(jsonWriter, obj);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } finally {
            jsonWriter.m15174b(i);
            jsonWriter.m15176a(h);
            jsonWriter.m15172c(g);
        }
    }

    /* renamed from: a */
    public String m15450a(JsonElement jsonElement) {
        StringWriter stringWriter = new StringWriter();
        m15448a(jsonElement, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    public void m15448a(JsonElement jsonElement, Appendable appendable) throws JsonIOException {
        try {
            m15449a(jsonElement, m15439a(Streams.m15302a(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    /* renamed from: a */
    public JsonWriter m15439a(Writer writer) throws IOException {
        if (this.f27641l) {
            writer.write(")]}'\n");
        }
        JsonWriter jsonWriter = new JsonWriter(writer);
        if (this.f27643n) {
            jsonWriter.m15167e("  ");
        }
        jsonWriter.m15172c(this.f27639j);
        return jsonWriter;
    }

    /* renamed from: a */
    public JsonReader m15441a(Reader reader) {
        JsonReader jsonReader = new JsonReader(reader);
        jsonReader.m15206b(this.f27644o);
        return jsonReader;
    }

    /* renamed from: a */
    public void m15449a(JsonElement jsonElement, JsonWriter jsonWriter) throws JsonIOException {
        boolean i = jsonWriter.m15161i();
        jsonWriter.m15174b(true);
        boolean h = jsonWriter.m15162h();
        jsonWriter.m15176a(this.f27642m);
        boolean g = jsonWriter.m15164g();
        jsonWriter.m15172c(this.f27639j);
        try {
            try {
                Streams.m15304a(jsonElement, jsonWriter);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } finally {
            jsonWriter.m15174b(i);
            jsonWriter.m15176a(h);
            jsonWriter.m15172c(g);
        }
    }

    /* renamed from: a */
    public <T> T m15432a(String str, Class<T> cls) throws JsonSyntaxException {
        return (T) Primitives.m15306a((Class) cls).cast(m15431a(str, (Type) cls));
    }

    /* renamed from: a */
    public <T> T m15431a(String str, Type type) throws JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return (T) m15440a((Reader) new StringReader(str), type);
    }

    /* renamed from: a */
    public <T> T m15440a(Reader reader, Type type) throws JsonIOException, JsonSyntaxException {
        JsonReader a = m15441a(reader);
        T t = (T) m15442a(a, type);
        m15436a(t, a);
        return t;
    }

    /* renamed from: a */
    public static void m15436a(Object obj, JsonReader jsonReader) {
        if (obj != null) {
            try {
                if (jsonReader.mo15209aa() != JsonToken.END_DOCUMENT) {
                    throw new JsonIOException("JSON document was not fully consumed.");
                }
            } catch (MalformedJsonException e) {
                throw new JsonSyntaxException(e);
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            }
        }
    }

    /* renamed from: a */
    public <T> T m15442a(JsonReader jsonReader, Type type) throws JsonIOException, JsonSyntaxException {
        boolean i = jsonReader.m15190i();
        boolean z = true;
        jsonReader.m15206b(true);
        try {
            try {
                try {
                    jsonReader.mo15209aa();
                    z = false;
                    T a = m15443a((TypeToken) TypeToken.get(type)).mo15235a(jsonReader);
                    jsonReader.m15206b(i);
                    return a;
                } catch (AssertionError e) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e.getMessage());
                    assertionError.initCause(e);
                    throw assertionError;
                } catch (IllegalStateException e2) {
                    throw new JsonSyntaxException(e2);
                }
            } catch (EOFException e3) {
                if (z) {
                    jsonReader.m15206b(i);
                    return null;
                }
                throw new JsonSyntaxException(e3);
            } catch (IOException e4) {
                throw new JsonSyntaxException(e4);
            }
        } catch (Throwable th) {
            jsonReader.m15206b(i);
            throw th;
        }
    }

    /* renamed from: a */
    public <T> T m15447a(JsonElement jsonElement, Type type) throws JsonSyntaxException {
        if (jsonElement == null) {
            return null;
        }
        return (T) m15442a((JsonReader) new JsonTreeReader(jsonElement), type);
    }
}
