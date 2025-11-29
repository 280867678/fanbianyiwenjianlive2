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
import java.net.HttpURLConnection;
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
/* loaded from: classes.dex */
public class NetworkHelper {

    /* renamed from: e */
    private static boolean f4699e = false;

    /* renamed from: a */
    private String f4700a = "10.0.0.172";

    /* renamed from: b */
    private int f4701b = 80;

    /* renamed from: c */
    private Context f4702c;

    /* renamed from: d */
    private IRequestStat f4703d;

    public NetworkHelper(Context context) {
        this.f4702c = context;
    }

    /* renamed from: b */
    private void m10204b() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f4702c, "domain_p", "");
        String imprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f4702c, "domain_s", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(imprintProperty);
        }
        if (!TextUtils.isEmpty(imprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(imprintProperty2);
        }
        String imprintProperty3 = UMEnvelopeBuild.imprintProperty(this.f4702c, "oversea_domain_p", "");
        String imprintProperty4 = UMEnvelopeBuild.imprintProperty(this.f4702c, "oversea_domain_s", "");
        if (!TextUtils.isEmpty(imprintProperty3)) {
            UMServerURL.OVERSEA_DEFAULT_URL = DataHelper.assembleURL(imprintProperty3);
        }
        if (!TextUtils.isEmpty(imprintProperty4)) {
            UMServerURL.OVERSEA_SECONDARY_URL = DataHelper.assembleURL(imprintProperty4);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.OVERSEA_DEFAULT_URL, UMServerURL.OVERSEA_SECONDARY_URL};
        if (TextUtils.isEmpty(EnvelopeManager.f4574b)) {
            return;
        }
        if (EnvelopeManager.f4574b.startsWith("460") || EnvelopeManager.f4574b.startsWith("461")) {
            AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
        }
    }

    /* renamed from: c */
    private boolean m10202c() {
        NetworkInfo activeNetworkInfo;
        String extraInfo;
        if (this.f4702c.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f4702c.getPackageName()) != 0) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f4702c.getSystemService("connectivity");
            if (!(!DeviceConfig.checkPermission(this.f4702c, "android.permission.ACCESS_NETWORK_STATE") || connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() == 1 || (extraInfo = activeNetworkInfo.getExtraInfo()) == null)) {
                if (!extraInfo.equals("cmwap") && !extraInfo.equals("3gwap")) {
                    if (extraInfo.equals("uniwap")) {
                    }
                }
                return true;
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f4702c, th);
        }
        return false;
    }

    /* renamed from: a */
    public void m10207a(IRequestStat bVar) {
        this.f4703d = bVar;
    }

    /* renamed from: a */
    private void m10208a() {
        String imprintProperty = UMEnvelopeBuild.imprintProperty(this.f4702c, "domain_p", "");
        String imprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f4702c, "domain_s", "");
        if (!TextUtils.isEmpty(imprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(imprintProperty);
        }
        if (!TextUtils.isEmpty(imprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(imprintProperty2);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
    }

    /* renamed from: a */
    public byte[] m10205a(byte[] bArr, boolean z) {
        if (SdkVersion.SDK_TYPE == 0) {
            m10208a();
        } else {
            UMServerURL.DEFAULT_URL = UMServerURL.OVERSEA_DEFAULT_URL;
            UMServerURL.SECONDARY_URL = UMServerURL.OVERSEA_SECONDARY_URL;
            m10204b();
        }
        int i = 0;
        byte[] bArr2 = null;
        while (true) {
            String[] strArr = AnalyticsConstants.APPLOG_URL_LIST;
            if (i >= strArr.length) {
                break;
            }
            bArr2 = m10203b(bArr, strArr[i]);
            if (bArr2 != null) {
                IRequestStat bVar = this.f4703d;
                if (bVar != null) {
                    bVar.onRequestSucceed(z);
                }
            } else {
                IRequestStat bVar2 = this.f4703d;
                if (bVar2 != null) {
                    bVar2.onRequestFailed();
                }
                i++;
            }
        }
        return bArr2;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x01d3: IF  (r5 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:84:0x01df, block:B:81:0x01d3 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x01c7: IF  (r8 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:81:0x01d3, block:B:77:0x01c7 */
    /* renamed from: b */
    public byte[] m10203b(byte[] bArr, String str) {
        OutputStream outputStream;
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream2;
        HttpsURLConnection httpsURLConnection2;
        try {
            try {
                IRequestStat bVar = this.f4703d;
                if (bVar != null) {
                    bVar.onRequestStart();
                }
                if (m10202c()) {
                    httpsURLConnection2 = (HttpsURLConnection) new URL(str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f4700a, this.f4701b)));
                } else {
                    httpsURLConnection2 = (HttpsURLConnection) new URL(str).openConnection();
                }
                try {
                    boolean z = true;
                    if (!f4699e) {
                        httpsURLConnection2.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                        sSLContext.init(null, null, new SecureRandom());
                        httpsURLConnection2.setSSLSocketFactory(sSLContext.getSocketFactory());
                        f4699e = true;
                    }
                    httpsURLConnection2.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                    httpsURLConnection2.setRequestProperty("X-Umeng-Sdk", HeaderHelper.m10216a(this.f4702c).m10214b());
                    httpsURLConnection2.setRequestProperty("Content-Type", HeaderHelper.m10216a(this.f4702c).m10217a());
                    httpsURLConnection2.setRequestProperty("Msg-Type", "envelope/json");
                    httpsURLConnection2.setRequestProperty("X-Umeng-Pro-Ver", "1.0.0");
                    httpsURLConnection2.setConnectTimeout(30000);
                    httpsURLConnection2.setReadTimeout(30000);
                    httpsURLConnection2.setRequestMethod("POST");
                    httpsURLConnection2.setDoOutput(true);
                    httpsURLConnection2.setDoInput(true);
                    httpsURLConnection2.setUseCaches(false);
                    outputStream2 = httpsURLConnection2.getOutputStream();
                    try {
                        outputStream2.write(bArr);
                        outputStream2.flush();
                        httpsURLConnection2.connect();
                        IRequestStat bVar2 = this.f4703d;
                        if (bVar2 != null) {
                            bVar2.onRequestEnd();
                        }
                        int responseCode = httpsURLConnection2.getResponseCode();
                        String headerField = httpsURLConnection2.getHeaderField("Content-Type");
                        if (TextUtils.isEmpty(headerField) || !headerField.equalsIgnoreCase("application/thrift")) {
                            z = false;
                        }
                        if (AnalyticsConstants.UM_DEBUG) {
                            MLog.m10358i("status code : " + responseCode + "; isThrifit:" + z);
                        }
                        if (responseCode != 200 || !z) {
                            try {
                                outputStream2.close();
                            } catch (Exception e) {
                                UMCrashManager.reportCrash(this.f4702c, e);
                            }
                            try {
                                httpsURLConnection2.getInputStream().close();
                            } catch (IOException unused) {
                            }
                            httpsURLConnection2.disconnect();
                            return null;
                        }
                        MLog.m10358i("Send message to server. status code is: " + responseCode);
                        UMRTLog.m10987i(UMRTLog.RTLOG_TAG, "Send message to server. status code is: " + responseCode + "; url = " + str);
                        InputStream inputStream = httpsURLConnection2.getInputStream();
                        byte[] readStreamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                        HelperUtils.safeClose(inputStream);
                        try {
                            outputStream2.close();
                        } catch (Exception e2) {
                            UMCrashManager.reportCrash(this.f4702c, e2);
                        }
                        try {
                            httpsURLConnection2.getInputStream().close();
                        } catch (IOException unused2) {
                        }
                        httpsURLConnection2.disconnect();
                        return readStreamToByteArray;
                    } catch (UnknownHostException unused3) {
                        UMLog.m10994aq("A_10200", 2, "\\|");
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (Exception e3) {
                                UMCrashManager.reportCrash(this.f4702c, e3);
                            }
                        }
                        if (httpsURLConnection2 != null) {
                            try {
                                httpsURLConnection2.getInputStream().close();
                            } catch (IOException unused4) {
                            }
                            httpsURLConnection2.disconnect();
                        }
                        return null;
                    } catch (SSLHandshakeException unused5) {
                        UMLog.m10994aq("A_10201", 2, "\\|");
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (Exception e4) {
                                UMCrashManager.reportCrash(this.f4702c, e4);
                            }
                        }
                        if (httpsURLConnection2 != null) {
                            try {
                                httpsURLConnection2.getInputStream().close();
                            } catch (IOException unused6) {
                            }
                            httpsURLConnection2.disconnect();
                        }
                        return null;
                    } catch (Throwable unused7) {
                        return null;
                    }
                } catch (UnknownHostException unused8) {
                    outputStream2 = null;
                } catch (SSLHandshakeException unused9) {
                    outputStream2 = null;
                } catch (Throwable unused10) {
                    outputStream2 = null;
                }
            } finally {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Exception e5) {
                        UMCrashManager.reportCrash(this.f4702c, e5);
                    }
                }
                if (httpsURLConnection != null) {
                    try {
                        httpsURLConnection.getInputStream().close();
                    } catch (IOException unused11) {
                    }
                    httpsURLConnection.disconnect();
                }
            }
        } catch (UnknownHostException unused12) {
            httpsURLConnection2 = null;
            outputStream2 = null;
        } catch (SSLHandshakeException unused13) {
            httpsURLConnection2 = null;
            outputStream2 = null;
        } catch (Throwable unused14) {
            httpsURLConnection2 = null;
            outputStream2 = null;
        }
    }

    /* renamed from: a */
    public byte[] m10206a(byte[] bArr, String str) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        try {
            IRequestStat bVar = this.f4703d;
            if (bVar != null) {
                bVar.onRequestStart();
            }
            if (m10202c()) {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f4700a, this.f4701b)));
            } else {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            }
            try {
                httpURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                httpURLConnection.setRequestProperty("X-Umeng-Sdk", HeaderHelper.m10216a(this.f4702c).m10214b());
                httpURLConnection.setRequestProperty("Msg-Type", "envelope/json");
                httpURLConnection.setRequestProperty("Content-Type", HeaderHelper.m10216a(this.f4702c).m10217a());
                httpURLConnection.setRequestProperty("X-Umeng-Pro-Ver", "1.0.0");
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(30000);
                httpURLConnection.setRequestMethod("POST");
                boolean z = true;
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setUseCaches(false);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                outputStream.write(bArr);
                outputStream.flush();
                outputStream.close();
                IRequestStat bVar2 = this.f4703d;
                if (bVar2 != null) {
                    bVar2.onRequestEnd();
                }
                int responseCode = httpURLConnection.getResponseCode();
                String headerField = httpURLConnection.getHeaderField("Content-Type");
                if (TextUtils.isEmpty(headerField) || !headerField.equalsIgnoreCase("application/thrift")) {
                    z = false;
                }
                if (AnalyticsConstants.UM_DEBUG) {
                    MLog.m10370d("status code : " + responseCode + "; isThrifit:" + z);
                }
                if (responseCode != 200 || !z) {
                    httpURLConnection.disconnect();
                    return null;
                }
                MLog.m10358i("Send message to " + str);
                InputStream inputStream = httpURLConnection.getInputStream();
                byte[] readStreamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                HelperUtils.safeClose(inputStream);
                httpURLConnection.disconnect();
                return readStreamToByteArray;
            } catch (Throwable th2) {
                th = th2;
                try {
                    MLog.m10362e("IOException,Failed to send message.", th);
                    return null;
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
    }
}
