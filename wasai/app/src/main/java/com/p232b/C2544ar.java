package com.p232b;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.amap.api.maps.AMapException;
import com.huawei.hms.framework.common.ContainerUtils;
import com.p232b.C2539ao;
import com.p232b.C2542aq;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;

/* compiled from: HttpUrlUtil.java */
/* renamed from: com.b.ar */
/* loaded from: classes.dex */
public final class C2544ar {

    /* renamed from: a */
    private int f12496a;

    /* renamed from: b */
    private int f12497b;

    /* renamed from: c */
    private boolean f12498c;

    /* renamed from: d */
    private SSLContext f12499d;

    /* renamed from: e */
    private Proxy f12500e;

    /* renamed from: f */
    private volatile boolean f12501f;

    /* renamed from: g */
    private long f12502g;

    /* renamed from: h */
    private long f12503h;

    /* renamed from: i */
    private String f12504i;

    /* renamed from: j */
    private C2545a f12505j;

    /* renamed from: k */
    private C2539ao.AbstractC2540a f12506k;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpUrlUtil.java */
    /* renamed from: com.b.ar$a */
    /* loaded from: classes.dex */
    public static class C2545a {

        /* renamed from: a */
        private Vector<C2546b> f12507a;

        /* renamed from: b */
        private volatile C2546b f12508b;

        private C2545a() {
            this.f12507a = new Vector<>();
            this.f12508b = new C2546b((byte) 0);
        }

        /* synthetic */ C2545a(byte b) {
            this();
        }

        /* renamed from: a */
        public final C2546b m12451a() {
            return this.f12508b;
        }

