package okhttp3.internal;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.AbstractC19973ac;
import okhttp3.AbstractC19979ae;
import okhttp3.C20154u;
import okhttp3.C20156v;
import okhttp3.C20160x;
import okhttp3.internal.http2.C20077a;
import okio.AbstractC20178e;
import okio.AbstractC20204w;
import okio.ByteString;
import okio.C20173c;
import org.eclipse.jetty.util.C20975u;

/* renamed from: okhttp3.internal.c */
/* loaded from: classes3.dex */
public final class C20026c {

    /* renamed from: r */
    private static final Method f61691r;

    /* renamed from: s */
    private static final Pattern f61692s;

    /* renamed from: a */
    public static final byte[] f61674a = new byte[0];

    /* renamed from: b */
    public static final String[] f61675b = new String[0];

    /* renamed from: c */
    public static final AbstractC19979ae f61676c = AbstractC19979ae.m8500a((C20160x) null, f61674a);

    /* renamed from: d */
    public static final AbstractC19973ac f61677d = AbstractC19973ac.create((C20160x) null, f61674a);

    /* renamed from: i */
    private static final ByteString f61682i = ByteString.decodeHex("efbbbf");

    /* renamed from: j */
    private static final ByteString f61683j = ByteString.decodeHex("feff");

    /* renamed from: k */
    private static final ByteString f61684k = ByteString.decodeHex("fffe");

    /* renamed from: l */
    private static final ByteString f61685l = ByteString.decodeHex("0000ffff");

    /* renamed from: m */
    private static final ByteString f61686m = ByteString.decodeHex("ffff0000");

    /* renamed from: e */
    public static final Charset f61678e = Charset.forName("UTF-8");

    /* renamed from: f */
    public static final Charset f61679f = Charset.forName(C20975u.f65395d);

    /* renamed from: n */
    private static final Charset f61687n = Charset.forName("UTF-16BE");

    /* renamed from: o */
    private static final Charset f61688o = Charset.forName("UTF-16LE");

    /* renamed from: p */
    private static final Charset f61689p = Charset.forName("UTF-32BE");

    /* renamed from: q */
    private static final Charset f61690q = Charset.forName("UTF-32LE");

    /* renamed from: g */
    public static final TimeZone f61680g = TimeZone.getTimeZone("GMT");

    /* renamed from: h */
    public static final Comparator<String> f61681h = new Comparator<String>() { // from class: okhttp3.internal.c.1
        /* renamed from: a */
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    };

