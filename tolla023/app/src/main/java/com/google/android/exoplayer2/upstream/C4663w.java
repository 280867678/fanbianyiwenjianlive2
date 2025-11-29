package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.google.android.exoplayer2.upstream.AbstractC4571c0;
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
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p184b.p185a.AbstractC2670h;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.upstream.w */
/* loaded from: classes.dex */
public class C4663w extends AbstractC4604i implements AbstractC4571c0 {

    /* renamed from: f */
    private static final Pattern f17787f = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: g */
    private final boolean f17788g;

    /* renamed from: h */
    private final int f17789h;

    /* renamed from: i */
    private final int f17790i;

    /* renamed from: j */
    private final String f17791j;

    /* renamed from: k */
    private final AbstractC4571c0.C4578g f17792k;

    /* renamed from: l */
    private final AbstractC4571c0.C4578g f17793l;

    /* renamed from: m */
    private AbstractC2670h<String> f17794m;

    /* renamed from: n */
    private C4653r f17795n;

    /* renamed from: o */
    private HttpURLConnection f17796o;

    /* renamed from: p */
    private InputStream f17797p;

    /* renamed from: q */
    private byte[] f17798q;

    /* renamed from: r */
    private boolean f17799r;

    /* renamed from: s */
    private int f17800s;

    /* renamed from: t */
    private long f17801t;

    /* renamed from: u */
    private long f17802u;

    /* renamed from: v */
    private long f17803v;

    /* renamed from: w */
    private long f17804w;

    /* renamed from: com.google.android.exoplayer2.upstream.w$b */
    /* loaded from: classes.dex */
    public static final class C4665b implements AbstractC4571c0.AbstractC4574c {

        /* renamed from: b */
        private AbstractC4612l0 f17806b;

        /* renamed from: c */
        private AbstractC2670h<String> f17807c;

        /* renamed from: d */
        private String f17808d;

        /* renamed from: g */
        private boolean f17811g;

        /* renamed from: a */
        private final AbstractC4571c0.C4578g f17805a = new AbstractC4571c0.C4578g();

        /* renamed from: e */
        private int f17809e = WebIndicator.MAX_UNIFORM_SPEED_DURATION;

        /* renamed from: f */
        private int f17810f = WebIndicator.MAX_UNIFORM_SPEED_DURATION;

        @Override // com.google.android.exoplayer2.upstream.AbstractC4571c0.AbstractC4574c, com.google.android.exoplayer2.upstream.AbstractC4649o.AbstractC4650a
        /* renamed from: a */
        public C4663w mo27661createDataSource() {
            C4663w c4663w = new C4663w(this.f17808d, this.f17809e, this.f17810f, this.f17811g, this.f17805a, this.f17807c);
            AbstractC4612l0 abstractC4612l0 = this.f17806b;
            if (abstractC4612l0 != null) {
                c4663w.mo11857d(abstractC4612l0);
            }
            return c4663w;
        }

        /* renamed from: b */
        public C4665b m11863b(String str) {
            this.f17808d = str;
            return this;
        }
    }

    @Deprecated
    public C4663w(String str, int i, int i2, boolean z, AbstractC4571c0.C4578g c4578g) {
        this(str, i, i2, z, c4578g, null);
    }

    private C4663w(String str, int i, int i2, boolean z, AbstractC4571c0.C4578g c4578g, AbstractC2670h<String> abstractC2670h) {
        super(true);
        this.f17791j = str;
        this.f17789h = i;
        this.f17790i = i2;
        this.f17788g = z;
        this.f17792k = c4578g;
        this.f17794m = abstractC2670h;
        this.f17793l = new AbstractC4571c0.C4578g();
    }

