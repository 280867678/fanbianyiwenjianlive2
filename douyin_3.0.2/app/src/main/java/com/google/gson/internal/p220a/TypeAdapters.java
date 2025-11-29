package com.google.gson.internal.p220a;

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
import com.google.gson.p219a.TypeToken;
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
/* loaded from: classes.dex */
public final class TypeAdapters {

    /* renamed from: a */
    public static final TypeAdapter<Class> f23450a = new TypeAdapter<Class>() { // from class: com.google.gson.internal.a.n.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }

        /* renamed from: a */
        public Class mo9774b(JsonReader aVar) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }
    }.m13494a();

    /* renamed from: b */
    public static final TypeAdapterFactory f23451b = m13682a(Class.class, f23450a);

    /* renamed from: c */
    public static final TypeAdapter<BitSet> f23452c = new TypeAdapter<BitSet>() { // from class: com.google.gson.internal.a.n.12
        /* renamed from: a */
        public BitSet mo9774b(JsonReader aVar) throws IOException {
            BitSet bitSet = new BitSet();
            aVar.mo13487a();
            JsonToken f = aVar.mo13473f();
            int i = 0;
            while (f != JsonToken.END_ARRAY) {
                boolean z = true;
                switch (C421530.f23498a[f.ordinal()]) {
                    case 1:
                        if (aVar.mo13466m() == 0) {
                            z = false;
                            break;
                        }
                        break;
                    case 2:
                        z = aVar.mo13470i();
                        break;
                    case 3:
                        String h = aVar.mo13471h();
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
                f = aVar.mo13473f();
            }
            aVar.mo13482b();
            return bitSet;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, BitSet bitSet) throws IOException {
            cVar.mo13441b();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                cVar.mo13446a(bitSet.get(i) ? 1L : 0L);
            }
            cVar.mo13437c();
        }
    }.m13494a();

    /* renamed from: d */
    public static final TypeAdapterFactory f23453d = m13682a(BitSet.class, f23452c);

    /* renamed from: e */
    public static final TypeAdapter<Boolean> f23454e = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.a.n.23
        /* renamed from: a */
        public Boolean mo9774b(JsonReader aVar) throws IOException {
            JsonToken f = aVar.mo13473f();
            if (f == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            } else if (f == JsonToken.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(aVar.mo13471h()));
            } else {
                return Boolean.valueOf(aVar.mo13470i());
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Boolean bool) throws IOException {
            cVar.mo13445a(bool);
        }
    };

    /* renamed from: f */
    public static final TypeAdapter<Boolean> f23455f = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.a.n.31
        /* renamed from: a */
        public Boolean mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() != JsonToken.NULL) {
                return Boolean.valueOf(aVar.mo13471h());
            }
            aVar.mo13469j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Boolean bool) throws IOException {
            cVar.mo13439b(bool == null ? "null" : bool.toString());
        }
    };

    /* renamed from: g */
    public static final TypeAdapterFactory f23456g = m13681a(Boolean.TYPE, Boolean.class, f23454e);

    /* renamed from: h */
    public static final TypeAdapter<Number> f23457h = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.32
        /* renamed from: a */
        public Number mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.mo13466m());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo13444a(number);
        }
    };

    /* renamed from: i */
    public static final TypeAdapterFactory f23458i = m13681a(Byte.TYPE, Byte.class, f23457h);

    /* renamed from: j */
    public static final TypeAdapter<Number> f23459j = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.33
        /* renamed from: a */
        public Number mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.mo13466m());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo13444a(number);
        }
    };

    /* renamed from: k */
    public static final TypeAdapterFactory f23460k = m13681a(Short.TYPE, Short.class, f23459j);

    /* renamed from: l */
    public static final TypeAdapter<Number> f23461l = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.34
        /* renamed from: a */
        public Number mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            try {
                return Integer.valueOf(aVar.mo13466m());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo13444a(number);
        }
    };

    /* renamed from: m */
    public static final TypeAdapterFactory f23462m = m13681a(Integer.TYPE, Integer.class, f23461l);

    /* renamed from: n */
    public static final TypeAdapter<AtomicInteger> f23463n = new TypeAdapter<AtomicInteger>() { // from class: com.google.gson.internal.a.n.35
        /* renamed from: a */
        public AtomicInteger mo9774b(JsonReader aVar) throws IOException {
            try {
                return new AtomicInteger(aVar.mo13466m());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.mo13446a(atomicInteger.get());
        }
    }.m13494a();

    /* renamed from: o */
    public static final TypeAdapterFactory f23464o = m13682a(AtomicInteger.class, f23463n);

    /* renamed from: p */
    public static final TypeAdapter<AtomicBoolean> f23465p = new TypeAdapter<AtomicBoolean>() { // from class: com.google.gson.internal.a.n.36
        /* renamed from: a */
        public AtomicBoolean mo9774b(JsonReader aVar) throws IOException {
            return new AtomicBoolean(aVar.mo13470i());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.mo13442a(atomicBoolean.get());
        }
    }.m13494a();

    /* renamed from: q */
    public static final TypeAdapterFactory f23466q = m13682a(AtomicBoolean.class, f23465p);

    /* renamed from: r */
    public static final TypeAdapter<AtomicIntegerArray> f23467r = new TypeAdapter<AtomicIntegerArray>() { // from class: com.google.gson.internal.a.n.2
        /* renamed from: a */
        public AtomicIntegerArray mo9774b(JsonReader aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.mo13487a();
            while (aVar.mo13474e()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.mo13466m()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            aVar.mo13482b();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.mo13441b();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                cVar.mo13446a(atomicIntegerArray.get(i));
            }
            cVar.mo13437c();
        }
    }.m13494a();

    /* renamed from: s */
    public static final TypeAdapterFactory f23468s = m13682a(AtomicIntegerArray.class, f23467r);

    /* renamed from: t */
    public static final TypeAdapter<Number> f23469t = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.3
        /* renamed from: a */
        public Number mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            try {
                return Long.valueOf(aVar.mo13467l());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo13444a(number);
        }
    };

    /* renamed from: u */
    public static final TypeAdapter<Number> f23470u = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.4
        /* renamed from: a */
        public Number mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() != JsonToken.NULL) {
                return Float.valueOf((float) aVar.mo13468k());
            }
            aVar.mo13469j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo13444a(number);
        }
    };

    /* renamed from: v */
    public static final TypeAdapter<Number> f23471v = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.5
        /* renamed from: a */
        public Number mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() != JsonToken.NULL) {
                return Double.valueOf(aVar.mo13468k());
            }
            aVar.mo13469j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo13444a(number);
        }
    };

    /* renamed from: w */
    public static final TypeAdapter<Number> f23472w = new TypeAdapter<Number>() { // from class: com.google.gson.internal.a.n.6
        /* renamed from: a */
        public Number mo9774b(JsonReader aVar) throws IOException {
            JsonToken f = aVar.mo13473f();
            int i = C421530.f23498a[f.ordinal()];
            if (i != 1) {
                switch (i) {
                    case 3:
                        break;
                    case 4:
                        aVar.mo13469j();
                        return null;
                    default:
                        throw new JsonSyntaxException("Expecting number, got: " + f);
                }
            }
            return new LazilyParsedNumber(aVar.mo13471h());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Number number) throws IOException {
            cVar.mo13444a(number);
        }
    };

    /* renamed from: x */
    public static final TypeAdapterFactory f23473x = m13682a(Number.class, f23472w);

    /* renamed from: y */
    public static final TypeAdapter<Character> f23474y = new TypeAdapter<Character>() { // from class: com.google.gson.internal.a.n.7
        /* renamed from: a */
        public Character mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            String h = aVar.mo13471h();
            if (h.length() == 1) {
                return Character.valueOf(h.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + h);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Character ch) throws IOException {
            cVar.mo13439b(ch == null ? null : String.valueOf(ch));
        }
    };

    /* renamed from: z */
    public static final TypeAdapterFactory f23475z = m13681a(Character.TYPE, Character.class, f23474y);

    /* renamed from: A */
    public static final TypeAdapter<String> f23424A = new TypeAdapter<String>() { // from class: com.google.gson.internal.a.n.8
        /* renamed from: a */
        public String mo9774b(JsonReader aVar) throws IOException {
            JsonToken f = aVar.mo13473f();
            if (f == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            } else if (f == JsonToken.BOOLEAN) {
                return Boolean.toString(aVar.mo13470i());
            } else {
                return aVar.mo13471h();
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, String str) throws IOException {
            cVar.mo13439b(str);
        }
    };

    /* renamed from: B */
    public static final TypeAdapter<BigDecimal> f23425B = new TypeAdapter<BigDecimal>() { // from class: com.google.gson.internal.a.n.9
        /* renamed from: a */
        public BigDecimal mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            try {
                return new BigDecimal(aVar.mo13471h());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, BigDecimal bigDecimal) throws IOException {
            cVar.mo13444a(bigDecimal);
        }
    };

    /* renamed from: C */
    public static final TypeAdapter<BigInteger> f23426C = new TypeAdapter<BigInteger>() { // from class: com.google.gson.internal.a.n.10
        /* renamed from: a */
        public BigInteger mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            try {
                return new BigInteger(aVar.mo13471h());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, BigInteger bigInteger) throws IOException {
            cVar.mo13444a(bigInteger);
        }
    };

    /* renamed from: D */
    public static final TypeAdapterFactory f23427D = m13682a(String.class, f23424A);

    /* renamed from: E */
    public static final TypeAdapter<StringBuilder> f23428E = new TypeAdapter<StringBuilder>() { // from class: com.google.gson.internal.a.n.11
        /* renamed from: a */
        public StringBuilder mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() != JsonToken.NULL) {
                return new StringBuilder(aVar.mo13471h());
            }
            aVar.mo13469j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, StringBuilder sb) throws IOException {
            cVar.mo13439b(sb == null ? null : sb.toString());
        }
    };

    /* renamed from: F */
    public static final TypeAdapterFactory f23429F = m13682a(StringBuilder.class, f23428E);

    /* renamed from: G */
    public static final TypeAdapter<StringBuffer> f23430G = new TypeAdapter<StringBuffer>() { // from class: com.google.gson.internal.a.n.13
        /* renamed from: a */
        public StringBuffer mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() != JsonToken.NULL) {
                return new StringBuffer(aVar.mo13471h());
            }
            aVar.mo13469j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, StringBuffer stringBuffer) throws IOException {
            cVar.mo13439b(stringBuffer == null ? null : stringBuffer.toString());
        }
    };

    /* renamed from: H */
    public static final TypeAdapterFactory f23431H = m13682a(StringBuffer.class, f23430G);

    /* renamed from: I */
    public static final TypeAdapter<URL> f23432I = new TypeAdapter<URL>() { // from class: com.google.gson.internal.a.n.14
        /* renamed from: a */
        public URL mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            String h = aVar.mo13471h();
            if ("null".equals(h)) {
                return null;
            }
            return new URL(h);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, URL url) throws IOException {
            cVar.mo13439b(url == null ? null : url.toExternalForm());
        }
    };

    /* renamed from: J */
    public static final TypeAdapterFactory f23433J = m13682a(URL.class, f23432I);

    /* renamed from: K */
    public static final TypeAdapter<URI> f23434K = new TypeAdapter<URI>() { // from class: com.google.gson.internal.a.n.15
        /* renamed from: a */
        public URI mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            try {
                String h = aVar.mo13471h();
                if ("null".equals(h)) {
                    return null;
                }
                return new URI(h);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, URI uri) throws IOException {
            cVar.mo13439b(uri == null ? null : uri.toASCIIString());
        }
    };

    /* renamed from: L */
    public static final TypeAdapterFactory f23435L = m13682a(URI.class, f23434K);

    /* renamed from: M */
    public static final TypeAdapter<InetAddress> f23436M = new TypeAdapter<InetAddress>() { // from class: com.google.gson.internal.a.n.16
        /* renamed from: a */
        public InetAddress mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() != JsonToken.NULL) {
                return InetAddress.getByName(aVar.mo13471h());
            }
            aVar.mo13469j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, InetAddress inetAddress) throws IOException {
            cVar.mo13439b(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    };

    /* renamed from: N */
    public static final TypeAdapterFactory f23437N = m13680b(InetAddress.class, f23436M);

    /* renamed from: O */
    public static final TypeAdapter<UUID> f23438O = new TypeAdapter<UUID>() { // from class: com.google.gson.internal.a.n.17
        /* renamed from: a */
        public UUID mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() != JsonToken.NULL) {
                return UUID.fromString(aVar.mo13471h());
            }
            aVar.mo13469j();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, UUID uuid) throws IOException {
            cVar.mo13439b(uuid == null ? null : uuid.toString());
        }
    };

    /* renamed from: P */
    public static final TypeAdapterFactory f23439P = m13682a(UUID.class, f23438O);

    /* renamed from: Q */
    public static final TypeAdapter<Currency> f23440Q = new TypeAdapter<Currency>() { // from class: com.google.gson.internal.a.n.18
        /* renamed from: a */
        public Currency mo9774b(JsonReader aVar) throws IOException {
            return Currency.getInstance(aVar.mo13471h());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Currency currency) throws IOException {
            cVar.mo13439b(currency.getCurrencyCode());
        }
    }.m13494a();

    /* renamed from: R */
    public static final TypeAdapterFactory f23441R = m13682a(Currency.class, f23440Q);

    /* renamed from: S */
    public static final TypeAdapterFactory f23442S = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.19
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
            if (aVar.m13879a() != Timestamp.class) {
                return null;
            }
            final TypeAdapter<T> a = eVar.m13836a((Class) Date.class);
            return (TypeAdapter<T>) new TypeAdapter<Timestamp>() { // from class: com.google.gson.internal.a.n.19.1
                /* renamed from: a */
                public Timestamp mo9774b(JsonReader aVar2) throws IOException {
                    Date date = (Date) a.mo9774b(aVar2);
                    if (date != null) {
                        return new Timestamp(date.getTime());
                    }
                    return null;
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo9776a(JsonWriter cVar, Timestamp timestamp) throws IOException {
                    a.mo9776a(cVar, (JsonWriter) timestamp);
                }
            };
        }
    };

    /* renamed from: T */
    public static final TypeAdapter<Calendar> f23443T = new TypeAdapter<Calendar>() { // from class: com.google.gson.internal.a.n.20

        /* renamed from: a */
        private static final String f23478a = "year";

        /* renamed from: b */
        private static final String f23479b = "month";

        /* renamed from: c */
        private static final String f23480c = "dayOfMonth";

        /* renamed from: d */
        private static final String f23481d = "hourOfDay";

        /* renamed from: e */
        private static final String f23482e = "minute";

        /* renamed from: f */
        private static final String f23483f = "second";

        /* renamed from: a */
        public Calendar mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            aVar.mo13477c();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (aVar.mo13473f() != JsonToken.END_OBJECT) {
                String g = aVar.mo13472g();
                int m = aVar.mo13466m();
                if (f23478a.equals(g)) {
                    i = m;
                } else if ("month".equals(g)) {
                    i2 = m;
                } else if (f23480c.equals(g)) {
                    i3 = m;
                } else if (f23481d.equals(g)) {
                    i4 = m;
                } else if (f23482e.equals(g)) {
                    i5 = m;
                } else if (f23483f.equals(g)) {
                    i6 = m;
                }
            }
            aVar.mo13475d();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.mo13429f();
                return;
            }
            cVar.mo13434d();
            cVar.mo13443a(f23478a);
            cVar.mo13446a(calendar.get(1));
            cVar.mo13443a("month");
            cVar.mo13446a(calendar.get(2));
            cVar.mo13443a(f23480c);
            cVar.mo13446a(calendar.get(5));
            cVar.mo13443a(f23481d);
            cVar.mo13446a(calendar.get(11));
            cVar.mo13443a(f23482e);
            cVar.mo13446a(calendar.get(12));
            cVar.mo13443a(f23483f);
            cVar.mo13446a(calendar.get(13));
            cVar.mo13431e();
        }
    };

    /* renamed from: U */
    public static final TypeAdapterFactory f23444U = m13679b(Calendar.class, GregorianCalendar.class, f23443T);

    /* renamed from: V */
    public static final TypeAdapter<Locale> f23445V = new TypeAdapter<Locale>() { // from class: com.google.gson.internal.a.n.21
        /* renamed from: a */
        public Locale mo9774b(JsonReader aVar) throws IOException {
            String str = null;
            if (aVar.mo13473f() == JsonToken.NULL) {
                aVar.mo13469j();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.mo13471h(), "_");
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
        public void mo9776a(JsonWriter cVar, Locale locale) throws IOException {
            cVar.mo13439b(locale == null ? null : locale.toString());
        }
    };

    /* renamed from: W */
    public static final TypeAdapterFactory f23446W = m13682a(Locale.class, f23445V);

    /* renamed from: X */
    public static final TypeAdapter<JsonElement> f23447X = new TypeAdapter<JsonElement>() { // from class: com.google.gson.internal.a.n.22
        /* renamed from: a */
        public JsonElement mo9774b(JsonReader aVar) throws IOException {
            switch (C421530.f23498a[aVar.mo13473f().ordinal()]) {
                case 1:
                    return new JsonPrimitive((Number) new LazilyParsedNumber(aVar.mo13471h()));
                case 2:
                    return new JsonPrimitive(Boolean.valueOf(aVar.mo13470i()));
                case 3:
                    return new JsonPrimitive(aVar.mo13471h());
                case 4:
                    aVar.mo13469j();
                    return JsonNull.f23558a;
                case 5:
                    JsonArray hVar = new JsonArray();
                    aVar.mo13487a();
                    while (aVar.mo13474e()) {
                        hVar.m13777a(mo9774b(aVar));
                    }
                    aVar.mo13482b();
                    return hVar;
                case 6:
                    JsonObject mVar = new JsonObject();
                    aVar.mo13477c();
                    while (aVar.mo13474e()) {
                        mVar.m13535a(aVar.mo13472g(), mo9774b(aVar));
                    }
                    aVar.mo13475d();
                    return mVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9776a(JsonWriter cVar, JsonElement kVar) throws IOException {
            if (kVar == null || kVar.m13544s()) {
                cVar.mo13429f();
            } else if (kVar.m13545r()) {
                JsonPrimitive v = kVar.m13541v();
                if (v.m13500y()) {
                    cVar.mo13444a(v.mo13514c());
                } else if (v.m13516b()) {
                    cVar.mo13442a(v.mo13503n());
                } else {
                    cVar.mo13439b(v.mo13513d());
                }
            } else if (kVar.m13547p()) {
                cVar.mo13441b();
                Iterator<JsonElement> it = kVar.m13542u().iterator();
                while (it.hasNext()) {
                    mo9776a(cVar, it.next());
                }
                cVar.mo13437c();
            } else if (kVar.m13546q()) {
                cVar.mo13434d();
                for (Map.Entry<String, JsonElement> entry : kVar.m13543t().m13530b()) {
                    cVar.mo13443a(entry.getKey());
                    mo9776a(cVar, entry.getValue());
                }
                cVar.mo13431e();
            } else {
                throw new IllegalArgumentException("Couldn't write " + kVar.getClass());
            }
        }
    };

    /* renamed from: Y */
    public static final TypeAdapterFactory f23448Y = m13680b(JsonElement.class, f23447X);

    /* renamed from: Z */
    public static final TypeAdapterFactory f23449Z = new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.24
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
            Class a = aVar.m13879a();
            if (!Enum.class.isAssignableFrom(a) || a == Enum.class) {
                return null;
            }
            if (!a.isEnum()) {
                a = (Class<? super Object>) a.getSuperclass();
            }
            return new C4228a(a);
        }
    };

    private TypeAdapters() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypeAdapters.java */
    /* renamed from: com.google.gson.internal.a.n$30 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C421530 {

        /* renamed from: a */
        static final /* synthetic */ int[] f23498a = new int[JsonToken.values().length];

        static {
            try {
                f23498a[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23498a[JsonToken.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23498a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23498a[JsonToken.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23498a[JsonToken.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23498a[JsonToken.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23498a[JsonToken.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23498a[JsonToken.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f23498a[JsonToken.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f23498a[JsonToken.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: com.google.gson.internal.a.n$a */
    /* loaded from: classes.dex */
    private static final class C4228a<T extends Enum<T>> extends TypeAdapter<T> {

        /* renamed from: a */
        private final Map<String, T> f23499a = new HashMap();

        /* renamed from: b */
        private final Map<T, String> f23500b = new HashMap();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo9776a(JsonWriter cVar, Object obj) throws IOException {
            m13619a(cVar, (JsonWriter) ((Enum) obj));
        }

        public C4228a(Class<T> cls) {
            T[] enumConstants;
            try {
                for (T t : cls.getEnumConstants()) {
                    String name = t.name();
                    SerializedName serializedName = (SerializedName) cls.getField(name).getAnnotation(SerializedName.class);
                    if (serializedName != null) {
                        name = serializedName.value();
                        for (String str : serializedName.alternate()) {
                            this.f23499a.put(str, t);
                        }
                    }
                    this.f23499a.put(name, t);
                    this.f23500b.put(t, name);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        /* renamed from: a */
        public T mo9774b(JsonReader aVar) throws IOException {
            if (aVar.mo13473f() != JsonToken.NULL) {
                return this.f23499a.get(aVar.mo13471h());
            }
            aVar.mo13469j();
            return null;
        }

        /* renamed from: a */
        public void m13619a(JsonWriter cVar, T t) throws IOException {
            cVar.mo13439b(t == null ? null : this.f23500b.get(t));
        }
    }

    /* renamed from: a */
    public static <TT> TypeAdapterFactory m13683a(final TypeToken<TT> aVar, final TypeAdapter<TT> sVar) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.25
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar2) {
                if (aVar2.equals(TypeToken.this)) {
                    return sVar;
                }
                return null;
            }
        };
    }

    /* renamed from: a */
    public static <TT> TypeAdapterFactory m13682a(final Class<TT> cls, final TypeAdapter<TT> sVar) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.26
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
                if (aVar.m13879a() == cls) {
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
    public static <TT> TypeAdapterFactory m13681a(final Class<TT> cls, final Class<TT> cls2, final TypeAdapter<? super TT> sVar) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.27
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
                Class<? super T> a = aVar.m13879a();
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
    public static <TT> TypeAdapterFactory m13679b(final Class<TT> cls, final Class<? extends TT> cls2, final TypeAdapter<? super TT> sVar) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.28
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo13421a(Gson eVar, TypeToken<T> aVar) {
                Class<? super T> a = aVar.m13879a();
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
    public static <T1> TypeAdapterFactory m13680b(final Class<T1> cls, final TypeAdapter<T1> sVar) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.a.n.29
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T2> TypeAdapter<T2> mo13421a(Gson eVar, TypeToken<T2> aVar) {
                final Class<? super T2> a = aVar.m13879a();
                if (!cls.isAssignableFrom(a)) {
                    return null;
                }
                return (TypeAdapter<T2>) new TypeAdapter<T1>() { // from class: com.google.gson.internal.a.n.29.1
                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: a */
                    public void mo9776a(JsonWriter cVar, T1 t1) throws IOException {
                        sVar.mo9776a(cVar, (JsonWriter) t1);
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
                    public T1 mo9774b(com.google.gson.stream.JsonReader r4) throws java.io.IOException {
                        /*
                            r3 = this;
                            com.google.gson.internal.a.n$29 r0 = com.google.gson.internal.p220a.TypeAdapters.C421229.this
                            com.google.gson.s r0 = r2
                            java.lang.Object r4 = r0.mo9774b(r4)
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
                        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.p220a.TypeAdapters.C421229.C42131.mo9774b(com.google.gson.stream.a):java.lang.Object");
                    }
                };
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + sVar + "]";
            }
        };
    }
}
