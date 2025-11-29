package com.flurry.sdk;

import android.net.TrafficStats;
import android.net.Uri;
import android.text.TextUtils;
import com.lzy.okgo.model.HttpHeaders;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* renamed from: com.flurry.sdk.df */
/* loaded from: classes.dex */
public class C1161df extends AbstractC1205ec {

    /* renamed from: f */
    public String f2649f;

    /* renamed from: g */
    public EnumC1164a f2650g;

    /* renamed from: h */
    public AbstractC1165b f2651h;

    /* renamed from: i */
    public HttpURLConnection f2652i;

    /* renamed from: j */
    public boolean f2653j;

    /* renamed from: k */
    public boolean f2654k;

    /* renamed from: o */
    public boolean f2658o;

    /* renamed from: q */
    public int f2659q;

    /* renamed from: r */
    public int f2660r;

    /* renamed from: t */
    public boolean f2662t;

    /* renamed from: v */
    public Exception f2664v;

    /* renamed from: w */
    public boolean f2665w;

    /* renamed from: a */
    public final C1141cu<String, String> f2644a = new C1141cu<>();

    /* renamed from: b */
    public final C1141cu<String, String> f2645b = new C1141cu<>();

    /* renamed from: e */
    public final Object f2648e = new Object();

    /* renamed from: c */
    public int f2646c = 10000;

    /* renamed from: d */
    public int f2647d = 15000;

    /* renamed from: s */
    public boolean f2661s = true;

    /* renamed from: l */
    public long f2655l = -1;

    /* renamed from: u */
    public long f2663u = -1;

    /* renamed from: m */
    public int f2656m = -1;

    /* renamed from: x */
    public int f2666x = 25000;

    /* renamed from: n */
    public boolean f2657n = false;

    /* renamed from: y */
    public C1159de f2667y = new C1159de(this);

    /* renamed from: com.flurry.sdk.df$2 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C11632 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2669a = new int[EnumC1164a.values().length];

        static {
            try {
                f2669a[EnumC1164a.kPost.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2669a[EnumC1164a.kPut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2669a[EnumC1164a.kDelete.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2669a[EnumC1164a.kHead.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2669a[EnumC1164a.kGet.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.flurry.sdk.df$a */
    /* loaded from: classes.dex */
    public enum EnumC1164a {
        kUnknown,
        kGet,
        kPost,
        kPut,
        kDelete,
        kHead;

        @Override // java.lang.Enum
        public final String toString() {
            int i = C11632.f2669a[ordinal()];
            if (i == 1) {
                return "POST";
            }
            if (i == 2) {
                return "PUT";
            }
            if (i == 3) {
                return "DELETE";
            }
            if (i == 4) {
                return "HEAD";
            }
            if (i != 5) {
                return null;
            }
            return "GET";
        }
    }

    /* renamed from: com.flurry.sdk.df$b */
    /* loaded from: classes.dex */
    public interface AbstractC1165b {
        /* renamed from: a */
        void mo19563a();

        /* renamed from: a */
        void mo19562a(InputStream inputStream) throws Exception;

        /* renamed from: a */
        void mo19561a(OutputStream outputStream) throws Exception;
    }

