package b.b.b.w.z;

import b.b.b.w.r;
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
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes.dex */
public final class n {
    public static final b.b.b.t<String> A;
    public static final b.b.b.u D;
    public static final b.b.b.t<StringBuilder> E;
    public static final b.b.b.u F;
    public static final b.b.b.t<StringBuffer> G;
    public static final b.b.b.u H;
    public static final b.b.b.t<URL> I;
    public static final b.b.b.u J;
    public static final b.b.b.t<URI> K;
    public static final b.b.b.u L;
    public static final b.b.b.t<InetAddress> M;
    public static final b.b.b.u N;
    public static final b.b.b.t<UUID> O;
    public static final b.b.b.u P;
    public static final b.b.b.t<Currency> Q;
    public static final b.b.b.u R;
    public static final b.b.b.t<Calendar> T;
    public static final b.b.b.u U;
    public static final b.b.b.t<Locale> V;
    public static final b.b.b.u W;
    public static final b.b.b.t<b.b.b.l> X;
    public static final b.b.b.u Y;

    /* renamed from: a  reason: collision with root package name */
    public static final b.b.b.t<Class> f2521a;

    /* renamed from: b  reason: collision with root package name */
    public static final b.b.b.u f2522b;

    /* renamed from: c  reason: collision with root package name */
    public static final b.b.b.t<BitSet> f2523c;

    /* renamed from: d  reason: collision with root package name */
    public static final b.b.b.u f2524d;

    /* renamed from: e  reason: collision with root package name */
    public static final b.b.b.t<Boolean> f2525e;

    /* renamed from: g  reason: collision with root package name */
    public static final b.b.b.u f2527g;
    public static final b.b.b.t<Number> h;
    public static final b.b.b.u i;
    public static final b.b.b.t<Number> j;
    public static final b.b.b.u k;
    public static final b.b.b.t<Number> l;
    public static final b.b.b.u m;
    public static final b.b.b.t<AtomicInteger> n;
    public static final b.b.b.u o;
    public static final b.b.b.t<AtomicBoolean> p;
    public static final b.b.b.u q;
    public static final b.b.b.t<AtomicIntegerArray> r;
    public static final b.b.b.u s;
    public static final b.b.b.t<Number> w;
    public static final b.b.b.u x;
    public static final b.b.b.t<Character> y;
    public static final b.b.b.u z;

    /* renamed from: f  reason: collision with root package name */
    public static final b.b.b.t<Boolean> f2526f = new y();
    public static final b.b.b.t<Number> t = new b();
    public static final b.b.b.t<Number> u = new c();
    public static final b.b.b.t<Number> v = new d();
    public static final b.b.b.t<BigDecimal> B = new h();
    public static final b.b.b.t<BigInteger> C = new i();
    public static final b.b.b.u S = new r();
    public static final b.b.b.u Z = new w();

