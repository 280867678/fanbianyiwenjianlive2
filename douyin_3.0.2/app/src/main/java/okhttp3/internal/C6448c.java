package okhttp3.internal;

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
import okhttp3.C6512u;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.Header;
import okio.AbstractC6539x;
import okio.BufferedSource;
import okio.ByteString;
import okio.C6525c;

/* compiled from: Util.java */
/* renamed from: okhttp3.internal.c */
/* loaded from: classes2.dex */
public final class C6448c {

    /* renamed from: r */
    private static final Method f33244r;

    /* renamed from: s */
    private static final Pattern f33245s;

    /* renamed from: a */
    public static final byte[] f33227a = new byte[0];

    /* renamed from: b */
    public static final String[] f33228b = new String[0];

    /* renamed from: c */
    public static final ResponseBody f33229c = ResponseBody.m1815a((MediaType) null, f33227a);

    /* renamed from: d */
    public static final RequestBody f33230d = RequestBody.m1859a((MediaType) null, f33227a);

    /* renamed from: i */
    private static final ByteString f33235i = ByteString.decodeHex("efbbbf");

    /* renamed from: j */
    private static final ByteString f33236j = ByteString.decodeHex("feff");

    /* renamed from: k */
    private static final ByteString f33237k = ByteString.decodeHex("fffe");

    /* renamed from: l */
    private static final ByteString f33238l = ByteString.decodeHex("0000ffff");

    /* renamed from: m */
    private static final ByteString f33239m = ByteString.decodeHex("ffff0000");

    /* renamed from: e */
    public static final Charset f33231e = Charset.forName("UTF-8");

    /* renamed from: f */
    public static final Charset f33232f = Charset.forName("ISO-8859-1");

    /* renamed from: n */
    private static final Charset f33240n = Charset.forName("UTF-16BE");

    /* renamed from: o */
    private static final Charset f33241o = Charset.forName("UTF-16LE");

    /* renamed from: p */
    private static final Charset f33242p = Charset.forName("UTF-32BE");

    /* renamed from: q */
    private static final Charset f33243q = Charset.forName("UTF-32LE");

    /* renamed from: g */
    public static final TimeZone f33233g = TimeZone.getTimeZone("GMT");

    /* renamed from: h */
    public static final Comparator<String> f33234h = new Comparator<String>() { // from class: okhttp3.internal.c.1
        /* renamed from: a */
        public int compare(String str, String str2) {
            return str.compareTo(str2);
        }
    };

    /* renamed from: a */
    public static int m1643a(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return (c - 'a') + 10;
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return (c - 'A') + 10;
    }

