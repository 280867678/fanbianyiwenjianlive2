package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.EnvelopeManager;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* renamed from: com.umeng.commonsdk.statistics.internal.c */
/* loaded from: classes2.dex */
public class NetworkHelper {

    /* renamed from: a */
    public static boolean f34868a;

    /* renamed from: b */
    public String f34869b = "10.0.0.172";

    /* renamed from: c */
    public int f34870c = 80;

    /* renamed from: d */
    public Context f34871d;

    /* renamed from: e */
    public IRequestStat f34872e;

    public NetworkHelper(Context context) {
        this.f34871d = context;
    }

    /* renamed from: a */
    public void m6495a(IRequestStat bVar) {
        this.f34872e = bVar;
    }

    /* renamed from: b */
    public final void m6492b() {
        String a = UMEnvelopeBuild.m7100a(this.f34871d, "domain_p", "");
        String a2 = UMEnvelopeBuild.m7100a(this.f34871d, "domain_s", "");
        if (!TextUtils.isEmpty(a)) {
            UMServerURL.f34728a = DataHelper.m6694b(a);
        }
        if (!TextUtils.isEmpty(a2)) {
            UMServerURL.f34729b = DataHelper.m6694b(a2);
        }
        String a3 = UMEnvelopeBuild.m7100a(this.f34871d, "oversea_domain_p", "");
        String a4 = UMEnvelopeBuild.m7100a(this.f34871d, "oversea_domain_s", "");
        if (!TextUtils.isEmpty(a3)) {
            UMServerURL.f34730c = DataHelper.m6694b(a3);
        }
        if (!TextUtils.isEmpty(a4)) {
            UMServerURL.f34731d = DataHelper.m6694b(a4);
        }
        AnalyticsConstants.f34724c = new String[]{UMServerURL.f34730c, UMServerURL.f34731d};
        if (TextUtils.isEmpty(EnvelopeManager.f34737c)) {
            return;
        }
        if (EnvelopeManager.f34737c.startsWith("460") || EnvelopeManager.f34737c.startsWith("461")) {
            AnalyticsConstants.f34724c = new String[]{UMServerURL.f34728a, UMServerURL.f34729b};
        }
    }

