package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.text.TextUtils;
import com.efs.sdk.base.Constants;
import com.google.android.exoplayer2.upstream.AbstractC4476c0;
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
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p182b.p183a.AbstractC2628h;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.upstream.w */
/* loaded from: classes.dex */
public class C4568w extends AbstractC4509i implements AbstractC4476c0 {

    /* renamed from: f */
    private static final Pattern f17601f = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");

    /* renamed from: g */
    private final boolean f17602g;

    /* renamed from: h */
    private final int f17603h;

    /* renamed from: i */
    private final int f17604i;

    /* renamed from: j */
    private final String f17605j;

    /* renamed from: k */
    private final AbstractC4476c0.C4483g f17606k;

    /* renamed from: l */
    private final AbstractC4476c0.C4483g f17607l;

    /* renamed from: m */
    private AbstractC2628h<String> f17608m;

    /* renamed from: n */
    private C4558r f17609n;

    /* renamed from: o */
    private HttpURLConnection f17610o;

    /* renamed from: p */
    private InputStream f17611p;

    /* renamed from: q */
    private byte[] f17612q;

    /* renamed from: r */
    private boolean f17613r;

    /* renamed from: s */
    private int f17614s;

    /* renamed from: t */
    private long f17615t;

    /* renamed from: u */
    private long f17616u;

    /* renamed from: v */
    private long f17617v;

    /* renamed from: w */
    private long f17618w;

    /* renamed from: com.google.android.exoplayer2.upstream.w$b */
    /* loaded from: classes.dex */
    public static final class C4570b implements AbstractC4476c0.AbstractC4479c {

        /* renamed from: b */
        private AbstractC4517l0 f17620b;

        /* renamed from: c */
        private AbstractC2628h<String> f17621c;

        /* renamed from: d */
        private String f17622d;

        /* renamed from: g */
        private boolean f17625g;

        /* renamed from: a */
        private final AbstractC4476c0.C4483g f17619a = new AbstractC4476c0.C4483g();

        /* renamed from: e */
        private int f17623e = WebIndicator.MAX_UNIFORM_SPEED_DURATION;

        /* renamed from: f */
        private int f17624f = WebIndicator.MAX_UNIFORM_SPEED_DURATION;

        @Override // com.google.android.exoplayer2.upstream.AbstractC4476c0.AbstractC4479c, com.google.android.exoplayer2.upstream.AbstractC4554o.AbstractC4555a
        /* renamed from: a */
        public C4568w mo33091createDataSource() {
            C4568w c4568w = new C4568w(this.f17622d, this.f17623e, this.f17624f, this.f17625g, this.f17619a, this.f17621c);
            AbstractC4517l0 abstractC4517l0 = this.f17620b;
            if (abstractC4517l0 != null) {
                c4568w.mo8484d(abstractC4517l0);
            }
            return c4568w;
        }

        /* renamed from: b */
        public C4570b mo15888b(String str) {
            this.f17622d = str;
            return this;
        }
    }

    @Deprecated
    public C4568w(String str, int i, int i2, boolean z, AbstractC4476c0.C4483g c4483g) {
        this(str, i, i2, z, c4483g, null);
    }

    private C4568w(String str, int i, int i2, boolean z, AbstractC4476c0.C4483g c4483g, AbstractC2628h<String> abstractC2628h) {
        super(true);
        this.f17605j = str;
        this.f17603h = i;
        this.f17604i = i2;
        this.f17602g = z;
        this.f17606k = c4483g;
        this.f17608m = abstractC2628h;
        this.f17607l = new AbstractC4476c0.C4483g();
    }

