package tencent.p561ra;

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
import java.util.ConcurrentModificationException;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import tencent.p468oa.AbstractC4102z;
import tencent.p468oa.C4098j;
import tencent.p468oa.JsonArray;
import tencent.p468oa.JsonElement;
import tencent.p468oa.JsonIOException;
import tencent.p468oa.JsonNull;
import tencent.p468oa.JsonObject;
import tencent.p468oa.JsonPrimitive;
import tencent.p468oa.JsonSyntaxException;
import tencent.p468oa.TypeAdapter;
import tencent.p468oa.TypeAdapterFactory;
import tencent.p499pa.SerializedName;
import tencent.p530qa.LazilyParsedNumber;
import tencent.p530qa.LinkedTreeMap;
import tencent.p583s1.outline;
import tencent.p654ua.TypeToken;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonToken;
import tencent.p685va.JsonWriter;

/* renamed from: tencent.ra.o */
/* loaded from: classes.dex */
public final class TypeAdapters {

    /* renamed from: A */
    public static final AbstractC4102z<String> f19787A;

    /* renamed from: D */
    public static final TypeAdapterFactory f19790D;

    /* renamed from: E */
    public static final AbstractC4102z<StringBuilder> f19791E;

    /* renamed from: F */
    public static final TypeAdapterFactory f19792F;

    /* renamed from: G */
    public static final AbstractC4102z<StringBuffer> f19793G;

    /* renamed from: H */
    public static final TypeAdapterFactory f19794H;

    /* renamed from: I */
    public static final AbstractC4102z<URL> f19795I;

    /* renamed from: J */
    public static final TypeAdapterFactory f19796J;

    /* renamed from: K */
    public static final AbstractC4102z<URI> f19797K;

    /* renamed from: L */
    public static final TypeAdapterFactory f19798L;

    /* renamed from: M */
    public static final AbstractC4102z<InetAddress> f19799M;

    /* renamed from: N */
    public static final TypeAdapterFactory f19800N;

    /* renamed from: O */
    public static final AbstractC4102z<UUID> f19801O;

    /* renamed from: P */
    public static final TypeAdapterFactory f19802P;

    /* renamed from: Q */
    public static final AbstractC4102z<Currency> f19803Q;

    /* renamed from: R */
    public static final TypeAdapterFactory f19804R;

    /* renamed from: T */
    public static final AbstractC4102z<Calendar> f19806T;

    /* renamed from: U */
    public static final TypeAdapterFactory f19807U;

    /* renamed from: V */
    public static final AbstractC4102z<Locale> f19808V;

    /* renamed from: W */
    public static final TypeAdapterFactory f19809W;

    /* renamed from: X */
    public static final AbstractC4102z<JsonElement> f19810X;

    /* renamed from: Y */
    public static final TypeAdapterFactory f19811Y;

    /* renamed from: a */
    public static final AbstractC4102z<Class> f19813a;

    /* renamed from: b */
    public static final TypeAdapterFactory f19814b;

    /* renamed from: c */
    public static final AbstractC4102z<BitSet> f19815c;

    /* renamed from: d */
    public static final TypeAdapterFactory f19816d;

    /* renamed from: e */
    public static final AbstractC4102z<Boolean> f19817e;

    /* renamed from: g */
    public static final TypeAdapterFactory f19819g;

    /* renamed from: h */
    public static final AbstractC4102z<Number> f19820h;

    /* renamed from: i */
    public static final TypeAdapterFactory f19821i;

    /* renamed from: j */
    public static final AbstractC4102z<Number> f19822j;

    /* renamed from: k */
    public static final TypeAdapterFactory f19823k;

    /* renamed from: l */
    public static final AbstractC4102z<Number> f19824l;

    /* renamed from: m */
    public static final TypeAdapterFactory f19825m;

    /* renamed from: n */
    public static final AbstractC4102z<AtomicInteger> f19826n;

    /* renamed from: o */
    public static final TypeAdapterFactory f19827o;

    /* renamed from: p */
    public static final AbstractC4102z<AtomicBoolean> f19828p;

    /* renamed from: q */
    public static final TypeAdapterFactory f19829q;

