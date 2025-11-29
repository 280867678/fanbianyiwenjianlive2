package com.amap.api.p213a.p214a;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.amap.api.maps.AMapException;
import com.amap.api.p213a.p214a.BaseNetManager;
import com.amap.api.p213a.p214a.DownloadManager;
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

/* renamed from: com.amap.api.a.a.iy */
/* loaded from: classes.dex */
public class HttpUrlUtil {

    /* renamed from: a */
    private int f10290a;

    /* renamed from: b */
    private int f10291b;

    /* renamed from: c */
    private boolean f10292c;

    /* renamed from: d */
    private SSLContext f10293d;

    /* renamed from: e */
    private Proxy f10294e;

    /* renamed from: f */
    private volatile boolean f10295f;

    /* renamed from: g */
    private long f10296g;

    /* renamed from: h */
    private long f10297h;

    /* renamed from: i */
    private String f10298i;

    /* renamed from: j */
    private C2154a f10299j;

    /* renamed from: k */
    private BaseNetManager.AbstractC2151a f10300k;

    /* renamed from: b */
    private void m14405b() {
        try {
            this.f10298i = UUID.randomUUID().toString().replaceAll("-", "").toLowerCase();
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "ht", "ic");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HttpUrlUtil(int i, int i2, Proxy proxy, boolean z) {
        this(i, i2, proxy, z, null);
    }

    HttpUrlUtil(int i, int i2, Proxy proxy, boolean z, BaseNetManager.AbstractC2151a aVar) {
        boolean z2 = false;
        this.f10295f = false;
        this.f10296g = -1L;
        this.f10297h = 0L;
        this.f10290a = i;
        this.f10291b = i2;
        this.f10294e = proxy;
        this.f10292c = (z || HttpsDecisionUtil.m14963a().m14958b()) ? true : z2;
        this.f10300k = aVar;
        m14405b();
        if (this.f10292c) {
            try {
                SSLContext instance = SSLContext.getInstance("TLS");
                instance.init(null, null, null);
                this.f10293d = instance;
            } catch (Throwable th) {
                BasicLogHandler.m14831a(th, "ht", "ne");
            }
        }
        this.f10299j = new C2154a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14415a() {
        this.f10295f = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14413a(long j) {
        this.f10297h = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m14404b(long j) {
        this.f10296g = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14411a(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, byte[] bArr, DownloadManager.AbstractC2152a aVar) {
        HttpURLConnection httpURLConnection;
        Throwable th;
        int read;
        if (aVar != null) {
            InputStream inputStream = null;
            try {
                try {
                    String a = m14407a(map2);
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(str);
                    if (a != null) {
                        stringBuffer.append("?");
                        stringBuffer.append(a);
                    }
                    boolean z2 = true;
                    boolean z3 = bArr != null && bArr.length > 0;
                    httpURLConnection = m14410a(stringBuffer.toString(), z, str2, map, z3);
                    try {
                        httpURLConnection.setRequestProperty("RANGE", "bytes=" + this.f10297h + "-");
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
                            aVar.onException(new AMapCoreException("网络异常原因：" + httpURLConnection.getResponseMessage() + " 网络异常状态码：" + responseCode));
                        }
                        InputStream inputStream2 = httpURLConnection.getInputStream();
                        byte[] bArr2 = new byte[1024];
                        while (!Thread.interrupted() && !this.f10295f && (read = inputStream2.read(bArr2, 0, 1024)) > 0 && (this.f10296g == -1 || this.f10297h < this.f10296g)) {
                            if (read == 1024) {
                                aVar.onDownload(bArr2, this.f10297h);
                            } else {
                                byte[] bArr3 = new byte[read];
                                System.arraycopy(bArr2, 0, bArr3, 0, read);
                                aVar.onDownload(bArr3, this.f10297h);
                            }
                            this.f10297h += read;
                        }
                        if (this.f10295f) {
                            aVar.onStop();
                        } else {
                            aVar.onFinish();
                        }
                        if (inputStream2 != null) {
                            try {
                                inputStream2.close();
                            } catch (IOException e) {
                                BasicLogHandler.m14831a(e, "ht", "mdr");
                            } catch (Throwable th2) {
                                BasicLogHandler.m14831a(th2, "ht", "mdr");
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            aVar.onException(th);
                            if (0 != 0) {
                                try {
                                    inputStream.close();
                                } catch (IOException e2) {
                                    BasicLogHandler.m14831a(e2, "ht", "mdr");
                                } catch (Throwable th4) {
                                    BasicLogHandler.m14831a(th4, "ht", "mdr");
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
                                    BasicLogHandler.m14831a(e3, "ht", "mdr");
                                } catch (Throwable th6) {
                                    BasicLogHandler.m14831a(th6, "ht", "mdr");
                                }
                            }
                            if (httpURLConnection != null) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (Throwable th7) {
                                    BasicLogHandler.m14831a(th7, "ht", "mdr");
                                }
                            }
                            throw th5;
                        }
                    }
                } catch (Throwable th8) {
                    BasicLogHandler.m14831a(th8, "ht", "mdr");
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
    public Map<String, String> m14412a(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, boolean z2) throws AMapCoreException {
        String headerFieldKey;
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        String a = m14407a(map2);
                                        StringBuffer stringBuffer = new StringBuffer();
                                        stringBuffer.append(str);
                                        if (a != null) {
                                            stringBuffer.append("?");
                                            stringBuffer.append(a);
                                        }
                                        httpURLConnection = m14410a(stringBuffer.toString(), z, str2, map, false);
                                        if (httpURLConnection.getResponseCode() < 400) {
                                            HashMap hashMap = new HashMap();
                                            for (int i = 0; i < 50 && (headerFieldKey = httpURLConnection.getHeaderFieldKey(i)) != null; i++) {
                                                hashMap.put(headerFieldKey.toLowerCase(), httpURLConnection.getHeaderField(headerFieldKey));
                                            }
                                            return hashMap;
                                        }
                                        throw new AMapCoreException("http读取header失败");
                                    } catch (SocketException unused) {
                                        throw new AMapCoreException(AMapException.ERROR_SOCKET);
                                    }
                                } catch (AMapCoreException e) {
                                    throw e;
                                }
                            } catch (UnknownHostException unused2) {
                                throw new AMapCoreException(AMapException.ERROR_UNKNOW_HOST);
                            }
                        } catch (IOException unused3) {
                            throw new AMapCoreException(AMapException.ERROR_IO);
                        }
                    } catch (InterruptedIOException unused4) {
                        throw new AMapCoreException(AMapException.ERROR_UNKNOWN);
                    }
                } catch (ConnectException unused5) {
                    throw new AMapCoreException(AMapException.ERROR_CONNECTION);
                }
            } catch (MalformedURLException unused6) {
                throw new AMapCoreException(AMapException.ERROR_URL);
            } catch (SocketTimeoutException unused7) {
                throw new AMapCoreException(AMapException.ERROR_SOCKE_TIME_OUT);
            }
        } finally {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th) {
                    BasicLogHandler.m14831a(th, "hth", "mgr");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ResponseEntity m14403b(String str, boolean z, String str2, Map<String, String> map, Map<String, String> map2, boolean z2) throws AMapCoreException {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        String a = m14407a(map2);
                                        StringBuffer stringBuffer = new StringBuffer();
                                        stringBuffer.append(str);
                                        if (a != null) {
                                            stringBuffer.append("?");
                                            stringBuffer.append(a);
                                        }
                                        httpURLConnection = m14410a(stringBuffer.toString(), z, str2, map, false);
                                        return m14408a(httpURLConnection, z2);
                                    } finally {
                                        if (httpURLConnection != null) {
                                            try {
                                                httpURLConnection.disconnect();
                                            } catch (Throwable th) {
                                                BasicLogHandler.m14831a(th, "ht", "mgr");
                                            }
                                        }
                                    }
                                } catch (SocketException unused) {
                                    throw new AMapCoreException(AMapException.ERROR_SOCKET);
                                }
                            } catch (InterruptedIOException unused2) {
                                throw new AMapCoreException(AMapException.ERROR_UNKNOWN);
                            }
                        } catch (ConnectException unused3) {
                            throw new AMapCoreException(AMapException.ERROR_CONNECTION);
                        }
                    } catch (UnknownHostException unused4) {
                        throw new AMapCoreException(AMapException.ERROR_UNKNOW_HOST);
                    }
                } catch (AMapCoreException e) {
                    throw e;
                }
            } catch (MalformedURLException unused5) {
                throw new AMapCoreException(AMapException.ERROR_URL);
            }
        } catch (SocketTimeoutException unused6) {
            throw new AMapCoreException(AMapException.ERROR_SOCKE_TIME_OUT);
        } catch (IOException unused7) {
            throw new AMapCoreException(AMapException.ERROR_IO);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ResponseEntity m14409a(String str, boolean z, String str2, Map<String, String> map, byte[] bArr, boolean z2) throws AMapCoreException {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        httpURLConnection = m14410a(str, z, str2, map, true);
                                        if (bArr != null && bArr.length > 0) {
                                            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                                            dataOutputStream.write(bArr);
                                            dataOutputStream.close();
                                        }
                                        return m14408a(httpURLConnection, z2);
                                    } catch (MalformedURLException e) {
                                        e.printStackTrace();
                                        throw new AMapCoreException(AMapException.ERROR_URL);
                                    }
                                } catch (SocketTimeoutException e2) {
                                    e2.printStackTrace();
                                    throw new AMapCoreException(AMapException.ERROR_SOCKE_TIME_OUT);
                                }
                            } catch (SocketException e3) {
                                e3.printStackTrace();
                                throw new AMapCoreException(AMapException.ERROR_SOCKET);
                            }
                        } catch (InterruptedIOException unused) {
                            throw new AMapCoreException(AMapException.ERROR_UNKNOWN);
                        }
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        throw new AMapCoreException(AMapException.ERROR_IO);
                    }
                } catch (ConnectException e5) {
                    e5.printStackTrace();
                    throw new AMapCoreException(AMapException.ERROR_CONNECTION);
                }
            } catch (AMapCoreException e6) {
                BasicLogHandler.m14831a(e6, "ht", "mPt");
                throw e6;
            } catch (UnknownHostException e7) {
                e7.printStackTrace();
                throw new AMapCoreException(AMapException.ERROR_UNKNOW_HOST);
            }
        } finally {
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable th) {
                    BasicLogHandler.m14831a(th, "ht", "mPt");
                }
            }
        }
    }

    /* renamed from: a */
    private String m14414a(int i, String str, Map<String, String> map) {
        String str2 = "";
        if (i == 1) {
            str2 = BaseNetManager.f10284b;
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
        if (this.f10292c) {
            this.f10299j.m14400b(str2);
        }
        return uri;
    }

    /* renamed from: a */
    HttpURLConnection m14410a(String str, boolean z, String str2, Map<String, String> map, boolean z2) throws IOException {
        HttpURLConnection httpURLConnection;
        DeviceInfo.m15003b();
        if (map == null) {
            map = new HashMap<>();
        }
        C2155b a = this.f10299j.m14402a();
        if (z && !TextUtils.isEmpty(str2)) {
            a = this.f10299j.m14401a(str2);
        }
        String a2 = m14414a(BaseNetManager.f10283a, str, map);
        if (this.f10292c) {
            a2 = HttpsDecisionUtil.m14960a(a2);
        }
        URL url = new URL(a2);
        BaseNetManager.AbstractC2151a aVar = this.f10300k;
        URLConnection a3 = aVar != null ? aVar.m14424a(this.f10294e, url) : null;
        if (a3 == null) {
            Proxy proxy = this.f10294e;
            if (proxy != null) {
                a3 = url.openConnection(proxy);
            } else {
                a3 = url.openConnection();
            }
        }
        if (this.f10292c) {
            httpURLConnection = (HttpsURLConnection) a3;
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            httpsURLConnection.setSSLSocketFactory(this.f10293d.getSocketFactory());
            httpsURLConnection.setHostnameVerifier(a);
        } else {
            httpURLConnection = (HttpURLConnection) a3;
        }
        if (Build.VERSION.SDK != null && Build.VERSION.SDK_INT > 13) {
            httpURLConnection.setRequestProperty(HttpConstants.Header.CONNECTION, "close");
        }
        m14406a(map, httpURLConnection);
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
    private com.amap.api.p213a.p214a.ResponseEntity m14408a(java.net.HttpURLConnection r11, boolean r12) throws com.amap.api.p213a.p214a.AMapCoreException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.HttpUrlUtil.m14408a(java.net.HttpURLConnection, boolean):com.amap.api.a.a.jc");
    }

    /* renamed from: a */
    private void m14406a(Map<String, String> map, HttpURLConnection httpURLConnection) {
        if (map != null) {
            for (String str : map.keySet()) {
                httpURLConnection.addRequestProperty(str, map.get(str));
            }
        }
        try {
            httpURLConnection.addRequestProperty("csid", this.f10298i);
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "ht", "adh");
        }
        httpURLConnection.setConnectTimeout(this.f10290a);
        httpURLConnection.setReadTimeout(this.f10291b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpUrlUtil.java */
    /* renamed from: com.amap.api.a.a.iy$b */
    /* loaded from: classes.dex */
    public static class C2155b implements HostnameVerifier {

        /* renamed from: a */
        private String f10303a;

        /* renamed from: b */
        private String f10304b;

        private C2155b() {
        }

        /* renamed from: a */
        public void m14398a(String str) {
            this.f10303a = str;
        }

        /* renamed from: b */
        public void m14397b(String str) {
            this.f10304b = str;
        }

        /* renamed from: a */
        public String m14399a() {
            return this.f10304b;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            if (!TextUtils.isEmpty(this.f10303a)) {
                return this.f10303a.equals(str);
            }
            if (!TextUtils.isEmpty(this.f10304b)) {
                return defaultHostnameVerifier.verify(this.f10304b, sSLSession);
            }
            return defaultHostnameVerifier.verify(str, sSLSession);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpUrlUtil.java */
    /* renamed from: com.amap.api.a.a.iy$a */
    /* loaded from: classes.dex */
    public static class C2154a {

        /* renamed from: a */
        private Vector<C2155b> f10301a;

        /* renamed from: b */
        private volatile C2155b f10302b;

        private C2154a() {
            this.f10301a = new Vector<>();
            this.f10302b = new C2155b();
        }

        /* renamed from: a */
        public C2155b m14402a() {
            return this.f10302b;
        }

        /* renamed from: a */
        public C2155b m14401a(String str) {
            if (TextUtils.isEmpty(str)) {
                return this.f10302b;
            }
            for (int i = 0; i < this.f10301a.size(); i++) {
                C2155b bVar = this.f10301a.get(i);
                if (bVar != null && bVar.m14399a().equals(str)) {
                    return bVar;
                }
            }
            C2155b bVar2 = new C2155b();
            bVar2.m14397b(str);
            this.f10301a.add(bVar2);
            return bVar2;
        }

        /* renamed from: b */
        public void m14400b(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.f10302b.m14398a(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m14407a(Map<String, String> map) {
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
