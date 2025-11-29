package com.google.gson.internal.p240a;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.p239a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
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

/* renamed from: com.google.gson.internal.a.n */
/* loaded from: classes2.dex */
public final class TypeAdapters {

    /* renamed from: a */
    public static final TypeAdapter<Class> f25476a = new TypeAdapter<Class>() { // from class: com.google.gson.internal.a.n.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }

        /* renamed from: a */
        public Class mo12164b(JsonReader aVar) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }
    }.m16079a();

    /* renamed from: b */
    public static final TypeAdapterFactory f25477b = m16267a(Class.class, f25476a);

    /* renamed from: c */
    public static final TypeAdapter<BitSet> f25478c = new TypeAdapter<BitSet>() { // from class: com.google.gson.internal.a.n.12
        /* renamed from: a */
        public BitSet mo12164b(JsonReader aVar) throws IOException {
            BitSet bitSet = new BitSet();
            aVar.mo16072a();
            JsonToken f = aVar.mo16058f();
            int i = 0;
            while (f != JsonToken.END_ARRAY) {
                boolean z = true;
                switch (C457830.f25524a[f.ordinal()]) {
                    case 1:
                        if (aVar.mo16051m() == 0) {
                            z = false;
                            break;
                        }
                        break;
                    case 2:
                        z = aVar.mo16055i();
                        break;
                    case 3:
                        String h = aVar.mo16056h();
                        try {
                            if (Integer.parseInt(h) == 0) {
                                z = false;
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            throw new JsonSyntaxException("Error: Expecting: bitset number value (1, 0), Found: " + h);
                        }
                        break;
                    default:
                        throw new JsonSyntaxException("Invalid bitset value type: " + f);
                }
                if (z) {
                    bitSet.set(i);
                }
                i++;
                f = aVar.mo16058f();
            }
            aVar.mo16067b();
            return bitSet;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, BitSet bitSet) throws IOException {
            cVar.mo16026b();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                cVar.mo16031a(bitSet.get(i) ? 1L : 0L);
            }
            cVar.mo16022c();
        }
    }.m16079a();

    /* renamed from: d */
    public static final TypeAdapterFactory f25479d = m16267a(BitSet.class, f25478c);

    /* renamed from: e */
    public static final TypeAdapter<Boolean> f25480e = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.a.n.23
        /* renamed from: a */
        public Boolean mo12164b(JsonReader aVar) throws IOException {
            JsonToken f = aVar.mo16058f();
            if (f == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            } else if (f == JsonToken.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(aVar.mo16056h()));
            } else {
                return Boolean.valueOf(aVar.mo16055i());
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Boolean bool) throws IOException {
            cVar.mo16030a(bool);
        }
    };

    /* renamed from: f */
    public static final TypeAdapter<Boolean> f25481f = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.a.n.31
        /* renamed from: a */
        public Boolean mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() != JsonToken.NULL) {
                return Boolean.valueOf(aVar.mo16056h());
            }
            aVar.mo16054j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Boolean bool) throws IOException {
            cVar.mo16024b(bool == null ? "null" : bool.toString());
        }
    };

    /* renamed from: g */
    public static final TypeAdapterFactory f25482g = m16266a(Boolean.TYPE, Boolean.class, f25480e);

    /* renamed from: h */
    public static final TypeAdapter<Number> f25483h = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.32
        /* renamed from: a */
        public Number mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.mo16051m());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo16029a(number);
        }
    };

    /* renamed from: i */
    public static final TypeAdapterFactory f25484i = m16266a(Byte.TYPE, Byte.class, f25483h);

    /* renamed from: j */
    public static final TypeAdapter<Number> f25485j = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.33
        /* renamed from: a */
        public Number mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.mo16051m());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo16029a(number);
        }
    };

    /* renamed from: k */
    public static final TypeAdapterFactory f25486k = m16266a(Short.TYPE, Short.class, f25485j);

    /* renamed from: l */
    public static final TypeAdapter<Number> f25487l = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.34
        /* renamed from: a */
        public Number mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            try {
                return Integer.valueOf(aVar.mo16051m());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo16029a(number);
        }
    };

    /* renamed from: m */
    public static final TypeAdapterFactory f25488m = m16266a(Integer.TYPE, Integer.class, f25487l);

    /* renamed from: n */
    public static final TypeAdapter<AtomicInteger> f25489n = new TypeAdapter<AtomicInteger>() { // from class: com.google.gson.internal.a.n.35
        /* renamed from: a */
        public AtomicInteger mo12164b(JsonReader aVar) throws IOException {
            try {
                return new AtomicInteger(aVar.mo16051m());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.mo16031a(atomicInteger.get());
        }
    }.m16079a();

    /* renamed from: o */
    public static final TypeAdapterFactory f25490o = m16267a(AtomicInteger.class, f25489n);

    /* renamed from: p */
    public static final TypeAdapter<AtomicBoolean> f25491p = new TypeAdapter<AtomicBoolean>() { // from class: com.google.gson.internal.a.n.36
        /* renamed from: a */
        public AtomicBoolean mo12164b(JsonReader aVar) throws IOException {
            return new AtomicBoolean(aVar.mo16055i());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.mo16027a(atomicBoolean.get());
        }
    }.m16079a();

    /* renamed from: q */
    public static final TypeAdapterFactory f25492q = m16267a(AtomicBoolean.class, f25491p);

    /* renamed from: r */
    public static final TypeAdapter<AtomicIntegerArray> f25493r = new TypeAdapter<AtomicIntegerArray>() { // from class: com.google.gson.internal.a.n.2
        /* renamed from: a */
        public AtomicIntegerArray mo12164b(JsonReader aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.mo16072a();
            while (aVar.mo16059e()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.mo16051m()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            aVar.mo16067b();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.mo16026b();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                cVar.mo16031a(atomicIntegerArray.get(i));
            }
            cVar.mo16022c();
        }
    }.m16079a();

    /* renamed from: s */
    public static final TypeAdapterFactory f25494s = m16267a(AtomicIntegerArray.class, f25493r);

    /* renamed from: t */
    public static final TypeAdapter<Number> f25495t = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.3
        /* renamed from: a */
        public Number mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            try {
                return Long.valueOf(aVar.mo16052l());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo16029a(number);
        }
    };

    /* renamed from: u */
    public static final TypeAdapter<Number> f25496u = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.4
        /* renamed from: a */
        public Number mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() != JsonToken.NULL) {
                return Float.valueOf((float) aVar.mo16053k());
            }
            aVar.mo16054j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo16029a(number);
        }
    };

    /* renamed from: v */
    public static final TypeAdapter<Number> f25497v = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.5
        /* renamed from: a */
        public Number mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() != JsonToken.NULL) {
                return Double.valueOf(aVar.mo16053k());
            }
            aVar.mo16054j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo16029a(number);
        }
    };

    /* renamed from: w */
    public static final TypeAdapter<Number> f25498w = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.6
        /* renamed from: a */
        public Number mo12164b(JsonReader aVar) throws IOException {
            JsonToken f = aVar.mo16058f();
            int i = C457830.f25524a[f.ordinal()];
            if (i != 1) {
                switch (i) {
                    case 3:
                        break;
                    case 4:
                        aVar.mo16054j();
                        return null;
                    default:
                        throw new JsonSyntaxException("Expecting number, got: " + f);
                }
            }
            return new LazilyParsedNumber(aVar.mo16056h());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo16029a(number);
        }
    };

    /* renamed from: x */
    public static final TypeAdapterFactory f25499x = m16267a(Number.class, f25498w);

    /* renamed from: y */
    public static final TypeAdapter<Character> f25500y = new TypeAdapter<Character>() { // from class: com.google.gson.internal.a.n.7
        /* renamed from: a */
        public Character mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            String h = aVar.mo16056h();
            if (h.length() == 1) {
                return Character.valueOf(h.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + h);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Character ch) throws IOException {
            cVar.mo16024b(ch == null ? null : String.valueOf(ch));
        }
    };

    /* renamed from: z */
    public static final TypeAdapterFactory f25501z = m16266a(Character.TYPE, Character.class, f25500y);

    /* renamed from: A */
    public static final TypeAdapter<String> f25450A = new TypeAdapter<String>() { // from class: com.google.gson.internal.a.n.8
        /* renamed from: a */
        public String mo12164b(JsonReader aVar) throws IOException {
            JsonToken f = aVar.mo16058f();
            if (f == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            } else if (f == JsonToken.BOOLEAN) {
                return Boolean.toString(aVar.mo16055i());
            } else {
                return aVar.mo16056h();
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, String str) throws IOException {
            cVar.mo16024b(str);
        }
    };

    /* renamed from: B */
    public static final TypeAdapter<BigDecimal> f25451B = new TypeAdapter<BigDecimal>() { // from class: com.google.gson.internal.a.n.9
        /* renamed from: a */
        public BigDecimal mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            try {
                return new BigDecimal(aVar.mo16056h());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, BigDecimal bigDecimal) throws IOException {
            cVar.mo16029a(bigDecimal);
        }
    };

    /* renamed from: C */
    public static final TypeAdapter<BigInteger> f25452C = new TypeAdapter<BigInteger>() { // from class: com.google.gson.internal.a.n.10
        /* renamed from: a */
        public BigInteger mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            try {
                return new BigInteger(aVar.mo16056h());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, BigInteger bigInteger) throws IOException {
            cVar.mo16029a(bigInteger);
        }
    };

    /* renamed from: D */
    public static final TypeAdapterFactory f25453D = m16267a(String.class, f25450A);

    /* renamed from: E */
    public static final TypeAdapter<StringBuilder> f25454E = new TypeAdapter<StringBuilder>() { // from class: com.google.gson.internal.a.n.11
        /* renamed from: a */
        public StringBuilder mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() != JsonToken.NULL) {
                return new StringBuilder(aVar.mo16056h());
            }
            aVar.mo16054j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, StringBuilder sb) throws IOException {
            cVar.mo16024b(sb == null ? null : sb.toString());
        }
    };

    /* renamed from: F */
    public static final TypeAdapterFactory f25455F = m16267a(StringBuilder.class, f25454E);

    /* renamed from: G */
    public static final TypeAdapter<StringBuffer> f25456G = new TypeAdapter<StringBuffer>() { // from class: com.google.gson.internal.a.n.13
        /* renamed from: a */
        public StringBuffer mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() != JsonToken.NULL) {
                return new StringBuffer(aVar.mo16056h());
            }
            aVar.mo16054j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, StringBuffer stringBuffer) throws IOException {
            cVar.mo16024b(stringBuffer == null ? null : stringBuffer.toString());
        }
    };

    /* renamed from: H */
    public static final TypeAdapterFactory f25457H = m16267a(StringBuffer.class, f25456G);

    /* renamed from: I */
    public static final TypeAdapter<URL> f25458I = new TypeAdapter<URL>() { // from class: com.google.gson.internal.a.n.14
        /* renamed from: a */
        public URL mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            String h = aVar.mo16056h();
            if ("null".equals(h)) {
                return null;
            }
            return new URL(h);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, URL url) throws IOException {
            cVar.mo16024b(url == null ? null : url.toExternalForm());
        }
    };

    /* renamed from: J */
    public static final TypeAdapterFactory f25459J = m16267a(URL.class, f25458I);

    /* renamed from: K */
    public static final TypeAdapter<URI> f25460K = new TypeAdapter<URI>() { // from class: com.google.gson.internal.a.n.15
        /* renamed from: a */
        public URI mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            try {
                String h = aVar.mo16056h();
                if ("null".equals(h)) {
                    return null;
                }
                return new URI(h);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, URI uri) throws IOException {
            cVar.mo16024b(uri == null ? null : uri.toASCIIString());
        }
    };

    /* renamed from: L */
    public static final TypeAdapterFactory f25461L = m16267a(URI.class, f25460K);

    /* renamed from: M */
    public static final TypeAdapter<InetAddress> f25462M = new TypeAdapter<InetAddress>() { // from class: com.google.gson.internal.a.n.16
        /* renamed from: a */
        public InetAddress mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() != JsonToken.NULL) {
                return InetAddress.getByName(aVar.mo16056h());
            }
            aVar.mo16054j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, InetAddress inetAddress) throws IOException {
            cVar.mo16024b(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    };

    /* renamed from: N */
    public static final TypeAdapterFactory f25463N = m16265b(InetAddress.class, f25462M);

    /* renamed from: O */
    public static final TypeAdapter<UUID> f25464O = new TypeAdapter<UUID>() { // from class: com.google.gson.internal.a.n.17
        /* renamed from: a */
        public UUID mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() != JsonToken.NULL) {
                return UUID.fromString(aVar.mo16056h());
            }
            aVar.mo16054j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, UUID uuid) throws IOException {
            cVar.mo16024b(uuid == null ? null : uuid.toString());
        }
    };

    /* renamed from: P */
    public static final TypeAdapterFactory f25465P = m16267a(UUID.class, f25464O);

    /* renamed from: Q */
    public static final TypeAdapter<Currency> f25466Q = new TypeAdapter<Currency>() { // from class: com.google.gson.internal.a.n.18
        /* renamed from: a */
        public Currency mo12164b(JsonReader aVar) throws IOException {
            return Currency.getInstance(aVar.mo16056h());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Currency currency) throws IOException {
            cVar.mo16024b(currency.getCurrencyCode());
        }
    }.m16079a();

    /* renamed from: R */
    public static final TypeAdapterFactory f25467R = m16267a(Currency.class, f25466Q);

    /* renamed from: S */
    public static final TypeAdapterFactory f25468S = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.19
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
            if (aVar.m16464a() != Timestamp.class) {
                return null;
            }
            final TypeAdapter<T> a = eVar.m16421a((Class) Date.class);
            return (TypeAdapter<T>) new TypeAdapter<Timestamp>() { // from class: com.google.gson.internal.a.n.19.1
                /* renamed from: a */
                public Timestamp mo12164b(JsonReader aVar2) throws IOException {
                    Date date = (Date) a.mo12164b(aVar2);
                    if (date != null) {
                        return new Timestamp(date.getTime());
                    }
                    return null;
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo12166a(JsonWriter cVar, Timestamp timestamp) throws IOException {
                    a.mo12166a(cVar, (JsonWriter) timestamp);
                }
            };
        }
    };

    /* renamed from: T */
    public static final TypeAdapter<Calendar> f25469T = new TypeAdapter<Calendar>() { // from class: com.google.gson.internal.a.n.20

        /* renamed from: a */
        private static final String f25504a = "year";

        /* renamed from: b */
        private static final String f25505b = "month";

        /* renamed from: c */
        private static final String f25506c = "dayOfMonth";

        /* renamed from: d */
        private static final String f25507d = "hourOfDay";

        /* renamed from: e */
        private static final String f25508e = "minute";

        /* renamed from: f */
        private static final String f25509f = "second";

        /* renamed from: a */
        public Calendar mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            aVar.mo16062c();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (aVar.mo16058f() != JsonToken.END_OBJECT) {
                String g = aVar.mo16057g();
                int m = aVar.mo16051m();
                if (f25504a.equals(g)) {
                    i = m;
                } else if ("month".equals(g)) {
                    i2 = m;
                } else if (f25506c.equals(g)) {
                    i3 = m;
                } else if (f25507d.equals(g)) {
                    i4 = m;
                } else if (f25508e.equals(g)) {
                    i5 = m;
                } else if (f25509f.equals(g)) {
                    i6 = m;
                }
            }
            aVar.mo16060d();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.mo16014f();
                return;
            }
            cVar.mo16019d();
            cVar.mo16028a(f25504a);
            cVar.mo16031a(calendar.get(1));
            cVar.mo16028a("month");
            cVar.mo16031a(calendar.get(2));
            cVar.mo16028a(f25506c);
            cVar.mo16031a(calendar.get(5));
            cVar.mo16028a(f25507d);
            cVar.mo16031a(calendar.get(11));
            cVar.mo16028a(f25508e);
            cVar.mo16031a(calendar.get(12));
            cVar.mo16028a(f25509f);
            cVar.mo16031a(calendar.get(13));
            cVar.mo16016e();
        }
    };

    /* renamed from: U */
    public static final TypeAdapterFactory f25470U = m16264b(Calendar.class, GregorianCalendar.class, f25469T);

    /* renamed from: V */
    public static final TypeAdapter<Locale> f25471V = new TypeAdapter<Locale>() { // from class: com.google.gson.internal.a.n.21
        /* renamed from: a */
        public Locale mo12164b(JsonReader aVar) throws IOException {
            String str = null;
            if (aVar.mo16058f() == JsonToken.NULL) {
                aVar.mo16054j();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.mo16056h(), "_");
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

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, Locale locale) throws IOException {
            cVar.mo16024b(locale == null ? null : locale.toString());
        }
    };

    /* renamed from: W */
    public static final TypeAdapterFactory f25472W = m16267a(Locale.class, f25471V);

    /* renamed from: X */
    public static final TypeAdapter<JsonElement> f25473X = new TypeAdapter<JsonElement>() { // from class: com.google.gson.internal.a.n.22
        /* renamed from: a */
        public JsonElement mo12164b(JsonReader aVar) throws IOException {
            switch (C457830.f25524a[aVar.mo16058f().ordinal()]) {
                case 1:
                    return new JsonPrimitive((Number) new LazilyParsedNumber(aVar.mo16056h()));
                case 2:
                    return new JsonPrimitive(Boolean.valueOf(aVar.mo16055i()));
                case 3:
                    return new JsonPrimitive(aVar.mo16056h());
                case 4:
                    aVar.mo16054j();
                    return JsonNull.f25584a;
                case 5:
                    JsonArray hVar = new JsonArray();
                    aVar.mo16072a();
                    while (aVar.mo16059e()) {
                        hVar.m16362a(mo12164b(aVar));
                    }
                    aVar.mo16067b();
                    return hVar;
                case 6:
                    JsonObject mVar = new JsonObject();
                    aVar.mo16062c();
                    while (aVar.mo16059e()) {
                        mVar.m16120a(aVar.mo16057g(), mo12164b(aVar));
                    }
                    aVar.mo16060d();
                    return mVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo12166a(JsonWriter cVar, JsonElement kVar) throws IOException {
            if (kVar == null || kVar.m16129s()) {
                cVar.mo16014f();
            } else if (kVar.m16130r()) {
                JsonPrimitive v = kVar.m16126v();
                if (v.m16085y()) {
                    cVar.mo16029a(v.mo16099c());
                } else if (v.m16101b()) {
                    cVar.mo16027a(v.mo16088n());
                } else {
                    cVar.mo16024b(v.mo16098d());
                }
            } else if (kVar.m16132p()) {
                cVar.mo16026b();
                Iterator<JsonElement> it = kVar.m16127u().iterator();
                while (it.hasNext()) {
                    mo12166a(cVar, it.next());
                }
                cVar.mo16022c();
            } else if (kVar.m16131q()) {
                cVar.mo16019d();
                for (Map.Entry<String, JsonElement> entry : kVar.m16128t().m16115b()) {
                    cVar.mo16028a(entry.getKey());
                    mo12166a(cVar, entry.getValue());
                }
                cVar.mo16016e();
            } else {
                throw new IllegalArgumentException("Couldn't write " + kVar.getClass());
            }
        }
    };

    /* renamed from: Y */
    public static final TypeAdapterFactory f25474Y = m16265b(JsonElement.class, f25473X);

    /* renamed from: Z */
    public static final TypeAdapterFactory f25475Z = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.24
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
            Class a = aVar.m16464a();
            if (!Enum.class.isAssignableFrom(a) || a == Enum.class) {
                return null;
            }
            if (!a.isEnum()) {
                a = (Class<? super Object>) a.getSuperclass();
            }
            return new C4591a(a);
        }
    };

    private TypeAdapters() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypeAdapters.java */
    /* renamed from: com.google.gson.internal.a.n$30 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C457830 {

        /* renamed from: a */
        static final /* synthetic */ int[] f25524a = new int[JsonToken.values().length];

        static {
            try {
                f25524a[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25524a[JsonToken.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25524a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25524a[JsonToken.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25524a[JsonToken.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f25524a[JsonToken.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25524a[JsonToken.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25524a[JsonToken.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f25524a[JsonToken.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f25524a[JsonToken.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: com.google.gson.internal.a.n$a */
    /* loaded from: classes2.dex */
    private static final class C4591a<T extends Enum<T>> extends TypeAdapter<T> {

        /* renamed from: a */
        private final Map<String, T> f25525a = new HashMap();

        /* renamed from: b */
        private final Map<T, String> f25526b = new HashMap();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo12166a(JsonWriter cVar, Object obj) throws IOException {
            m16204a(cVar, (JsonWriter) ((Enum) obj));
        }

        public C4591a(Class<T> cls) {
            T[] enumConstants;
            try {
                for (T t : cls.getEnumConstants()) {
                    String name = t.name();
                    SerializedName serializedName = (SerializedName) cls.getField(name).getAnnotation(SerializedName.class);
                    if (serializedName != null) {
                        name = serializedName.value();
                        for (String str : serializedName.alternate()) {
                            this.f25525a.put(str, t);
                        }
                    }
                    this.f25525a.put(name, t);
                    this.f25526b.put(t, name);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        /* renamed from: a */
        public T mo12164b(JsonReader aVar) throws IOException {
            if (aVar.mo16058f() != JsonToken.NULL) {
                return this.f25525a.get(aVar.mo16056h());
            }
            aVar.mo16054j();
            return null;
        }

        /* renamed from: a */
        public void m16204a(JsonWriter cVar, T t) throws IOException {
            cVar.mo16024b(t == null ? null : this.f25526b.get(t));
        }
    }

    /* renamed from: a */
    public static <TT> TypeAdapterFactory m16268a(final TypeToken<TT> aVar, final TypeAdapter<TT> sVar) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.25
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar2) {
                if (aVar2.equals(TypeToken.this)) {
                    return sVar;
                }
                return null;
            }
        };
    }

    /* renamed from: a */
    public static <TT> TypeAdapterFactory m16267a(final Class<TT> cls, final TypeAdapter<TT> sVar) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.26
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
                if (aVar.m16464a() == cls) {
                    return sVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + sVar + "]";
            }
        };
    }

    /* renamed from: a */
    public static <TT> TypeAdapterFactory m16266a(final Class<TT> cls, final Class<TT> cls2, final TypeAdapter<? super TT> sVar) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.27
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
                Class<? super T> a = aVar.m16464a();
                if (a == cls || a == cls2) {
                    return sVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + sVar + "]";
            }
        };
    }

    /* renamed from: b */
    public static <TT> TypeAdapterFactory m16264b(final Class<TT> cls, final Class<? extends TT> cls2, final TypeAdapter<? super TT> sVar) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.28
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo16006a(Gson eVar, TypeToken<T> aVar) {
                Class<? super T> a = aVar.m16464a();
                if (a == cls || a == cls2) {
                    return sVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + sVar + "]";
            }
        };
    }

    /* renamed from: b */
    public static <T1> TypeAdapterFactory m16265b(final Class<T1> cls, final TypeAdapter<T1> sVar) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.29
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T2> TypeAdapter<T2> mo16006a(Gson eVar, TypeToken<T2> aVar) {
                final Class<? super T2> a = aVar.m16464a();
                if (!cls.isAssignableFrom(a)) {
                    return null;
                }
                return (TypeAdapter<T2>) new TypeAdapter<T1>() { // from class: com.google.gson.internal.a.n.29.1
                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: a */
                    public void mo12166a(JsonWriter cVar, T1 t1) throws IOException {
                        sVar.mo12166a(cVar, (JsonWriter) t1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, T1] */
                    /* JADX WARN: Unknown variable types count: 1 */
                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: b */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public T1 mo12164b(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
                        /*
                            r3 = this;
                            com.google.gson.internal.a.n$29 r0 = com.google.gson.internal.p240a.TypeAdapters.C457529.this
                            com.google.gson.s r0 = r2
                            java.lang.Object r4 = r0.mo12164b(r4)
                            if (r4 == 0) goto L_0x0040
                            java.lang.Class r0 = r2
                            boolean r0 = r0.isInstance(r4)
                            if (r0 == 0) goto L_0x0013
                            goto L_0x0040
                        L_0x0013:
                            com.google.gson.JsonSyntaxException r0 = new com.google.gson.JsonSyntaxException
                            java.lang.StringBuilder r1 = new java.lang.StringBuilder
                            r1.<init>()
                            java.lang.String r2 = "Expected a "
                            r1.append(r2)
                            java.lang.Class r2 = r2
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
                        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.p240a.TypeAdapters.C457529.C45761.mo12164b(com.google.gson.stream.a):java.lang.Object");
                    }
                };
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + sVar + "]";
            }
        };
    }
}
