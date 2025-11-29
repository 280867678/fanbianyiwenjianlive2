package com.tencent.smtt.sdk.stat;

import MTT.ThirdAppInfoNew;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.sdk.TbsPVConfig;
import com.tencent.smtt.utils.C4876b;
import com.tencent.smtt.utils.C4900g;
import com.tencent.smtt.utils.C4907m;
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
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.stat.b */
/* loaded from: classes2.dex */
public class C4848b {

    /* renamed from: a */
    public static byte[] f33623a;

    static {
        try {
            f33623a = "65dRa93L".getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
        }
    }

    /* renamed from: a */
    public static String m7816a(Context context) {
        try {
            byte[] byteArray = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray();
            if (byteArray != null) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                messageDigest.update(byteArray);
                byte[] digest = messageDigest.digest();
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
            e.printStackTrace();
        }
        return null;
    }

    /* renamed from: a */
    public static void m7817a(final ThirdAppInfoNew thirdAppInfoNew, final Context context) {
        new Thread("HttpUtils") { // from class: com.tencent.smtt.sdk.stat.b.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String str;
                String str2;
                String str3;
                C4876b.m7581b(context, thirdAppInfoNew.sGuid);
                thirdAppInfoNew.sCpu = C4876b.m7593a();
                if (Build.VERSION.SDK_INT >= 8) {
                    JSONObject jSONObject = null;
                    if (C4848b.f33623a == null) {
                        try {
                            C4848b.f33623a = "65dRa93L".getBytes("utf-8");
                        } catch (UnsupportedEncodingException unused) {
                            C4848b.f33623a = null;
                            TbsLog.m7614e("sdkreport", "Post failed -- get POST_DATA_KEY failed!");
                        }
                    }
                    if (C4848b.f33623a == null) {
                        TbsLog.m7614e("sdkreport", "Post failed -- POST_DATA_KEY is null!");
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
                        C4907m a = C4907m.m7497a();
                        if (z) {
                            str3 = a.m7495b() + C4900g.m7536a().m7533b();
                        } else {
                            str3 = a.m7491f() + str;
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setConnectTimeout(20000);
                        if (Build.VERSION.SDK_INT > 13) {
                            httpURLConnection.setRequestProperty("Connection", "close");
                        }
                        try {
                            jSONObject = C4848b.m7808c(thirdAppInfoNew, context);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (jSONObject == null) {
                            TbsLog.m7614e("sdkreport", "post -- jsonData is null!");
                            return;
                        }
                        try {
                            byte[] bytes = jSONObject.toString().getBytes("utf-8");
                            byte[] a2 = z ? C4900g.m7536a().m7535a(bytes) : C4900g.m7534a(bytes, str2);
                            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            httpURLConnection.setRequestProperty("Content-Length", String.valueOf(a2.length));
                            try {
                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                outputStream.write(a2);
                                outputStream.flush();
                                if (httpURLConnection.getResponseCode() == 200) {
                                    TbsLog.m7612i("sdkreport", "Post successful!");
                                    TbsLog.m7612i("sdkreport", "SIGNATURE is " + jSONObject.getString("SIGNATURE"));
                                    C4848b.m7810b(context, C4848b.m7809b(httpURLConnection, str2, z));
                                    new TbsDownloadUpload(context).clearUploadCode();
                                    return;
                                }
                                TbsLog.m7614e("sdkreport", "Post failed -- not 200 code is " + httpURLConnection.getResponseCode());
                                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                                tbsLogInfo.setErrorCode(126);
                                tbsLogInfo.setFailDetail("" + httpURLConnection.getResponseCode());
                                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                            } catch (Throwable th) {
                                TbsLog.m7614e("sdkreport", "Post failed -- exceptions:" + th.getMessage());
                                TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(context).tbsLogInfo();
                                tbsLogInfo2.setErrorCode(126);
                                tbsLogInfo2.setFailDetail(th);
                                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo2);
                            }
                        } catch (Throwable unused2) {
                        }
                    } catch (IOException e2) {
                        TbsLog.m7614e("sdkreport", "Post failed -- IOException:" + e2);
                    } catch (AssertionError e3) {
                        TbsLog.m7614e("sdkreport", "Post failed -- AssertionError:" + e3);
                    } catch (NoClassDefFoundError e4) {
                        TbsLog.m7614e("sdkreport", "Post failed -- NoClassDefFoundError:" + e4);
                    }
                }
            }
        }.start();
    }

