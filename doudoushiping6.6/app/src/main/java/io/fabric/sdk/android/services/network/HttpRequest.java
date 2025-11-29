package io.fabric.sdk.android.services.network;

import com.amazonaws.services.p092s3.Headers;
import com.fasterxml.jackson.core.C4781d;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import kotlin.text.C19749ac;
import org.slf4j.Marker;

/* loaded from: classes.dex */
public class HttpRequest {

    /* renamed from: A */
    public static final String f56061A = "POST";

    /* renamed from: B */
    public static final String f56062B = "PUT";

    /* renamed from: C */
    public static final String f56063C = "TRACE";

    /* renamed from: D */
    public static final String f56064D = "charset";

    /* renamed from: F */
    private static final String f56065F = "00content0boundary00";

    /* renamed from: G */
    private static final String f56066G = "multipart/form-data; boundary=00content0boundary00";

    /* renamed from: H */
    private static final String f56067H = "\r\n";

    /* renamed from: I */
    private static final String[] f56068I = new String[0];

    /* renamed from: J */
    private static AbstractC17683c f56069J = AbstractC17683c.f56132a;

    /* renamed from: a */
    public static final String f56070a = "UTF-8";

    /* renamed from: b */
    public static final String f56071b = "application/x-www-form-urlencoded";

    /* renamed from: c */
    public static final String f56072c = "application/json";

    /* renamed from: d */
    public static final String f56073d = "gzip";

    /* renamed from: e */
    public static final String f56074e = "Accept";

    /* renamed from: f */
    public static final String f56075f = "Accept-Charset";

    /* renamed from: g */
    public static final String f56076g = "Accept-Encoding";

    /* renamed from: h */
    public static final String f56077h = "Authorization";

    /* renamed from: i */
    public static final String f56078i = "Cache-Control";

    /* renamed from: j */
    public static final String f56079j = "Content-Encoding";

    /* renamed from: k */
    public static final String f56080k = "Content-Length";

    /* renamed from: l */
    public static final String f56081l = "Content-Type";

    /* renamed from: m */
    public static final String f56082m = "Date";

    /* renamed from: n */
    public static final String f56083n = "ETag";

    /* renamed from: o */
    public static final String f56084o = "Expires";

    /* renamed from: p */
    public static final String f56085p = "If-None-Match";

    /* renamed from: q */
    public static final String f56086q = "Last-Modified";

    /* renamed from: r */
    public static final String f56087r = "Location";

    /* renamed from: s */
    public static final String f56088s = "Proxy-Authorization";

    /* renamed from: t */
    public static final String f56089t = "Referer";

    /* renamed from: u */
    public static final String f56090u = "Server";

    /* renamed from: v */
    public static final String f56091v = "User-Agent";

    /* renamed from: w */
    public static final String f56092w = "DELETE";

    /* renamed from: x */
    public static final String f56093x = "GET";

    /* renamed from: y */
    public static final String f56094y = "HEAD";

    /* renamed from: z */
    public static final String f56095z = "OPTIONS";

    /* renamed from: E */
    public final URL f56096E;

    /* renamed from: L */
    private final String f56098L;

    /* renamed from: M */
    private C17687f f56099M;

    /* renamed from: N */
    private boolean f56100N;

    /* renamed from: O */
    private boolean f56101O;

    /* renamed from: S */
    private String f56105S;

    /* renamed from: T */
    private int f56106T;

    /* renamed from: K */
    private HttpURLConnection f56097K = null;

    /* renamed from: P */
    private boolean f56102P = true;

    /* renamed from: Q */
    private boolean f56103Q = false;

    /* renamed from: R */
    private int f56104R = 8192;

    /* renamed from: io.fabric.sdk.android.services.network.HttpRequest$c */
    /* loaded from: classes.dex */
    public interface AbstractC17683c {

        /* renamed from: a */
        public static final AbstractC17683c f56132a = new AbstractC17683c() { // from class: io.fabric.sdk.android.services.network.HttpRequest.c.1
            @Override // io.fabric.sdk.android.services.network.HttpRequest.AbstractC17683c
            /* renamed from: a */
            public HttpURLConnection mo17510a(URL url) throws IOException {
                return (HttpURLConnection) url.openConnection();
            }

            @Override // io.fabric.sdk.android.services.network.HttpRequest.AbstractC17683c
            /* renamed from: a */
            public HttpURLConnection mo17509a(URL url, Proxy proxy) throws IOException {
                return (HttpURLConnection) url.openConnection(proxy);
            }
        };

        /* renamed from: a */
        HttpURLConnection mo17510a(URL url) throws IOException;

        /* renamed from: a */
        HttpURLConnection mo17509a(URL url, Proxy proxy) throws IOException;
    }

    /* renamed from: N */
    public HttpRequest m17668N() throws HttpRequestException {
        return this;
    }

    /* renamed from: O */
    public HttpRequest m17667O() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public static String m17528v(String str) {
        return (str == null || str.length() <= 0) ? "UTF-8" : str;
    }

    /* renamed from: a */
    private static StringBuilder m17628a(String str, StringBuilder sb) {
        if (str.indexOf(58) + 2 == str.lastIndexOf(47)) {
            sb.append(C4781d.f14060a);
        }
        return sb;
    }

    /* renamed from: b */
    private static StringBuilder m17605b(String str, StringBuilder sb) {
        int indexOf = str.indexOf(63);
        int length = sb.length() - 1;
        if (indexOf == -1) {
            sb.append('?');
        } else if (indexOf < length && str.charAt(length) != '&') {
            sb.append(C19749ac.f60353c);
        }
        return sb;
    }

    /* renamed from: a */
    public static void m17659a(AbstractC17683c cVar) {
        if (cVar == null) {
            f56069J = AbstractC17683c.f56132a;
        } else {
            f56069J = cVar;
        }
    }

    /* renamed from: io.fabric.sdk.android.services.network.HttpRequest$a */
    /* loaded from: classes.dex */
    public static class C17681a {

        /* renamed from: a */
        private static final byte f56127a = 61;