    static {
        Method method = null;
        try {
            method = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
        }
        f33244r = method;
        f33245s = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    /* renamed from: a */
    public static void m1629a(Throwable th, Throwable th2) {
        Method method = f33244r;
        if (method != null) {
            try {
                method.invoke(th, th2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    private C6448c() {
    }

    /* renamed from: a */
    public static void m1642a(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: a */
    public static boolean m1639a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public static void m1641a(Closeable closeable) {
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
    public static void m1627a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!m1640a(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m1628a(ServerSocket serverSocket) {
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
    public static boolean m1620a(AbstractC6539x xVar, int i, TimeUnit timeUnit) {
        try {
            return m1612b(xVar, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m1612b(AbstractC6539x xVar, int i, TimeUnit timeUnit) throws IOException {
        long nanoTime = System.nanoTime();
        long d = xVar.mo614a().at_() ? xVar.mo614a().mo610d() - nanoTime : Long.MAX_VALUE;
        xVar.mo614a().mo608a(Math.min(d, timeUnit.toNanos(i)) + nanoTime);
        try {
            C6525c cVar = new C6525c();
            while (xVar.mo613a(cVar, 8192L) != -1) {
                cVar.m753y();
            }
            if (d == Long.MAX_VALUE) {
                xVar.mo614a().mo609f();
            } else {
                xVar.mo614a().mo608a(nanoTime + d);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (d == Long.MAX_VALUE) {
                xVar.mo614a().mo609f();
            } else {
                xVar.mo614a().mo608a(nanoTime + d);
            }
            return false;
        } catch (Throwable th) {
            if (d == Long.MAX_VALUE) {
                xVar.mo614a().mo609f();
            } else {
                xVar.mo614a().mo608a(nanoTime + d);
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static <T> List<T> m1624a(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    /* renamed from: a */
    public static <K, V> Map<K, V> m1623a(Map<K, V> map) {
        if (map.isEmpty()) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    /* renamed from: a */
    public static <T> List<T> m1618a(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    /* renamed from: a */
    public static ThreadFactory m1631a(final String str, final boolean z) {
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
    public static String[] m1625a(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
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
    public static boolean m1614b(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length == 0 || strArr2.length == 0) {
            return false;
        }
        for (String str : strArr) {
            for (String str2 : strArr2) {
                if (comparator.compare(str, str2) == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public static String m1622a(HttpUrl vVar, boolean z) {
        String str;
        if (vVar.m1007i().contains(":")) {
            str = "[" + vVar.m1007i() + "]";
        } else {
            str = vVar.m1007i();
        }
        if (!z && vVar.m1006j() == HttpUrl.m1036a(vVar.m1019c())) {
            return str;
        }
        return str + ":" + vVar.m1006j();
    }

    /* renamed from: a */
    public static boolean m1640a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* renamed from: a */
    public static int m1626a(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static String[] m1617a(String[] strArr, String str) {
        String[] strArr2 = new String[strArr.length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[strArr2.length - 1] = str;
        return strArr2;
    }

    /* renamed from: a */
    public static int m1637a(String str, int i, int i2) {
        while (i < i2) {
            switch (str.charAt(i)) {
                case '\t':
                case '\n':
                case '\f':
                case '\r':
                case ' ':
                    i++;
                default:
                    return i;
            }
        }
        return i2;
    }

    /* renamed from: b */
    public static int m1615b(String str, int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            switch (str.charAt(i3)) {
                case '\t':
                case '\n':
                case '\f':
                case '\r':
                case ' ':
                default:
                    return i3 + 1;
            }
        }
        return i;
    }

    /* renamed from: c */
    public static String m1610c(String str, int i, int i2) {
        int a = m1637a(str, i, i2);
        return str.substring(a, m1615b(str, a, i2));
    }

    /* renamed from: a */
    public static int m1635a(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static int m1636a(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* renamed from: a */
    public static String m1638a(String str) {
        InetAddress inetAddress;
        if (str.contains(":")) {
            if (!str.startsWith("[") || !str.endsWith("]")) {
                inetAddress = m1608d(str, 0, str.length());
            } else {
                inetAddress = m1608d(str, 1, str.length() - 1);
            }
            if (inetAddress == null) {
                return null;
            }
            byte[] address = inetAddress.getAddress();
            if (address.length == 16) {
                return m1619a(address);
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + "'");
        }
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            if (m1609d(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static boolean m1609d(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt <= 31 || charAt >= 127 || " #%/:?@[\\]".indexOf(charAt) != -1) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static int m1616b(String str) {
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
    public static boolean m1611c(String str) {
        return f33245s.matcher(str).matches();
    }

    /* renamed from: a */
    public static String m1630a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: a */
    public static Charset m1621a(BufferedSource eVar, Charset charset) throws IOException {
        if (eVar.mo666a(0L, f33235i)) {
            eVar.mo645i(f33235i.size());
            return f33231e;
        } else if (eVar.mo666a(0L, f33236j)) {
            eVar.mo645i(f33236j.size());
            return f33240n;
        } else if (eVar.mo666a(0L, f33237k)) {
            eVar.mo645i(f33237k.size());
            return f33241o;
        } else if (eVar.mo666a(0L, f33238l)) {
            eVar.mo645i(f33238l.size());
            return f33242p;
        } else if (!eVar.mo666a(0L, f33239m)) {
            return charset;
        } else {
            eVar.mo645i(f33239m.size());
            return f33243q;
        }
    }

    /* renamed from: a */
    public static int m1633a(String str, long j, TimeUnit timeUnit) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException(str + " < 0");
        } else if (timeUnit != null) {
            long millis = timeUnit.toMillis(j);
            if (millis > 2147483647L) {
                throw new IllegalArgumentException(str + " too large.");
            } else if (millis != 0 || i <= 0) {
                return (int) millis;
            } else {
                throw new IllegalArgumentException(str + " too small.");
            }
        } else {
            throw new NullPointerException("unit == null");
        }
    }

    /* renamed from: a */
    public static AssertionError m1632a(String str, Exception exc) {
        AssertionError assertionError = new AssertionError(str);
        try {
            assertionError.initCause(exc);
        } catch (IllegalStateException unused) {
        }
        return assertionError;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0052  */
    @javax.annotation.Nullable
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.net.InetAddress m1608d(java.lang.String r10, int r11, int r12) {
        /*
            r0 = 16
            byte[] r0 = new byte[r0]
            r1 = -1
            r2 = 0
            r3 = 0
            r4 = -1
            r5 = -1
        L_0x0009:
            r6 = 0
            if (r11 >= r12) goto L_0x007d
            int r7 = r0.length
            if (r3 != r7) goto L_0x0010
            return r6
        L_0x0010:
            int r7 = r11 + 2
            if (r7 > r12) goto L_0x0029
            java.lang.String r8 = "::"
            r9 = 2
            boolean r8 = r10.regionMatches(r11, r8, r2, r9)
            if (r8 == 0) goto L_0x0029
            if (r4 == r1) goto L_0x0020
            return r6
        L_0x0020:
            int r3 = r3 + 2
            if (r7 != r12) goto L_0x0026
            r4 = r3
            goto L_0x007d
        L_0x0026:
            r4 = r3
            r5 = r7
            goto L_0x004e
        L_0x0029:
            if (r3 == 0) goto L_0x004d
            java.lang.String r7 = ":"
            r8 = 1
            boolean r7 = r10.regionMatches(r11, r7, r2, r8)
            if (r7 == 0) goto L_0x0038
            int r11 = r11 + 1
            r5 = r11
            goto L_0x004e
        L_0x0038:
            java.lang.String r7 = "."
            boolean r11 = r10.regionMatches(r11, r7, r2, r8)
            if (r11 == 0) goto L_0x004c
            int r11 = r3 + (-2)
            boolean r10 = m1634a(r10, r5, r12, r0, r11)
            if (r10 != 0) goto L_0x0049
            return r6
        L_0x0049:
            int r3 = r3 + 2
            goto L_0x007d
        L_0x004c:
            return r6
        L_0x004d:
            r5 = r11
        L_0x004e:
            r11 = r5
            r7 = 0
        L_0x0050:
            if (r11 >= r12) goto L_0x0063
            char r8 = r10.charAt(r11)
            int r8 = m1643a(r8)
            if (r8 != r1) goto L_0x005d
            goto L_0x0063
        L_0x005d:
            int r7 = r7 << 4
            int r7 = r7 + r8
            int r11 = r11 + 1
            goto L_0x0050
        L_0x0063:
            int r8 = r11 - r5
            if (r8 == 0) goto L_0x007c
            r9 = 4
            if (r8 <= r9) goto L_0x006b
            goto L_0x007c
        L_0x006b:
            int r6 = r3 + 1
            int r8 = r7 >>> 8
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = (byte) r8
            r0[r3] = r8
            int r3 = r6 + 1
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            r0[r6] = r7
            goto L_0x0009
        L_0x007c:
            return r6
        L_0x007d:
            int r10 = r0.length
            if (r3 == r10) goto L_0x0090
            if (r4 != r1) goto L_0x0083
            return r6
        L_0x0083:
            int r10 = r0.length
            int r11 = r3 - r4
            int r10 = r10 - r11
            java.lang.System.arraycopy(r0, r4, r0, r10, r11)
            int r10 = r0.length
            int r10 = r10 - r3
            int r10 = r10 + r4
            java.util.Arrays.fill(r0, r4, r10, r2)
        L_0x0090:
            java.net.InetAddress r10 = java.net.InetAddress.getByAddress(r0)     // Catch: UnknownHostException -> 0x0095
            return r10
        L_0x0095:
            java.lang.AssertionError r10 = new java.lang.AssertionError
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.C6448c.m1608d(java.lang.String, int, int):java.net.InetAddress");
    }

    /* renamed from: a */
    private static boolean m1634a(String str, int i, int i2, byte[] bArr, int i3) {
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
    private static String m1619a(byte[] bArr) {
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
        C6525c cVar = new C6525c();
        while (i < bArr.length) {
            if (i == i3) {
                cVar.mo677m(58);
                i += i4;
                if (i == 16) {
                    cVar.mo677m(58);
                }
            } else {
                if (i > 0) {
                    cVar.mo677m(58);
                }
                cVar.mo675n(((bArr[i] & 255) << 8) | (bArr[i + 1] & 255));
                i += 2;
            }
        }
        return cVar.mo634t();
    }

    /* renamed from: a */
    public static X509TrustManager m1644a() {
        try {
            TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance.init((KeyStore) null);
            TrustManager[] trustManagers = instance.getTrustManagers();
            if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
                return (X509TrustManager) trustManagers[0];
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException e) {
            throw m1632a("No System TLS", (Exception) e);
        }
    }

    /* renamed from: b */
    public static C6512u m1613b(List<Header> list) {
        C6512u.C6513a aVar = new C6512u.C6513a();
        for (Header aVar2 : list) {
            Internal.f33127a.mo870a(aVar, aVar2.f33426l.utf8(), aVar2.f33427m.utf8());
        }
        return aVar.m1050a();
    }
}
