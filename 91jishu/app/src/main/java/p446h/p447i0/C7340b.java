package p446h.p447i0;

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
import p421f.C7088b;
import p421f.C7145r;
import p421f.p424c0.C7106d;
import p421f.p424c0.C7109f;
import p421f.p424c0.C7123q;
import p421f.p425s.AbstractC7184y;
import p421f.p425s.C7156c0;
import p421f.p425s.C7165h;
import p421f.p425s.C7170l;
import p421f.p425s.C7171m;
import p421f.p425s.C7178t;
import p421f.p434w.C7217b;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7270t;
import p421f.p441z.C7283c;
import p421f.p441z.C7287f;
import p446h.AbstractC7313d0;
import p446h.AbstractC7318e;
import p446h.AbstractC7323f0;
import p446h.AbstractC7538s;
import p446h.C7292a0;
import p446h.C7320e0;
import p446h.C7550v;
import p446h.C7553w;
import p446h.p447i0.p454i.C7423c;
import p446h.p447i0.p455j.AbstractC7469a;
import p460i.AbstractC7570b0;
import p460i.AbstractC7587g;
import p460i.AbstractC7588h;
import p460i.AbstractC7610z;
import p460i.C7572c0;
import p460i.C7584f;
import p460i.C7589i;
import p460i.C7600s;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.i0.b */
/* loaded from: classes2.dex */
public final class C7340b {

    /* renamed from: a */
    public static final byte[] f29553a;

    /* renamed from: c */
    public static final AbstractC7323f0 f29555c;

    /* renamed from: d */
    public static final AbstractC7313d0 f29556d;

    /* renamed from: e */
    private static final C7600s f29557e;

    /* renamed from: f */
    public static final TimeZone f29558f;

    /* renamed from: i */
    public static final String f29561i;

    /* renamed from: b */
    public static final C7550v f29554b = C7550v.f30174a.m779g(new String[0]);

    /* renamed from: g */
    private static final C7109f f29559g = new C7109f("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* renamed from: h */
    public static final boolean f29560h = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.i0.b$a */
    /* loaded from: classes2.dex */
    public static final class C7341a implements AbstractC7538s.AbstractC7541c {

        /* renamed from: a */
        final /* synthetic */ AbstractC7538s f29562a;

        C7341a(AbstractC7538s abstractC7538s) {
            this.f29562a = abstractC7538s;
        }

        @Override // p446h.AbstractC7538s.AbstractC7541c
        public final AbstractC7538s create(AbstractC7318e abstractC7318e) {
            C7261l.m1863e(abstractC7318e, "it");
            return this.f29562a;
        }
    }

    /* renamed from: h.i0.b$b */
    /* loaded from: classes2.dex */
    public static final class ThreadFactoryC7342b implements ThreadFactory {

        /* renamed from: a */
        final /* synthetic */ String f29563a;

        /* renamed from: b */
        final /* synthetic */ boolean f29564b;

        ThreadFactoryC7342b(String str, boolean z) {
            this.f29563a = str;
            this.f29564b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f29563a);
            thread.setDaemon(this.f29564b);
            return thread;
        }
    }

