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

/* loaded from: classes.dex */
public class df extends ec {

    /* renamed from: f  reason: collision with root package name */
    public String f1866f;

    /* renamed from: g  reason: collision with root package name */
    public a f1867g;

    /* renamed from: h  reason: collision with root package name */
    public b f1868h;

    /* renamed from: i  reason: collision with root package name */
    public HttpURLConnection f1869i;
    public boolean j;
    public boolean k;
    public boolean o;
    public int q;
    public int r;
    public boolean t;
    public Exception v;
    public boolean w;

    /* renamed from: a  reason: collision with root package name */
    public final cu<String, String> f1861a = new cu<>();

    /* renamed from: b  reason: collision with root package name */
    public final cu<String, String> f1862b = new cu<>();

    /* renamed from: e  reason: collision with root package name */
    public final Object f1865e = new Object();

    /* renamed from: c  reason: collision with root package name */
    public int f1863c = 10000;

    /* renamed from: d  reason: collision with root package name */
    public int f1864d = 15000;
    public boolean s = true;
    public long l = -1;
    public long u = -1;
    public int m = -1;
    public int x = 25000;
    public boolean n = false;
    public de y = new de(this);

    /* renamed from: com.flurry.sdk.df$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1871a = new int[a.values().length];

        static {
            try {
                f1871a[a.kPost.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1871a[a.kPut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1871a[a.kDelete.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1871a[a.kHead.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1871a[a.kGet.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum a {
        kUnknown,
        kGet,
        kPost,
        kPut,
        kDelete,
        kHead;

        @Override // java.lang.Enum
        public final String toString() {
            int i2 = AnonymousClass2.f1871a[ordinal()];
            if (i2 == 1) {
                return "POST";
            }
            if (i2 == 2) {
                return "PUT";
            }
            if (i2 == 3) {
                return "DELETE";
            }
            if (i2 == 4) {
                return "HEAD";
            }
            if (i2 != 5) {
                return null;
            }
            return "GET";
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();

        void a(InputStream inputStream) throws Exception;

        void a(OutputStream outputStream) throws Exception;
    }

    private void d() throws Exception {
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        OutputStream outputStream;
        InputStream inputStream;
        Throwable th2;
        InputStream inputStream2;
        BufferedInputStream bufferedInputStream;
        if (!this.k) {
            String str = this.f1866f;
            if (!TextUtils.isEmpty(str) && Uri.parse(str).getScheme() == null) {
                str = "http://".concat(String.valueOf(str));
            }
            this.f1866f = str;
            try {
                this.f1869i = (HttpURLConnection) new URL(this.f1866f).openConnection();
                this.f1869i.setConnectTimeout(this.f1863c);
                this.f1869i.setReadTimeout(this.f1864d);
                this.f1869i.setRequestMethod(this.f1867g.toString());
                this.f1869i.setInstanceFollowRedirects(this.s);
                this.f1869i.setDoOutput(a.kPost.equals(this.f1867g));
                this.f1869i.setDoInput(true);
                TrafficStats.setThreadStatsTag(1234);
                for (Map.Entry<String, String> entry : this.f1861a.a()) {
                    this.f1869i.addRequestProperty(entry.getKey(), entry.getValue());
                }
                if (!a.kGet.equals(this.f1867g) && !a.kPost.equals(this.f1867g)) {
                    this.f1869i.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "");
                }
                if (!this.k) {
                    if (this.n && (this.f1869i instanceof HttpsURLConnection)) {
                        this.f1869i.connect();
                        dg.a((HttpsURLConnection) this.f1869i);
                    }
                    BufferedInputStream bufferedInputStream2 = null;
                    if (a.kPost.equals(this.f1867g)) {
                        try {
                            outputStream = this.f1869i.getOutputStream();
                            try {
                                bufferedOutputStream = new BufferedOutputStream(outputStream);
                                try {
                                    if (this.f1868h != null && !c()) {
                                        this.f1868h.a(bufferedOutputStream);
                                    }
                                    dz.a(bufferedOutputStream);
                                    dz.a(outputStream);
                                } catch (Throwable th3) {
                                    th = th3;
                                    dz.a(bufferedOutputStream);
                                    dz.a(outputStream);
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
                    if (this.t) {
                        this.l = System.currentTimeMillis();
                    }
                    if (this.w) {
                        this.y.a(this.x);
                    }
                    this.m = this.f1869i.getResponseCode();
                    if (this.t && this.l != -1) {
                        this.u = System.currentTimeMillis() - this.l;
                    }
                    this.y.a();
                    for (Map.Entry<String, List<String>> entry2 : this.f1869i.getHeaderFields().entrySet()) {
                        for (String str2 : entry2.getValue()) {
                            this.f1862b.a((cu<String, String>) entry2.getKey(), str2);
                        }
                    }
                    if (!(a.kGet.equals(this.f1867g) || a.kPost.equals(this.f1867g))) {
                        return;
                    }
                    if (!this.k) {
                        try {
                            if (this.m == 200) {
                                inputStream2 = this.f1869i.getInputStream();
                            } else {
                                inputStream2 = this.f1869i.getErrorStream();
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
                            if (this.f1868h != null && !c()) {
                                this.f1868h.a(bufferedInputStream);
                            }
                            dz.a(bufferedInputStream);
                            dz.a(inputStream2);
                        } catch (Throwable th8) {
                            th2 = th8;
                            inputStream = inputStream2;
                            bufferedInputStream2 = bufferedInputStream;
                            dz.a(bufferedInputStream2);
                            dz.a(inputStream);
                            throw th2;
                        }
                    }
                }
            } catch (Exception e2) {
                cy.a(6, "HttpStreamRequest", "Exception is:" + e2.getLocalizedMessage());
            } finally {
                e();
            }
        }
    }

    private void e() {
        if (!this.j) {
            this.j = true;
            HttpURLConnection httpURLConnection = this.f1869i;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
    }

    public final void a(String str, String str2) {
        this.f1861a.a((cu<String, String>) str, str2);
    }

    public final void b() {
        if (this.f1868h != null && !c()) {
            this.f1868h.a();
        }
    }

    public final boolean c() {
        boolean z;
        synchronized (this.f1865e) {
            z = this.k;
        }
        return z;
    }

    @Override // com.flurry.sdk.eb
    public void a() {
        try {
            try {
                if (this.f1866f != null) {
                    if (!c.a()) {
                        cy.a(3, "HttpStreamRequest", "Network not available, aborting http request: " + this.f1866f);
                    } else {
                        if (this.f1867g == null || a.kUnknown.equals(this.f1867g)) {
                            this.f1867g = a.kGet;
                        }
                        d();
                        cy.a(4, "HttpStreamRequest", "HTTP status: " + this.m + " for url: " + this.f1866f);
                    }
                }
            } catch (Exception e2) {
                cy.a(4, "HttpStreamRequest", "HTTP status: " + this.m + " for url: " + this.f1866f);
                StringBuilder sb = new StringBuilder("Exception during http request: ");
                sb.append(this.f1866f);
                cy.a(3, "HttpStreamRequest", sb.toString(), e2);
                if (this.f1869i != null) {
                    this.r = this.f1869i.getReadTimeout();
                    this.q = this.f1869i.getConnectTimeout();
                }
                this.v = e2;
            }
        } finally {
            this.y.a();
            b();
        }
    }
}
