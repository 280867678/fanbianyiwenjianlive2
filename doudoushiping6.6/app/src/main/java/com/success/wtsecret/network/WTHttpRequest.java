package com.success.wtsecret.network;

import com.alipay.sdk.p086g.C2773a;
import com.amazonaws.services.p092s3.Headers;
import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.core.C4781d;
import com.one.cucumber.constants.C8911g;
import com.success.wtsecret.base.C11993a;
import com.success.wtsecret.wtsecret.C12034g;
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
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivilegedAction;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import kotlin.text.C19749ac;
import org.slf4j.Marker;

/* loaded from: classes5.dex */
public class WTHttpRequest {

    /* renamed from: A */
    public static final String f40773A = "POST";

    /* renamed from: B */
    public static final String f40774B = "PUT";

    /* renamed from: C */
    public static final String f40775C = "TRACE";

    /* renamed from: D */
    public static final String f40776D = "charset";

    /* renamed from: E */
    private static final String f40777E = "00content0boundary00";

    /* renamed from: F */
    private static final String f40778F = "multipart/form-data; boundary=00content0boundary00";

    /* renamed from: G */
    private static final String f40779G = "\r\n";

    /* renamed from: I */
    private static SSLSocketFactory f40781I = null;

    /* renamed from: J */
    private static HostnameVerifier f40782J = null;

    /* renamed from: a */
    public static final String f40784a = "UTF-8";

    /* renamed from: b */
    public static final String f40785b = "application/x-www-form-urlencoded";

    /* renamed from: c */
    public static final String f40786c = "application/json";

    /* renamed from: d */
    public static final String f40787d = "gzip";

    /* renamed from: e */
    public static final String f40788e = "Accept";

    /* renamed from: f */
    public static final String f40789f = "Accept-Charset";

    /* renamed from: g */
    public static final String f40790g = "Accept-Encoding";

    /* renamed from: h */
    public static final String f40791h = "Authorization";

    /* renamed from: i */
    public static final String f40792i = "Cache-Control";

    /* renamed from: j */
    public static final String f40793j = "Content-Encoding";

    /* renamed from: k */
    public static final String f40794k = "Content-Length";

    /* renamed from: l */
    public static final String f40795l = "Content-Type";

    /* renamed from: m */
    public static final String f40796m = "Date";

    /* renamed from: n */
    public static final String f40797n = "ETag";

    /* renamed from: o */
    public static final String f40798o = "Expires";

    /* renamed from: p */
    public static final String f40799p = "If-None-Match";

    /* renamed from: q */
    public static final String f40800q = "Last-Modified";

    /* renamed from: r */
    public static final String f40801r = "Location";

    /* renamed from: s */
    public static final String f40802s = "Proxy-Authorization";

    /* renamed from: t */
    public static final String f40803t = "Referer";

    /* renamed from: u */
    public static final String f40804u = "Server";

    /* renamed from: v */
    public static final String f40805v = "User-Agent";

    /* renamed from: w */
    public static final String f40806w = "DELETE";

    /* renamed from: x */
    public static final String f40807x = "GET";

    /* renamed from: y */
    public static final String f40808y = "HEAD";

    /* renamed from: z */
    public static final String f40809z = "OPTIONS";

    /* renamed from: M */
    private final URL f40811M;

    /* renamed from: N */
    private final String f40812N;

    /* renamed from: O */
    private C12023f f40813O;

    /* renamed from: P */
    private boolean f40814P;

    /* renamed from: Q */
    private boolean f40815Q;

    /* renamed from: W */
    private String f40821W;

    /* renamed from: X */
    private int f40822X;

    /* renamed from: H */
    private static final String[] f40780H = new String[0];

    /* renamed from: K */
    private static AbstractC12019c f40783K = AbstractC12019c.f40849a;

    /* renamed from: L */
    private HttpURLConnection f40810L = null;

    /* renamed from: R */
    private boolean f40816R = true;

    /* renamed from: S */
    private boolean f40817S = false;

    /* renamed from: T */
    private int f40818T = 8192;

    /* renamed from: U */
    private long f40819U = -1;

    /* renamed from: V */
    private long f40820V = 0;

    /* renamed from: Y */
    private AbstractC12024g f40823Y = AbstractC12024g.f40852a;

    /* renamed from: com.success.wtsecret.network.WTHttpRequest$c */
    /* loaded from: classes5.dex */
    public interface AbstractC12019c {

        /* renamed from: a */
        public static final AbstractC12019c f40849a = new AbstractC12019c() { // from class: com.success.wtsecret.network.WTHttpRequest.c.1
            @Override // com.success.wtsecret.network.WTHttpRequest.AbstractC12019c
            /* renamed from: a */
            public HttpURLConnection mo31618a(URL url) throws IOException {
                return (HttpURLConnection) url.openConnection();
            }

            @Override // com.success.wtsecret.network.WTHttpRequest.AbstractC12019c
            /* renamed from: a */
            public HttpURLConnection mo31617a(URL url, Proxy proxy) throws IOException {
                return (HttpURLConnection) url.openConnection(proxy);
            }
        };

        /* renamed from: a */
        HttpURLConnection mo31618a(URL url) throws IOException;

        /* renamed from: a */
        HttpURLConnection mo31617a(URL url, Proxy proxy) throws IOException;
    }

    /* renamed from: com.success.wtsecret.network.WTHttpRequest$g */
    /* loaded from: classes5.dex */
    public interface AbstractC12024g {

        /* renamed from: a */
        public static final AbstractC12024g f40852a = new AbstractC12024g() { // from class: com.success.wtsecret.network.WTHttpRequest.g.1
            @Override // com.success.wtsecret.network.WTHttpRequest.AbstractC12024g
            /* renamed from: a */
            public void mo31612a(long j, long j2) {
            }
        };

