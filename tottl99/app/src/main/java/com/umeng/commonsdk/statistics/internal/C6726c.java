package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6547l;
import com.umeng.analytics.pro.C6553o;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C6651a;
import com.umeng.commonsdk.internal.C6652b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.C6694b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.utils.C6774b;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* renamed from: com.umeng.commonsdk.statistics.internal.c */
/* loaded from: classes.dex */
public class C6726c {

    /* renamed from: e */
    private static boolean f25214e = false;

    /* renamed from: f */
    private static boolean f25215f = false;

    /* renamed from: g */
    private static boolean f25216g = false;

    /* renamed from: a */
    private String f25217a = "10.0.0.172";

    /* renamed from: b */
    private int f25218b = 80;

    /* renamed from: c */
    private Context f25219c;

    /* renamed from: d */
    private AbstractC6725b f25220d;

    public C6726c(Context context) {
        this.f25219c = context;
    }

    /* renamed from: a */
    private void m29260a() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f25219c, "domain_p", "");
        String imprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f25219c, "domain_s", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(imprintProperty);
        }
        if (!TextUtils.isEmpty(imprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(imprintProperty2);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
    }

    /* renamed from: b */
    private void m29261b() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f25219c, "domain_p", "");
        String imprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f25219c, "domain_s", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(imprintProperty);
        }
        if (!TextUtils.isEmpty(imprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(imprintProperty2);
        }
        String imprintProperty3 = UMEnvelopeBuild.imprintProperty(this.f25219c, "oversea_domain_p", "");
        String imprintProperty4 = UMEnvelopeBuild.imprintProperty(this.f25219c, "oversea_domain_s", "");
        if (!TextUtils.isEmpty(imprintProperty3)) {
            UMServerURL.OVERSEA_DEFAULT_URL = DataHelper.assembleURL(imprintProperty3);
        }
        if (!TextUtils.isEmpty(imprintProperty4)) {
            UMServerURL.OVERSEA_SECONDARY_URL = DataHelper.assembleURL(imprintProperty4);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.OVERSEA_DEFAULT_URL, UMServerURL.OVERSEA_SECONDARY_URL};
        if (!TextUtils.isEmpty(C6694b.f25110b)) {
            if (!C6694b.f25110b.startsWith("460") && !C6694b.f25110b.startsWith("461")) {
                return;
            }
            AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
        }
    }

    /* renamed from: c */
    private void m29262c() {
        if (!f25216g) {
            ImprintHandler.getImprintService(this.f25219c).registImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, new UMImprintChangeCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.1
                @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                public void onImprintValueChanged(String str, String str2) {
                    if (FieldManager.m28880b()) {
                        FieldManager.m28879a().mo23938a(C6726c.this.f25219c, str2);
                        UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> apply imprint change and exit: key=" + str + "; value= " + str2);
                        UMWorkDispatch.sendEvent(C6726c.this.f25219c, C6651a.f25010w, C6652b.m28945a(C6726c.this.f25219c).mo23951a(), null);
                    }
                }
            });
            f25216g = true;
        }
    }

    /* renamed from: d */
    private void m29263d() {
        if (!f25215f) {
            UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> 注册零号报文 imprint 应答处理回调。");
            ImprintHandler.getImprintService(this.f25219c).registPreProcessCallback(AnalyticsConstants.ZERO_RESPONSE_FLAG, new UMImprintPreProcessCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.2
                @Override // com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback
                public boolean onPreProcessImprintKey(String str, String str2) {
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> onImprintValueChanged: key=" + str + "; value= " + str2);
                    FieldManager.m28879a().mo23937a(C6726c.this.f25219c);
                    UMWorkDispatch.sendEvent(C6726c.this.f25219c, C6651a.f25006s, C6652b.m28945a(C6726c.this.f25219c).mo23951a(), null);
                    ImprintHandler.getImprintService(C6726c.this.f25219c).mo24036a(AnalyticsConstants.ZERO_RESPONSE_FLAG);
                    return true;
                }
            });
            ImprintHandler.getImprintService(this.f25219c).registImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, new UMImprintChangeCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.3
                @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                public void onImprintValueChanged(String str, String str2) {
                    UMRTLog.m28908e(UMRTLog.RTLOG_TAG, "--->>> first onImprintValueChanged: key=" + str + "; value= " + str2);
                    FieldManager.m28879a().mo23938a(C6726c.this.f25219c, str2);
                    UMWorkDispatch.sendEvent(C6726c.this.f25219c, C6651a.f25006s, C6652b.m28945a(C6726c.this.f25219c).mo23951a(), null);
                    if (FieldManager.allow(C6774b.f25344E)) {
                        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: foregound count timer enabled.");
                        if (!UMWorkDispatch.eventHasExist()) {
                            UMWorkDispatch.sendEventEx(C6726c.this.f25219c, C6553o.C6555a.f24589C, CoreProtocol.getInstance(C6726c.this.f25219c), null, 0L);
                        }
                    }
                    if (FieldManager.allow(C6774b.f25345F)) {
                        UMRTLog.m28909i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: FirstResumeTrigger enabled.");
                        C6547l.m28620a(C6726c.this.f25219c).mo23787b(C6726c.this.f25219c);
                    }
                    ImprintHandler.getImprintService(C6726c.this.f25219c).unregistImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, this);
                }
            });
            f25215f = true;
        }
    }

    /* renamed from: e */
    private boolean m29264e() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        if (this.f25219c.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f25219c.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f25219c.getSystemService("connectivity");
            if (DeviceConfig.checkPermission(this.f25219c, "android.permission.ACCESS_NETWORK_STATE") && connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.getType() != 1 && (extraInfo = activeNetworkInfo.getExtraInfo()) != null) {
                if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap")) {
                    if (extraInfo.equals("uniwap")) {
                    }
                }
                return true;
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f25219c, th);
        }
        return false;
    }

    /* renamed from: a */
    public void mo24090a(AbstractC6725b abstractC6725b) {
        this.f25220d = abstractC6725b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0181: IF  (r6 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:107:0x018d, block:B:106:0x0181 */
    /* renamed from: a */
    public byte[] mo24091a(byte[] bArr, String str) {
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream;
        OutputStream outputStream2;
        URLConnection openConnection;
        try {
            try {
                AbstractC6725b abstractC6725b = this.f25220d;
                if (abstractC6725b != null) {
                    abstractC6725b.onRequestStart();
                }
                if (m29264e()) {
                    openConnection = new URL(str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f25217a, this.f25218b)));
                } else {
                    openConnection = new URL(str).openConnection();
                }
                httpsURLConnection = (HttpsURLConnection) openConnection;
                try {
                    boolean z = true;
                    if (!f25214e) {
                        httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                        sSLContext.init(null, null, new SecureRandom());
                        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                        f25214e = true;
                    }
                    httpsURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                    httpsURLConnection.setRequestProperty("X-Umeng-Sdk", C6722a.m29249a(this.f25219c).mo24086b());
                    httpsURLConnection.setRequestProperty("Content-Type", C6722a.m29249a(this.f25219c).mo24084a());
                    httpsURLConnection.setRequestProperty("Msg-Type", "envelope/json");
                    httpsURLConnection.setRequestProperty("X-Umeng-Pro-Ver", "1.0.0");
                    httpsURLConnection.setRequestProperty("SM-IMP", SdkVersion.MINI_VERSION);
                    httpsURLConnection.setConnectTimeout(30000);
                    httpsURLConnection.setReadTimeout(30000);
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setUseCaches(false);
                    outputStream = httpsURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArr);
                        outputStream.flush();
                        httpsURLConnection.connect();
                        AbstractC6725b abstractC6725b2 = this.f25220d;
                        if (abstractC6725b2 != null) {
                            abstractC6725b2.onRequestEnd();
                        }
                        int responseCode = httpsURLConnection.getResponseCode();
                        String headerField = httpsURLConnection.getHeaderField("Content-Type");
                        if (TextUtils.isEmpty(headerField) || !headerField.equalsIgnoreCase("application/thrift")) {
                            z = false;
                        }
                        boolean z2 = AnalyticsConstants.UM_DEBUG;
                        if (responseCode != 200 || !z) {
                            try {
                                outputStream.close();
                            } catch (Exception e) {
                                UMCrashManager.reportCrash(this.f25219c, e);
                            }
                            try {
                                httpsURLConnection.getInputStream().close();
                            } catch (IOException unused) {
                            }
                            httpsURLConnection.disconnect();
                            return null;
                        }
                        InputStream inputStream = httpsURLConnection.getInputStream();
                        byte[] readStreamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                        HelperUtils.safeClose(inputStream);
                        try {
                            outputStream.close();
                        } catch (Exception e2) {
                            UMCrashManager.reportCrash(this.f25219c, e2);
                        }
                        try {
                            httpsURLConnection.getInputStream().close();
                        } catch (IOException unused2) {
                        }
                        httpsURLConnection.disconnect();
                        return readStreamToByteArray;
                    } catch (UnknownHostException unused3) {
                        UMLog.m28902aq("A_10200", 2, "\\|");
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception e3) {
                                UMCrashManager.reportCrash(this.f25219c, e3);
                            }
                        }
                        if (httpsURLConnection != null) {
                            try {
                                httpsURLConnection.getInputStream().close();
                            } catch (IOException unused4) {
                            }
                            httpsURLConnection.disconnect();
                        }
                        return null;
                    } catch (SSLHandshakeException unused5) {
                        UMLog.m28902aq("A_10201", 2, "\\|");
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception e4) {
                                UMCrashManager.reportCrash(this.f25219c, e4);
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
                    } catch (Throwable unused7) {
                        return null;
                    }
                } catch (UnknownHostException unused8) {
                    outputStream = null;
                } catch (SSLHandshakeException unused9) {
                    outputStream = null;
                } catch (Throwable unused10) {
                    outputStream = null;
                }
            } finally {
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (Exception e5) {
                        UMCrashManager.reportCrash(this.f25219c, e5);
                    }
                }
                if (str != 0) {
                    try {
                        str.getInputStream().close();
                    } catch (IOException unused11) {
                    }
                    str.disconnect();
                }
            }
        } catch (UnknownHostException unused12) {
            httpsURLConnection = null;
            outputStream = null;
        } catch (SSLHandshakeException unused13) {
            httpsURLConnection = null;
            outputStream = null;
        } catch (Throwable unused14) {
            httpsURLConnection = null;
            outputStream = null;
        }
    }

    /* renamed from: a */
    public byte[] mo24092a(byte[] bArr, boolean z, boolean z2, String str) {
        if (SdkVersion.SDK_TYPE == 0) {
            m29260a();
        } else {
            UMServerURL.DEFAULT_URL = UMServerURL.OVERSEA_DEFAULT_URL;
            UMServerURL.SECONDARY_URL = UMServerURL.OVERSEA_SECONDARY_URL;
            m29261b();
        }
        int i = 0;
        byte[] bArr2 = null;
        while (true) {
            String[] strArr = AnalyticsConstants.APPLOG_URL_LIST;
            if (i >= strArr.length) {
                break;
            }
            String str2 = strArr[i];
            if (z2) {
                m29263d();
            } else {
                m29262c();
            }
            bArr2 = mo24091a(bArr, str2 + File.separator + str);
            if (bArr2 != null) {
                AbstractC6725b abstractC6725b = this.f25220d;
                if (abstractC6725b != null) {
                    abstractC6725b.onRequestSucceed(z);
                }
            } else {
                AbstractC6725b abstractC6725b2 = this.f25220d;
                if (abstractC6725b2 != null) {
                    abstractC6725b2.onRequestFailed();
                }
                i++;
            }
        }
        return bArr2;
    }
}
