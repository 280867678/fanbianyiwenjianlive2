package com.amap.api.p215b.p216a;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.amap.api.maps.AMapException;
import com.amap.api.p215b.p216a.C2278bh;
import com.amap.api.p215b.p216a.C2281bj;
import com.huawei.hms.framework.common.ContainerUtils;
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
/* renamed from: com.amap.api.b.a.bk */
/* loaded from: classes.dex */
public class C2283bk {

    /* renamed from: a */
    private int f11145a;

    /* renamed from: b */
    private int f11146b;

    /* renamed from: c */
    private boolean f11147c;

    /* renamed from: d */
    private SSLContext f11148d;

    /* renamed from: e */
    private Proxy f11149e;

    /* renamed from: f */
    private volatile boolean f11150f;

    /* renamed from: g */
    private long f11151g;

    /* renamed from: h */
    private long f11152h;

    /* renamed from: i */
    private String f11153i;

    /* renamed from: j */
    private C2285a f11154j;

    /* renamed from: k */
    private C2278bh.AbstractC2279a f11155k;

    /* renamed from: a */
    private void m13412a() {
        try {
            this.f11153i = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            C2222ab.m13687a(th, "ht", "ic");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2283bk(int i, int i2, Proxy proxy, boolean z) {
        this(i, i2, proxy, z, null);
    }

    C2283bk(int i, int i2, Proxy proxy, boolean z, C2278bh.AbstractC2279a aVar) {
        boolean z2 = false;
        this.f11150f = false;
        this.f11151g = -1L;
        this.f11152h = 0L;
        this.f11145a = i;
        this.f11146b = i2;
        this.f11149e = proxy;
        this.f11147c = (z || C2360o.m13147a().m13143b()) ? true : z2;
        this.f11155k = aVar;
        m13412a();
        if (this.f11147c) {
            try {
                SSLContext instance = SSLContext.getInstance("TLS");
                instance.init(null, null, null);
                this.f11148d = instance;
            } catch (Throwable th) {
                C2222ab.m13687a(th, "ht", "ne");
            }
        }
        this.f11154j = new C2285a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13410a(long j) {
        this.f11152h = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m13402b(long j) {
        this.f11151g = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13408a(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, byte[] bArr, C2281bj.AbstractC2282a aVar) {
        HttpURLConnection httpURLConnection;
        Throwable th;
        int read;
        if (aVar != null) {
            InputStream inputStream = null;
            try {
                try {
                    String a = m13404a(map2);
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(str);
                    if (a != null) {
                        stringBuffer.append("?");
                        stringBuffer.append(a);
                    }
                    boolean z2 = true;
                    boolean z3 = bArr != null && bArr.length > 0;
                    httpURLConnection = m13407a(stringBuffer.toString(), z, str2, map, z3);
                    try {
                        httpURLConnection.setRequestProperty("RANGE", "bytes=" + this.f11152h + "-");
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
                            aVar.mo13416a(new C2343i("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode));
                        }
                        InputStream inputStream2 = httpURLConnection.getInputStream();
                        byte[] bArr2 = new byte[1024];
                        while (!Thread.interrupted() && !this.f11150f && (read = inputStream2.read(bArr2, 0, 1024)) > 0 && (this.f11151g == -1 || this.f11152h < this.f11151g)) {
                            if (read == 1024) {
                                aVar.mo13415a(bArr2, this.f11152h);
                            } else {
                                byte[] bArr3 = new byte[read];
                                System.arraycopy(bArr2, 0, bArr3, 0, read);
                                aVar.mo13415a(bArr3, this.f11152h);
                            }
                            this.f11152h += read;
                        }
                        if (this.f11150f) {
                            aVar.mo13413d();
                        } else {
                            aVar.mo13414c();
                        }
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException e) {
                                C2222ab.m13687a(e, "ht", "mdr");
                            } catch (Throwable th2) {
                                C2222ab.m13687a(th2, "ht", "mdr");
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            aVar.mo13416a(th);
                            if (0 != 0) {
                                try {
                                    inputStream.close();
                                } catch (IOException e2) {
                                    C2222ab.m13687a(e2, "ht", "mdr");
                                } catch (Throwable th4) {
                                    C2222ab.m13687a(th4, "ht", "mdr");
                                }
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            return;
                        } catch (Throwable th5) {
                            if (0 != 0) {
                                try {
                                    inputStream.close();
                                } catch (IOException e3) {
                                    C2222ab.m13687a(e3, "ht", "mdr");
                                } catch (Throwable th6) {
                                    C2222ab.m13687a(th6, "ht", "mdr");
                                }
                            }
                            if (httpURLConnection != null) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (Throwable th7) {
                                    C2222ab.m13687a(th7, "ht", "mdr");
                                }
                            }
                            throw th5;
                        }
                    }
                } catch (Throwable th8) {
                    C2222ab.m13687a(th8, "ht", "mdr");
                    return;
                }
            } catch (Throwable th9) {
                th = th9;
                httpURLConnection = null;
            }
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C2292bo m13409a(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, boolean z2) throws C2343i {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        String a = m13404a(map2);
                                        StringBuffer stringBuffer = new StringBuffer();
                                        stringBuffer.append(str);
                                        if (a != null) {
                                            stringBuffer.append("?");
                                            stringBuffer.append(a);
                                        }
                                        httpURLConnection = m13407a(stringBuffer.toString(), z, str2, map, false);
                                        return m13405a(httpURLConnection, z2);
                                    } catch (SocketTimeoutException unused) {
                                        throw new C2343i(AMapException.ERROR_SOCKE_TIME_OUT);
                                    }
                                } catch (SocketException unused2) {
                                    throw new C2343i(AMapException.ERROR_SOCKET);
                                }
                            } catch (InterruptedIOException unused3) {
                                throw new C2343i(AMapException.ERROR_UNKNOWN);
                            }
                        } catch (ConnectException unused4) {
                            throw new C2343i(AMapException.ERROR_CONNECTION);
                        }
                    } catch (UnknownHostException unused5) {
                        throw new C2343i(AMapException.ERROR_UNKNOW_HOST);
                    }
                } catch (MalformedURLException unused6) {
                    throw new C2343i(AMapException.ERROR_URL);
                }
            } catch (C2343i e) {
                throw e;
            } catch (IOException unused7) {
                throw new C2343i(AMapException.ERROR_IO);
            }
        } finally {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th) {
                    C2222ab.m13687a(th, "ht", "mgr");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C2292bo m13406a(String str, boolean z, String str2, Map<String, String> map, byte[] bArr, boolean z2) throws C2343i {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        httpURLConnection = m13407a(str, z, str2, map, true);
                                        if (bArr != null && bArr.length > 0) {
                                            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                                            dataOutputStream.write(bArr);
                                            dataOutputStream.close();
                                        }
                                        return m13405a(httpURLConnection, z2);
                                    } catch (MalformedURLException e) {
                                        e.printStackTrace();
                                        throw new C2343i(AMapException.ERROR_URL);
                                    }
                                } catch (SocketTimeoutException e2) {
                                    e2.printStackTrace();
                                    throw new C2343i(AMapException.ERROR_SOCKE_TIME_OUT);
                                }
                            } catch (SocketException e3) {
                                e3.printStackTrace();
                                throw new C2343i(AMapException.ERROR_SOCKET);
                            }
                        } catch (InterruptedIOException unused) {
                            throw new C2343i(AMapException.ERROR_UNKNOWN);
                        }
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        throw new C2343i(AMapException.ERROR_IO);
                    }
                } catch (ConnectException e5) {
                    e5.printStackTrace();
                    throw new C2343i(AMapException.ERROR_CONNECTION);
                }
            } catch (C2343i e6) {
                C2222ab.m13687a(e6, "ht", "mPt");
                throw e6;
            } catch (UnknownHostException e7) {
                e7.printStackTrace();
                throw new C2343i(AMapException.ERROR_UNKNOW_HOST);
            }
        } finally {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th) {
                    C2222ab.m13687a(th, "ht", "mPt");
                }
            }
        }
    }

    /* renamed from: a */
    private String m13411a(int i, String str, Map<String, String> map) {
        String str2 = "";
        if (i == 1) {
            str2 = C2278bh.f11139b;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        Uri parse = Uri.parse(str);
        String host = parse.getHost();
        String uri = parse.buildUpon().encodedAuthority(str2).build().toString();
        if (map != null) {
            map.put("targetHost", host);
        }
        if (this.f11147c) {
            this.f11154j.m13399b(str2);
        }
        return uri;
    }

    /* renamed from: a */
    HttpURLConnection m13407a(String str, boolean z, String str2, Map<String, String> map, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection;
        C2357m.m13187b();
        if (map == null) {
            map = new HashMap<>();
        }
        C2286b a = this.f11154j.m13401a();
        if (z && !TextUtils.isEmpty(str2)) {
            a = this.f11154j.m13400a(str2);
        }
        String a2 = m13411a(C2278bh.f11138a, str, map);
        if (this.f11147c) {
            a2 = C2360o.m13144a(a2);
        }
        URL url = new URL(a2);
        C2278bh.AbstractC2279a aVar = this.f11155k;
        URLConnection a3 = aVar != null ? aVar.m13426a(this.f11149e, url) : null;
        if (a3 == null) {
            Proxy proxy = this.f11149e;
            if (proxy != null) {
                a3 = url.openConnection(proxy);
            } else {
                a3 = url.openConnection();
            }
        }
        if (this.f11147c) {
            httpURLConnection = (HttpsURLConnection) a3;
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            httpsURLConnection.setSSLSocketFactory(this.f11148d.getSocketFactory());
            httpsURLConnection.setHostnameVerifier(a);
        } else {
            httpURLConnection = (HttpURLConnection) a3;
        }
        if (Build.VERSION.SDK != null && Build.VERSION.SDK_INT > 13) {
            httpURLConnection.setRequestProperty(HttpConstants.Header.CONNECTION, "close");
        }
        m13403a(map, httpURLConnection);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.util.zip.GZIPInputStream] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.amap.api.p215b.p216a.C2292bo m13405a(java.net.HttpURLConnection r11, boolean r12) throws com.amap.api.p215b.p216a.C2343i, java.io.IOException {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p215b.p216a.C2283bk.m13405a(java.net.HttpURLConnection, boolean):com.amap.api.b.a.bo");
    }

    /* renamed from: a */
    private void m13403a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        if (map != null) {
            for (String str : map.keySet()) {
                httpURLConnection.addRequestProperty(str, map.get(str));
            }
        }
        try {
            httpURLConnection.addRequestProperty("csid", this.f11153i);
        } catch (Throwable th) {
            C2222ab.m13687a(th, "ht", "adh");
        }
        httpURLConnection.setConnectTimeout(this.f11145a);
        httpURLConnection.setReadTimeout(this.f11146b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpUrlUtil.java */
    /* renamed from: com.amap.api.b.a.bk$b */
    /* loaded from: classes.dex */
    public static class C2286b implements HostnameVerifier {

        /* renamed from: a */
        private String f11158a;

        /* renamed from: b */
        private String f11159b;

        private C2286b() {
        }

        /* renamed from: a */
        public void m13397a(String str) {
            this.f11158a = str;
        }

        /* renamed from: b */
        public void m13396b(String str) {
            this.f11159b = str;
        }

        /* renamed from: a */
        public String m13398a() {
            return this.f11159b;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            if (!TextUtils.isEmpty(this.f11158a)) {
                return this.f11158a.equals(str);
            }
            if (!TextUtils.isEmpty(this.f11159b)) {
                return defaultHostnameVerifier.verify(this.f11159b, sSLSession);
            }
            return defaultHostnameVerifier.verify(str, sSLSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpUrlUtil.java */
    /* renamed from: com.amap.api.b.a.bk$a */
    /* loaded from: classes.dex */
    public static class C2285a {

        /* renamed from: a */
        private Vector<C2286b> f11156a;

        /* renamed from: b */
        private volatile C2286b f11157b;

        private C2285a() {
            this.f11156a = new Vector<>();
            this.f11157b = new C2286b();
        }

        /* renamed from: a */
        public C2286b m13401a() {
            return this.f11157b;
        }

        /* renamed from: a */
        public C2286b m13400a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.f11157b;
            }
            for (int i = 0; i < this.f11156a.size(); i++) {
                C2286b bVar = this.f11156a.get(i);
                if (bVar != null && bVar.m13398a().equals(str)) {
                    return bVar;
                }
            }
            C2286b bVar2 = new C2286b();
            bVar2.m13396b(str);
            this.f11156a.add(bVar2);
            return bVar2;
        }

        /* renamed from: b */
        public void m13399b(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f11157b.m13397a(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m13404a(Map<String, String> map) {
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
}