    /* renamed from: A */
    private static void m19808A(HttpURLConnection httpURLConnection, long j) {
        int i;
        if (httpURLConnection != null && (i = C2458p0.f10466a) >= 19 && i <= 20) {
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
                Method declaredMethod = ((Class) C2427f.m11766e(inputStream.getClass().getSuperclass())).getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: C */
    private int m19809C(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f17616u;
        if (j != -1) {
            long j2 = j - this.f17618w;
            if (j2 == 0) {
                return -1;
            }
            i2 = (int) Math.min(i2, j2);
        }
        int read = ((InputStream) C2458p0.m11962i(this.f17611p)).read(bArr, i, i2);
        if (read == -1) {
            if (this.f17616u != -1) {
                throw new EOFException();
            }
            return -1;
        }
        this.f17618w += read;
        mo15753p(read);
        return read;
    }

    /* renamed from: D */
    private void m19810D() {
        if (this.f17617v == this.f17615t) {
            return;
        }
        if (this.f17612q == null) {
            this.f17612q = new byte[4096];
        }
        while (true) {
            long j = this.f17617v;
            long j2 = this.f17615t;
            if (j == j2) {
                return;
            }
            int read = ((InputStream) C2458p0.m11962i(this.f17611p)).read(this.f17612q, 0, (int) Math.min(j2 - j, this.f17612q.length));
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            if (read == -1) {
                throw new EOFException();
            }
            this.f17617v += read;
            mo15753p(read);
        }
    }

    /* renamed from: u */
    private void m19811u() {
        HttpURLConnection httpURLConnection = this.f17610o;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                C2467u.m12050d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
            this.f17610o = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0044  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long m19812v(HttpURLConnection httpURLConnection) {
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
                C2467u.m12049c("DefaultHttpDataSource", sb.toString());
            }
            headerField = httpURLConnection.getHeaderField("Content-Range");
            if (!TextUtils.isEmpty(headerField)) {
                return parseLong;
            }
            Matcher matcher = f17601f.matcher(headerField);
            if (!matcher.find()) {
                return parseLong;
            }
            try {
                long parseLong2 = (Long.parseLong((String) C2427f.m11766e(matcher.group(2))) - Long.parseLong((String) C2427f.m11766e(matcher.group(1)))) + 1;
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
                C2467u.m12054h("DefaultHttpDataSource", sb2.toString());
                return Math.max(parseLong, parseLong2);
            } catch (NumberFormatException unused2) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(headerField).length() + 27);
                sb3.append("Unexpected Content-Range [");
                sb3.append(headerField);
                sb3.append("]");
                C2467u.m12049c("DefaultHttpDataSource", sb3.toString());
                return parseLong;
            }
        }
        parseLong = -1;
        headerField = httpURLConnection.getHeaderField("Content-Range");
        if (!TextUtils.isEmpty(headerField)) {
        }
    }

    /* renamed from: w */
    private static URL m19813w(URL url, String str) {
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
    private static boolean m19814x(HttpURLConnection httpURLConnection) {
        return Constants.CP_GZIP.equalsIgnoreCase(httpURLConnection.getHeaderField("Content-Encoding"));
    }

    /* renamed from: y */
    private HttpURLConnection m19815y(C4558r c4558r) {
        HttpURLConnection m19816z;
        C4558r c4558r2 = c4558r;
        URL url = new URL(c4558r2.f17528a.toString());
        int i = c4558r2.f17530c;
        byte[] bArr = c4558r2.f17531d;
        long j = c4558r2.f17534g;
        long j2 = c4558r2.f17535h;
        boolean mo15862d = c4558r2.mo15862d(1);
        if (!this.f17602g) {
            return m19816z(url, i, bArr, j, j2, mo15862d, true, c4558r2.f17532e);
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
            m19816z = m19816z(url, i, bArr, j, j2, mo15862d, false, c4558r2.f17532e);
            int responseCode = m19816z.getResponseCode();
            String headerField = m19816z.getHeaderField(AgentWebPermissions.ACTION_LOCATION);
            if ((i == 1 || i == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                m19816z.disconnect();
                url = m19813w(url, headerField);
            } else if (i != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                break;
            } else {
                m19816z.disconnect();
                url = m19813w(url, headerField);
                bArr2 = null;
                i = 1;
            }
            i2 = i3;
            bArr = bArr2;
            j2 = j3;
            j = j4;
            c4558r2 = c4558r;
        }
        return m19816z;
    }

    /* renamed from: z */
    private HttpURLConnection m19816z(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map<String, String> map) {
        HttpURLConnection mo15885B = mo15885B(url);
        mo15885B.setConnectTimeout(this.f17603h);
        mo15885B.setReadTimeout(this.f17604i);
        HashMap hashMap = new HashMap();
        AbstractC4476c0.C4483g c4483g = this.f17606k;
        if (c4483g != null) {
            hashMap.putAll(c4483g.mo15715a());
        }
        hashMap.putAll(this.f17607l.mo15715a());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            mo15885B.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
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
            mo15885B.setRequestProperty("Range", sb2);
        }
        String str = this.f17605j;
        if (str != null) {
            mo15885B.setRequestProperty("User-Agent", str);
        }
        mo15885B.setRequestProperty("Accept-Encoding", z ? Constants.CP_GZIP : "identity");
        mo15885B.setInstanceFollowRedirects(z2);
        mo15885B.setDoOutput(bArr != null);
        mo15885B.setRequestMethod(C4558r.m19745c(i));
        if (bArr != null) {
            mo15885B.setFixedLengthStreamingMode(bArr.length);
            mo15885B.connect();
            OutputStream outputStream = mo15885B.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            mo15885B.connect();
        }
        return mo15885B;
    }

    /* renamed from: B */
    HttpURLConnection mo15885B(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076 A[Catch: IOException -> 0x0087, TRY_LEAVE, TryCatch #0 {IOException -> 0x0087, blocks: (B:31:0x006e, B:33:0x0076), top: B:30:0x006e }] */
    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo7588a(C4558r c4558r) {
        byte[] bArr;
        this.f17609n = c4558r;
        long j = 0;
        this.f17618w = 0L;
        this.f17617v = 0L;
        mo15755r(c4558r);
        try {
            HttpURLConnection m19815y = m19815y(c4558r);
            this.f17610o = m19815y;
            try {
                this.f17614s = m19815y.getResponseCode();
                String responseMessage = m19815y.getResponseMessage();
                int i = this.f17614s;
                if (i < 200 || i > 299) {
                    Map<String, List<String>> headerFields = m19815y.getHeaderFields();
                    InputStream errorStream = m19815y.getErrorStream();
                    try {
                        bArr = errorStream != null ? C2458p0.m11931S0(errorStream) : C2458p0.f10471f;
                    } catch (IOException unused) {
                        bArr = C2458p0.f10471f;
                    }
                    byte[] bArr2 = bArr;
                    m19811u();
                    AbstractC4476c0.C4482f c4482f = new AbstractC4476c0.C4482f(this.f17614s, responseMessage, headerFields, c4558r, bArr2);
                    if (this.f17614s == 416) {
                        c4482f.initCause(new C4556p(0));
                    }
                    throw c4482f;
                }
                String contentType = m19815y.getContentType();
                AbstractC2628h<String> abstractC2628h = this.f17608m;
                if (abstractC2628h != null && !abstractC2628h.apply(contentType)) {
                    m19811u();
                    throw new AbstractC4476c0.C4481e(contentType, c4558r);
                }
                if (this.f17614s == 200) {
                    long j2 = c4558r.f17534g;
                    if (j2 != 0) {
                        j = j2;
                    }
                }
                this.f17615t = j;
                boolean m19814x = m19814x(m19815y);
                long j3 = c4558r.f17535h;
                try {
                    if (!m19814x) {
                        long j4 = -1;
                        if (j3 == -1) {
                            long m19812v = m19812v(m19815y);
                            if (m19812v != -1) {
                                j4 = m19812v - this.f17615t;
                            }
                            this.f17616u = j4;
                            this.f17611p = m19815y.getInputStream();
                            if (m19814x) {
                                this.f17611p = new GZIPInputStream(this.f17611p);
                            }
                            this.f17613r = true;
                            mo15756s(c4558r);
                            return this.f17616u;
                        }
                    }
                    this.f17611p = m19815y.getInputStream();
                    if (m19814x) {
                    }
                    this.f17613r = true;
                    mo15756s(c4558r);
                    return this.f17616u;
                } catch (IOException e) {
                    m19811u();
                    throw new AbstractC4476c0.C4480d(e, c4558r, 1);
                }
                this.f17616u = j3;
            } catch (IOException e2) {
                m19811u();
                throw new AbstractC4476c0.C4480d("Unable to connect", e2, c4558r, 1);
            }
        } catch (IOException e3) {
            String message = e3.getMessage();
            if (message != null && C2458p0.m11935U0(message).matches("cleartext http traffic.*not permitted.*")) {
                throw new AbstractC4476c0.C4478b(e3, c4558r);
            }
            throw new AbstractC4476c0.C4480d("Unable to connect", e3, c4558r, 1);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    public void close() {
        try {
            InputStream inputStream = this.f17611p;
            if (inputStream != null) {
                m19808A(this.f17610o, mo15886t());
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new AbstractC4476c0.C4480d(e, (C4558r) C2458p0.m11962i(this.f17609n), 3);
                }
            }
        } finally {
            this.f17611p = null;
            m19811u();
            if (this.f17613r) {
                this.f17613r = false;
                mo15754q();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4509i, com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: j */
    public Map<String, List<String>> mo8485j() {
        HttpURLConnection httpURLConnection = this.f17610o;
        return httpURLConnection == null ? Collections.emptyMap() : httpURLConnection.getHeaderFields();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o
    /* renamed from: n */
    public Uri mo7590n() {
        HttpURLConnection httpURLConnection = this.f17610o;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4514k
    public int read(byte[] bArr, int i, int i2) {
        try {
            m19810D();
            return m19809C(bArr, i, i2);
        } catch (IOException e) {
            throw new AbstractC4476c0.C4480d(e, (C4558r) C2458p0.m11962i(this.f17609n), 2);
        }
    }

    /* renamed from: t */
    protected final long mo15886t() {
        long j = this.f17616u;
        return j == -1 ? j : j - this.f17618w;
    }
}