        /* renamed from: a */
        public final C2546b m12450a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.f12508b;
            }
            for (int i = 0; i < this.f12507a.size(); i++) {
                C2546b bVar = this.f12507a.get(i);
                if (bVar != null && bVar.m12448a().equals(str)) {
                    return bVar;
                }
            }
            C2546b bVar2 = new C2546b((byte) 0);
            bVar2.m12446b(str);
            this.f12507a.add(bVar2);
            return bVar2;
        }

        /* renamed from: b */
        public final void m12449b(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f12508b.m12447a(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpUrlUtil.java */
    /* renamed from: com.b.ar$b */
    /* loaded from: classes.dex */
    public static class C2546b implements HostnameVerifier {

        /* renamed from: a */
        private String f12509a;

        /* renamed from: b */
        private String f12510b;

        private C2546b() {
        }

        /* synthetic */ C2546b(byte b) {
            this();
        }

        /* renamed from: a */
        public final String m12448a() {
            return this.f12510b;
        }

        /* renamed from: a */
        public final void m12447a(String str) {
            this.f12509a = str;
        }

        /* renamed from: b */
        public final void m12446b(String str) {
            this.f12510b = str;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            return !TextUtils.isEmpty(this.f12509a) ? this.f12509a.equals(str) : !TextUtils.isEmpty(this.f12510b) ? defaultHostnameVerifier.verify(this.f12510b, sSLSession) : defaultHostnameVerifier.verify(str, sSLSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2544ar(int i, int i2, Proxy proxy, boolean z) {
        this(i, i2, proxy, z, (byte) 0);
    }

    private C2544ar(int i, int i2, Proxy proxy, boolean z, byte b) {
        this.f12501f = false;
        this.f12502g = -1L;
        this.f12503h = 0L;
        this.f12496a = i;
        this.f12497b = i2;
        this.f12500e = proxy;
        this.f12498c = C2644dj.m11783a().m11776b(z);
        if (C2644dj.m11778b()) {
            this.f12498c = false;
        }
        this.f12506k = null;
        try {
            this.f12504i = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            C2660h.m11693a(th, "ht", "ic");
        }
        if (this.f12498c) {
            try {
                SSLContext instance = SSLContext.getInstance("TLS");
                instance.init(null, null, null);
                this.f12499d = instance;
            } catch (Throwable th2) {
                C2660h.m11693a(th2, "ht", "ne");
            }
        }
        this.f12505j = new C2545a((byte) 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.p232b.C2548at m12455a(java.net.HttpURLConnection r11) throws com.p232b.C2626dc, java.io.IOException {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2544ar.m12455a(java.net.HttpURLConnection):com.b.at");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m12454a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value == null) {
                value = "";
            }
            if (sb.length() > 0) {
                sb.append(ContainerUtils.FIELD_DELIMITER);
            }
            sb.append(URLEncoder.encode(key));
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(URLEncoder.encode(value));
        }
        return sb.toString();
    }

    /* renamed from: a */
    private HttpURLConnection m12457a(String str, boolean z, String str2, Map<String, String> map, boolean z2) throws IOException {
        URLConnection uRLConnection;
        HttpURLConnection httpURLConnection;
        C2641dh.m11821b();
        if (map == null) {
            map = new HashMap<>();
        }
        C2546b a = this.f12505j.m12451a();
        if (z && !TextUtils.isEmpty(str2)) {
            a = this.f12505j.m12450a(str2);
        }
        String str3 = "";
        if (C2539ao.f12489a == 1) {
            str3 = C2539ao.f12490b;
        }
        if (!TextUtils.isEmpty(str3)) {
            Uri parse = Uri.parse(str);
            String host = parse.getHost();
            str = parse.buildUpon().encodedAuthority(str3).build().toString();
            if (map != null) {
                map.put("targetHost", host);
            }
            if (this.f12498c) {
                this.f12505j.m12449b(str3);
            }
        }
        if (this.f12498c) {
            str = C2644dj.m11780a(str);
        }
        URL url = new URL(str);
        C2539ao.AbstractC2540a aVar = this.f12506k;
        if (aVar != null) {
            Proxy proxy = this.f12500e;
            uRLConnection = aVar.m12466a();
        } else {
            uRLConnection = null;
        }
        if (uRLConnection == null) {
            Proxy proxy2 = this.f12500e;
            uRLConnection = proxy2 != null ? url.openConnection(proxy2) : url.openConnection();
        }
        if (this.f12498c) {
            httpURLConnection = (HttpsURLConnection) uRLConnection;
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            httpsURLConnection.setSSLSocketFactory(this.f12499d.getSocketFactory());
            httpsURLConnection.setHostnameVerifier(a);
        } else {
            httpURLConnection = (HttpURLConnection) uRLConnection;
        }
        if (Build.VERSION.SDK != null && Build.VERSION.SDK_INT > 13) {
            httpURLConnection.setRequestProperty(HttpConstants.Header.CONNECTION, "close");
        }
        m12453a(map, httpURLConnection);
        if (z2) {
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
        } else {
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setDoInput(true);
        }
        return httpURLConnection;
    }

    /* renamed from: a */
    private void m12453a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        if (map != null) {
            for (String str : map.keySet()) {
                httpURLConnection.addRequestProperty(str, map.get(str));
            }
        }
        try {
            httpURLConnection.addRequestProperty("csid", this.f12504i);
        } catch (Throwable th) {
            C2660h.m11693a(th, "ht", "adh");
        }
        httpURLConnection.setConnectTimeout(this.f12496a);
        httpURLConnection.setReadTimeout(this.f12497b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C2548at m12456a(String str, boolean z, String str2, Map<String, String> map, byte[] bArr) throws C2626dc {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        httpURLConnection = m12457a(str, z, str2, map, true);
                                        if (bArr != null && bArr.length > 0) {
                                            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                                            dataOutputStream.write(bArr);
                                            dataOutputStream.close();
                                        }
                                        return m12455a(httpURLConnection);
                                    } catch (MalformedURLException e) {
                                        e.printStackTrace();
                                        throw new C2626dc(AMapException.ERROR_URL);
                                    }
                                } catch (SocketTimeoutException e2) {
                                    e2.printStackTrace();
                                    throw new C2626dc(AMapException.ERROR_SOCKE_TIME_OUT);
                                }
                            } catch (SocketException e3) {
                                e3.printStackTrace();
                                throw new C2626dc(AMapException.ERROR_SOCKET);
                            }
                        } catch (InterruptedIOException unused) {
                            throw new C2626dc(AMapException.ERROR_UNKNOWN);
                        }
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        throw new C2626dc(AMapException.ERROR_IO);
                    }
                } catch (ConnectException e5) {
                    e5.printStackTrace();
                    throw new C2626dc(AMapException.ERROR_CONNECTION);
                }
            } catch (C2626dc e6) {
                C2660h.m11693a(e6, "ht", "mPt");
                throw e6;
            } catch (UnknownHostException e7) {
                e7.printStackTrace();
                throw new C2626dc(AMapException.ERROR_UNKNOW_HOST);
            }
        } finally {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th) {
                    C2660h.m11693a(th, "ht", "mPt");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m12459a() {
        this.f12503h = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m12458a(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, byte[] bArr, C2542aq.AbstractC2543a aVar) {
        HttpURLConnection httpURLConnection;
        boolean z2;
        boolean z3;
        int read;
        if (aVar != null) {
            InputStream inputStream = null;
            try {
                try {
                    String a = m12454a(map2);
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(str);
                    if (a != null) {
                        stringBuffer.append("?");
                        stringBuffer.append(a);
                    }
                    z2 = true;
                    z3 = bArr != null && bArr.length > 0;
                    httpURLConnection = m12457a(stringBuffer.toString(), z, str2, map, z3);
                } catch (Throwable unused) {
                    httpURLConnection = null;
                }
                try {
                    httpURLConnection.setRequestProperty("RANGE", "bytes=" + this.f12503h + "-");
                    if (z3) {
                        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        dataOutputStream.write(bArr);
                        dataOutputStream.close();
                    }
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    boolean z4 = responseCode != 200;
                    if (responseCode == 206) {
                        z2 = false;
                    }
                    if (z2 && z4) {
                        new C2626dc("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode);
                        aVar.mo11605c();
                    }
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    byte[] bArr2 = new byte[1024];
                    while (!Thread.interrupted() && !this.f12501f && (read = inputStream2.read(bArr2, 0, 1024)) > 0 && (this.f12502g == -1 || this.f12503h < this.f12502g)) {
                        if (read == 1024) {
                            aVar.mo11608a(bArr2, this.f12503h);
                        } else {
                            byte[] bArr3 = new byte[read];
                            System.arraycopy(bArr2, 0, bArr3, 0, read);
                            aVar.mo11608a(bArr3, this.f12503h);
                        }
                        this.f12503h += read;
                    }
                    if (this.f12501f) {
                        aVar.mo11601e();
                    } else {
                        aVar.mo11603d();
                    }
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Throwable th) {
                            C2660h.m11693a(th, "ht", "mdr");
                        }
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable unused2) {
                    try {
                        aVar.mo11605c();
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                C2660h.m11693a(th2, "ht", "mdr");
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } catch (Throwable th3) {
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                C2660h.m11693a(th4, "ht", "mdr");
                            }
                        }
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Throwable th5) {
                                C2660h.m11693a(th5, "ht", "mdr");
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th6) {
                C2660h.m11693a(th6, "ht", "mdr");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m12452b() {
        this.f12502g = -1L;
    }
}
