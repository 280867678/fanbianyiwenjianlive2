package com.tencent.smtt.sdk.stat;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.FlacStreamMetadata;
import com.google.android.exoplayer2.util.OooO0o;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsDownloadUpload;
import com.tencent.smtt.sdk.TbsDownloader;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.sdk.TbsPVConfig;
import com.tencent.smtt.utils.C2674b;
import com.tencent.smtt.utils.C2703g;
import com.tencent.smtt.utils.C2708k;
import com.tencent.smtt.utils.C2712n;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;
import org.json.JSONObject;

/* renamed from: com.tencent.smtt.sdk.stat.b */
/* loaded from: classes4.dex */
public class C2642b {

    /* renamed from: a */
    public static byte[] f1818a;

    /* renamed from: b */
    public static OooO0o f1819b;

    static {
        try {
            f1818a = "65dRa93L".getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m447a(android.content.Context r4) {
        /*
            r0 = 0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> La3
            r1.<init>()     // Catch: java.lang.Throwable -> La3
            boolean r0 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r4)     // Catch: java.lang.Throwable -> La2
            if (r0 != 0) goto L3e
            boolean r0 = com.tencent.smtt.utils.C2717q.m46b(r4)     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L3e
            r0 = 32
            int r0 = com.tencent.smtt.sdk.TbsShareManager.getTbsStableCoreVersion(r4, r0)     // Catch: java.lang.Throwable -> La2
            java.lang.String r2 = "stableCore32"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> La2
            if (r0 > 0) goto L28
            java.lang.String r0 = "stableCoreErrorReason32"
            java.lang.String r2 = com.tencent.smtt.sdk.TbsShareManager.getStableCoreZeroReason()     // Catch: java.lang.Throwable -> La2
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> La2
        L28:
            r0 = 64
            int r0 = com.tencent.smtt.sdk.TbsShareManager.getTbsStableCoreVersion(r4, r0)     // Catch: java.lang.Throwable -> La2
            java.lang.String r2 = "stableCore64"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> La2
            if (r0 > 0) goto L3e
            java.lang.String r0 = "stableCoreErrorReason64"
            java.lang.String r2 = com.tencent.smtt.sdk.TbsShareManager.getStableCoreZeroReason()     // Catch: java.lang.Throwable -> La2
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> La2
        L3e:
            boolean r0 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r4)     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L61
            boolean r0 = com.tencent.smtt.utils.C2717q.m42c(r4)     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L61
            java.lang.String r0 = com.tencent.smtt.utils.C2717q.m47b()     // Catch: java.lang.Throwable -> La2
            java.lang.String r2 = ","
            java.lang.String r3 = "-"
            java.lang.String r0 = r0.replace(r2, r3)     // Catch: java.lang.Throwable -> La2
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> La2
            if (r2 != 0) goto L61
            java.lang.String r2 = "coreUpdate"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> La2
        L61:
            com.tencent.smtt.utils.C2717q.m43c()     // Catch: java.lang.Throwable -> La2
            boolean r0 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r4)     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L7f
            boolean r0 = com.tencent.smtt.utils.C2717q.m35i(r4)     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L7f
            java.lang.String r0 = com.tencent.smtt.utils.C2717q.m41d()     // Catch: java.lang.Throwable -> La2
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> La2
            if (r2 != 0) goto L7f
            java.lang.String r2 = "destroyCode"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> La2
        L7f:
            boolean r0 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r4)     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto La4
            boolean r0 = com.tencent.smtt.utils.C2717q.m36h(r4)     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto La4
            java.lang.String r0 = com.tencent.smtt.utils.C2717q.m34j(r4)     // Catch: java.lang.Throwable -> La2
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> La2
            if (r2 != 0) goto La4
            java.lang.String r2 = "coreSource"
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> La2
            int r4 = com.tencent.smtt.sdk.QbSdk.getTbsVersion(r4)     // Catch: java.lang.Throwable -> La2
            com.tencent.smtt.utils.C2717q.m52a(r4)     // Catch: java.lang.Throwable -> La2
            goto La4
        La2:
            r0 = r1
        La3:
            r1 = r0
        La4:
            if (r1 != 0) goto La9
            java.lang.String r4 = ""
            goto Lad
        La9:
            java.lang.String r4 = r1.toString()
        Lad:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.C2642b.m447a(android.content.Context):java.lang.String");
    }

    /* renamed from: a */
    public static void m445a(Context context, String str, String str2) {
        if (f1819b == null) {
            OooO0o oooO0o = new OooO0o();
            oooO0o.OooO0Oo = context.getApplicationContext().getApplicationInfo().packageName;
            C2712n.m80a(context);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
            oooO0o.OooO0o0 = simpleDateFormat.format(Calendar.getInstance().getTime());
            oooO0o.OooOOO0 = C2674b.m177e(context);
            String a = C2674b.m188a(context, TbsDownloader.TBS_METADATA);
            if (!TextUtils.isEmpty(a)) {
                oooO0o.OooOO0o = a;
            }
            oooO0o.OooO0oo = "";
            oooO0o.OooO0o = C2708k.m100a(context, "" + QbSdk.getTbsVersion(context));
            oooO0o.OooO0oO = "";
            String j = C2674b.m172j(context);
            String h = C2674b.m174h(context);
            String i = C2674b.m173i(context);
            String k = C2674b.m171k(context);
            if (h != null && !"".equals(h)) {
                oooO0o.OooO = h;
            }
            if (i != null && !"".equals(i)) {
                oooO0o.OooOO0 = i;
            }
            if (!TextUtils.isEmpty(k)) {
                oooO0o.OooOOoo = k;
            }
            if (j != null && !"".equals(j)) {
                oooO0o.OooOO0O = j;
            }
            oooO0o.OooOOOO = 0L;
            if (QbSdk.getTbsVersion(context) > 0) {
                oooO0o.OooOOOo = 1;
            } else {
                oooO0o.OooOOOo = 0;
                oooO0o.OooOo0 = QbSdk.getTbsVersion(context);
            }
            oooO0o.OooOOo0 = context.getApplicationInfo().packageName;
            oooO0o.OooOOo = m440b(context);
            f1819b = oooO0o;
        }
        m442a(f1819b, context, str, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x013e, code lost:
        if (r19 != false) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba A[Catch: all -> 0x0174, TryCatch #1 {all -> 0x0174, blocks: (B:22:0x0076, B:24:0x00ba, B:25:0x00bc, B:27:0x00c1, B:28:0x00c5, B:29:0x00cb, B:31:0x0100, B:33:0x0106, B:35:0x010a, B:37:0x0110, B:38:0x0112, B:40:0x0118, B:42:0x011c, B:44:0x0122, B:45:0x0124, B:48:0x0132, B:50:0x0138, B:51:0x013c, B:53:0x0140, B:54:0x0143, B:57:0x0149, B:61:0x0150, B:63:0x015a, B:64:0x0164), top: B:70:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1 A[Catch: all -> 0x0174, TryCatch #1 {all -> 0x0174, blocks: (B:22:0x0076, B:24:0x00ba, B:25:0x00bc, B:27:0x00c1, B:28:0x00c5, B:29:0x00cb, B:31:0x0100, B:33:0x0106, B:35:0x010a, B:37:0x0110, B:38:0x0112, B:40:0x0118, B:42:0x011c, B:44:0x0122, B:45:0x0124, B:48:0x0132, B:50:0x0138, B:51:0x013c, B:53:0x0140, B:54:0x0143, B:57:0x0149, B:61:0x0150, B:63:0x015a, B:64:0x0164), top: B:70:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5 A[Catch: all -> 0x0174, TryCatch #1 {all -> 0x0174, blocks: (B:22:0x0076, B:24:0x00ba, B:25:0x00bc, B:27:0x00c1, B:28:0x00c5, B:29:0x00cb, B:31:0x0100, B:33:0x0106, B:35:0x010a, B:37:0x0110, B:38:0x0112, B:40:0x0118, B:42:0x011c, B:44:0x0122, B:45:0x0124, B:48:0x0132, B:50:0x0138, B:51:0x013c, B:53:0x0140, B:54:0x0143, B:57:0x0149, B:61:0x0150, B:63:0x015a, B:64:0x0164), top: B:70:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0118 A[Catch: all -> 0x0174, TryCatch #1 {all -> 0x0174, blocks: (B:22:0x0076, B:24:0x00ba, B:25:0x00bc, B:27:0x00c1, B:28:0x00c5, B:29:0x00cb, B:31:0x0100, B:33:0x0106, B:35:0x010a, B:37:0x0110, B:38:0x0112, B:40:0x0118, B:42:0x011c, B:44:0x0122, B:45:0x0124, B:48:0x0132, B:50:0x0138, B:51:0x013c, B:53:0x0140, B:54:0x0143, B:57:0x0149, B:61:0x0150, B:63:0x015a, B:64:0x0164), top: B:70:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015a A[Catch: all -> 0x0174, TryCatch #1 {all -> 0x0174, blocks: (B:22:0x0076, B:24:0x00ba, B:25:0x00bc, B:27:0x00c1, B:28:0x00c5, B:29:0x00cb, B:31:0x0100, B:33:0x0106, B:35:0x010a, B:37:0x0110, B:38:0x0112, B:40:0x0118, B:42:0x011c, B:44:0x0122, B:45:0x0124, B:48:0x0132, B:50:0x0138, B:51:0x013c, B:53:0x0140, B:54:0x0143, B:57:0x0149, B:61:0x0150, B:63:0x015a, B:64:0x0164), top: B:70:0x0076 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m444a(android.content.Context r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, int r15, boolean r16, long r17, boolean r19) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.C2642b.m444a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, int, boolean, long, boolean):void");
    }

    /* renamed from: a */
    public static void m443a(OooO0o oooO0o, Context context) {
        m442a(oooO0o, context, null, null);
    }

    /* renamed from: a */
    public static void m442a(final OooO0o oooO0o, final Context context, final String str, final String str2) {
        new Thread("HttpUtils") { // from class: com.tencent.smtt.sdk.stat.b.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String str3;
                String str4;
                String str5;
                String str6;
                C2674b.m180b(context, oooO0o.OooO0oo);
                oooO0o.OooOOO = C2674b.m191a();
                if (Build.VERSION.SDK_INT >= 8) {
                    JSONObject jSONObject = null;
                    if (C2642b.f1818a == null) {
                        try {
                            C2642b.f1818a = "65dRa93L".getBytes("utf-8");
                        } catch (UnsupportedEncodingException unused) {
                            C2642b.f1818a = null;
                            TbsLog.m218e("sdkreport", "Post failed -- get POST_DATA_KEY failed!");
                        }
                    }
                    if (C2642b.f1818a == null) {
                        TbsLog.m218e("sdkreport", "Post failed -- POST_DATA_KEY is null!");
                        return;
                    }
                    String string = TbsDownloadConfig.getInstance(context).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DESkEY_TOKEN, "");
                    if (!TextUtils.isEmpty(string)) {
                        str3 = string.substring(0, string.indexOf("&"));
                        str4 = string.substring(string.indexOf("&") + 1, string.length());
                    } else {
                        str4 = "";
                        str3 = str4;
                    }
                    boolean z = TextUtils.isEmpty(str3) || str3.length() != 96 || TextUtils.isEmpty(str4) || str4.length() != 24;
                    try {
                        C2712n a = C2712n.m81a();
                        if (z) {
                            str5 = a.m79b() + C2703g.m129a().m126b();
                        } else {
                            str5 = a.m72i() + str3;
                        }
                        TbsLog.m215i("sdkreport", "Post post_url is " + str5);
                        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str5).openConnection();
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setConnectTimeout(20000);
                        if (Build.VERSION.SDK_INT > 13) {
                            httpURLConnection.setRequestProperty("Connection", "close");
                        }
                        try {
                            jSONObject = C2642b.m435c(oooO0o, context);
                        } catch (Exception e) {
                            TbsLog.m212i(e);
                        }
                        if (jSONObject == null) {
                            TbsLog.m218e("sdkreport", "post -- jsonData is null!");
                            return;
                        }
                        try {
                            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                                try {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put(str, str2);
                                    str6 = jSONObject2.toString();
                                } catch (Throwable unused2) {
                                    str6 = "";
                                }
                                jSONObject.put("EXT_INFO", str6);
                                jSONObject.put("PV", 0);
                            }
                        } catch (Exception e2) {
                            TbsLog.m212i(e2);
                        }
                        try {
                            TbsLog.m215i("sdkreport", "Post jsonData.toString() is " + jSONObject.toString());
                            byte[] bytes = jSONObject.toString().getBytes("utf-8");
                            byte[] a2 = z ? C2703g.m129a().m128a(bytes) : C2703g.m127a(bytes, str4);
                            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            httpURLConnection.setRequestProperty("Content-Length", String.valueOf(a2.length));
                            try {
                                OutputStream outputStream = httpURLConnection.getOutputStream();
                                outputStream.write(a2);
                                outputStream.flush();
                                if (httpURLConnection.getResponseCode() == 200) {
                                    TbsLog.m215i("sdkreport", "Post successful!");
                                    TbsLog.m215i("sdkreport", "SIGNATURE is " + jSONObject.getString("SIGNATURE"));
                                    C2642b.m439b(context, C2642b.m436b(httpURLConnection, str4, z));
                                    new TbsDownloadUpload(context).clearUploadCode();
                                    return;
                                }
                                TbsLog.m218e("sdkreport", "Post failed -- not 200 code is " + httpURLConnection.getResponseCode());
                                TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(context).tbsLogInfo();
                                tbsLogInfo.setErrorCode(126);
                                tbsLogInfo.setFailDetail("" + httpURLConnection.getResponseCode());
                                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo);
                            } catch (Throwable th) {
                                TbsLog.m218e("sdkreport", "Post failed -- exceptions:" + th.getMessage());
                                TbsLogReport.TbsLogInfo tbsLogInfo2 = TbsLogReport.getInstance(context).tbsLogInfo();
                                tbsLogInfo2.setErrorCode(126);
                                tbsLogInfo2.setFailDetail(th);
                                TbsLogReport.getInstance(context).eventReport(TbsLogReport.EventType.TYPE_DOWNLOAD, tbsLogInfo2);
                            }
                        } catch (Throwable unused3) {
                        }
                    } catch (IOException e3) {
                        TbsLog.m218e("sdkreport", "Post failed -- IOException:" + e3);
                    } catch (AssertionError e4) {
                        TbsLog.m218e("sdkreport", "Post failed -- AssertionError:" + e4);
                    } catch (NoClassDefFoundError e5) {
                        TbsLog.m218e("sdkreport", "Post failed -- NoClassDefFoundError:" + e5);
                    }
                }
            }
        }.start();
    }