    /* renamed from: a */
    public static int m8338a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        char c2 = 'a';
        if (c < 'a' || c > 'f') {
            c2 = 'A';
            if (c < 'A' || c > 'F') {
                return -1;
            }
        }
        return (c - c2) + 10;
    }

    static {
        Method method = null;
        try {
            method = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
        }
        f61691r = method;
        f61692s = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    /* renamed from: a */
    public static void m8324a(Throwable th, Throwable th2) {
        Method method = f61691r;
        if (method != null) {
            try {
                method.invoke(th, th2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    private C20026c() {
    }

    /* renamed from: a */
    public static void m8337a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: a */
    public static boolean m8334a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public static void m8336a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m8322a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!m8335a(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m8323a(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static boolean m8315a(AbstractC20204w wVar, int i, TimeUnit timeUnit) {
        try {
            return m8307b(wVar, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m8307b(AbstractC20204w wVar, int i, TimeUnit timeUnit) throws IOException {
        long nanoTime = System.nanoTime();
        long d = wVar.timeout().mo7313E_() ? wVar.timeout().mo7309d() - nanoTime : Long.MAX_VALUE;
        wVar.timeout().mo7307a(Math.min(d, timeUnit.toNanos(i)) + nanoTime);
        try {
            C20173c cVar = new C20173c();
            while (wVar.mo345b(cVar, 8192L) != -1) {
                cVar.m7447x();
            }
            if (d == Long.MAX_VALUE) {
                wVar.timeout().mo7308f();
            } else {
                wVar.timeout().mo7307a(nanoTime + d);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (d == Long.MAX_VALUE) {
                wVar.timeout().mo7308f();
            } else {
                wVar.timeout().mo7307a(nanoTime + d);
            }
            return false;
        } catch (Throwable th) {
            if (d == Long.MAX_VALUE) {
                wVar.timeout().mo7308f();
            } else {
                wVar.timeout().mo7307a(nanoTime + d);
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static <T> List<T> m8319a(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    /* renamed from: a */
    public static <K, V> Map<K, V> m8318a(Map<K, V> map) {
        if (map.isEmpty()) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    /* renamed from: a */
    public static <T> List<T> m8313a(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    /* renamed from: a */
    public static ThreadFactory m8326a(final String str, final boolean z) {
        return new ThreadFactory() { // from class: okhttp3.internal.c.2
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z);
                return thread;
            }
        };
    }

    /* renamed from: a */
    public static String[] m8320a(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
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
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: b */
    public static boolean m8309b(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (!(strArr == null || strArr2 == null || strArr.length == 0 || strArr2.length == 0)) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static String m8317a(C20156v vVar, boolean z) {
        String str;
        if (vVar.m7692i().contains(C16737c.f52579I)) {
            str = "[" + vVar.m7692i() + "]";
        } else {
            str = vVar.m7692i();
        }
        if (!z && vVar.m7691j() == C20156v.m7721a(vVar.m7704c())) {
            return str;
        }
        return str + C16737c.f52579I + vVar.m7691j();
    }

    /* renamed from: a */
    public static boolean m8335a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* renamed from: a */
    public static int m8321a(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static String[] m8312a(String[] strArr, String str) {
        String[] strArr2 = new String[strArr.length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[strArr2.length - 1] = str;
        return strArr2;
    }

    /* renamed from: a */
    public static int m8332a(String str, int i, int i2) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: b */
    public static int m8310b(String str, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            char charAt = str.charAt(i3);
            if (!(charAt == '\t' || charAt == '\n' || charAt == '\f' || charAt == '\r' || charAt == ' ')) {
                return i3 + 1;
            }
        }
        return i;
    }

    /* renamed from: c */
    public static String m8305c(String str, int i, int i2) {
        int a = m8332a(str, i, i2);
        return str.substring(a, m8310b(str, a, i2));
    }

    /* renamed from: a */
    public static int m8330a(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static int m8331a(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static String m8333a(String str) {
        InetAddress inetAddress;
        if (str.contains(C16737c.f52579I)) {
            if (!str.startsWith("[") || !str.endsWith("]")) {
                inetAddress = m8303d(str, 0, str.length());
            } else {
                inetAddress = m8303d(str, 1, str.length() - 1);
            }
            if (inetAddress == null) {
                return null;
            }
            byte[] address = inetAddress.getAddress();
            if (address.length == 16) {
                return m8314a(address);
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + "'");
        }
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            if (m8304d(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static boolean m8304d(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127 || " #%/:?@[\\]".indexOf(charAt) != -1) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static int m8311b(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public static boolean m8306c(String str) {
        return f61692s.matcher(str).matches();
    }

    /* renamed from: a */
    public static String m8325a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: a */
    public static Charset m8316a(AbstractC20178e eVar, Charset charset) throws IOException {
        if (eVar.mo7360a(0L, f61682i)) {
            eVar.mo7338i(f61682i.size());
            return f61678e;
        } else if (eVar.mo7360a(0L, f61683j)) {
            eVar.mo7338i(f61683j.size());
            return f61687n;
        } else if (eVar.mo7360a(0L, f61684k)) {
            eVar.mo7338i(f61684k.size());
            return f61688o;
        } else if (eVar.mo7360a(0L, f61685l)) {
            eVar.mo7338i(f61685l.size());
            return f61689p;
        } else if (!eVar.mo7360a(0L, f61686m)) {
            return charset;
        } else {
            eVar.mo7338i(f61686m.size());
            return f61690q;
        }
    }

    /* renamed from: a */
    public static int m8328a(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException(str + " < 0");
        } else if (timeUnit != null) {
            long millis = timeUnit.toMillis(j);
            if (millis > 2147483647L) {
                throw new IllegalArgumentException(str + " too large.");
            } else if (millis != 0 || j <= 0) {
                return (int) millis;
            } else {
                throw new IllegalArgumentException(str + " too small.");
            }
        } else {
            throw new NullPointerException("unit == null");
        }
    }

    /* renamed from: a */
    public static AssertionError m8327a(String str, Exception exc) {
        AssertionError assertionError = new AssertionError(str);
        try {
            assertionError.initCause(exc);
        } catch (IllegalStateException unused) {
        }
        return assertionError;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007b, code lost:
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    @javax.annotation.Nullable
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.net.InetAddress m8303d(java.lang.String r10, int r11, int r12) {
        /*
            r0 = 16
            byte[] r0 = new byte[r0]
            r1 = -1
            r2 = 0
            r3 = 0
            r4 = -1
            r5 = -1
        L9:
            r6 = 0
            if (r11 >= r12) goto L7c
            int r7 = r0.length
            if (r3 != r7) goto L10
            return r6
        L10:
            int r7 = r11 + 2
            if (r7 > r12) goto L29
            r8 = 2
            java.lang.String r9 = "::"
            boolean r8 = r10.regionMatches(r11, r9, r2, r8)
            if (r8 == 0) goto L29
            if (r4 == r1) goto L20
            return r6
        L20:
            int r3 = r3 + 2
            if (r7 != r12) goto L26
            r4 = r3
            goto L7c
        L26:
            r4 = r3
            r5 = r7
            goto L4d
        L29:
            if (r3 == 0) goto L4c
            r7 = 1
            java.lang.String r8 = ":"
            boolean r8 = r10.regionMatches(r11, r8, r2, r7)
            if (r8 == 0) goto L37
            int r11 = r11 + 1
            goto L4c
        L37:
            java.lang.String r8 = "."
            boolean r11 = r10.regionMatches(r11, r8, r2, r7)
            if (r11 == 0) goto L4b
            int r11 = r3 + (-2)
            boolean r10 = m8329a(r10, r5, r12, r0, r11)
            if (r10 != 0) goto L48
            return r6
        L48:
            int r3 = r3 + 2
            goto L7c
        L4b:
            return r6
        L4c:
            r5 = r11
        L4d:
            r11 = r5
            r7 = 0
        L4f:
            if (r11 >= r12) goto L62
            char r8 = r10.charAt(r11)
            int r8 = m8338a(r8)
            if (r8 != r1) goto L5c
            goto L62
        L5c:
            int r7 = r7 << 4
            int r7 = r7 + r8
            int r11 = r11 + 1
            goto L4f
        L62:
            int r8 = r11 - r5
            if (r8 == 0) goto L7b
            r9 = 4
            if (r8 <= r9) goto L6a
            goto L7b
        L6a:
            int r6 = r3 + 1
            int r8 = r7 >>> 8
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = (byte) r8
            r0[r3] = r8
            int r3 = r6 + 1
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            r0[r6] = r7
            goto L9
        L7b:
            return r6
        L7c:
            int r10 = r0.length
            if (r3 == r10) goto L8f
            if (r4 != r1) goto L82
            return r6
        L82:
            int r10 = r0.length
            int r11 = r3 - r4
            int r10 = r10 - r11
            java.lang.System.arraycopy(r0, r4, r0, r10, r11)
            int r10 = r0.length
            int r10 = r10 - r3
            int r10 = r10 + r4
            java.util.Arrays.fill(r0, r4, r10, r2)
        L8f:
            java.net.InetAddress r10 = java.net.InetAddress.getByAddress(r0)     // Catch: java.net.UnknownHostException -> L94
            return r10
        L94:
            java.lang.AssertionError r10 = new java.lang.AssertionError
            r10.<init>()
            goto L9b
        L9a:
            throw r10
        L9b:
            goto L9a
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.C20026c.m8303d(java.lang.String, int, int):java.net.InetAddress");
    }

    /* renamed from: a */
    private static boolean m8329a(String str, int i, int i2, byte[] bArr, int i3) {
        int i4 = i3;
        while (i < i2) {
            if (i4 == bArr.length) {
                return false;
            }
            if (i4 != i3) {
                if (str.charAt(i) != '.') {
                    return false;
                }
                i++;
            }
            int i5 = i;
            int i6 = 0;
            while (i5 < i2) {
                char charAt = str.charAt(i5);
                if (charAt < '0' || charAt > '9') {
                    break;
                } else if ((i6 == 0 && i != i5) || (i6 = ((i6 * 10) + charAt) - 48) > 255) {
                    return false;
                } else {
                    i5++;
                }
            }
            if (i5 - i == 0) {
                return false;
            }
            i4++;
            bArr[i4] = (byte) i6;
            i = i5;
        }
        return i4 == i3 + 4;
    }

    /* renamed from: a */
    private static String m8314a(byte[] bArr) {
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        while (i2 < bArr.length) {
            int i5 = i2;
            while (i5 < 16 && bArr[i5] == 0 && bArr[i5 + 1] == 0) {
                i5 += 2;
            }
            int i6 = i5 - i2;
            if (i6 > i4 && i6 >= 4) {
                i3 = i2;
                i4 = i6;
            }
            i2 = i5 + 2;
        }
        C20173c cVar = new C20173c();
        while (i < bArr.length) {
            if (i == i3) {
                cVar.mo7371m(58);
                i += i4;
                if (i == 16) {
                    cVar.mo7371m(58);
                }
            } else {
                if (i > 0) {
                    cVar.mo7371m(58);
                }
                cVar.mo7369n(((bArr[i] & 255) << 8) | (bArr[i + 1] & 255));
                i += 2;
            }
        }
        return cVar.mo7328s();
    }

    /* renamed from: a */
    public static X509TrustManager m8339a() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
                return (X509TrustManager) trustManagers[0];
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException e) {
            throw m8327a("No System TLS", (Exception) e);
        }
    }

    /* renamed from: b */
    public static C20154u m8308b(List<C20077a> list) {
        C20154u.C20155a aVar = new C20154u.C20155a();
        for (C20077a aVar2 : list) {
            AbstractC20008a.f61594a.mo7558a(aVar, aVar2.f61880l.utf8(), aVar2.f61881m.utf8());
        }
        return aVar.m7735a();
    }
}
