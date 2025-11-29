package tencent.p468oa;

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
import tencent.p530qa.C4569g;
import tencent.p530qa.Excluder;
import tencent.p561ra.ArrayTypeAdapter;
import tencent.p561ra.C5103j;
import tencent.p561ra.C5142p;
import tencent.p561ra.C5143q;
import tencent.p561ra.CollectionTypeAdapterFactory;
import tencent.p561ra.DateTypeAdapter;
import tencent.p561ra.JsonAdapterAnnotationTypeAdapterFactory;
import tencent.p561ra.MapTypeAdapterFactory;
import tencent.p561ra.ObjectTypeAdapter;
import tencent.p561ra.SqlDateTypeAdapter;
import tencent.p561ra.TimeTypeAdapter;
import tencent.p561ra.TypeAdapters;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;
import tencent.p685va.MalformedJsonException;

/* compiled from: Gson.java */
/* renamed from: tencent.oa.j */
/* loaded from: classes.dex */
public final class C4098j {

    /* renamed from: m */
    public static final TypeToken<?> f16346m = TypeToken.get(Object.class);

    /* renamed from: a */
    public final ThreadLocal<Map<TypeToken<?>, C4099a<?>>> f16347a;

    /* renamed from: b */
    public final Map<TypeToken<?>, AbstractC4102z<?>> f16348b;

    /* renamed from: c */
    public final C4569g f16349c;

    /* renamed from: d */
    public final JsonAdapterAnnotationTypeAdapterFactory f16350d;

    /* renamed from: e */
    public final List<TypeAdapterFactory> f16351e;

    /* renamed from: f */
    public final boolean f16352f;

    /* renamed from: g */
    public final boolean f16353g;

    /* renamed from: h */
    public final boolean f16354h;

    /* renamed from: i */
    public final boolean f16355i;

    /* renamed from: j */
    public final boolean f16356j;

    /* renamed from: k */
    public final List<TypeAdapterFactory> f16357k;

    /* renamed from: l */
    public final List<TypeAdapterFactory> f16358l;

    /* compiled from: Gson.java */
    /* renamed from: tencent.oa.j$a */
    /* loaded from: classes.dex */
    public static class C4099a<T> extends AbstractC4102z<T> {

