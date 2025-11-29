package d.i.a.a;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import d.g.a.a.t;
import f.d.h.a;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;

/* loaded from: classes.dex */
public abstract class b {
    private static HostnameVerifier q = new c();

    /* renamed from: a  reason: collision with root package name */
    private Context f9534a;

    /* renamed from: b  reason: collision with root package name */
    private String f9535b;

    /* renamed from: d  reason: collision with root package name */
    private int f9537d;

    /* renamed from: e  reason: collision with root package name */
    private int f9538e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f9539f;
    private HandlerThread m;
    private Handler n;

    /* renamed from: c  reason: collision with root package name */
    public String f9536c = "";

    /* renamed from: g  reason: collision with root package name */
    private int f9540g = -1;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f9541h = null;

    /* renamed from: i  reason: collision with root package name */
    private int f9542i = 10000;

    /* renamed from: j  reason: collision with root package name */
    private int f9543j = 1;

    /* renamed from: k  reason: collision with root package name */
    private int f9544k = 0;
    private boolean l = false;
    private boolean o = false;
    private HttpURLConnection p = null;

    /* loaded from: classes.dex */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (b.this.f9544k >= b.this.f9543j) {
                b.this.l = false;
                b.this.f9544k = 0;
                b.this.m.quit();
                return false;
            } else if (b.this.a()) {
                b.this.l = false;
                b.this.f9544k = 0;
                b.this.m.quit();
                return true;
            } else {
                b.this.n.sendEmptyMessageDelayed(1, b.this.f9542i * 1);
                b.g(b.this);
                return false;
            }
        }
    }

    public b(Context context, String str) {
        str = (str == null || str.length() <= 0) ? "" : str;
        this.f9534a = context;
        this.f9535b = str;
    }

    private void a(int i2) {
        String str = "GET";
        switch (i2) {
            case 1:
                str = a.b.POST;
                break;
            case 3:
                str = "PUT";
                break;
            case 4:
                str = "DELETE";
                break;
            case 5:
                str = "HEAD";
                break;
            case 6:
                str = "TRACE";
                break;
        }
        this.p.setRequestMethod(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00a7, code lost:
        if (r3 != null) goto L_0x00a9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a9, code lost:
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b0, code lost:
        if (r3 == null) goto L_0x00b3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b3, code lost:
        r0 = r7.p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b5, code lost:
        if (r0 == null) goto L_0x00bc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b7, code lost:
        r0.disconnect();
        r7.p = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bc, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cb, code lost:
        if (r0 == false) goto L_0x00d4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cd, code lost:
        a(r7.f9540g, r7.f9541h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d4, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a() {
        /*
            r7 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            java.net.URL r3 = new java.net.URL     // Catch: all -> 0x00be
            java.lang.String r4 = r7.f9536c     // Catch: all -> 0x00be
            r3.<init>(r4)     // Catch: all -> 0x00be
            boolean r4 = r7.o     // Catch: all -> 0x00be
            if (r4 == 0) goto L_0x0037
            javax.net.ssl.TrustManager[] r4 = new javax.net.ssl.TrustManager[r1]     // Catch: all -> 0x00be
            d.i.a.a.d r5 = new d.i.a.a.d     // Catch: all -> 0x00be
            r5.<init>()     // Catch: all -> 0x00be
            r4[r0] = r5     // Catch: all -> 0x00be
            java.lang.String r5 = "TLS"
            javax.net.ssl.SSLContext r5 = javax.net.ssl.SSLContext.getInstance(r5)     // Catch: all -> 0x00be
            java.security.SecureRandom r6 = new java.security.SecureRandom     // Catch: all -> 0x00be
            r6.<init>()     // Catch: all -> 0x00be
            r5.init(r2, r4, r6)     // Catch: all -> 0x00be
            javax.net.ssl.SSLSocketFactory r4 = r5.getSocketFactory()     // Catch: all -> 0x00be
            javax.net.ssl.HttpsURLConnection.setDefaultSSLSocketFactory(r4)     // Catch: all -> 0x00be
            java.net.Proxy r4 = java.net.Proxy.NO_PROXY     // Catch: all -> 0x00be
            java.net.URLConnection r4 = r3.openConnection(r4)     // Catch: all -> 0x00be
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch: all -> 0x00be
        L_0x0034:
            r7.p = r4     // Catch: all -> 0x00be
            goto L_0x003e
        L_0x0037:
            java.net.URLConnection r4 = r3.openConnection()     // Catch: all -> 0x00be
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch: all -> 0x00be
            goto L_0x0034
        L_0x003e:
            java.lang.String r4 = "https"
            java.lang.String r3 = r3.getProtocol()     // Catch: all -> 0x00be
            java.lang.String r3 = r3.toLowerCase()     // Catch: all -> 0x00be
            boolean r3 = r4.equals(r3)     // Catch: all -> 0x00be
            if (r3 == 0) goto L_0x0057
            java.net.HttpURLConnection r3 = r7.p     // Catch: all -> 0x00be
            javax.net.ssl.HttpsURLConnection r3 = (javax.net.ssl.HttpsURLConnection) r3     // Catch: all -> 0x00be
            javax.net.ssl.HostnameVerifier r4 = d.i.a.a.b.q     // Catch: all -> 0x00be
            r3.setHostnameVerifier(r4)     // Catch: all -> 0x00be
        L_0x0057:
            java.net.HttpURLConnection r3 = r7.p     // Catch: all -> 0x00be
            int r4 = r7.f9542i     // Catch: all -> 0x00be
            r3.setConnectTimeout(r4)     // Catch: all -> 0x00be
            java.net.HttpURLConnection r3 = r7.p     // Catch: all -> 0x00be
            int r4 = r7.f9542i     // Catch: all -> 0x00be
            r3.setReadTimeout(r4)     // Catch: all -> 0x00be
            int r3 = r7.f9537d     // Catch: all -> 0x00be
            r7.a(r3)     // Catch: all -> 0x00be
            int r3 = r7.f9538e     // Catch: all -> 0x00be
            r7.b(r3)     // Catch: all -> 0x00be
            byte[] r3 = r7.f9539f     // Catch: all -> 0x00be
            if (r3 == 0) goto L_0x008e
            byte[] r3 = r7.f9539f     // Catch: all -> 0x00be
            int r3 = r3.length     // Catch: all -> 0x00be
            if (r3 <= 0) goto L_0x008e
            java.net.HttpURLConnection r3 = r7.p     // Catch: all -> 0x00be
            r3.setDoOutput(r1)     // Catch: all -> 0x00be
            java.net.HttpURLConnection r3 = r7.p     // Catch: all -> 0x00be
            java.io.OutputStream r3 = r3.getOutputStream()     // Catch: all -> 0x00be
            byte[] r4 = r7.f9539f     // Catch: all -> 0x00be
            r3.write(r4)     // Catch: all -> 0x00be
            r3.flush()     // Catch: all -> 0x00be
            r3.close()     // Catch: all -> 0x00be
        L_0x008e:
            java.net.HttpURLConnection r3 = r7.p     // Catch: all -> 0x00be
            r3.connect()     // Catch: all -> 0x00be
            java.net.HttpURLConnection r3 = r7.p     // Catch: all -> 0x00af
            int r3 = r3.getResponseCode()     // Catch: all -> 0x00af
            r7.f9540g = r3     // Catch: all -> 0x00af
            java.net.HttpURLConnection r3 = r7.p     // Catch: all -> 0x00af
            java.io.InputStream r3 = r3.getInputStream()     // Catch: all -> 0x00af
            byte[] r4 = r7.a(r3)     // Catch: all -> 0x00ad
            r7.f9541h = r4     // Catch: all -> 0x00ad
            if (r3 == 0) goto L_0x00b3
        L_0x00a9:
            r3.close()     // Catch: all -> 0x00be
            goto L_0x00b3
        L_0x00ad:
            goto L_0x00b0
        L_0x00af:
            r3 = r2
        L_0x00b0:
            if (r3 == 0) goto L_0x00b3
            goto L_0x00a9
        L_0x00b3:
            java.net.HttpURLConnection r0 = r7.p
            if (r0 == 0) goto L_0x00bc
            r0.disconnect()
            r7.p = r2
        L_0x00bc:
            r0 = 1
            goto L_0x00cb
        L_0x00be:
            r1 = move-exception
            r1.printStackTrace()     // Catch: all -> 0x00d5
            java.net.HttpURLConnection r1 = r7.p
            if (r1 == 0) goto L_0x00cb
            r1.disconnect()
            r7.p = r2
        L_0x00cb:
            if (r0 == 0) goto L_0x00d4
            int r1 = r7.f9540g
            byte[] r2 = r7.f9541h
            r7.a(r1, r2)
        L_0x00d4:
            return r0
        L_0x00d5:
            r0 = move-exception
            java.net.HttpURLConnection r1 = r7.p
            if (r1 == 0) goto L_0x00df
            r1.disconnect()
            r7.p = r2
        L_0x00df:
            goto L_0x00e1
        L_0x00e0:
            throw r0
        L_0x00e1:
            goto L_0x00e0
        */
        throw new UnsupportedOperationException("Method not decompiled: d.i.a.a.b.a():boolean");
    }

    private byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, 1024);
            if (read <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    private void b(int i2) {
        HttpURLConnection httpURLConnection;
        StringBuilder sb;
        String str = i2 != 1 ? i2 != 2 ? "" : t.APPLICATION_OCTET_STREAM : "application/json; charset=utf-8";
        if (str.length() > 0) {
            this.p.addRequestProperty("Content-Type", str);
        }
        HttpURLConnection httpURLConnection2 = this.p;
        httpURLConnection2.addRequestProperty("Cookie", "sessionid=" + this.f9535b);
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                httpURLConnection = this.p;
                sb = new StringBuilder();
                sb.append(Locale.getDefault().toString());
                sb.append(",");
                sb.append(language);
                sb.append(";q=0.9");
            } else {
                httpURLConnection = this.p;
                sb = new StringBuilder();
                sb.append(Locale.getDefault().toString());
                sb.append(",");
                sb.append(language);
                sb.append(";q=0.9,en-US;q=0.6,en;q=0.4");
            }
            httpURLConnection.addRequestProperty("Accept-Language", sb.toString());
        } catch (Throwable unused) {
        }
    }

    private void b(int i2, int i3, byte[] bArr) {
        this.f9537d = i2;
        this.f9538e = i3;
        this.f9539f = bArr;
    }

    static /* synthetic */ int g(b bVar) {
        int i2 = bVar.f9544k;
        bVar.f9544k = i2 + 1;
        return i2;
    }

    public synchronized void a(int i2, int i3, byte[] bArr) {
        if (!this.l) {
            this.f9543j = 2;
            b(i2, i3, bArr);
            this.l = true;
            this.f9544k = 0;
            this.m = new HandlerThread("request");
            this.m.start();
            this.n = new Handler(this.m.getLooper(), new a());
            this.n.sendEmptyMessage(1);
        }
    }

    public abstract boolean a(int i2, byte[] bArr);
}
