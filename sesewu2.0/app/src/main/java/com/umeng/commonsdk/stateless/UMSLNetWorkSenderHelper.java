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
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* renamed from: com.umeng.commonsdk.stateless.e */
/* loaded from: classes.dex */
public class UMSLNetWorkSenderHelper {

    /* renamed from: a */
    private String f4562a = "10.0.0.172";

    /* renamed from: b */
    private int f4563b = 80;

    /* renamed from: c */
    private Context f4564c;

    public UMSLNetWorkSenderHelper(Context context) {
        this.f4564c = context;
    }

    /* renamed from: a */
    private void m10399a() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f4564c, "sl_domain_p", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            UMSLConfig.f4492g = DataHelper.assembleStatelessURL(imprintProperty);
        }
    }

    /* renamed from: b */
    private void m10397b() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f4564c, "sl_domain_p", "");
        String imprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f4564c, "oversea_sl_domain_p", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            UMSLConfig.f4491f = DataHelper.assembleStatelessURL(imprintProperty);
        }
        if (!TextUtils.isEmpty(imprintProperty2)) {
            UMSLConfig.f4493h = DataHelper.assembleStatelessURL(imprintProperty2);
        }
        UMSLConfig.f4492g = UMSLConfig.f4493h;
        if (TextUtils.isEmpty(EnvelopeManager.f4574b)) {
            return;
        }
        if (EnvelopeManager.f4574b.startsWith("460") || EnvelopeManager.f4574b.startsWith("461")) {
            UMSLConfig.f4492g = UMSLConfig.f4491f;
        }
    }

    /* renamed from: c */
    private boolean m10395c() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        Context context = this.f4564c;
        if (context == null || context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f4564c.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f4564c.getSystemService("connectivity");
            if (!(!DeviceConfig.checkPermission(this.f4564c, "android.permission.ACCESS_NETWORK_STATE") || connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 1 || (extraInfo = activeNetworkInfo.getExtraInfo()) == null)) {
                if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap")) {
                    if (extraInfo.equals("uniwap")) {
                    }
                }
                return true;
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f4564c, th);
        }
        return false;
    }

    /* renamed from: a */
    public boolean m10398a(byte[] bArr, String str) {
        SSLHandshakeException e;
        HttpsURLConnection httpsURLConnection;
        InputStream inputStream;
        Throwable th;
        boolean z = false;
        if (bArr == null || str == null) {
            ULog.m10325i("walle", "[stateless] sendMessage, envelopeByte == null || path == null ");
            return false;
        }
        if (SdkVersion.SDK_TYPE == 0) {
            m10399a();
        } else {
            UMSLConfig.f4491f = UMSLConfig.f4493h;
            m10397b();
        }
        OutputStream outputStream = null;
        try {
            try {
                try {
                    if (m10395c()) {
                        httpsURLConnection = (HttpsURLConnection) new URL(UMSLConfig.f4492g + "/" + str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f4562a, this.f4563b)));
                    } else {
                        httpsURLConnection = (HttpsURLConnection) new URL(UMSLConfig.f4492g + "/" + str).openConnection();
                    }
                } catch (Throwable th2) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Exception unused) {
                        }
                    }
                    if (httpsURLConnection != null) {
                        try {
                            httpsURLConnection.getInputStream().close();
                        } catch (IOException unused2) {
                        }
                        httpsURLConnection.disconnect();
                    }
                    throw th2;
                }
            } catch (SSLHandshakeException e2) {
                e = e2;
                httpsURLConnection = null;
            } catch (Throwable th3) {
                th = th3;
                httpsURLConnection = null;
            }
        } catch (IOException unused3) {
        }
        try {
            httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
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
            outputStream = httpsURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.flush();
            httpsURLConnection.connect();
            if (httpsURLConnection.getResponseCode() == 200) {
                UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "--->>> send stateless message success : " + UMSLConfig.f4492g + "/" + str);
                z = true;
            }
            try {
                outputStream.close();
            } catch (Exception unused4) {
            }
            inputStream = httpsURLConnection.getInputStream();
        } catch (SSLHandshakeException e3) {
            e = e3;
            MLog.m10362e("SSLHandshakeException, Failed to send message.", e);
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception unused5) {
                }
            }
            if (httpsURLConnection != null) {
                inputStream = httpsURLConnection.getInputStream();
                inputStream.close();
                httpsURLConnection.disconnect();
            }
            return z;
        } catch (Throwable th4) {
            th = th4;
            MLog.m10362e("Exception,Failed to send message.", th);
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception unused6) {
                }
            }
            if (httpsURLConnection != null) {
                inputStream = httpsURLConnection.getInputStream();
                inputStream.close();
                httpsURLConnection.disconnect();
            }
            return z;
        }
        inputStream.close();
        httpsURLConnection.disconnect();
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b5, code lost:
        if (r10 == null) goto L24;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m10396b(byte[] r9, java.lang.String r10) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto Lc5
            if (r10 != 0) goto L7
            goto Lc5
        L7:
            r1 = 0
            boolean r2 = r8.m10395c()     // Catch: java.lang.Throwable -> La9
            java.lang.String r3 = "/"
            if (r2 == 0) goto L40
            java.net.Proxy r2 = new java.net.Proxy     // Catch: java.lang.Throwable -> La9
            java.net.Proxy$Type r4 = java.net.Proxy.Type.HTTP     // Catch: java.lang.Throwable -> La9
            java.net.InetSocketAddress r5 = new java.net.InetSocketAddress     // Catch: java.lang.Throwable -> La9
            java.lang.String r6 = r8.f4562a     // Catch: java.lang.Throwable -> La9
            int r7 = r8.f4563b     // Catch: java.lang.Throwable -> La9
            r5.<init>(r6, r7)     // Catch: java.lang.Throwable -> La9
            r2.<init>(r4, r5)     // Catch: java.lang.Throwable -> La9
            java.net.URL r4 = new java.net.URL     // Catch: java.lang.Throwable -> La9
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La9
            r5.<init>()     // Catch: java.lang.Throwable -> La9
            java.lang.String r6 = com.umeng.commonsdk.stateless.UMSLConfig.f4492g     // Catch: java.lang.Throwable -> La9
            r5.append(r6)     // Catch: java.lang.Throwable -> La9
            r5.append(r3)     // Catch: java.lang.Throwable -> La9
            r5.append(r10)     // Catch: java.lang.Throwable -> La9
            java.lang.String r10 = r5.toString()     // Catch: java.lang.Throwable -> La9
            r4.<init>(r10)     // Catch: java.lang.Throwable -> La9
            java.net.URLConnection r10 = r4.openConnection(r2)     // Catch: java.lang.Throwable -> La9
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10     // Catch: java.lang.Throwable -> La9
            goto L5f
        L40:
            java.net.URL r2 = new java.net.URL     // Catch: java.lang.Throwable -> La9
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La9
            r4.<init>()     // Catch: java.lang.Throwable -> La9
            java.lang.String r5 = com.umeng.commonsdk.stateless.UMSLConfig.f4492g     // Catch: java.lang.Throwable -> La9
            r4.append(r5)     // Catch: java.lang.Throwable -> La9
            r4.append(r3)     // Catch: java.lang.Throwable -> La9
            r4.append(r10)     // Catch: java.lang.Throwable -> La9
            java.lang.String r10 = r4.toString()     // Catch: java.lang.Throwable -> La9
            r2.<init>(r10)     // Catch: java.lang.Throwable -> La9
            java.net.URLConnection r10 = r2.openConnection()     // Catch: java.lang.Throwable -> La9
            java.net.HttpURLConnection r10 = (java.net.HttpURLConnection) r10     // Catch: java.lang.Throwable -> La9
        L5f:
            java.lang.String r2 = "X-Umeng-UTC"
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> La7
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> La7
            r10.setRequestProperty(r2, r3)     // Catch: java.lang.Throwable -> La7
            java.lang.String r2 = "Msg-Type"
            java.lang.String r3 = "envelope/json"
            r10.setRequestProperty(r2, r3)     // Catch: java.lang.Throwable -> La7
            r2 = 30000(0x7530, float:4.2039E-41)
            r10.setConnectTimeout(r2)     // Catch: java.lang.Throwable -> La7
            r10.setReadTimeout(r2)     // Catch: java.lang.Throwable -> La7
            java.lang.String r2 = "POST"
            r10.setRequestMethod(r2)     // Catch: java.lang.Throwable -> La7
            r2 = 1
            r10.setDoOutput(r2)     // Catch: java.lang.Throwable -> La7
            r10.setDoInput(r2)     // Catch: java.lang.Throwable -> La7
            r10.setUseCaches(r0)     // Catch: java.lang.Throwable -> La7
            java.io.OutputStream r1 = r10.getOutputStream()     // Catch: java.lang.Throwable -> La7
            r1.write(r9)     // Catch: java.lang.Throwable -> La7
            r1.flush()     // Catch: java.lang.Throwable -> La7
            r10.connect()     // Catch: java.lang.Throwable -> La7
            int r9 = r10.getResponseCode()     // Catch: java.lang.Throwable -> La7
            r3 = 200(0xc8, float:2.8E-43)
            if (r9 != r3) goto La0
            r0 = r2
        La0:
            r1.close()     // Catch: java.lang.Exception -> La3
        La3:
            r10.disconnect()
            goto Lb8
        La7:
            r9 = move-exception
            goto Lab
        La9:
            r9 = move-exception
            r10 = r1
        Lab:
            android.content.Context r2 = r8.f4564c     // Catch: java.lang.Throwable -> Lb9
            com.umeng.commonsdk.internal.crash.UMCrashManager.reportCrash(r2, r9)     // Catch: java.lang.Throwable -> Lb9
            if (r1 == 0) goto Lb5
            r1.close()     // Catch: java.lang.Exception -> Lb5
        Lb5:
            if (r10 == 0) goto Lb8
            goto La3
        Lb8:
            return r0
        Lb9:
            r9 = move-exception
            if (r1 == 0) goto Lbf
            r1.close()     // Catch: java.lang.Exception -> Lbf
        Lbf:
            if (r10 == 0) goto Lc4
            r10.disconnect()
        Lc4:
            throw r9
        Lc5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.stateless.UMSLNetWorkSenderHelper.m10396b(byte[], java.lang.String):boolean");
    }
}
