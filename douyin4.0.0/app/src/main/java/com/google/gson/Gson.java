package com.google.gson;

import com.alipay.sdk.util.C1705g;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.Streams;
import com.google.gson.internal.p240a.ArrayTypeAdapter;
import com.google.gson.internal.p240a.CollectionTypeAdapterFactory;
import com.google.gson.internal.p240a.DateTypeAdapter;
import com.google.gson.internal.p240a.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.p240a.JsonTreeReader;
import com.google.gson.internal.p240a.JsonTreeWriter;
import com.google.gson.internal.p240a.MapTypeAdapterFactory;
import com.google.gson.internal.p240a.ObjectTypeAdapter;
import com.google.gson.internal.p240a.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.p240a.SqlDateTypeAdapter;
import com.google.gson.internal.p240a.TimeTypeAdapter;
import com.google.gson.internal.p240a.TypeAdapters;
import com.google.gson.p239a.TypeToken;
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

/* renamed from: com.google.gson.e */
/* loaded from: classes2.dex */
public final class Gson {

    /* renamed from: a */
    static final boolean f25288a = false;

    /* renamed from: b */
    static final boolean f25289b = false;

    /* renamed from: c */
    static final boolean f25290c = false;

    /* renamed from: d */
    static final boolean f25291d = true;

    /* renamed from: e */
    static final boolean f25292e = false;

    /* renamed from: f */
    static final boolean f25293f = false;

    /* renamed from: g */
    static final boolean f25294g = false;

    /* renamed from: y */
    private static final TypeToken<?> f25295y = TypeToken.m16451c(Object.class);

    /* renamed from: z */
    private static final String f25296z = ")]}'\n";

    /* renamed from: A */
    private final ThreadLocal<Map<TypeToken<?>, C4520a<?>>> f25297A;

    /* renamed from: B */
    private final Map<TypeToken<?>, TypeAdapter<?>> f25298B;

    /* renamed from: C */
    private final ConstructorConstructor f25299C;

    /* renamed from: D */
    private final JsonAdapterAnnotationTypeAdapterFactory f25300D;

    /* renamed from: h */
    final List<TypeAdapterFactory> f25301h;

    /* renamed from: i */
    final Excluder f25302i;

    /* renamed from: j */
    final FieldNamingStrategy f25303j;

    /* renamed from: k */
    final Map<Type, InstanceCreator<?>> f25304k;

    /* renamed from: l */
    final boolean f25305l;

    /* renamed from: m */
    final boolean f25306m;

    /* renamed from: n */
    final boolean f25307n;

    /* renamed from: o */
    final boolean f25308o;

    /* renamed from: p */
    final boolean f25309p;

    /* renamed from: q */
    final boolean f25310q;

    /* renamed from: r */
    final boolean f25311r;

    /* renamed from: s */
    final String f25312s;

    /* renamed from: t */
    final int f25313t;

    /* renamed from: u */
    final int f25314u;

    /* renamed from: v */
    final LongSerializationPolicy f25315v;

    /* renamed from: w */
    final List<TypeAdapterFactory> f25316w;

    /* renamed from: x */
    final List<TypeAdapterFactory> f25317x;

