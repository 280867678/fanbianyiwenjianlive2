package com.tencent.smtt.sdk.stat;

import MTT.ThirdAppInfoNew;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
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
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.g;
import com.tencent.smtt.utils.j;
import com.tencent.smtt.utils.m;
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

/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static byte[] f898a;

    static {
        try {
            f898a = "65dRa93L".getBytes(EncryptUtil.CHARSET);
        } catch (UnsupportedEncodingException unused) {
        }
    }

    private static String a(Context context) {
        try {
            byte[] byteArray = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray();
            if (byteArray != null) {
                MessageDigest instance = MessageDigest.getInstance("SHA-1");
                instance.update(byteArray);
                byte[] digest = instance.digest();
                if (digest != null) {
                    StringBuilder sb = new StringBuilder("");
                    if (digest != null && digest.length > 0) {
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
                    return null;
                }
            }
        } catch (Exception e) {
            TbsLog.i(e);
        }
        return null;
    }

    public static void a(final ThirdAppInfoNew thirdAppInfoNew, final Context context) {
        new Thread("HttpUtils") { // from class: com.tencent.smtt.sdk.stat.b.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String str;
                String str2;
                String str3;
                com.tencent.smtt.utils.b.b(context, thirdAppInfoNew.sGuid);
                thirdAppInfoNew.sCpu = com.tencent.smtt.utils.b.b();
                if (Build.VERSION.SDK_INT >= 8) {
                    JSONObject jSONObject = null;
                    if (b.f898a == null) {
                        try {
                            b.f898a = "65dRa93L".getBytes(EncryptUtil.CHARSET);
                        } catch (UnsupportedEncodingException unused) {
                            b.f898a = null;
                            TbsLog.e("sdkreport", "Post failed -- get POST_DATA_KEY failed!");
                        }
                    }
                    if (b.f898a == null) {
                        TbsLog.e("sdkreport", "Post failed -- POST_DATA_KEY is null!");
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
                        m a2 = m.a();
                        if (z) {
                            str3 = a2.b() + g.a().b();
                        } else {
                            str3 = a2.f() + str;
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
                            jSONObject = b.c(thirdAppInfoNew, context);
                        } catch (Exception e) {
                            TbsLog.i(e);
                        }
                        if (jSONObject == null) {
                            TbsLog.e("sdkreport", "post -- jsonData is null!");
                            return;
                        }
                        try {
                            byte[] bytes = jSONObject.toString().getBytes(EncryptUtil.CHARSET);
                            byte[] a3 = z ? g.a().a(bytes) : g.a(bytes, str2);
                            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            httpURLConnection.setRequestProperty("Content-Length", String.valueOf(a3.length));
                            try {
                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                outputStream.write(a3);
                                outputStream.flush();
                                if (httpURLConnection.getResponseCode() == 200) {
                                    TbsLog.i("sdkreport", "Post successful!");
                                    TbsLog.i("sdkreport", "SIGNATURE is " + jSONObject.getString("SIGNATURE"));
                                    b.b(context, b.b(httpURLConnection, str2, z));
                                    new TbsDownloadUpload(context).clearUploadCode();
                                    return;
                                }
                                TbsLog.e("sdkreport", "Post failed -- not 200 code is " + httpURLConnection.getResponseCode());
                                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                                tbsLogInfo.setErrorCode(126);
                                tbsLogInfo.setFailDetail("" + httpURLConnection.getResponseCode());
                                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                            } catch (Throwable th) {
                                TbsLog.e("sdkreport", "Post failed -- exceptions:" + th.getMessage());
                                TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(context).tbsLogInfo();
                                tbsLogInfo2.setErrorCode(126);
                                tbsLogInfo2.setFailDetail(th);
                                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo2);
                            }
                        } catch (Throwable unused2) {
                        }
                    } catch (IOException e2) {
                        TbsLog.e("sdkreport", "Post failed -- IOException:" + e2);
                    } catch (AssertionError e3) {
                        TbsLog.e("sdkreport", "Post failed -- AssertionError:" + e3);
                    } catch (NoClassDefFoundError e4) {
                        TbsLog.e("sdkreport", "Post failed -- NoClassDefFoundError:" + e4);
                    }
                }
            }
        }.start();
    }

    private static void a(Context context, String str, String str2) {
        if ("reset".equals(str) && "true".equals(str2)) {
            QbSdk.reset(context);
        } else if (str.startsWith("rmfile")) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("tbs_status", 0);
                if (!sharedPreferences.getBoolean(str, false)) {
                    File file = new File(str2);
                    if (str2 != null && file.exists()) {
                        TbsLog.i("HttpUtils", "received command,delete" + str2);
                        FileUtil.b(file);
                    }
                    sharedPreferences.edit().putBoolean(str, true).apply();
                }
            } catch (Exception e) {
                TbsLog.i(e);
            }
        } else {
            TbsPVConfig.getInstance(context).putData(str, str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0123, code lost:
        if (r14 != false) goto L_0x0125;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c1 A[Catch: all -> 0x0150, TryCatch #0 {all -> 0x0150, blocks: (B:22:0x007a, B:24:0x00c1, B:25:0x00c3, B:27:0x00c7, B:28:0x00cc, B:29:0x00d2, B:31:0x00e6, B:33:0x00ec, B:35:0x00f0, B:37:0x00f6, B:38:0x00f8, B:40:0x00fe, B:42:0x0102, B:44:0x0108, B:45:0x010a, B:48:0x0117, B:50:0x011d, B:51:0x0121, B:53:0x0125, B:54:0x0128, B:58:0x012f, B:62:0x0136, B:64:0x0140, B:65:0x0148), top: B:69:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c7 A[Catch: all -> 0x0150, TryCatch #0 {all -> 0x0150, blocks: (B:22:0x007a, B:24:0x00c1, B:25:0x00c3, B:27:0x00c7, B:28:0x00cc, B:29:0x00d2, B:31:0x00e6, B:33:0x00ec, B:35:0x00f0, B:37:0x00f6, B:38:0x00f8, B:40:0x00fe, B:42:0x0102, B:44:0x0108, B:45:0x010a, B:48:0x0117, B:50:0x011d, B:51:0x0121, B:53:0x0125, B:54:0x0128, B:58:0x012f, B:62:0x0136, B:64:0x0140, B:65:0x0148), top: B:69:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc A[Catch: all -> 0x0150, TryCatch #0 {all -> 0x0150, blocks: (B:22:0x007a, B:24:0x00c1, B:25:0x00c3, B:27:0x00c7, B:28:0x00cc, B:29:0x00d2, B:31:0x00e6, B:33:0x00ec, B:35:0x00f0, B:37:0x00f6, B:38:0x00f8, B:40:0x00fe, B:42:0x0102, B:44:0x0108, B:45:0x010a, B:48:0x0117, B:50:0x011d, B:51:0x0121, B:53:0x0125, B:54:0x0128, B:58:0x012f, B:62:0x0136, B:64:0x0140, B:65:0x0148), top: B:69:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe A[Catch: all -> 0x0150, TryCatch #0 {all -> 0x0150, blocks: (B:22:0x007a, B:24:0x00c1, B:25:0x00c3, B:27:0x00c7, B:28:0x00cc, B:29:0x00d2, B:31:0x00e6, B:33:0x00ec, B:35:0x00f0, B:37:0x00f6, B:38:0x00f8, B:40:0x00fe, B:42:0x0102, B:44:0x0108, B:45:0x010a, B:48:0x0117, B:50:0x011d, B:51:0x0121, B:53:0x0125, B:54:0x0128, B:58:0x012f, B:62:0x0136, B:64:0x0140, B:65:0x0148), top: B:69:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0140 A[Catch: all -> 0x0150, TryCatch #0 {all -> 0x0150, blocks: (B:22:0x007a, B:24:0x00c1, B:25:0x00c3, B:27:0x00c7, B:28:0x00cc, B:29:0x00d2, B:31:0x00e6, B:33:0x00ec, B:35:0x00f0, B:37:0x00f6, B:38:0x00f8, B:40:0x00fe, B:42:0x0102, B:44:0x0108, B:45:0x010a, B:48:0x0117, B:50:0x011d, B:51:0x0121, B:53:0x0125, B:54:0x0128, B:58:0x012f, B:62:0x0136, B:64:0x0140, B:65:0x0148), top: B:69:0x007a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, String str, String str2, String str3, int i, boolean z, long j, boolean z2) {
        String str4;
        ThirdAppInfoNew thirdAppInfoNew;
        String a2;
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
                        TbsLog.i(e);
                        thirdAppInfoNew = new ThirdAppInfoNew();
                        thirdAppInfoNew.sAppName = context.getApplicationContext().getApplicationInfo().packageName;
                        m.a(context);
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
                        thirdAppInfoNew.sTime = simpleDateFormat.format(Calendar.getInstance().getTime());
                        thirdAppInfoNew.sVersionCode = com.tencent.smtt.utils.b.d(context);
                        a2 = com.tencent.smtt.utils.b.a(context, TbsDownloader.TBS_METADATA);
                        if (!TextUtils.isEmpty(a2)) {
                        }
                        thirdAppInfoNew.sGuid = str;
                        if (!z) {
                        }
                        thirdAppInfoNew.sLc = str3;
                        h = com.tencent.smtt.utils.b.h(context);
                        f = com.tencent.smtt.utils.b.f(context);
                        g = com.tencent.smtt.utils.b.g(context);
                        i2 = com.tencent.smtt.utils.b.i(context);
                        if (f != null) {
                            thirdAppInfoNew.sImei = f;
                        }
                        if (g != null) {
                            thirdAppInfoNew.sImsi = g;
                        }
                        if (!TextUtils.isEmpty(i2)) {
                        }
                        if (h != null) {
                            thirdAppInfoNew.sMac = h;
                        }
                        thirdAppInfoNew.iPv = i;
                        int i3 = 1;
                        if (!TbsShareManager.isThirdPartyApp(context)) {
                        }
                        TbsLog.i(th);
                        return;
                    }
                } else {
                    str4 = "";
                }
            } catch (Exception e3) {
                e = e3;
                str4 = "";
            }
            try {
                thirdAppInfoNew = new ThirdAppInfoNew();
                thirdAppInfoNew.sAppName = context.getApplicationContext().getApplicationInfo().packageName;
                m.a(context);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
                simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("GMT+08"));
                thirdAppInfoNew.sTime = simpleDateFormat2.format(Calendar.getInstance().getTime());
                thirdAppInfoNew.sVersionCode = com.tencent.smtt.utils.b.d(context);
                a2 = com.tencent.smtt.utils.b.a(context, TbsDownloader.TBS_METADATA);
                if (!TextUtils.isEmpty(a2)) {
                    thirdAppInfoNew.sMetaData = a2;
                }
                thirdAppInfoNew.sGuid = str;
                if (!z) {
                    thirdAppInfoNew.sQua2 = str2;
                    thirdAppInfoNew.bIsSandboxMode = z2;
                } else {
                    thirdAppInfoNew.sQua2 = j.a(context);
                }
                thirdAppInfoNew.sLc = str3;
                h = com.tencent.smtt.utils.b.h(context);
                f = com.tencent.smtt.utils.b.f(context);
                g = com.tencent.smtt.utils.b.g(context);
                i2 = com.tencent.smtt.utils.b.i(context);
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
                thirdAppInfoNew.iPv = i;
                int i32 = 1;
                if (!TbsShareManager.isThirdPartyApp(context)) {
                    if (!z) {
                        thirdAppInfoNew.iCoreType = 0;
                    } else if (TbsShareManager.getCoreFormOwn()) {
                        thirdAppInfoNew.iCoreType = 2;
                    } else {
                        thirdAppInfoNew.iCoreType = 1;
                    }
                    thirdAppInfoNew.sAppVersionName = str4;
                    thirdAppInfoNew.sAppSignature = a(context);
                    if (!z) {
                        thirdAppInfoNew.sWifiConnectedTime = j;
                        thirdAppInfoNew.localCoreVersion = QbSdk.getTbsVersion(context);
                    }
                    a(thirdAppInfoNew, context.getApplicationContext());
                    return;
                }
                if (!z) {
                    i32 = 0;
                }
                thirdAppInfoNew.iCoreType = i32;
                if (z && z2) {
                    thirdAppInfoNew.iCoreType = 3;
                }
                thirdAppInfoNew.sAppVersionName = str4;
                thirdAppInfoNew.sAppSignature = a(context);
                if (!z) {
                }
                a(thirdAppInfoNew, context.getApplicationContext());
                return;
            } catch (Throwable th) {
                TbsLog.i(th);
                return;
            }
            TbsLog.i(th);
            return;
        }
        TbsLog.i("sdkreport", "[HttpUtils.doReport] -- SET_SENDREQUEST_AND_UPLOAD is false");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(HttpURLConnection httpURLConnection, String str, boolean z) {
        Throwable th;
        String str2;
        Exception e;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = 0;
        r0 = null;
        byteArrayOutputStream2 = 0;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                String contentEncoding = httpURLConnection.getContentEncoding();
                httpURLConnection = (contentEncoding == null || !contentEncoding.equalsIgnoreCase("gzip")) ? (contentEncoding == null || !contentEncoding.equalsIgnoreCase("deflate")) ? inputStream : new InflaterInputStream(inputStream, new Inflater(true)) : new GZIPInputStream(inputStream);
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                byte[] bArr = new byte[128];
                while (true) {
                    int read = httpURLConnection.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                str2 = z ? new String(g.a().c(byteArrayOutputStream.toByteArray())) : new String(g.b(byteArrayOutputStream.toByteArray(), str));
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e3) {
                    TbsLog.i(e3);
                }
                if (httpURLConnection != 0) {
                    try {
                        httpURLConnection.close();
                    } catch (IOException e4) {
                        TbsLog.i(e4);
                    }
                }
            } catch (Exception e5) {
                e = e5;
                byteArrayOutputStream3 = byteArrayOutputStream;
                TbsLog.i(e);
                if (byteArrayOutputStream3 != null) {
                    try {
                        byteArrayOutputStream3.close();
                    } catch (IOException e6) {
                        TbsLog.i(e6);
                    }
                }
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.close();
                    } catch (IOException e7) {
                        TbsLog.i(e7);
                    }
                }
                str2 = "";
                ?? sb = new StringBuilder();
                sb.append("getResponseFromConnection,response=");
                sb.append(str2);
                byteArrayOutputStream2 = ";isUseRSA=";
                sb.append(byteArrayOutputStream2);
                sb.append(z);
                httpURLConnection = sb.toString();
                TbsLog.i("HttpUtils", httpURLConnection);
                return str2;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != 0) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (IOException e8) {
                        TbsLog.i(e8);
                    }
                }
                if (httpURLConnection != 0) {
                    try {
                        httpURLConnection.close();
                    } catch (IOException e9) {
                        TbsLog.i(e9);
                    }
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = 0;
        }
        ?? sb2 = new StringBuilder();
        sb2.append("getResponseFromConnection,response=");
        sb2.append(str2);
        byteArrayOutputStream2 = ";isUseRSA=";
        sb2.append(byteArrayOutputStream2);
        sb2.append(z);
        httpURLConnection = sb2.toString();
        TbsLog.i("HttpUtils", httpURLConnection);
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str) {
        try {
            TbsPVConfig.releaseInstance();
            TbsPVConfig.getInstance(context).clear();
            if (!TextUtils.isEmpty(str)) {
                for (String str2 : str.split("\\|")) {
                    try {
                        String[] split = str2.split(SimpleComparison.EQUAL_TO_OPERATION);
                        if (split.length == 2) {
                            a(context, split[0], split[1]);
                        }
                    } catch (Exception e) {
                        TbsLog.i(e);
                    }
                }
                TbsPVConfig.getInstance(context).commit();
            }
        } catch (Exception e2) {
            TbsLog.i(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(21:2|45|3|4|(16:11|(1:13)(1:15)|14|17|18|(1:20)(1:21)|22|23|(1:25)(1:26)|27|(1:29)|30|47|31|(4:33|34|(1:36)(2:38|(1:40))|37)|41)|16|14|17|18|(0)(0)|22|23|(0)(0)|27|(0)|30|47|31|(0)|41|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0103 A[Catch: Exception -> 0x0182, TRY_ENTER, TryCatch #0 {Exception -> 0x0182, blocks: (B:3:0x0009, B:6:0x008c, B:8:0x0094, B:11:0x00a0, B:14:0x00a7, B:15:0x00ab, B:16:0x00ae, B:17:0x00eb, B:20:0x0103, B:21:0x010b, B:22:0x011c, B:25:0x0135, B:26:0x0141, B:29:0x0147, B:30:0x014d), top: B:45:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010b A[Catch: Exception -> 0x0182, TryCatch #0 {Exception -> 0x0182, blocks: (B:3:0x0009, B:6:0x008c, B:8:0x0094, B:11:0x00a0, B:14:0x00a7, B:15:0x00ab, B:16:0x00ae, B:17:0x00eb, B:20:0x0103, B:21:0x010b, B:22:0x011c, B:25:0x0135, B:26:0x0141, B:29:0x0147, B:30:0x014d), top: B:45:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0135 A[Catch: Exception -> 0x0182, TRY_ENTER, TryCatch #0 {Exception -> 0x0182, blocks: (B:3:0x0009, B:6:0x008c, B:8:0x0094, B:11:0x00a0, B:14:0x00a7, B:15:0x00ab, B:16:0x00ae, B:17:0x00eb, B:20:0x0103, B:21:0x010b, B:22:0x011c, B:25:0x0135, B:26:0x0141, B:29:0x0147, B:30:0x014d), top: B:45:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0141 A[Catch: Exception -> 0x0182, TryCatch #0 {Exception -> 0x0182, blocks: (B:3:0x0009, B:6:0x008c, B:8:0x0094, B:11:0x00a0, B:14:0x00a7, B:15:0x00ab, B:16:0x00ae, B:17:0x00eb, B:20:0x0103, B:21:0x010b, B:22:0x011c, B:25:0x0135, B:26:0x0141, B:29:0x0147, B:30:0x014d), top: B:45:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0147 A[Catch: Exception -> 0x0182, TryCatch #0 {Exception -> 0x0182, blocks: (B:3:0x0009, B:6:0x008c, B:8:0x0094, B:11:0x00a0, B:14:0x00a7, B:15:0x00ab, B:16:0x00ae, B:17:0x00eb, B:20:0x0103, B:21:0x010b, B:22:0x011c, B:25:0x0135, B:26:0x0141, B:29:0x0147, B:30:0x014d), top: B:45:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015a A[Catch: Exception -> 0x0181, TRY_LEAVE, TryCatch #1 {Exception -> 0x0181, blocks: (B:31:0x0154, B:33:0x015a, B:36:0x0169, B:37:0x016d, B:38:0x0174, B:40:0x017c), top: B:47:0x0154 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject c(ThirdAppInfoNew thirdAppInfoNew, Context context) {
        String str;
        int i;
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
            if (!TbsConfig.APP_WX.equals(thirdAppInfoNew.sAppName) && !TbsConfig.APP_QQ.equals(thirdAppInfoNew.sAppName) && !TbsConfig.APP_DEMO.equals(thirdAppInfoNew.sAppName)) {
                str = thirdAppInfoNew.sAppSignature == null ? "0" : thirdAppInfoNew.sAppSignature;
                jSONObject.put("SIGNATURE", str);
                jSONObject.put("PROTOCOL_VERSION", 3);
                jSONObject.put("ANDROID_ID", thirdAppInfoNew.sAndroidID);
                if (!TbsShareManager.isThirdPartyApp(context)) {
                    jSONObject.put("HOST_COREVERSION", TbsShareManager.getHostCoreVersions(context));
                } else {
                    jSONObject.put("HOST_COREVERSION", TbsDownloader.getCoreShareDecoupleCoreVersionByContext(context));
                    jSONObject.put("DECOUPLE_COREVERSION", TbsDownloader.getCoreShareDecoupleCoreVersionByContext(context));
                }
                jSONObject.put("WIFICONNECTEDTIME", thirdAppInfoNew.sWifiConnectedTime);
                jSONObject.put("CORE_EXIST", thirdAppInfoNew.localCoreVersion);
                i = TbsCoreLoadStat.mLoadErrorCode;
                if (thirdAppInfoNew.localCoreVersion > 0) {
                    jSONObject.put("TBS_ERROR_CODE", TbsDownloadConfig.getInstance(context).getDownloadInterruptCode());
                } else {
                    jSONObject.put("TBS_ERROR_CODE", i);
                }
                if (i == -1) {
                    TbsLog.e("sdkreport", "ATTENTION: Load errorCode missed!");
                }
                TbsDownloadConfig.getInstance(context).uploadDownloadInterruptCodeIfNeeded(context);
                if (QbSdk.getTID() != null) {
                    if (thirdAppInfoNew.sAppName.equals(TbsConfig.APP_QQ)) {
                        tid = QbSdk.getTID();
                    } else if (thirdAppInfoNew.sAppName.equals(TbsConfig.APP_WX)) {
                        tid = QbSdk.getTID();
                    }
                    jSONObject.put("TID", tid);
                    jSONObject.put("TIDTYPE", 0);
                }
                return jSONObject;
            }
            TbsDownloadUpload tbsDownloadUpload = new TbsDownloadUpload(context);
            tbsDownloadUpload.readTbsDownloadInfo(context);
            str = "" + tbsDownloadUpload.getNeedDownloadCode() + ":" + tbsDownloadUpload.getStartDownloadCode() + ":" + tbsDownloadUpload.getNeedDownloadReturn() + ":" + tbsDownloadUpload.getLocalCoreVersion();
            jSONObject.put("SIGNATURE", str);
            jSONObject.put("PROTOCOL_VERSION", 3);
            jSONObject.put("ANDROID_ID", thirdAppInfoNew.sAndroidID);
            if (!TbsShareManager.isThirdPartyApp(context)) {
            }
            jSONObject.put("WIFICONNECTEDTIME", thirdAppInfoNew.sWifiConnectedTime);
            jSONObject.put("CORE_EXIST", thirdAppInfoNew.localCoreVersion);
            i = TbsCoreLoadStat.mLoadErrorCode;
            if (thirdAppInfoNew.localCoreVersion > 0) {
            }
            if (i == -1) {
            }
            TbsDownloadConfig.getInstance(context).uploadDownloadInterruptCodeIfNeeded(context);
            if (QbSdk.getTID() != null) {
            }
            return jSONObject;
        } catch (Exception unused) {
            TbsLog.e("sdkreport", "getPostData exception!");
            return null;
        }
    }
}
