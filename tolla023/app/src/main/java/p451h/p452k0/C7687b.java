package p451h.p452k0;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p426f.C7430b;
import p426f.C7487r;
import p426f.p429c0.C7448d;
import p426f.p429c0.C7451f;
import p426f.p429c0.C7465q;
import p426f.p430s.AbstractC7526y;
import p426f.p430s.C7498c0;
import p426f.p430s.C7507h;
import p426f.p430s.C7512l;
import p426f.p430s.C7513m;
import p426f.p430s.C7520t;
import p426f.p439w.C7559b;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7613u;
import p426f.p446z.C7626c;
import p426f.p446z.C7630f;
import p451h.AbstractC7656d0;
import p451h.AbstractC7661e;
import p451h.AbstractC7666f0;
import p451h.AbstractC7902s;
import p451h.C7635a0;
import p451h.C7663e0;
import p451h.C7914v;
import p451h.C7917w;
import p451h.p452k0.p459i.C7771c;
import p451h.p452k0.p460j.AbstractC7817a;
import p466i.AbstractC7932a0;
import p466i.AbstractC7936c0;
import p466i.AbstractC7953g;
import p466i.AbstractC7954h;
import p466i.C7942d0;
import p466i.C7949f;
import p466i.C7955i;
import p466i.C7967t;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.k0.b */
/* loaded from: classes2.dex */
public final class C7687b {

    /* renamed from: a */
    public static final byte[] f30313a;

    /* renamed from: c */
    public static final AbstractC7666f0 f30315c;

    /* renamed from: d */
    public static final AbstractC7656d0 f30316d;

    /* renamed from: e */
    private static final C7967t f30317e;

    /* renamed from: f */
    public static final TimeZone f30318f;

    /* renamed from: i */
    public static final String f30321i;

    /* renamed from: b */
    public static final C7914v f30314b = C7914v.f31036a.m827g(new String[0]);

    /* renamed from: g */
    private static final C7451f f30319g = new C7451f("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* renamed from: h */
    public static final boolean f30320h = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.k0.b$a */
    /* loaded from: classes2.dex */
    public static final class C7688a implements AbstractC7902s.AbstractC7905c {

        /* renamed from: a */
        final /* synthetic */ AbstractC7902s f30322a;

        C7688a(AbstractC7902s abstractC7902s) {
            this.f30322a = abstractC7902s;
        }

        @Override // p451h.AbstractC7902s.AbstractC7905c
        public final AbstractC7902s create(AbstractC7661e abstractC7661e) {
            C7603l.m1980e(abstractC7661e, "it");
            return this.f30322a;
        }
    }

    /* renamed from: h.k0.b$b */
    /* loaded from: classes2.dex */
    public static final class ThreadFactoryC7689b implements ThreadFactory {

        /* renamed from: a */
        final /* synthetic */ String f30323a;

        /* renamed from: b */
        final /* synthetic */ boolean f30324b;

        ThreadFactoryC7689b(String str, boolean z) {
            this.f30323a = str;
            this.f30324b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f30323a);
            thread.setDaemon(this.f30324b);
            return thread;
        }
    }

    static {
        String m2228e0;
        String m2227f0;
        byte[] bArr = new byte[0];
        f30313a = bArr;
        f30315c = AbstractC7666f0.C7668b.m1684i(AbstractC7666f0.Companion, bArr, null, 1, null);
        f30316d = AbstractC7656d0.C7657a.m1734k(AbstractC7656d0.f30130a, bArr, null, 0, 0, 7, null);
        C7967t.C7968a c7968a = C7967t.f31144b;
        C7955i.C7956a c7956a = C7955i.f31122b;
        f30317e = c7968a.m571d(c7956a.m631b("efbbbf"), c7956a.m631b("feff"), c7956a.m631b("fffe"), c7956a.m631b("0000ffff"), c7956a.m631b("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        C7603l.m1982c(timeZone);
        f30318f = timeZone;
        String name = C7635a0.class.getName();
        C7603l.m1981d(name, "OkHttpClient::class.java.name");
        m2228e0 = C7465q.m2228e0(name, "okhttp3.");
        m2227f0 = C7465q.m2227f0(m2228e0, "Client");
        f30321i = m2227f0;
    }

    /* renamed from: A */
    public static final int m1641A(String str, int i) {
        C7603l.m1980e(str, "$this$indexOfNonWhitespace");
        int length = str.length();
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\t') {
                return i;
            }
            i++;
        }
        return str.length();
    }