    /* renamed from: d */
    private void m19565d() throws Exception {
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        OutputStream outputStream;
        InputStream inputStream;
        Throwable th2;
        InputStream inputStream2;
        BufferedInputStream bufferedInputStream;
        if (!this.f2654k) {
            String str = this.f2649f;
            if (!TextUtils.isEmpty(str) && Uri.parse(str).getScheme() == null) {
                str = "http://".concat(String.valueOf(str));
            }
            this.f2649f = str;
            try {
                this.f2652i = (HttpURLConnection) new URL(this.f2649f).openConnection();
                this.f2652i.setConnectTimeout(this.f2646c);
                this.f2652i.setReadTimeout(this.f2647d);
                this.f2652i.setRequestMethod(this.f2650g.toString());
                this.f2652i.setInstanceFollowRedirects(this.f2661s);
                this.f2652i.setDoOutput(EnumC1164a.kPost.equals(this.f2650g));
                this.f2652i.setDoInput(true);
                TrafficStats.setThreadStatsTag(1234);
                for (Map.Entry<String, String> entry : this.f2644a.m19621a()) {
                    this.f2652i.addRequestProperty(entry.getKey(), entry.getValue());
                }
                if (!EnumC1164a.kGet.equals(this.f2650g) && !EnumC1164a.kPost.equals(this.f2650g)) {
                    this.f2652i.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "");
                }
                if (!this.f2654k) {
                    if (this.f2657n && (this.f2652i instanceof HttpsURLConnection)) {
                        this.f2652i.connect();
                        C1166dg.m19559a((HttpsURLConnection) this.f2652i);
                    }
                    BufferedInputStream bufferedInputStream2 = null;
                    if (EnumC1164a.kPost.equals(this.f2650g)) {
                        try {
                            outputStream = this.f2652i.getOutputStream();
                            try {
                                bufferedOutputStream = new BufferedOutputStream(outputStream);
                                try {
                                    if (this.f2651h != null && !m19566c()) {
                                        this.f2651h.mo19561a(bufferedOutputStream);
                                    }
                                    C1200dz.m19510a(bufferedOutputStream);
                                    C1200dz.m19510a(outputStream);
                                } catch (Throwable th3) {
                                    th = th3;
                                    C1200dz.m19510a(bufferedOutputStream);
                                    C1200dz.m19510a(outputStream);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                bufferedOutputStream = null;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedOutputStream = null;
                            outputStream = null;
                        }
                    }
                    if (this.f2662t) {
                        this.f2655l = System.currentTimeMillis();
                    }
                    if (this.f2665w) {
                        this.f2667y.m19569a(this.f2666x);
                    }
                    this.f2656m = this.f2652i.getResponseCode();
                    if (this.f2662t && this.f2655l != -1) {
                        this.f2663u = System.currentTimeMillis() - this.f2655l;
                    }
                    this.f2667y.m19570a();
                    for (Map.Entry<String, List<String>> entry2 : this.f2652i.getHeaderFields().entrySet()) {
                        for (String str2 : entry2.getValue()) {
                            this.f2645b.m19620a((C1141cu<String, String>) entry2.getKey(), str2);
                        }
                    }
                    if (!(EnumC1164a.kGet.equals(this.f2650g) || EnumC1164a.kPost.equals(this.f2650g))) {
                        return;
                    }
                    if (!this.f2654k) {
                        try {
                            if (this.f2656m == 200) {
                                inputStream2 = this.f2652i.getInputStream();
                            } else {
                                inputStream2 = this.f2652i.getErrorStream();
                            }
                            try {
                                bufferedInputStream = new BufferedInputStream(inputStream2);
                            } catch (Throwable th6) {
                                th2 = th6;
                                inputStream = inputStream2;
                            }
                        } catch (Throwable th7) {
                            th2 = th7;
                            inputStream = null;
                        }
                        try {
                            if (this.f2651h != null && !m19566c()) {
                                this.f2651h.mo19562a(bufferedInputStream);
                            }
                            C1200dz.m19510a(bufferedInputStream);
                            C1200dz.m19510a(inputStream2);
                        } catch (Throwable th8) {
                            th2 = th8;
                            inputStream = inputStream2;
                            bufferedInputStream2 = bufferedInputStream;
                            C1200dz.m19510a(bufferedInputStream2);
                            C1200dz.m19510a(inputStream);
                            throw th2;
                        }
                    }
                }
            } catch (Exception e) {
                C1150cy.m19609a(6, "HttpStreamRequest", "Exception is:" + e.getLocalizedMessage());
            } finally {
                m19564e();
            }
        }
    }

    /* renamed from: e */
    private void m19564e() {
        if (!this.f2653j) {
            this.f2653j = true;
            HttpURLConnection httpURLConnection = this.f2652i;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
    }

    /* renamed from: a */
    public final void m19568a(String str, String str2) {
        this.f2644a.m19620a((C1141cu<String, String>) str, str2);
    }

    /* renamed from: b */
    public final void m19567b() {
        if (this.f2651h != null && !m19566c()) {
            this.f2651h.mo19563a();
        }
    }

    /* renamed from: c */
    public final boolean m19566c() {
        boolean z;
        synchronized (this.f2648e) {
            z = this.f2654k;
        }
        return z;
    }

    @Override // com.flurry.sdk.AbstractRunnableC1204eb
    /* renamed from: a */
    public void mo19295a() {
        try {
            try {
                if (this.f2649f != null) {
                    if (!C1117c.m19702a()) {
                        C1150cy.m19609a(3, "HttpStreamRequest", "Network not available, aborting http request: " + this.f2649f);
                    } else {
                        if (this.f2650g == null || EnumC1164a.kUnknown.equals(this.f2650g)) {
                            this.f2650g = EnumC1164a.kGet;
                        }
                        m19565d();
                        C1150cy.m19609a(4, "HttpStreamRequest", "HTTP status: " + this.f2656m + " for url: " + this.f2649f);
                    }
                }
            } catch (Exception e) {
                C1150cy.m19609a(4, "HttpStreamRequest", "HTTP status: " + this.f2656m + " for url: " + this.f2649f);
                StringBuilder sb = new StringBuilder("Exception during http request: ");
                sb.append(this.f2649f);
                C1150cy.m19608a(3, "HttpStreamRequest", sb.toString(), e);
                if (this.f2652i != null) {
                    this.f2660r = this.f2652i.getReadTimeout();
                    this.f2659q = this.f2652i.getConnectTimeout();
                }
                this.f2664v = e;
            }
        } finally {
            this.f2667y.m19570a();
            m19567b();
        }
    }
}
