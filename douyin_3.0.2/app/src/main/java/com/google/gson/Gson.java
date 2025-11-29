package com.google.gson;

import com.alipay.sdk.util.C1493g;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.Primitives;
import com.google.gson.internal.Streams;
import com.google.gson.internal.p220a.ArrayTypeAdapter;
import com.google.gson.internal.p220a.CollectionTypeAdapterFactory;
import com.google.gson.internal.p220a.DateTypeAdapter;
import com.google.gson.internal.p220a.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.p220a.JsonTreeReader;
import com.google.gson.internal.p220a.JsonTreeWriter;
import com.google.gson.internal.p220a.MapTypeAdapterFactory;
import com.google.gson.internal.p220a.ObjectTypeAdapter;
import com.google.gson.internal.p220a.ReflectiveTypeAdapterFactory;
import com.google.gson.internal.p220a.SqlDateTypeAdapter;
import com.google.gson.internal.p220a.TimeTypeAdapter;
import com.google.gson.internal.p220a.TypeAdapters;
import com.google.gson.p219a.TypeToken;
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
/* loaded from: classes.dex */
public final class Gson {

    /* renamed from: a */
    static final boolean f23262a = false;

    /* renamed from: b */
    static final boolean f23263b = false;

    /* renamed from: c */
    static final boolean f23264c = false;

    /* renamed from: d */
    static final boolean f23265d = true;

    /* renamed from: e */
    static final boolean f23266e = false;

    /* renamed from: f */
    static final boolean f23267f = false;

    /* renamed from: g */
    static final boolean f23268g = false;

    /* renamed from: y */
    private static final TypeToken<?> f23269y = TypeToken.m13866c(Object.class);

    /* renamed from: z */
    private static final String f23270z = ")]}'\n";

    /* renamed from: A */
    private final ThreadLocal<Map<TypeToken<?>, C4157a<?>>> f23271A;

    /* renamed from: B */
    private final Map<TypeToken<?>, TypeAdapter<?>> f23272B;

    /* renamed from: C */
    private final ConstructorConstructor f23273C;

    /* renamed from: D */
    private final JsonAdapterAnnotationTypeAdapterFactory f23274D;

    /* renamed from: h */
    final List<TypeAdapterFactory> f23275h;

    /* renamed from: i */
    final Excluder f23276i;

    /* renamed from: j */
    final FieldNamingStrategy f23277j;

    /* renamed from: k */
    final Map<Type, InstanceCreator<?>> f23278k;

    /* renamed from: l */
    final boolean f23279l;

    /* renamed from: m */
    final boolean f23280m;

    /* renamed from: n */
    final boolean f23281n;

    /* renamed from: o */
    final boolean f23282o;

    /* renamed from: p */
    final boolean f23283p;

    /* renamed from: q */
    final boolean f23284q;

    /* renamed from: r */
    final boolean f23285r;

    /* renamed from: s */
    final String f23286s;

    /* renamed from: t */
    final int f23287t;

    /* renamed from: u */
    final int f23288u;

    /* renamed from: v */
    final LongSerializationPolicy f23289v;

    /* renamed from: w */
    final List<TypeAdapterFactory> f23290w;

    /* renamed from: x */
    final List<TypeAdapterFactory> f23291x;