        /* renamed from: b */
        private static final String f56128b = "US-ASCII";

        /* renamed from: c */
        private static final byte[] f56129c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        private C17681a() {
        }

        /* renamed from: a */
        private static byte[] m17512a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
            byte[] bArr3 = f56129c;
            int i4 = 0;
            int i5 = (i2 > 0 ? (bArr[i] << 24) >>> 8 : 0) | (i2 > 1 ? (bArr[i + 1] << 24) >>> 16 : 0);
            if (i2 > 2) {
                i4 = (bArr[i + 2] << 24) >>> 24;
            }
            int i6 = i5 | i4;
            if (i2 == 1) {
                bArr2[i3] = bArr3[i6 >>> 18];
                bArr2[i3 + 1] = bArr3[(i6 >>> 12) & 63];
                bArr2[i3 + 2] = f56127a;
                bArr2[i3 + 3] = f56127a;
                return bArr2;
            } else if (i2 == 2) {
                bArr2[i3] = bArr3[i6 >>> 18];
                bArr2[i3 + 1] = bArr3[(i6 >>> 12) & 63];
                bArr2[i3 + 2] = bArr3[(i6 >>> 6) & 63];
                bArr2[i3 + 3] = f56127a;
                return bArr2;
            } else if (i2 != 3) {
                return bArr2;
            } else {
                bArr2[i3] = bArr3[i6 >>> 18];
                bArr2[i3 + 1] = bArr3[(i6 >>> 12) & 63];
                bArr2[i3 + 2] = bArr3[(i6 >>> 6) & 63];
                bArr2[i3 + 3] = bArr3[i6 & 63];
                return bArr2;
            }
        }

        /* renamed from: a */
        public static String m17515a(String str) {
            byte[] bArr;
            try {
                bArr = str.getBytes("US-ASCII");
            } catch (UnsupportedEncodingException unused) {
                bArr = str.getBytes();
            }
            return m17514a(bArr);
        }

        /* renamed from: a */
        public static String m17514a(byte[] bArr) {
            return m17513a(bArr, 0, bArr.length);
        }

        /* renamed from: a */
        public static String m17513a(byte[] bArr, int i, int i2) {
            byte[] b = m17511b(bArr, i, i2);
            try {
                return new String(b, "US-ASCII");
            } catch (UnsupportedEncodingException unused) {
                return new String(b);
            }
        }

