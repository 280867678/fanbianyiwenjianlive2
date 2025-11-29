package p448h.p449i0;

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
import p423f.C7061b;
import p423f.C7118r;
import p423f.p426c0.C7079d;
import p423f.p426c0.C7082f;
import p423f.p426c0.C7096q;
import p423f.p427s.AbstractC7157y;
import p423f.p427s.C7129c0;
import p423f.p427s.C7138h;
import p423f.p427s.C7143l;
import p423f.p427s.C7144m;
import p423f.p427s.C7151t;
import p423f.p436w.C7190b;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7243t;
import p423f.p443z.C7256c;
import p423f.p443z.C7260f;
import p448h.AbstractC7286d0;
import p448h.AbstractC7291e;
import p448h.AbstractC7296f0;
import p448h.AbstractC7511s;
import p448h.C7265a0;
import p448h.C7293e0;
import p448h.C7523v;
import p448h.C7526w;
import p448h.p449i0.p456i.C7396c;
import p448h.p449i0.p457j.AbstractC7442a;
import p462i.AbstractC7543b0;
import p462i.AbstractC7560g;
import p462i.AbstractC7561h;
import p462i.AbstractC7583z;
import p462i.C7545c0;
import p462i.C7557f;
import p462i.C7562i;
import p462i.C7573s;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: h.i0.b */
/* loaded from: classes2.dex */
public final class C7313b {

    /* renamed from: a */
    public static final byte[] f26704a;

    /* renamed from: c */
    public static final AbstractC7296f0 f26706c;

    /* renamed from: d */
    public static final AbstractC7286d0 f26707d;

    /* renamed from: e */
    private static final C7573s f26708e;

    /* renamed from: f */
    public static final TimeZone f26709f;

    /* renamed from: i */
    public static final String f26712i;

    /* renamed from: b */
    public static final C7523v f26705b = C7523v.f27325a.mo25884g(new String[0]);

