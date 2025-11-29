package com.google.android.exoplayer2.util;

import android.net.TrafficStats;
import android.net.Uri;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* renamed from: com.google.android.exoplayer2.util.ya */
/* loaded from: classes6.dex */
public class C2068ya extends AbstractC1923ub {
    public String OooOO0;
    public OooO0OO OooOO0O;
    public OooO0o OooOOOO;
    public HttpURLConnection OooOOOo;
    public boolean OooOOo;
    public boolean OooOOo0;
    public boolean OooOOoo;
    public boolean OooOo0O;
    public boolean OooOoO;
    public final C1634ma<String, String> OooO0oO = new C1634ma<>();
    public final C1634ma<String, String> OooO0oo = new C1634ma<>();
    public final Object OooO = new Object();
    public int OooOO0o = 10000;
    public int OooOOO0 = 15000;
    public boolean OooOOO = true;
    public long OooOo00 = -1;
    public int OooOo0 = -1;
    public int OooOo0o = 25000;
    public boolean OooOo = false;
    public C2031xa OooOoO0 = new C2031xa(this);

    /* renamed from: com.google.android.exoplayer2.util.ya$OooO00o */
    /* loaded from: classes6.dex */
    public class OooO00o extends Thread {
        public OooO00o() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                if (C2068ya.this.OooOOOo != null) {
                    C2068ya.this.OooOOOo.disconnect();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.ya$OooO0O0 */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class OooO0O0 {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[OooO0OO.values().length];
            OooO00o = iArr;
            try {
                iArr[OooO0OO.kPost.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[OooO0OO.kPut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[OooO0OO.kDelete.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[OooO0OO.kHead.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[OooO0OO.kGet.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.ya$OooO0OO */
    /* loaded from: classes6.dex */
    public enum OooO0OO {
        kUnknown,
        kGet,
        kPost,
        kPut,
        kDelete,
        kHead;

        @Override // java.lang.Enum
        public final String toString() {
            int i = OooO0O0.OooO00o[ordinal()];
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

    /* renamed from: com.google.android.exoplayer2.util.ya$OooO0o */
    /* loaded from: classes6.dex */
    public interface OooO0o {
        void OooO00o(InputStream inputStream) throws Exception;

        void OooO0O0(OutputStream outputStream) throws Exception;

        /* renamed from: a */
        void mo941a();
    }

    @Override // com.google.android.exoplayer2.util.AbstractRunnableC1888tb
    public void OooO00o() {
        try {
            try {
                if (this.OooOO0 != null) {
                    if (!C1564ka.OooO00o()) {
                        C1779qa.OooO0OO(3, "HttpStreamRequest", "Network not available, aborting http request: " + this.OooOO0);
                    } else {
                        if (this.OooOO0O == null || OooO0OO.kUnknown.equals(this.OooOO0O)) {
                            this.OooOO0O = OooO0OO.kGet;
                        }
                        OooO0o0();
                        C1779qa.OooO0OO(4, "HttpStreamRequest", "HTTP status: " + this.OooOo0 + " for url: " + this.OooOO0);
                    }
                }
            } catch (Exception e) {
                C1779qa.OooO0OO(4, "HttpStreamRequest", "HTTP status: " + this.OooOo0 + " for url: " + this.OooOO0);
                StringBuilder sb = new StringBuilder("Exception during http request: ");
                sb.append(this.OooOO0);
                C1779qa.OooO0Oo(3, "HttpStreamRequest", sb.toString(), e);
                if (this.OooOOOo != null) {
                    this.OooOOOo.getReadTimeout();
                    this.OooOOOo.getConnectTimeout();
                }
            }
        } finally {
            this.OooOoO0.OooO00o();
            OooO0OO();
        }
    }

    public final void OooO0O0(String str, String str2) {
        this.OooO0oO.OooO0OO(str, str2);
    }

    public final void OooO0OO() {
        if (this.OooOOOO != null && !OooO0Oo()) {
            this.OooOOOO.mo941a();
        }
    }

    public final boolean OooO0Oo() {
        boolean z;
        synchronized (this.OooO) {
            z = this.OooOOo;
        }
        return z;
    }

    public final void OooO0o() {
        if (!this.OooOOo0) {
            this.OooOOo0 = true;
            HttpURLConnection httpURLConnection = this.OooOOOo;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
    }

    public final void OooO0o0() throws Exception {
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        OutputStream outputStream;
        InputStream inputStream;
        Throwable th2;
        InputStream inputStream2;
        if (!this.OooOOo) {
            String str = this.OooOO0;
            if (!TextUtils.isEmpty(str) && Uri.parse(str).getScheme() == null) {
                str = "http://".concat(String.valueOf(str));
            }
            this.OooOO0 = str;
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.OooOO0).openConnection();
                this.OooOOOo = httpURLConnection;
                httpURLConnection.setConnectTimeout(this.OooOO0o);
                this.OooOOOo.setReadTimeout(this.OooOOO0);
                this.OooOOOo.setRequestMethod(this.OooOO0O.toString());
                this.OooOOOo.setInstanceFollowRedirects(this.OooOOO);
                this.OooOOOo.setDoOutput(OooO0OO.kPost.equals(this.OooOO0O));
                this.OooOOOo.setDoInput(true);
                TrafficStats.setThreadStatsTag(1234);
                for (Map.Entry<String, String> entry : this.OooO0oO.OooO00o()) {
                    this.OooOOOo.addRequestProperty(entry.getKey(), entry.getValue());
                }
                if (!OooO0OO.kGet.equals(this.OooOO0O) && !OooO0OO.kPost.equals(this.OooOO0O)) {
                    this.OooOOOo.setRequestProperty("Accept-Encoding", "");
                }
                if (!this.OooOOo) {
                    if (this.OooOo && (this.OooOOOo instanceof HttpsURLConnection)) {
                        this.OooOOOo.connect();
                        C2105za.OooO0O0((HttpsURLConnection) this.OooOOOo);
                    }
                    BufferedInputStream bufferedInputStream = null;
                    if (OooO0OO.kPost.equals(this.OooOO0O)) {
                        try {
                            outputStream = this.OooOOOo.getOutputStream();
                            try {
                                bufferedOutputStream = new BufferedOutputStream(outputStream);
                                try {
                                    if (this.OooOOOO != null && !OooO0Oo()) {
                                        this.OooOOOO.OooO0O0(bufferedOutputStream);
                                    }
                                    C1780qb.OooO0o(bufferedOutputStream);
                                    C1780qb.OooO0o(outputStream);
                                } catch (Throwable th3) {
                                    th = th3;
                                    C1780qb.OooO0o(bufferedOutputStream);
                                    C1780qb.OooO0o(outputStream);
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
                    if (this.OooOOoo) {
                        this.OooOo00 = System.currentTimeMillis();
                    }
                    if (this.OooOo0O) {
                        this.OooOoO0.OooO0O0(this.OooOo0o);
                    }
                    this.OooOo0 = this.OooOOOo.getResponseCode();
                    if (this.OooOOoo && this.OooOo00 != -1) {
                        System.currentTimeMillis();
                    }
                    this.OooOoO0.OooO00o();
                    for (Map.Entry<String, List<String>> entry2 : this.OooOOOo.getHeaderFields().entrySet()) {
                        for (String str2 : entry2.getValue()) {
                            this.OooO0oo.OooO0OO(entry2.getKey(), str2);
                        }
                    }
                    if (!(OooO0OO.kGet.equals(this.OooOO0O) || OooO0OO.kPost.equals(this.OooOO0O))) {
                        return;
                    }
                    if (!this.OooOOo) {
                        try {
                            if (this.OooOo0 == 200) {
                                inputStream2 = this.OooOOOo.getInputStream();
                            } else {
                                inputStream2 = this.OooOOOo.getErrorStream();
                            }
                            try {
                                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream2);
                                try {
                                    if (this.OooOOOO != null && !OooO0Oo()) {
                                        this.OooOOOO.OooO00o(bufferedInputStream2);
                                    }
                                    C1780qb.OooO0o(bufferedInputStream2);
                                    C1780qb.OooO0o(inputStream2);
                                } catch (Throwable th6) {
                                    th2 = th6;
                                    inputStream = inputStream2;
                                    bufferedInputStream = bufferedInputStream2;
                                    C1780qb.OooO0o(bufferedInputStream);
                                    C1780qb.OooO0o(inputStream);
                                    throw th2;
                                }
                            } catch (Throwable th7) {
                                th2 = th7;
                                inputStream = inputStream2;
                            }
                        } catch (Throwable th8) {
                            th2 = th8;
                            inputStream = null;
                        }
                    }
                }
            } catch (Exception e) {
                C1779qa.OooO0OO(6, "HttpStreamRequest", "Exception is:" + e.getLocalizedMessage());
            } finally {
                OooO0o();
            }
        }
    }
}
