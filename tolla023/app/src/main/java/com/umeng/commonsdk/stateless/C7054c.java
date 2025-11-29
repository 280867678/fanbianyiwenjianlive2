package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.C7063b;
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
/* loaded from: classes2.dex */
public class C7054c {

    /* renamed from: a */
    private String f28706a = "10.0.0.172";

    /* renamed from: b */
    private int f28707b = 80;

    /* renamed from: c */
    private Context f28708c;

    public C7054c(Context context) {
        this.f28708c = context;
    }

    /* renamed from: a */
    private void m3343a() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f28708c, "sl_domain_p", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            C7049a.f28689i = DataHelper.assembleStatelessURL(imprintProperty);
        }
    }

    /* renamed from: b */
    private void m3341b() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f28708c, "sl_domain_p", "");
        String imprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f28708c, "oversea_sl_domain_p", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            C7049a.f28688h = DataHelper.assembleStatelessURL(imprintProperty);
        }
        if (!TextUtils.isEmpty(imprintProperty2)) {
            C7049a.f28691k = DataHelper.assembleStatelessURL(imprintProperty2);
        }
        C7049a.f28689i = C7049a.f28691k;
        if (!TextUtils.isEmpty(C7063b.f28717b)) {
            if (!C7063b.f28717b.startsWith("460") && !C7063b.f28717b.startsWith("461")) {
                return;
            }
            C7049a.f28689i = C7049a.f28688h;
        }
    }

    /* renamed from: c */
    private boolean m3340c() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        Context context = this.f28708c;
        if (context == null || context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f28708c.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f28708c.getSystemService("connectivity");
            if (DeviceConfig.checkPermission(this.f28708c, "android.permission.ACCESS_NETWORK_STATE") && connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.getType() != 1 && (extraInfo = activeNetworkInfo.getExtraInfo()) != null) {
                if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap")) {
                    if (extraInfo.equals("uniwap")) {
                    }
                }
                return true;
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f28708c, th);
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
    public boolean m3342a(byte[] bArr, String str, String str2, String str3) {
        HttpsURLConnection httpsURLConnection;
        URLConnection openConnection;
        boolean z = false;
        if (bArr == null || str == null) {
            ULog.m3254i("walle", "[stateless] sendMessage, envelopeByte == null || path == null ");
            return false;
        }
        if (SdkVersion.SDK_TYPE == 0) {
            m3343a();
        } else {
            C7049a.f28688h = C7049a.f28691k;
            m3341b();
        }
        String str4 = C7049a.f28689i;
        boolean isEmpty = TextUtils.isEmpty(str2);
        ?? r13 = str2;
        if (isEmpty) {
            r13 = str4;
        }
        OutputStream outputStream = null;
        try {
            try {
                if (m3340c()) {
                    openConnection = new URL(((String) r13) + File.separator + str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f28706a, this.f28707b)));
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
                        UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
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
            httpsURLConnection.setRequestProperty("Content-Type", C6817am.f26906aP + str3);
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
                UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> send stateless message success : " + C7049a.f28689i + "/" + str);
                z = true;
            }
            try {
                outputStream.close();
            } catch (Exception unused3) {
            }
        } catch (SSLHandshakeException e2) {
            e = e2;
            MLog.m3291e("SSLHandshakeException, Failed to send message.", e);
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception unused4) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            MLog.m3291e("Exception,Failed to send message.", th);
        }
        try {
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
            httpsURLConnection.disconnect();
        } catch (Throwable unused5) {
            return z;
        }
    }
}