    static {
        String m2102d0;
        String m2101e0;
        byte[] bArr = new byte[0];
        f29553a = bArr;
        f29555c = AbstractC7323f0.C7325b.m1573i(AbstractC7323f0.Companion, bArr, null, 1, null);
        f29556d = AbstractC7313d0.C7314a.m1623i(AbstractC7313d0.f29371a, bArr, null, 0, 0, 7, null);
        C7600s.C7601a c7601a = C7600s.f30272b;
        C7589i.C7590a c7590a = C7589i.f30253b;
        f29557e = c7601a.m536d(c7590a.m593b("efbbbf"), c7590a.m593b("feff"), c7590a.m593b("fffe"), c7590a.m593b("0000ffff"), c7590a.m593b("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        C7261l.m1865c(timeZone);
        f29558f = timeZone;
        String name = C7292a0.class.getName();
        C7261l.m1864d(name, "OkHttpClient::class.java.name");
        m2102d0 = C7123q.m2102d0(name, "okhttp3.");
        m2101e0 = C7123q.m2101e0(m2102d0, "Client");
        f29561i = m2101e0;
    }

    /* renamed from: A */
    public static final int m1537A(String str, int i) {
        C7261l.m1863e(str, "$this$indexOfNonWhitespace");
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
    public static final String[] m1536B(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        C7261l.m1863e(strArr, "$this$intersect");
        C7261l.m1863e(strArr2, "other");
        C7261l.m1863e(comparator, "comparator");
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
    public static final boolean m1535C(AbstractC7469a abstractC7469a, File file) {
        C7261l.m1863e(abstractC7469a, "$this$isCivilized");
        C7261l.m1863e(file, "file");
        AbstractC7610z mo959b = abstractC7469a.mo959b(file);
        th = null;
        try {
            try {
                abstractC7469a.mo955f(file);
                return true;
            } catch (IOException unused) {
                C7145r c7145r = C7145r.f29143a;
                C7217b.m1887a(mo959b, th);
                abstractC7469a.mo955f(file);
                return false;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                C7217b.m1887a(mo959b, th);
            }
        }
    }

    /* renamed from: D */
    public static final boolean m1534D(Socket socket, AbstractC7588h abstractC7588h) {
        C7261l.m1863e(socket, "$this$isHealthy");
        C7261l.m1863e(abstractC7588h, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                boolean z = !abstractC7588h.mo520h();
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
    public static final int m1533E(char c) {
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
    public static final Charset m1532F(AbstractC7588h abstractC7588h, Charset charset) {
        Charset charset2;
        String str;
        C7261l.m1863e(abstractC7588h, "$this$readBomAsCharset");
        C7261l.m1863e(charset, "default");
        int mo529A = abstractC7588h.mo529A(f29557e);
        if (mo529A != -1) {
            if (mo529A == 0) {
                charset2 = StandardCharsets.UTF_8;
                str = "UTF_8";
            } else if (mo529A == 1) {
                charset2 = StandardCharsets.UTF_16BE;
                str = "UTF_16BE";
            } else if (mo529A != 2) {
                if (mo529A == 3) {
                    return C7106d.f29112i.m2198a();
                }
                if (mo529A != 4) {
                    throw new AssertionError();
                }
                return C7106d.f29112i.m2197b();
            } else {
                charset2 = StandardCharsets.UTF_16LE;
                str = "UTF_16LE";
            }
            C7261l.m1864d(charset2, str);
            return charset2;
        }
        return charset;
    }

    /* renamed from: G */
    public static final int m1531G(AbstractC7588h abstractC7588h) {
        C7261l.m1863e(abstractC7588h, "$this$readMedium");
        return m1514b(abstractC7588h.readByte(), 255) | (m1514b(abstractC7588h.readByte(), 255) << 16) | (m1514b(abstractC7588h.readByte(), 255) << 8);
    }

    /* renamed from: H */
    public static final int m1530H(C7584f c7584f, byte b) {
        C7261l.m1863e(c7584f, "$this$skipAll");
        int i = 0;
        while (!c7584f.mo520h() && c7584f.m639F(0L) == b) {
            i++;
            c7584f.readByte();
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
        if (r5 == Long.MAX_VALUE) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
        r11.mo522f().mo587a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007d, code lost:
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
        r11.mo522f().mo584d(r0 + r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
        if (r5 != Long.MAX_VALUE) goto L16;
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m1529I(AbstractC7570b0 abstractC7570b0, int i, TimeUnit timeUnit) {
        boolean z;
        C7261l.m1863e(abstractC7570b0, "$this$skipAll");
        C7261l.m1863e(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        long mo585c = abstractC7570b0.mo522f().mo583e() ? abstractC7570b0.mo522f().mo585c() - nanoTime : Long.MAX_VALUE;
        abstractC7570b0.mo522f().mo584d(Math.min(mo585c, timeUnit.toNanos(i)) + nanoTime);
        try {
            C7584f c7584f = new C7584f();
            while (abstractC7570b0.mo320c(c7584f, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) != -1) {
                c7584f.m622b();
            }
            z = true;
        } catch (InterruptedIOException unused) {
            z = false;
        } catch (Throwable th) {
            int i2 = (mo585c > Long.MAX_VALUE ? 1 : (mo585c == Long.MAX_VALUE ? 0 : -1));
            C7572c0 mo522f = abstractC7570b0.mo522f();
            if (i2 == 0) {
                mo522f.mo587a();
            } else {
                mo522f.mo584d(nanoTime + mo585c);
            }
            throw th;
        }
    }

    /* renamed from: J */
    public static final ThreadFactory m1528J(String str, boolean z) {
        C7261l.m1863e(str, "name");
        return new ThreadFactoryC7342b(str, z);
    }

    /* renamed from: K */
    public static final List<C7423c> m1527K(C7550v c7550v) {
        C7283c m1796h;
        int m1971p;
        C7261l.m1863e(c7550v, "$this$toHeaderList");
        m1796h = C7287f.m1796h(0, c7550v.size());
        m1971p = C7171m.m1971p(m1796h, 10);
        ArrayList arrayList = new ArrayList(m1971p);
        Iterator<Integer> it = m1796h.iterator();
        while (it.hasNext()) {
            int mo1815b = ((AbstractC7184y) it).mo1815b();
            arrayList.add(new C7423c(c7550v.m800c(mo1815b), c7550v.m797f(mo1815b)));
        }
        return arrayList;
    }

    /* renamed from: L */
    public static final C7550v m1526L(List<C7423c> list) {
        C7261l.m1863e(list, "$this$toHeaders");
        C7550v.C7551a c7551a = new C7550v.C7551a();
        for (C7423c c7423c : list) {
            c7551a.m792d(c7423c.m1186a().m595v(), c7423c.m1185b().m595v());
        }
        return c7551a.m790f();
    }

    /* renamed from: M */
    public static final String m1525M(C7553w c7553w, boolean z) {
        boolean m2127E;
        String m770i;
        C7261l.m1863e(c7553w, "$this$toHostHeader");
        m2127E = C7123q.m2127E(c7553w.m770i(), ":", false, 2, null);
        if (m2127E) {
            m770i = '[' + c7553w.m770i() + ']';
        } else {
            m770i = c7553w.m770i();
        }
        if (z || c7553w.m765n() != C7553w.f30178b.m724c(c7553w.m761r())) {
            return m770i + ':' + c7553w.m765n();
        }
        return m770i;
    }

    /* renamed from: N */
    public static /* synthetic */ String m1524N(C7553w c7553w, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return m1525M(c7553w, z);
    }

    /* renamed from: O */
    public static final <T> List<T> m1523O(List<? extends T> list) {
        List m1956L;
        C7261l.m1863e(list, "$this$toImmutableList");
        m1956L = C7178t.m1956L(list);
        List<T> unmodifiableList = Collections.unmodifiableList(m1956L);
        C7261l.m1864d(unmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    /* renamed from: P */
    public static final <K, V> Map<K, V> m1522P(Map<K, ? extends V> map) {
        Map<K, V> m2056d;
        C7261l.m1863e(map, "$this$toImmutableMap");
        if (map.isEmpty()) {
            m2056d = C7156c0.m2056d();
            return m2056d;
        }
        Map<K, V> unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        C7261l.m1864d(unmodifiableMap, "Collections.unmodifiableMap(LinkedHashMap(this))");
        return unmodifiableMap;
    }

    /* renamed from: Q */
    public static final long m1521Q(String str, long j) {
        C7261l.m1863e(str, "$this$toLongOrDefault");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    /* renamed from: R */
    public static final int m1520R(String str, int i) {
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

    /* renamed from: S */
    public static final String m1519S(String str, int i, int i2) {
        C7261l.m1863e(str, "$this$trimSubstring");
        int m1493w = m1493w(str, i, i2);
        String substring = str.substring(m1493w, m1491y(str, m1493w, i2));
        C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: T */
    public static /* synthetic */ String m1518T(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m1519S(str, i, i2);
    }

    /* renamed from: U */
    public static final Throwable m1517U(Exception exc, List<? extends Exception> list) {
        C7261l.m1863e(exc, "$this$withSuppressed");
        C7261l.m1863e(list, "suppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        for (Exception exc2 : list) {
            C7088b.m2224a(exc, exc2);
        }
        return exc;
    }

    /* renamed from: V */
    public static final void m1516V(AbstractC7587g abstractC7587g, int i) {
        C7261l.m1863e(abstractC7587g, "$this$writeMedium");
        abstractC7587g.writeByte((i >>> 16) & 255);
        abstractC7587g.writeByte((i >>> 8) & 255);
        abstractC7587g.writeByte(i & 255);
    }

    /* renamed from: a */
    public static final <E> void m1515a(List<E> list, E e) {
        C7261l.m1863e(list, "$this$addIfAbsent");
        if (!list.contains(e)) {
            list.add(e);
        }
    }

    /* renamed from: b */
    public static final int m1514b(byte b, int i) {
        return b & i;
    }

    /* renamed from: c */
    public static final int m1513c(short s, int i) {
        return s & i;
    }

    /* renamed from: d */
    public static final long m1512d(int i, long j) {
        return i & j;
    }

    /* renamed from: e */
    public static final AbstractC7538s.AbstractC7541c m1511e(AbstractC7538s abstractC7538s) {
        C7261l.m1863e(abstractC7538s, "$this$asFactory");
        return new C7341a(abstractC7538s);
    }

    /* renamed from: f */
    public static final boolean m1510f(String str) {
        C7261l.m1863e(str, "$this$canParseAsIpAddress");
        return f29559g.m2190a(str);
    }

    /* renamed from: g */
    public static final boolean m1509g(C7553w c7553w, C7553w c7553w2) {
        C7261l.m1863e(c7553w, "$this$canReuseConnectionFor");
        C7261l.m1863e(c7553w2, "other");
        return C7261l.m1867a(c7553w.m770i(), c7553w2.m770i()) && c7553w.m765n() == c7553w2.m765n() && C7261l.m1867a(c7553w.m761r(), c7553w2.m761r());
    }

    /* renamed from: h */
    public static final int m1508h(String str, long j, TimeUnit timeUnit) {
        C7261l.m1863e(str, "name");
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
    public static final void m1507i(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: j */
    public static final void m1506j(Closeable closeable) {
        C7261l.m1863e(closeable, "$this$closeQuietly");
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* renamed from: k */
    public static final void m1505k(Socket socket) {
        C7261l.m1863e(socket, "$this$closeQuietly");
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!C7261l.m1867a(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: l */
    public static final String[] m1504l(String[] strArr, String str) {
        int m2022l;
        C7261l.m1863e(strArr, "$this$concat");
        C7261l.m1863e(str, "value");
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length + 1);
        C7261l.m1864d(copyOf, "java.util.Arrays.copyOf(this, newSize)");
        String[] strArr2 = (String[]) copyOf;
        m2022l = C7165h.m2022l(strArr2);
        strArr2[m2022l] = str;
        return strArr2;
    }

    /* renamed from: m */
    public static final int m1503m(String str, char c, int i, int i2) {
        C7261l.m1863e(str, "$this$delimiterOffset");
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: n */
    public static final int m1502n(String str, String str2, int i, int i2) {
        boolean m2128D;
        C7261l.m1863e(str, "$this$delimiterOffset");
        C7261l.m1863e(str2, "delimiters");
        while (i < i2) {
            m2128D = C7123q.m2128D(str2, str.charAt(i), false, 2, null);
            if (m2128D) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: o */
    public static /* synthetic */ int m1501o(String str, char c, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return m1503m(str, c, i, i2);
    }

    /* renamed from: p */
    public static final boolean m1500p(AbstractC7570b0 abstractC7570b0, int i, TimeUnit timeUnit) {
        C7261l.m1863e(abstractC7570b0, "$this$discard");
        C7261l.m1863e(timeUnit, "timeUnit");
        try {
            return m1529I(abstractC7570b0, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: q */
    public static final String m1499q(String str, Object... objArr) {
        C7261l.m1863e(str, IjkMediaMeta.IJKM_KEY_FORMAT);
        C7261l.m1863e(objArr, "args");
        C7270t c7270t = C7270t.f29205a;
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
        C7261l.m1864d(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }

    /* renamed from: r */
    public static final boolean m1498r(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        C7261l.m1863e(strArr, "$this$hasIntersection");
        C7261l.m1863e(comparator, "comparator");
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
    public static final long m1497s(C7320e0 c7320e0) {
        C7261l.m1863e(c7320e0, "$this$headersContentLength");
        String m801b = c7320e0.m1614I().m801b("Content-Length");
        if (m801b != null) {
            return m1521Q(m801b, -1L);
        }
        return -1L;
    }

    @SafeVarargs
    /* renamed from: t */
    public static final <T> List<T> m1496t(T... tArr) {
        List m1978i;
        C7261l.m1863e(tArr, "elements");
        Object[] objArr = (Object[]) tArr.clone();
        m1978i = C7170l.m1978i(Arrays.copyOf(objArr, objArr.length));
        List<T> unmodifiableList = Collections.unmodifiableList(m1978i);
        C7261l.m1864d(unmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return unmodifiableList;
    }

    /* renamed from: u */
    public static final int m1495u(String[] strArr, String str, Comparator<String> comparator) {
        C7261l.m1863e(strArr, "$this$indexOf");
        C7261l.m1863e(str, "value");
        C7261l.m1863e(comparator, "comparator");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: v */
    public static final int m1494v(String str) {
        C7261l.m1863e(str, "$this$indexOfControlOrNonAscii");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (C7261l.m1861g(charAt, 31) <= 0 || C7261l.m1861g(charAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: w */
    public static final int m1493w(String str, int i, int i2) {
        C7261l.m1863e(str, "$this$indexOfFirstNonAsciiWhitespace");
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
    public static /* synthetic */ int m1492x(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m1493w(str, i, i2);
    }

    /* renamed from: y */
    public static final int m1491y(String str, int i, int i2) {
        C7261l.m1863e(str, "$this$indexOfLastNonAsciiWhitespace");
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
    public static /* synthetic */ int m1490z(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m1491y(str, i, i2);
    }
}
