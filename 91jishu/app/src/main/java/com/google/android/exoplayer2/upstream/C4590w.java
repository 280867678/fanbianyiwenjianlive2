package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.google.android.exoplayer2.upstream.AbstractC4498c0;
import com.just.agentweb.AgentWebPermissions;
import com.just.agentweb.WebIndicator;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p182b.p183a.AbstractC2646h;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.upstream.w */
/* loaded from: classes.dex */
public class C4590w extends AbstractC4531i implements AbstractC4498c0 {

    /* renamed from: f */
    private static final Pattern f17614f = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: g */
    private final boolean f17615g;

    /* renamed from: h */
    private final int f17616h;

    /* renamed from: i */
    private final int f17617i;

    /* renamed from: j */
    private final String f17618j;

    /* renamed from: k */
    private final AbstractC4498c0.C4505g f17619k;

    /* renamed from: l */
    private final AbstractC4498c0.C4505g f17620l;

    /* renamed from: m */
    private AbstractC2646h<String> f17621m;

    /* renamed from: n */
    private C4580r f17622n;

    /* renamed from: o */
    private HttpURLConnection f17623o;

    /* renamed from: p */
    private InputStream f17624p;

    /* renamed from: q */
    private byte[] f17625q;

    /* renamed from: r */
    private boolean f17626r;

    /* renamed from: s */
    private int f17627s;

    /* renamed from: t */
    private long f17628t;

    /* renamed from: u */
    private long f17629u;

    /* renamed from: v */
    private long f17630v;

    /* renamed from: w */
    private long f17631w;

    /* renamed from: com.google.android.exoplayer2.upstream.w$b */
    /* loaded from: classes.dex */
    public static final class C4592b implements AbstractC4498c0.AbstractC4501c {

        /* renamed from: b */
        private AbstractC4539l0 f17633b;

        /* renamed from: c */
        private AbstractC2646h<String> f17634c;

        /* renamed from: d */
        private String f17635d;

        /* renamed from: g */
        private boolean f17638g;

        /* renamed from: a */
        private final AbstractC4498c0.C4505g f17632a = new AbstractC4498c0.C4505g();

        /* renamed from: e */
        private int f17636e = WebIndicator.MAX_UNIFORM_SPEED_DURATION;

        /* renamed from: f */
        private int f17637f = WebIndicator.MAX_UNIFORM_SPEED_DURATION;

        @Override // com.google.android.exoplayer2.upstream.AbstractC4498c0.AbstractC4501c, com.google.android.exoplayer2.upstream.AbstractC4576o.AbstractC4577a
        /* renamed from: a */
        public C4590w mo26626createDataSource() {
            C4590w c4590w = new C4590w(this.f17635d, this.f17636e, this.f17637f, this.f17638g, this.f17632a, this.f17634c);
            AbstractC4539l0 abstractC4539l0 = this.f17633b;
            if (abstractC4539l0 != null) {
                c4590w.mo10947d(abstractC4539l0);
            }
            return c4590w;
        }

        /* renamed from: b */
        public C4592b m10953b(String str) {
            this.f17635d = str;
            return this;
        }
    }

    @Deprecated
    public C4590w(String str, int i, int i2, boolean z, AbstractC4498c0.C4505g c4505g) {
        this(str, i, i2, z, c4505g, null);
    }

    private C4590w(String str, int i, int i2, boolean z, AbstractC4498c0.C4505g c4505g, AbstractC2646h<String> abstractC2646h) {
        super(true);
        this.f17618j = str;
        this.f17616h = i;
        this.f17617i = i2;
        this.f17615g = z;
        this.f17619k = c4505g;
        this.f17621m = abstractC2646h;
        this.f17620l = new AbstractC4498c0.C4505g();
    }

