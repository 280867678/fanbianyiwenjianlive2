package com.tencent.smtt.sdk.stat;

import MTT.ThirdAppInfoNew;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import com.tencent.smtt.sdk.TbsCoreLoadStat;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.sdk.TbsPVConfig;
import com.tencent.smtt.sdk.TbsShareManager;
import com.tencent.smtt.utils.C4726b;
import com.tencent.smtt.utils.C4750g;
import com.tencent.smtt.utils.C4753j;
import com.tencent.smtt.utils.C4757m;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.stat.b */
public class C4696b {

    /* renamed from: a */
    public static byte[] f2594a;

    static {
        try {
            f2594a = "65dRa93L".getBytes(EncryptUtil.CHARSET);
        } catch (UnsupportedEncodingException unused) {
        }
    }

    /* renamed from: a */
    private static String m2750a(Context context) {
        try {
            byte[] byteArray = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray();
            if (byteArray != null) {
                MessageDigest instance = MessageDigest.getInstance("SHA-1");
                instance.update(byteArray);
                byte[] digest = instance.digest();
                if (digest != null) {
                    StringBuilder sb = new StringBuilder("");
                    if (digest != null) {
                        if (digest.length > 0) {
                            for (int i = 0; i < digest.length; i++) {
                                String upperCase = Integer.toHexString(digest[i] & 255).toUpperCase();
                                if (i > 0) {
                                    sb.append(":");
                                }
                                if (upperCase.length() < 2) {
                                    sb.append(0);
                                }
                                sb.append(upperCase);
                            }
                            return sb.toString();
                        }
                    }
                    return null;
                }
            }
        } catch (Exception e) {
            TbsLog.m2977i(e);
        }
        return null;
    }

    /* renamed from: a */
    public static void m2752a(final ThirdAppInfoNew thirdAppInfoNew, final Context context) {
        new Thread("HttpUtils") {
            /* class com.tencent.smtt.sdk.stat.C4696b.C46971 */

            public void run() {
                String str;
                String str2;
                String str3;
                C4726b.m3006b(context, thirdAppInfoNew.sGuid);
                thirdAppInfoNew.sCpu = C4726b.m3005b();
                if (Build.VERSION.SDK_INT >= 8) {
                    JSONObject jSONObject = null;
                    if (C4696b.f2594a == null) {
                        try {
                            C4696b.f2594a = "65dRa93L".getBytes(EncryptUtil.CHARSET);
                        } catch (UnsupportedEncodingException unused) {
                            C4696b.f2594a = null;
                            TbsLog.m2973e("sdkreport", "Post failed -- get POST_DATA_KEY failed!");
                        }
                    }
                    if (C4696b.f2594a == null) {
                        TbsLog.m2973e("sdkreport", "Post failed -- POST_DATA_KEY is null!");
                        return;
                    }
                    String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
                    if (!TextUtils.isEmpty(string)) {
                        str = string.substring(0, string.indexOf("&"));
                        str2 = string.substring(string.indexOf("&") + 1, string.length());
                    } else {
                        str2 = "";
                        str = str2;
                    }
                    boolean z = TextUtils.isEmpty(str) || str.length() != 96 || TextUtils.isEmpty(str2) || str2.length() != 24;
                    try {
                        C4757m a = C4757m.m3104a();
                        if (z) {
                            str3 = a.mo52638b() + C4750g.m3065a().mo52625b();
                        } else {
                            str3 = a.mo52642f() + str;
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setConnectTimeout(20000);
                        if (Build.VERSION.SDK_INT > 13) {
                            httpURLConnection.setRequestProperty("Connection", MainFragment.CLOSE_EVENT);
                        }
                        try {
                            jSONObject = C4696b.m2759c(thirdAppInfoNew, context);
                        } catch (Exception e) {
                            TbsLog.m2977i(e);
                        }
                        if (jSONObject == null) {
                            TbsLog.m2973e("sdkreport", "post -- jsonData is null!");
                            return;
                        }
                        try {
                            byte[] bytes = jSONObject.toString().getBytes(EncryptUtil.CHARSET);
                            byte[] a2 = z ? C4750g.m3065a().mo52624a(bytes) : C4750g.m3066a(bytes, str2);
                            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            httpURLConnection.setRequestProperty("Content-Length", String.valueOf(a2.length));
                            try {
                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                outputStream.write(a2);
                                outputStream.flush();
                                if (httpURLConnection.getResponseCode() == 200) {
                                    TbsLog.m2975i("sdkreport", "Post successful!");
                                    TbsLog.m2975i("sdkreport", "SIGNATURE is " + jSONObject.getString("SIGNATURE"));
                                    C4696b.m2758b(context, C4696b.m2756b(httpURLConnection, str2, z));
                                    new TbsDownloadUpload(context).clearUploadCode();
                                    return;
                                }
                                TbsLog.m2973e("sdkreport", "Post failed -- not 200 code is " + httpURLConnection.getResponseCode());
                                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                                tbsLogInfo.setErrorCode(126);
                                tbsLogInfo.setFailDetail("" + httpURLConnection.getResponseCode());
                                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                            } catch (Throwable th) {
                                TbsLog.m2973e("sdkreport", "Post failed -- exceptions:" + th.getMessage());
                                TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(context).tbsLogInfo();
                                tbsLogInfo2.setErrorCode(126);
                                tbsLogInfo2.setFailDetail(th);
                                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo2);
                            }
                        } catch (Throwable unused2) {
                        }
                    } catch (IOException e2) {
                        TbsLog.m2973e("sdkreport", "Post failed -- IOException:" + e2);
                    } catch (AssertionError e3) {
                        TbsLog.m2973e("sdkreport", "Post failed -- AssertionError:" + e3);
                    } catch (NoClassDefFoundError e4) {
                        TbsLog.m2973e("sdkreport", "Post failed -- NoClassDefFoundError:" + e4);
                    }
                }
            }
        }.start();
    }