    /* renamed from: c */
    public final boolean m6491c() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        if (this.f34871d.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f34871d.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f34871d.getSystemService("connectivity");
            if (!(!DeviceConfig.m6683a(this.f34871d, "android.permission.ACCESS_NETWORK_STATE") || connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 1 || (extraInfo = activeNetworkInfo.getExtraInfo()) == null)) {
                if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap")) {
                    if (extraInfo.equals("uniwap")) {
                    }
                }
                return true;
            }
        } catch (Throwable th) {
            UMCrashManager.m7016a(this.f34871d, th);
        }
        return false;
    }

    /* renamed from: a */
    public final void m6496a() {
        String a = UMEnvelopeBuild.m7100a(this.f34871d, "domain_p", "");
        String a2 = UMEnvelopeBuild.m7100a(this.f34871d, "domain_s", "");
        if (!TextUtils.isEmpty(a)) {
            UMServerURL.f34728a = DataHelper.m6694b(a);
        }
        if (!TextUtils.isEmpty(a2)) {
            UMServerURL.f34729b = DataHelper.m6694b(a2);
        }
        AnalyticsConstants.f34724c = new String[]{UMServerURL.f34728a, UMServerURL.f34729b};
    }

    /* renamed from: a */
    public byte[] m6493a(byte[] bArr, boolean z) {
        if (SdkVersion.f34727a == 0) {
            m6496a();
        } else {
            UMServerURL.f34728a = UMServerURL.f34730c;
            UMServerURL.f34729b = UMServerURL.f34731d;
            m6492b();
        }
        int i = 0;
        byte[] bArr2 = null;
        while (true) {
            String[] strArr = AnalyticsConstants.f34724c;
            if (i >= strArr.length) {
                break;
            }
            bArr2 = m6494a(bArr, strArr[i]);
            if (bArr2 != null) {
                IRequestStat bVar = this.f34872e;
                if (bVar != null) {
                    bVar.mo6499a(z);
                }
            } else {
                IRequestStat bVar2 = this.f34872e;
                if (bVar2 != null) {
                    bVar2.mo6497c();
                }
                i++;
            }
        }
        return bArr2;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x01da: MOVE  (r4 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:87:0x01da */
    /* renamed from: a */
    public byte[] m6494a(byte[] bArr, String str) {
        Throwable th;
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream;
        OutputStream outputStream2 = null;
        try {
            try {
                if (this.f34872e != null) {
                    this.f34872e.mo6498b();
                }
                if (m6491c()) {
                    httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f34869b, this.f34870c)));
                } else {
                    httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (UnknownHostException unused) {
            httpsURLConnection = null;
            outputStream = null;
        } catch (SSLHandshakeException unused2) {
            httpsURLConnection = null;
            outputStream = null;
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
        try {
            if (!f34868a) {
                httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactory.TLS);
                sSLContext.init(null, null, new SecureRandom());
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                f34868a = true;
            }
            httpsURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
            httpsURLConnection.setRequestProperty("X-Umeng-Sdk", HeaderHelper.m6508a(this.f34871d).m6506b());
            httpsURLConnection.setRequestProperty("Content-Type", HeaderHelper.m6508a(this.f34871d).m6509a());
            httpsURLConnection.setRequestProperty("Msg-Type", "envelope/json");
            httpsURLConnection.setRequestProperty("X-Umeng-Pro-Ver", "1.0.0");
            httpsURLConnection.setConnectTimeout(30000);
            httpsURLConnection.setReadTimeout(30000);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setDoInput(true);
            boolean z = false;
            httpsURLConnection.setUseCaches(false);
            outputStream = httpsURLConnection.getOutputStream();
            try {
                outputStream.write(bArr);
                outputStream.flush();
                httpsURLConnection.connect();
                if (this.f34872e != null) {
                    this.f34872e.mo6500a();
                }
                int responseCode = httpsURLConnection.getResponseCode();
                String headerField = httpsURLConnection.getHeaderField("Content-Type");
                if (!TextUtils.isEmpty(headerField) && headerField.equalsIgnoreCase("application/thrift")) {
                    z = true;
                }
                if (AnalyticsConstants.f34725d) {
                    MLog.m6622c("status code : " + responseCode + "; isThrifit:" + z);
                }
                if (responseCode != 200 || !z) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Exception e) {
                            UMCrashManager.m7016a(this.f34871d, e);
                        }
                    }
                    if (httpsURLConnection != null) {
                        try {
                            httpsURLConnection.getInputStream().close();
                        } catch (IOException unused3) {
                        }
                        httpsURLConnection.disconnect();
                    }
                    return null;
                }
                MLog.m6622c("Send message to server. status code is: " + responseCode);
                UMRTLog.m7104c("MobclickRT", "Send message to server. status code is: " + responseCode + "; url = " + str);
                InputStream inputStream = httpsURLConnection.getInputStream();
                try {
                    byte[] a = HelperUtils.m6641a(inputStream);
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Exception e2) {
                            UMCrashManager.m7016a(this.f34871d, e2);
                        }
                    }
                    if (httpsURLConnection != null) {
                        try {
                            httpsURLConnection.getInputStream().close();
                        } catch (IOException unused4) {
                        }
                        httpsURLConnection.disconnect();
                    }
                    return a;
                } finally {
                    HelperUtils.m6635c(inputStream);
                }
            } catch (UnknownHostException unused5) {
                UMLog.m7117a("A_10200", 2, "\\|");
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Exception e3) {
                        UMCrashManager.m7016a(this.f34871d, e3);
                    }
                }
                if (httpsURLConnection != null) {
                    try {
                        httpsURLConnection.getInputStream().close();
                    } catch (IOException unused6) {
                    }
                    httpsURLConnection.disconnect();
                }
                return null;
            } catch (SSLHandshakeException unused7) {
                UMLog.m7117a("A_10201", 2, "\\|");
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Exception e4) {
                        UMCrashManager.m7016a(this.f34871d, e4);
                    }
                }
                if (httpsURLConnection != null) {
                    try {
                        httpsURLConnection.getInputStream().close();
                    } catch (IOException unused8) {
                    }
                    httpsURLConnection.disconnect();
                }
                return null;
            } catch (Throwable unused9) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Exception e5) {
                        UMCrashManager.m7016a(this.f34871d, e5);
                    }
                }
                if (httpsURLConnection != null) {
                    try {
                        httpsURLConnection.getInputStream().close();
                    } catch (IOException unused10) {
                    }
                    httpsURLConnection.disconnect();
                }
                return null;
            }
        } catch (UnknownHostException unused11) {
            outputStream = null;
        } catch (SSLHandshakeException unused12) {
            outputStream = null;
        } catch (Throwable unused13) {
            outputStream = null;
        }
    }
}