    /* renamed from: r */
    public static final AbstractC4102z<AtomicIntegerArray> f19830r;

    /* renamed from: s */
    public static final TypeAdapterFactory f19831s;

    /* renamed from: w */
    public static final AbstractC4102z<Number> f19835w;

    /* renamed from: x */
    public static final TypeAdapterFactory f19836x;

    /* renamed from: y */
    public static final AbstractC4102z<Character> f19837y;

    /* renamed from: z */
    public static final TypeAdapterFactory f19838z;

    /* renamed from: f */
    public static final AbstractC4102z<Boolean> f19818f = new C5140y();

    /* renamed from: t */
    public static final AbstractC4102z<Number> f19832t = new C5112b();

    /* renamed from: u */
    public static final AbstractC4102z<Number> f19833u = new C5114c();

    /* renamed from: v */
    public static final AbstractC4102z<Number> f19834v = new C5116d();

    /* renamed from: B */
    public static final AbstractC4102z<BigDecimal> f19788B = new C5122h();

    /* renamed from: C */
    public static final AbstractC4102z<BigInteger> f19789C = new C5123i();

    /* renamed from: S */
    public static final TypeAdapterFactory f19805S = new C5132r();

    /* renamed from: Z */
    public static final TypeAdapterFactory f19812Z = new C5138w();

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$a */
    /* loaded from: classes.dex */
    public class C5110a extends AbstractC4102z<AtomicIntegerArray> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public AtomicIntegerArray mo3803a(JsonReader aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.mo2273b();
            while (aVar.mo2272d0()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.mo2267o0()));
                } catch (NumberFormatException e) {
                    throw new JsonSyntaxException(e);
                }
            }
            aVar.mo2277S();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, AtomicIntegerArray atomicIntegerArray) {
            AtomicIntegerArray atomicIntegerArray2 = atomicIntegerArray;
            cVar.mo2240q();
            int length = atomicIntegerArray2.length();
            for (int i = 0; i < length; i++) {
                cVar.mo2242o0(atomicIntegerArray2.get(i));
            }
            cVar.mo2252S();
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$a0 */
    /* loaded from: classes.dex */
    public class C5111a0 extends AbstractC4102z<Number> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Number mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.mo2267o0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Number number) {
            cVar.mo2239q0(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$b */
    /* loaded from: classes.dex */
    public class C5112b extends AbstractC4102z<Number> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Number mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            try {
                return Long.valueOf(aVar.mo2266p0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Number number) {
            cVar.mo2239q0(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$b0 */
    /* loaded from: classes.dex */
    public class C5113b0 extends AbstractC4102z<Number> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Number mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            try {
                return Integer.valueOf(aVar.mo2267o0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Number number) {
            cVar.mo2239q0(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$c */
    /* loaded from: classes.dex */
    public class C5114c extends AbstractC4102z<Number> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Number mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() != JsonToken.NULL) {
                return Float.valueOf((float) aVar.mo2268n0());
            }
            aVar.mo2261s0();
            return null;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Number number) {
            cVar.mo2239q0(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$c0 */
    /* loaded from: classes.dex */
    public class C5115c0 extends AbstractC4102z<AtomicInteger> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public AtomicInteger mo3803a(JsonReader aVar) {
            try {
                return new AtomicInteger(aVar.mo2267o0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, AtomicInteger atomicInteger) {
            cVar.mo2242o0(atomicInteger.get());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$d */
    /* loaded from: classes.dex */
    public class C5116d extends AbstractC4102z<Number> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Number mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() != JsonToken.NULL) {
                return Double.valueOf(aVar.mo2268n0());
            }
            aVar.mo2261s0();
            return null;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Number number) {
            cVar.mo2239q0(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$d0 */
    /* loaded from: classes.dex */
    public class C5117d0 extends AbstractC4102z<AtomicBoolean> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public AtomicBoolean mo3803a(JsonReader aVar) {
            return new AtomicBoolean(aVar.mo2269m0());
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, AtomicBoolean atomicBoolean) {
            cVar.mo2236s0(atomicBoolean.get());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$e */
    /* loaded from: classes.dex */
    public class C5118e extends AbstractC4102z<Number> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Number mo3803a(JsonReader aVar) {
            JsonToken w0 = aVar.mo2257w0();
            int ordinal = w0.ordinal();
            if (ordinal == 5 || ordinal == 6) {
                return new LazilyParsedNumber(aVar.mo2259u0());
            }
            if (ordinal == 8) {
                aVar.mo2261s0();
                return null;
            }
            throw new JsonSyntaxException("Expecting number, got: " + w0);
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Number number) {
            cVar.mo2239q0(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$e0 */
    /* loaded from: classes.dex */
    public static final class C5119e0<T extends Enum<T>> extends AbstractC4102z<T> {

        /* renamed from: a */
        public final Map<String, T> f19839a = new HashMap();

        /* renamed from: b */
        public final Map<T, String> f19840b = new HashMap();

        public C5119e0(Class<T> cls) {
            T[] enumConstants;
            try {
                for (T t : cls.getEnumConstants()) {
                    String name = t.name();
                    SerializedName bVar = (SerializedName) cls.getField(name).getAnnotation(SerializedName.class);
                    if (bVar != null) {
                        name = bVar.value();
                        for (String str : bVar.alternate()) {
                            this.f19839a.put(str, t);
                        }
                    }
                    this.f19839a.put(name, t);
                    this.f19840b.put(t, name);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Object mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() != JsonToken.NULL) {
                return this.f19839a.get(aVar.mo2259u0());
            }
            aVar.mo2261s0();
            return null;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Object obj) {
            Enum r3 = (Enum) obj;
            cVar.mo2238r0(r3 == null ? null : this.f19840b.get(r3));
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$f */
    /* loaded from: classes.dex */
    public class C5120f extends AbstractC4102z<Character> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Character mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            String u0 = aVar.mo2259u0();
            if (u0.length() == 1) {
                return Character.valueOf(u0.charAt(0));
            }
            throw new JsonSyntaxException(outline.m3662D("Expecting character, got: ", u0));
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Character ch) {
            Character ch2 = ch;
            cVar.mo2238r0(ch2 == null ? null : String.valueOf(ch2));
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$g */
    /* loaded from: classes.dex */
    public class C5121g extends AbstractC4102z<String> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public String mo3803a(JsonReader aVar) {
            JsonToken w0 = aVar.mo2257w0();
            if (w0 == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            } else if (w0 == JsonToken.BOOLEAN) {
                return Boolean.toString(aVar.mo2269m0());
            } else {
                return aVar.mo2259u0();
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, String str) {
            cVar.mo2238r0(str);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$h */
    /* loaded from: classes.dex */
    public class C5122h extends AbstractC4102z<BigDecimal> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public BigDecimal mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            try {
                return new BigDecimal(aVar.mo2259u0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, BigDecimal bigDecimal) {
            cVar.mo2239q0(bigDecimal);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$i */
    /* loaded from: classes.dex */
    public class C5123i extends AbstractC4102z<BigInteger> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public BigInteger mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            try {
                return new BigInteger(aVar.mo2259u0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, BigInteger bigInteger) {
            cVar.mo2239q0(bigInteger);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$j */
    /* loaded from: classes.dex */
    public class C5124j extends AbstractC4102z<StringBuilder> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public StringBuilder mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() != JsonToken.NULL) {
                return new StringBuilder(aVar.mo2259u0());
            }
            aVar.mo2261s0();
            return null;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, StringBuilder sb) {
            StringBuilder sb2 = sb;
            cVar.mo2238r0(sb2 == null ? null : sb2.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$k */
    /* loaded from: classes.dex */
    public class C5125k extends AbstractC4102z<Class> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Class mo3803a(JsonReader aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Class cls) {
            StringBuilder T = outline.m3646T("Attempted to serialize java.lang.Class: ");
            T.append(cls.getName());
            T.append(". Forgot to register a type adapter?");
            throw new UnsupportedOperationException(T.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$l */
    /* loaded from: classes.dex */
    public class C5126l extends AbstractC4102z<StringBuffer> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public StringBuffer mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() != JsonToken.NULL) {
                return new StringBuffer(aVar.mo2259u0());
            }
            aVar.mo2261s0();
            return null;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, StringBuffer stringBuffer) {
            StringBuffer stringBuffer2 = stringBuffer;
            cVar.mo2238r0(stringBuffer2 == null ? null : stringBuffer2.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$m */
    /* loaded from: classes.dex */
    public class C5127m extends AbstractC4102z<URL> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public URL mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            String u0 = aVar.mo2259u0();
            if ("null".equals(u0)) {
                return null;
            }
            return new URL(u0);
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, URL url) {
            URL url2 = url;
            cVar.mo2238r0(url2 == null ? null : url2.toExternalForm());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$n */
    /* loaded from: classes.dex */
    public class C5128n extends AbstractC4102z<URI> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public URI mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            try {
                String u0 = aVar.mo2259u0();
                if ("null".equals(u0)) {
                    return null;
                }
                return new URI(u0);
            } catch (URISyntaxException e) {
                throw new JsonIOException(e);
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, URI uri) {
            URI uri2 = uri;
            cVar.mo2238r0(uri2 == null ? null : uri2.toASCIIString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$o */
    /* loaded from: classes.dex */
    public class C5129o extends AbstractC4102z<InetAddress> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public InetAddress mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() != JsonToken.NULL) {
                return InetAddress.getByName(aVar.mo2259u0());
            }
            aVar.mo2261s0();
            return null;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, InetAddress inetAddress) {
            InetAddress inetAddress2 = inetAddress;
            cVar.mo2238r0(inetAddress2 == null ? null : inetAddress2.getHostAddress());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$p */
    /* loaded from: classes.dex */
    public class C5130p extends AbstractC4102z<UUID> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public UUID mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() != JsonToken.NULL) {
                return UUID.fromString(aVar.mo2259u0());
            }
            aVar.mo2261s0();
            return null;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, UUID uuid) {
            UUID uuid2 = uuid;
            cVar.mo2238r0(uuid2 == null ? null : uuid2.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$q */
    /* loaded from: classes.dex */
    public class C5131q extends AbstractC4102z<Currency> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Currency mo3803a(JsonReader aVar) {
            return Currency.getInstance(aVar.mo2259u0());
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Currency currency) {
            cVar.mo2238r0(currency.getCurrencyCode());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$r */
    /* loaded from: classes.dex */
    public class C5132r implements TypeAdapterFactory {

        /* compiled from: TypeAdapters.java */
        /* renamed from: tencent.ra.o$r$a */
        /* loaded from: classes.dex */
        public class C5133a extends AbstractC4102z<Timestamp> {

            /* renamed from: a */
            public final /* synthetic */ AbstractC4102z f19841a;

            public C5133a(C5132r rVar, AbstractC4102z zVar) {
                this.f19841a = zVar;
            }

            @Override // tencent.p468oa.AbstractC4102z
            /* renamed from: a */
            public Timestamp mo3803a(JsonReader aVar) {
                Date date = (Date) this.f19841a.mo3803a(aVar);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            @Override // tencent.p468oa.AbstractC4102z
            /* renamed from: b */
            public void mo3802b(JsonWriter cVar, Timestamp timestamp) {
                this.f19841a.mo3802b(cVar, timestamp);
            }
        }

        @Override // tencent.p468oa.TypeAdapterFactory
        /* renamed from: a */
        public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
            if (aVar.getRawType() != Timestamp.class) {
                return null;
            }
            Objects.requireNonNull(jVar);
            return new C5133a(this, jVar.m5367d(TypeToken.get(Date.class)));
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$s */
    /* loaded from: classes.dex */
    public class C5134s extends AbstractC4102z<Calendar> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Calendar mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            aVar.mo2265q();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (aVar.mo2257w0() != JsonToken.END_OBJECT) {
                String q0 = aVar.mo2264q0();
                int o0 = aVar.mo2267o0();
                if ("year".equals(q0)) {
                    i = o0;
                } else if ("month".equals(q0)) {
                    i2 = o0;
                } else if ("dayOfMonth".equals(q0)) {
                    i3 = o0;
                } else if ("hourOfDay".equals(q0)) {
                    i4 = o0;
                } else if ("minute".equals(q0)) {
                    i5 = o0;
                } else if ("second".equals(q0)) {
                    i6 = o0;
                }
            }
            aVar.mo2276T();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Calendar calendar) {
            Calendar calendar2 = calendar;
            if (calendar2 == null) {
                cVar.mo2247d0();
                return;
            }
            cVar.mo2237s();
            cVar.mo2250W("year");
            cVar.mo2242o0(calendar2.get(1));
            cVar.mo2250W("month");
            cVar.mo2242o0(calendar2.get(2));
            cVar.mo2250W("dayOfMonth");
            cVar.mo2242o0(calendar2.get(5));
            cVar.mo2250W("hourOfDay");
            cVar.mo2242o0(calendar2.get(11));
            cVar.mo2250W("minute");
            cVar.mo2242o0(calendar2.get(12));
            cVar.mo2250W("second");
            cVar.mo2242o0(calendar2.get(13));
            cVar.mo2251T();
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$t */
    /* loaded from: classes.dex */
    public class C5135t extends AbstractC4102z<Locale> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Locale mo3803a(JsonReader aVar) {
            String str = null;
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.mo2259u0(), "_");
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

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Locale locale) {
            Locale locale2 = locale;
            cVar.mo2238r0(locale2 == null ? null : locale2.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$u */
    /* loaded from: classes.dex */
    public class C5136u extends AbstractC4102z<JsonElement> {
        /* renamed from: c */
        public JsonElement mo3803a(JsonReader aVar) {
            int ordinal = aVar.mo2257w0().ordinal();
            if (ordinal == 0) {
                JsonArray lVar = new JsonArray();
                aVar.mo2273b();
                while (aVar.mo2272d0()) {
                    lVar.f16360a.add(mo3803a(aVar));
                }
                aVar.mo2277S();
                return lVar;
            } else if (ordinal == 2) {
                JsonObject rVar = new JsonObject();
                aVar.mo2265q();
                while (aVar.mo2272d0()) {
                    rVar.f16362a.put(aVar.mo2264q0(), mo3803a(aVar));
                }
                aVar.mo2276T();
                return rVar;
            } else if (ordinal == 5) {
                return new JsonPrimitive(aVar.mo2259u0());
            } else {
                if (ordinal == 6) {
                    return new JsonPrimitive(new LazilyParsedNumber(aVar.mo2259u0()));
                }
                if (ordinal == 7) {
                    return new JsonPrimitive(Boolean.valueOf(aVar.mo2269m0()));
                }
                if (ordinal == 8) {
                    aVar.mo2261s0();
                    return JsonNull.f16361a;
                }
                throw new IllegalArgumentException();
            }
        }

        /* renamed from: d */
        public void mo3802b(JsonWriter cVar, JsonElement oVar) {
            if (oVar == null || (oVar instanceof JsonNull)) {
                cVar.mo2247d0();
            } else if (oVar instanceof JsonPrimitive) {
                JsonPrimitive f = oVar.m5358f();
                Object obj = f.f16363a;
                if (obj instanceof Number) {
                    cVar.mo2239q0(f.m5355h());
                } else if (obj instanceof Boolean) {
                    cVar.mo2236s0(f.m5356g());
                } else {
                    cVar.mo2238r0(f.m5354i());
                }
            } else {
                boolean z = oVar instanceof JsonArray;
                if (z) {
                    cVar.mo2240q();
                    if (z) {
                        Iterator<JsonElement> it = ((JsonArray) oVar).iterator();
                        while (it.hasNext()) {
                            mo3802b(cVar, it.next());
                        }
                        cVar.mo2252S();
                        return;
                    }
                    throw new IllegalStateException("Not a JSON Array: " + oVar);
                }
                boolean z2 = oVar instanceof JsonObject;
                if (z2) {
                    cVar.mo2237s();
                    if (z2) {
                        LinkedTreeMap sVar = LinkedTreeMap.this;
                        LinkedTreeMap.C4586e eVar = sVar.header.f18090d;
                        int i = sVar.modCount;
                        while (true) {
                            LinkedTreeMap.C4586e eVar2 = sVar.header;
                            if (!(eVar != eVar2)) {
                                cVar.mo2251T();
                                return;
                            } else if (eVar == eVar2) {
                                throw new NoSuchElementException();
                            } else if (sVar.modCount == i) {
                                LinkedTreeMap.C4586e eVar3 = eVar.f18090d;
                                cVar.mo2250W((String) eVar.f18092f);
                                mo3802b(cVar, (JsonElement) eVar.f18093g);
                                eVar = eVar3;
                            } else {
                                throw new ConcurrentModificationException();
                            }
                        }
                    } else {
                        throw new IllegalStateException("Not a JSON Object: " + oVar);
                    }
                } else {
                    StringBuilder T = outline.m3646T("Couldn't write ");
                    T.append(oVar.getClass());
                    throw new IllegalArgumentException(T.toString());
                }
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$v */
    /* loaded from: classes.dex */
    public class C5137v extends AbstractC4102z<BitSet> {
        /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
            if (r7.mo2267o0() != 0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
            if (java.lang.Integer.parseInt(r1) != 0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
            r1 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
            r1 = false;
         */
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.util.BitSet mo3803a(tencent.p685va.JsonReader r7) {
            /*
                r6 = this;
                java.util.BitSet r0 = new java.util.BitSet
                r0.<init>()
                r7.mo2273b()
                tencent.va.b r1 = r7.mo2257w0()
                r2 = 0
                r3 = r2
            Le:
                tencent.va.b r4 = tencent.p685va.JsonToken.END_ARRAY
                if (r1 == r4) goto L67
                int r4 = r1.ordinal()
                r5 = 5
                if (r4 == r5) goto L42
                r5 = 6
                if (r4 == r5) goto L3b
                r5 = 7
                if (r4 != r5) goto L24
                boolean r1 = r7.mo2269m0()
                goto L4f
            L24:
                tencent.oa.w r7 = new tencent.oa.w
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Invalid bitset value type: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r7.<init>(r0)
                throw r7
            L3b:
                int r1 = r7.mo2267o0()
                if (r1 == 0) goto L4e
                goto L4c
            L42:
                java.lang.String r1 = r7.mo2259u0()
                int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L5b
                if (r1 == 0) goto L4e
            L4c:
                r1 = 1
                goto L4f
            L4e:
                r1 = r2
            L4f:
                if (r1 == 0) goto L54
                r0.set(r3)
            L54:
                int r3 = r3 + 1
                tencent.va.b r1 = r7.mo2257w0()
                goto Le
            L5b:
                tencent.oa.w r7 = new tencent.oa.w
                java.lang.String r0 = "Error: Expecting: bitset number value (1, 0), Found: "
                java.lang.String r0 = tencent.p583s1.outline.m3662D(r0, r1)
                r7.<init>(r0)
                throw r7
            L67:
                r7.mo2277S()
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p561ra.TypeAdapters.C5137v.mo3803a(tencent.va.a):java.lang.Object");
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, BitSet bitSet) {
            BitSet bitSet2 = bitSet;
            cVar.mo2240q();
            int length = bitSet2.length();
            for (int i = 0; i < length; i++) {
                cVar.mo2242o0(bitSet2.get(i) ? 1L : 0L);
            }
            cVar.mo2252S();
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$w */
    /* loaded from: classes.dex */
    public class C5138w implements TypeAdapterFactory {
        @Override // tencent.p468oa.TypeAdapterFactory
        /* renamed from: a */
        public <T> AbstractC4102z<T> mo3804a(C4098j jVar, TypeToken<T> aVar) {
            Class rawType = aVar.getRawType();
            if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                return null;
            }
            if (!rawType.isEnum()) {
                rawType = (Class<? super Object>) rawType.getSuperclass();
            }
            return new C5119e0(rawType);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$x */
    /* loaded from: classes.dex */
    public class C5139x extends AbstractC4102z<Boolean> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Boolean mo3803a(JsonReader aVar) {
            JsonToken w0 = aVar.mo2257w0();
            if (w0 == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            } else if (w0 == JsonToken.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(aVar.mo2259u0()));
            } else {
                return Boolean.valueOf(aVar.mo2269m0());
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Boolean bool) {
            cVar.mo2241p0(bool);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$y */
    /* loaded from: classes.dex */
    public class C5140y extends AbstractC4102z<Boolean> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Boolean mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() != JsonToken.NULL) {
                return Boolean.valueOf(aVar.mo2259u0());
            }
            aVar.mo2261s0();
            return null;
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Boolean bool) {
            Boolean bool2 = bool;
            cVar.mo2238r0(bool2 == null ? "null" : bool2.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: tencent.ra.o$z */
    /* loaded from: classes.dex */
    public class C5141z extends AbstractC4102z<Number> {
        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: a */
        public Number mo3803a(JsonReader aVar) {
            if (aVar.mo2257w0() == JsonToken.NULL) {
                aVar.mo2261s0();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.mo2267o0());
            } catch (NumberFormatException e) {
                throw new JsonSyntaxException(e);
            }
        }

        @Override // tencent.p468oa.AbstractC4102z
        /* renamed from: b */
        public void mo3802b(JsonWriter cVar, Number number) {
            cVar.mo2239q0(number);
        }
    }

    static {
        TypeAdapter yVar = new TypeAdapter(new C5125k());
        f19813a = yVar;
        f19814b = new C5142p(Class.class, yVar);
        TypeAdapter yVar2 = new TypeAdapter(new C5137v());
        f19815c = yVar2;
        f19816d = new C5142p(BitSet.class, yVar2);
        C5139x xVar = new C5139x();
        f19817e = xVar;
        f19819g = new C5143q(Boolean.TYPE, Boolean.class, xVar);
        C5141z zVar = new C5141z();
        f19820h = zVar;
        f19821i = new C5143q(Byte.TYPE, Byte.class, zVar);
        C5111a0 a0Var = new C5111a0();
        f19822j = a0Var;
        f19823k = new C5143q(Short.TYPE, Short.class, a0Var);
        C5113b0 b0Var = new C5113b0();
        f19824l = b0Var;
        f19825m = new C5143q(Integer.TYPE, Integer.class, b0Var);
        TypeAdapter yVar3 = new TypeAdapter(new C5115c0());
        f19826n = yVar3;
        f19827o = new C5142p(AtomicInteger.class, yVar3);
        TypeAdapter yVar4 = new TypeAdapter(new C5117d0());
        f19828p = yVar4;
        f19829q = new C5142p(AtomicBoolean.class, yVar4);
        TypeAdapter yVar5 = new TypeAdapter(new C5110a());
        f19830r = yVar5;
        f19831s = new C5142p(AtomicIntegerArray.class, yVar5);
        C5118e eVar = new C5118e();
        f19835w = eVar;
        f19836x = new C5142p(Number.class, eVar);
        C5120f fVar = new C5120f();
        f19837y = fVar;
        f19838z = new C5143q(Character.TYPE, Character.class, fVar);
        C5121g gVar = new C5121g();
        f19787A = gVar;
        f19790D = new C5142p(String.class, gVar);
        C5124j jVar = new C5124j();
        f19791E = jVar;
        f19792F = new C5142p(StringBuilder.class, jVar);
        C5126l lVar = new C5126l();
        f19793G = lVar;
        f19794H = new C5142p(StringBuffer.class, lVar);
        C5127m mVar = new C5127m();
        f19795I = mVar;
        f19796J = new C5142p(URL.class, mVar);
        C5128n nVar = new C5128n();
        f19797K = nVar;
        f19798L = new C5142p(URI.class, nVar);
        C5129o oVar = new C5129o();
        f19799M = oVar;
        f19800N = new C5145s(InetAddress.class, oVar);
        C5130p pVar = new C5130p();
        f19801O = pVar;
        f19802P = new C5142p(UUID.class, pVar);
        TypeAdapter yVar6 = new TypeAdapter(new C5131q());
        f19803Q = yVar6;
        f19804R = new C5142p(Currency.class, yVar6);
        C5134s sVar = new C5134s();
        f19806T = sVar;
        f19807U = new C5144r(Calendar.class, GregorianCalendar.class, sVar);
        C5135t tVar = new C5135t();
        f19808V = tVar;
        f19809W = new C5142p(Locale.class, tVar);
        C5136u uVar = new C5136u();
        f19810X = uVar;
        f19811Y = new C5145s(JsonElement.class, uVar);
    }
}