    /* renamed from: A */
    private static void m11875A(HttpURLConnection httpURLConnection, long j) {
        int i;
        if (httpURLConnection != null && (i = C2500p0.f10500a) >= 19 && i <= 20) {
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
                Method declaredMethod = ((Class) C2469f.m18567e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: C */
    private int m11873C(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17802u;
        if (j != -1) {
            long j2 = j - this.f17804w;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = ((InputStream) C2500p0.m18394i(this.f17797p)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17802u != -1) {
                throw new EOFException();
            }
            return -1;
        }
        this.f17804w += read;
        m12102p(read);
        return read;
    }

    /* renamed from: D */
    private void m11872D() {
        if (this.f17803v == this.f17801t) {
            return;
        }
        if (this.f17798q == null) {
            this.f17798q = new byte[4096];
        }
        while (true) {
            long j = this.f17803v;
            long j2 = this.f17801t;
            if (j == j2) {
                return;
            }
            int read = ((InputStream) C2500p0.m18394i(this.f17797p)).read(this.f17798q, 0, (int) Math.min(j2 - j, this.f17798q.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (read == -1) {
                throw new EOFException();
            }
            this.f17803v += read;
            m12102p(read);
        }
    }

    /* renamed from: u */
    private void m11870u() {
        HttpURLConnection httpURLConnection = this.f17796o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                C2509u.m18307d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f17796o = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0044  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long m11869v(HttpURLConnection httpURLConnection) {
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
                C2509u.m18308c("DefaultHttpDataSource", sb.toString());
            }
            headerField = httpURLConnection.getHeaderField("Content-Range");
            if (!TextUtils.isEmpty(headerField)) {
                return parseLong;
            }
            Matcher matcher = f17787f.matcher(headerField);
            if (!matcher.find()) {
                return parseLong;
            }
            try {
                long parseLong2 = (Long.parseLong((String) C2469f.m18567e(matcher.group(2))) - Long.parseLong((String) C2469f.m18567e(matcher.group(1)))) + 1;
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
                C2509u.m18303h("DefaultHttpDataSource", sb2.toString());
                return Math.max(parseLong, parseLong2);
            } catch (NumberFormatException unused2) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(headerField).length() + 27);
                sb3.append("Unexpected Content-Range [");
                sb3.append(headerField);
                sb3.append("]");
                C2509u.m18308c("DefaultHttpDataSource", sb3.toString());
                return parseLong;
            }
        }
        parseLong = -1;
        headerField = httpURLConnection.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
        }
    }

    /* renamed from: w */
    private static URL m11868w(URL url, String str) {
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
    private static boolean m11867x(HttpURLConnection httpURLConnection) {
        return Constants.CP_GZIP.equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* renamed from: y */
    private HttpURLConnection m11866y(C4653r c4653r) {
        HttpURLConnection m11865z;
        C4653r c4653r2 = c4653r;
        URL url = new URL(c4653r2.f17714a.toString());
        int i = c4653r2.f17716c;
        byte[] bArr = c4653r2.f17717d;
        long j = c4653r2.f17720g;
        long j2 = c4653r2.f17721h;
        boolean m11931d = c4653r2.m11931d(1);
        if (!this.f17788g) {
            return m11865z(url, i, bArr, j, j2, m11931d, true, c4653r2.f17718e);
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
            m11865z = m11865z(url, i, bArr, j, j2, m11931d, false, c4653r2.f17718e);
            int responseCode = m11865z.getResponseCode();
            String headerField = m11865z.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
            if ((i == 1 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                m11865z.disconnect();
                url = m11868w(url, headerField);
            } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                break;
            } else {
                m11865z.disconnect();
                url = m11868w(url, headerField);
                bArr2 = null;
                i = 1;
            }
            i2 = i3;
            bArr = bArr2;
            j2 = j3;
            j = j4;
            c4653r2 = c4653r;
        }
        return m11865z;
    }

    /* renamed from: z */
    private HttpURLConnection m11865z(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) {
        HttpURLConnection m11874B = m11874B(url);
        m11874B.setConnectTimeout(this.f17789h);
        m11874B.setReadTimeout(this.f17790i);
        HashMap hashMap = new HashMap();
        AbstractC4571c0.C4578g c4578g = this.f17792k;
        if (c4578g != null) {
            hashMap.putAll(c4578g.m12147a());
        }
        hashMap.putAll(this.f17793l.m12147a());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            m11874B.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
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
            m11874B.setRequestProperty("Range", sb2);
        }
        String str = this.f17791j;
        if (str != null) {
            m11874B.setRequestProperty("User-Agent", str);
        }
        m11874B.setRequestProperty("Accept-Encoding", z ? Constants.CP_GZIP : "identity");
        m11874B.setInstanceFollowRedirects(z2);
        m11874B.setDoOutput(bArr != null);
        m11874B.setRequestMethod(C4653r.m11932c(i));
        if (bArr != null) {
            m11874B.setFixedLengthStreamingMode(bArr.length);
            m11874B.connect();
            OutputStream outputStream = m11874B.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            m11874B.connect();
        }
        return m11874B;
    }

    /* renamed from: B */
    HttpURLConnection m11874B(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076 A[Catch: IOException -> 0x0087, TRY_LEAVE, TryCatch #0 {IOException -> 0x0087, blocks: (B:31:0x006e, B:33:0x0076), top: B:30:0x006e }] */
    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo7986a(C4653r c4653r) {
        byte[] bArr;
        this.f17795n = c4653r;
        long j = 0;
        this.f17804w = 0L;
        this.f17803v = 0L;
        m12100r(c4653r);
        try {
            HttpURLConnection m11866y = m11866y(c4653r);
            this.f17796o = m11866y;
            try {
                this.f17800s = m11866y.getResponseCode();
                String responseMessage = m11866y.getResponseMessage();
                int i = this.f17800s;
                if (i < 200 || i > 299) {
                    Map<String, List<String>> headerFields = m11866y.getHeaderFields();
                    InputStream errorStream = m11866y.getErrorStream();
                    try {
                        bArr = errorStream != null ? C2500p0.m18425S0(errorStream) : C2500p0.f10505f;
                    } catch (IOException unused) {
                        bArr = C2500p0.f10505f;
                    }
                    byte[] bArr2 = bArr;
                    m11870u();
                    AbstractC4571c0.C4577f c4577f = new AbstractC4571c0.C4577f(this.f17800s, responseMessage, headerFields, c4653r, bArr2);
                    if (this.f17800s == 416) {
                        c4577f.initCause(new C4651p(0));
                    }
                    throw c4577f;
                }
                String contentType = m11866y.getContentType();
                AbstractC2670h<String> abstractC2670h = this.f17794m;
                if (abstractC2670h != null && !abstractC2670h.apply(contentType)) {
                    m11870u();
                    throw new AbstractC4571c0.C4576e(contentType, c4653r);
                }
                if (this.f17800s == 200) {
                    long j2 = c4653r.f17720g;
                    if (j2 != 0) {
                        j = j2;
                    }
                }
                this.f17801t = j;
                boolean m11867x = m11867x(m11866y);
                long j3 = c4653r.f17721h;
                try {
                    if (!m11867x) {
                        long j4 = -1;
                        if (j3 == -1) {
                            long m11869v = m11869v(m11866y);
                            if (m11869v != -1) {
                                j4 = m11869v - this.f17801t;
                            }
                            this.f17802u = j4;
                            this.f17797p = m11866y.getInputStream();
                            if (m11867x) {
                                this.f17797p = new GZIPInputStream(this.f17797p);
                            }
                            this.f17799r = true;
                            m12099s(c4653r);
                            return this.f17802u;
                        }
                    }
                    this.f17797p = m11866y.getInputStream();
                    if (m11867x) {
                    }
                    this.f17799r = true;
                    m12099s(c4653r);
                    return this.f17802u;
                } catch (IOException e) {
                    m11870u();
                    throw new AbstractC4571c0.C4575d(e, c4653r, 1);
                }
                this.f17802u = j3;
            } catch (IOException e2) {
                m11870u();
                throw new AbstractC4571c0.C4575d("Unable to connect", e2, c4653r, 1);
            }
        } catch (IOException e3) {
            String message = e3.getMessage();
            if (message != null && C2500p0.m18421U0(message).matches("cleartext http traffic.*not permitted.*")) {
                throw new AbstractC4571c0.C4573b(e3, c4653r);
            }
            throw new AbstractC4571c0.C4575d("Unable to connect", e3, c4653r, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    public void close() {
        try {
            InputStream inputStream = this.f17797p;
            if (inputStream != null) {
                m11875A(this.f17796o, m11871t());
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new AbstractC4571c0.C4575d(e, (C4653r) C2500p0.m18394i(this.f17795n), 3);
                }
            }
        } finally {
            this.f17797p = null;
            m11870u();
            if (this.f17799r) {
                this.f17799r = false;
                m12101q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4604i, com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: j */
    public Map<String, List<String>> mo7985j() {
        HttpURLConnection httpURLConnection = this.f17796o;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o
    /* renamed from: n */
    public Uri mo7984n() {
        HttpURLConnection httpURLConnection = this.f17796o;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4609k
    public int read(byte[] bArr, int i, int i2) {
        try {
            m11872D();
            return m11873C(bArr, i, i2);
        } catch (IOException e) {
            throw new AbstractC4571c0.C4575d(e, (C4653r) C2500p0.m18394i(this.f17795n), 2);
        }
    }

    /* renamed from: t */
    protected final long m11871t() {
        long j = this.f17802u;
        return j == -1 ? j : j - this.f17804w;
    }
}