        /* renamed from: a */
        void mo31612a(long j, long j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public static String m31638v(String str) {
        return (str == null || str.length() <= 0) ? "UTF-8" : str;
    }

    /* renamed from: S */
    private static SSLSocketFactory m31785S() throws HttpRequestException {
        if (f40781I == null) {
            TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.success.wtsecret.network.WTHttpRequest.1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                }

                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            }};
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, trustManagerArr, new SecureRandom());
                f40781I = sSLContext.getSocketFactory();
            } catch (GeneralSecurityException e) {
                IOException iOException = new IOException("Security exception configuring SSL context");
                iOException.initCause(e);
                throw new HttpRequestException(iOException);
            }
        }
        return f40781I;
    }

    /* renamed from: T */
    private static HostnameVerifier m31784T() {
        if (f40782J == null) {
            f40782J = new HostnameVerifier() { // from class: com.success.wtsecret.network.WTHttpRequest.3
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            };
        }
        return f40782J;
    }

    /* renamed from: a */
    private static StringBuilder m31741a(String str, StringBuilder sb) {
        if (str.indexOf(58) + 2 == str.lastIndexOf(47)) {
            sb.append(C4781d.f14060a);
        }
        return sb;
    }

    /* renamed from: b */
    private static StringBuilder m31716b(String str, StringBuilder sb) {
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
    private static StringBuilder m31756a(Object obj, Object obj2, StringBuilder sb) {
        if (obj2 != null && obj2.getClass().isArray()) {
            obj2 = m31759a(obj2);
        }
        if (obj2 instanceof Iterable) {
            Iterator it2 = ((Iterable) obj2).iterator();
            while (it2.hasNext()) {
                sb.append(obj);
                sb.append("[]=");
                Object next = it2.next();
                if (next != null) {
                    sb.append(next);
                }
                if (it2.hasNext()) {
                    sb.append(C2773a.f5664b);
                }
            }
        } else {
            sb.append(obj);
            sb.append("=");
            if (obj2 != null) {
                sb.append(obj2);
            }
        }
        return sb;
    }

    /* renamed from: a */
    public static void m31778a(AbstractC12019c cVar) {
        if (cVar == null) {
            f40783K = AbstractC12019c.f40849a;
        } else {
            f40783K = cVar;
        }
    }

    /* renamed from: com.success.wtsecret.network.WTHttpRequest$a */
    /* loaded from: classes5.dex */
    public static class C12017a {

        /* renamed from: a */
        private static final byte f40844a = 61;

        /* renamed from: b */
        private static final String f40845b = "US-ASCII";

        /* renamed from: c */
        private static final byte[] f40846c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        private C12017a() {
        }

        /* renamed from: a */
        private static byte[] m31620a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
            byte[] bArr3 = f40846c;
            int i4 = 0;
            int i5 = (i2 > 0 ? (bArr[i] << 24) >>> 8 : 0) | (i2 > 1 ? (bArr[i + 1] << 24) >>> 16 : 0);
            if (i2 > 2) {
                i4 = (bArr[i + 2] << 24) >>> 24;
            }
            int i6 = i5 | i4;
            if (i2 == 1) {
                bArr2[i3] = bArr3[i6 >>> 18];
                bArr2[i3 + 1] = bArr3[(i6 >>> 12) & 63];
                bArr2[i3 + 2] = f40844a;
                bArr2[i3 + 3] = f40844a;
                return bArr2;
            } else if (i2 == 2) {
                bArr2[i3] = bArr3[i6 >>> 18];
                bArr2[i3 + 1] = bArr3[(i6 >>> 12) & 63];
                bArr2[i3 + 2] = bArr3[(i6 >>> 6) & 63];
                bArr2[i3 + 3] = f40844a;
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
        public static String m31623a(String str) {
            byte[] bArr;
            try {
                bArr = str.getBytes("US-ASCII");
            } catch (UnsupportedEncodingException unused) {
                bArr = str.getBytes();
            }
            return m31622a(bArr);
        }

        /* renamed from: a */
        public static String m31622a(byte[] bArr) {
            return m31621a(bArr, 0, bArr.length);
        }

        /* renamed from: a */
        public static String m31621a(byte[] bArr, int i, int i2) {
            byte[] b = m31619b(bArr, i, i2);
            try {
                return new String(b, "US-ASCII");
            } catch (UnsupportedEncodingException unused) {
                return new String(b);
            }
        }

        /* renamed from: b */
        public static byte[] m31619b(byte[] bArr, int i, int i2) {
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
                    m31620a(bArr, i6 + i, 3, bArr2, i7);
                    i6 += 3;
                    i7 += 4;
                }
                if (i6 < i2) {
                    m31620a(bArr, i + i6, i2 - i6, bArr2, i7);
                    i7 += 4;
                }
                if (i7 > bArr2.length - 1) {
                    return bArr2;
                }
                byte[] bArr3 = new byte[i7];
                System.arraycopy(bArr2, 0, bArr3, 0, i7);
                return bArr3;
            } else {
                throw new IllegalArgumentException(String.format("Cannot have offset of %d and length of %d with array of length %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(bArr.length)));
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class HttpRequestException extends RuntimeException {
        private static final long serialVersionUID = -1170466989781746231L;

        public HttpRequestException(IOException iOException) {
            super(iOException);
        }

        @Override // java.lang.Throwable
        public IOException getCause() {
            return (IOException) super.getCause();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.success.wtsecret.network.WTHttpRequest$e */
    /* loaded from: classes5.dex */
    public static abstract class AbstractCallableC12022e<V> implements Callable<V> {
        /* renamed from: b */
        protected abstract V mo31616b() throws HttpRequestException, IOException;

        /* renamed from: c */
        protected abstract void mo31615c() throws IOException;

        protected AbstractCallableC12022e() {
        }

        @Override // java.util.concurrent.Callable
        public V call() throws HttpRequestException {
            Throwable th;
            boolean z = true;
            try {
                try {
                    V b = mo31616b();
                    try {
                        mo31615c();
                        return b;
                    } catch (IOException e) {
                        throw new HttpRequestException(e);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        mo31615c();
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
                mo31615c();
                throw th;
            }
        }
    }

    /* renamed from: com.success.wtsecret.network.WTHttpRequest$b */
    /* loaded from: classes5.dex */
    protected static abstract class AbstractC12018b<V> extends AbstractCallableC12022e<V> {

        /* renamed from: a */
        private final Closeable f40847a;

        /* renamed from: b */
        private final boolean f40848b;

        protected AbstractC12018b(Closeable closeable, boolean z) {
            this.f40847a = closeable;
            this.f40848b = z;
        }

        @Override // com.success.wtsecret.network.WTHttpRequest.AbstractCallableC12022e
        /* renamed from: c */
        protected void mo31615c() throws IOException {
            Closeable closeable = this.f40847a;
            if (closeable instanceof Flushable) {
                ((Flushable) closeable).flush();
            }
            if (this.f40848b) {
                try {
                    this.f40847a.close();
                } catch (IOException unused) {
                }
            } else {
                this.f40847a.close();
            }
        }
    }

    /* renamed from: com.success.wtsecret.network.WTHttpRequest$d */
    /* loaded from: classes5.dex */
    protected static abstract class AbstractC12021d<V> extends AbstractCallableC12022e<V> {

        /* renamed from: a */
        private final Flushable f40850a;

        protected AbstractC12021d(Flushable flushable) {
            this.f40850a = flushable;
        }

        @Override // com.success.wtsecret.network.WTHttpRequest.AbstractCallableC12022e
        /* renamed from: c */
        protected void mo31615c() throws IOException {
            this.f40850a.flush();
        }
    }

    /* renamed from: com.success.wtsecret.network.WTHttpRequest$f */
    /* loaded from: classes5.dex */
    public static class C12023f extends BufferedOutputStream {

        /* renamed from: a */
        private final CharsetEncoder f40851a;

        public C12023f(OutputStream outputStream, String str, int i) {
            super(outputStream, i);
            this.f40851a = Charset.forName(WTHttpRequest.m31638v(str)).newEncoder();
        }

        /* renamed from: a */
        public C12023f m31613a(String str) throws IOException {
            ByteBuffer encode = this.f40851a.encode(CharBuffer.wrap(str));
            super.write(encode.array(), 0, encode.limit());
            return this;
        }
    }

    /* renamed from: a */
    private static List<Object> m31759a(Object obj) {
        if (obj instanceof Object[]) {
            return Arrays.asList((Object[]) obj);
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i < length) {
                arrayList.add(Integer.valueOf(iArr[i]));
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length2 = zArr.length;
            while (i < length2) {
                arrayList.add(Boolean.valueOf(zArr[i]));
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length3 = jArr.length;
            while (i < length3) {
                arrayList.add(Long.valueOf(jArr[i]));
                i++;
            }
        } else if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length4 = fArr.length;
            while (i < length4) {
                arrayList.add(Float.valueOf(fArr[i]));
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length5 = dArr.length;
            while (i < length5) {
                arrayList.add(Double.valueOf(dArr[i]));
                i++;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length6 = sArr.length;
            while (i < length6) {
                arrayList.add(Short.valueOf(sArr[i]));
                i++;
            }
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length7 = bArr.length;
            while (i < length7) {
                arrayList.add(Byte.valueOf(bArr[i]));
                i++;
            }
        } else if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            int length8 = cArr.length;
            while (i < length8) {
                arrayList.add(Character.valueOf(cArr[i]));
                i++;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static String m31765a(CharSequence charSequence) throws HttpRequestException {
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
    public static String m31763a(CharSequence charSequence, Map<?, ?> map) {
        String charSequence2 = charSequence.toString();
        if (map == null || map.isEmpty()) {
            return charSequence2;
        }
        StringBuilder sb = new StringBuilder(charSequence2);
        m31741a(charSequence2, sb);
        m31716b(charSequence2, sb);
        Iterator<Map.Entry<?, ?>> it2 = map.entrySet().iterator();
        Map.Entry<?, ?> next = it2.next();
        m31756a(next.getKey().toString(), next.getValue(), sb);
        while (it2.hasNext()) {
            sb.append(C19749ac.f60353c);
            Map.Entry<?, ?> next2 = it2.next();
            m31756a(next2.getKey().toString(), next2.getValue(), sb);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m31760a(CharSequence charSequence, Object... objArr) {
        String charSequence2 = charSequence.toString();
        if (objArr == null || objArr.length == 0) {
            return charSequence2;
        }
        if (objArr.length % 2 == 0) {
            StringBuilder sb = new StringBuilder(charSequence2);
            m31741a(charSequence2, sb);
            m31716b(charSequence2, sb);
            m31756a(objArr[0], objArr[1], sb);
            for (int i = 2; i < objArr.length; i += 2) {
                sb.append(C19749ac.f60353c);
                m31756a(objArr[i], objArr[i + 1], sb);
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("Must specify an even number of parameter names/values");
    }

    /* renamed from: a */
    public static WTHttpRequest m31764a(CharSequence charSequence, String str, String str2) throws HttpRequestException {
        String str3 = UUID.randomUUID().toString() + System.currentTimeMillis();
        String str4 = System.currentTimeMillis() + "";
        String str5 = ((new Random().nextInt(100000000) % 90000001) + 10000000) + "";
        HashMap hashMap = new HashMap();
        hashMap.put("Authorization", "");
        hashMap.put(C8911g.f29067c, "");
        hashMap.put(C8911g.f29074j, C8911g.f29012V);
        hashMap.put(C8911g.f29075k, str4);
        hashMap.put(C8911g.f29076l, str5);
        return new WTHttpRequest(charSequence, "GET").m31749a(C8911g.f29073i, str3).m31749a("Authorization", "").m31749a(C8911g.f29067c, "").m31749a(C8911g.f29074j, C8911g.f29012V).m31749a(C8911g.f29075k, str4).m31749a(C8911g.f29076l, str5).m31749a(C8911g.f29077m, m31712b(hashMap, charSequence.toString())).m31749a(C8911g.f29090z, "2").m31749a("release", str).m31749a(C8911g.f28991A, str2).m31742a("what", "1", C12034g.m31585a().m31574k()).m31682f(8000).m31689e(8000).m31789O();
    }

    /* renamed from: a */
    public static WTHttpRequest m31740a(URL url) throws HttpRequestException {
        return new WTHttpRequest(url, "GET").m31682f(8000).m31689e(8000);
    }

    /* renamed from: b */
    public static WTHttpRequest m31724b(CharSequence charSequence) throws HttpRequestException {
        return new WTHttpRequest(charSequence, "POST").m31682f(8000).m31689e(8000);
    }

    /* renamed from: b */
    public static WTHttpRequest m31715b(URL url) throws HttpRequestException {
        return new WTHttpRequest(url, "POST").m31682f(8000).m31689e(8000);
    }

    /* renamed from: a */
    public static WTHttpRequest m31762a(CharSequence charSequence, Map<?, ?> map, boolean z) {
        String a = m31763a(charSequence, map);
        if (z) {
            a = m31765a((CharSequence) a);
        }
        return m31724b((CharSequence) a);
    }

    /* renamed from: a */
    public static WTHttpRequest m31761a(CharSequence charSequence, boolean z, Object... objArr) {
        String a = m31760a(charSequence, objArr);
        if (z) {
            a = m31765a((CharSequence) a);
        }
        return m31724b((CharSequence) a);
    }

    /* renamed from: c */
    public static WTHttpRequest m31707c(CharSequence charSequence) throws HttpRequestException {
        return new WTHttpRequest(charSequence, "PUT");
    }

    /* renamed from: c */
    public static WTHttpRequest m31702c(URL url) throws HttpRequestException {
        return new WTHttpRequest(url, "PUT");
    }

    /* renamed from: b */
    public static WTHttpRequest m31723b(CharSequence charSequence, Map<?, ?> map, boolean z) {
        String a = m31763a(charSequence, map);
        if (z) {
            a = m31765a((CharSequence) a);
        }
        return m31707c((CharSequence) a);
    }

    /* renamed from: b */
    public static WTHttpRequest m31722b(CharSequence charSequence, boolean z, Object... objArr) {
        String a = m31760a(charSequence, objArr);
        if (z) {
            a = m31765a((CharSequence) a);
        }
        return m31707c((CharSequence) a);
    }

    /* renamed from: d */
    public static WTHttpRequest m31697d(CharSequence charSequence) throws HttpRequestException {
        return new WTHttpRequest(charSequence, "DELETE");
    }

    /* renamed from: d */
    public static WTHttpRequest m31692d(URL url) throws HttpRequestException {
        return new WTHttpRequest(url, "DELETE");
    }

    /* renamed from: c */
    public static WTHttpRequest m31706c(CharSequence charSequence, Map<?, ?> map, boolean z) {
        String a = m31763a(charSequence, map);
        if (z) {
            a = m31765a((CharSequence) a);
        }
        return m31697d((CharSequence) a);
    }

    /* renamed from: c */
    public static WTHttpRequest m31705c(CharSequence charSequence, boolean z, Object... objArr) {
        String a = m31760a(charSequence, objArr);
        if (z) {
            a = m31765a((CharSequence) a);
        }
        return m31697d((CharSequence) a);
    }

    /* renamed from: e */
    public static WTHttpRequest m31688e(CharSequence charSequence) throws HttpRequestException {
        return new WTHttpRequest(charSequence, "HEAD");
    }

    /* renamed from: e */
    public static WTHttpRequest m31685e(URL url) throws HttpRequestException {
        return new WTHttpRequest(url, "HEAD");
    }

    /* renamed from: d */
    public static WTHttpRequest m31696d(CharSequence charSequence, Map<?, ?> map, boolean z) {
        String a = m31763a(charSequence, map);
        if (z) {
            a = m31765a((CharSequence) a);
        }
        return m31688e((CharSequence) a);
    }

    /* renamed from: d */
    public static WTHttpRequest m31695d(CharSequence charSequence, boolean z, Object... objArr) {
        String a = m31760a(charSequence, objArr);
        if (z) {
            a = m31765a((CharSequence) a);
        }
        return m31688e((CharSequence) a);
    }

    /* renamed from: f */
    public static WTHttpRequest m31681f(CharSequence charSequence) throws HttpRequestException {
        return new WTHttpRequest(charSequence, "OPTIONS");
    }

    /* renamed from: f */
    public static WTHttpRequest m31678f(URL url) throws HttpRequestException {
        return new WTHttpRequest(url, "OPTIONS");
    }

    /* renamed from: g */
    public static WTHttpRequest m31675g(CharSequence charSequence) throws HttpRequestException {
        return new WTHttpRequest(charSequence, "TRACE");
    }

    /* renamed from: g */
    public static WTHttpRequest m31672g(URL url) throws HttpRequestException {
        return new WTHttpRequest(url, "TRACE");
    }

    /* renamed from: a */
    public static void m31732a(boolean z) {
        m31662j("http.keepAlive", Boolean.toString(z));
    }

    /* renamed from: a */
    public static void m31780a(int i) {
        m31662j("http.maxConnections", Integer.toString(i));
    }

    /* renamed from: a */
    public static void m31755a(String str) {
        m31662j("http.proxyHost", str);
        m31662j("https.proxyHost", str);
    }

    /* renamed from: b */
    public static void m31728b(int i) {
        String num = Integer.toString(i);
        m31662j("http.proxyPort", num);
        m31662j("https.proxyPort", num);
    }

    /* renamed from: a */
    public static void m31730a(String... strArr) {
        if (strArr == null || strArr.length <= 0) {
            m31662j("http.nonProxyHosts", null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        int length = strArr.length - 1;
        for (int i = 0; i < length; i++) {
            sb.append(strArr[i]);
            sb.append('|');
        }
        sb.append(strArr[length]);
        m31662j("http.nonProxyHosts", sb.toString());
    }

    /* renamed from: j */
    private static String m31662j(final String str, final String str2) {
        PrivilegedAction<String> privilegedAction;
        if (str2 != null) {
            privilegedAction = new PrivilegedAction<String>() { // from class: com.success.wtsecret.network.WTHttpRequest.4
                /* renamed from: a */
                public String run() {
                    return System.setProperty(str, str2);
                }
            };
        } else {
            privilegedAction = new PrivilegedAction<String>() { // from class: com.success.wtsecret.network.WTHttpRequest.5
                /* renamed from: a */
                public String run() {
                    return System.clearProperty(str);
                }
            };
        }
        return (String) AccessController.doPrivileged(privilegedAction);
    }

    public WTHttpRequest(CharSequence charSequence, String str) throws HttpRequestException {
        try {
            this.f40811M = new URL(charSequence.toString());
            this.f40812N = str;
        } catch (MalformedURLException e) {
            throw new HttpRequestException(e);
        }
    }

    public WTHttpRequest(URL url, String str) throws HttpRequestException {
        this.f40811M = url;
        this.f40812N = str;
    }

    /* renamed from: U */
    private Proxy m31783U() {
        return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f40821W, this.f40822X));
    }

    /* renamed from: V */
    private HttpURLConnection m31782V() {
        HttpURLConnection httpURLConnection;
        try {
            if (this.f40821W != null) {
                httpURLConnection = f40783K.mo31617a(this.f40811M, m31783U());
            } else {
                httpURLConnection = f40783K.mo31618a(this.f40811M);
            }
            httpURLConnection.setRequestMethod(this.f40812N);
            return httpURLConnection;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    public String toString() {
        return m31786R() + ' ' + m31787Q();
    }

    /* renamed from: a */
    public HttpURLConnection m31781a() {
        if (this.f40810L == null) {
            this.f40810L = m31782V();
        }
        return this.f40810L;
    }

    /* renamed from: b */
    public WTHttpRequest m31711b(boolean z) {
        this.f40816R = z;
        return this;
    }

    /* renamed from: b */
    public boolean m31729b() {
        return this.f40816R;
    }

    /* renamed from: c */
    public int m31710c() throws HttpRequestException {
        try {
            m31794J();
            return m31781a().getResponseCode();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public WTHttpRequest m31735a(AtomicInteger atomicInteger) throws HttpRequestException {
        atomicInteger.set(m31710c());
        return this;
    }

    /* renamed from: d */
    public boolean m31700d() throws HttpRequestException {
        return 200 == m31710c();
    }

    /* renamed from: e */
    public boolean m31690e() throws HttpRequestException {
        return 201 == m31710c();
    }

    /* renamed from: f */
    public boolean m31683f() throws HttpRequestException {
        return 204 == m31710c();
    }

    /* renamed from: g */
    public boolean m31677g() throws HttpRequestException {
        return 500 == m31710c();
    }

    /* renamed from: h */
    public boolean m31671h() throws HttpRequestException {
        return 400 == m31710c();
    }

    /* renamed from: i */
    public boolean m31667i() throws HttpRequestException {
        return 404 == m31710c();
    }

    /* renamed from: j */
    public boolean m31664j() throws HttpRequestException {
        return 304 == m31710c();
    }

    /* renamed from: k */
    public String m31661k() throws HttpRequestException {
        try {
            m31794J();
            return m31781a().getResponseMessage();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: l */
    public WTHttpRequest m31659l() {
        m31781a().disconnect();
        return this;
    }

    /* renamed from: c */
    public WTHttpRequest m31709c(int i) {
        m31781a().setChunkedStreamingMode(i);
        return this;
    }

    /* renamed from: d */
    public WTHttpRequest m31699d(int i) {
        if (i >= 1) {
            this.f40818T = i;
            return this;
        }
        throw new IllegalArgumentException("Size must be greater than zero");
    }

    /* renamed from: m */
    public int m31657m() {
        return this.f40818T;
    }

    /* renamed from: c */
    public WTHttpRequest m31701c(boolean z) {
        this.f40817S = z;
        return this;
    }

    /* renamed from: n */
    protected ByteArrayOutputStream m31655n() {
        int H = m31796H();
        if (H > 0) {
            return new ByteArrayOutputStream(H);
        }
        return new ByteArrayOutputStream();
    }

    /* renamed from: b */
    public String m31721b(String str) throws HttpRequestException {
        ByteArrayOutputStream n = m31655n();
        try {
            m31772a((InputStream) m31647r(), (OutputStream) n);
            return n.toString(m31638v(str));
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: o */
    public String m31653o() throws HttpRequestException {
        return m31721b(m31637w());
    }

    /* renamed from: a */
    public WTHttpRequest m31734a(AtomicReference<String> atomicReference) throws HttpRequestException {
        atomicReference.set(m31653o());
        return this;
    }

    /* renamed from: a */
    public WTHttpRequest m31733a(AtomicReference<String> atomicReference, String str) throws HttpRequestException {
        atomicReference.set(m31721b(str));
        return this;
    }

    /* renamed from: p */
    public boolean m31651p() throws HttpRequestException {
        return m31796H() == 0;
    }

    /* renamed from: q */
    public byte[] m31649q() throws HttpRequestException {
        ByteArrayOutputStream n = m31655n();
        try {
            m31772a((InputStream) m31647r(), (OutputStream) n);
            return n.toByteArray();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: r */
    public BufferedInputStream m31647r() throws HttpRequestException {
        return new BufferedInputStream(m31645s(), this.f40818T);
    }

    /* renamed from: s */
    public InputStream m31645s() throws HttpRequestException {
        InputStream inputStream;
        if (m31710c() < 400) {
            try {
                inputStream = m31781a().getInputStream();
            } catch (IOException e) {
                throw new HttpRequestException(e);
            }
        } else {
            inputStream = m31781a().getErrorStream();
            if (inputStream == null) {
                try {
                    inputStream = m31781a().getInputStream();
                } catch (IOException e2) {
                    if (m31796H() <= 0) {
                        inputStream = new ByteArrayInputStream(new byte[0]);
                    } else {
                        throw new HttpRequestException(e2);
                    }
                }
            }
        }
        if (!this.f40817S || !"gzip".equals(m31633y())) {
            return inputStream;
        }
        try {
            return new GZIPInputStream(inputStream);
        } catch (IOException e3) {
            throw new HttpRequestException(e3);
        }
    }

    /* renamed from: c */
    public InputStreamReader m31704c(String str) throws HttpRequestException {
        try {
            return new InputStreamReader(m31645s(), m31638v(str));
        } catch (UnsupportedEncodingException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: t */
    public InputStreamReader m31643t() throws HttpRequestException {
        return m31704c(m31637w());
    }

    /* renamed from: d */
    public BufferedReader m31694d(String str) throws HttpRequestException {
        return new BufferedReader(m31704c(str), this.f40818T);
    }

    /* renamed from: u */
    public BufferedReader m31641u() throws HttpRequestException {
        return m31694d(m31637w());
    }

    /* renamed from: a */
    public WTHttpRequest m31774a(File file) throws HttpRequestException {
        try {
            final BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file), this.f40818T);
            return new AbstractC12018b<WTHttpRequest>(bufferedOutputStream, this.f40816R) { // from class: com.success.wtsecret.network.WTHttpRequest.6
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public WTHttpRequest mo31616b() throws HttpRequestException, IOException {
                    return WTHttpRequest.this.m31771a(bufferedOutputStream);
                }
            }.call();
        } catch (FileNotFoundException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public WTHttpRequest m31771a(OutputStream outputStream) throws HttpRequestException {
        try {
            return m31772a((InputStream) m31647r(), outputStream);
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public WTHttpRequest m31770a(PrintStream printStream) throws HttpRequestException {
        return m31771a((OutputStream) printStream);
    }

    /* renamed from: a */
    public WTHttpRequest m31766a(final Appendable appendable) throws HttpRequestException {
        final BufferedReader u = m31641u();
        return new AbstractC12018b<WTHttpRequest>(u, this.f40816R) { // from class: com.success.wtsecret.network.WTHttpRequest.7
            /* renamed from: a */
            public WTHttpRequest mo31616b() throws IOException {
                CharBuffer allocate = CharBuffer.allocate(WTHttpRequest.this.f40818T);
                while (true) {
                    int read = u.read(allocate);
                    if (read == -1) {
                        return WTHttpRequest.this;
                    }
                    allocate.rewind();
                    appendable.append(allocate, 0, read);
                    allocate.rewind();
                }
            }
        }.call();
    }

    /* renamed from: a */
    public WTHttpRequest m31767a(final Writer writer) throws HttpRequestException {
        final BufferedReader u = m31641u();
        return new AbstractC12018b<WTHttpRequest>(u, this.f40816R) { // from class: com.success.wtsecret.network.WTHttpRequest.8
            /* renamed from: a */
            public WTHttpRequest mo31616b() throws IOException {
                return WTHttpRequest.this.m31768a((Reader) u, writer);
            }
        }.call();
    }

    /* renamed from: e */
    public WTHttpRequest m31689e(int i) {
        m31781a().setReadTimeout(i);
        return this;
    }

    /* renamed from: f */
    public WTHttpRequest m31682f(int i) {
        m31781a().setConnectTimeout(i);
        return this;
    }

    /* renamed from: a */
    public WTHttpRequest m31749a(String str, String str2) {
        return m31742a(str, str2, true);
    }

    /* renamed from: a */
    public WTHttpRequest m31742a(String str, String str2, boolean z) {
        if (z) {
            m31781a().setRequestProperty(str, str2);
        }
        return this;
    }

    /* renamed from: a */
    public WTHttpRequest m31750a(String str, Number number) {
        return m31749a(str, number != null ? number.toString() : null);
    }

    /* renamed from: a */
    public WTHttpRequest m31737a(Map<String, String> map) {
        if (!map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                m31739a(entry);
            }
        }
        return this;
    }

    /* renamed from: a */
    public WTHttpRequest m31739a(Map.Entry<String, String> entry) {
        return m31749a(entry.getKey(), entry.getValue());
    }

    /* renamed from: e */
    public String m31687e(String str) throws HttpRequestException {
        m31793K();
        return m31781a().getHeaderField(str);
    }

    /* renamed from: v */
    public Map<String, List<String>> m31639v() throws HttpRequestException {
        m31793K();
        return m31781a().getHeaderFields();
    }

    /* renamed from: f */
    public long m31680f(String str) throws HttpRequestException {
        return m31753a(str, -1L);
    }

    /* renamed from: a */
    public long m31753a(String str, long j) throws HttpRequestException {
        m31793K();
        return m31781a().getHeaderFieldDate(str, j);
    }

    /* renamed from: g */
    public int m31674g(String str) throws HttpRequestException {
        return m31754a(str, -1);
    }

    /* renamed from: a */
    public int m31754a(String str, int i) throws HttpRequestException {
        m31793K();
        return m31781a().getHeaderFieldInt(str, i);
    }

    /* renamed from: h */
    public String[] m31669h(String str) {
        Map<String, List<String>> v = m31639v();
        if (v == null || v.isEmpty()) {
            return f40780H;
        }
        List<String> list = v.get(str);
        if (list == null || list.isEmpty()) {
            return f40780H;
        }
        return (String[]) list.toArray(new String[list.size()]);
    }

    /* renamed from: b */
    public String m31718b(String str, String str2) {
        return m31703c(m31687e(str), str2);
    }

    /* renamed from: i */
    public Map<String, String> m31666i(String str) {
        return m31663j(m31687e(str));
    }

    /* renamed from: j */
    protected Map<String, String> m31663j(String str) {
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
    protected String m31703c(String str, String str2) {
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

    /* renamed from: w */
    public String m31637w() {
        return m31718b("Content-Type", "charset");
    }

    /* renamed from: k */
    public WTHttpRequest m31660k(String str) {
        return m31749a("User-Agent", str);
    }

    /* renamed from: l */
    public WTHttpRequest m31658l(String str) {
        return m31749a("Referer", str);
    }

    /* renamed from: d */
    public WTHttpRequest m31691d(boolean z) {
        m31781a().setUseCaches(z);
        return this;
    }

    /* renamed from: m */
    public WTHttpRequest m31656m(String str) {
        return m31749a("Accept-Encoding", str);
    }

    /* renamed from: x */
    public WTHttpRequest m31635x() {
        return m31656m("gzip");
    }

    /* renamed from: n */
    public WTHttpRequest m31654n(String str) {
        return m31749a("Accept-Charset", str);
    }

    /* renamed from: y */
    public String m31633y() {
        return m31687e("Content-Encoding");
    }

    /* renamed from: z */
    public String m31632z() {
        return m31687e("Server");
    }

    /* renamed from: A */
    public long m31803A() {
        return m31680f("Date");
    }

    /* renamed from: B */
    public String m31802B() {
        return m31687e("Cache-Control");
    }

    /* renamed from: C */
    public String m31801C() {
        return m31687e("ETag");
    }

    /* renamed from: D */
    public long m31800D() {
        return m31680f("Expires");
    }

    /* renamed from: E */
    public long m31799E() {
        return m31680f("Last-Modified");
    }

    /* renamed from: F */
    public String m31798F() {
        return m31687e("Location");
    }

    /* renamed from: o */
    public WTHttpRequest m31652o(String str) {
        return m31749a("Authorization", str);
    }

    /* renamed from: p */
    public WTHttpRequest m31650p(String str) {
        return m31749a("Proxy-Authorization", str);
    }

    /* renamed from: d */
    public WTHttpRequest m31693d(String str, String str2) {
        return m31652o("Basic " + C12017a.m31623a(str + ':' + str2));
    }

    /* renamed from: e */
    public WTHttpRequest m31686e(String str, String str2) {
        return m31650p("Basic " + C12017a.m31623a(str + ':' + str2));
    }

    /* renamed from: a */
    public WTHttpRequest m31779a(long j) {
        m31781a().setIfModifiedSince(j);
        return this;
    }

    /* renamed from: q */
    public WTHttpRequest m31648q(String str) {
        return m31749a("If-None-Match", str);
    }

    /* renamed from: r */
    public WTHttpRequest m31646r(String str) {
        return m31679f(str, null);
    }

    /* renamed from: f */
    public WTHttpRequest m31679f(String str, String str2) {
        if (str2 == null || str2.length() <= 0) {
            return m31749a("Content-Type", str);
        }
        return m31749a("Content-Type", str + "; charset=" + str2);
    }

    /* renamed from: G */
    public String m31797G() {
        return m31687e("Content-Type");
    }

    /* renamed from: H */
    public int m31796H() {
        return m31674g("Content-Length");
    }

    /* renamed from: s */
    public WTHttpRequest m31644s(String str) {
        return m31676g(Integer.parseInt(str));
    }

    /* renamed from: g */
    public WTHttpRequest m31676g(int i) {
        m31781a().setFixedLengthStreamingMode(i);
        return this;
    }

    /* renamed from: t */
    public WTHttpRequest m31642t(String str) {
        return m31749a("Accept", str);
    }

    /* renamed from: I */
    public WTHttpRequest m31795I() {
        return m31642t("application/json");
    }

    /* renamed from: a */
    protected WTHttpRequest m31772a(final InputStream inputStream, final OutputStream outputStream) throws IOException {
        return new AbstractC12018b<WTHttpRequest>(inputStream, this.f40816R) { // from class: com.success.wtsecret.network.WTHttpRequest.9
            /* renamed from: a */
            public WTHttpRequest mo31616b() throws IOException {
                byte[] bArr = new byte[WTHttpRequest.this.f40818T];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        return WTHttpRequest.this;
                    }
                    outputStream.write(bArr, 0, read);
                    WTHttpRequest.this.f40820V += read;
                    WTHttpRequest.this.f40823Y.mo31612a(WTHttpRequest.this.f40820V, WTHttpRequest.this.f40819U);
                }
            }
        }.call();
    }

    /* renamed from: a */
    protected WTHttpRequest m31768a(final Reader reader, final Writer writer) throws IOException {
        return new AbstractC12018b<WTHttpRequest>(reader, this.f40816R) { // from class: com.success.wtsecret.network.WTHttpRequest.10
            /* renamed from: a */
            public WTHttpRequest mo31616b() throws IOException {
                char[] cArr = new char[WTHttpRequest.this.f40818T];
                while (true) {
                    int read = reader.read(cArr);
                    if (read == -1) {
                        return WTHttpRequest.this;
                    }
                    writer.write(cArr, 0, read);
                    WTHttpRequest.this.f40820V += read;
                    WTHttpRequest.this.f40823Y.mo31612a(WTHttpRequest.this.f40820V, -1L);
                }
            }
        }.call();
    }

    /* renamed from: a */
    public WTHttpRequest m31777a(AbstractC12024g gVar) {
        if (gVar == null) {
            this.f40823Y = AbstractC12024g.f40852a;
        } else {
            this.f40823Y = gVar;
        }
        return this;
    }

    /* renamed from: b */
    private WTHttpRequest m31727b(long j) {
        if (this.f40819U == -1) {
            this.f40819U = 0L;
        }
        this.f40819U += j;
        return this;
    }

    /* renamed from: J */
    protected WTHttpRequest m31794J() throws IOException {
        m31777a((AbstractC12024g) null);
        C12023f fVar = this.f40813O;
        if (fVar == null) {
            return this;
        }
        if (this.f40814P) {
            fVar.m31613a("\r\n--00content0boundary00--\r\n");
        }
        if (this.f40816R) {
            try {
                this.f40813O.close();
            } catch (IOException unused) {
            }
        } else {
            this.f40813O.close();
        }
        this.f40813O = null;
        return this;
    }

    /* renamed from: K */
    protected WTHttpRequest m31793K() throws HttpRequestException {
        try {
            return m31794J();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: L */
    protected WTHttpRequest m31792L() throws IOException {
        if (this.f40813O != null) {
            return this;
        }
        m31781a().setDoOutput(true);
        this.f40813O = new C12023f(m31781a().getOutputStream(), m31703c(m31781a().getRequestProperty("Content-Type"), "charset"), this.f40818T);
        return this;
    }

    /* renamed from: M */
    protected WTHttpRequest m31791M() throws IOException {
        if (!this.f40814P) {
            this.f40814P = true;
            m31646r(f40778F).m31792L();
            this.f40813O.m31613a("--00content0boundary00\r\n");
        } else {
            this.f40813O.m31613a("\r\n--00content0boundary00\r\n");
        }
        return this;
    }

    /* renamed from: g */
    protected WTHttpRequest m31673g(String str, String str2) throws IOException {
        return m31746a(str, str2, (String) null);
    }

    /* renamed from: a */
    protected WTHttpRequest m31746a(String str, String str2, String str3) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("form-data; name=\"");
        sb.append(str);
        if (str2 != null) {
            sb.append("\"; filename=\"");
            sb.append(str2);
        }
        sb.append(C19749ac.f60351a);
        m31665i(Headers.f8278b, sb.toString());
        if (str3 != null) {
            m31665i("Content-Type", str3);
        }
        return m31670h("\r\n");
    }

    /* renamed from: h */
    public WTHttpRequest m31668h(String str, String str2) {
        return m31717b(str, (String) null, str2);
    }

    /* renamed from: b */
    public WTHttpRequest m31717b(String str, String str2, String str3) throws HttpRequestException {
        return m31743a(str, str2, (String) null, str3);
    }

    /* renamed from: a */
    public WTHttpRequest m31743a(String str, String str2, String str3, String str4) throws HttpRequestException {
        try {
            m31791M();
            m31746a(str, str2, str3);
            this.f40813O.m31613a(str4);
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: b */
    public WTHttpRequest m31719b(String str, Number number) throws HttpRequestException {
        return m31747a(str, (String) null, number);
    }

    /* renamed from: a */
    public WTHttpRequest m31747a(String str, String str2, Number number) throws HttpRequestException {
        return m31717b(str, str2, number != null ? number.toString() : null);
    }

    /* renamed from: a */
    public WTHttpRequest m31752a(String str, File file) throws HttpRequestException {
        return m31748a(str, (String) null, file);
    }

    /* renamed from: a */
    public WTHttpRequest m31748a(String str, String str2, File file) throws HttpRequestException {
        return m31745a(str, str2, (String) null, file);
    }

    /* renamed from: a */
    public WTHttpRequest m31745a(String str, String str2, String str3, File file) throws HttpRequestException {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            m31727b(file.length());
            return m31744a(str, str2, str3, bufferedInputStream);
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public WTHttpRequest m31751a(String str, InputStream inputStream) throws HttpRequestException {
        return m31744a(str, (String) null, (String) null, inputStream);
    }

    /* renamed from: a */
    public WTHttpRequest m31744a(String str, String str2, String str3, InputStream inputStream) throws HttpRequestException {
        try {
            m31791M();
            m31746a(str, str2, str3);
            m31772a(inputStream, (OutputStream) this.f40813O);
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: i */
    public WTHttpRequest m31665i(String str, String str2) throws HttpRequestException {
        return m31670h((CharSequence) str).m31670h(": ").m31670h((CharSequence) str2).m31670h("\r\n");
    }

    /* renamed from: b */
    public WTHttpRequest m31725b(File file) throws HttpRequestException {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            m31727b(file.length());
            return m31773a((InputStream) bufferedInputStream);
        } catch (FileNotFoundException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public WTHttpRequest m31731a(byte[] bArr) throws HttpRequestException {
        if (bArr != null) {
            m31727b(bArr.length);
        }
        return m31773a((InputStream) new ByteArrayInputStream(bArr));
    }

    /* renamed from: a */
    public WTHttpRequest m31773a(InputStream inputStream) throws HttpRequestException {
        try {
            m31792L();
            m31772a(inputStream, (OutputStream) this.f40813O);
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public WTHttpRequest m31769a(final Reader reader) throws HttpRequestException {
        try {
            m31792L();
            C12023f fVar = this.f40813O;
            final OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fVar, fVar.f40851a.charset());
            return new AbstractC12021d<WTHttpRequest>(outputStreamWriter) { // from class: com.success.wtsecret.network.WTHttpRequest.2
                /* JADX INFO: Access modifiers changed from: protected */
                /* renamed from: a */
                public WTHttpRequest mo31616b() throws IOException {
                    return WTHttpRequest.this.m31768a(reader, outputStreamWriter);
                }
            }.call();
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: h */
    public WTHttpRequest m31670h(CharSequence charSequence) throws HttpRequestException {
        try {
            m31792L();
            this.f40813O.m31613a(charSequence.toString());
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: N */
    public OutputStreamWriter m31790N() throws HttpRequestException {
        try {
            m31792L();
            return new OutputStreamWriter(this.f40813O, this.f40813O.f40851a.charset());
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: b */
    public WTHttpRequest m31713b(Map<?, ?> map) throws HttpRequestException {
        return m31736a(map, "UTF-8");
    }

    /* renamed from: b */
    public WTHttpRequest m31714b(Map.Entry<?, ?> entry) throws HttpRequestException {
        return m31738a(entry, "UTF-8");
    }

    /* renamed from: a */
    public WTHttpRequest m31738a(Map.Entry<?, ?> entry, String str) throws HttpRequestException {
        return m31757a(entry.getKey(), entry.getValue(), str);
    }

    /* renamed from: a */
    public WTHttpRequest m31758a(Object obj, Object obj2) throws HttpRequestException {
        return m31757a(obj, obj2, "UTF-8");
    }

    /* renamed from: a */
    public WTHttpRequest m31757a(Object obj, Object obj2, String str) throws HttpRequestException {
        boolean z = !this.f40815Q;
        if (z) {
            m31679f("application/x-www-form-urlencoded", str);
            this.f40815Q = true;
        }
        String v = m31638v(str);
        try {
            m31792L();
            if (!z) {
                this.f40813O.write(38);
            }
            this.f40813O.m31613a(URLEncoder.encode(obj.toString(), v));
            this.f40813O.write(61);
            if (obj2 != null) {
                this.f40813O.m31613a(URLEncoder.encode(obj2.toString(), v));
            }
            return this;
        } catch (IOException e) {
            throw new HttpRequestException(e);
        }
    }

    /* renamed from: a */
    public WTHttpRequest m31736a(Map<?, ?> map, String str) throws HttpRequestException {
        if (!map.isEmpty()) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                m31738a(entry, str);
            }
        }
        return this;
    }

    /* renamed from: O */
    public WTHttpRequest m31789O() throws HttpRequestException {
        HttpURLConnection a = m31781a();
        if (a instanceof HttpsURLConnection) {
            ((HttpsURLConnection) a).setSSLSocketFactory(m31785S());
        }
        return this;
    }

    /* renamed from: P */
    public WTHttpRequest m31788P() {
        HttpURLConnection a = m31781a();
        if (a instanceof HttpsURLConnection) {
            ((HttpsURLConnection) a).setHostnameVerifier(m31784T());
        }
        return this;
    }

    /* renamed from: Q */
    public URL m31787Q() {
        return m31781a().getURL();
    }

    /* renamed from: R */
    public String m31786R() {
        return m31781a().getRequestMethod();
    }

    /* renamed from: b */
    public WTHttpRequest m31720b(String str, int i) {
        if (this.f40810L == null) {
            this.f40821W = str;
            this.f40822X = i;
            return this;
        }
        throw new IllegalStateException("The connection has already been created. This method must be called before reading or writing to the request.");
    }

    /* renamed from: e */
    public WTHttpRequest m31684e(boolean z) {
        m31781a().setInstanceFollowRedirects(z);
        return this;
    }

    /* renamed from: b */
    public static String m31712b(Map map, String str) {
        ArrayList arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        String str2 = "";
        for (int i = 0; i < arrayList.size(); i++) {
            str2 = str2 + arrayList.get(i) + "=" + map.get(arrayList.get(i));
            if (i != arrayList.size() - 1) {
                str2 = str2 + C2773a.f5664b;
            }
        }
        String str3 = "GET";
        URI uri = null;
        try {
            uri = new URI(str);
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        return m31636w(m31634x((str3 + uri.getPath() + "?") + str2).replaceAll("\r|\n", ""));
    }

    /* renamed from: w */
    private static String m31636w(String str) {
        try {
            return URLEncoder.encode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: x */
    private static String m31634x(String str) {
        Mac mac;
        SecretKeySpec secretKeySpec;
        byte[] bArr = null;
        try {
            mac = Mac.getInstance(Constants.f8359l);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            mac = null;
        }
        try {
            secretKeySpec = new SecretKeySpec(C12034g.m31585a().m31576i().getBytes("UTF-8"), mac.getAlgorithm());
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            secretKeySpec = null;
        }
        try {
            mac.init(secretKeySpec);
        } catch (InvalidKeyException e3) {
            e3.printStackTrace();
        }
        try {
            bArr = mac.doFinal(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e4) {
            e4.printStackTrace();
        }
        return C11993a.m31848b(bArr, 0);
    }
}