    public Gson() {
        this(Excluder.f25557a, FieldNamingPolicy.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, LongSerializationPolicy.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Gson(Excluder dVar, FieldNamingStrategy dVar2, Map<Type, InstanceCreator<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, LongSerializationPolicy longSerializationPolicy, String str, int i, int i2, List<TypeAdapterFactory> list, List<TypeAdapterFactory> list2, List<TypeAdapterFactory> list3) {
        this.f25297A = new ThreadLocal<>();
        this.f25298B = new ConcurrentHashMap();
        this.f25302i = dVar;
        this.f25303j = dVar2;
        this.f25304k = map;
        this.f25299C = new ConstructorConstructor(map);
        this.f25305l = z;
        this.f25306m = z2;
        this.f25307n = z3;
        this.f25308o = z4;
        this.f25309p = z5;
        this.f25310q = z6;
        this.f25311r = z7;
        this.f25315v = longSerializationPolicy;
        this.f25312s = str;
        this.f25313t = i;
        this.f25314u = i2;
        this.f25316w = list;
        this.f25317x = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.f25474Y);
        arrayList.add(ObjectTypeAdapter.f25410a);
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.f25453D);
        arrayList.add(TypeAdapters.f25488m);
        arrayList.add(TypeAdapters.f25482g);
        arrayList.add(TypeAdapters.f25484i);
        arrayList.add(TypeAdapters.f25486k);
        TypeAdapter<Number> a = m16435a(longSerializationPolicy);
        arrayList.add(TypeAdapters.m16266a(Long.TYPE, Long.class, a));
        arrayList.add(TypeAdapters.m16266a(Double.TYPE, Double.class, m16412a(z7)));
        arrayList.add(TypeAdapters.m16266a(Float.TYPE, Float.class, m16407b(z7)));
        arrayList.add(TypeAdapters.f25499x);
        arrayList.add(TypeAdapters.f25490o);
        arrayList.add(TypeAdapters.f25492q);
        arrayList.add(TypeAdapters.m16267a(AtomicLong.class, m16428a(a)));
        arrayList.add(TypeAdapters.m16267a(AtomicLongArray.class, m16410b(a)));
        arrayList.add(TypeAdapters.f25494s);
        arrayList.add(TypeAdapters.f25501z);
        arrayList.add(TypeAdapters.f25455F);
        arrayList.add(TypeAdapters.f25457H);
        arrayList.add(TypeAdapters.m16267a(BigDecimal.class, TypeAdapters.f25451B));
        arrayList.add(TypeAdapters.m16267a(BigInteger.class, TypeAdapters.f25452C));
        arrayList.add(TypeAdapters.f25459J);
        arrayList.add(TypeAdapters.f25461L);
        arrayList.add(TypeAdapters.f25465P);
        arrayList.add(TypeAdapters.f25467R);
        arrayList.add(TypeAdapters.f25472W);
        arrayList.add(TypeAdapters.f25463N);
        arrayList.add(TypeAdapters.f25479d);
        arrayList.add(DateTypeAdapter.f25390a);
        arrayList.add(TypeAdapters.f25470U);
        arrayList.add(TimeTypeAdapter.f25432a);
        arrayList.add(SqlDateTypeAdapter.f25430a);
        arrayList.add(TypeAdapters.f25468S);
        arrayList.add(ArrayTypeAdapter.f25382a);
        arrayList.add(TypeAdapters.f25477b);
        arrayList.add(new CollectionTypeAdapterFactory(this.f25299C));
        arrayList.add(new MapTypeAdapterFactory(this.f25299C, z2));
        this.f25300D = new JsonAdapterAnnotationTypeAdapterFactory(this.f25299C);
        arrayList.add(this.f25300D);
        arrayList.add(TypeAdapters.f25475Z);
        arrayList.add(new ReflectiveTypeAdapterFactory(this.f25299C, dVar2, dVar, this.f25300D));
        this.f25301h = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public GsonBuilder m16437a() {
        return new GsonBuilder(this);
    }

    /* renamed from: b */
    public Excluder m16411b() {
        return this.f25302i;
    }

    /* renamed from: c */
    public FieldNamingStrategy m16406c() {
        return this.f25303j;
    }

    /* renamed from: d */
    public boolean m16405d() {
        return this.f25305l;
    }

    /* renamed from: e */
    public boolean m16404e() {
        return this.f25308o;
    }

    /* renamed from: a */
    private TypeAdapter<Number> m16412a(boolean z) {
        if (z) {
            return TypeAdapters.f25497v;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.e.1
            /* renamed from: a */
            public Double mo12164b(JsonReader aVar) throws IOException {
                if (aVar.mo16058f() != JsonToken.NULL) {
                    return Double.valueOf(aVar.mo16053k());
                }
                aVar.mo16054j();
                return null;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo12166a(JsonWriter cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.mo16014f();
                    return;
                }
                Gson.m16436a(number.doubleValue());
                cVar.mo16029a(number);
            }
        };
    }

    /* renamed from: b */
    private TypeAdapter<Number> m16407b(boolean z) {
        if (z) {
            return TypeAdapters.f25496u;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.e.2
            /* renamed from: a */
            public Float mo12164b(JsonReader aVar) throws IOException {
                if (aVar.mo16058f() != JsonToken.NULL) {
                    return Float.valueOf((float) aVar.mo16053k());
                }
                aVar.mo16054j();
                return null;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo12166a(JsonWriter cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.mo16014f();
                    return;
                }
                Gson.m16436a(number.floatValue());
                cVar.mo16029a(number);
            }
        };
    }

    /* renamed from: a */
    static void m16436a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: a */
    private static TypeAdapter<Number> m16435a(LongSerializationPolicy longSerializationPolicy) {
        if (longSerializationPolicy == LongSerializationPolicy.DEFAULT) {
            return TypeAdapters.f25495t;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.e.3
            /* renamed from: a */
            public Number mo12164b(JsonReader aVar) throws IOException {
                if (aVar.mo16058f() != JsonToken.NULL) {
                    return Long.valueOf(aVar.mo16052l());
                }
                aVar.mo16054j();
                return null;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo12166a(JsonWriter cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.mo16014f();
                } else {
                    cVar.mo16024b(number.toString());
                }
            }
        };
    }

    /* renamed from: a */
    private static TypeAdapter<AtomicLong> m16428a(final TypeAdapter<Number> sVar) {
        return new TypeAdapter<AtomicLong>() { // from class: com.google.gson.e.4
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo12166a(JsonWriter cVar, AtomicLong atomicLong) throws IOException {
                TypeAdapter.this.mo12166a(cVar, (JsonWriter) Long.valueOf(atomicLong.get()));
            }

            /* renamed from: a */
            public AtomicLong mo12164b(JsonReader aVar) throws IOException {
                return new AtomicLong(((Number) TypeAdapter.this.mo12164b(aVar)).longValue());
            }
        }.m16079a();
    }

    /* renamed from: b */
    private static TypeAdapter<AtomicLongArray> m16410b(final TypeAdapter<Number> sVar) {
        return new TypeAdapter<AtomicLongArray>() { // from class: com.google.gson.e.5
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo12166a(JsonWriter cVar, AtomicLongArray atomicLongArray) throws IOException {
                cVar.mo16026b();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    TypeAdapter.this.mo12166a(cVar, (JsonWriter) Long.valueOf(atomicLongArray.get(i)));
                }
                cVar.mo16022c();
            }

            /* renamed from: a */
            public AtomicLongArray mo12164b(JsonReader aVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                aVar.mo16072a();
                while (aVar.mo16059e()) {
                    arrayList.add(Long.valueOf(((Number) TypeAdapter.this.mo12164b(aVar)).longValue()));
                }
                aVar.mo16067b();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            }
        }.m16079a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T> TypeAdapter<T> m16434a(TypeToken<T> aVar) {
        TypeAdapter<T> sVar = (TypeAdapter<T>) this.f25298B.get(aVar == null ? f25295y : aVar);
        if (sVar != null) {
            return sVar;
        }
        Map<TypeToken<?>, C4520a<?>> map = this.f25297A.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.f25297A.set(map);
            z = true;
        }
        C4520a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            C4520a<?> aVar3 = new C4520a<>();
            map.put(aVar, aVar3);
            for (TypeAdapterFactory tVar : this.f25301h) {
                TypeAdapter sVar2 = (TypeAdapter<T>) tVar.mo16006a(this, aVar);
                if (sVar2 != null) {
                    aVar3.m16393a((TypeAdapter<?>) sVar2);
                    this.f25298B.put(aVar, sVar2);
                    return sVar2;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.5) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z) {
                this.f25297A.remove();
            }
        }
    }

    /* renamed from: a */
    public <T> TypeAdapter<T> m16426a(TypeAdapterFactory tVar, TypeToken<T> aVar) {
        if (!this.f25301h.contains(tVar)) {
            tVar = this.f25300D;
        }
        boolean z = false;
        for (TypeAdapterFactory tVar2 : this.f25301h) {
            if (z) {
                TypeAdapter<T> a = tVar2.mo16006a(this, aVar);
                if (a != null) {
                    return a;
                }
            } else if (tVar2 == tVar) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    /* renamed from: a */
    public <T> TypeAdapter<T> m16421a(Class<T> cls) {
        return m16434a((TypeToken) TypeToken.m16451c((Class) cls));
    }

    /* renamed from: a */
    public JsonElement m16420a(Object obj) {
        if (obj == null) {
            return JsonNull.f25584a;
        }
        return m16417a(obj, obj.getClass());
    }

    /* renamed from: a */
    public JsonElement m16417a(Object obj, Type type) {
        JsonTreeWriter fVar = new JsonTreeWriter();
        m16416a(obj, type, fVar);
        return fVar.m16293a();
    }

    /* renamed from: b */
    public String m16409b(Object obj) {
        if (obj == null) {
            return m16433a((JsonElement) JsonNull.f25584a);
        }
        return m16408b(obj, obj.getClass());
    }

    /* renamed from: b */
    public String m16408b(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m16415a(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    public void m16418a(Object obj, Appendable appendable) throws JsonIOException {
        if (obj != null) {
            m16415a(obj, obj.getClass(), appendable);
        } else {
            m16431a((JsonElement) JsonNull.f25584a, appendable);
        }
    }

    /* renamed from: a */
    public void m16415a(Object obj, Type type, Appendable appendable) throws JsonIOException {
        try {
            m16416a(obj, type, m16422a(Streams.m16137a(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    /* renamed from: a */
    public void m16416a(Object obj, Type type, JsonWriter cVar) throws JsonIOException {
        TypeAdapter a = m16434a((TypeToken) TypeToken.m16452b(type));
        boolean g = cVar.m16013g();
        cVar.m16023b(true);
        boolean h = cVar.m16012h();
        cVar.m16020c(this.f25308o);
        boolean i = cVar.m16011i();
        cVar.m16017d(this.f25305l);
        try {
            try {
                a.mo12166a(cVar, (JsonWriter) obj);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            cVar.m16023b(g);
            cVar.m16020c(h);
            cVar.m16017d(i);
        }
    }

    /* renamed from: a */
    public String m16433a(JsonElement kVar) {
        StringWriter stringWriter = new StringWriter();
        m16431a(kVar, (Appendable) stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    public void m16431a(JsonElement kVar, Appendable appendable) throws JsonIOException {
        try {
            m16432a(kVar, m16422a(Streams.m16137a(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    /* renamed from: a */
    public JsonWriter m16422a(Writer writer) throws IOException {
        if (this.f25307n) {
            writer.write(f25296z);
        }
        JsonWriter cVar = new JsonWriter(writer);
        if (this.f25309p) {
            cVar.m16021c("  ");
        }
        cVar.m16017d(this.f25305l);
        return cVar;
    }

    /* renamed from: a */
    public JsonReader m16425a(Reader reader) {
        JsonReader aVar = new JsonReader(reader);
        aVar.m16068a(this.f25310q);
        return aVar;
    }

    /* renamed from: a */
    public void m16432a(JsonElement kVar, JsonWriter cVar) throws JsonIOException {
        boolean g = cVar.m16013g();
        cVar.m16023b(true);
        boolean h = cVar.m16012h();
        cVar.m16020c(this.f25308o);
        boolean i = cVar.m16011i();
        cVar.m16017d(this.f25305l);
        try {
            try {
                Streams.m16139a(kVar, cVar);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            cVar.m16023b(g);
            cVar.m16020c(h);
            cVar.m16017d(i);
        }
    }

    /* renamed from: a */
    public <T> T m16414a(String str, Class<T> cls) throws JsonSyntaxException {
        return (T) Primitives.m16144a((Class) cls).cast(m16413a(str, (Type) cls));
    }

    /* renamed from: a */
    public <T> T m16413a(String str, Type type) throws JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return (T) m16423a((Reader) new StringReader(str), type);
    }

    /* renamed from: a */
    public <T> T m16424a(Reader reader, Class<T> cls) throws JsonSyntaxException, JsonIOException {
        JsonReader a = m16425a(reader);
        Object a2 = m16427a(a, (Type) cls);
        m16419a(a2, a);
        return (T) Primitives.m16144a((Class) cls).cast(a2);
    }

    /* renamed from: a */
    public <T> T m16423a(Reader reader, Type type) throws JsonIOException, JsonSyntaxException {
        JsonReader a = m16425a(reader);
        T t = (T) m16427a(a, type);
        m16419a(t, a);
        return t;
    }

    /* renamed from: a */
    private static void m16419a(Object obj, JsonReader aVar) {
        if (obj != null) {
            try {
                if (aVar.mo16058f() != JsonToken.END_DOCUMENT) {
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
    public <T> T m16427a(JsonReader aVar, Type type) throws JsonIOException, JsonSyntaxException {
        boolean q = aVar.m16047q();
        boolean z = true;
        aVar.m16068a(true);
        try {
            try {
                try {
                    aVar.mo16058f();
                    z = false;
                    T b = m16434a((TypeToken) TypeToken.m16452b(type)).mo12164b(aVar);
                    aVar.m16068a(q);
                    return b;
                } catch (IOException e) {
                    throw new JsonSyntaxException(e);
                } catch (IllegalStateException e2) {
                    throw new JsonSyntaxException(e2);
                }
            } catch (EOFException e3) {
                if (z) {
                    aVar.m16068a(q);
                    return null;
                }
                throw new JsonSyntaxException(e3);
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e4.getMessage(), e4);
            }
        } catch (Throwable th) {
            aVar.m16068a(q);
            throw th;
        }
    }

    /* renamed from: a */
    public <T> T m16430a(JsonElement kVar, Class<T> cls) throws JsonSyntaxException {
        return (T) Primitives.m16144a((Class) cls).cast(m16429a(kVar, (Type) cls));
    }

    /* renamed from: a */
    public <T> T m16429a(JsonElement kVar, Type type) throws JsonSyntaxException {
        if (kVar == null) {
            return null;
        }
        return (T) m16427a((JsonReader) new JsonTreeReader(kVar), type);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Gson.java */
    /* renamed from: com.google.gson.e$a */
    /* loaded from: classes2.dex */
    public static class C4520a<T> extends TypeAdapter<T> {

        /* renamed from: a */
        private TypeAdapter<T> f25322a;

        C4520a() {
        }

        /* renamed from: a */
        public void m16393a(TypeAdapter<T> sVar) {
            if (this.f25322a == null) {
                this.f25322a = sVar;
                return;
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public T mo12164b(JsonReader aVar) throws IOException {
            TypeAdapter<T> sVar = this.f25322a;
            if (sVar != null) {
                return sVar.mo12164b(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public void mo12166a(JsonWriter cVar, T t) throws IOException {
            TypeAdapter<T> sVar = this.f25322a;
            if (sVar != null) {
                sVar.mo12166a(cVar, (JsonWriter) t);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f25305l + ",factories:" + this.f25301h + ",instanceCreators:" + this.f25299C + C1705g.f11538d;
    }
}