    /* renamed from: B */
    public static final String[] m1640B(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        C7603l.m1980e(strArr, "$this$intersect");
        C7603l.m1980e(strArr2, "other");
        C7603l.m1980e(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                } else {
                    i++;
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        return (String[]) array;
    }

    /* renamed from: C */
    public static final boolean m1639C(AbstractC7817a abstractC7817a, File file) {
        C7603l.m1980e(abstractC7817a, "$this$isCivilized");
        C7603l.m1980e(file, "file");
        AbstractC7932a0 mo1059b = abstractC7817a.mo1059b(file);
        th = null;
        try {
            try {
                abstractC7817a.mo1055f(file);
                return true;
            } catch (IOException unused) {
                C7487r c7487r = C7487r.f29901a;
                C7559b.m2004a(mo1059b, th);
                abstractC7817a.mo1055f(file);
                return false;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                C7559b.m2004a(mo1059b, th);
            }
        }
    }

    /* renamed from: D */
    public static final boolean m1638D(Socket socket, AbstractC7954h abstractC7954h) {
        C7603l.m1980e(socket, "$this$isHealthy");
        C7603l.m1980e(abstractC7954h, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                boolean z = !abstractC7954h.mo550i();
                socket.setSoTimeout(soTimeout);
                return z;
            } catch (Throwable th) {
                socket.setSoTimeout(soTimeout);
                throw th;
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* renamed from: E */
    public static final int m1637E(char c) {
        if ('0' <= c && '9' >= c) {
            return c - '0';
        }
        char c2 = 'a';
        if ('a' > c || 'f' < c) {
            c2 = 'A';
            if ('A' > c || 'F' < c) {
                return -1;
            }
        }
        return (c - c2) + 10;
    }

    /* renamed from: F */
    public static final Charset m1636F(AbstractC7954h abstractC7954h, Charset charset) {
        Charset charset2;
        String str;
        C7603l.m1980e(abstractC7954h, "$this$readBomAsCharset");
        C7603l.m1980e(charset, "default");
        int mo559C = abstractC7954h.mo559C(f30317e);
        if (mo559C != -1) {
            if (mo559C == 0) {
                charset2 = StandardCharsets.UTF_8;
                str = "UTF_8";
            } else if (mo559C == 1) {
                charset2 = StandardCharsets.UTF_16BE;
                str = "UTF_16BE";
            } else if (mo559C != 2) {
                if (mo559C == 3) {
                    return C7448d.f29870i.m2327a();
                }
                if (mo559C != 4) {
                    throw new AssertionError();
                }
                return C7448d.f29870i.m2326b();
            } else {
                charset2 = StandardCharsets.UTF_16LE;
                str = "UTF_16LE";
            }
            C7603l.m1981d(charset2, str);
            return charset2;
        }
        return charset;
    }

    /* renamed from: G */
    public static final int m1635G(AbstractC7954h abstractC7954h) {
        C7603l.m1980e(abstractC7954h, "$this$readMedium");
        return m1616b(abstractC7954h.readByte(), 255) | (m1616b(abstractC7954h.readByte(), 255) << 16) | (m1616b(abstractC7954h.readByte(), 255) << 8);
    }

    /* renamed from: H */
    public static final int m1634H(C7949f c7949f, byte b) {
        C7603l.m1980e(c7949f, "$this$skipAll");
        int i = 0;
        while (!c7949f.mo550i() && c7949f.m684I(0L) == b) {
            i++;
            c7949f.readByte();
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
        if (r5 == Long.MAX_VALUE) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
        r11.mo552f().mo623a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007d, code lost:
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
        r11.mo552f().mo620d(r0 + r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
        if (r5 != Long.MAX_VALUE) goto L16;
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m1633I(AbstractC7936c0 abstractC7936c0, int i, TimeUnit timeUnit) {
        boolean z;
        C7603l.m1980e(abstractC7936c0, "$this$skipAll");
        C7603l.m1980e(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        long mo621c = abstractC7936c0.mo552f().mo619e() ? abstractC7936c0.mo552f().mo621c() - nanoTime : Long.MAX_VALUE;
        abstractC7936c0.mo552f().mo620d(Math.min(mo621c, timeUnit.toNanos(i)) + nanoTime);
        try {
            C7949f c7949f = new C7949f();
            while (abstractC7936c0.mo352c(c7949f, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) != -1) {
                c7949f.m670b();
            }
            z = true;
        } catch (InterruptedIOException unused) {
            z = false;
        } catch (Throwable th) {
            int i2 = (mo621c > Long.MAX_VALUE ? 1 : (mo621c == Long.MAX_VALUE ? 0 : -1));
            C7942d0 mo552f = abstractC7936c0.mo552f();
            if (i2 == 0) {
                mo552f.mo623a();
            } else {
                mo552f.mo620d(nanoTime + mo621c);
            }
            throw th;
        }
    }

    /* renamed from: J */
    public static final ThreadFactory m1632J(String str, boolean z) {
        C7603l.m1980e(str, "name");
        return new ThreadFactoryC7689b(str, z);
    }

    /* renamed from: K */
    public static final List<C7771c> m1631K(C7914v c7914v) {
        C7626c m1913h;
        int m2090q;
        C7603l.m1980e(c7914v, "$this$toHeaderList");
        m1913h = C7630f.m1913h(0, c7914v.size());
        m2090q = C7513m.m2090q(m1913h, 10);
        ArrayList arrayList = new ArrayList(m2090q);
        Iterator<Integer> it = m1913h.iterator();
        while (it.hasNext()) {
            int mo1932b = ((AbstractC7526y) it).mo1932b();
            arrayList.add(new C7771c(c7914v.m848c(mo1932b), c7914v.m845f(mo1932b)));
        }
        return arrayList;
    }

    /* renamed from: L */
    public static final C7914v m1630L(List<C7771c> list) {
        C7603l.m1980e(list, "$this$toHeaders");
        C7914v.C7915a c7915a = new C7914v.C7915a();
        for (C7771c c7771c : list) {
            c7915a.m840d(c7771c.m1285a().m633v(), c7771c.m1284b().m633v());
        }
        return c7915a.m838f();
    }

    /* renamed from: M */
    public static final String m1629M(int i) {
        String hexString = Integer.toHexString(i);
        C7603l.m1981d(hexString, "Integer.toHexString(this)");
        return hexString;
    }

    /* renamed from: N */
    public static final String m1628N(long j) {
        String hexString = Long.toHexString(j);
        C7603l.m1981d(hexString, "java.lang.Long.toHexString(this)");
        return hexString;
    }

    /* renamed from: O */
    public static final String m1627O(C7917w c7917w, boolean z) {
        boolean m2253F;
        String m818i;
        C7603l.m1980e(c7917w, "$this$toHostHeader");
        m2253F = C7465q.m2253F(c7917w.m818i(), ":", false, 2, null);
        if (m2253F) {
            m818i = '[' + c7917w.m818i() + ']';
        } else {
            m818i = c7917w.m818i();
        }
        if (z || c7917w.m813n() != C7917w.f31040b.m772c(c7917w.m809r())) {
            return m818i + ':' + c7917w.m813n();
        }
        return m818i;
    }

    /* renamed from: P */
    public static /* synthetic */ String m1626P(C7917w c7917w, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return m1627O(c7917w, z);
    }

    /* renamed from: Q */
    public static final <T> List<T> m1625Q(List<? extends T> list) {
        List m2071O;
        C7603l.m1980e(list, "$this$toImmutableList");
        m2071O = C7520t.m2071O(list);
        List<T> unmodifiableList = Collections.unmodifiableList(m2071O);
        C7603l.m1981d(unmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    /* renamed from: R */
    public static final <K, V> Map<K, V> m1624R(Map<K, ? extends V> map) {
        Map<K, V> m2180d;
        C7603l.m1980e(map, "$this$toImmutableMap");
        if (map.isEmpty()) {
            m2180d = C7498c0.m2180d();
            return m2180d;
        }
        Map<K, V> unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        C7603l.m1981d(unmodifiableMap, "Collections.unmodifiableMap(LinkedHashMap(this))");
        return unmodifiableMap;
    }

    /* renamed from: S */
    public static final long m1623S(String str, long j) {
        C7603l.m1980e(str, "$this$toLongOrDefault");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    /* renamed from: T */
    public static final int m1622T(String str, int i) {
        if (str != null) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO)) {
                    return SubsamplingScaleImageView.TILE_SIZE_AUTO;
                }
                if (parseLong >= 0) {
                    return (int) parseLong;
                }
                return 0;
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    /* renamed from: U */
    public static final String m1621U(String str, int i, int i2) {
        C7603l.m1980e(str, "$this$trimSubstring");
        int m1595w = m1595w(str, i, i2);
        String substring = str.substring(m1595w, m1593y(str, m1595w, i2));
        C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: V */
    public static /* synthetic */ String m1620V(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m1621U(str, i, i2);
    }

    /* renamed from: W */
    public static final Throwable m1619W(Exception exc, List<? extends Exception> list) {
        C7603l.m1980e(exc, "$this$withSuppressed");
        C7603l.m1980e(list, "suppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        for (Exception exc2 : list) {
            C7430b.m2353a(exc, exc2);
        }
        return exc;
    }

    /* renamed from: X */
    public static final void m1618X(AbstractC7953g abstractC7953g, int i) {
        C7603l.m1980e(abstractC7953g, "$this$writeMedium");
        abstractC7953g.writeByte((i >>> 16) & 255);
        abstractC7953g.writeByte((i >>> 8) & 255);
        abstractC7953g.writeByte(i & 255);
    }

    /* renamed from: a */
    public static final <E> void m1617a(List<E> list, E e) {
        C7603l.m1980e(list, "$this$addIfAbsent");
        if (!list.contains(e)) {
            list.add(e);
        }
    }

    /* renamed from: b */
    public static final int m1616b(byte b, int i) {
        return b & i;
    }

    /* renamed from: c */
    public static final int m1615c(short s, int i) {
        return s & i;
    }

    /* renamed from: d */
    public static final long m1614d(int i, long j) {
        return i & j;
    }

    /* renamed from: e */
    public static final AbstractC7902s.AbstractC7905c m1613e(AbstractC7902s abstractC7902s) {
        C7603l.m1980e(abstractC7902s, "$this$asFactory");
        return new C7688a(abstractC7902s);
    }

    /* renamed from: f */
    public static final boolean m1612f(String str) {
        C7603l.m1980e(str, "$this$canParseAsIpAddress");
        return f30319g.m2319a(str);
    }

    /* renamed from: g */
    public static final boolean m1611g(C7917w c7917w, C7917w c7917w2) {
        C7603l.m1980e(c7917w, "$this$canReuseConnectionFor");
        C7603l.m1980e(c7917w2, "other");
        return C7603l.m1984a(c7917w.m818i(), c7917w2.m818i()) && c7917w.m813n() == c7917w2.m813n() && C7603l.m1984a(c7917w.m809r(), c7917w2.m809r());
    }

    /* renamed from: h */
    public static final int m1610h(String str, long j, TimeUnit timeUnit) {
        C7603l.m1980e(str, "name");
        boolean z = true;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (!(i >= 0)) {
            throw new IllegalStateException((str + " < 0").toString());
        }
        if (!(timeUnit != null)) {
            throw new IllegalStateException("unit == null".toString());
        }
        long millis = timeUnit.toMillis(j);
        if (!(millis <= ((long) SubsamplingScaleImageView.TILE_SIZE_AUTO))) {
            throw new IllegalArgumentException((str + " too large.").toString());
        }
        if (millis == 0 && i > 0) {
            z = false;
        }
        if (z) {
            return (int) millis;
        }
        throw new IllegalArgumentException((str + " too small.").toString());
    }

    /* renamed from: i */
    public static final void m1609i(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: j */
    public static final void m1608j(Closeable closeable) {
        C7603l.m1980e(closeable, "$this$closeQuietly");
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* renamed from: k */
    public static final void m1607k(Socket socket) {
        C7603l.m1980e(socket, "$this$closeQuietly");
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!C7603l.m1984a(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: l */
    public static final String[] m1606l(String[] strArr, String str) {
        int m2145m;
        C7603l.m1980e(strArr, "$this$concat");
        C7603l.m1980e(str, "value");
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length + 1);
        C7603l.m1981d(copyOf, "java.util.Arrays.copyOf(this, newSize)");
        String[] strArr2 = (String[]) copyOf;
        m2145m = C7507h.m2145m(strArr2);
        strArr2[m2145m] = str;
        return strArr2;
    }

    /* renamed from: m */
    public static final int m1605m(String str, char c, int i, int i2) {
        C7603l.m1980e(str, "$this$delimiterOffset");
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: n */
    public static final int m1604n(String str, String str2, int i, int i2) {
        boolean m2254E;
        C7603l.m1980e(str, "$this$delimiterOffset");
        C7603l.m1980e(str2, "delimiters");
        while (i < i2) {
            m2254E = C7465q.m2254E(str2, str.charAt(i), false, 2, null);
            if (m2254E) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: o */
    public static /* synthetic */ int m1603o(String str, char c, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return m1605m(str, c, i, i2);
    }

    /* renamed from: p */
    public static final boolean m1602p(AbstractC7936c0 abstractC7936c0, int i, TimeUnit timeUnit) {
        C7603l.m1980e(abstractC7936c0, "$this$discard");
        C7603l.m1980e(timeUnit, "timeUnit");
        try {
            return m1633I(abstractC7936c0, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: q */
    public static final String m1601q(String str, Object... objArr) {
        C7603l.m1980e(str, IjkMediaMeta.IJKM_KEY_FORMAT);
        C7603l.m1980e(objArr, "args");
        C7613u c7613u = C7613u.f29964a;
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
        C7603l.m1981d(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }

    /* renamed from: r */
    public static final boolean m1600r(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        C7603l.m1980e(strArr, "$this$hasIntersection");
        C7603l.m1980e(comparator, "comparator");
        if (!(strArr.length == 0) && strArr2 != null) {
            if (!(strArr2.length == 0)) {
                for (String str : strArr) {
                    for (String str2 : strArr2) {
                        if (comparator.compare(str, str2) == 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: s */
    public static final long m1599s(C7663e0 c7663e0) {
        C7603l.m1980e(c7663e0, "$this$headersContentLength");
        String m849b = c7663e0.m1725K().m849b("Content-Length");
        if (m849b != null) {
            return m1623S(m849b, -1L);
        }
        return -1L;
    }

    @SafeVarargs
    /* renamed from: t */
    public static final <T> List<T> m1598t(T... tArr) {
        List m2097j;
        C7603l.m1980e(tArr, "elements");
        Object[] objArr = (Object[]) tArr.clone();
        m2097j = C7512l.m2097j(Arrays.copyOf(objArr, objArr.length));
        List<T> unmodifiableList = Collections.unmodifiableList(m2097j);
        C7603l.m1981d(unmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return unmodifiableList;
    }

    /* renamed from: u */
    public static final int m1597u(String[] strArr, String str, Comparator<String> comparator) {
        C7603l.m1980e(strArr, "$this$indexOf");
        C7603l.m1980e(str, "value");
        C7603l.m1980e(comparator, "comparator");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: v */
    public static final int m1596v(String str) {
        C7603l.m1980e(str, "$this$indexOfControlOrNonAscii");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (C7603l.m1978g(charAt, 31) <= 0 || C7603l.m1978g(charAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: w */
    public static final int m1595w(String str, int i, int i2) {
        C7603l.m1980e(str, "$this$indexOfFirstNonAsciiWhitespace");
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: x */
    public static /* synthetic */ int m1594x(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m1595w(str, i, i2);
    }

    /* renamed from: y */
    public static final int m1593y(String str, int i, int i2) {
        C7603l.m1980e(str, "$this$indexOfLastNonAsciiWhitespace");
        int i3 = i2 - 1;
        if (i3 >= i) {
            while (true) {
                char charAt = str.charAt(i3);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i3 + 1;
                }
                if (i3 == i) {
                    break;
                }
                i3--;
            }
        }
        return i;
    }

    /* renamed from: z */
    public static /* synthetic */ int m1592z(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m1593y(str, i, i2);
    }
}
