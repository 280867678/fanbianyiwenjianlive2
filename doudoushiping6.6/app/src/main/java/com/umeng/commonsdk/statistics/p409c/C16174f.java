package com.umeng.commonsdk.statistics.p409c;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.tencent.bugly.BuglyStrategy;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.statistics.C16111a;
import com.umeng.commonsdk.statistics.C16164c;
import com.umeng.commonsdk.statistics.p407a.C16112a;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.commonsdk.statistics.p407a.C16114c;
import com.umeng.commonsdk.statistics.p407a.C16115d;
import com.umeng.commonsdk.statistics.p410d.C16178a;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* renamed from: com.umeng.commonsdk.statistics.c.f */
/* loaded from: classes3.dex */
public class C16174f {

    /* renamed from: e */
    private static boolean f50311e;

    /* renamed from: a */
    private String f50312a = "10.0.0.172";

    /* renamed from: b */
    private int f50313b = 80;

    /* renamed from: c */
    private Context f50314c;

    /* renamed from: d */
    private AbstractC16173e f50315d;

    public C16174f(Context context) {
        this.f50314c = context;
    }

    /* renamed from: a */
    public void m23770a(AbstractC16173e eVar) {
        this.f50315d = eVar;
    }

    /* renamed from: a */
    private void m23771a() {
        String a = C15970a.m24685a(this.f50314c, "domain_p", "");
        String a2 = C15970a.m24685a(this.f50314c, "domain_s", "");
        if (!TextUtils.isEmpty(a)) {
            C16164c.f50289a = C16112a.m24041b(a);
        }
        if (!TextUtils.isEmpty(a2)) {
            C16164c.f50290b = C16112a.m24041b(a2);
        }
        C16111a.f50124e = new String[]{C16164c.f50289a, C16164c.f50290b};
        int b = C16178a.m23764a(this.f50314c).m23761b();
        if (b == -1) {
            return;
        }
        if (b == 0) {
            C16111a.f50124e = new String[]{C16164c.f50289a, C16164c.f50290b};
        } else if (b == 1) {
            C16111a.f50124e = new String[]{C16164c.f50290b, C16164c.f50289a};
        }
    }

    /* renamed from: a */
    public byte[] m23768a(byte[] bArr, boolean z) {
        m23771a();
        byte[] bArr2 = null;
        int i = 0;
        while (true) {
            if (i >= C16111a.f50124e.length) {
                break;
            }
            bArr2 = m23769a(bArr, C16111a.f50124e[i]);
            if (bArr2 != null) {
                AbstractC16173e eVar = this.f50315d;
                if (eVar != null) {
                    eVar.mo23775b(z);
                }
            } else {
                AbstractC16173e eVar2 = this.f50315d;
                if (eVar2 != null) {
                    eVar2.mo23772k();
                }
                i++;
            }
        }
        return bArr2;
    }