    /* renamed from: a */
    private static void m2754a(Context context, String str, String str2) {
        if ("reset".equals(str) && "true".equals(str2)) {
            QbSdk.reset(context);
        } else if (str.startsWith("rmfile")) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("tbs_status", 0);
                if (!sharedPreferences.getBoolean(str, false)) {
                    File file = new File(str2);
                    if (str2 != null && file.exists()) {
                        TbsLog.m2975i("HttpUtils", "received command,delete" + str2);
                        FileUtil.m2954b(file);
                    }
                    sharedPreferences.edit().putBoolean(str, true).apply();
                }
            } catch (Exception e) {
                TbsLog.m2977i(e);
            }
        } else {
            TbsPVConfig.getInstance(context).putData(str, str2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0123, code lost:
        if (r14 != false) goto L_0x0125;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c1 A[Catch:{ all -> 0x0150 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c7 A[Catch:{ all -> 0x0150 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00cc A[Catch:{ all -> 0x0150 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00fe A[Catch:{ all -> 0x0150 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0115 A[Catch:{ all -> 0x0150 }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x012b A[Catch:{ all -> 0x0150 }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0140 A[Catch:{ all -> 0x0150 }] */
    /* renamed from: a */
    public static void m2755a(Context context, String str, String str2, String str3, int i, boolean z, long j, boolean z2) {
        String str4;
        ThirdAppInfoNew thirdAppInfoNew;
        String a;
        String h;
        String f;
        String g;
        String i2;
        Exception e;
        if (QbSdk.getSettings() == null || !QbSdk.getSettings().containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) || !QbSdk.getSettings().get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals("false")) {
            try {
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                if (TbsConfig.APP_QQ.equals(applicationInfo.packageName)) {
                    str4 = context.getPackageManager().getPackageInfo(applicationInfo.packageName, 0).versionName;
                    try {
                        if (!TextUtils.isEmpty(QbSdk.getQQBuildNumber())) {
                            str4 = str4 + "." + QbSdk.getQQBuildNumber();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        TbsLog.m2977i(e);
                        thirdAppInfoNew = new ThirdAppInfoNew();
                        thirdAppInfoNew.sAppName = context.getApplicationContext().getApplicationInfo().packageName;
                        C4757m.m3105a(context);
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
                        thirdAppInfoNew.sTime = simpleDateFormat.format(Calendar.getInstance().getTime());
                        thirdAppInfoNew.sVersionCode = C4726b.m3009d(context);
                        a = C4726b.m2998a(context, TbsDownloader.TBS_METADATA);
                        if (!TextUtils.isEmpty(a)) {
                        }
                        thirdAppInfoNew.sGuid = str;
                        if (z) {
                        }
                        thirdAppInfoNew.sLc = str3;
                        h = C4726b.m3014h(context);
                        f = C4726b.m3012f(context);
                        g = C4726b.m3013g(context);
                        i2 = C4726b.m3015i(context);
                        thirdAppInfoNew.sImei = f;
                        thirdAppInfoNew.sImsi = g;
                        if (!TextUtils.isEmpty(i2)) {
                        }
                        thirdAppInfoNew.sMac = h;
                        thirdAppInfoNew.iPv = (long) i;
                        int i3 = 1;
                        if (TbsShareManager.isThirdPartyApp(context)) {
                        }
                        thirdAppInfoNew.iCoreType = 3;
                        thirdAppInfoNew.sAppVersionName = str4;
                        thirdAppInfoNew.sAppSignature = m2750a(context);
                        if (!z) {
                        }
                        m2752a(thirdAppInfoNew, context.getApplicationContext());
                    }
                } else {
                    str4 = "";
                }
            } catch (Exception e3) {
                e = e3;
                str4 = "";
                TbsLog.m2977i(e);
                thirdAppInfoNew = new ThirdAppInfoNew();
                thirdAppInfoNew.sAppName = context.getApplicationContext().getApplicationInfo().packageName;
                C4757m.m3105a(context);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("GMT+08"));
                thirdAppInfoNew.sTime = simpleDateFormat2.format(Calendar.getInstance().getTime());
                thirdAppInfoNew.sVersionCode = C4726b.m3009d(context);
                a = C4726b.m2998a(context, TbsDownloader.TBS_METADATA);
                if (!TextUtils.isEmpty(a)) {
                }
                thirdAppInfoNew.sGuid = str;
                if (z) {
                }
                thirdAppInfoNew.sLc = str3;
                h = C4726b.m3014h(context);
                f = C4726b.m3012f(context);
                g = C4726b.m3013g(context);
                i2 = C4726b.m3015i(context);
                thirdAppInfoNew.sImei = f;
                thirdAppInfoNew.sImsi = g;
                if (!TextUtils.isEmpty(i2)) {
                }
                thirdAppInfoNew.sMac = h;
                thirdAppInfoNew.iPv = (long) i;
                int i32 = 1;
                if (TbsShareManager.isThirdPartyApp(context)) {
                }
                thirdAppInfoNew.iCoreType = 3;
                thirdAppInfoNew.sAppVersionName = str4;
                thirdAppInfoNew.sAppSignature = m2750a(context);
                if (!z) {
                }
                m2752a(thirdAppInfoNew, context.getApplicationContext());
            }
            try {
                thirdAppInfoNew = new ThirdAppInfoNew();
                thirdAppInfoNew.sAppName = context.getApplicationContext().getApplicationInfo().packageName;
                C4757m.m3105a(context);
                SimpleDateFormat simpleDateFormat22 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                simpleDateFormat22.setTimeZone(TimeZone.getTimeZone("GMT+08"));
                thirdAppInfoNew.sTime = simpleDateFormat22.format(Calendar.getInstance().getTime());
                thirdAppInfoNew.sVersionCode = C4726b.m3009d(context);
                a = C4726b.m2998a(context, TbsDownloader.TBS_METADATA);
                if (!TextUtils.isEmpty(a)) {
                    thirdAppInfoNew.sMetaData = a;
                }
                thirdAppInfoNew.sGuid = str;
                if (z) {
                    thirdAppInfoNew.sQua2 = str2;
                    thirdAppInfoNew.bIsSandboxMode = z2;
                } else {
                    thirdAppInfoNew.sQua2 = C4753j.m3086a(context);
                }
                thirdAppInfoNew.sLc = str3;
                h = C4726b.m3014h(context);
                f = C4726b.m3012f(context);
                g = C4726b.m3013g(context);
                i2 = C4726b.m3015i(context);
                if (f != null && !"".equals(f)) {
                    thirdAppInfoNew.sImei = f;
                }
                if (g != null && !"".equals(g)) {
                    thirdAppInfoNew.sImsi = g;
                }
                if (!TextUtils.isEmpty(i2)) {
                    thirdAppInfoNew.sAndroidID = i2;
                }
                if (h != null && !"".equals(h)) {
                    thirdAppInfoNew.sMac = h;
                }
                thirdAppInfoNew.iPv = (long) i;
                int i322 = 1;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    if (!z) {
                        thirdAppInfoNew.iCoreType = 0;
                    } else if (TbsShareManager.getCoreFormOwn()) {
                        thirdAppInfoNew.iCoreType = 2;
                    } else {
                        thirdAppInfoNew.iCoreType = 1;
                    }
                    thirdAppInfoNew.sAppVersionName = str4;
                    thirdAppInfoNew.sAppSignature = m2750a(context);
                    if (!z) {
                        thirdAppInfoNew.sWifiConnectedTime = j;
                        thirdAppInfoNew.localCoreVersion = QbSdk.getTbsVersion(context);
                    }
                    m2752a(thirdAppInfoNew, context.getApplicationContext());
                }
                if (!z) {
                    i322 = 0;
                }
                thirdAppInfoNew.iCoreType = i322;
                if (z && z2) {
                }
                thirdAppInfoNew.sAppVersionName = str4;
                thirdAppInfoNew.sAppSignature = m2750a(context);
                if (!z) {
                }
                m2752a(thirdAppInfoNew, context.getApplicationContext());
                thirdAppInfoNew.iCoreType = 3;
                thirdAppInfoNew.sAppVersionName = str4;
                thirdAppInfoNew.sAppSignature = m2750a(context);
                if (!z) {
                }
                m2752a(thirdAppInfoNew, context.getApplicationContext());
            } catch (Throwable th) {
                TbsLog.m2977i(th);
            }
        } else {
            TbsLog.m2975i("sdkreport", "[HttpUtils.doReport] -- SET_SENDREQUEST_AND_UPLOAD is false");
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0090 A[SYNTHETIC, Splitter:B:45:0x0090] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x009a A[SYNTHETIC, Splitter:B:50:0x009a] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00ca A[SYNTHETIC, Splitter:B:59:0x00ca] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00d4 A[SYNTHETIC, Splitter:B:64:0x00d4] */
    /* renamed from: b */
    public static String m2756b(HttpURLConnection httpURLConnection, String str, boolean z) {
        Throwable th;
        InputStream inputStream;
        String str2;
        Exception e;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            InputStream inputStream2 = httpURLConnection.getInputStream();
            String contentEncoding = httpURLConnection.getContentEncoding();
            inputStream = (contentEncoding == null || !contentEncoding.equalsIgnoreCase("gzip")) ? (contentEncoding == null || !contentEncoding.equalsIgnoreCase("deflate")) ? inputStream2 : new InflaterInputStream(inputStream2, new Inflater(true)) : new GZIPInputStream(inputStream2);
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[128];
                    while (true) {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, read);
                    }
                    str2 = z ? new String(C4750g.m3065a().mo52626c(byteArrayOutputStream2.toByteArray())) : new String(C4750g.m3068b(byteArrayOutputStream2.toByteArray(), str));
                    try {
                        byteArrayOutputStream2.close();
                    } catch (IOException e2) {
                        TbsLog.m2977i(e2);
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e3) {
                            TbsLog.m2977i(e3);
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        TbsLog.m2977i(e);
                        if (byteArrayOutputStream != null) {
                        }
                        if (inputStream != null) {
                        }
                        str2 = "";
                        TbsLog.m2975i("HttpUtils", "getResponseFromConnection,response=" + str2 + ";isUseRSA=" + z);
                        return str2;
                    } catch (Throwable th2) {
                        th = th2;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e5) {
                                TbsLog.m2977i(e5);
                            }
                        }
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e6) {
                                TbsLog.m2977i(e6);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                    }
                    if (inputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e7) {
                e = e7;
                TbsLog.m2977i(e);
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e8) {
                        TbsLog.m2977i(e8);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e9) {
                        TbsLog.m2977i(e9);
                    }
                }
                str2 = "";
                TbsLog.m2975i("HttpUtils", "getResponseFromConnection,response=" + str2 + ";isUseRSA=" + z);
                return str2;
            }
        } catch (Exception e10) {
            e = e10;
            inputStream = null;
            TbsLog.m2977i(e);
            if (byteArrayOutputStream != null) {
            }
            if (inputStream != null) {
            }
            str2 = "";
            TbsLog.m2975i("HttpUtils", "getResponseFromConnection,response=" + str2 + ";isUseRSA=" + z);
            return str2;
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            if (byteArrayOutputStream != null) {
            }
            if (inputStream != null) {
            }
            throw th;
        }
        TbsLog.m2975i("HttpUtils", "getResponseFromConnection,response=" + str2 + ";isUseRSA=" + z);
        return str2;
    }

    /* access modifiers changed from: private */
    /* renamed from: b */
    public static void m2758b(Context context, String str) {
        try {
            TbsPVConfig.releaseInstance();
            TbsPVConfig.getInstance(context).clear();
            if (!TextUtils.isEmpty(str)) {
                for (String str2 : str.split("\\|")) {
                    try {
                        String[] split = str2.split(SimpleComparison.EQUAL_TO_OPERATION);
                        if (split.length == 2) {
                            m2754a(context, split[0], split[1]);
                        }
                    } catch (Exception e) {
                        TbsLog.m2977i(e);
                    }
                }
                TbsPVConfig.getInstance(context).commit();
            }
        } catch (Exception e2) {
            TbsLog.m2977i(e2);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: c */
    public static JSONObject m2759c(ThirdAppInfoNew thirdAppInfoNew, Context context) {
        String str;
        String tid;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("APPNAME", thirdAppInfoNew.sAppName);
            jSONObject.put("TIME", thirdAppInfoNew.sTime);
            jSONObject.put("QUA2", thirdAppInfoNew.sQua2);
            jSONObject.put("LC", thirdAppInfoNew.sLc);
            jSONObject.put("GUID", thirdAppInfoNew.sGuid);
            jSONObject.put("IMEI", thirdAppInfoNew.sImei);
            jSONObject.put("IMSI", thirdAppInfoNew.sImsi);
            jSONObject.put("MAC", thirdAppInfoNew.sMac);
            jSONObject.put("PV", thirdAppInfoNew.iPv);
            jSONObject.put("CORETYPE", thirdAppInfoNew.iCoreType);
            jSONObject.put("APPVN", thirdAppInfoNew.sAppVersionName);
            jSONObject.put("APPMETADATA", thirdAppInfoNew.sMetaData);
            jSONObject.put("VERSION_CODE", thirdAppInfoNew.sVersionCode);
            jSONObject.put("CPU", thirdAppInfoNew.sCpu);
            if (TbsConfig.APP_WX.equals(thirdAppInfoNew.sAppName) || TbsConfig.APP_QQ.equals(thirdAppInfoNew.sAppName) || TbsConfig.APP_DEMO.equals(thirdAppInfoNew.sAppName)) {
                TbsDownloadUpload tbsDownloadUpload = new TbsDownloadUpload(context);
                tbsDownloadUpload.readTbsDownloadInfo(context);
                str = "" + tbsDownloadUpload.getNeedDownloadCode() + ":" + tbsDownloadUpload.getStartDownloadCode() + ":" + tbsDownloadUpload.getNeedDownloadReturn() + ":" + tbsDownloadUpload.getLocalCoreVersion();
            } else {
                str = thirdAppInfoNew.sAppSignature == null ? "0" : thirdAppInfoNew.sAppSignature;
            }
            jSONObject.put("SIGNATURE", str);
            jSONObject.put("PROTOCOL_VERSION", 3);
            jSONObject.put("ANDROID_ID", thirdAppInfoNew.sAndroidID);
            if (TbsShareManager.isThirdPartyApp(context)) {
                jSONObject.put("HOST_COREVERSION", TbsShareManager.getHostCoreVersions(context));
            } else {
                jSONObject.put("HOST_COREVERSION", TbsDownloader.getCoreShareDecoupleCoreVersionByContext(context));
                jSONObject.put("DECOUPLE_COREVERSION", TbsDownloader.getCoreShareDecoupleCoreVersionByContext(context));
            }
            jSONObject.put("WIFICONNECTEDTIME", thirdAppInfoNew.sWifiConnectedTime);
            jSONObject.put("CORE_EXIST", thirdAppInfoNew.localCoreVersion);
            int i = TbsCoreLoadStat.mLoadErrorCode;
            if (thirdAppInfoNew.localCoreVersion <= 0) {
                jSONObject.put("TBS_ERROR_CODE", TbsDownloadConfig.getInstance(context).getDownloadInterruptCode());
            } else {
                jSONObject.put("TBS_ERROR_CODE", i);
            }
            if (i == -1) {
                TbsLog.m2973e("sdkreport", "ATTENTION: Load errorCode missed!");
            }
            TbsDownloadConfig.getInstance(context).uploadDownloadInterruptCodeIfNeeded(context);
            try {
                if (QbSdk.getTID() != null) {
                    if (thirdAppInfoNew.sAppName.equals(TbsConfig.APP_QQ)) {
                        tid = QbSdk.getTID();
                    } else if (thirdAppInfoNew.sAppName.equals(TbsConfig.APP_WX)) {
                        tid = QbSdk.getTID();
                    }
                    jSONObject.put("TID", tid);
                    jSONObject.put("TIDTYPE", 0);
                }
            } catch (Exception unused) {
            }
            return jSONObject;
        } catch (Exception unused2) {
            TbsLog.m2973e("sdkreport", "getPostData exception!");
            return null;
        }
    }
}