    /* renamed from: b */
    public static String m440b(Context context) {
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
            TbsLog.m212i(e);
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:2|(2:61|3)|(13:(1:12)|73|13|14|77|15|(2:16|(1:18)(1:78))|(1:20)(2:21|22)|71|23|(2:65|27)|49|50)(1:7)|8|73|13|14|77|15|(3:16|(0)(0)|18)|(0)(0)|71|23|(0)|49|50|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
        com.tencent.smtt.utils.TbsLog.m212i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007a, code lost:
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
        r0 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007f, code lost:
        r0 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
        r4 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0089, code lost:
        com.tencent.smtt.utils.TbsLog.m212i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008c, code lost:
        if (r0 != null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0092, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0093, code lost:
        com.tencent.smtt.utils.TbsLog.m212i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
        if (r1 != null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0098, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009c, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009d, code lost:
        com.tencent.smtt.utils.TbsLog.m212i(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a0, code lost:
        r5 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c2, code lost:
        if (r0 != 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c4, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c8, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c9, code lost:
        com.tencent.smtt.utils.TbsLog.m212i(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cc, code lost:
        if (r1 != null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ce, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d2, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d3, code lost:
        com.tencent.smtt.utils.TbsLog.m212i(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d6, code lost:
        throw r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040 A[Catch: all -> 0x007a, Exception -> 0x007e, LOOP:0: B:16:0x0039->B:18:0x0040, LOOP_END, TryCatch #12 {Exception -> 0x007e, all -> 0x007a, blocks: (B:15:0x0037, B:16:0x0039, B:18:0x0040, B:20:0x0047, B:21:0x0059), top: B:77:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0047 A[Catch: all -> 0x007a, Exception -> 0x007e, TryCatch #12 {Exception -> 0x007e, all -> 0x007a, blocks: (B:15:0x0037, B:16:0x0039, B:18:0x0040, B:20:0x0047, B:21:0x0059), top: B:77:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[Catch: all -> 0x007a, Exception -> 0x007e, TRY_LEAVE, TryCatch #12 {Exception -> 0x007e, all -> 0x007a, blocks: (B:15:0x0037, B:16:0x0039, B:18:0x0040, B:20:0x0047, B:21:0x0059), top: B:77:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0045 A[EDGE_INSN: B:78:0x0045->B:19:0x0045 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.StringBuilder] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m436b(java.net.HttpURLConnection r4, java.lang.String r5, boolean r6) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.C2642b.m436b(java.net.HttpURLConnection, java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: b */
    public static void m439b(Context context, String str) {
        try {
            TbsPVConfig.releaseInstance();
            TbsPVConfig.getInstance(context).clear();
            if (!TextUtils.isEmpty(str)) {
                for (String str2 : str.split("\\|")) {
                    try {
                        String[] split = str2.split(FlacStreamMetadata.SEPARATOR);
                        if (split.length == 2) {
                            m438b(context, split[0], split[1]);
                        }
                    } catch (Exception e) {
                        TbsLog.m212i(e);
                    }
                }
                TbsPVConfig.getInstance(context).commit();
            }
        } catch (Exception e2) {
            TbsLog.m212i(e2);
        }
    }

    /* renamed from: b */
    public static void m438b(Context context, String str, String str2) {
        if ("reset".equals(str) && "true".equals(str2)) {
            QbSdk.reset(context);
        } else if (str.startsWith("rmfile")) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("tbs_status", 0);
                if (!sharedPreferences.getBoolean(str, false)) {
                    File file = new File(str2);
                    if (str2 != null && file.exists()) {
                        TbsLog.m215i("HttpUtils", "received command,delete" + str2);
                        FileUtil.m235b(file);
                    }
                    sharedPreferences.edit().putBoolean(str, true).apply();
                }
            } catch (Exception e) {
                TbsLog.m212i(e);
            }
        } else {
            TbsPVConfig.getInstance(context).putData(str, str2);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:2|50|3|4|(18:11|(1:13)(1:15)|14|17|(1:19)|20|21|(2:23|(1:25))(1:26)|27|28|(1:30)(1:31)|32|(1:34)|35|52|36|(4:38|39|(1:41)(2:43|(1:45))|42)|46)|16|14|17|(0)|20|21|(0)(0)|27|28|(0)(0)|32|(0)|35|52|36|(0)|46|(1:(0))) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f3 A[Catch: Exception -> 0x0197, TryCatch #0 {Exception -> 0x0197, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:19:0x00f3, B:20:0x00f8, B:23:0x010d, B:25:0x011f, B:26:0x0127, B:27:0x0137, B:30:0x014d, B:31:0x0159, B:34:0x015f, B:35:0x0164), top: B:50:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010d A[Catch: Exception -> 0x0197, TRY_ENTER, TryCatch #0 {Exception -> 0x0197, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:19:0x00f3, B:20:0x00f8, B:23:0x010d, B:25:0x011f, B:26:0x0127, B:27:0x0137, B:30:0x014d, B:31:0x0159, B:34:0x015f, B:35:0x0164), top: B:50:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0127 A[Catch: Exception -> 0x0197, TryCatch #0 {Exception -> 0x0197, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:19:0x00f3, B:20:0x00f8, B:23:0x010d, B:25:0x011f, B:26:0x0127, B:27:0x0137, B:30:0x014d, B:31:0x0159, B:34:0x015f, B:35:0x0164), top: B:50:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x014d A[Catch: Exception -> 0x0197, TRY_ENTER, TryCatch #0 {Exception -> 0x0197, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:19:0x00f3, B:20:0x00f8, B:23:0x010d, B:25:0x011f, B:26:0x0127, B:27:0x0137, B:30:0x014d, B:31:0x0159, B:34:0x015f, B:35:0x0164), top: B:50:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0159 A[Catch: Exception -> 0x0197, TryCatch #0 {Exception -> 0x0197, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:19:0x00f3, B:20:0x00f8, B:23:0x010d, B:25:0x011f, B:26:0x0127, B:27:0x0137, B:30:0x014d, B:31:0x0159, B:34:0x015f, B:35:0x0164), top: B:50:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x015f A[Catch: Exception -> 0x0197, TryCatch #0 {Exception -> 0x0197, blocks: (B:3:0x0006, B:6:0x0079, B:8:0x0081, B:11:0x008c, B:14:0x0092, B:15:0x0096, B:16:0x0099, B:17:0x00d5, B:19:0x00f3, B:20:0x00f8, B:23:0x010d, B:25:0x011f, B:26:0x0127, B:27:0x0137, B:30:0x014d, B:31:0x0159, B:34:0x015f, B:35:0x0164), top: B:50:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0171 A[Catch: Exception -> 0x0196, TRY_LEAVE, TryCatch #1 {Exception -> 0x0196, blocks: (B:36:0x016b, B:38:0x0171, B:41:0x017e, B:42:0x0182, B:43:0x0189, B:45:0x0191), top: B:52:0x016b }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject m435c(com.google.android.exoplayer2.util.OooO0o r12, android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.C2642b.m435c(com.google.android.exoplayer2.util.OooO0o, android.content.Context):org.json.JSONObject");
    }
}