    /* renamed from: g */
    private static final C7082f f26710g = new C7082f("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* renamed from: h */
    public static final boolean f26711h = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.i0.b$a */
    /* loaded from: classes2.dex */
    public static final class C7314a implements AbstractC7511s.AbstractC7514c {

        /* renamed from: a */
        final /* synthetic */ AbstractC7511s f26713a;

        C7314a(AbstractC7511s abstractC7511s) {
            this.f26713a = abstractC7511s;
        }

        @Override // p448h.AbstractC7511s.AbstractC7514c
        public final AbstractC7511s create(AbstractC7291e abstractC7291e) {
            C7234l.m30617e(abstractC7291e, "it");
            return this.f26713a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h.i0.b$b */
    /* loaded from: classes2.dex */
    public static final class ThreadFactoryC7315b implements ThreadFactory {

        /* renamed from: a */
        final /* synthetic */ String f26714a;

        /* renamed from: b */
        final /* synthetic */ boolean f26715b;

        ThreadFactoryC7315b(String str, boolean z) {
            this.f26714a = str;
            this.f26715b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f26714a);
            thread.setDaemon(this.f26715b);
            return thread;
        }
    }

    static {
        String m30358d0;
        String m30359e0;
        byte[] bArr = new byte[0];
        f26704a = bArr;
        f26706c = AbstractC7296f0.C7298b.m30932i(AbstractC7296f0.Companion, bArr, null, 1, null);
        f26707d = AbstractC7286d0.C7287a.m30868i(AbstractC7286d0.f26522a, bArr, null, 0, 0, 7, null);
        C7573s.C7574a c7574a = C7573s.f27423b;
        C7562i.C7563a c7563a = C7562i.f27404b;
        f26708e = c7574a.mo26098d(c7563a.mo26080b("efbbbf"), c7563a.mo26080b("feff"), c7563a.mo26080b("fffe"), c7563a.mo26080b("0000ffff"), c7563a.mo26080b("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        C7234l.m30615c(timeZone);
        f26709f = timeZone;
        String name = C7265a0.class.getName();
        C7234l.m30616d(name, "OkHttpClient::class.java.name");
        m30358d0 = C7096q.m30358d0(name, "okhttp3.");
        m30359e0 = C7096q.m30359e0(m30358d0, "Client");
        f26712i = m30359e0;
    }

    /* renamed from: A */
    public static final int m30977A(String str, int i) {
        C7234l.m30617e(str, "$this$indexOfNonWhitespace");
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
    public static final String[] m30978B(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        C7234l.m30617e(strArr, "$this$intersect");
        C7234l.m30617e(strArr2, "other");
        C7234l.m30617e(comparator, "comparator");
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
    public static final boolean m30979C(AbstractC7442a abstractC7442a, File file) {
        C7234l.m30617e(abstractC7442a, "$this$isCivilized");
        C7234l.m30617e(file, "file");
        AbstractC7583z mo25720b = abstractC7442a.mo25720b(file);
        th = null;
        try {
            try {
                abstractC7442a.mo25724f(file);
                return true;
            } catch (IOException unused) {
                C7118r c7118r = C7118r.f26294a;
                C7190b.m30588a(mo25720b, th);
                abstractC7442a.mo25724f(file);
                return false;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                C7190b.m30588a(mo25720b, th);
            }
        }
    }

    /* renamed from: D */
    public static final boolean m30980D(Socket socket, AbstractC7561h abstractC7561h) {
        C7234l.m30617e(socket, "$this$isHealthy");
        C7234l.m30617e(abstractC7561h, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                boolean z = !abstractC7561h.mo26004h();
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
    public static final int m30981E(char c) {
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
    public static final Charset m30982F(AbstractC7561h abstractC7561h, Charset charset) {
        Charset charset2;
        String str;
        C7234l.m30617e(abstractC7561h, "$this$readBomAsCharset");
        C7234l.m30617e(charset, "default");
        int mo25969A = abstractC7561h.mo25969A(f26708e);
        if (mo25969A != -1) {
            if (mo25969A == 0) {
                charset2 = StandardCharsets.UTF_8;
                str = "UTF_8";
            } else if (mo25969A == 1) {
                charset2 = StandardCharsets.UTF_16BE;
                str = "UTF_16BE";
            } else if (mo25969A != 2) {
                if (mo25969A == 3) {
                    return C7079d.f26263i.mo24805a();
                }
                if (mo25969A != 4) {
                    throw new AssertionError();
                }
                return C7079d.f26263i.mo24806b();
            } else {
                charset2 = StandardCharsets.UTF_16LE;
                str = "UTF_16LE";
            }
            C7234l.m30616d(charset2, str);
            return charset2;
        }
        return charset;
    }

    /* renamed from: G */
    public static final int m30983G(AbstractC7561h abstractC7561h) {
        C7234l.m30617e(abstractC7561h, "$this$readMedium");
        return m31000b(abstractC7561h.readByte(), 255) | (m31000b(abstractC7561h.readByte(), 255) << 16) | (m31000b(abstractC7561h.readByte(), 255) << 8);
    }

    /* renamed from: H */
    public static final int m30984H(C7557f c7557f, byte b) {
        C7234l.m30617e(c7557f, "$this$skipAll");
        int i = 0;
        while (!c7557f.mo26004h() && c7557f.mo25974F(0L) == b) {
            i++;
            c7557f.readByte();
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
        if (r5 == Long.MAX_VALUE) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
        r11.mo25334f().mo25950a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007d, code lost:
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
        r11.mo25334f().mo25953d(r0 + r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
        if (r5 != Long.MAX_VALUE) goto L16;
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m30985I(AbstractC7543b0 abstractC7543b0, int i, TimeUnit timeUnit) {
        boolean z;
        C7234l.m30617e(abstractC7543b0, "$this$skipAll");
        C7234l.m30617e(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        long mo25952c = abstractC7543b0.mo25334f().mo25954e() ? abstractC7543b0.mo25334f().mo25952c() - nanoTime : Long.MAX_VALUE;
        abstractC7543b0.mo25334f().mo25953d(Math.min(mo25952c, timeUnit.toNanos(i)) + nanoTime);
        try {
            C7557f c7557f = new C7557f();
            while (abstractC7543b0.mo25333c(c7557f, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) != -1) {
                c7557f.mo25992b();
            }
            z = true;
        } catch (InterruptedIOException unused) {
            z = false;
        } catch (Throwable th) {
            int i2 = (mo25952c > Long.MAX_VALUE ? 1 : (mo25952c == Long.MAX_VALUE ? 0 : -1));
            C7545c0 mo25334f = abstractC7543b0.mo25334f();
            if (i2 == 0) {
                mo25334f.mo25950a();
            } else {
                mo25334f.mo25953d(nanoTime + mo25952c);
            }
            throw th;
        }
    }

    /* renamed from: J */
    public static final ThreadFactory m30986J(String str, boolean z) {
        C7234l.m30617e(str, "name");
        return new ThreadFactoryC7315b(str, z);
    }

    /* renamed from: K */
    public static final List<C7396c> m30987K(C7523v c7523v) {
        C7256c m30694h;
        int m30495p;
        C7234l.m30617e(c7523v, "$this$toHeaderList");
        m30694h = C7260f.m30694h(0, c7523v.size());
        m30495p = C7144m.m30495p(m30694h, 10);
        ArrayList arrayList = new ArrayList(m30495p);
        Iterator<Integer> it = m30694h.iterator();
        while (it.hasNext()) {
            int mo24980b = ((AbstractC7157y) it).mo24980b();
            arrayList.add(new C7396c(c7523v.mo25865c(mo24980b), c7523v.mo25868f(mo24980b)));
        }
        return arrayList;
    }

    /* renamed from: L */
    public static final C7523v m30988L(List<C7396c> list) {
        C7234l.m30617e(list, "$this$toHeaders");
        C7523v.C7524a c7524a = new C7523v.C7524a();
        for (C7396c c7396c : list) {
            c7524a.mo25877d(c7396c.mo25554a().mo26077v(), c7396c.mo25555b().mo26077v());
        }
        return c7524a.mo25879f();
    }

    /* renamed from: M */
    public static final String m30989M(C7526w c7526w, boolean z) {
        boolean m30333E;
        String mo25893i;
        C7234l.m30617e(c7526w, "$this$toHostHeader");
        m30333E = C7096q.m30333E(c7526w.mo25893i(), ":", false, 2, null);
        if (m30333E) {
            mo25893i = '[' + c7526w.mo25893i() + ']';
        } else {
            mo25893i = c7526w.mo25893i();
        }
        if (z || c7526w.mo25898n() != C7526w.f27329b.mo25926c(c7526w.mo25902r())) {
            return mo25893i + ':' + c7526w.mo25898n();
        }
        return mo25893i;
    }

    /* renamed from: N */
    public static /* synthetic */ String m30990N(C7526w c7526w, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return m30989M(c7526w, z);
    }

    /* renamed from: O */
    public static final <T> List<T> m30991O(List<? extends T> list) {
        List m30510L;
        C7234l.m30617e(list, "$this$toImmutableList");
        m30510L = C7151t.m30510L(list);
        List<T> unmodifiableList = Collections.unmodifiableList(m30510L);
        C7234l.m30616d(unmodifiableList, "Collections.unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    /* renamed from: P */
    public static final <K, V> Map<K, V> m30992P(Map<K, ? extends V> map) {
        Map<K, V> m30410d;
        C7234l.m30617e(map, "$this$toImmutableMap");
        if (map.isEmpty()) {
            m30410d = C7129c0.m30410d();
            return m30410d;
        }
        Map<K, V> unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        C7234l.m30616d(unmodifiableMap, "Collections.unmodifiableMap(LinkedHashMap(this))");
        return unmodifiableMap;
    }

    /* renamed from: Q */
    public static final long m30993Q(String str, long j) {
        C7234l.m30617e(str, "$this$toLongOrDefault");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    /* renamed from: R */
    public static final int m30994R(String str, int i) {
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
    public static final String m30995S(String str, int i, int i2) {
        C7234l.m30617e(str, "$this$trimSubstring");
        int m31021w = m31021w(str, i, i2);
        String substring = str.substring(m31021w, m31023y(str, m31021w, i2));
        C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: T */
    public static /* synthetic */ String m30996T(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m30995S(str, i, i2);
    }

    /* renamed from: U */
    public static final Throwable m30997U(Exception exc, List<? extends Exception> list) {
        C7234l.m30617e(exc, "$this$withSuppressed");
        C7234l.m30617e(list, "suppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        for (Exception exc2 : list) {
            C7061b.m30233a(exc, exc2);
        }
        return exc;
    }

    /* renamed from: V */
    public static final void m30998V(AbstractC7560g abstractC7560g, int i) {
        C7234l.m30617e(abstractC7560g, "$this$writeMedium");
        abstractC7560g.writeByte((i >>> 16) & 255);
        abstractC7560g.writeByte((i >>> 8) & 255);
        abstractC7560g.writeByte(i & 255);
    }

    /* renamed from: a */
    public static final <E> void m30999a(List<E> list, E e) {
        C7234l.m30617e(list, "$this$addIfAbsent");
        if (!list.contains(e)) {
            list.add(e);
        }
    }

    /* renamed from: b */
    public static final int m31000b(byte b, int i) {
        return b & i;
    }

    /* renamed from: c */
    public static final int m31001c(short s, int i) {
        return s & i;
    }

    /* renamed from: d */
    public static final long m31002d(int i, long j) {
        return i & j;
    }

    /* renamed from: e */
    public static final AbstractC7511s.AbstractC7514c m31003e(AbstractC7511s abstractC7511s) {
        C7234l.m30617e(abstractC7511s, "$this$asFactory");
        return new C7314a(abstractC7511s);
    }

    /* renamed from: f */
    public static final boolean m31004f(String str) {
        C7234l.m30617e(str, "$this$canParseAsIpAddress");
        return f26710g.mo24811a(str);
    }

    /* renamed from: g */
    public static final boolean m31005g(C7526w c7526w, C7526w c7526w2) {
        C7234l.m30617e(c7526w, "$this$canReuseConnectionFor");
        C7234l.m30617e(c7526w2, "other");
        return C7234l.m30613a(c7526w.mo25893i(), c7526w2.mo25893i()) && c7526w.mo25898n() == c7526w2.mo25898n() && C7234l.m30613a(c7526w.mo25902r(), c7526w2.mo25902r());
    }

    /* renamed from: h */
    public static final int m31006h(String str, long j, TimeUnit timeUnit) {
        C7234l.m30617e(str, "name");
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
    public static final void m31007i(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: j */
    public static final void m31008j(Closeable closeable) {
        C7234l.m30617e(closeable, "$this$closeQuietly");
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* renamed from: k */
    public static final void m31009k(Socket socket) {
        C7234l.m30617e(socket, "$this$closeQuietly");
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!C7234l.m30613a(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: l */
    public static final String[] m31010l(String[] strArr, String str) {
        int m30444l;
        C7234l.m30617e(strArr, "$this$concat");
        C7234l.m30617e(str, "value");
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length + 1);
        C7234l.m30616d(copyOf, "java.util.Arrays.copyOf(this, newSize)");
        String[] strArr2 = (String[]) copyOf;
        m30444l = C7138h.m30444l(strArr2);
        strArr2[m30444l] = str;
        return strArr2;
    }

    /* renamed from: m */
    public static final int m31011m(String str, char c, int i, int i2) {
        C7234l.m30617e(str, "$this$delimiterOffset");
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: n */
    public static final int m31012n(String str, String str2, int i, int i2) {
        boolean m30332D;
        C7234l.m30617e(str, "$this$delimiterOffset");
        C7234l.m30617e(str2, "delimiters");
        while (i < i2) {
            m30332D = C7096q.m30332D(str2, str.charAt(i), false, 2, null);
            if (m30332D) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: o */
    public static /* synthetic */ int m31013o(String str, char c, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return m31011m(str, c, i, i2);
    }

    /* renamed from: p */
    public static final boolean m31014p(AbstractC7543b0 abstractC7543b0, int i, TimeUnit timeUnit) {
        C7234l.m30617e(abstractC7543b0, "$this$discard");
        C7234l.m30617e(timeUnit, "timeUnit");
        try {
            return m30985I(abstractC7543b0, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: q */
    public static final String m31015q(String str, Object... objArr) {
        C7234l.m30617e(str, IjkMediaMeta.IJKM_KEY_FORMAT);
        C7234l.m30617e(objArr, "args");
        C7243t c7243t = C7243t.f26356a;
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        String format = String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
        C7234l.m30616d(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }

    /* renamed from: r */
    public static final boolean m31016r(String[] strArr, String[] strArr2, Comparator<? super String> comparator) {
        C7234l.m30617e(strArr, "$this$hasIntersection");
        C7234l.m30617e(comparator, "comparator");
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
    public static final long m31017s(C7293e0 c7293e0) {
        C7234l.m30617e(c7293e0, "$this$headersContentLength");
        String mo25864b = c7293e0.mo25243I().mo25864b("Content-Length");
        if (mo25864b != null) {
            return m30993Q(mo25864b, -1L);
        }
        return -1L;
    }

    @SafeVarargs
    /* renamed from: t */
    public static final <T> List<T> m31018t(T... tArr) {
        List m30488i;
        C7234l.m30617e(tArr, "elements");
        Object[] objArr = (Object[]) tArr.clone();
        m30488i = C7143l.m30488i(Arrays.copyOf(objArr, objArr.length));
        List<T> unmodifiableList = Collections.unmodifiableList(m30488i);
        C7234l.m30616d(unmodifiableList, "Collections.unmodifiable…istOf(*elements.clone()))");
        return unmodifiableList;
    }

    /* renamed from: u */
    public static final int m31019u(String[] strArr, String str, Comparator<String> comparator) {
        C7234l.m30617e(strArr, "$this$indexOf");
        C7234l.m30617e(str, "value");
        C7234l.m30617e(comparator, "comparator");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: v */
    public static final int m31020v(String str) {
        C7234l.m30617e(str, "$this$indexOfControlOrNonAscii");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (C7234l.m30619g(charAt, 31) <= 0 || C7234l.m30619g(charAt, 127) >= 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: w */
    public static final int m31021w(String str, int i, int i2) {
        C7234l.m30617e(str, "$this$indexOfFirstNonAsciiWhitespace");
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
    public static /* synthetic */ int m31022x(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m31021w(str, i, i2);
    }

    /* renamed from: y */
    public static final int m31023y(String str, int i, int i2) {
        C7234l.m30617e(str, "$this$indexOfLastNonAsciiWhitespace");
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
    public static /* synthetic */ int m31024z(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return m31023y(str, i, i2);
    }
}