    /* renamed from: b */
    private boolean m23767b() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        if (this.f50314c.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f50314c.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f50314c.getSystemService("connectivity");
            if (!(!C16113b.m24025a(this.f50314c, "android.permission.ACCESS_NETWORK_STATE") || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 1 || (extraInfo = activeNetworkInfo.getExtraInfo()) == null)) {
                if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap")) {
                    if (extraInfo.equals("uniwap")) {
                    }
                }
                return true;
            }
        } catch (Throwable th) {
            C16030ag.m24421a(this.f50314c, th);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0168: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:67:0x0168 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v3, types: [javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r9v4, types: [javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [javax.net.ssl.HttpsURLConnection] */
    /* renamed from: a */
    public byte[] m23769a(byte[] bArr, String str) {
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream;
        Throwable th;
        Throwable th2;
        OutputStream outputStream2 = null;
        try {
            try {
                if (this.f50315d != null) {
                    this.f50315d.mo23774i();
                }
                if (m23767b()) {
                    str = (HttpsURLConnection) new URL(str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f50312a, this.f50313b)));
                } else {
                    str = (HttpsURLConnection) new URL(str).openConnection();
                }
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                if (!f50311e) {
                    HttpsURLConnection.setDefaultHostnameVerifier(new X509HostnameVerifier() { // from class: com.umeng.commonsdk.statistics.c.f.1
                        @Override // org.apache.http.conn.ssl.X509HostnameVerifier
                        public void verify(String str2, X509Certificate x509Certificate) throws SSLException {
                        }

                        @Override // org.apache.http.conn.ssl.X509HostnameVerifier
                        public void verify(String str2, SSLSocket sSLSocket) throws IOException {
                        }

                        @Override // org.apache.http.conn.ssl.X509HostnameVerifier
                        public void verify(String str2, String[] strArr, String[] strArr2) throws SSLException {
                        }

                        @Override // org.apache.http.conn.ssl.X509HostnameVerifier, javax.net.ssl.HostnameVerifier
                        public boolean verify(String str2, SSLSession sSLSession) {
                            return true;
                        }
                    });
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, null, new SecureRandom());
                    HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
                    f50311e = true;
                }
                str.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                str.setRequestProperty("X-Umeng-Sdk", C16170d.m23782a(this.f50314c).m23780b());
                str.setRequestProperty("Content-Type", C16170d.m23782a(this.f50314c).m23783a());
                str.setRequestProperty("Msg-Type", "envelope/json");
                str.setConnectTimeout(BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH);
                str.setReadTimeout(BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH);
                str.setRequestMethod("POST");
                str.setDoOutput(true);
                str.setDoInput(true);
                boolean z = false;
                str.setUseCaches(false);
                outputStream = str.getOutputStream();
                try {
                    outputStream.write(bArr);
                    outputStream.flush();
                    str.connect();
                    if (this.f50315d != null) {
                        this.f50315d.mo23773j();
                    }
                    int responseCode = str.getResponseCode();
                    String headerField = str.getHeaderField("Content-Type");
                    if (!TextUtils.isEmpty(headerField) && headerField.equalsIgnoreCase("application/thrift")) {
                        z = true;
                    }
                    if (C16111a.f50125f) {
                        C16115d.m23967b("status code : " + responseCode + "; isThrifit:" + z);
                    }
                    if (responseCode != 200 || !z) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception e) {
                                C16030ag.m24421a(this.f50314c, e);
                            }
                        }
                        if (str != 0) {
                            str.disconnect();
                        }
                        return null;
                    }
                    C16115d.m23961c("Send message to server. status code is: " + responseCode);
                    InputStream inputStream = str.getInputStream();
                    try {
                        byte[] b = C16114c.m23977b(inputStream);
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception e2) {
                                C16030ag.m24421a(this.f50314c, e2);
                            }
                        }
                        if (str != 0) {
                            str.disconnect();
                        }
                        return b;
                    } finally {
                        C16114c.m23975c(inputStream);
                    }
                } catch (SSLHandshakeException unused) {
                    httpsURLConnection = str;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Exception e3) {
                            C16030ag.m24421a(this.f50314c, e3);
                        }
                    }
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                    }
                    return null;
                } catch (Throwable th4) {
                    th2 = th4;
                    C16030ag.m24421a(this.f50314c, th2);
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Exception e4) {
                            C16030ag.m24421a(this.f50314c, e4);
                        }
                    }
                    if (str != 0) {
                        str.disconnect();
                    }
                    return null;
                }
            } catch (SSLHandshakeException unused2) {
                outputStream = null;
                httpsURLConnection = str;
            } catch (Throwable th5) {
                th = th5;
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (Exception e5) {
                        C16030ag.m24421a(this.f50314c, e5);
                    }
                }
                if (str != 0) {
                    str.disconnect();
                }
                throw th;
            }
        } catch (SSLHandshakeException unused3) {
            httpsURLConnection = null;
            outputStream = null;
        } catch (Throwable th6) {
            th = th6;
            str = 0;
        }
    }
}
