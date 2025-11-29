package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.C6721b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.File;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* renamed from: com.umeng.commonsdk.stateless.c */
/* loaded from: classes.dex */
public class C6712c {

    /* renamed from: a */
    private String f27948a = "10.0.0.172";

    /* renamed from: b */
    private int f27949b = 80;

    /* renamed from: c */
    private Context f27950c;

    public C6712c(Context context) {
        this.f27950c = context;
    }

    /* renamed from: a */
    private void m3214a() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f27950c, "sl_domain_p", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            C6707a.f27931i = DataHelper.assembleStatelessURL(imprintProperty);
        }
    }

    /* renamed from: b */
    private void m3212b() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f27950c, "sl_domain_p", "");
        String imprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f27950c, "oversea_sl_domain_p", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            C6707a.f27930h = DataHelper.assembleStatelessURL(imprintProperty);
        }
        if (!TextUtils.isEmpty(imprintProperty2)) {
            C6707a.f27933k = DataHelper.assembleStatelessURL(imprintProperty2);
        }
        C6707a.f27931i = C6707a.f27933k;
        if (!TextUtils.isEmpty(C6721b.f27959b)) {
            if (!C6721b.f27959b.startsWith("460") && !C6721b.f27959b.startsWith("461")) {
                return;
            }
            C6707a.f27931i = C6707a.f27930h;
        }
    }

    /* renamed from: c */
    private boolean m3211c() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        Context context = this.f27950c;
        if (context == null || context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f27950c.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f27950c.getSystemService("connectivity");
            if (DeviceConfig.checkPermission(this.f27950c, "android.permission.ACCESS_NETWORK_STATE") && connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.getType() != 1 && (extraInfo = activeNetworkInfo.getExtraInfo()) != null) {
                if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap")) {
                    if (extraInfo.equals("uniwap")) {
                    }
                }
                return true;
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f27950c, th);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x013c, code lost:
        if (r13 == null) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [javax.net.ssl.HttpsURLConnection, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m3213a(byte[] bArr, String str, String str2, String str3) {
        HttpsURLConnection httpsURLConnection;
        URLConnection openConnection;
        boolean z = false;
        if (bArr == null || str == null) {
            ULog.m3125i("walle", "[stateless] sendMessage, envelopeByte == null || path == null ");
            return false;
        }
        if (SdkVersion.SDK_TYPE == 0) {
            m3214a();
        } else {
            C6707a.f27930h = C6707a.f27933k;
            m3212b();
        }
        String str4 = C6707a.f27931i;
        boolean isEmpty = TextUtils.isEmpty(str2);
        ?? r13 = str2;
        if (isEmpty) {
            r13 = str4;
        }
        OutputStream outputStream = null;
        try {
            try {
                if (m3211c()) {
                    openConnection = new URL(((String) r13) + File.separator + str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f27948a, this.f27949b)));
                } else {
                    openConnection = new URL(((String) r13) + File.separator + str).openConnection();
                }
                httpsURLConnection = (HttpsURLConnection) openConnection;
            } finally {
                if (0 != 0) {
                    try {
                        outputStream.close();
                    } catch (Exception unused) {
                    }
                }
                if (r13 != 0) {
                    try {
                        UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
                        r13.disconnect();
                    } catch (Throwable unused2) {
                    }
                }
            }
        } catch (SSLHandshakeException e) {
            e = e;
            httpsURLConnection = null;
        } catch (Throwable th) {
            th = th;
            httpsURLConnection = null;
        }
        try {
            httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, null, new SecureRandom());
            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            httpsURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
            httpsURLConnection.setRequestProperty("Msg-Type", "envelope/json");
            httpsURLConnection.setRequestProperty("Content-Type", C6475am.f26148aP + str3);
            httpsURLConnection.setRequestProperty("SM-IMP", SdkVersion.MINI_VERSION);
            httpsURLConnection.setConnectTimeout(30000);
            httpsURLConnection.setReadTimeout(30000);
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setUseCaches(false);
            outputStream = httpsURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.flush();
            httpsURLConnection.connect();
            if (httpsURLConnection.getResponseCode() == 200) {
                UMRTLog.m3358i(UMRTLog.RTLOG_TAG, "--->>> send stateless message success : " + C6707a.f27931i + "/" + str);
                z = true;
            }
            try {
                outputStream.close();
            } catch (Exception unused3) {
            }
        } catch (SSLHandshakeException e2) {
            e = e2;
            MLog.m3162e("SSLHandshakeException, Failed to send message.", e);
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception unused4) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            MLog.m3162e("Exception,Failed to send message.", th);
        }
        try {
            UMRTLog.m3359e(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
            httpsURLConnection.disconnect();
        } catch (Throwable unused5) {
            return z;
        }
    }
}
