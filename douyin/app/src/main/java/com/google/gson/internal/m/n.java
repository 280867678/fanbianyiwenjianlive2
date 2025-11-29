package com.google.gson.internal.m;

import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* compiled from: TypeAdapters.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public static final com.google.gson.s<Class> f7272a = new k().a();

    /* renamed from: b  reason: collision with root package name */
    public static final com.google.gson.t f7273b = a(Class.class, f7272a);

    /* renamed from: c  reason: collision with root package name */
    public static final com.google.gson.s<BitSet> f7274c = new v().a();

    /* renamed from: d  reason: collision with root package name */
    public static final com.google.gson.t f7275d = a(BitSet.class, f7274c);
    public static final com.google.gson.s<Boolean> e = new d0();
    public static final com.google.gson.s<Boolean> f = new e0();
    public static final com.google.gson.t g = a(Boolean.TYPE, Boolean.class, e);
    public static final com.google.gson.s<Number> h = new f0();
    public static final com.google.gson.t i = a(Byte.TYPE, Byte.class, h);
    public static final com.google.gson.s<Number> j = new g0();
    public static final com.google.gson.t k = a(Short.TYPE, Short.class, j);
    public static final com.google.gson.s<Number> l = new h0();
    public static final com.google.gson.t m = a(Integer.TYPE, Integer.class, l);
    public static final com.google.gson.s<AtomicInteger> n = new i0().a();
    public static final com.google.gson.t o = a(AtomicInteger.class, n);
    public static final com.google.gson.s<AtomicBoolean> p = new j0().a();
    public static final com.google.gson.t q = a(AtomicBoolean.class, p);
    public static final com.google.gson.s<AtomicIntegerArray> r = new a().a();
    public static final com.google.gson.t s = a(AtomicIntegerArray.class, r);
    public static final com.google.gson.s<Number> t = new b();
    public static final com.google.gson.s<Number> u = new c();
    public static final com.google.gson.s<Number> v = new d();
    public static final com.google.gson.s<Number> w = new e();
    public static final com.google.gson.t x = a(Number.class, w);
    public static final com.google.gson.s<Character> y = new f();
    public static final com.google.gson.t z = a(Character.TYPE, Character.class, y);
    public static final com.google.gson.s<String> A = new g();
    public static final com.google.gson.s<BigDecimal> B = new h();
    public static final com.google.gson.s<BigInteger> C = new i();
    public static final com.google.gson.t D = a(String.class, A);
    public static final com.google.gson.s<StringBuilder> E = new j();
    public static final com.google.gson.t F = a(StringBuilder.class, E);
    public static final com.google.gson.s<StringBuffer> G = new l();
    public static final com.google.gson.t H = a(StringBuffer.class, G);
    public static final com.google.gson.s<URL> I = new m();
    public static final com.google.gson.t J = a(URL.class, I);
    public static final com.google.gson.s<URI> K = new C0248n();
    public static final com.google.gson.t L = a(URI.class, K);
    public static final com.google.gson.s<InetAddress> M = new o();
    public static final com.google.gson.t N = b(InetAddress.class, M);
    public static final com.google.gson.s<UUID> O = new p();
    public static final com.google.gson.t P = a(UUID.class, O);
    public static final com.google.gson.s<Currency> Q = new q().a();
    public static final com.google.gson.t R = a(Currency.class, Q);
    public static final com.google.gson.t S = new r();
    public static final com.google.gson.s<Calendar> T = new s();
    public static final com.google.gson.t U = b(Calendar.class, GregorianCalendar.class, T);
    public static final com.google.gson.s<Locale> V = new t();
    public static final com.google.gson.t W = a(Locale.class, V);
    public static final com.google.gson.s<com.google.gson.k> X = new u();
    public static final com.google.gson.t Y = b(com.google.gson.k.class, X);
    public static final com.google.gson.t Z = new w();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    public static class a0 implements com.google.gson.t {
        final /* synthetic */ Class o0;
        final /* synthetic */ Class p0;
        final /* synthetic */ com.google.gson.s q0;

        a0(Class cls, Class cls2, com.google.gson.s sVar) {
            this.o0 = cls;
            this.p0 = cls2;
            this.q0 = sVar;
        }

        @Override // com.google.gson.t
        public <T> com.google.gson.s<T> a(com.google.gson.e eVar, com.google.gson.u.a<T> aVar) {
            Class<? super T> a2 = aVar.a();
            if (a2 == this.o0 || a2 == this.p0) {
                return this.q0;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.o0.getName() + "+" + this.p0.getName() + ",adapter=" + this.q0 + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    public static class b0 implements com.google.gson.t {
        final /* synthetic */ Class o0;
        final /* synthetic */ com.google.gson.s p0;

        /* compiled from: TypeAdapters.java */
        /* loaded from: classes.dex */
        class a extends com.google.gson.s<T1> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Class f7276a;

            a(Class cls) {
                this.f7276a = cls;
            }

            @Override // com.google.gson.s
            public void a(com.google.gson.stream.c cVar, T1 t1) throws IOException {
                b0.this.p0.a(cVar, (com.google.gson.stream.c) t1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, T1] */
            /* JADX WARN: Unknown variable types count: 1 */
            @Override // com.google.gson.s
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public T1 a(com.google.gson.stream.a r4) throws java.io.IOException {
                /*
                    r3 = this;
                    com.google.gson.internal.m.n$b0 r0 = com.google.gson.internal.m.n.b0.this
                    com.google.gson.s r0 = r0.p0
                    java.lang.Object r4 = r0.a(r4)
                    if (r4 == 0) goto L_0x0040
                    java.lang.Class r0 = r3.f7276a
                    boolean r0 = r0.isInstance(r4)
                    if (r0 == 0) goto L_0x0013
                    goto L_0x0040
                L_0x0013:
                    com.google.gson.JsonSyntaxException r0 = new com.google.gson.JsonSyntaxException
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>()
                    java.lang.String r2 = "Expected a "
                    r1.append(r2)
                    java.lang.Class r2 = r3.f7276a
                    java.lang.String r2 = r2.getName()
                    r1.append(r2)
                    java.lang.String r2 = " but was "
                    r1.append(r2)
                    java.lang.Class r4 = r4.getClass()
                    java.lang.String r4 = r4.getName()
                    r1.append(r4)
                    java.lang.String r4 = r1.toString()
                    r0.<init>(r4)
                    throw r0
                L_0x0040:
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.m.n.b0.a.a(com.google.gson.stream.a):java.lang.Object");
            }
        }

        b0(Class cls, com.google.gson.s sVar) {
            this.o0 = cls;
            this.p0 = sVar;
        }

        @Override // com.google.gson.t
        public <T2> com.google.gson.s<T2> a(com.google.gson.e eVar, com.google.gson.u.a<T2> aVar) {
            Class<? super T2> a2 = aVar.a();
            if (!this.o0.isAssignableFrom(a2)) {
                return null;
            }
            return new a(a2);
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.o0.getName() + ",adapter=" + this.p0 + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class c0 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7278a = new int[JsonToken.values().length];

        static {
            try {
                f7278a[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7278a[JsonToken.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7278a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7278a[JsonToken.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7278a[JsonToken.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7278a[JsonToken.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7278a[JsonToken.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7278a[JsonToken.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7278a[JsonToken.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7278a[JsonToken.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    private static final class k0<T extends Enum<T>> extends com.google.gson.s<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, T> f7279a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private final Map<T, String> f7280b = new HashMap();

        public k0(Class<T> cls) {
            T[] enumConstants;
            try {
                for (T t : cls.getEnumConstants()) {
                    String name = t.name();
                    SerializedName serializedName = (SerializedName) cls.getField(name).getAnnotation(SerializedName.class);
                    if (serializedName != null) {
                        name = serializedName.value();
                        for (String str : serializedName.alternate()) {
                            this.f7279a.put(str, t);
                        }
                    }
                    this.f7279a.put(name, t);
                    this.f7280b.put(t, name);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.s
        public /* bridge */ /* synthetic */ void a(com.google.gson.stream.c cVar, Object obj) throws IOException {
            a(cVar, (com.google.gson.stream.c) ((Enum) obj));
        }

        @Override // com.google.gson.s
        public T a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return this.f7279a.get(aVar.e0());
            }
            aVar.d0();
            return null;
        }

        public void a(com.google.gson.stream.c cVar, T t) throws IOException {
            cVar.h(t == null ? null : this.f7280b.get(t));
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class r implements com.google.gson.t {
        r() {
        }

        @Override // com.google.gson.t
        public <T> com.google.gson.s<T> a(com.google.gson.e eVar, com.google.gson.u.a<T> aVar) {
            if (aVar.a() != Timestamp.class) {
                return null;
            }
            return new a(eVar.a((Class) Date.class));
        }

        /* compiled from: TypeAdapters.java */
        /* loaded from: classes.dex */
        class a extends com.google.gson.s<Timestamp> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.google.gson.s f7281a;

            a(com.google.gson.s sVar) {
                this.f7281a = sVar;
            }

            @Override // com.google.gson.s
            public Timestamp a(com.google.gson.stream.a aVar) throws IOException {
                Date date = (Date) this.f7281a.a(aVar);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            public void a(com.google.gson.stream.c cVar, Timestamp timestamp) throws IOException {
                this.f7281a.a(cVar, (com.google.gson.stream.c) timestamp);
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class w implements com.google.gson.t {
        w() {
        }

        @Override // com.google.gson.t
        public <T> com.google.gson.s<T> a(com.google.gson.e eVar, com.google.gson.u.a<T> aVar) {
            Class a2 = aVar.a();
            if (!Enum.class.isAssignableFrom(a2) || a2 == Enum.class) {
                return null;
            }
            if (!a2.isEnum()) {
                a2 = (Class<? super Object>) a2.getSuperclass();
            }
            return new k0(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    public static class x implements com.google.gson.t {
        final /* synthetic */ com.google.gson.u.a o0;
        final /* synthetic */ com.google.gson.s p0;

        x(com.google.gson.u.a aVar, com.google.gson.s sVar) {
            this.o0 = aVar;
            this.p0 = sVar;
        }

        @Override // com.google.gson.t
        public <T> com.google.gson.s<T> a(com.google.gson.e eVar, com.google.gson.u.a<T> aVar) {
            if (aVar.equals(this.o0)) {
                return this.p0;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    public static class y implements com.google.gson.t {
        final /* synthetic */ Class o0;
        final /* synthetic */ com.google.gson.s p0;

        y(Class cls, com.google.gson.s sVar) {
            this.o0 = cls;
            this.p0 = sVar;
        }

        @Override // com.google.gson.t
        public <T> com.google.gson.s<T> a(com.google.gson.e eVar, com.google.gson.u.a<T> aVar) {
            if (aVar.a() == this.o0) {
                return this.p0;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.o0.getName() + ",adapter=" + this.p0 + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    public static class z implements com.google.gson.t {
        final /* synthetic */ Class o0;
        final /* synthetic */ Class p0;
        final /* synthetic */ com.google.gson.s q0;

        z(Class cls, Class cls2, com.google.gson.s sVar) {
            this.o0 = cls;
            this.p0 = cls2;
            this.q0 = sVar;
        }

        @Override // com.google.gson.t
        public <T> com.google.gson.s<T> a(com.google.gson.e eVar, com.google.gson.u.a<T> aVar) {
            Class<? super T> a2 = aVar.a();
            if (a2 == this.o0 || a2 == this.p0) {
                return this.q0;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.p0.getName() + "+" + this.o0.getName() + ",adapter=" + this.q0 + "]";
        }
    }

    private n() {
        throw new UnsupportedOperationException();
    }

    public static <TT> com.google.gson.t a(com.google.gson.u.a<TT> aVar, com.google.gson.s<TT> sVar) {
        return new x(aVar, sVar);
    }

    public static <TT> com.google.gson.t b(Class<TT> cls, Class<? extends TT> cls2, com.google.gson.s<? super TT> sVar) {
        return new a0(cls, cls2, sVar);
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class a extends com.google.gson.s<AtomicIntegerArray> {
        a() {
        }

        @Override // com.google.gson.s
        public AtomicIntegerArray a(com.google.gson.stream.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.Q();
            while (aVar.V()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.a0()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            aVar.T();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        public void a(com.google.gson.stream.c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.Q();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                cVar.m(atomicIntegerArray.get(i));
            }
            cVar.S();
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class b extends com.google.gson.s<Number> {
        b() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Number a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            try {
                return Long.valueOf(aVar.b0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        public void a(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.a(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class c extends com.google.gson.s<Number> {
        c() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Number a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return Float.valueOf((float) aVar.Z());
            }
            aVar.d0();
            return null;
        }

        public void a(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.a(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class d extends com.google.gson.s<Number> {
        d() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Number a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return Double.valueOf(aVar.Z());
            }
            aVar.d0();
            return null;
        }

        public void a(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.a(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class d0 extends com.google.gson.s<Boolean> {
        d0() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Boolean a(com.google.gson.stream.a aVar) throws IOException {
            JsonToken f0 = aVar.f0();
            if (f0 == JsonToken.NULL) {
                aVar.d0();
                return null;
            } else if (f0 == JsonToken.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(aVar.e0()));
            } else {
                return Boolean.valueOf(aVar.Y());
            }
        }

        public void a(com.google.gson.stream.c cVar, Boolean bool) throws IOException {
            cVar.a(bool);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class e extends com.google.gson.s<Number> {
        e() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Number a(com.google.gson.stream.a aVar) throws IOException {
            JsonToken f0 = aVar.f0();
            int i = c0.f7278a[f0.ordinal()];
            if (i == 1 || i == 3) {
                return new LazilyParsedNumber(aVar.e0());
            }
            if (i == 4) {
                aVar.d0();
                return null;
            }
            throw new JsonSyntaxException("Expecting number, got: " + f0);
        }

        public void a(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.a(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class e0 extends com.google.gson.s<Boolean> {
        e0() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Boolean a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return Boolean.valueOf(aVar.e0());
            }
            aVar.d0();
            return null;
        }

        public void a(com.google.gson.stream.c cVar, Boolean bool) throws IOException {
            cVar.h(bool == null ? "null" : bool.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class f extends com.google.gson.s<Character> {
        f() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Character a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            String e0 = aVar.e0();
            if (e0.length() == 1) {
                return Character.valueOf(e0.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + e0);
        }

        public void a(com.google.gson.stream.c cVar, Character ch) throws IOException {
            cVar.h(ch == null ? null : String.valueOf(ch));
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class f0 extends com.google.gson.s<Number> {
        f0() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Number a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.a0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        public void a(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.a(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class g extends com.google.gson.s<String> {
        g() {
        }

        @Override // com.google.gson.s
        public String a(com.google.gson.stream.a aVar) throws IOException {
            JsonToken f0 = aVar.f0();
            if (f0 == JsonToken.NULL) {
                aVar.d0();
                return null;
            } else if (f0 == JsonToken.BOOLEAN) {
                return Boolean.toString(aVar.Y());
            } else {
                return aVar.e0();
            }
        }

        public void a(com.google.gson.stream.c cVar, String str) throws IOException {
            cVar.h(str);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class g0 extends com.google.gson.s<Number> {
        g0() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Number a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.a0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        public void a(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.a(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class h extends com.google.gson.s<BigDecimal> {
        h() {
        }

        @Override // com.google.gson.s
        public BigDecimal a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            try {
                return new BigDecimal(aVar.e0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        public void a(com.google.gson.stream.c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.a(bigDecimal);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class h0 extends com.google.gson.s<Number> {
        h0() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Number a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            try {
                return Integer.valueOf(aVar.a0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        public void a(com.google.gson.stream.c cVar, Number number) throws IOException {
            cVar.a(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class i extends com.google.gson.s<BigInteger> {
        i() {
        }

        @Override // com.google.gson.s
        public BigInteger a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            try {
                return new BigInteger(aVar.e0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        public void a(com.google.gson.stream.c cVar, BigInteger bigInteger) throws IOException {
            cVar.a(bigInteger);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class i0 extends com.google.gson.s<AtomicInteger> {
        i0() {
        }

        @Override // com.google.gson.s
        public AtomicInteger a(com.google.gson.stream.a aVar) throws IOException {
            try {
                return new AtomicInteger(aVar.a0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        public void a(com.google.gson.stream.c cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.m(atomicInteger.get());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class j extends com.google.gson.s<StringBuilder> {
        j() {
        }

        @Override // com.google.gson.s
        public StringBuilder a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return new StringBuilder(aVar.e0());
            }
            aVar.d0();
            return null;
        }

        public void a(com.google.gson.stream.c cVar, StringBuilder sb) throws IOException {
            cVar.h(sb == null ? null : sb.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class j0 extends com.google.gson.s<AtomicBoolean> {
        j0() {
        }

        @Override // com.google.gson.s
        public AtomicBoolean a(com.google.gson.stream.a aVar) throws IOException {
            return new AtomicBoolean(aVar.Y());
        }

        public void a(com.google.gson.stream.c cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.f(atomicBoolean.get());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class k extends com.google.gson.s<Class> {
        k() {
        }

        public void a(com.google.gson.stream.c cVar, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public Class a(com.google.gson.stream.a aVar) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class l extends com.google.gson.s<StringBuffer> {
        l() {
        }

        @Override // com.google.gson.s
        public StringBuffer a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return new StringBuffer(aVar.e0());
            }
            aVar.d0();
            return null;
        }

        public void a(com.google.gson.stream.c cVar, StringBuffer stringBuffer) throws IOException {
            cVar.h(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class m extends com.google.gson.s<URL> {
        m() {
        }

        @Override // com.google.gson.s
        public URL a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            String e0 = aVar.e0();
            if ("null".equals(e0)) {
                return null;
            }
            return new URL(e0);
        }

        public void a(com.google.gson.stream.c cVar, URL url) throws IOException {
            cVar.h(url == null ? null : url.toExternalForm());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: com.google.gson.internal.m.n$n  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0248n extends com.google.gson.s<URI> {
        C0248n() {
        }

        @Override // com.google.gson.s
        public URI a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            try {
                String e0 = aVar.e0();
                if ("null".equals(e0)) {
                    return null;
                }
                return new URI(e0);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }

        public void a(com.google.gson.stream.c cVar, URI uri) throws IOException {
            cVar.h(uri == null ? null : uri.toASCIIString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class o extends com.google.gson.s<InetAddress> {
        o() {
        }

        @Override // com.google.gson.s
        public InetAddress a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return InetAddress.getByName(aVar.e0());
            }
            aVar.d0();
            return null;
        }

        public void a(com.google.gson.stream.c cVar, InetAddress inetAddress) throws IOException {
            cVar.h(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class p extends com.google.gson.s<UUID> {
        p() {
        }

        @Override // com.google.gson.s
        public UUID a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() != JsonToken.NULL) {
                return UUID.fromString(aVar.e0());
            }
            aVar.d0();
            return null;
        }

        public void a(com.google.gson.stream.c cVar, UUID uuid) throws IOException {
            cVar.h(uuid == null ? null : uuid.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class q extends com.google.gson.s<Currency> {
        q() {
        }

        @Override // com.google.gson.s
        public Currency a(com.google.gson.stream.a aVar) throws IOException {
            return Currency.getInstance(aVar.e0());
        }

        public void a(com.google.gson.stream.c cVar, Currency currency) throws IOException {
            cVar.h(currency.getCurrencyCode());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class s extends com.google.gson.s<Calendar> {

        /* renamed from: a  reason: collision with root package name */
        private static final String f7283a = "year";

        /* renamed from: b  reason: collision with root package name */
        private static final String f7284b = "month";

        /* renamed from: c  reason: collision with root package name */
        private static final String f7285c = "dayOfMonth";

        /* renamed from: d  reason: collision with root package name */
        private static final String f7286d = "hourOfDay";
        private static final String e = "minute";
        private static final String f = "second";

        s() {
        }

        @Override // com.google.gson.s
        public Calendar a(com.google.gson.stream.a aVar) throws IOException {
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            aVar.R();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (aVar.f0() != JsonToken.END_OBJECT) {
                String c0 = aVar.c0();
                int a0 = aVar.a0();
                if (f7283a.equals(c0)) {
                    i = a0;
                } else if ("month".equals(c0)) {
                    i2 = a0;
                } else if (f7285c.equals(c0)) {
                    i3 = a0;
                } else if (f7286d.equals(c0)) {
                    i4 = a0;
                } else if (e.equals(c0)) {
                    i5 = a0;
                } else if (f.equals(c0)) {
                    i6 = a0;
                }
            }
            aVar.U();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        public void a(com.google.gson.stream.c cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.X();
                return;
            }
            cVar.R();
            cVar.f(f7283a);
            cVar.m(calendar.get(1));
            cVar.f("month");
            cVar.m(calendar.get(2));
            cVar.f(f7285c);
            cVar.m(calendar.get(5));
            cVar.f(f7286d);
            cVar.m(calendar.get(11));
            cVar.f(e);
            cVar.m(calendar.get(12));
            cVar.f(f);
            cVar.m(calendar.get(13));
            cVar.T();
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class t extends com.google.gson.s<Locale> {
        t() {
        }

        @Override // com.google.gson.s
        public Locale a(com.google.gson.stream.a aVar) throws IOException {
            String str = null;
            if (aVar.f0() == JsonToken.NULL) {
                aVar.d0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.e0(), "_");
            String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (stringTokenizer.hasMoreElements()) {
                str = stringTokenizer.nextToken();
            }
            if (nextToken2 == null && str == null) {
                return new Locale(nextToken);
            }
            if (str == null) {
                return new Locale(nextToken, nextToken2);
            }
            return new Locale(nextToken, nextToken2, str);
        }

        public void a(com.google.gson.stream.c cVar, Locale locale) throws IOException {
            cVar.h(locale == null ? null : locale.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class u extends com.google.gson.s<com.google.gson.k> {
        u() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.s
        public com.google.gson.k a(com.google.gson.stream.a aVar) throws IOException {
            switch (c0.f7278a[aVar.f0().ordinal()]) {
                case 1:
                    return new com.google.gson.o((Number) new LazilyParsedNumber(aVar.e0()));
                case 2:
                    return new com.google.gson.o(Boolean.valueOf(aVar.Y()));
                case 3:
                    return new com.google.gson.o(aVar.e0());
                case 4:
                    aVar.d0();
                    return com.google.gson.l.f7293a;
                case 5:
                    com.google.gson.h hVar = new com.google.gson.h();
                    aVar.Q();
                    while (aVar.V()) {
                        hVar.a(a(aVar));
                    }
                    aVar.T();
                    return hVar;
                case 6:
                    com.google.gson.m mVar = new com.google.gson.m();
                    aVar.R();
                    while (aVar.V()) {
                        mVar.a(aVar.c0(), a(aVar));
                    }
                    aVar.U();
                    return mVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        public void a(com.google.gson.stream.c cVar, com.google.gson.k kVar) throws IOException {
            if (kVar == null || kVar.t()) {
                cVar.X();
            } else if (kVar.v()) {
                com.google.gson.o n = kVar.n();
                if (n.x()) {
                    cVar.a(n.p());
                } else if (n.w()) {
                    cVar.f(n.d());
                } else {
                    cVar.h(n.r());
                }
            } else if (kVar.s()) {
                cVar.Q();
                Iterator<com.google.gson.k> it = kVar.k().iterator();
                while (it.hasNext()) {
                    a(cVar, it.next());
                }
                cVar.S();
            } else if (kVar.u()) {
                cVar.R();
                for (Map.Entry<String, com.google.gson.k> entry : kVar.m().w()) {
                    cVar.f(entry.getKey());
                    a(cVar, entry.getValue());
                }
                cVar.T();
            } else {
                throw new IllegalArgumentException("Couldn't write " + kVar.getClass());
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* loaded from: classes.dex */
    static class v extends com.google.gson.s<BitSet> {
        v() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
            if (java.lang.Integer.parseInt(r1) != 0) goto L_0x0069;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
            r5 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
            if (r8.a0() != 0) goto L_0x0069;
         */
        @Override // com.google.gson.s
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.util.BitSet a(com.google.gson.stream.a r8) throws java.io.IOException {
            /*
                r7 = this;
                java.util.BitSet r0 = new java.util.BitSet
                r0.<init>()
                r8.Q()
                com.google.gson.stream.JsonToken r1 = r8.f0()
                r2 = 0
                r3 = 0
            L_0x000e:
                com.google.gson.stream.JsonToken r4 = com.google.gson.stream.JsonToken.END_ARRAY
                if (r1 == r4) goto L_0x0075
                int[] r4 = com.google.gson.internal.m.n.c0.f7278a
                int r5 = r1.ordinal()
                r4 = r4[r5]
                r5 = 1
                if (r4 == r5) goto L_0x0063
                r6 = 2
                if (r4 == r6) goto L_0x005e
                r6 = 3
                if (r4 != r6) goto L_0x0047
                java.lang.String r1 = r8.e0()
                int r1 = java.lang.Integer.parseInt(r1)     // Catch: NumberFormatException -> 0x0030
                if (r1 == 0) goto L_0x002e
                goto L_0x0069
            L_0x002e:
                r5 = 0
                goto L_0x0069
            L_0x0030:
                com.google.gson.JsonSyntaxException r8 = new com.google.gson.JsonSyntaxException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Error: Expecting: bitset number value (1, 0), Found: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            L_0x0047:
                com.google.gson.JsonSyntaxException r8 = new com.google.gson.JsonSyntaxException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Invalid bitset value type: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            L_0x005e:
                boolean r5 = r8.Y()
                goto L_0x0069
            L_0x0063:
                int r1 = r8.a0()
                if (r1 == 0) goto L_0x002e
            L_0x0069:
                if (r5 == 0) goto L_0x006e
                r0.set(r3)
            L_0x006e:
                int r3 = r3 + 1
                com.google.gson.stream.JsonToken r1 = r8.f0()
                goto L_0x000e
            L_0x0075:
                r8.T()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.m.n.v.a(com.google.gson.stream.a):java.util.BitSet");
        }

        public void a(com.google.gson.stream.c cVar, BitSet bitSet) throws IOException {
            cVar.Q();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                cVar.m(bitSet.get(i) ? 1L : 0L);
            }
            cVar.S();
        }
    }

    public static <TT> com.google.gson.t a(Class<TT> cls, com.google.gson.s<TT> sVar) {
        return new y(cls, sVar);
    }

    public static <T1> com.google.gson.t b(Class<T1> cls, com.google.gson.s<T1> sVar) {
        return new b0(cls, sVar);
    }

    public static <TT> com.google.gson.t a(Class<TT> cls, Class<TT> cls2, com.google.gson.s<? super TT> sVar) {
        return new z(cls, cls2, sVar);
    }
}