    public Gson() {
        this(Excluder.f23531a, FieldNamingPolicy.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, LongSerializationPolicy.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Gson(Excluder dVar, FieldNamingStrategy dVar2, Map<Type, InstanceCreator<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, LongSerializationPolicy longSerializationPolicy, String str, int i, int i2, List<TypeAdapterFactory> list, List<TypeAdapterFactory> list2, List<TypeAdapterFactory> list3) {
        this.f23271A = new ThreadLocal<>();
        this.f23272B = new ConcurrentHashMap();
        this.f23276i = dVar;
        this.f23277j = dVar2;
        this.f23278k = map;
        this.f23273C = new ConstructorConstructor(map);
        this.f23279l = z;
        this.f23280m = z2;
        this.f23281n = z3;
        this.f23282o = z4;
        this.f23283p = z5;
        this.f23284q = z6;
        this.f23285r = z7;
        this.f23289v = longSerializationPolicy;
        this.f23286s = str;
        this.f23287t = i;
        this.f23288u = i2;
        this.f23290w = list;
        this.f23291x = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.f23448Y);
        arrayList.add(ObjectTypeAdapter.f23384a);
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.f23427D);
        arrayList.add(TypeAdapters.f23462m);
        arrayList.add(TypeAdapters.f23456g);
        arrayList.add(TypeAdapters.f23458i);
        arrayList.add(TypeAdapters.f23460k);
        TypeAdapter<Number> a = m13850a(longSerializationPolicy);
        arrayList.add(TypeAdapters.m13681a(Long.TYPE, Long.class, a));
        arrayList.add(TypeAdapters.m13681a(Double.TYPE, Double.class, m13827a(z7)));
        arrayList.add(TypeAdapters.m13681a(Float.TYPE, Float.class, m13822b(z7)));
        arrayList.add(TypeAdapters.f23473x);
        arrayList.add(TypeAdapters.f23464o);
        arrayList.add(TypeAdapters.f23466q);
        arrayList.add(TypeAdapters.m13682a(AtomicLong.class, m13843a(a)));
        arrayList.add(TypeAdapters.m13682a(AtomicLongArray.class, m13825b(a)));
        arrayList.add(TypeAdapters.f23468s);
        arrayList.add(TypeAdapters.f23475z);
        arrayList.add(TypeAdapters.f23429F);
        arrayList.add(TypeAdapters.f23431H);
        arrayList.add(TypeAdapters.m13682a(BigDecimal.class, TypeAdapters.f23425B));
        arrayList.add(TypeAdapters.m13682a(BigInteger.class, TypeAdapters.f23426C));
        arrayList.add(TypeAdapters.f23433J);
        arrayList.add(TypeAdapters.f23435L);
        arrayList.add(TypeAdapters.f23439P);
        arrayList.add(TypeAdapters.f23441R);
        arrayList.add(TypeAdapters.f23446W);
        arrayList.add(TypeAdapters.f23437N);
        arrayList.add(TypeAdapters.f23453d);
        arrayList.add(DateTypeAdapter.f23364a);
        arrayList.add(TypeAdapters.f23444U);
        arrayList.add(TimeTypeAdapter.f23406a);
        arrayList.add(SqlDateTypeAdapter.f23404a);
        arrayList.add(TypeAdapters.f23442S);
        arrayList.add(ArrayTypeAdapter.f23356a);
        arrayList.add(TypeAdapters.f23451b);
        arrayList.add(new CollectionTypeAdapterFactory(this.f23273C));
        arrayList.add(new MapTypeAdapterFactory(this.f23273C, z2));
        this.f23274D = new JsonAdapterAnnotationTypeAdapterFactory(this.f23273C);
        arrayList.add(this.f23274D);
        arrayList.add(TypeAdapters.f23449Z);
        arrayList.add(new ReflectiveTypeAdapterFactory(this.f23273C, dVar2, dVar, this.f23274D));
        this.f23275h = Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public GsonBuilder m13852a() {
        return new GsonBuilder(this);
    }

    /* renamed from: b */
    public Excluder m13826b() {
        return this.f23276i;
    }

    /* renamed from: c */
    public FieldNamingStrategy m13821c() {
        return this.f23277j;
    }

    /* renamed from: d */
    public boolean m13820d() {
        return this.f23279l;
    }

    /* renamed from: e */
    public boolean m13819e() {
        return this.f23282o;
    }

    /* renamed from: a */
    private TypeAdapter<Number> m13827a(boolean z) {
        if (z) {
            return TypeAdapters.f23471v;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.e.1
            /* renamed from: a */
            public Double mo9774b(JsonReader aVar) throws IOException {
                if (aVar.mo13473f() != JsonToken.NULL) {
                    return Double.valueOf(aVar.mo13468k());
                }
                aVar.mo13469j();
                return null;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo9776a(JsonWriter cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.mo13429f();
                    return;
                }
                Gson.m13851a(number.doubleValue());
                cVar.mo13444a(number);
            }
        };
    }

    /* renamed from: b */
    private TypeAdapter<Number> m13822b(boolean z) {
        if (z) {
            return TypeAdapters.f23470u;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.e.2
            /* renamed from: a */
            public Float mo9774b(JsonReader aVar) throws IOException {
                if (aVar.mo13473f() != JsonToken.NULL) {
                    return Float.valueOf((float) aVar.mo13468k());
                }
                aVar.mo13469j();
                return null;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo9776a(JsonWriter cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.mo13429f();
                    return;
                }
                Gson.m13851a(number.floatValue());
                cVar.mo13444a(number);
            }
        };
    }

    /* renamed from: a */
    static void m13851a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: a */
    private static TypeAdapter<Number> m13850a(LongSerializationPolicy longSerializationPolicy) {
        if (longSerializationPolicy == LongSerializationPolicy.DEFAULT) {
            return TypeAdapters.f23469t;
        }
        return new TypeAdapter<Number>() { // from class: com.google.gson.e.3
            /* renamed from: a */
            public Number mo9774b(JsonReader aVar) throws IOException {
                if (aVar.mo13473f() != JsonToken.NULL) {
                    return Long.valueOf(aVar.mo13467l());
                }
                aVar.mo13469j();
                return null;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo9776a(JsonWriter cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.mo13429f();
                } else {
                    cVar.mo13439b(number.toString());
                }
            }
        };
    }

    /* renamed from: a */
    private static TypeAdapter<AtomicLong> m13843a(final TypeAdapter<Number> sVar) {
        return new TypeAdapter<AtomicLong>() { // from class: com.google.gson.e.4
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo9776a(JsonWriter cVar, AtomicLong atomicLong) throws IOException {
                TypeAdapter.this.mo9776a(cVar, (JsonWriter) Long.valueOf(atomicLong.get()));
            }

            /* renamed from: a */
            public AtomicLong mo9774b(JsonReader aVar) throws IOException {
                return new AtomicLong(((Number) TypeAdapter.this.mo9774b(aVar)).longValue());
            }
        }.m13494a();
    }

    /* renamed from: b */
    private static TypeAdapter<AtomicLongArray> m13825b(final TypeAdapter<Number> sVar) {
        return new TypeAdapter<AtomicLongArray>() { // from class: com.google.gson.e.5
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo9776a(JsonWriter cVar, AtomicLongArray atomicLongArray) throws IOException {
                cVar.mo13441b();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    TypeAdapter.this.mo9776a(cVar, (JsonWriter) Long.valueOf(atomicLongArray.get(i)));
                }
                cVar.mo13437c();
            }

            /* renamed from: a */
            public AtomicLongArray mo9774b(JsonReader aVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                aVar.mo13487a();
                while (aVar.mo13474e()) {
                    arrayList.add(Long.valueOf(((Number) TypeAdapter.this.mo9774b(aVar)).longValue()));
                }
                aVar.mo13482b();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            }
        }.m13494a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T> TypeAdapter<T> m13849a(TypeToken<T> aVar) {
        TypeAdapter<T> sVar = (TypeAdapter<T>) this.f23272B.get(aVar == null ? f23269y : aVar);
        if (sVar != null) {
            return sVar;
        }
        Map<TypeToken<?>, C4157a<?>> map = this.f23271A.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.f23271A.set(map);
            z = true;
        }
        C4157a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            C4157a<?> aVar3 = new C4157a<>();
            map.put(aVar, aVar3);
            for (TypeAdapterFactory tVar : this.f23275h) {
                TypeAdapter sVar2 = (TypeAdapter<T>) tVar.mo13421a(this, aVar);
                if (sVar2 != null) {
                    aVar3.m13808a((TypeAdapter<?>) sVar2);
                    this.f23272B.put(aVar, sVar2);
                    return sVar2;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.5) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z) {
                this.f23271A.remove();
            }
        }
    }

    /* renamed from: a */
    public <T> TypeAdapter<T> m13841a(TypeAdapterFactory tVar, TypeToken<T> aVar) {
        if (!this.f23275h.contains(tVar)) {
            tVar = this.f23274D;
        }
        boolean z = false;
        for (TypeAdapterFactory tVar2 : this.f23275h) {
            if (z) {
                TypeAdapter<T> a = tVar2.mo13421a(this, aVar);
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
    public <T> TypeAdapter<T> m13836a(Class<T> cls) {
        return m13849a((TypeToken) TypeToken.m13866c((Class) cls));
    }

    /* renamed from: a */
    public JsonElement m13835a(Object obj) {
        if (obj == null) {
            return JsonNull.f23558a;
        }
        return m13832a(obj, obj.getClass());
    }

    /* renamed from: a */
    public JsonElement m13832a(Object obj, Type type) {
        JsonTreeWriter fVar = new JsonTreeWriter();
        m13831a(obj, type, fVar);
        return fVar.m13708a();
    }

    /* renamed from: b */
    public String m13824b(Object obj) {
        if (obj == null) {
            return m13848a((JsonElement) JsonNull.f23558a);
        }
        return m13823b(obj, obj.getClass());
    }

    /* renamed from: b */
    public String m13823b(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        m13830a(obj, type, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    public void m13833a(Object obj, Appendable appendable) throws JsonIOException {
        if (obj != null) {
            m13830a(obj, obj.getClass(), appendable);
        } else {
            m13846a((JsonElement) JsonNull.f23558a, appendable);
        }
    }

    /* renamed from: a */
    public void m13830a(Object obj, Type type, Appendable appendable) throws JsonIOException {
        try {
            m13831a(obj, type, m13837a(Streams.m13552a(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    /* renamed from: a */
    public void m13831a(Object obj, Type type, JsonWriter cVar) throws JsonIOException {
        TypeAdapter a = m13849a((TypeToken) TypeToken.m13867b(type));
        boolean g = cVar.m13428g();
        cVar.m13438b(true);
        boolean h = cVar.m13427h();
        cVar.m13435c(this.f23282o);
        boolean i = cVar.m13426i();
        cVar.m13432d(this.f23279l);
        try {
            try {
                a.mo9776a(cVar, (JsonWriter) obj);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            cVar.m13438b(g);
            cVar.m13435c(h);
            cVar.m13432d(i);
        }
    }

    /* renamed from: a */
    public String m13848a(JsonElement kVar) {
        StringWriter stringWriter = new StringWriter();
        m13846a(kVar, (Appendable) stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    public void m13846a(JsonElement kVar, Appendable appendable) throws JsonIOException {
        try {
            m13847a(kVar, m13837a(Streams.m13552a(appendable)));
        } catch (IOException e) {
            throw new JsonIOException(e);
        }
    }

    /* renamed from: a */
    public JsonWriter m13837a(Writer writer) throws IOException {
        if (this.f23281n) {
            writer.write(f23270z);
        }
        JsonWriter cVar = new JsonWriter(writer);
        if (this.f23283p) {
            cVar.m13436c("  ");
        }
        cVar.m13432d(this.f23279l);
        return cVar;
    }

    /* renamed from: a */
    public JsonReader m13840a(Reader reader) {
        JsonReader aVar = new JsonReader(reader);
        aVar.m13483a(this.f23284q);
        return aVar;
    }

    /* renamed from: a */
    public void m13847a(JsonElement kVar, JsonWriter cVar) throws JsonIOException {
        boolean g = cVar.m13428g();
        cVar.m13438b(true);
        boolean h = cVar.m13427h();
        cVar.m13435c(this.f23282o);
        boolean i = cVar.m13426i();
        cVar.m13432d(this.f23279l);
        try {
            try {
                Streams.m13554a(kVar, cVar);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } finally {
            cVar.m13438b(g);
            cVar.m13435c(h);
            cVar.m13432d(i);
        }
    }

    /* renamed from: a */
    public <T> T m13829a(String str, Class<T> cls) throws JsonSyntaxException {
        return (T) Primitives.m13559a((Class) cls).cast(m13828a(str, (Type) cls));
    }

    /* renamed from: a */
    public <T> T m13828a(String str, Type type) throws JsonSyntaxException {
        if (str == null) {
            return null;
        }
        return (T) m13838a((Reader) new StringReader(str), type);
    }

    /* renamed from: a */
    public <T> T m13839a(Reader reader, Class<T> cls) throws JsonSyntaxException, JsonIOException {
        JsonReader a = m13840a(reader);
        Object a2 = m13842a(a, (Type) cls);
        m13834a(a2, a);
        return (T) Primitives.m13559a((Class) cls).cast(a2);
    }

    /* renamed from: a */
    public <T> T m13838a(Reader reader, Type type) throws JsonIOException, JsonSyntaxException {
        JsonReader a = m13840a(reader);
        T t = (T) m13842a(a, type);
        m13834a(t, a);
        return t;
    }

    /* renamed from: a */
    private static void m13834a(Object obj, JsonReader aVar) {
        if (obj != null) {
            try {
                if (aVar.mo13473f() != JsonToken.END_DOCUMENT) {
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
    public <T> T m13842a(JsonReader aVar, Type type) throws JsonIOException, JsonSyntaxException {
        boolean q = aVar.m13462q();
        boolean z = true;
        aVar.m13483a(true);
        try {
            try {
                try {
                    aVar.mo13473f();
                    z = false;
                    T b = m13849a((TypeToken) TypeToken.m13867b(type)).mo9774b(aVar);
                    aVar.m13483a(q);
                    return b;
                } catch (IOException e) {
                    throw new JsonSyntaxException(e);
                } catch (IllegalStateException e2) {
                    throw new JsonSyntaxException(e2);
                }
            } catch (EOFException e3) {
                if (z) {
                    aVar.m13483a(q);
                    return null;
                }
                throw new JsonSyntaxException(e3);
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e4.getMessage(), e4);
            }
        } catch (Throwable th) {
            aVar.m13483a(q);
            throw th;
        }
    }

    /* renamed from: a */
    public <T> T m13845a(JsonElement kVar, Class<T> cls) throws JsonSyntaxException {
        return (T) Primitives.m13559a((Class) cls).cast(m13844a(kVar, (Type) cls));
    }

    /* renamed from: a */
    public <T> T m13844a(JsonElement kVar, Type type) throws JsonSyntaxException {
        if (kVar == null) {
            return null;
        }
        return (T) m13842a((JsonReader) new JsonTreeReader(kVar), type);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Gson.java */
    /* renamed from: com.google.gson.e$a */
    /* loaded from: classes.dex */
    public static class C4157a<T> extends TypeAdapter<T> {

        /* renamed from: a */
        private TypeAdapter<T> f23296a;

        C4157a() {
        }

        /* renamed from: a */
        public void m13808a(TypeAdapter<T> sVar) {
            if (this.f23296a == null) {
                this.f23296a = sVar;
                return;
            }
            throw new AssertionError();
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: b */
        public T mo9774b(JsonReader aVar) throws IOException {
            TypeAdapter<T> sVar = this.f23296a;
            if (sVar != null) {
                return sVar.mo9774b(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public void mo9776a(JsonWriter cVar, T t) throws IOException {
            TypeAdapter<T> sVar = this.f23296a;
            if (sVar != null) {
                sVar.mo9776a(cVar, (JsonWriter) t);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f23279l + ",factories:" + this.f23275h + ",instanceCreators:" + this.f23273C + C1493g.f10008d;
    }
}
