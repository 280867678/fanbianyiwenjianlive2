package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C6916l;
import com.umeng.analytics.pro.C6922o;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C7020a;
import com.umeng.commonsdk.internal.C7021b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.C7063b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.utils.C7143b;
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
/* loaded from: classes2.dex */
public class C7095c {

    /* renamed from: e */
    private static boolean f28821e = false;

    /* renamed from: f */
    private static boolean f28822f = false;

    /* renamed from: g */
    private static boolean f28823g = false;

    /* renamed from: a */
    private String f28824a = "10.0.0.172";

    /* renamed from: b */
    private int f28825b = 80;

    /* renamed from: c */
    private Context f28826c;

    /* renamed from: d */
    private AbstractC7094b f28827d;

    public C7095c(Context context) {
        this.f28826c = context;
    }

    /* renamed from: a */
    private void m3144a() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f28826c, "domain_p", "");
        String imprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f28826c, "domain_s", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(imprintProperty);
        }
        if (!TextUtils.isEmpty(imprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(imprintProperty2);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
    }

    /* renamed from: b */
    private void m3139b() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f28826c, "domain_p", "");
        String imprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f28826c, "domain_s", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(imprintProperty);
        }
        if (!TextUtils.isEmpty(imprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(imprintProperty2);
        }
        String imprintProperty3 = UMEnvelopeBuild.imprintProperty(this.f28826c, "oversea_domain_p", "");
        String imprintProperty4 = UMEnvelopeBuild.imprintProperty(this.f28826c, "oversea_domain_s", "");
        if (!TextUtils.isEmpty(imprintProperty3)) {
            UMServerURL.OVERSEA_DEFAULT_URL = DataHelper.assembleURL(imprintProperty3);
        }
        if (!TextUtils.isEmpty(imprintProperty4)) {
            UMServerURL.OVERSEA_SECONDARY_URL = DataHelper.assembleURL(imprintProperty4);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.OVERSEA_DEFAULT_URL, UMServerURL.OVERSEA_SECONDARY_URL};
        if (!TextUtils.isEmpty(C7063b.f28717b)) {
            if (!C7063b.f28717b.startsWith("460") && !C7063b.f28717b.startsWith("461")) {
                return;
            }
            AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
        }
    }

    /* renamed from: c */
    private void m3138c() {
        if (!f28823g) {
            ImprintHandler.getImprintService(this.f28826c).registImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, new UMImprintChangeCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.1
                @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                public void onImprintValueChanged(String str, String str2) {
                    if (FieldManager.m3511b()) {
                        FieldManager.m3515a().m3513a(C7095c.this.f28826c, str2);
                        UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> apply imprint change and exit: key=" + str + "; value= " + str2);
                        UMWorkDispatch.sendEvent(C7095c.this.f28826c, C7020a.f28617w, C7021b.m3449a(C7095c.this.f28826c).m3450a(), null);
                    }
                }
            });
            f28823g = true;
        }
    }

    /* renamed from: d */
    private void m3137d() {
        if (!f28822f) {
            UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> 注册零号报文 imprint 应答处理回调。");
            ImprintHandler.getImprintService(this.f28826c).registPreProcessCallback(AnalyticsConstants.ZERO_RESPONSE_FLAG, new UMImprintPreProcessCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.2
                @Override // com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback
                public boolean onPreProcessImprintKey(String str, String str2) {
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> onImprintValueChanged: key=" + str + "; value= " + str2);
                    FieldManager.m3515a().m3514a(C7095c.this.f28826c);
                    UMWorkDispatch.sendEvent(C7095c.this.f28826c, C7020a.f28613s, C7021b.m3449a(C7095c.this.f28826c).m3450a(), null);
                    ImprintHandler.getImprintService(C7095c.this.f28826c).m3200a(AnalyticsConstants.ZERO_RESPONSE_FLAG);
                    return true;
                }
            });
            ImprintHandler.getImprintService(this.f28826c).registImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, new UMImprintChangeCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.3
                @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                public void onImprintValueChanged(String str, String str2) {
                    UMRTLog.m3488e(UMRTLog.RTLOG_TAG, "--->>> first onImprintValueChanged: key=" + str + "; value= " + str2);
                    FieldManager.m3515a().m3513a(C7095c.this.f28826c, str2);
                    UMWorkDispatch.sendEvent(C7095c.this.f28826c, C7020a.f28613s, C7021b.m3449a(C7095c.this.f28826c).m3450a(), null);
                    if (FieldManager.allow(C7143b.f28951E)) {
                        UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: foregound count timer enabled.");
                        if (!UMWorkDispatch.eventHasExist()) {
                            UMWorkDispatch.sendEventEx(C7095c.this.f28826c, C6922o.C6924a.f27508C, CoreProtocol.getInstance(C7095c.this.f28826c), null, 0L);
                        }
                    }
                    if (FieldManager.allow(C7143b.f28952F)) {
                        UMRTLog.m3487i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: FirstResumeTrigger enabled.");
                        C6916l.m3765a(C7095c.this.f28826c).m3758b(C7095c.this.f28826c);
                    }
                    ImprintHandler.getImprintService(C7095c.this.f28826c).unregistImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, this);
                }
            });
            f28822f = true;
        }
    }

    /* renamed from: e */
    private boolean m3136e() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        if (this.f28826c.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f28826c.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f28826c.getSystemService("connectivity");
            if (DeviceConfig.checkPermission(this.f28826c, "android.permission.ACCESS_NETWORK_STATE") && connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.getType() != 1 && (extraInfo = activeNetworkInfo.getExtraInfo()) != null) {
                if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap")) {
                    if (extraInfo.equals("uniwap")) {
                    }
                }
                return true;
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f28826c, th);
        }
        return false;
    }

    /* renamed from: a */
    public void m3143a(AbstractC7094b abstractC7094b) {
        this.f28827d = abstractC7094b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0181: IF  (r6 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:107:0x018d, block:B:106:0x0181 */
    /* renamed from: a */
    public byte[] m3141a(byte[] bArr, String str) {
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream;
        OutputStream outputStream2;
        URLConnection openConnection;
        try {
            try {
                AbstractC7094b abstractC7094b = this.f28827d;
                if (abstractC7094b != null) {
                    abstractC7094b.onRequestStart();
                }
                if (m3136e()) {
                    openConnection = new URL(str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f28824a, this.f28825b)));
                } else {
                    openConnection = new URL(str).openConnection();
                }
                httpsURLConnection = (HttpsURLConnection) openConnection;
                try {
                    boolean z = true;
                    if (!f28821e) {
                        httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                        sSLContext.init(null, null, new SecureRandom());
                        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                        f28821e = true;
                    }
                    httpsURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                    httpsURLConnection.setRequestProperty("X-Umeng-Sdk", C7091a.m3153a(this.f28826c).m3151b());
                    httpsURLConnection.setRequestProperty("Content-Type", C7091a.m3153a(this.f28826c).m3154a());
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
                        AbstractC7094b abstractC7094b2 = this.f28827d;
                        if (abstractC7094b2 != null) {
                            abstractC7094b2.onRequestEnd();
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
                                UMCrashManager.reportCrash(this.f28826c, e);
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
                            UMCrashManager.reportCrash(this.f28826c, e2);
                        }
                        try {
                            httpsURLConnection.getInputStream().close();
                        } catch (IOException unused2) {
                        }
                        httpsURLConnection.disconnect();
                        return readStreamToByteArray;
                    } catch (UnknownHostException unused3) {
                        UMLog.m3494aq("A_10200", 2, "\\|");
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception e3) {
                                UMCrashManager.reportCrash(this.f28826c, e3);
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
                        UMLog.m3494aq("A_10201", 2, "\\|");
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Exception e4) {
                                UMCrashManager.reportCrash(this.f28826c, e4);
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
                        UMCrashManager.reportCrash(this.f28826c, e5);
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
    public byte[] m3140a(byte[] bArr, boolean z, boolean z2, String str) {
        if (SdkVersion.SDK_TYPE == 0) {
            m3144a();
        } else {
            UMServerURL.DEFAULT_URL = UMServerURL.OVERSEA_DEFAULT_URL;
            UMServerURL.SECONDARY_URL = UMServerURL.OVERSEA_SECONDARY_URL;
            m3139b();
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
                m3137d();
            } else {
                m3138c();
            }
            bArr2 = m3141a(bArr, str2 + File.separator + str);
            if (bArr2 != null) {
                AbstractC7094b abstractC7094b = this.f28827d;
                if (abstractC7094b != null) {
                    abstractC7094b.onRequestSucceed(z);
                }
            } else {
                AbstractC7094b abstractC7094b2 = this.f28827d;
                if (abstractC7094b2 != null) {
                    abstractC7094b2.onRequestFailed();
                }
                i++;
            }
        }
        return bArr2;
    }
}