        /* renamed from: b */
        public static byte[] m17511b(byte[] bArr, int i, int i2) {
            if (bArr == null) {
                throw new NullPointerException("Cannot serialize a null array.");
            } else if (i < 0) {
                throw new IllegalArgumentException("Cannot have negative offset: " + i);
            } else if (i2 < 0) {
                throw new IllegalArgumentException("Cannot have length offset: " + i2);
            } else if (i + i2 <= bArr.length) {
                int i3 = 4;
                int i4 = (i2 / 3) * 4;
                if (i2 % 3 <= 0) {
                    i3 = 0;
                }
                byte[] bArr2 = new byte[i4 + i3];
                int i5 = i2 - 2;
                int i6 = 0;
                int i7 = 0;
                while (i6 < i5) {
                    m17512a(bArr, i6 + i, 3, bArr2, i7);
                    i6 += 3;
                    i7 += 4;
                }
                if (i6 < i2) {
                    m17512a(bArr, i + i6, i2 - i6, bArr2, i7);
                    i7 += 4;
                }
                if (i7 > bArr2.length - 1) {
                    return bArr2;
                }
                byte[] bArr3 = new byte[i7];
                System.arraycopy(bArr2, 0, bArr3, 0, i7);
                return bArr3;
            } else {
                throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Cannot have offset of %d and length of %d with array of length %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(bArr.length)));
            }
        }
    }

    /* loaded from: classes.dex */
    public static class HttpRequestException extends RuntimeException {
        private static final long serialVersionUID = -1170466989781746231L;

        protected HttpRequestException(IOException iOException) {
            super(iOException);
        }

        @Override // java.lang.Throwable
        public IOException getCause() {
            return (IOException) super.getCause();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: io.fabric.sdk.android.services.network.HttpRequest$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractCallableC17686e<V> implements Callable<V> {
        /* renamed from: b */
        protected abstract V mo17508b() throws HttpRequestException, IOException;

        /* renamed from: c */
        protected abstract void mo17507c() throws IOException;

        protected AbstractCallableC17686e() {
        }

        @Override // java.util.concurrent.Callable
        public V call() throws HttpRequestException {
            Throwable th;
            boolean z = true;
            try {
                try {
                    V b = mo17508b();
                    try {
                        mo17507c();
                        return b;
                    } catch (IOException e) {
                        throw new HttpRequestException(e);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        mo17507c();
                    } catch (IOException e2) {
                        if (!z) {
                            throw new HttpRequestException(e2);
                        }
                    }
                    throw th;
                }
            } catch (HttpRequestException e3) {
                throw e3;
            } catch (IOException e4) {
                throw new HttpRequestException(e4);
            } catch (Throwable th3) {
                th = th3;
                z = false;
                mo17507c();
                throw th;
            }
        }
    }

    /* renamed from: io.fabric.sdk.android.services.network.HttpRequest$b */
    /* loaded from: classes.dex */
    protected static abstract class AbstractC17682b<V> extends AbstractCallableC17686e<V> {

        /* renamed from: a */
        private final Closeable f56130a;

        /* renamed from: b */
        private final boolean f56131b;

        protected AbstractC17682b(Closeable closeable, boolean z) {
            this.f56130a = closeable;
            this.f56131b = z;
        }

        @Override // io.fabric.sdk.android.services.network.HttpRequest.AbstractCallableC17686e
        /* renamed from: c */
        protected void mo17507c() throws IOException {
            Closeable closeable = this.f56130a;
            if (closeable instanceof Flushable) {
                ((Flushable) closeable).flush();
            }
            if (this.f56131b) {
                try {
                    this.f56130a.close();
                } catch (IOException unused) {
                }
            } else {
                this.f56130a.close();
            }
        }
    }

    /* renamed from: io.fabric.sdk.android.services.network.HttpRequest$d */
    /* loaded from: classes.dex */
    protected static abstract class AbstractC17685d<V> extends AbstractCallableC17686e<V> {

        /* renamed from: a */
        private final Flushable f56133a;

        protected AbstractC17685d(Flushable flushable) {
            this.f56133a = flushable;
        }

        @Override // io.fabric.sdk.android.services.network.HttpRequest.AbstractCallableC17686e
        /* renamed from: c */
        protected void mo17507c() throws IOException {
            this.f56133a.flush();
        }
    }

    /* renamed from: io.fabric.sdk.android.services.network.HttpRequest$f */
    /* loaded from: classes.dex */
    public static class C17687f extends BufferedOutputStream {

        /* renamed from: a */
        private final CharsetEncoder f56134a;

        public C17687f(OutputStream outputStream, String str, int i) {
            super(outputStream, i);
            this.f56134a = Charset.forName(HttpRequest.m17528v(str)).newEncoder();
        }

        /* renamed from: a */
        public C17687f m17505a(String str) throws IOException {
            ByteBuffer encode = this.f56134a.encode(CharBuffer.wrap(str));
            super.write(encode.array(), 0, encode.limit());
            return this;
        }
    }

    /* renamed from: a */
    public static String m17648a(CharSequence charSequence) throws HttpRequestException {
        int port;
        int i;
        try {
            URL url = new URL(charSequence.toString());
            String host = url.getHost();
            if (url.getPort() != -1) {
                host = host + ':' + Integer.toString(port);
            }
            try {
                String aSCIIString = new URI(url.getProtocol(), host, url.getPath(), url.getQuery(), null).toASCIIString();
                int indexOf = aSCIIString.indexOf(63);
                if (indexOf <= 0 || (i = indexOf + 1) >= aSCIIString.length()) {
                    return aSCIIString;
                }
                return aSCIIString.substring(0, i) + aSCIIString.substring(i).replace(Marker.ANY_NON_NULL_MARKER, "%2B");
            } catch (URISyntaxException e) {
                IOException iOException = new IOException("Parsing URI failed");
                iOException.initCause(e);
                throw new HttpRequestException(iOException);
            }
        } catch (IOException e2) {
            throw new HttpRequestException(e2);
        }
    }

    /* renamed from: a */
    public static String m17647a(CharSequence charSequence, Map<?, ?> map) {
        String charSequence2 = charSequence.toString();
        if (map == null || map.isEmpty()) {
            return charSequence2;
        }
        StringBuilder sb = new StringBuilder(charSequence2);
        m17628a(charSequence2, sb);
        m17605b(charSequence2, sb);
        Iterator<Map.Entry<?, ?>> it2 = map.entrySet().iterator();
        Map.Entry<?, ?> next = it2.next();
        sb.append(next.getKey().toString());
        sb.append('=');
        Object value = next.getValue();
        if (value != null) {
            sb.append(value);
        }
        while (it2.hasNext()) {
            sb.append(C19749ac.f60353c);
            Map.Entry<?, ?> next2 = it2.next();
            sb.append(next2.getKey().toString());
            sb.append('=');
            Object value2 = next2.getValue();
            if (value2 != null) {
                sb.append(value2);
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m17644a(CharSequence charSequence, Object... objArr) {
        String charSequence2 = charSequence.toString();
        if (objArr == null || objArr.length == 0) {
            return charSequence2;
        }
        if (objArr.length % 2 == 0) {
            StringBuilder sb = new StringBuilder(charSequence2);
            m17628a(charSequence2, sb);
            m17605b(charSequence2, sb);
            sb.append(objArr[0]);
            sb.append('=');
            Object obj = objArr[1];
            if (obj != null) {
                sb.append(obj);
            }
            for (int i = 2; i < objArr.length; i += 2) {
                sb.append(C19749ac.f60353c);
                sb.append(objArr[i]);
                sb.append('=');
                Object obj2 = objArr[i + 1];
                if (obj2 != null) {
                    sb.append(obj2);
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("Must specify an even number of parameter names/values");
    }

    /* renamed from: b */
    public static HttpRequest m17613b(CharSequence charSequence) throws HttpRequestException {
        return new HttpRequest(charSequence, "GET");
    }

    /* renamed from: a */
    public static HttpRequest m17627a(URL url) throws HttpRequestException {
        return new HttpRequest(url, "GET");
    }

    /* renamed from: a */
    public static HttpRequest m17646a(CharSequence charSequence, Map<?, ?> map, boolean z) {
        String a = m17647a(charSequence, map);
        if (z) {
            a = m17648a((CharSequence) a);
        }
        return m17613b((CharSequence) a);
    }

    /* renamed from: a */
    public static HttpRequest m17645a(CharSequence charSequence, boolean z, Object... objArr) {
        String a = m17644a(charSequence, objArr);
        if (z) {
            a = m17648a((CharSequence) a);
        }
        return m17613b((CharSequence) a);
    }

    /* renamed from: c */
    public static HttpRequest m17598c(CharSequence charSequence) throws HttpRequestException {
        return new HttpRequest(charSequence, "POST");
    }

    /* renamed from: b */
    public static HttpRequest m17604b(URL url) throws HttpRequestException {
        return new HttpRequest(url, "POST");
    }

    /* renamed from: b */
    public static HttpRequest m17612b(CharSequence charSequence, Map<?, ?> map, boolean z) {
        String a = m17647a(charSequence, map);
        if (z) {
            a = m17648a((CharSequence) a);
        }
        return m17598c((CharSequence) a);
    }

    /* renamed from: b */
    public static HttpRequest m17611b(CharSequence charSequence, boolean z, Object... objArr) {
        String a = m17644a(charSequence, objArr);
        if (z) {
            a = m17648a((CharSequence) a);
        }
        return m17598c((CharSequence) a);
    }

    /* renamed from: d */
    public static HttpRequest m17589d(CharSequence charSequence) throws HttpRequestException {
        return new HttpRequest(charSequence, "PUT");
    }

    /* renamed from: c */
    public static HttpRequest m17593c(URL url) throws HttpRequestException {
        return new HttpRequest(url, "PUT");
    }

    /* renamed from: c */
    public static HttpRequest m17597c(CharSequence charSequence, Map<?, ?> map, boolean z) {
        String a = m17647a(charSequence, map);
        if (z) {
            a = m17648a((CharSequence) a);
        }
        return m17589d((CharSequence) a);
    }

    /* renamed from: c */
    public static HttpRequest m17596c(CharSequence charSequence, boolean z, Object... objArr) {
        String a = m17644a(charSequence, objArr);
        if (z) {
            a = m17648a((CharSequence) a);
        }
        return m17589d((CharSequence) a);
    }

    /* renamed from: e */
    public static HttpRequest m17580e(CharSequence charSequence) throws HttpRequestException {
        return new HttpRequest(charSequence, "DELETE");
    }

    /* renamed from: d */
    public static HttpRequest m17584d(URL url) throws HttpRequestException {
        return new HttpRequest(url, "DELETE");
    }

    /* renamed from: d */
    public static HttpRequest m17588d(CharSequence charSequence, Map<?, ?> map, boolean z) {
        String a = m17647a(charSequence, map);
        if (z) {
            a = m17648a((CharSequence) a);
        }
        return m17580e((CharSequence) a);
    }

    /* renamed from: d */
    public static HttpRequest m17587d(CharSequence charSequence, boolean z, Object... objArr) {
        String a = m17644a(charSequence, objArr);
        if (z) {
            a = m17648a((CharSequence) a);
        }
        return m17580e((CharSequence) a);
    }

    /* renamed from: f */
    public static HttpRequest m17571f(CharSequence charSequence) throws HttpRequestException {
        return new HttpRequest(charSequence, "HEAD");
    }

    /* renamed from: e */
    public static HttpRequest m17575e(URL url) throws HttpRequestException {
        return new HttpRequest(url, "HEAD");
    }

    /* renamed from: e */
    public static HttpRequest m17579e(CharSequence charSequence, Map<?, ?> map, boolean z) {
        String a = m17647a(charSequence, map);
        if (z) {
            a = m17648a((CharSequence) a);
        }
        return m17571f((CharSequence) a);
    }

    /* renamed from: e */
    public static HttpRequest m17578e(CharSequence charSequence, boolean z, Object... objArr) {
        String a = m17644a(charSequence, objArr);
        if (z) {
            a = m17648a((CharSequence) a);
        }
        return m17571f((CharSequence) a);
    }

    /* renamed from: g */
    public static HttpRequest m17566g(CharSequence charSequence) throws HttpRequestException {
        return new HttpRequest(charSequence, "OPTIONS");
    }

    /* renamed from: f */
    public static HttpRequest m17568f(URL url) throws HttpRequestException {
        return new HttpRequest(url, "OPTIONS");
    }

    /* renamed from: h */
    public static HttpRequest m17561h(CharSequence charSequence) throws HttpRequestException {
        return new HttpRequest(charSequence, "TRACE");
    }

    /* renamed from: g */
    public static HttpRequest m17563g(URL url) throws HttpRequestException {
        return new HttpRequest(url, "TRACE");
    }

    /* renamed from: a */
    public static void m17619a(boolean z) {
        m17552j("http.keepAlive", Boolean.toString(z));
    }

    /* renamed from: a */
    public static void m17641a(String str) {
        m17552j("http.proxyHost", str);
        m17552j("https.proxyHost", str);
    }

    /* renamed from: a */
    public static void m17661a(int i) {
        String num = Integer.toString(i);
        m17552j("http.proxyPort", num);
        m17552j("https.proxyPort", num);
    }

    /* renamed from: a */
    public static void m17617a(String... strArr) {
        if (strArr == null || strArr.length <= 0) {
            m17552j("http.nonProxyHosts", null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        int length = strArr.length - 1;
        for (int i = 0; i < length; i++) {
            sb.append(strArr[i]);
            sb.append('|');
        }
        sb.append(strArr[length]);
        m17552j("http.nonProxyHosts", sb.toString());
    }

    /* renamed from: j */
    private static String m17552j(final String str, final String str2) {
        PrivilegedAction<String> privilegedAction;
        if (str2 != null) {
            privilegedAction = new PrivilegedAction<String>() { // from class: io.fabric.sdk.android.services.network.HttpRequest.1
                /* renamed from: a */
                public String run() {
                    return System.setProperty(str, str2);
                }
            };
        } else {
            privilegedAction = new PrivilegedAction<String>() { // from class: io.fabric.sdk.android.services.network.HttpRequest.2
                /* renamed from: a */
                public String run() {
                    return System.clearProperty(str);
                }
            };
        }
        return (String) AccessController.doPrivileged(privilegedAction);
    }

    public HttpRequest(CharSequence charSequence, String str) throws HttpRequestException {
        try {
            this.f56096E = new URL(charSequence.toString());
            this.f56098L = str;
        } catch (MalformedURLException e) {
            throw new HttpRequestException(e);
        }
    }

    public HttpRequest(URL url, String str) throws HttpRequestException {
        this.f56096E = url;
        this.f56098L = str;
    }

    /* renamed from: R */
    private Proxy m17664R() {
        return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f56105S, this.f56106T));
    }

    /* renamed from: S */
    private HttpURLConnection m17663S() {
        HttpURLConnection httpURLConnection;
        try {
            if (this.f56105S != null) {
                httpURLConnection = f56069J.mo17509a(this.f56096E, m17664R());
            } else {
                httpURLConnection = f56069J.mo17510a(this.f56096E);
            }
            httpURLConnection.setRequestMethod(this.f56098L);
            return httpURLConnection;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public String toString() {
        return m17665Q() + ' ' + m17666P();
    }

    /* renamed from: a */
    public HttpURLConnection m17662a() {
        if (this.f56097K == null) {
            this.f56097K = m17663S();
        }
        return this.f56097K;
    }

    /* renamed from: b */
    public HttpRequest m17601b(boolean z) {
        this.f56102P = z;
        return this;
    }

    /* renamed from: b */
    public boolean m17616b() {
        return this.f56102P;
    }

    /* renamed from: c */
    public int m17600c() throws HttpRequestException {
        try {
            m17673I();
            return m17662a().getResponseCode();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public HttpRequest m17622a(AtomicInteger atomicInteger) throws HttpRequestException {
        atomicInteger.set(m17600c());
        return this;
    }

    /* renamed from: d */
    public boolean m17591d() throws HttpRequestException {
        return 200 == m17600c();
    }

    /* renamed from: e */
    public boolean m17582e() throws HttpRequestException {
        return 201 == m17600c();
    }

    /* renamed from: f */
    public boolean m17573f() throws HttpRequestException {
        return 500 == m17600c();
    }

    /* renamed from: g */
    public boolean m17567g() throws HttpRequestException {
        return 400 == m17600c();
    }

    /* renamed from: h */
    public boolean m17562h() throws HttpRequestException {
        return 404 == m17600c();
    }

    /* renamed from: i */
    public boolean m17558i() throws HttpRequestException {
        return 304 == m17600c();
    }

    /* renamed from: j */
    public String m17554j() throws HttpRequestException {
        try {
            m17673I();
            return m17662a().getResponseMessage();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: k */
    public HttpRequest m17551k() {
        m17662a().disconnect();
        return this;
    }

    /* renamed from: b */
    public HttpRequest m17615b(int i) {
        m17662a().setChunkedStreamingMode(i);
        return this;
    }

    /* renamed from: c */
    public HttpRequest m17599c(int i) {
        if (i >= 1) {
            this.f56104R = i;
            return this;
        }
        throw new IllegalArgumentException("Size must be greater than zero");
    }

    /* renamed from: l */
    public int m17549l() {
        return this.f56104R;
    }

    /* renamed from: c */
    public HttpRequest m17592c(boolean z) {
        this.f56103Q = z;
        return this;
    }

    /* renamed from: m */
    protected ByteArrayOutputStream m17547m() {
        int G = m17675G();
        if (G > 0) {
            return new ByteArrayOutputStream(G);
        }
        return new ByteArrayOutputStream();
    }

    /* renamed from: b */
    public String m17610b(String str) throws HttpRequestException {
        ByteArrayOutputStream m = m17547m();
        try {
            m17655a((InputStream) m17539q(), (OutputStream) m);
            return m.toString(m17528v(str));
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: n */
    public String m17545n() throws HttpRequestException {
        return m17610b(m17529v());
    }

    /* renamed from: a */
    public HttpRequest m17621a(AtomicReference<String> atomicReference) throws HttpRequestException {
        atomicReference.set(m17545n());
        return this;
    }

    /* renamed from: a */
    public HttpRequest m17620a(AtomicReference<String> atomicReference, String str) throws HttpRequestException {
        atomicReference.set(m17610b(str));
        return this;
    }

    /* renamed from: o */
    public boolean m17543o() throws HttpRequestException {
        return m17675G() == 0;
    }

    /* renamed from: p */
    public byte[] m17541p() throws HttpRequestException {
        ByteArrayOutputStream m = m17547m();
        try {
            m17655a((InputStream) m17539q(), (OutputStream) m);
            return m.toByteArray();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: q */
    public BufferedInputStream m17539q() throws HttpRequestException {
        return new BufferedInputStream(m17537r(), this.f56104R);
    }

    /* renamed from: r */
    public InputStream m17537r() throws HttpRequestException {
        InputStream inputStream;
        if (m17600c() < 400) {
            try {
                inputStream = m17662a().getInputStream();
            } catch (IOException e) {
                throw new HttpRequestException(e);
            }
        } else {
            inputStream = m17662a().getErrorStream();
            if (inputStream == null) {
                try {
                    inputStream = m17662a().getInputStream();
                } catch (IOException e2) {
                    throw new HttpRequestException(e2);
                }
            }
        }
        if (!this.f56103Q || !"gzip".equals(m17526x())) {
            return inputStream;
        }
        try {
            return new GZIPInputStream(inputStream);
        } catch (IOException e3) {
            throw new HttpRequestException(e3);
        }
    }

    /* renamed from: c */
    public InputStreamReader m17595c(String str) throws HttpRequestException {
        try {
            return new InputStreamReader(m17537r(), m17528v(str));
        } catch (UnsupportedEncodingException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: s */
    public InputStreamReader m17535s() throws HttpRequestException {
        return m17595c(m17529v());
    }

    /* renamed from: d */
    public BufferedReader m17586d(String str) throws HttpRequestException {
        return new BufferedReader(m17595c(str), this.f56104R);
    }

    /* renamed from: t */
    public BufferedReader m17533t() throws HttpRequestException {
        return m17586d(m17529v());
    }

    /* renamed from: a */
    public HttpRequest m17657a(File file) throws HttpRequestException {
        try {
            final BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), this.f56104R);
            return new AbstractC17682b<HttpRequest>(bufferedOutputStream, this.f56102P) { // from class: io.fabric.sdk.android.services.network.HttpRequest.3
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public HttpRequest mo17508b() throws HttpRequestException, IOException {
                    return HttpRequest.this.m17654a(bufferedOutputStream);
                }
            }.call();
        } catch (FileNotFoundException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public HttpRequest m17654a(OutputStream outputStream) throws HttpRequestException {
        try {
            return m17655a((InputStream) m17539q(), outputStream);
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public HttpRequest m17653a(PrintStream printStream) throws HttpRequestException {
        return m17654a((OutputStream) printStream);
    }

    /* renamed from: a */
    public HttpRequest m17649a(final Appendable appendable) throws HttpRequestException {
        final BufferedReader t = m17533t();
        return new AbstractC17682b<HttpRequest>(t, this.f56102P) { // from class: io.fabric.sdk.android.services.network.HttpRequest.4
            /* renamed from: a */
            public HttpRequest mo17508b() throws IOException {
                CharBuffer allocate = CharBuffer.allocate(HttpRequest.this.f56104R);
                while (true) {
                    int read = t.read(allocate);
                    if (read == -1) {
                        return HttpRequest.this;
                    }
                    allocate.rewind();
                    appendable.append(allocate, 0, read);
                    allocate.rewind();
                }
            }
        }.call();
    }

    /* renamed from: a */
    public HttpRequest m17650a(final Writer writer) throws HttpRequestException {
        final BufferedReader t = m17533t();
        return new AbstractC17682b<HttpRequest>(t, this.f56102P) { // from class: io.fabric.sdk.android.services.network.HttpRequest.5
            /* renamed from: a */
            public HttpRequest mo17508b() throws IOException {
                return HttpRequest.this.m17651a((Reader) t, writer);
            }
        }.call();
    }

    /* renamed from: d */
    public HttpRequest m17590d(int i) {
        m17662a().setReadTimeout(i);
        return this;
    }

    /* renamed from: e */
    public HttpRequest m17581e(int i) {
        m17662a().setConnectTimeout(i);
        return this;
    }

    /* renamed from: a */
    public HttpRequest m17635a(String str, String str2) {
        m17662a().setRequestProperty(str, str2);
        return this;
    }

    /* renamed from: a */
    public HttpRequest m17636a(String str, Number number) {
        return m17635a(str, number != null ? number.toString() : null);
    }

    /* renamed from: a */
    public HttpRequest m17624a(Map<String, String> map) {
        if (!map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                m17626a(entry);
            }
        }
        return this;
    }

    /* renamed from: a */
    public HttpRequest m17626a(Map.Entry<String, String> entry) {
        return m17635a(entry.getKey(), entry.getValue());
    }

    /* renamed from: e */
    public String m17577e(String str) throws HttpRequestException {
        m17672J();
        return m17662a().getHeaderField(str);
    }

    /* renamed from: u */
    public Map<String, List<String>> m17531u() throws HttpRequestException {
        m17672J();
        return m17662a().getHeaderFields();
    }

    /* renamed from: f */
    public long m17570f(String str) throws HttpRequestException {
        return m17639a(str, -1L);
    }

    /* renamed from: a */
    public long m17639a(String str, long j) throws HttpRequestException {
        m17672J();
        return m17662a().getHeaderFieldDate(str, j);
    }

    /* renamed from: g */
    public int m17565g(String str) throws HttpRequestException {
        return m17640a(str, -1);
    }

    /* renamed from: a */
    public int m17640a(String str, int i) throws HttpRequestException {
        m17672J();
        return m17662a().getHeaderFieldInt(str, i);
    }

    /* renamed from: h */
    public String[] m17560h(String str) {
        Map<String, List<String>> u = m17531u();
        if (u == null || u.isEmpty()) {
            return f56068I;
        }
        List<String> list = u.get(str);
        if (list == null || list.isEmpty()) {
            return f56068I;
        }
        return (String[]) list.toArray(new String[list.size()]);
    }

    /* renamed from: b */
    public String m17607b(String str, String str2) {
        return m17594c(m17577e(str), str2);
    }

    /* renamed from: i */
    public Map<String, String> m17556i(String str) {
        return m17553j(m17577e(str));
    }

    /* renamed from: j */
    protected Map<String, String> m17553j(String str) {
        String trim;
        int length;
        if (str == null || str.length() == 0) {
            return Collections.emptyMap();
        }
        int length2 = str.length();
        int indexOf = str.indexOf(59) + 1;
        if (indexOf == 0 || indexOf == length2) {
            return Collections.emptyMap();
        }
        int indexOf2 = str.indexOf(59, indexOf);
        if (indexOf2 == -1) {
            indexOf2 = length2;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (indexOf < indexOf2) {
            int indexOf3 = str.indexOf(61, indexOf);
            if (indexOf3 != -1 && indexOf3 < indexOf2) {
                String trim2 = str.substring(indexOf, indexOf3).trim();
                if (trim2.length() > 0 && (length = (trim = str.substring(indexOf3 + 1, indexOf2).trim()).length()) != 0) {
                    if (length > 2 && '\"' == trim.charAt(0)) {
                        int i = length - 1;
                        if ('\"' == trim.charAt(i)) {
                            linkedHashMap.put(trim2, trim.substring(1, i));
                        }
                    }
                    linkedHashMap.put(trim2, trim);
                }
            }
            indexOf = indexOf2 + 1;
            indexOf2 = str.indexOf(59, indexOf);
            if (indexOf2 == -1) {
                indexOf2 = length2;
            }
        }
        return linkedHashMap;
    }

    /* renamed from: c */
    protected String m17594c(String str, String str2) {
        String trim;
        int length;
        if (!(str == null || str.length() == 0)) {
            int length2 = str.length();
            int indexOf = str.indexOf(59) + 1;
            if (!(indexOf == 0 || indexOf == length2)) {
                int indexOf2 = str.indexOf(59, indexOf);
                if (indexOf2 == -1) {
                    indexOf2 = length2;
                }
                while (indexOf < indexOf2) {
                    int indexOf3 = str.indexOf(61, indexOf);
                    if (indexOf3 == -1 || indexOf3 >= indexOf2 || !str2.equals(str.substring(indexOf, indexOf3).trim()) || (length = (trim = str.substring(indexOf3 + 1, indexOf2).trim()).length()) == 0) {
                        indexOf = indexOf2 + 1;
                        indexOf2 = str.indexOf(59, indexOf);
                        if (indexOf2 == -1) {
                            indexOf2 = length2;
                        }
                    } else {
                        if (length > 2 && '\"' == trim.charAt(0)) {
                            int i = length - 1;
                            if ('\"' == trim.charAt(i)) {
                                return trim.substring(1, i);
                            }
                        }
                        return trim;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: v */
    public String m17529v() {
        return m17607b("Content-Type", "charset");
    }

    /* renamed from: k */
    public HttpRequest m17550k(String str) {
        return m17635a("User-Agent", str);
    }

    /* renamed from: l */
    public HttpRequest m17548l(String str) {
        return m17635a("Referer", str);
    }

    /* renamed from: d */
    public HttpRequest m17583d(boolean z) {
        m17662a().setUseCaches(z);
        return this;
    }

    /* renamed from: m */
    public HttpRequest m17546m(String str) {
        return m17635a("Accept-Encoding", str);
    }

    /* renamed from: w */
    public HttpRequest m17527w() {
        return m17546m("gzip");
    }

    /* renamed from: n */
    public HttpRequest m17544n(String str) {
        return m17635a("Accept-Charset", str);
    }

    /* renamed from: x */
    public String m17526x() {
        return m17577e("Content-Encoding");
    }

    /* renamed from: y */
    public String m17525y() {
        return m17577e("Server");
    }

    /* renamed from: z */
    public long m17524z() {
        return m17570f("Date");
    }

    /* renamed from: A */
    public String m17681A() {
        return m17577e("Cache-Control");
    }

    /* renamed from: B */
    public String m17680B() {
        return m17577e("ETag");
    }

    /* renamed from: C */
    public long m17679C() {
        return m17570f("Expires");
    }

    /* renamed from: D */
    public long m17678D() {
        return m17570f("Last-Modified");
    }

    /* renamed from: E */
    public String m17677E() {
        return m17577e("Location");
    }

    /* renamed from: o */
    public HttpRequest m17542o(String str) {
        return m17635a("Authorization", str);
    }

    /* renamed from: p */
    public HttpRequest m17540p(String str) {
        return m17635a("Proxy-Authorization", str);
    }

    /* renamed from: d */
    public HttpRequest m17585d(String str, String str2) {
        return m17542o("Basic " + C17681a.m17515a(str + ':' + str2));
    }

    /* renamed from: e */
    public HttpRequest m17576e(String str, String str2) {
        return m17540p("Basic " + C17681a.m17515a(str + ':' + str2));
    }

    /* renamed from: a */
    public HttpRequest m17660a(long j) {
        m17662a().setIfModifiedSince(j);
        return this;
    }

    /* renamed from: q */
    public HttpRequest m17538q(String str) {
        return m17635a("If-None-Match", str);
    }

    /* renamed from: r */
    public HttpRequest m17536r(String str) {
        return m17569f(str, null);
    }

    /* renamed from: f */
    public HttpRequest m17569f(String str, String str2) {
        if (str2 == null || str2.length() <= 0) {
            return m17635a("Content-Type", str);
        }
        return m17635a("Content-Type", str + "; charset=" + str2);
    }

    /* renamed from: F */
    public String m17676F() {
        return m17577e("Content-Type");
    }

    /* renamed from: G */
    public int m17675G() {
        return m17565g("Content-Length");
    }

    /* renamed from: s */
    public HttpRequest m17534s(String str) {
        return m17572f(Integer.parseInt(str));
    }

    /* renamed from: f */
    public HttpRequest m17572f(int i) {
        m17662a().setFixedLengthStreamingMode(i);
        return this;
    }

    /* renamed from: t */
    public HttpRequest m17532t(String str) {
        return m17635a("Accept", str);
    }

    /* renamed from: H */
    public HttpRequest m17674H() {
        return m17532t("application/json");
    }

    /* renamed from: a */
    protected HttpRequest m17655a(final InputStream inputStream, final OutputStream outputStream) throws IOException {
        return new AbstractC17682b<HttpRequest>(inputStream, this.f56102P) { // from class: io.fabric.sdk.android.services.network.HttpRequest.6
            /* renamed from: a */
            public HttpRequest mo17508b() throws IOException {
                byte[] bArr = new byte[HttpRequest.this.f56104R];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        return HttpRequest.this;
                    }
                    outputStream.write(bArr, 0, read);
                }
            }
        }.call();
    }

    /* renamed from: a */
    protected HttpRequest m17651a(final Reader reader, final Writer writer) throws IOException {
        return new AbstractC17682b<HttpRequest>(reader, this.f56102P) { // from class: io.fabric.sdk.android.services.network.HttpRequest.7
            /* renamed from: a */
            public HttpRequest mo17508b() throws IOException {
                char[] cArr = new char[HttpRequest.this.f56104R];
                while (true) {
                    int read = reader.read(cArr);
                    if (read == -1) {
                        return HttpRequest.this;
                    }
                    writer.write(cArr, 0, read);
                }
            }
        }.call();
    }

    /* renamed from: I */
    protected HttpRequest m17673I() throws IOException {
        C17687f fVar = this.f56099M;
        if (fVar == null) {
            return this;
        }
        if (this.f56100N) {
            fVar.m17505a("\r\n--00content0boundary00--\r\n");
        }
        if (this.f56102P) {
            try {
                this.f56099M.close();
            } catch (IOException unused) {
            }
        } else {
            this.f56099M.close();
        }
        this.f56099M = null;
        return this;
    }

    /* renamed from: J */
    protected HttpRequest m17672J() throws HttpRequestException {
        try {
            return m17673I();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: K */
    protected HttpRequest m17671K() throws IOException {
        if (this.f56099M != null) {
            return this;
        }
        m17662a().setDoOutput(true);
        this.f56099M = new C17687f(m17662a().getOutputStream(), m17594c(m17662a().getRequestProperty("Content-Type"), "charset"), this.f56104R);
        return this;
    }

    /* renamed from: L */
    protected HttpRequest m17670L() throws IOException {
        if (!this.f56100N) {
            this.f56100N = true;
            m17536r(f56066G).m17671K();
            this.f56099M.m17505a("--00content0boundary00\r\n");
        } else {
            this.f56099M.m17505a("\r\n--00content0boundary00\r\n");
        }
        return this;
    }

    /* renamed from: g */
    protected HttpRequest m17564g(String str, String str2) throws IOException {
        return m17632a(str, str2, (String) null);
    }

    /* renamed from: a */
    protected HttpRequest m17632a(String str, String str2, String str3) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("form-data; name=\"");
        sb.append(str);
        if (str2 != null) {
            sb.append("\"; filename=\"");
            sb.append(str2);
        }
        sb.append(C19749ac.f60351a);
        m17555i(Headers.f8278b, sb.toString());
        if (str3 != null) {
            m17555i("Content-Type", str3);
        }
        return m17557i("\r\n");
    }

    /* renamed from: h */
    public HttpRequest m17559h(String str, String str2) {
        return m17606b(str, (String) null, str2);
    }

    /* renamed from: b */
    public HttpRequest m17606b(String str, String str2, String str3) throws HttpRequestException {
        return m17629a(str, str2, (String) null, str3);
    }

    /* renamed from: a */
    public HttpRequest m17629a(String str, String str2, String str3, String str4) throws HttpRequestException {
        try {
            m17670L();
            m17632a(str, str2, str3);
            this.f56099M.m17505a(str4);
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: b */
    public HttpRequest m17608b(String str, Number number) throws HttpRequestException {
        return m17633a(str, (String) null, number);
    }

    /* renamed from: a */
    public HttpRequest m17633a(String str, String str2, Number number) throws HttpRequestException {
        return m17606b(str, str2, number != null ? number.toString() : null);
    }

    /* renamed from: a */
    public HttpRequest m17638a(String str, File file) throws HttpRequestException {
        return m17634a(str, (String) null, file);
    }

    /* renamed from: a */
    public HttpRequest m17634a(String str, String str2, File file) throws HttpRequestException {
        return m17631a(str, str2, (String) null, file);
    }

    /* renamed from: a */
    public HttpRequest m17631a(String str, String str2, String str3, File file) throws HttpRequestException {
        Throwable th;
        IOException e;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
        try {
            HttpRequest a = m17630a(str, str2, str3, bufferedInputStream);
            try {
                bufferedInputStream.close();
            } catch (IOException unused) {
            }
            return a;
        } catch (IOException e3) {
            e = e3;
            throw new HttpRequestException(e);
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public HttpRequest m17637a(String str, InputStream inputStream) throws HttpRequestException {
        return m17630a(str, (String) null, (String) null, inputStream);
    }

    /* renamed from: a */
    public HttpRequest m17630a(String str, String str2, String str3, InputStream inputStream) throws HttpRequestException {
        try {
            m17670L();
            m17632a(str, str2, str3);
            m17655a(inputStream, (OutputStream) this.f56099M);
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: i */
    public HttpRequest m17555i(String str, String str2) throws HttpRequestException {
        return m17557i((CharSequence) str).m17557i(": ").m17557i((CharSequence) str2).m17557i("\r\n");
    }

    /* renamed from: b */
    public HttpRequest m17614b(File file) throws HttpRequestException {
        try {
            return m17656a(new BufferedInputStream(new FileInputStream(file)));
        } catch (FileNotFoundException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public HttpRequest m17618a(byte[] bArr) throws HttpRequestException {
        return m17656a(new ByteArrayInputStream(bArr));
    }

    /* renamed from: a */
    public HttpRequest m17656a(InputStream inputStream) throws HttpRequestException {
        try {
            m17671K();
            m17655a(inputStream, (OutputStream) this.f56099M);
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public HttpRequest m17652a(final Reader reader) throws HttpRequestException {
        try {
            m17671K();
            C17687f fVar = this.f56099M;
            final OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fVar, fVar.f56134a.charset());
            return new AbstractC17685d<HttpRequest>(outputStreamWriter) { // from class: io.fabric.sdk.android.services.network.HttpRequest.8
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public HttpRequest mo17508b() throws IOException {
                    return HttpRequest.this.m17651a(reader, outputStreamWriter);
                }
            }.call();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: i */
    public HttpRequest m17557i(CharSequence charSequence) throws HttpRequestException {
        try {
            m17671K();
            this.f56099M.m17505a(charSequence.toString());
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: M */
    public OutputStreamWriter m17669M() throws HttpRequestException {
        try {
            m17671K();
            return new OutputStreamWriter(this.f56099M, this.f56099M.f56134a.charset());
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: b */
    public HttpRequest m17602b(Map<?, ?> map) throws HttpRequestException {
        return m17623a(map, "UTF-8");
    }

    /* renamed from: b */
    public HttpRequest m17603b(Map.Entry<?, ?> entry) throws HttpRequestException {
        return m17625a(entry, "UTF-8");
    }

    /* renamed from: a */
    public HttpRequest m17625a(Map.Entry<?, ?> entry, String str) throws HttpRequestException {
        return m17642a(entry.getKey(), entry.getValue(), str);
    }

    /* renamed from: a */
    public HttpRequest m17643a(Object obj, Object obj2) throws HttpRequestException {
        return m17642a(obj, obj2, "UTF-8");
    }

    /* renamed from: a */
    public HttpRequest m17642a(Object obj, Object obj2, String str) throws HttpRequestException {
        boolean z = !this.f56101O;
        if (z) {
            m17569f("application/x-www-form-urlencoded", str);
            this.f56101O = true;
        }
        String v = m17528v(str);
        try {
            m17671K();
            if (!z) {
                this.f56099M.write(38);
            }
            this.f56099M.m17505a(URLEncoder.encode(obj.toString(), v));
            this.f56099M.write(61);
            if (obj2 != null) {
                this.f56099M.m17505a(URLEncoder.encode(obj2.toString(), v));
            }
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public HttpRequest m17623a(Map<?, ?> map, String str) throws HttpRequestException {
        if (!map.isEmpty()) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                m17625a(entry, str);
            }
        }
        return this;
    }

    /* renamed from: P */
    public URL m17666P() {
        return m17662a().getURL();
    }

    /* renamed from: Q */
    public String m17665Q() {
        return m17662a().getRequestMethod();
    }

    /* renamed from: b */
    public HttpRequest m17609b(String str, int i) {
        if (this.f56097K == null) {
            this.f56105S = str;
            this.f56106T = i;
            return this;
        }
        throw new IllegalStateException("The connection has already been created. This method must be called before reading or writing to the request.");
    }

    /* renamed from: e */
    public HttpRequest m17574e(boolean z) {
        m17662a().setInstanceFollowRedirects(z);
        return this;
    }
}
