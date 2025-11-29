package com.google.gson.internal.bind;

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
import com.google.gson.reflect.TypeToken;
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

/* loaded from: classes2.dex */
public final class TypeAdapters {

    /* renamed from: a */
    public static final TypeAdapter<Class> f27855a = new TypeAdapter<Class>() { // from class: com.google.gson.internal.bind.TypeAdapters.1
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Class mo15235a(JsonReader jsonReader) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }
    }.m15392a();

    /* renamed from: b */
    public static final TypeAdapterFactory f27856b = m15269a(Class.class, f27855a);

    /* renamed from: c */
    public static final TypeAdapter<BitSet> f27857c = new TypeAdapter<BitSet>() { // from class: com.google.gson.internal.bind.TypeAdapters.2
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
            if (java.lang.Integer.parseInt(r1) != 0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
            r5 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
            if (r8.mo15220U() != 0) goto L22;
         */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.util.BitSet mo15235a(com.google.gson.stream.JsonReader r8) throws java.io.IOException {
            /*
                r7 = this;
                java.util.BitSet r0 = new java.util.BitSet
                r0.<init>()
                r8.mo15214a()
                com.google.gson.stream.JsonToken r1 = r8.mo15209aa()
                r2 = 0
                r3 = 0
            Le:
                com.google.gson.stream.JsonToken r4 = com.google.gson.stream.JsonToken.END_ARRAY
                if (r1 == r4) goto L75
                int[] r4 = com.google.gson.internal.bind.TypeAdapters.C416336.f27895a
                int r5 = r1.ordinal()
                r4 = r4[r5]
                r5 = 1
                if (r4 == r5) goto L63
                r6 = 2
                if (r4 == r6) goto L5e
                r6 = 3
                if (r4 != r6) goto L47
                java.lang.String r1 = r8.mo15216Y()
                int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L30
                if (r1 == 0) goto L2e
                goto L69
            L2e:
                r5 = 0
                goto L69
            L30:
                com.google.gson.JsonSyntaxException r8 = new com.google.gson.JsonSyntaxException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Error: Expecting: bitset number value (1, 0), Found: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            L47:
                com.google.gson.JsonSyntaxException r8 = new com.google.gson.JsonSyntaxException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Invalid bitset value type: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r8.<init>(r0)
                throw r8
            L5e:
                boolean r5 = r8.mo15222S()
                goto L69
            L63:
                int r1 = r8.mo15220U()
                if (r1 == 0) goto L2e
            L69:
                if (r5 == 0) goto L6e
                r0.set(r3)
            L6e:
                int r3 = r3 + 1
                com.google.gson.stream.JsonToken r1 = r8.mo15209aa()
                goto Le
            L75:
                r8.mo15195f()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.bind.TypeAdapters.C41432.mo15235a(com.google.gson.stream.JsonReader):java.util.BitSet");
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, BitSet bitSet) throws IOException {
            jsonWriter.mo15173c();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                jsonWriter.mo15180a(bitSet.get(i) ? 1L : 0L);
            }
            jsonWriter.mo15169e();
        }
    }.m15392a();

    /* renamed from: d */
    public static final TypeAdapterFactory f27858d = m15269a(BitSet.class, f27857c);

    /* renamed from: e */
    public static final TypeAdapter<Boolean> f27859e = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.3
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Boolean mo15235a(JsonReader jsonReader) throws IOException {
            JsonToken aa = jsonReader.mo15209aa();
            if (aa == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            } else if (aa == JsonToken.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(jsonReader.mo15216Y()));
            } else {
                return Boolean.valueOf(jsonReader.mo15222S());
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, Boolean bool) throws IOException {
            jsonWriter.mo15179a(bool);
        }
    };

    /* renamed from: f */
    public static final TypeAdapter<Boolean> f27860f = new TypeAdapter<Boolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.4
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Boolean mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() != JsonToken.NULL) {
                return Boolean.valueOf(jsonReader.mo15216Y());
            }
            jsonReader.mo15217X();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, Boolean bool) throws IOException {
            jsonWriter.mo15163g(bool == null ? "null" : bool.toString());
        }
    };

    /* renamed from: g */
    public static final TypeAdapterFactory f27861g = m15268a(Boolean.TYPE, Boolean.class, f27859e);

    /* renamed from: h */
    public static final TypeAdapter<Number> f27862h = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.5
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            try {
                return Byte.valueOf((byte) jsonReader.mo15220U());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.mo15178a(number);
        }
    };

    /* renamed from: i */
    public static final TypeAdapterFactory f27863i = m15268a(Byte.TYPE, Byte.class, f27862h);

    /* renamed from: j */
    public static final TypeAdapter<Number> f27864j = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.6
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            try {
                return Short.valueOf((short) jsonReader.mo15220U());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.mo15178a(number);
        }
    };

    /* renamed from: k */
    public static final TypeAdapterFactory f27865k = m15268a(Short.TYPE, Short.class, f27864j);

    /* renamed from: l */
    public static final TypeAdapter<Number> f27866l = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.7
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            try {
                return Integer.valueOf(jsonReader.mo15220U());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.mo15178a(number);
        }
    };

    /* renamed from: m */
    public static final TypeAdapterFactory f27867m = m15268a(Integer.TYPE, Integer.class, f27866l);

    /* renamed from: n */
    public static final TypeAdapter<AtomicInteger> f27868n = new TypeAdapter<AtomicInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.8
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public AtomicInteger mo15235a(JsonReader jsonReader) throws IOException {
            try {
                return new AtomicInteger(jsonReader.mo15220U());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, AtomicInteger atomicInteger) throws IOException {
            jsonWriter.mo15180a(atomicInteger.get());
        }
    }.m15392a();

    /* renamed from: o */
    public static final TypeAdapterFactory f27869o = m15269a(AtomicInteger.class, f27868n);

    /* renamed from: p */
    public static final TypeAdapter<AtomicBoolean> f27870p = new TypeAdapter<AtomicBoolean>() { // from class: com.google.gson.internal.bind.TypeAdapters.9
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public AtomicBoolean mo15235a(JsonReader jsonReader) throws IOException {
            return new AtomicBoolean(jsonReader.mo15222S());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, AtomicBoolean atomicBoolean) throws IOException {
            jsonWriter.mo15170d(atomicBoolean.get());
        }
    }.m15392a();

    /* renamed from: q */
    public static final TypeAdapterFactory f27871q = m15269a(AtomicBoolean.class, f27870p);

    /* renamed from: r */
    public static final TypeAdapter<AtomicIntegerArray> f27872r = new TypeAdapter<AtomicIntegerArray>() { // from class: com.google.gson.internal.bind.TypeAdapters.10
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public AtomicIntegerArray mo15235a(JsonReader jsonReader) throws IOException {
            ArrayList arrayList = new ArrayList();
            jsonReader.mo15214a();
            while (jsonReader.mo15191h()) {
                try {
                    arrayList.add(Integer.valueOf(jsonReader.mo15220U()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            jsonReader.mo15195f();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, AtomicIntegerArray atomicIntegerArray) throws IOException {
            jsonWriter.mo15173c();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                jsonWriter.mo15180a(atomicIntegerArray.get(i));
            }
            jsonWriter.mo15169e();
        }
    }.m15392a();

    /* renamed from: s */
    public static final TypeAdapterFactory f27873s = m15269a(AtomicIntegerArray.class, f27872r);

    /* renamed from: t */
    public static final TypeAdapter<Number> f27874t = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.11
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            try {
                return Long.valueOf(jsonReader.mo15219V());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.mo15178a(number);
        }
    };

    /* renamed from: u */
    public static final TypeAdapter<Number> f27875u = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.12
        /* JADX WARN: Can't rename method to resolve collision */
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
            jsonWriter.mo15178a(number);
        }
    };

    /* renamed from: v */
    public static final TypeAdapter<Number> f27876v = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.13
        /* JADX WARN: Can't rename method to resolve collision */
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
            jsonWriter.mo15178a(number);
        }
    };

    /* renamed from: w */
    public static final TypeAdapter<Number> f27877w = new TypeAdapter<Number>() { // from class: com.google.gson.internal.bind.TypeAdapters.14
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Number mo15235a(JsonReader jsonReader) throws IOException {
            JsonToken aa = jsonReader.mo15209aa();
            int i = C416336.f27895a[aa.ordinal()];
            if (i == 1 || i == 3) {
                return new LazilyParsedNumber(jsonReader.mo15216Y());
            }
            if (i == 4) {
                jsonReader.mo15217X();
                return null;
            }
            throw new JsonSyntaxException("Expecting number, got: " + aa);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, Number number) throws IOException {
            jsonWriter.mo15178a(number);
        }
    };

    /* renamed from: x */
    public static final TypeAdapterFactory f27878x = m15269a(Number.class, f27877w);

    /* renamed from: y */
    public static final TypeAdapter<Character> f27879y = new TypeAdapter<Character>() { // from class: com.google.gson.internal.bind.TypeAdapters.15
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public Character mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            String Y = jsonReader.mo15216Y();
            if (Y.length() == 1) {
                return Character.valueOf(Y.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + Y);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, Character ch) throws IOException {
            jsonWriter.mo15163g(ch == null ? null : String.valueOf(ch));
        }
    };

    /* renamed from: z */
    public static final TypeAdapterFactory f27880z = m15268a(Character.TYPE, Character.class, f27879y);

    /* renamed from: A */
    public static final TypeAdapter<String> f27829A = new TypeAdapter<String>() { // from class: com.google.gson.internal.bind.TypeAdapters.16
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public String mo15235a(JsonReader jsonReader) throws IOException {
            JsonToken aa = jsonReader.mo15209aa();
            if (aa == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            } else if (aa == JsonToken.BOOLEAN) {
                return Boolean.toString(jsonReader.mo15222S());
            } else {
                return jsonReader.mo15216Y();
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, String str) throws IOException {
            jsonWriter.mo15163g(str);
        }
    };

    /* renamed from: B */
    public static final TypeAdapter<BigDecimal> f27830B = new TypeAdapter<BigDecimal>() { // from class: com.google.gson.internal.bind.TypeAdapters.17
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BigDecimal mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            try {
                return new BigDecimal(jsonReader.mo15216Y());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, BigDecimal bigDecimal) throws IOException {
            jsonWriter.mo15178a(bigDecimal);
        }
    };

    /* renamed from: C */
    public static final TypeAdapter<BigInteger> f27831C = new TypeAdapter<BigInteger>() { // from class: com.google.gson.internal.bind.TypeAdapters.18
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public BigInteger mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            try {
                return new BigInteger(jsonReader.mo15216Y());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, BigInteger bigInteger) throws IOException {
            jsonWriter.mo15178a(bigInteger);
        }
    };

    /* renamed from: D */
    public static final TypeAdapterFactory f27832D = m15269a(String.class, f27829A);

    /* renamed from: E */
    public static final TypeAdapter<StringBuilder> f27833E = new TypeAdapter<StringBuilder>() { // from class: com.google.gson.internal.bind.TypeAdapters.19
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public StringBuilder mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() != JsonToken.NULL) {
                return new StringBuilder(jsonReader.mo15216Y());
            }
            jsonReader.mo15217X();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, StringBuilder sb) throws IOException {
            jsonWriter.mo15163g(sb == null ? null : sb.toString());
        }
    };

    /* renamed from: F */
    public static final TypeAdapterFactory f27834F = m15269a(StringBuilder.class, f27833E);

    /* renamed from: G */
    public static final TypeAdapter<StringBuffer> f27835G = new TypeAdapter<StringBuffer>() { // from class: com.google.gson.internal.bind.TypeAdapters.20
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public StringBuffer mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() != JsonToken.NULL) {
                return new StringBuffer(jsonReader.mo15216Y());
            }
            jsonReader.mo15217X();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, StringBuffer stringBuffer) throws IOException {
            jsonWriter.mo15163g(stringBuffer == null ? null : stringBuffer.toString());
        }
    };

    /* renamed from: H */
    public static final TypeAdapterFactory f27836H = m15269a(StringBuffer.class, f27835G);

    /* renamed from: I */
    public static final TypeAdapter<URL> f27837I = new TypeAdapter<URL>() { // from class: com.google.gson.internal.bind.TypeAdapters.21
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public URL mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            String Y = jsonReader.mo15216Y();
            if ("null".equals(Y)) {
                return null;
            }
            return new URL(Y);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, URL url) throws IOException {
            jsonWriter.mo15163g(url == null ? null : url.toExternalForm());
        }
    };

    /* renamed from: J */
    public static final TypeAdapterFactory f27838J = m15269a(URL.class, f27837I);

    /* renamed from: K */
    public static final TypeAdapter<URI> f27839K = new TypeAdapter<URI>() { // from class: com.google.gson.internal.bind.TypeAdapters.22
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public URI mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            try {
                String Y = jsonReader.mo15216Y();
                if ("null".equals(Y)) {
                    return null;
                }
                return new URI(Y);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, URI uri) throws IOException {
            jsonWriter.mo15163g(uri == null ? null : uri.toASCIIString());
        }
    };

    /* renamed from: L */
    public static final TypeAdapterFactory f27840L = m15269a(URI.class, f27839K);

    /* renamed from: M */
    public static final TypeAdapter<InetAddress> f27841M = new TypeAdapter<InetAddress>() { // from class: com.google.gson.internal.bind.TypeAdapters.23
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public InetAddress mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() != JsonToken.NULL) {
                return InetAddress.getByName(jsonReader.mo15216Y());
            }
            jsonReader.mo15217X();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, InetAddress inetAddress) throws IOException {
            jsonWriter.mo15163g(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    };

    /* renamed from: N */
    public static final TypeAdapterFactory f27842N = m15267b(InetAddress.class, f27841M);

    /* renamed from: O */
    public static final TypeAdapter<UUID> f27843O = new TypeAdapter<UUID>() { // from class: com.google.gson.internal.bind.TypeAdapters.24
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public UUID mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() != JsonToken.NULL) {
                return UUID.fromString(jsonReader.mo15216Y());
            }
            jsonReader.mo15217X();
            return null;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, UUID uuid) throws IOException {
            jsonWriter.mo15163g(uuid == null ? null : uuid.toString());
        }
    };

    /* renamed from: P */
    public static final TypeAdapterFactory f27844P = m15269a(UUID.class, f27843O);

    /* renamed from: Q */
    public static final TypeAdapter<Currency> f27845Q = new TypeAdapter<Currency>() { // from class: com.google.gson.internal.bind.TypeAdapters.25
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Currency mo15235a(JsonReader jsonReader) throws IOException {
            return Currency.getInstance(jsonReader.mo15216Y());
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, Currency currency) throws IOException {
            jsonWriter.mo15163g(currency.getCurrencyCode());
        }
    }.m15392a();

    /* renamed from: R */
    public static final TypeAdapterFactory f27846R = m15269a(Currency.class, f27845Q);

    /* renamed from: S */
    public static final TypeAdapterFactory f27847S = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.26
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
            if (typeToken.getRawType() != Timestamp.class) {
                return null;
            }
            final TypeAdapter<T> a = gson.m15438a((Class) Date.class);
            return (TypeAdapter<T>) new TypeAdapter<Timestamp>() { // from class: com.google.gson.internal.bind.TypeAdapters.26.1
                @Override // com.google.gson.TypeAdapter
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public Timestamp mo15235a(JsonReader jsonReader) throws IOException {
                    Date date = (Date) a.mo15235a(jsonReader);
                    if (date != null) {
                        return new Timestamp(date.getTime());
                    }
                    return null;
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo15233a(JsonWriter jsonWriter, Timestamp timestamp) throws IOException {
                    a.mo15233a(jsonWriter, timestamp);
                }
            };
        }
    };

    /* renamed from: T */
    public static final TypeAdapter<Calendar> f27848T = new TypeAdapter<Calendar>() { // from class: com.google.gson.internal.bind.TypeAdapters.27
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Calendar mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            jsonReader.mo15208b();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (jsonReader.mo15209aa() != JsonToken.END_OBJECT) {
                String W = jsonReader.mo15218W();
                int U = jsonReader.mo15220U();
                if ("year".equals(W)) {
                    i = U;
                } else if ("month".equals(W)) {
                    i2 = U;
                } else if ("dayOfMonth".equals(W)) {
                    i3 = U;
                } else if ("hourOfDay".equals(W)) {
                    i4 = U;
                } else if ("minute".equals(W)) {
                    i5 = U;
                } else if ("second".equals(W)) {
                    i6 = U;
                }
            }
            jsonReader.mo15193g();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, Calendar calendar) throws IOException {
            if (calendar == null) {
                jsonWriter.mo15187S();
                return;
            }
            jsonWriter.mo15171d();
            jsonWriter.mo15177a("year");
            jsonWriter.mo15180a(calendar.get(1));
            jsonWriter.mo15177a("month");
            jsonWriter.mo15180a(calendar.get(2));
            jsonWriter.mo15177a("dayOfMonth");
            jsonWriter.mo15180a(calendar.get(5));
            jsonWriter.mo15177a("hourOfDay");
            jsonWriter.mo15180a(calendar.get(11));
            jsonWriter.mo15177a("minute");
            jsonWriter.mo15180a(calendar.get(12));
            jsonWriter.mo15177a("second");
            jsonWriter.mo15180a(calendar.get(13));
            jsonWriter.mo15166f();
        }
    };

    /* renamed from: U */
    public static final TypeAdapterFactory f27849U = m15266b(Calendar.class, GregorianCalendar.class, f27848T);

    /* renamed from: V */
    public static final TypeAdapter<Locale> f27850V = new TypeAdapter<Locale>() { // from class: com.google.gson.internal.bind.TypeAdapters.28
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public Locale mo15235a(JsonReader jsonReader) throws IOException {
            String str = null;
            if (jsonReader.mo15209aa() == JsonToken.NULL) {
                jsonReader.mo15217X();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(jsonReader.mo15216Y(), "_");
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
        public void mo15233a(JsonWriter jsonWriter, Locale locale) throws IOException {
            jsonWriter.mo15163g(locale == null ? null : locale.toString());
        }
    };

    /* renamed from: W */
    public static final TypeAdapterFactory f27851W = m15269a(Locale.class, f27850V);

    /* renamed from: X */
    public static final TypeAdapter<JsonElement> f27852X = new TypeAdapter<JsonElement>() { // from class: com.google.gson.internal.bind.TypeAdapters.29
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public JsonElement mo15235a(JsonReader jsonReader) throws IOException {
            switch (C416336.f27895a[jsonReader.mo15209aa().ordinal()]) {
                case 1:
                    return new JsonPrimitive(new LazilyParsedNumber(jsonReader.mo15216Y()));
                case 2:
                    return new JsonPrimitive(Boolean.valueOf(jsonReader.mo15222S()));
                case 3:
                    return new JsonPrimitive(jsonReader.mo15216Y());
                case 4:
                    jsonReader.mo15217X();
                    return JsonNull.f27672a;
                case 5:
                    JsonArray jsonArray = new JsonArray();
                    jsonReader.mo15214a();
                    while (jsonReader.mo15191h()) {
                        jsonArray.m15414a(mo15235a(jsonReader));
                    }
                    jsonReader.mo15195f();
                    return jsonArray;
                case 6:
                    JsonObject jsonObject = new JsonObject();
                    jsonReader.mo15208b();
                    while (jsonReader.mo15191h()) {
                        jsonObject.m15406a(jsonReader.mo15218W(), mo15235a(jsonReader));
                    }
                    jsonReader.mo15193g();
                    return jsonObject;
                default:
                    throw new IllegalArgumentException();
            }
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo15233a(JsonWriter jsonWriter, JsonElement jsonElement) throws IOException {
            if (jsonElement == null || jsonElement.m15409j()) {
                jsonWriter.mo15187S();
            } else if (jsonElement.m15407m()) {
                JsonPrimitive h = jsonElement.m15411h();
                if (h.m15395u()) {
                    jsonWriter.mo15178a(h.m15398r());
                } else if (h.m15396t()) {
                    jsonWriter.mo15170d(h.m15402n());
                } else {
                    jsonWriter.mo15163g(h.m15397s());
                }
            } else if (jsonElement.m15410i()) {
                jsonWriter.mo15173c();
                Iterator<JsonElement> it = jsonElement.m15413a().iterator();
                while (it.hasNext()) {
                    mo15233a(jsonWriter, it.next());
                }
                jsonWriter.mo15169e();
            } else if (jsonElement.m15408k()) {
                jsonWriter.mo15171d();
                for (Map.Entry<String, JsonElement> entry : jsonElement.m15412e().entrySet()) {
                    jsonWriter.mo15177a(entry.getKey());
                    mo15233a(jsonWriter, entry.getValue());
                }
                jsonWriter.mo15166f();
            } else {
                throw new IllegalArgumentException("Couldn't write " + jsonElement.getClass());
            }
        }
    };

    /* renamed from: Y */
    public static final TypeAdapterFactory f27853Y = m15267b(JsonElement.class, f27852X);

    /* renamed from: Z */
    public static final TypeAdapterFactory f27854Z = new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.30
        @Override // com.google.gson.TypeAdapterFactory
        /* renamed from: a */
        public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
            Class rawType = typeToken.getRawType();
            if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                return null;
            }
            if (!rawType.isEnum()) {
                rawType = (Class<? super Object>) rawType.getSuperclass();
            }
            return new EnumTypeAdapter(rawType);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.gson.internal.bind.TypeAdapters$36 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C416336 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27895a = new int[JsonToken.values().length];

        static {
            try {
                f27895a[JsonToken.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27895a[JsonToken.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27895a[JsonToken.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27895a[JsonToken.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27895a[JsonToken.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f27895a[JsonToken.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f27895a[JsonToken.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f27895a[JsonToken.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f27895a[JsonToken.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f27895a[JsonToken.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* loaded from: classes2.dex */
    private static final class EnumTypeAdapter<T extends Enum<T>> extends TypeAdapter<T> {

        /* renamed from: a */
        public final Map<String, T> f27896a = new HashMap();

        /* renamed from: b */
        public final Map<T, String> f27897b = new HashMap();

        public EnumTypeAdapter(Class<T> cls) {
            T[] enumConstants;
            try {
                for (T t : cls.getEnumConstants()) {
                    String name = t.name();
                    SerializedName serializedName = (SerializedName) cls.getField(name).getAnnotation(SerializedName.class);
                    if (serializedName != null) {
                        name = serializedName.value();
                        for (String str : serializedName.alternate()) {
                            this.f27896a.put(str, t);
                        }
                    }
                    this.f27896a.put(name, t);
                    this.f27897b.put(t, name);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo15233a(JsonWriter jsonWriter, Object obj) throws IOException {
            m15234a(jsonWriter, (JsonWriter) ((Enum) obj));
        }

        @Override // com.google.gson.TypeAdapter
        /* renamed from: a */
        public T mo15235a(JsonReader jsonReader) throws IOException {
            if (jsonReader.mo15209aa() != JsonToken.NULL) {
                return this.f27896a.get(jsonReader.mo15216Y());
            }
            jsonReader.mo15217X();
            return null;
        }

        /* renamed from: a */
        public void m15234a(JsonWriter jsonWriter, T t) throws IOException {
            jsonWriter.mo15163g(t == null ? null : this.f27897b.get(t));
        }
    }

    public TypeAdapters() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static <TT> TypeAdapterFactory m15270a(final TypeToken<TT> typeToken, final TypeAdapter<TT> typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.31
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken2) {
                if (typeToken2.equals(TypeToken.this)) {
                    return typeAdapter;
                }
                return null;
            }
        };
    }

    /* renamed from: b */
    public static <TT> TypeAdapterFactory m15266b(final Class<TT> cls, final Class<? extends TT> cls2, final TypeAdapter<? super TT> typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.34
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
                Class<? super T> rawType = typeToken.getRawType();
                if (rawType == cls || rawType == cls2) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    /* renamed from: a */
    public static <TT> TypeAdapterFactory m15269a(final Class<TT> cls, final TypeAdapter<TT> typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.32
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
                if (typeToken.getRawType() == cls) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    /* renamed from: b */
    public static <T1> TypeAdapterFactory m15267b(final Class<T1> cls, final TypeAdapter<T1> typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.35
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T2> TypeAdapter<T2> mo15242a(Gson gson, TypeToken<T2> typeToken) {
                final Class<? super T2> rawType = typeToken.getRawType();
                if (!cls.isAssignableFrom(rawType)) {
                    return null;
                }
                return (TypeAdapter<T2>) new TypeAdapter<T1>() { // from class: com.google.gson.internal.bind.TypeAdapters.35.1
                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: a */
                    public void mo15233a(JsonWriter jsonWriter, T1 t1) throws IOException {
                        typeAdapter.mo15233a(jsonWriter, t1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, T1] */
                    @Override // com.google.gson.TypeAdapter
                    /* renamed from: a */
                    public T1 mo15235a(JsonReader jsonReader) throws IOException {
                        ?? a = typeAdapter.mo15235a(jsonReader);
                        if (a == 0 || rawType.isInstance(a)) {
                            return a;
                        }
                        throw new JsonSyntaxException("Expected a " + rawType.getName() + " but was " + a.getClass().getName());
                    }
                };
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }

    /* renamed from: a */
    public static <TT> TypeAdapterFactory m15268a(final Class<TT> cls, final Class<TT> cls2, final TypeAdapter<? super TT> typeAdapter) {
        return new TypeAdapterFactory() { // from class: com.google.gson.internal.bind.TypeAdapters.33
            @Override // com.google.gson.TypeAdapterFactory
            /* renamed from: a */
            public <T> TypeAdapter<T> mo15242a(Gson gson, TypeToken<T> typeToken) {
                Class<? super T> rawType = typeToken.getRawType();
                if (rawType == cls || rawType == cls2) {
                    return typeAdapter;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + typeAdapter + "]";
            }
        };
    }
}
