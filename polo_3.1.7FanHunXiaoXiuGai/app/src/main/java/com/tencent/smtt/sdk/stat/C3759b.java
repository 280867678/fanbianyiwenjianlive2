package com.tencent.smtt.sdk.stat;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.flurry.android.Constants;
import com.lzy.okgo.model.HttpHeaders;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.sdk.TbsPVConfig;
import com.tencent.smtt.utils.C3789b;
import com.tencent.smtt.utils.C3813g;
import com.tencent.smtt.utils.C3820m;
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
import p000a.C0000a;

/* renamed from: com.tencent.smtt.sdk.stat.b */
/* loaded from: classes2.dex */
public class C3759b {

    /* renamed from: a */
    public static byte[] f11249a;

    static {
        try {
            f11249a = "65dRa93L".getBytes(EncryptUtil.CHARSET);
        } catch (UnsupportedEncodingException unused) {
        }
    }

    /* renamed from: a */
    public static String m11554a(Context context) {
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
                            String upperCase = Integer.toHexString(digest[i] & Constants.UNKNOWN).toUpperCase();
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
            TbsLog.m11332i(e);
        }
        return null;
    }

    /* renamed from: a */
    public static void m11555a(final C0000a aVar, final Context context) {
        new Thread("HttpUtils") { // from class: com.tencent.smtt.sdk.stat.b.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String str;
                String str2;
                String str3;
                C3789b.m11303b(context, aVar.f4f);
                aVar.f10l = C3789b.m11305b();
                if (Build.VERSION.SDK_INT >= 8) {
                    JSONObject jSONObject = null;
                    if (C3759b.f11249a == null) {
                        try {
                            C3759b.f11249a = "65dRa93L".getBytes(EncryptUtil.CHARSET);
                        } catch (UnsupportedEncodingException unused) {
                            C3759b.f11249a = null;
                            TbsLog.m11336e("sdkreport", "Post failed -- get POST_DATA_KEY failed!");
                        }
                    }
                    if (C3759b.f11249a == null) {
                        TbsLog.m11336e("sdkreport", "Post failed -- POST_DATA_KEY is null!");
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
                        C3820m a = C3820m.m11216a();
                        if (z) {
                            str3 = a.m11214b() + C3813g.m11255a().m11252b();
                        } else {
                            str3 = a.m11210f() + str;
                        }
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setConnectTimeout(20000);
                        if (Build.VERSION.SDK_INT > 13) {
                            httpURLConnection.setRequestProperty("Connection", HttpHeaders.HEAD_VALUE_CONNECTION_CLOSE);
                        }
                        try {
                            jSONObject = C3759b.m11546c(aVar, context);
                        } catch (Exception e) {
                            TbsLog.m11332i(e);
                        }
                        if (jSONObject == null) {
                            TbsLog.m11336e("sdkreport", "post -- jsonData is null!");
                            return;
                        }
                        try {
                            byte[] bytes = jSONObject.toString().getBytes(EncryptUtil.CHARSET);
                            byte[] a2 = z ? C3813g.m11255a().m11254a(bytes) : C3813g.m11253a(bytes, str2);
                            httpURLConnection.setRequestProperty("Content-Type", HttpConstants.ContentType.X_WWW_FORM_URLENCODED);
                            httpURLConnection.setRequestProperty("Content-Length", String.valueOf(a2.length));
                            try {
                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                outputStream.write(a2);
                                outputStream.flush();
                                if (httpURLConnection.getResponseCode() == 200) {
                                    TbsLog.m11334i("sdkreport", "Post successful!");
                                    TbsLog.m11334i("sdkreport", "SIGNATURE is " + jSONObject.getString("SIGNATURE"));
                                    C3759b.m11548b(context, C3759b.m11547b(httpURLConnection, str2, z));
                                    new TbsDownloadUpload(context).clearUploadCode();
                                    return;
                                }
                                TbsLog.m11336e("sdkreport", "Post failed -- not 200 code is " + httpURLConnection.getResponseCode());
                                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                                tbsLogInfo.setErrorCode(126);
                                tbsLogInfo.setFailDetail("" + httpURLConnection.getResponseCode());
                                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                            } catch (Throwable th) {
                                TbsLog.m11336e("sdkreport", "Post failed -- exceptions:" + th.getMessage());
                                TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(context).tbsLogInfo();
                                tbsLogInfo2.setErrorCode(126);
                                tbsLogInfo2.setFailDetail(th);
                                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo2);
                            }
                        } catch (Throwable unused2) {
                        }
                    } catch (IOException e2) {
                        TbsLog.m11336e("sdkreport", "Post failed -- IOException:" + e2);
                    } catch (AssertionError e3) {
                        TbsLog.m11336e("sdkreport", "Post failed -- AssertionError:" + e3);
                    } catch (NoClassDefFoundError e4) {
                        TbsLog.m11336e("sdkreport", "Post failed -- NoClassDefFoundError:" + e4);
                    }
                }
            }
        }.start();
    }

    /* renamed from: a */
    public static void m11552a(Context context, String str, String str2) {
        if ("reset".equals(str) && "true".equals(str2)) {
            QbSdk.reset(context);
        } else if (str.startsWith("rmfile")) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("tbs_status", 0);
                if (!sharedPreferences.getBoolean(str, false)) {
                    File file = new File(str2);
                    if (str2 != null && file.exists()) {
                        TbsLog.m11334i("HttpUtils", "received command,delete" + str2);
                        FileUtil.m11352b(file);
                    }
                    sharedPreferences.edit().putBoolean(str, true).apply();
                }
            } catch (Exception e) {
                TbsLog.m11332i(e);
            }
        } else {
            TbsPVConfig.getInstance(context).putData(str, str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0119, code lost:
        if (r14 != false) goto L_0x011b;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b7 A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:22:0x0073, B:24:0x00b7, B:25:0x00b9, B:27:0x00bd, B:28:0x00c2, B:29:0x00c8, B:31:0x00dc, B:33:0x00e2, B:35:0x00e6, B:37:0x00ec, B:38:0x00ee, B:40:0x00f4, B:42:0x00f8, B:44:0x00fe, B:45:0x0100, B:48:0x010d, B:50:0x0113, B:51:0x0117, B:53:0x011b, B:54:0x011e, B:58:0x0125, B:62:0x012c, B:64:0x0136, B:65:0x013e), top: B:71:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:22:0x0073, B:24:0x00b7, B:25:0x00b9, B:27:0x00bd, B:28:0x00c2, B:29:0x00c8, B:31:0x00dc, B:33:0x00e2, B:35:0x00e6, B:37:0x00ec, B:38:0x00ee, B:40:0x00f4, B:42:0x00f8, B:44:0x00fe, B:45:0x0100, B:48:0x010d, B:50:0x0113, B:51:0x0117, B:53:0x011b, B:54:0x011e, B:58:0x0125, B:62:0x012c, B:64:0x0136, B:65:0x013e), top: B:71:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2 A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:22:0x0073, B:24:0x00b7, B:25:0x00b9, B:27:0x00bd, B:28:0x00c2, B:29:0x00c8, B:31:0x00dc, B:33:0x00e2, B:35:0x00e6, B:37:0x00ec, B:38:0x00ee, B:40:0x00f4, B:42:0x00f8, B:44:0x00fe, B:45:0x0100, B:48:0x010d, B:50:0x0113, B:51:0x0117, B:53:0x011b, B:54:0x011e, B:58:0x0125, B:62:0x012c, B:64:0x0136, B:65:0x013e), top: B:71:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4 A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:22:0x0073, B:24:0x00b7, B:25:0x00b9, B:27:0x00bd, B:28:0x00c2, B:29:0x00c8, B:31:0x00dc, B:33:0x00e2, B:35:0x00e6, B:37:0x00ec, B:38:0x00ee, B:40:0x00f4, B:42:0x00f8, B:44:0x00fe, B:45:0x0100, B:48:0x010d, B:50:0x0113, B:51:0x0117, B:53:0x011b, B:54:0x011e, B:58:0x0125, B:62:0x012c, B:64:0x0136, B:65:0x013e), top: B:71:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0136 A[Catch: all -> 0x0146, TryCatch #1 {all -> 0x0146, blocks: (B:22:0x0073, B:24:0x00b7, B:25:0x00b9, B:27:0x00bd, B:28:0x00c2, B:29:0x00c8, B:31:0x00dc, B:33:0x00e2, B:35:0x00e6, B:37:0x00ec, B:38:0x00ee, B:40:0x00f4, B:42:0x00f8, B:44:0x00fe, B:45:0x0100, B:48:0x010d, B:50:0x0113, B:51:0x0117, B:53:0x011b, B:54:0x011e, B:58:0x0125, B:62:0x012c, B:64:0x0136, B:65:0x013e), top: B:71:0x0073 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m11551a(android.content.Context r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, boolean r11, long r12, boolean r14) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.C3759b.m11551a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, int, boolean, long, boolean):void");
    }

    /* renamed from: b */
    public static String m11547b(HttpURLConnection httpURLConnection, String str, boolean z) {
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
            str2 = z ? new String(C3813g.m11255a().m11248c(byteArrayOutputStream.toByteArray())) : new String(C3813g.m11250b(byteArrayOutputStream.toByteArray(), str));
            try {
                byteArrayOutputStream.close();
            } catch (IOException e4) {
                TbsLog.m11332i(e4);
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e5) {
                    TbsLog.m11332i(e5);
                }
            }
        } catch (Exception e6) {
            e = e6;
            byteArrayOutputStream2 = byteArrayOutputStream;
            TbsLog.m11332i(e);
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (IOException e7) {
                    TbsLog.m11332i(e7);
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e8) {
                    TbsLog.m11332i(e8);
                }
            }
            str2 = "";
            TbsLog.m11334i("HttpUtils", "getResponseFromConnection,response=" + str2 + ";isUseRSA=" + z);
            return str2;
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream2 = byteArrayOutputStream;
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (IOException e9) {
                    TbsLog.m11332i(e9);
                }
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    TbsLog.m11332i(e10);
                }
            }
            throw th;
        }
        TbsLog.m11334i("HttpUtils", "getResponseFromConnection,response=" + str2 + ";isUseRSA=" + z);
        return str2;
    }

    /* renamed from: b */
    public static void m11548b(Context context, String str) {
        try {
            TbsPVConfig.releaseInstance();
            TbsPVConfig.getInstance(context).clear();
            if (!TextUtils.isEmpty(str)) {
                for (String str2 : str.split("\\|")) {
                    try {
                        String[] split = str2.split("=");
                        if (split.length == 2) {
                            m11552a(context, split[0], split[1]);
                        }
                    } catch (Exception e) {
                        TbsLog.m11332i(e);
                    }
                }
                TbsPVConfig.getInstance(context).commit();
            }
        } catch (Exception e2) {
            TbsLog.m11332i(e2);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:2|45|3|4|(16:11|(1:13)(1:15)|14|17|18|(1:20)(1:21)|22|23|(1:25)(1:26)|27|(1:29)|30|47|31|(4:33|34|(1:36)(2:38|(1:40))|37)|41)|16|14|17|18|(0)(0)|22|23|(0)(0)|27|(0)|30|47|31|(0)|41|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ea A[Catch: Exception -> 0x0162, TRY_ENTER, TryCatch #0 {Exception -> 0x0162, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:20:0x00ea, B:21:0x00f2, B:22:0x0102, B:25:0x0118, B:26:0x0124, B:29:0x012a, B:30:0x012f), top: B:45:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f2 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:20:0x00ea, B:21:0x00f2, B:22:0x0102, B:25:0x0118, B:26:0x0124, B:29:0x012a, B:30:0x012f), top: B:45:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0118 A[Catch: Exception -> 0x0162, TRY_ENTER, TryCatch #0 {Exception -> 0x0162, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:20:0x00ea, B:21:0x00f2, B:22:0x0102, B:25:0x0118, B:26:0x0124, B:29:0x012a, B:30:0x012f), top: B:45:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0124 A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:20:0x00ea, B:21:0x00f2, B:22:0x0102, B:25:0x0118, B:26:0x0124, B:29:0x012a, B:30:0x012f), top: B:45:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x012a A[Catch: Exception -> 0x0162, TryCatch #0 {Exception -> 0x0162, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:20:0x00ea, B:21:0x00f2, B:22:0x0102, B:25:0x0118, B:26:0x0124, B:29:0x012a, B:30:0x012f), top: B:45:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013c A[Catch: Exception -> 0x0161, TRY_LEAVE, TryCatch #1 {Exception -> 0x0161, blocks: (B:31:0x0136, B:33:0x013c, B:36:0x0149, B:37:0x014d, B:38:0x0154, B:40:0x015c), top: B:47:0x0136 }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject m11546c(p000a.C0000a r12, android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.C3759b.m11546c(a.a, android.content.Context):org.json.JSONObject");
    }
}