        /* renamed from: a */
        public AbstractC4102z<T> f16359a;

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public T mo3803a(JsonReader aVar) {
            AbstractC4102z<T> zVar = this.f16359a;
            if (zVar != null) {
                return zVar.mo3803a(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, T t) {
            AbstractC4102z<T> zVar = this.f16359a;
            if (zVar != null) {
                zVar.mo3802b(cVar, t);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public C4098j() {
        this(Excluder.f18073c, FieldNamingPolicy.f16337a, Collections.emptyMap(), false, false, false, true, false, false, false, LongSerializationPolicy.f16364a, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    /* renamed from: a */
    public static void m5370a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* renamed from: b */
    public <T> T m5369b(String str, Class<T> cls) {
        Object c = m5368c(str, cls);
        if (cls == Integer.TYPE) {
            cls = (Class<T>) Integer.class;
        } else if (cls == Float.TYPE) {
            cls = (Class<T>) Float.class;
        } else if (cls == Byte.TYPE) {
            cls = (Class<T>) Byte.class;
        } else if (cls == Double.TYPE) {
            cls = (Class<T>) Double.class;
        } else if (cls == Long.TYPE) {
            cls = (Class<T>) Long.class;
        } else if (cls == Character.TYPE) {
            cls = (Class<T>) Character.class;
        } else if (cls == Boolean.TYPE) {
            cls = (Class<T>) Boolean.class;
        } else if (cls == Short.TYPE) {
            cls = (Class<T>) Short.class;
        } else if (cls == Void.TYPE) {
            cls = (Class<T>) Void.class;
        }
        return cls.cast(c);
    }

    /* renamed from: c */
    public <T> T m5368c(String str, Type type) {
        T t = null;
        if (str == null) {
            return null;
        }
        JsonReader f = m5365f(new StringReader(str));
        boolean z = f.f22518b;
        boolean z2 = true;
        try {
            try {
                try {
                    try {
                        f.mo2257w0();
                        z2 = false;
                        t = m5367d(TypeToken.get(type)).mo3803a(f);
                    } catch (IllegalStateException e) {
                        throw new JsonSyntaxException(e);
                    }
                } catch (AssertionError e2) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e2.getMessage());
                    assertionError.initCause(e2);
                    throw assertionError;
                }
            } catch (EOFException e3) {
                if (!z2) {
                    throw new JsonSyntaxException(e3);
                }
            } catch (IOException e4) {
                throw new JsonSyntaxException(e4);
            }
            if (t != null) {
                try {
                    if (f.mo2257w0() != JsonToken.END_DOCUMENT) {
                        throw new JsonIOException("JSON document was not fully consumed.");
                    }
                } catch (MalformedJsonException e5) {
                    throw new JsonSyntaxException(e5);
                } catch (IOException e6) {
                    throw new JsonIOException(e6);
                }
            }
            return t;
        } finally {
            f.f22518b = z;
        }
    }

    /* renamed from: d */
    public <T> AbstractC4102z<T> m5367d(TypeToken<T> aVar) {
        AbstractC4102z<T> zVar = (AbstractC4102z<T>) this.f16348b.get(aVar == null ? f16346m : aVar);
        if (zVar != null) {
            return zVar;
        }
        Map<TypeToken<?>, C4099a<?>> map = this.f16347a.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.f16347a.set(map);
            z = true;
        }
        C4099a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            C4099a<?> aVar3 = new C4099a<>();
            map.put(aVar, aVar3);
            for (TypeAdapterFactory a0Var : this.f16351e) {
                AbstractC4102z<T> a = a0Var.mo3804a(this, aVar);
                if (a != null) {
                    if (aVar3.f16359a == null) {
                        aVar3.f16359a = a;
                        this.f16348b.put(aVar, a);
                        return a;
                    }
                    throw new AssertionError();
                }
            }
            throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z) {
                this.f16347a.remove();
            }
        }
    }

    /* renamed from: e */
    public <T> AbstractC4102z<T> m5366e(TypeAdapterFactory a0Var, TypeToken<T> aVar) {
        if (!this.f16351e.contains(a0Var)) {
            a0Var = this.f16350d;
        }
        boolean z = false;
        for (TypeAdapterFactory a0Var2 : this.f16351e) {
            if (z) {
                AbstractC4102z<T> a = a0Var2.mo3804a(this, aVar);
                if (a != null) {
                    return a;
                }
            } else if (a0Var2 == a0Var) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    /* renamed from: f */
    public JsonReader m5365f(Reader reader) {
        JsonReader aVar = new JsonReader(reader);
        aVar.f22518b = this.f16356j;
        return aVar;
    }

    /* renamed from: g */
    public JsonWriter m5364g(Writer writer) {
        if (this.f16353g) {
            writer.write(")]}'\n");
        }
        JsonWriter cVar = new JsonWriter(writer);
        if (this.f16355i) {
            cVar.f22548d = "  ";
            cVar.f22549e = ": ";
        }
        cVar.f22553i = this.f16352f;
        return cVar;
    }

    /* renamed from: h */
    public String m5363h(Object obj) {
        if (obj == null) {
            JsonElement oVar = JsonNull.f16361a;
            StringWriter stringWriter = new StringWriter();
            try {
                m5362i(oVar, m5364g(stringWriter));
                return stringWriter.toString();
            } catch (IOException e) {
                throw new JsonIOException(e);
            }
        } else {
            Type type = obj.getClass();
            StringWriter stringWriter2 = new StringWriter();
            try {
                m5361j(obj, type, m5364g(stringWriter2));
                return stringWriter2.toString();
            } catch (IOException e2) {
                throw new JsonIOException(e2);
            }
        }
    }

    /* renamed from: i */
    public void m5362i(JsonElement oVar, JsonWriter cVar) {
        boolean z = cVar.f22550f;
        cVar.f22550f = true;
        boolean z2 = cVar.f22551g;
        cVar.f22551g = this.f16354h;
        boolean z3 = cVar.f22553i;
        cVar.f22553i = this.f16352f;
        try {
            try {
                TypeAdapters.f19810X.mo3802b(cVar, oVar);
            } catch (IOException e) {
                throw new JsonIOException(e);
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } finally {
            cVar.f22550f = z;
            cVar.f22551g = z2;
            cVar.f22553i = z3;
        }
    }

    /* renamed from: j */
    public void m5361j(Object obj, Type type, JsonWriter cVar) {
        AbstractC4102z d = m5367d(TypeToken.get(type));
        boolean z = cVar.f22550f;
        cVar.f22550f = true;
        boolean z2 = cVar.f22551g;
        cVar.f22551g = this.f16354h;
        boolean z3 = cVar.f22553i;
        cVar.f22553i = this.f16352f;
        try {
            try {
                try {
                    d.mo3802b(cVar, obj);
                } catch (IOException e) {
                    throw new JsonIOException(e);
                }
            } catch (AssertionError e2) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e2.getMessage());
                assertionError.initCause(e2);
                throw assertionError;
            }
        } finally {
            cVar.f22550f = z;
            cVar.f22551g = z2;
            cVar.f22553i = z3;
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f16352f + ",factories:" + this.f16351e + ",instanceCreators:" + this.f16349c + "}";
    }

    public C4098j(Excluder oVar, FieldNamingStrategy dVar, Map<Type, InstanceCreator<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, LongSerializationPolicy xVar, String str, int i, int i2, List<TypeAdapterFactory> list, List<TypeAdapterFactory> list2, List<TypeAdapterFactory> list3) {
        AbstractC4102z zVar;
        AbstractC4102z zVar2;
        AbstractC4102z zVar3;
        this.f16347a = new ThreadLocal<>();
        this.f16348b = new ConcurrentHashMap();
        C4569g gVar = new C4569g(map);
        this.f16349c = gVar;
        this.f16352f = z;
        this.f16353g = z3;
        this.f16354h = z4;
        this.f16355i = z5;
        this.f16356j = z6;
        this.f16357k = list;
        this.f16358l = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(TypeAdapters.f19811Y);
        arrayList.add(ObjectTypeAdapter.f19756b);
        arrayList.add(oVar);
        arrayList.addAll(list3);
        arrayList.add(TypeAdapters.f19790D);
        arrayList.add(TypeAdapters.f19825m);
        arrayList.add(TypeAdapters.f19819g);
        arrayList.add(TypeAdapters.f19821i);
        arrayList.add(TypeAdapters.f19823k);
        if (xVar == LongSerializationPolicy.f16364a) {
            zVar = TypeAdapters.f19832t;
        } else {
            zVar = new C4095g();
        }
        arrayList.add(new C5143q(Long.TYPE, Long.class, zVar));
        Class cls = Double.TYPE;
        if (z7) {
            zVar2 = TypeAdapters.f19834v;
        } else {
            zVar2 = new Gson(this);
        }
        arrayList.add(new C5143q(cls, Double.class, zVar2));
        Class cls2 = Float.TYPE;
        if (z7) {
            zVar3 = TypeAdapters.f19833u;
        } else {
            zVar3 = new C4094f(this);
        }
        arrayList.add(new C5143q(cls2, Float.class, zVar3));
        arrayList.add(TypeAdapters.f19836x);
        arrayList.add(TypeAdapters.f19827o);
        arrayList.add(TypeAdapters.f19829q);
        arrayList.add(new C5142p(AtomicLong.class, new TypeAdapter(new C4096h(zVar))));
        arrayList.add(new C5142p(AtomicLongArray.class, new TypeAdapter(new C4097i(zVar))));
        arrayList.add(TypeAdapters.f19831s);
        arrayList.add(TypeAdapters.f19838z);
        arrayList.add(TypeAdapters.f19792F);
        arrayList.add(TypeAdapters.f19794H);
        arrayList.add(new C5142p(BigDecimal.class, TypeAdapters.f19788B));
        arrayList.add(new C5142p(BigInteger.class, TypeAdapters.f19789C));
        arrayList.add(TypeAdapters.f19796J);
        arrayList.add(TypeAdapters.f19798L);
        arrayList.add(TypeAdapters.f19802P);
        arrayList.add(TypeAdapters.f19804R);
        arrayList.add(TypeAdapters.f19809W);
        arrayList.add(TypeAdapters.f19800N);
        arrayList.add(TypeAdapters.f19816d);
        arrayList.add(DateTypeAdapter.f19738b);
        arrayList.add(TypeAdapters.f19807U);
        arrayList.add(TimeTypeAdapter.f19776b);
        arrayList.add(SqlDateTypeAdapter.f19774b);
        arrayList.add(TypeAdapters.f19805S);
        arrayList.add(ArrayTypeAdapter.f19732c);
        arrayList.add(TypeAdapters.f19814b);
        arrayList.add(new CollectionTypeAdapterFactory(gVar));
        arrayList.add(new MapTypeAdapterFactory(gVar, z2));
        JsonAdapterAnnotationTypeAdapterFactory dVar2 = new JsonAdapterAnnotationTypeAdapterFactory(gVar);
        this.f16350d = dVar2;
        arrayList.add(dVar2);
        arrayList.add(TypeAdapters.f19812Z);
        arrayList.add(new C5103j(gVar, dVar, oVar, dVar2));
        this.f16351e = Collections.unmodifiableList(arrayList);
    }
}