    /* loaded from: classes.dex */
    public static class a extends b.b.b.t<AtomicIntegerArray> {
        @Override // b.b.b.t
        public AtomicIntegerArray a(b.b.b.y.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.y();
            while (aVar.H()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.L()));
                } catch (NumberFormatException e2) {
                    throw new b.b.b.r(e2);
                }
            }
            aVar.C();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, AtomicIntegerArray atomicIntegerArray) {
            AtomicIntegerArray atomicIntegerArray2 = atomicIntegerArray;
            cVar.z();
            int length = atomicIntegerArray2.length();
            for (int i = 0; i < length; i++) {
                cVar.L(atomicIntegerArray2.get(i));
            }
            cVar.C();
        }
    }

    /* loaded from: classes.dex */
    public static class a0 extends b.b.b.t<Number> {
        @Override // b.b.b.t
        public Number a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.L());
            } catch (NumberFormatException e2) {
                throw new b.b.b.r(e2);
            }
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Number number) {
            cVar.M(number);
        }
    }

    /* loaded from: classes.dex */
    public static class b extends b.b.b.t<Number> {
        @Override // b.b.b.t
        public Number a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            try {
                return Long.valueOf(aVar.M());
            } catch (NumberFormatException e2) {
                throw new b.b.b.r(e2);
            }
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Number number) {
            cVar.M(number);
        }
    }

    /* loaded from: classes.dex */
    public static class b0 extends b.b.b.t<Number> {
        @Override // b.b.b.t
        public Number a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            try {
                return Integer.valueOf(aVar.L());
            } catch (NumberFormatException e2) {
                throw new b.b.b.r(e2);
            }
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Number number) {
            cVar.M(number);
        }
    }

    /* loaded from: classes.dex */
    public static class c extends b.b.b.t<Number> {
        @Override // b.b.b.t
        public Number a(b.b.b.y.a aVar) {
            if (aVar.T() != b.b.b.y.b.NULL) {
                return Float.valueOf((float) aVar.K());
            }
            aVar.P();
            return null;
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Number number) {
            cVar.M(number);
        }
    }

    /* loaded from: classes.dex */
    public static class c0 extends b.b.b.t<AtomicInteger> {
        @Override // b.b.b.t
        public AtomicInteger a(b.b.b.y.a aVar) {
            try {
                return new AtomicInteger(aVar.L());
            } catch (NumberFormatException e2) {
                throw new b.b.b.r(e2);
            }
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, AtomicInteger atomicInteger) {
            cVar.L(atomicInteger.get());
        }
    }

    /* loaded from: classes.dex */
    public static class d extends b.b.b.t<Number> {
        @Override // b.b.b.t
        public Number a(b.b.b.y.a aVar) {
            if (aVar.T() != b.b.b.y.b.NULL) {
                return Double.valueOf(aVar.K());
            }
            aVar.P();
            return null;
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Number number) {
            cVar.M(number);
        }
    }

    /* loaded from: classes.dex */
    public static class d0 extends b.b.b.t<AtomicBoolean> {
        @Override // b.b.b.t
        public AtomicBoolean a(b.b.b.y.a aVar) {
            return new AtomicBoolean(aVar.J());
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, AtomicBoolean atomicBoolean) {
            cVar.O(atomicBoolean.get());
        }
    }

    /* loaded from: classes.dex */
    public static class e extends b.b.b.t<Number> {
        @Override // b.b.b.t
        public Number a(b.b.b.y.a aVar) {
            b.b.b.y.b T = aVar.T();
            int ordinal = T.ordinal();
            if (ordinal == 6) {
                return new b.b.b.w.q(aVar.R());
            }
            if (ordinal == 8) {
                aVar.P();
                return null;
            }
            throw new b.b.b.r("Expecting number, got: " + T);
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Number number) {
            cVar.M(number);
        }
    }

    /* loaded from: classes.dex */
    public static final class e0<T extends Enum<T>> extends b.b.b.t<T> {

        /* renamed from: a  reason: collision with root package name */
        public final Map<String, T> f2528a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        public final Map<T, String> f2529b = new HashMap();

        public e0(Class<T> cls) {
            T[] enumConstants;
            try {
                for (T t : cls.getEnumConstants()) {
                    String name = t.name();
                    b.b.b.v.b bVar = (b.b.b.v.b) cls.getField(name).getAnnotation(b.b.b.v.b.class);
                    if (bVar != null) {
                        name = bVar.value();
                        for (String str : bVar.alternate()) {
                            this.f2528a.put(str, t);
                        }
                    }
                    this.f2528a.put(name, t);
                    this.f2529b.put(t, name);
                }
            } catch (NoSuchFieldException e2) {
                StringBuilder i = b.a.a.a.a.i("Missing field in ");
                i.append(cls.getName());
                AssertionError assertionError = new AssertionError(i.toString());
                assertionError.initCause(e2);
                throw assertionError;
            }
        }

        @Override // b.b.b.t
        public Object a(b.b.b.y.a aVar) {
            if (aVar.T() != b.b.b.y.b.NULL) {
                return this.f2528a.get(aVar.R());
            }
            aVar.P();
            return null;
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Object obj) {
            Enum r3 = (Enum) obj;
            cVar.N(r3 == null ? null : this.f2529b.get(r3));
        }
    }

    /* loaded from: classes.dex */
    public static class f extends b.b.b.t<Character> {
        @Override // b.b.b.t
        public Character a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            String R = aVar.R();
            if (R.length() == 1) {
                return Character.valueOf(R.charAt(0));
            }
            throw new b.b.b.r(b.a.a.a.a.e("Expecting character, got: ", R));
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Character ch) {
            Character ch2 = ch;
            cVar.N(ch2 == null ? null : String.valueOf(ch2));
        }
    }

    /* loaded from: classes.dex */
    public static class g extends b.b.b.t<String> {
        @Override // b.b.b.t
        public String a(b.b.b.y.a aVar) {
            b.b.b.y.b T = aVar.T();
            if (T != b.b.b.y.b.NULL) {
                return T == b.b.b.y.b.BOOLEAN ? Boolean.toString(aVar.J()) : aVar.R();
            }
            aVar.P();
            return null;
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, String str) {
            cVar.N(str);
        }
    }

    /* loaded from: classes.dex */
    public static class h extends b.b.b.t<BigDecimal> {
        @Override // b.b.b.t
        public BigDecimal a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            try {
                return new BigDecimal(aVar.R());
            } catch (NumberFormatException e2) {
                throw new b.b.b.r(e2);
            }
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, BigDecimal bigDecimal) {
            cVar.M(bigDecimal);
        }
    }

    /* loaded from: classes.dex */
    public static class i extends b.b.b.t<BigInteger> {
        @Override // b.b.b.t
        public BigInteger a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            try {
                return new BigInteger(aVar.R());
            } catch (NumberFormatException e2) {
                throw new b.b.b.r(e2);
            }
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, BigInteger bigInteger) {
            cVar.M(bigInteger);
        }
    }

    /* loaded from: classes.dex */
    public static class j extends b.b.b.t<StringBuilder> {
        @Override // b.b.b.t
        public StringBuilder a(b.b.b.y.a aVar) {
            if (aVar.T() != b.b.b.y.b.NULL) {
                return new StringBuilder(aVar.R());
            }
            aVar.P();
            return null;
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, StringBuilder sb) {
            StringBuilder sb2 = sb;
            cVar.N(sb2 == null ? null : sb2.toString());
        }
    }

    /* loaded from: classes.dex */
    public static class k extends b.b.b.t<Class> {
        @Override // b.b.b.t
        public Class a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Class cls) {
            Class cls2 = cls;
            if (cls2 == null) {
                cVar.G();
                return;
            }
            StringBuilder i = b.a.a.a.a.i("Attempted to serialize java.lang.Class: ");
            i.append(cls2.getName());
            i.append(". Forgot to register a type adapter?");
            throw new UnsupportedOperationException(i.toString());
        }
    }

    /* loaded from: classes.dex */
    public static class l extends b.b.b.t<StringBuffer> {
        @Override // b.b.b.t
        public StringBuffer a(b.b.b.y.a aVar) {
            if (aVar.T() != b.b.b.y.b.NULL) {
                return new StringBuffer(aVar.R());
            }
            aVar.P();
            return null;
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, StringBuffer stringBuffer) {
            StringBuffer stringBuffer2 = stringBuffer;
            cVar.N(stringBuffer2 == null ? null : stringBuffer2.toString());
        }
    }

    /* loaded from: classes.dex */
    public static class m extends b.b.b.t<URL> {
        @Override // b.b.b.t
        public URL a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            String R = aVar.R();
            if ("null".equals(R)) {
                return null;
            }
            return new URL(R);
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, URL url) {
            URL url2 = url;
            cVar.N(url2 == null ? null : url2.toExternalForm());
        }
    }

    /* renamed from: b.b.b.w.z.n$n  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0052n extends b.b.b.t<URI> {
        @Override // b.b.b.t
        public URI a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            try {
                String R = aVar.R();
                if ("null".equals(R)) {
                    return null;
                }
                return new URI(R);
            } catch (URISyntaxException e2) {
                throw new b.b.b.m(e2);
            }
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, URI uri) {
            URI uri2 = uri;
            cVar.N(uri2 == null ? null : uri2.toASCIIString());
        }
    }

    /* loaded from: classes.dex */
    public static class o extends b.b.b.t<InetAddress> {
        @Override // b.b.b.t
        public InetAddress a(b.b.b.y.a aVar) {
            if (aVar.T() != b.b.b.y.b.NULL) {
                return InetAddress.getByName(aVar.R());
            }
            aVar.P();
            return null;
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, InetAddress inetAddress) {
            InetAddress inetAddress2 = inetAddress;
            cVar.N(inetAddress2 == null ? null : inetAddress2.getHostAddress());
        }
    }

    /* loaded from: classes.dex */
    public static class p extends b.b.b.t<UUID> {
        @Override // b.b.b.t
        public UUID a(b.b.b.y.a aVar) {
            if (aVar.T() != b.b.b.y.b.NULL) {
                return UUID.fromString(aVar.R());
            }
            aVar.P();
            return null;
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, UUID uuid) {
            UUID uuid2 = uuid;
            cVar.N(uuid2 == null ? null : uuid2.toString());
        }
    }

    /* loaded from: classes.dex */
    public static class q extends b.b.b.t<Currency> {
        @Override // b.b.b.t
        public Currency a(b.b.b.y.a aVar) {
            return Currency.getInstance(aVar.R());
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Currency currency) {
            cVar.N(currency.getCurrencyCode());
        }
    }

    /* loaded from: classes.dex */
    public static class r implements b.b.b.u {

        /* loaded from: classes.dex */
        public class a extends b.b.b.t<Timestamp> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ b.b.b.t f2530a;

            public a(r rVar, b.b.b.t tVar) {
                this.f2530a = tVar;
            }

            @Override // b.b.b.t
            public Timestamp a(b.b.b.y.a aVar) {
                Date date = (Date) this.f2530a.a(aVar);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            @Override // b.b.b.t
            public void b(b.b.b.y.c cVar, Timestamp timestamp) {
                this.f2530a.b(cVar, timestamp);
            }
        }

        @Override // b.b.b.u
        public <T> b.b.b.t<T> a(b.b.b.i iVar, b.b.b.x.a<T> aVar) {
            if (aVar.f2544a != Timestamp.class) {
                return null;
            }
            iVar.getClass();
            return new a(this, iVar.c(new b.b.b.x.a<>(Date.class)));
        }
    }

    /* loaded from: classes.dex */
    public static class s extends b.b.b.t<Calendar> {
        @Override // b.b.b.t
        public Calendar a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            aVar.z();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (aVar.T() != b.b.b.y.b.END_OBJECT) {
                String N = aVar.N();
                int L = aVar.L();
                if ("year".equals(N)) {
                    i = L;
                } else if ("month".equals(N)) {
                    i2 = L;
                } else if ("dayOfMonth".equals(N)) {
                    i3 = L;
                } else if ("hourOfDay".equals(N)) {
                    i4 = L;
                } else if ("minute".equals(N)) {
                    i5 = L;
                } else if ("second".equals(N)) {
                    i6 = L;
                }
            }
            aVar.D();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Calendar calendar) {
            Calendar calendar2 = calendar;
            if (calendar2 == null) {
                cVar.G();
                return;
            }
            cVar.A();
            cVar.E("year");
            cVar.L(calendar2.get(1));
            cVar.E("month");
            cVar.L(calendar2.get(2));
            cVar.E("dayOfMonth");
            cVar.L(calendar2.get(5));
            cVar.E("hourOfDay");
            cVar.L(calendar2.get(11));
            cVar.E("minute");
            cVar.L(calendar2.get(12));
            cVar.E("second");
            cVar.L(calendar2.get(13));
            cVar.D();
        }
    }

    /* loaded from: classes.dex */
    public static class t extends b.b.b.t<Locale> {
        @Override // b.b.b.t
        public Locale a(b.b.b.y.a aVar) {
            String str = null;
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.R(), "_");
            String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (stringTokenizer.hasMoreElements()) {
                str = stringTokenizer.nextToken();
            }
            if (nextToken2 == null && str == null) {
                return new Locale(nextToken);
            }
            return str == null ? new Locale(nextToken, nextToken2) : new Locale(nextToken, nextToken2, str);
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Locale locale) {
            Locale locale2 = locale;
            cVar.N(locale2 == null ? null : locale2.toString());
        }
    }

    /* loaded from: classes.dex */
    public static class u extends b.b.b.t<b.b.b.l> {
        /* renamed from: c */
        public b.b.b.l a(b.b.b.y.a aVar) {
            b.b.b.n nVar = b.b.b.n.f2427a;
            int ordinal = aVar.T().ordinal();
            if (ordinal == 0) {
                b.b.b.k kVar = new b.b.b.k();
                aVar.y();
                while (aVar.H()) {
                    kVar.f2426b.add(a(aVar));
                }
                aVar.C();
                return kVar;
            } else if (ordinal == 2) {
                b.b.b.o oVar = new b.b.b.o();
                aVar.z();
                while (aVar.H()) {
                    oVar.a(aVar.N(), a(aVar));
                }
                aVar.D();
                return oVar;
            } else if (ordinal == 5) {
                return new b.b.b.q(aVar.R());
            } else {
                if (ordinal == 6) {
                    return new b.b.b.q(new b.b.b.w.q(aVar.R()));
                }
                if (ordinal == 7) {
                    return new b.b.b.q(Boolean.valueOf(aVar.J()));
                }
                if (ordinal == 8) {
                    aVar.P();
                    return nVar;
                }
                throw new IllegalArgumentException();
            }
        }

        /* renamed from: d */
        public void b(b.b.b.y.c cVar, b.b.b.l lVar) {
            if (lVar == null || (lVar instanceof b.b.b.n)) {
                cVar.G();
                return;
            }
            boolean z = lVar instanceof b.b.b.q;
            if (!z) {
                boolean z2 = lVar instanceof b.b.b.k;
                if (z2) {
                    cVar.z();
                    if (z2) {
                        Iterator<b.b.b.l> it = ((b.b.b.k) lVar).iterator();
                        while (it.hasNext()) {
                            b(cVar, it.next());
                        }
                        cVar.C();
                        return;
                    }
                    throw new IllegalStateException("This is not a JSON Array.");
                }
                boolean z3 = lVar instanceof b.b.b.o;
                if (z3) {
                    cVar.A();
                    if (z3) {
                        b.b.b.w.r rVar = b.b.b.w.r.this;
                        r.e eVar = rVar.f2464f.f2475e;
                        int i = rVar.f2463e;
                        while (true) {
                            r.e eVar2 = rVar.f2464f;
                            if (!(eVar != eVar2)) {
                                cVar.D();
                                return;
                            } else if (eVar == eVar2) {
                                throw new NoSuchElementException();
                            } else if (rVar.f2463e == i) {
                                eVar = eVar.f2475e;
                                cVar.E((String) eVar.f2477g);
                                b(cVar, (b.b.b.l) eVar.h);
                            } else {
                                throw new ConcurrentModificationException();
                            }
                        }
                    } else {
                        throw new IllegalStateException("Not a JSON Object: " + lVar);
                    }
                } else {
                    StringBuilder i2 = b.a.a.a.a.i("Couldn't write ");
                    i2.append(lVar.getClass());
                    throw new IllegalArgumentException(i2.toString());
                }
            } else if (z) {
                b.b.b.q qVar = (b.b.b.q) lVar;
                Object obj = qVar.f2430a;
                if (obj instanceof Number) {
                    cVar.M(qVar.b());
                } else if (obj instanceof Boolean) {
                    cVar.O(qVar.a());
                } else {
                    cVar.N(qVar.c());
                }
            } else {
                throw new IllegalStateException("This is not a JSON Primitive.");
            }
        }
    }

    /* loaded from: classes.dex */
    public static class v extends b.b.b.t<BitSet> {
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
            if (r6.L() != 0) goto L_0x0058;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
            if (java.lang.Integer.parseInt(r1) != 0) goto L_0x0058;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
            r1 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
            r1 = false;
         */
        @Override // b.b.b.t
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.util.BitSet a(b.b.b.y.a r6) {
            /*
                r5 = this;
                b.b.b.y.b r0 = r6.T()
                b.b.b.y.b r1 = b.b.b.y.b.NULL
                if (r0 != r1) goto L_0x000d
                r6.P()
                r6 = 0
                goto L_0x0077
            L_0x000d:
                java.util.BitSet r0 = new java.util.BitSet
                r0.<init>()
                r6.y()
                b.b.b.y.b r1 = r6.T()
                r2 = 0
            L_0x001a:
                b.b.b.y.b r3 = b.b.b.y.b.END_ARRAY
                if (r1 == r3) goto L_0x0073
                int r3 = r1.ordinal()
                r4 = 5
                if (r3 == r4) goto L_0x004e
                r4 = 6
                if (r3 == r4) goto L_0x0047
                r4 = 7
                if (r3 != r4) goto L_0x0030
                boolean r1 = r6.J()
                goto L_0x005b
            L_0x0030:
                b.b.b.r r6 = new b.b.b.r
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = "Invalid bitset value type: "
                r0.append(r2)
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                r6.<init>(r0)
                throw r6
            L_0x0047:
                int r1 = r6.L()
                if (r1 == 0) goto L_0x005a
                goto L_0x0058
            L_0x004e:
                java.lang.String r1 = r6.R()
                int r1 = java.lang.Integer.parseInt(r1)     // Catch: NumberFormatException -> 0x0067
                if (r1 == 0) goto L_0x005a
            L_0x0058:
                r1 = 1
                goto L_0x005b
            L_0x005a:
                r1 = 0
            L_0x005b:
                if (r1 == 0) goto L_0x0060
                r0.set(r2)
            L_0x0060:
                int r2 = r2 + 1
                b.b.b.y.b r1 = r6.T()
                goto L_0x001a
            L_0x0067:
                b.b.b.r r6 = new b.b.b.r
                java.lang.String r0 = "Error: Expecting: bitset number value (1, 0), Found: "
                java.lang.String r0 = b.a.a.a.a.e(r0, r1)
                r6.<init>(r0)
                throw r6
            L_0x0073:
                r6.C()
                r6 = r0
            L_0x0077:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: b.b.b.w.z.n.v.a(b.b.b.y.a):java.lang.Object");
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, BitSet bitSet) {
            BitSet bitSet2 = bitSet;
            if (bitSet2 == null) {
                cVar.G();
                return;
            }
            cVar.z();
            for (int i = 0; i < bitSet2.length(); i++) {
                cVar.L(bitSet2.get(i) ? 1L : 0L);
            }
            cVar.C();
        }
    }

    /* loaded from: classes.dex */
    public static class w implements b.b.b.u {
        @Override // b.b.b.u
        public <T> b.b.b.t<T> a(b.b.b.i iVar, b.b.b.x.a<T> aVar) {
            Class<? super T> cls = aVar.f2544a;
            if (!Enum.class.isAssignableFrom(cls) || cls == Enum.class) {
                return null;
            }
            if (!cls.isEnum()) {
                cls = cls.getSuperclass();
            }
            return new e0(cls);
        }
    }

    /* loaded from: classes.dex */
    public static class x extends b.b.b.t<Boolean> {
        @Override // b.b.b.t
        public Boolean a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            return Boolean.valueOf(aVar.T() == b.b.b.y.b.STRING ? Boolean.parseBoolean(aVar.R()) : aVar.J());
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Boolean bool) {
            Boolean bool2 = bool;
            if (bool2 == null) {
                cVar.G();
            } else {
                cVar.O(bool2.booleanValue());
            }
        }
    }

    /* loaded from: classes.dex */
    public static class y extends b.b.b.t<Boolean> {
        @Override // b.b.b.t
        public Boolean a(b.b.b.y.a aVar) {
            if (aVar.T() != b.b.b.y.b.NULL) {
                return Boolean.valueOf(aVar.R());
            }
            aVar.P();
            return null;
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Boolean bool) {
            Boolean bool2 = bool;
            cVar.N(bool2 == null ? "null" : bool2.toString());
        }
    }

    /* loaded from: classes.dex */
    public static class z extends b.b.b.t<Number> {
        @Override // b.b.b.t
        public Number a(b.b.b.y.a aVar) {
            if (aVar.T() == b.b.b.y.b.NULL) {
                aVar.P();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.L());
            } catch (NumberFormatException e2) {
                throw new b.b.b.r(e2);
            }
        }

        @Override // b.b.b.t
        public void b(b.b.b.y.c cVar, Number number) {
            cVar.M(number);
        }
    }

    static {
        k kVar = new k();
        f2521a = kVar;
        f2522b = new b.b.b.w.z.o(Class.class, kVar);
        v vVar = new v();
        f2523c = vVar;
        f2524d = new b.b.b.w.z.o(BitSet.class, vVar);
        x xVar = new x();
        f2525e = xVar;
        f2527g = new b.b.b.w.z.p(Boolean.TYPE, Boolean.class, xVar);
        z zVar = new z();
        h = zVar;
        i = new b.b.b.w.z.p(Byte.TYPE, Byte.class, zVar);
        a0 a0Var = new a0();
        j = a0Var;
        k = new b.b.b.w.z.p(Short.TYPE, Short.class, a0Var);
        b0 b0Var = new b0();
        l = b0Var;
        m = new b.b.b.w.z.p(Integer.TYPE, Integer.class, b0Var);
        b.b.b.s sVar = new b.b.b.s(new c0());
        n = sVar;
        o = new b.b.b.w.z.o(AtomicInteger.class, sVar);
        b.b.b.s sVar2 = new b.b.b.s(new d0());
        p = sVar2;
        q = new b.b.b.w.z.o(AtomicBoolean.class, sVar2);
        b.b.b.s sVar3 = new b.b.b.s(new a());
        r = sVar3;
        s = new b.b.b.w.z.o(AtomicIntegerArray.class, sVar3);
        e eVar = new e();
        w = eVar;
        x = new b.b.b.w.z.o(Number.class, eVar);
        f fVar = new f();
        y = fVar;
        z = new b.b.b.w.z.p(Character.TYPE, Character.class, fVar);
        g gVar = new g();
        A = gVar;
        D = new b.b.b.w.z.o(String.class, gVar);
        j jVar = new j();
        E = jVar;
        F = new b.b.b.w.z.o(StringBuilder.class, jVar);
        l lVar = new l();
        G = lVar;
        H = new b.b.b.w.z.o(StringBuffer.class, lVar);
        m mVar = new m();
        I = mVar;
        J = new b.b.b.w.z.o(URL.class, mVar);
        C0052n nVar = new C0052n();
        K = nVar;
        L = new b.b.b.w.z.o(URI.class, nVar);
        o oVar = new o();
        M = oVar;
        N = new b.b.b.w.z.r(InetAddress.class, oVar);
        p pVar = new p();
        O = pVar;
        P = new b.b.b.w.z.o(UUID.class, pVar);
        b.b.b.s sVar4 = new b.b.b.s(new q());
        Q = sVar4;
        R = new b.b.b.w.z.o(Currency.class, sVar4);
        s sVar5 = new s();
        T = sVar5;
        U = new b.b.b.w.z.q(Calendar.class, GregorianCalendar.class, sVar5);
        t tVar = new t();
        V = tVar;
        W = new b.b.b.w.z.o(Locale.class, tVar);
        u uVar = new u();
        X = uVar;
        Y = new b.b.b.w.z.r(b.b.b.l.class, uVar);
    }
}
