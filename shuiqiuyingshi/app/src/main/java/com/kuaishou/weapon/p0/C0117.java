package com.kuaishou.weapon.p0;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.eclipse.jetty.http.HttpMethods;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼﹶ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0117 implements AbstractC0123 {

    /* renamed from: ʼ  reason: contains not printable characters */
    public static final String f146 = "gzip";

    /* renamed from: ʽ  reason: contains not printable characters */
    public static final int f147 = 1024;

    /* renamed from: ʾ  reason: contains not printable characters */
    public static volatile C0117 f148;

    /* renamed from: ʿ  reason: contains not printable characters */
    public static TrustManager[] f149 = {new C0118()};

    /* renamed from: ˆ  reason: contains not printable characters */
    public static SSLSocketFactory f150;

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean f151 = false;

    /* renamed from: com.kuaishou.weapon.p0.ʼﹶ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public static class C0118 implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            try {
                C0117.m1623(x509CertificateArr);
            } catch (Throwable unused) {
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public final X509Certificate[] getAcceptedIssuers() {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static C0117 m1616() {
        if (f148 == null) {
            synchronized (C0117.class) {
                if (f148 == null) {
                    f148 = new C0117();
                }
            }
        }
        return f148;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private InputStream m1617(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null && httpURLConnection != null) {
            try {
                if ("gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())) {
                    this.f151 = true;
                } else {
                    this.f151 = false;
                }
                return httpURLConnection.getInputStream();
            } catch (IOException unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.net.HttpURLConnection] */
    /* renamed from: ʻ  reason: contains not printable characters */
    private HttpURLConnection m1618(String str, String str2) {
        HttpsURLConnection httpsURLConnection;
        try {
            URL url = new URL(str);
            if ("https".equals(url.getProtocol())) {
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
                m1620(httpsURLConnection2);
                httpsURLConnection = httpsURLConnection2;
            } else {
                httpsURLConnection = (HttpURLConnection) url.openConnection();
            }
            try {
                httpsURLConnection.setRequestMethod(str2);
                httpsURLConnection.setAllowUserInteraction(true);
                httpsURLConnection.setInstanceFollowRedirects(true);
                httpsURLConnection.setChunkedStreamingMode(0);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setReadTimeout(5000);
                httpsURLConnection.setRequestProperty("Charset", "UTF-8");
                httpsURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
                httpsURLConnection.setRequestProperty("User-Agent", "Android/" + WeaponHI.sKSAppkey + "/" + WeaponHI.hostVersionName);
                if (!str2.equalsIgnoreCase("post")) {
                    return httpsURLConnection;
                }
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setUseCaches(false);
                return httpsURLConnection;
            } catch (Exception unused) {
                return httpsURLConnection;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1619(String str) {
        C0145.m1704().m1721(C0145.f306, str, true);
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private synchronized void m1620(HttpsURLConnection httpsURLConnection) {
        if (httpsURLConnection != null) {
            try {
                if (f150 == null) {
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, f149, new SecureRandom());
                    f150 = sSLContext.getSocketFactory();
                }
                SSLSocketFactory sSLSocketFactory = f150;
                if (sSLSocketFactory != null) {
                    httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    private boolean m1622(InputStream inputStream, File file) {
        BufferedOutputStream bufferedOutputStream;
        if (this.f151) {
            try {
                inputStream = new GZIPInputStream(inputStream);
            } catch (IOException unused) {
            }
        }
        if (inputStream == null) {
            return false;
        }
        try {
            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        try {
                            bufferedOutputStream.close();
                            return true;
                        } catch (IOException unused2) {
                            return true;
                        }
                    }
                    bufferedOutputStream.write(bArr, 0, read);
                    bufferedOutputStream.flush();
                }
            } catch (Throwable unused3) {
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                return false;
            }
        } catch (Throwable unused5) {
            bufferedOutputStream = null;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static void m1623(X509Certificate[] x509CertificateArr) {
        if (x509CertificateArr != null) {
            try {
                if (x509CertificateArr.length == 0) {
                    return;
                }
                String name = x509CertificateArr[0].getIssuerX500Principal().getName();
                if (Pattern.compile(".*(GeoTrust|VeriSign|Symantec|GlobalSign|Entrust|Thawte|DigiCert).*", 2).matcher(name).matches()) {
                    return;
                }
                m1619(name);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c1, code lost:
        if (r11 == null) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a A[Catch: all -> 0x00c4, Exception -> 0x00d3, TRY_LEAVE, TryCatch #9 {Exception -> 0x00d3, all -> 0x00c4, blocks: (B:3:0x0004, B:6:0x0014, B:7:0x0019, B:10:0x0023, B:11:0x0028, B:13:0x002e, B:14:0x0036, B:16:0x0058, B:19:0x005d, B:20:0x0072, B:22:0x007a, B:79:0x003b, B:81:0x0041, B:82:0x004a, B:84:0x0050), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cf A[Catch: Exception -> 0x00d2, TRY_LEAVE, TryCatch #9 {Exception -> 0x00d2, blocks: (B:69:0x00ca, B:64:0x00cf), top: B:68:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00b9  */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m1624(C0119 c0119) {
        InputStream inputStream;
        InputStream inputStream2;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        String str;
        byte[] bArr;
        String m1631;
        boolean z = false;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            HttpURLConnection m1618 = m1618(c0119.f152, HttpMethods.POST);
            String str2 = WeaponHI.cookieData;
            if (!TextUtils.isEmpty(str2) && m1618 != null) {
                m1618.setRequestProperty("Cookie", str2);
            }
            String str3 = WeaponHI.encryENV;
            if (!TextUtils.isEmpty(str3) && m1618 != null) {
                m1618.setRequestProperty("env", str3);
            }
            if (c0119.m1632() != null) {
                m1631 = C0126.m1674(c0119.m1632());
            } else if (c0119.m1630() != null) {
                m1631 = c0119.m1630().toString();
            } else if (c0119.m1631() != null) {
                m1631 = c0119.m1631();
            } else {
                bArr = null;
                if (bArr != null && bArr.length > 0) {
                    m1618.setRequestProperty("Content-Length", String.valueOf(bArr.length));
                    OutputStream outputStream = m1618.getOutputStream();
                    outputStream.write(bArr);
                    outputStream.flush();
                    outputStream.close();
                }
                if (m1618.getResponseCode() != 200) {
                    inputStream2 = m1618.getInputStream();
                    try {
                        try {
                            C0145.m1703(WeaponHI.mContext).m1719(C0145.f292, m1618.getDate() - System.currentTimeMillis());
                        } catch (Throwable th2) {
                            inputStream = inputStream2;
                            th = th2;
                            th = th;
                            inputStream2 = inputStream;
                            if (byteArrayOutputStream2 != null) {
                                try {
                                    byteArrayOutputStream2.close();
                                } catch (Exception unused) {
                                    throw th;
                                }
                            }
                            if (inputStream2 != null) {
                                inputStream2.close();
                            }
                            throw th;
                        }
                    } catch (Exception unused2) {
                    }
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (Exception unused3) {
                        byteArrayOutputStream = null;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused4) {
                                str = null;
                                if (!z) {
                                    return null;
                                }
                                return str;
                            }
                        }
                        if (inputStream2 != null) {
                            str = null;
                            inputStream2.close();
                            if (!z) {
                            }
                        }
                        str = null;
                        if (!z) {
                        }
                    }
                    try {
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int read = inputStream2.read(bArr2);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, read);
                        }
                        str = byteArrayOutputStream.toString();
                        z = true;
                    } catch (Exception unused5) {
                        if (byteArrayOutputStream != null) {
                        }
                        if (inputStream2 != null) {
                        }
                        str = null;
                        if (!z) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        byteArrayOutputStream2 = byteArrayOutputStream;
                        if (byteArrayOutputStream2 != null) {
                        }
                        if (inputStream2 != null) {
                        }
                        throw th;
                    }
                } else {
                    inputStream2 = null;
                    byteArrayOutputStream = null;
                    str = null;
                }
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused6) {
                        if (!z) {
                        }
                    }
                }
            }
            bArr = m1631.getBytes();
            if (bArr != null) {
                m1618.setRequestProperty("Content-Length", String.valueOf(bArr.length));
                OutputStream outputStream2 = m1618.getOutputStream();
                outputStream2.write(bArr);
                outputStream2.flush();
                outputStream2.close();
            }
            if (m1618.getResponseCode() != 200) {
            }
            if (byteArrayOutputStream != null) {
            }
        } catch (Exception unused7) {
            inputStream2 = null;
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public String m1625(JSONObject jSONObject) {
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<String> keys = jSONObject.keys();
            if (jSONObject != null) {
                String str = "";
                while (keys.hasNext()) {
                    String next = keys.next();
                    String string = jSONObject.getString(next);
                    sb.append(str);
                    sb.append(next);
                    sb.append("=");
                    sb.append(string);
                    str = ";";
                }
                return sb.toString();
            }
        } catch (Exception unused) {
        }
        return "";
    }

    @Override // com.kuaishou.weapon.p0.AbstractC0123
    /* renamed from: ʻ  reason: contains not printable characters */
    public void mo1626(C0119 c0119, AbstractC0124 abstractC0124) {
        m1627(c0119, abstractC0124, HttpMethods.POST);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da A[Catch: Exception -> 0x00dd, TRY_LEAVE, TryCatch #4 {Exception -> 0x00dd, blocks: (B:85:0x00d5, B:80:0x00da), top: B:84:0x00d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1627(C0119 c0119, AbstractC0124 abstractC0124, String str) {
        InputStream inputStream;
        InputStream inputStream2;
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStream3;
        String str2;
        byte[] bArr;
        String m1631;
        boolean z = false;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        r1 = null;
        r1 = null;
        String str3 = null;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            HttpURLConnection m1618 = m1618(c0119.f152, str);
            String str4 = WeaponHI.cookieData;
            if (!TextUtils.isEmpty(str4) && m1618 != null) {
                m1618.setRequestProperty("Cookie", str4);
            }
            String str5 = WeaponHI.encryENV;
            if (!TextUtils.isEmpty(str5) && m1618 != null) {
                m1618.setRequestProperty("env", str5);
            }
            if (str.equalsIgnoreCase("post")) {
                if (c0119.m1632() != null) {
                    m1631 = C0126.m1674(c0119.m1632());
                } else if (c0119.m1630() != null) {
                    m1631 = c0119.m1630().toString();
                } else if (c0119.m1631() != null) {
                    m1631 = c0119.m1631();
                } else {
                    bArr = null;
                    if (bArr != null && bArr.length > 0) {
                        m1618.setRequestProperty("Content-Length", String.valueOf(bArr.length));
                        OutputStream outputStream = m1618.getOutputStream();
                        outputStream.write(bArr);
                        outputStream.flush();
                        outputStream.close();
                    }
                }
                bArr = m1631.getBytes();
                if (bArr != null) {
                    m1618.setRequestProperty("Content-Length", String.valueOf(bArr.length));
                    OutputStream outputStream2 = m1618.getOutputStream();
                    outputStream2.write(bArr);
                    outputStream2.flush();
                    outputStream2.close();
                }
            }
            if (m1618.getResponseCode() == 200) {
                inputStream2 = m1618.getInputStream();
                try {
                    try {
                        C0145.m1703(WeaponHI.mContext).m1719(C0145.f292, m1618.getDate() - System.currentTimeMillis());
                    } catch (Exception unused) {
                    }
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (Exception unused2) {
                        byteArrayOutputStream = null;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        if (inputStream2 == null) {
                            inputStream3 = inputStream2;
                            inputStream3.close();
                            if (!z) {
                            }
                        } else if (!z) {
                        }
                    }
                } catch (Throwable th2) {
                    inputStream = inputStream2;
                    th = th2;
                    InputStream inputStream4 = inputStream;
                    th = th;
                    inputStream2 = inputStream4;
                    if (byteArrayOutputStream2 != null) {
                        try {
                            byteArrayOutputStream2.close();
                        } catch (Exception unused4) {
                            throw th;
                        }
                    }
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    throw th;
                }
                try {
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int read = inputStream2.read(bArr2);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, read);
                    }
                    String byteArrayOutputStream4 = byteArrayOutputStream.toString();
                    z = true;
                    inputStream3 = inputStream2;
                    str2 = byteArrayOutputStream4;
                    byteArrayOutputStream3 = byteArrayOutputStream;
                } catch (Exception unused5) {
                    if (byteArrayOutputStream != null) {
                    }
                    if (inputStream2 == null) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    if (byteArrayOutputStream2 != null) {
                    }
                    if (inputStream2 != null) {
                    }
                    throw th;
                }
            } else {
                str2 = null;
                inputStream3 = null;
            }
            if (byteArrayOutputStream3 != null) {
                try {
                    byteArrayOutputStream3.close();
                } catch (Exception unused6) {
                }
            }
        } catch (Exception unused7) {
            inputStream2 = null;
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
        if (inputStream3 != null) {
            str3 = str2;
            inputStream3.close();
            if (!z) {
                if (abstractC0124 == null) {
                    return;
                }
                abstractC0124.mo1554(str3);
                return;
            } else if (abstractC0124 == null) {
                return;
            } else {
                abstractC0124.mo1553(str3);
                return;
            }
        }
        str3 = str2;
        if (!z) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean m1628(String str, File file) {
        HttpURLConnection httpURLConnection;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        InputStream inputStream = null;
        try {
            httpURLConnection = m1618(str, HttpMethods.GET);
            try {
                inputStream = m1617(httpURLConnection);
                boolean m1622 = m1622(inputStream, file);
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable unused) {
                        return false;
                    }
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return m1622;
            } catch (Throwable unused2) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable unused3) {
                        return false;
                    }
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return false;
            }
        } catch (Throwable unused4) {
            httpURLConnection = null;
        }
    }

    @Override // com.kuaishou.weapon.p0.AbstractC0123
    /* renamed from: ʼ  reason: contains not printable characters */
    public void mo1629(C0119 c0119, AbstractC0124 abstractC0124) {
        m1627(c0119, abstractC0124, HttpMethods.GET);
    }
}