    /* renamed from: A */
    private static void m10965A(HttpURLConnection httpURLConnection, long j) {
        int i;
        if (httpURLConnection != null && (i = C2476p0.f10472a) >= 19 && i <= 20) {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                if (j == -1) {
                    if (inputStream.read() == -1) {
                        return;
                    }
                } else if (j <= IjkMediaMeta.AV_CH_TOP_CENTER) {
                    return;
                }
                String name = inputStream.getClass().getName();
                if (!"com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) && !"com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                    return;
                }
                Method declaredMethod = ((Class) C2445f.m17560e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: C */
    private int m10963C(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17629u;
        if (j != -1) {
            long j2 = j - this.f17631w;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = ((InputStream) C2476p0.m17387i(this.f17624p)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17629u != -1) {
                throw new EOFException();
            }
            return -1;
        }
        this.f17631w += read;
        m11192p(read);
        return read;
    }

    /* renamed from: D */
    private void m10962D() {
        if (this.f17630v == this.f17628t) {
            return;
        }
        if (this.f17625q == null) {
            this.f17625q = new byte[4096];
        }
        while (true) {
            long j = this.f17630v;
            long j2 = this.f17628t;
            if (j == j2) {
                return;
            }
            int read = ((InputStream) C2476p0.m17387i(this.f17624p)).read(this.f17625q, 0, (int) Math.min(j2 - j, this.f17625q.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (read == -1) {
                throw new EOFException();
            }
            this.f17630v += read;
            m11192p(read);
        }
    }

    /* renamed from: u */
    private void m10960u() {
        HttpURLConnection httpURLConnection = this.f17623o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                C2485u.m17300d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f17623o = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0044  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long m10959v(HttpURLConnection httpURLConnection) {
        long parseLong;
        String headerField;
        String headerField2 = httpURLConnection.getHeaderField("Content-Length");
        if (!TextUtils.isEmpty(headerField2)) {
            try {
                parseLong = Long.parseLong(headerField2);
            } catch (NumberFormatException unused) {
                StringBuilder sb = new StringBuilder(String.valueOf(headerField2).length() + 28);
                sb.append("Unexpected Content-Length [");
                sb.append(headerField2);
                sb.append("]");
                C2485u.m17301c("DefaultHttpDataSource", sb.toString());
            }
            headerField = httpURLConnection.getHeaderField("Content-Range");
            if (!TextUtils.isEmpty(headerField)) {
                return parseLong;
            }
            Matcher matcher = f17614f.matcher(headerField);
            if (!matcher.find()) {
                return parseLong;
            }
            try {
                long parseLong2 = (Long.parseLong((String) C2445f.m17560e(matcher.group(2))) - Long.parseLong((String) C2445f.m17560e(matcher.group(1)))) + 1;
                if (parseLong < 0) {
                    return parseLong2;
                }
                if (parseLong == parseLong2) {
                    return parseLong;
                }
                StringBuilder sb2 = new StringBuilder(String.valueOf(headerField2).length() + 26 + String.valueOf(headerField).length());
                sb2.append("Inconsistent headers [");
                sb2.append(headerField2);
                sb2.append("] [");
                sb2.append(headerField);
                sb2.append("]");
                C2485u.m17296h("DefaultHttpDataSource", sb2.toString());
                return Math.max(parseLong, parseLong2);
            } catch (NumberFormatException unused2) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(headerField).length() + 27);
                sb3.append("Unexpected Content-Range [");
                sb3.append(headerField);
                sb3.append("]");
                C2485u.m17301c("DefaultHttpDataSource", sb3.toString());
                return parseLong;
            }
        }
        parseLong = -1;
        headerField = httpURLConnection.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
        }
    }

    /* renamed from: w */
    private static URL m10958w(URL url, String str) {
        if (str != null) {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if ("https".equals(protocol) || "http".equals(protocol)) {
                return url2;
            }
            String valueOf = String.valueOf(protocol);
            throw new ProtocolException(valueOf.length() != 0 ? "Unsupported protocol redirect: ".concat(valueOf) : new String("Unsupported protocol redirect: "));
        }
        throw new ProtocolException("Null location redirect");
    }

    /* renamed from: x */
    private static boolean m10957x(HttpURLConnection httpURLConnection) {
        return Constants.CP_GZIP.equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* renamed from: y */
    private HttpURLConnection m10956y(C4580r c4580r) {
        HttpURLConnection m10955z;
        C4580r c4580r2 = c4580r;
        URL url = new URL(c4580r2.f17541a.toString());
        int i = c4580r2.f17543c;
        byte[] bArr = c4580r2.f17544d;
        long j = c4580r2.f17547g;
        long j2 = c4580r2.f17548h;
        boolean m11021d = c4580r2.m11021d(1);
        if (!this.f17615g) {
            return m10955z(url, i, bArr, j, j2, m11021d, true, c4580r2.f17545e);
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i2 > 20) {
                StringBuilder sb = new StringBuilder(31);
                sb.append("Too many redirects: ");
                sb.append(i3);
                throw new NoRouteToHostException(sb.toString());
            }
            byte[] bArr2 = bArr;
            long j3 = j2;
            long j4 = j;
            m10955z = m10955z(url, i, bArr, j, j2, m11021d, false, c4580r2.f17545e);
            int responseCode = m10955z.getResponseCode();
            String headerField = m10955z.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
            if ((i == 1 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                m10955z.disconnect();
                url = m10958w(url, headerField);
            } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                break;
            } else {
                m10955z.disconnect();
                url = m10958w(url, headerField);
                bArr2 = null;
                i = 1;
            }
            i2 = i3;
            bArr = bArr2;
            j2 = j3;
            j = j4;
            c4580r2 = c4580r;
        }
        return m10955z;
    }

    /* renamed from: z */
    private HttpURLConnection m10955z(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) {
        HttpURLConnection m10964B = m10964B(url);
        m10964B.setConnectTimeout(this.f17616h);
        m10964B.setReadTimeout(this.f17617i);
        HashMap hashMap = new HashMap();
        AbstractC4498c0.C4505g c4505g = this.f17619k;
        if (c4505g != null) {
            hashMap.putAll(c4505g.m11237a());
        }
        hashMap.putAll(this.f17620l.m11237a());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            m10964B.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j != 0 || j2 != -1) {
            StringBuilder sb = new StringBuilder(27);
            sb.append("bytes=");
            sb.append(j);
            sb.append("-");
            String sb2 = sb.toString();
            if (j2 != -1) {
                String valueOf = String.valueOf(sb2);
                StringBuilder sb3 = new StringBuilder(valueOf.length() + 20);
                sb3.append(valueOf);
                sb3.append((j + j2) - 1);
                sb2 = sb3.toString();
            }
            m10964B.setRequestProperty("Range", sb2);
        }
        String str = this.f17618j;
        if (str != null) {
            m10964B.setRequestProperty("User-Agent", str);
        }
        m10964B.setRequestProperty("Accept-Encoding", z ? Constants.CP_GZIP : "identity");
        m10964B.setInstanceFollowRedirects(z2);
        m10964B.setDoOutput(bArr != null);
        m10964B.setRequestMethod(C4580r.m11022c(i));
        if (bArr != null) {
            m10964B.setFixedLengthStreamingMode(bArr.length);
            m10964B.connect();
            OutputStream outputStream = m10964B.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            m10964B.connect();
        }
        return m10964B;
    }

    /* renamed from: B */
    HttpURLConnection m10964B(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076 A[Catch: IOException -> 0x0087, TRY_LEAVE, TryCatch #0 {IOException -> 0x0087, blocks: (B:31:0x006e, B:33:0x0076), top: B:30:0x006e }] */
    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo7225a(C4580r c4580r) {
        byte[] bArr;
        this.f17622n = c4580r;
        long j = 0;
        this.f17631w = 0L;
        this.f17630v = 0L;
        m11190r(c4580r);
        try {
            HttpURLConnection m10956y = m10956y(c4580r);
            this.f17623o = m10956y;
            try {
                this.f17627s = m10956y.getResponseCode();
                String responseMessage = m10956y.getResponseMessage();
                int i = this.f17627s;
                if (i < 200 || i > 299) {
                    Map<String, List<String>> headerFields = m10956y.getHeaderFields();
                    InputStream errorStream = m10956y.getErrorStream();
                    try {
                        bArr = errorStream != null ? C2476p0.m17418S0(errorStream) : C2476p0.f10477f;
                    } catch (IOException unused) {
                        bArr = C2476p0.f10477f;
                    }
                    byte[] bArr2 = bArr;
                    m10960u();
                    AbstractC4498c0.C4504f c4504f = new AbstractC4498c0.C4504f(this.f17627s, responseMessage, headerFields, c4580r, bArr2);
                    if (this.f17627s == 416) {
                        c4504f.initCause(new C4578p(0));
                    }
                    throw c4504f;
                }
                String contentType = m10956y.getContentType();
                AbstractC2646h<String> abstractC2646h = this.f17621m;
                if (abstractC2646h != null && !abstractC2646h.apply(contentType)) {
                    m10960u();
                    throw new AbstractC4498c0.C4503e(contentType, c4580r);
                }
                if (this.f17627s == 200) {
                    long j2 = c4580r.f17547g;
                    if (j2 != 0) {
                        j = j2;
                    }
                }
                this.f17628t = j;
                boolean m10957x = m10957x(m10956y);
                long j3 = c4580r.f17548h;
                try {
                    if (!m10957x) {
                        long j4 = -1;
                        if (j3 == -1) {
                            long m10959v = m10959v(m10956y);
                            if (m10959v != -1) {
                                j4 = m10959v - this.f17628t;
                            }
                            this.f17629u = j4;
                            this.f17624p = m10956y.getInputStream();
                            if (m10957x) {
                                this.f17624p = new GZIPInputStream(this.f17624p);
                            }
                            this.f17626r = true;
                            m11189s(c4580r);
                            return this.f17629u;
                        }
                    }
                    this.f17624p = m10956y.getInputStream();
                    if (m10957x) {
                    }
                    this.f17626r = true;
                    m11189s(c4580r);
                    return this.f17629u;
                } catch (IOException e) {
                    m10960u();
                    throw new AbstractC4498c0.C4502d(e, c4580r, 1);
                }
                this.f17629u = j3;
            } catch (IOException e2) {
                m10960u();
                throw new AbstractC4498c0.C4502d("Unable to connect", e2, c4580r, 1);
            }
        } catch (IOException e3) {
            String message = e3.getMessage();
            if (message != null && C2476p0.m17414U0(message).matches("cleartext http traffic.*not permitted.*")) {
                throw new AbstractC4498c0.C4500b(e3, c4580r);
            }
            throw new AbstractC4498c0.C4502d("Unable to connect", e3, c4580r, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    public void close() {
        try {
            InputStream inputStream = this.f17624p;
            if (inputStream != null) {
                m10965A(this.f17623o, m10961t());
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new AbstractC4498c0.C4502d(e, (C4580r) C2476p0.m17387i(this.f17622n), 3);
                }
            }
        } finally {
            this.f17624p = null;
            m10960u();
            if (this.f17626r) {
                this.f17626r = false;
                m11191q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4531i, com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: j */
    public Map<String, List<String>> mo7224j() {
        HttpURLConnection httpURLConnection = this.f17623o;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o
    /* renamed from: n */
    public Uri mo7223n() {
        HttpURLConnection httpURLConnection = this.f17623o;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4536k
    public int read(byte[] bArr, int i, int i2) {
        try {
            m10962D();
            return m10963C(bArr, i, i2);
        } catch (IOException e) {
            throw new AbstractC4498c0.C4502d(e, (C4580r) C2476p0.m17387i(this.f17622n), 2);
        }
    }

    /* renamed from: t */
    protected final long m10961t() {
        long j = this.f17629u;
        return j == -1 ? j : j - this.f17631w;
    }
}
