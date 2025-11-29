package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.EnvelopeManager;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* renamed from: com.umeng.commonsdk.stateless.e */
/* loaded from: classes2.dex */
public class UMSLNetWorkSenderHelper {

    /* renamed from: a */
    public String f34716a = "10.0.0.172";

    /* renamed from: b */
    public int f34717b = 80;

    /* renamed from: c */
    public Context f34718c;

    public UMSLNetWorkSenderHelper(Context context) {
        this.f34718c = context;
    }

    /* renamed from: a */
    public final void m6727a() {
        String a = UMEnvelopeBuild.m7100a(this.f34718c, "sl_domain_p", "");
        if (!TextUtils.isEmpty(a)) {
            UMSLConfig.f34653f = DataHelper.m6698a(a);
        }
    }

    /* renamed from: b */
    public final void m6725b() {
        String a = UMEnvelopeBuild.m7100a(this.f34718c, "sl_domain_p", "");
        String a2 = UMEnvelopeBuild.m7100a(this.f34718c, "oversea_sl_domain_p", "");
        if (!TextUtils.isEmpty(a)) {
            UMSLConfig.f34652e = DataHelper.m6698a(a);
        }
        if (!TextUtils.isEmpty(a2)) {
            UMSLConfig.f34654g = DataHelper.m6698a(a2);
        }
        UMSLConfig.f34653f = UMSLConfig.f34654g;
        if (TextUtils.isEmpty(EnvelopeManager.f34737c)) {
            return;
        }
        if (EnvelopeManager.f34737c.startsWith("460") || EnvelopeManager.f34737c.startsWith("461")) {
            UMSLConfig.f34653f = UMSLConfig.f34652e;
        }
    }

    /* renamed from: c */
    public final boolean m6724c() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        Context context = this.f34718c;
        if (context == null || context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f34718c.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f34718c.getSystemService("connectivity");
            if (!(!DeviceConfig.m6683a(this.f34718c, "android.permission.ACCESS_NETWORK_STATE") || connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 1 || (extraInfo = activeNetworkInfo.getExtraInfo()) == null)) {
                if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap")) {
                    if (extraInfo.equals("uniwap")) {
                    }
                }
                return true;
            }
        } catch (Throwable th) {
            UMCrashManager.m7016a(this.f34718c, th);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.OutputStream, javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* renamed from: a */
    public boolean m6726a(byte[] bArr, String str) {
        SSLHandshakeException e;
        HttpsURLConnection httpsURLConnection;
        InputStream inputStream;
        Throwable th;
        boolean z = false;
        if (bArr == null || str == null) {
            ULog.m6601b("walle", "[stateless] sendMessage, envelopeByte == null || path == null ");
            return false;
        }
        if (SdkVersion.f34727a == 0) {
            m6727a();
        } else {
            UMSLConfig.f34652e = UMSLConfig.f34654g;
            m6725b();
        }
        ?? r2 = 0;
        r2 = 0;
        r2 = 0;
        r2 = 0;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            try {
                if (m6724c()) {
                    httpsURLConnection = (HttpsURLConnection) new URL(UMSLConfig.f34653f + "/" + str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f34716a, this.f34717b)));
                } else {
                    httpsURLConnection = (HttpsURLConnection) new URL(UMSLConfig.f34653f + "/" + str).openConnection();
                }
            } catch (IOException unused) {
            }
            try {
                httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactory.TLS);
                sSLContext.init(null, null, new SecureRandom());
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                httpsURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                httpsURLConnection.setRequestProperty("Msg-Type", "envelope/json");
                httpsURLConnection.setConnectTimeout(30000);
                httpsURLConnection.setReadTimeout(30000);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setUseCaches(false);
                r2 = httpsURLConnection.getOutputStream();
                r2.write(bArr);
                r2.flush();
                httpsURLConnection.connect();
                if (httpsURLConnection.getResponseCode() == 200) {
                    UMRTLog.m7104c("MobclickRT", "--->>> send stateless message success : " + UMSLConfig.f34653f + "/" + str);
                    z = true;
                }
                if (r2 != 0) {
                    try {
                        r2.close();
                    } catch (Exception unused2) {
                    }
                }
            } catch (SSLHandshakeException e2) {
                e = e2;
                MLog.m6630a("SSLHandshakeException, Failed to send message.", e);
                if (r2 != 0) {
                    try {
                        r2.close();
                    } catch (Exception unused3) {
                    }
                }
                if (httpsURLConnection != null) {
                    inputStream = httpsURLConnection.getInputStream();
                    inputStream.close();
                    httpsURLConnection.disconnect();
                }
                return z;
            } catch (Throwable th3) {
                th = th3;
                MLog.m6630a("Exception,Failed to send message.", th);
                if (r2 != 0) {
                    try {
                        r2.close();
                    } catch (Exception unused4) {
                    }
                }
                if (httpsURLConnection != null) {
                    inputStream = httpsURLConnection.getInputStream();
                    inputStream.close();
                    httpsURLConnection.disconnect();
                }
                return z;
            }
        } catch (SSLHandshakeException e3) {
            e = e3;
            httpsURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            httpsURLConnection = null;
        }
        if (httpsURLConnection != null) {
            inputStream = httpsURLConnection.getInputStream();
            inputStream.close();
            httpsURLConnection.disconnect();
        }
        return z;
    }
}