    /* renamed from: a */
    public static void m7814a(Context context, String str, String str2) {
        if ("reset".equals(str) && "true".equals(str2)) {
            QbSdk.reset(context);
        } else if (str.startsWith("rmfile")) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("tbs_status", 0);
                if (!sharedPreferences.getBoolean(str, false)) {
                    File file = new File(str2);
                    if (str2 != null && file.exists()) {
                        TbsLog.m7612i("HttpUtils", "received command,delete" + str2);
                        FileUtil.m7630b(file);
                    }
                    sharedPreferences.edit().putBoolean(str, true).apply();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            TbsPVConfig.getInstance(context).putData(str, str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x011b, code lost:
        if (r14 != false) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b9 A[Catch: Throwable -> 0x0148, TryCatch #2 {Throwable -> 0x0148, blocks: (B:22:0x0075, B:24:0x00b9, B:25:0x00bb, B:27:0x00bf, B:28:0x00c4, B:29:0x00ca, B:31:0x00de, B:33:0x00e4, B:35:0x00e8, B:37:0x00ee, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:44:0x0100, B:45:0x0102, B:48:0x010f, B:50:0x0115, B:51:0x0119, B:53:0x011d, B:54:0x0120, B:58:0x0127, B:62:0x012e, B:64:0x0138, B:65:0x0140), top: B:73:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bf A[Catch: Throwable -> 0x0148, TryCatch #2 {Throwable -> 0x0148, blocks: (B:22:0x0075, B:24:0x00b9, B:25:0x00bb, B:27:0x00bf, B:28:0x00c4, B:29:0x00ca, B:31:0x00de, B:33:0x00e4, B:35:0x00e8, B:37:0x00ee, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:44:0x0100, B:45:0x0102, B:48:0x010f, B:50:0x0115, B:51:0x0119, B:53:0x011d, B:54:0x0120, B:58:0x0127, B:62:0x012e, B:64:0x0138, B:65:0x0140), top: B:73:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4 A[Catch: Throwable -> 0x0148, TryCatch #2 {Throwable -> 0x0148, blocks: (B:22:0x0075, B:24:0x00b9, B:25:0x00bb, B:27:0x00bf, B:28:0x00c4, B:29:0x00ca, B:31:0x00de, B:33:0x00e4, B:35:0x00e8, B:37:0x00ee, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:44:0x0100, B:45:0x0102, B:48:0x010f, B:50:0x0115, B:51:0x0119, B:53:0x011d, B:54:0x0120, B:58:0x0127, B:62:0x012e, B:64:0x0138, B:65:0x0140), top: B:73:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f6 A[Catch: Throwable -> 0x0148, TryCatch #2 {Throwable -> 0x0148, blocks: (B:22:0x0075, B:24:0x00b9, B:25:0x00bb, B:27:0x00bf, B:28:0x00c4, B:29:0x00ca, B:31:0x00de, B:33:0x00e4, B:35:0x00e8, B:37:0x00ee, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:44:0x0100, B:45:0x0102, B:48:0x010f, B:50:0x0115, B:51:0x0119, B:53:0x011d, B:54:0x0120, B:58:0x0127, B:62:0x012e, B:64:0x0138, B:65:0x0140), top: B:73:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0138 A[Catch: Throwable -> 0x0148, TryCatch #2 {Throwable -> 0x0148, blocks: (B:22:0x0075, B:24:0x00b9, B:25:0x00bb, B:27:0x00bf, B:28:0x00c4, B:29:0x00ca, B:31:0x00de, B:33:0x00e4, B:35:0x00e8, B:37:0x00ee, B:38:0x00f0, B:40:0x00f6, B:42:0x00fa, B:44:0x0100, B:45:0x0102, B:48:0x010f, B:50:0x0115, B:51:0x0119, B:53:0x011d, B:54:0x0120, B:58:0x0127, B:62:0x012e, B:64:0x0138, B:65:0x0140), top: B:73:0x0075 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m7813a(android.content.Context r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, boolean r11, long r12, boolean r14) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.C4848b.m7813a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, int, boolean, long, boolean):void");
    }

    /* renamed from: b */
    public static String m7809b(HttpURLConnection httpURLConnection, String str, boolean z) {
        Throwable th;
        InputStream inputStream;
        String str2;
        Exception e;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            InputStream inputStream2 = httpURLConnection.getInputStream();
            String contentEncoding = httpURLConnection.getContentEncoding();
            inputStream = (contentEncoding == null || !contentEncoding.equalsIgnoreCase("gzip")) ? (contentEncoding == null || !contentEncoding.equalsIgnoreCase("deflate")) ? inputStream2 : new InflaterInputStream(inputStream2, new Inflater(true)) : new GZIPInputStream(inputStream2);
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
        try {
            byte[] bArr = new byte[128];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            str2 = z ? new String(C4900g.m7536a().m7529c(byteArrayOutputStream.toByteArray())) : new String(C4900g.m7531b(byteArrayOutputStream.toByteArray(), str));
            try {
                byteArrayOutputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
        } catch (Exception e6) {
            e = e6;
            byteArrayOutputStream2 = byteArrayOutputStream;
            e.printStackTrace();
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
            str2 = "";
            TbsLog.m7612i("HttpUtils", "getResponseFromConnection,response=" + str2 + ";isUseRSA=" + z);
            return str2;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream2 = byteArrayOutputStream;
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            throw th;
        }
        TbsLog.m7612i("HttpUtils", "getResponseFromConnection,response=" + str2 + ";isUseRSA=" + z);
        return str2;
    }

    /* renamed from: b */
    public static void m7810b(Context context, String str) {
        try {
            TbsPVConfig.releaseInstance();
            TbsPVConfig.getInstance(context).clear();
            if (!TextUtils.isEmpty(str)) {
                for (String str2 : str.split("\\|")) {
                    try {
                        String[] split = str2.split("=");
                        if (split.length == 2) {
                            m7814a(context, split[0], split[1]);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                TbsPVConfig.getInstance(context).commit();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:2|47|3|4|(13:11|(1:13)(1:15)|14|17|18|(1:20)(1:21)|22|(5:24|25|(1:27)(1:28)|29|(1:31))|32|49|33|(4:35|36|(1:38)(2:40|(1:42))|39)|43)|16|14|17|18|(0)(0)|22|(0)|32|49|33|(0)|43|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ea A[Catch: Exception -> 0x0166, TRY_ENTER, TryCatch #0 {Exception -> 0x0166, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:20:0x00ea, B:21:0x00f2, B:22:0x0102, B:24:0x0106, B:27:0x011c, B:28:0x0128, B:31:0x012e, B:32:0x0133), top: B:47:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f2 A[Catch: Exception -> 0x0166, TryCatch #0 {Exception -> 0x0166, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:20:0x00ea, B:21:0x00f2, B:22:0x0102, B:24:0x0106, B:27:0x011c, B:28:0x0128, B:31:0x012e, B:32:0x0133), top: B:47:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0106 A[Catch: Exception -> 0x0166, TRY_LEAVE, TryCatch #0 {Exception -> 0x0166, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:20:0x00ea, B:21:0x00f2, B:22:0x0102, B:24:0x0106, B:27:0x011c, B:28:0x0128, B:31:0x012e, B:32:0x0133), top: B:47:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0140 A[Catch: Exception -> 0x0165, TRY_LEAVE, TryCatch #1 {Exception -> 0x0165, blocks: (B:33:0x013a, B:35:0x0140, B:38:0x014d, B:39:0x0151, B:40:0x0158, B:42:0x0160), top: B:49:0x013a }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject m7808c(MTT.ThirdAppInfoNew r12, android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.C4848b.m7808c(MTT.ThirdAppInfoNew, android.content.Context):org.json.JSONObject");
    }
}
