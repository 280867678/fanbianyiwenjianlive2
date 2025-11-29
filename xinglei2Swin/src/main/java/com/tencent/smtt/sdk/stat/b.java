package com.tencent.smtt.sdk.stat;

import MTT.ThirdAppInfoNew;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsPVConfig;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.g;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.eclipse.jetty.http.HttpHeaderValues;

public class b {
    public static byte[] a;

    static {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "65dRa93L";	 Catch:{ UnsupportedEncodingException -> 0x000a }
        r1 = "utf-8";	 Catch:{ UnsupportedEncodingException -> 0x000a }
        r0 = r0.getBytes(r1);	 Catch:{ UnsupportedEncodingException -> 0x000a }
        a = r0;	 Catch:{ UnsupportedEncodingException -> 0x000a }
    L_0x000a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.b.<clinit>():void");
    }

    private static String a(Context context) {
        try {
            byte[] toByteArray = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray();
            if (toByteArray != null) {
                MessageDigest instance = MessageDigest.getInstance(McElieceCCA2KeyGenParameterSpec.SHA1);
                instance.update(toByteArray);
                toByteArray = instance.digest();
                if (toByteArray != null) {
                    StringBuilder stringBuilder = new StringBuilder("");
                    if (toByteArray != null) {
                        if (toByteArray.length > 0) {
                            for (int i = 0; i < toByteArray.length; i++) {
                                String toUpperCase = Integer.toHexString(toByteArray[i] & 255).toUpperCase();
                                if (i > 0) {
                                    stringBuilder.append(":");
                                }
                                if (toUpperCase.length() < 2) {
                                    stringBuilder.append(0);
                                }
                                stringBuilder.append(toUpperCase);
                            }
                            return stringBuilder.toString();
                        }
                    }
                    return null;
                }
            }
        } catch (Throwable e) {
            TbsLog.i(e);
        }
        return null;
    }

    public static void a(final ThirdAppInfoNew thirdAppInfoNew, final Context context) {
        new Thread("HttpUtils") {
            public void run() {
                /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
                /*
                r11 = this;
                r0 = r3;
                r1 = r2;
                r1 = r1.sGuid;
                com.tencent.smtt.utils.b.b(r0, r1);
                r0 = r2;
                r1 = com.tencent.smtt.utils.b.b();
                r0.sCpu = r1;
                r0 = android.os.Build.VERSION.SDK_INT;
                r1 = 8;
                if (r0 >= r1) goto L_0x0018;
            L_0x0017:
                return;
            L_0x0018:
                r0 = com.tencent.smtt.sdk.stat.b.a;
                r1 = 0;
                r2 = "utf-8";
                r3 = "sdkreport";
                if (r0 != 0) goto L_0x0031;
            L_0x0021:
                r0 = "65dRa93L";	 Catch:{ UnsupportedEncodingException -> 0x002a }
                r0 = r0.getBytes(r2);	 Catch:{ UnsupportedEncodingException -> 0x002a }
                com.tencent.smtt.sdk.stat.b.a = r0;	 Catch:{ UnsupportedEncodingException -> 0x002a }
                goto L_0x0031;
            L_0x002a:
                com.tencent.smtt.sdk.stat.b.a = r1;
                r0 = "Post failed -- get POST_DATA_KEY failed!";
                com.tencent.smtt.utils.TbsLog.e(r3, r0);
            L_0x0031:
                r0 = com.tencent.smtt.sdk.stat.b.a;
                if (r0 != 0) goto L_0x003b;
            L_0x0035:
                r0 = "Post failed -- POST_DATA_KEY is null!";
                com.tencent.smtt.utils.TbsLog.e(r3, r0);
                return;
            L_0x003b:
                r0 = r3;
                r0 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r0);
                r0 = r0.mPreferences;
                r4 = "";
                r5 = "tbs_deskey_token";
                r0 = r0.getString(r5, r4);
                r5 = android.text.TextUtils.isEmpty(r0);
                r6 = 0;
                r7 = 1;
                if (r5 != 0) goto L_0x006b;
            L_0x0053:
                r5 = "&";
                r8 = r0.indexOf(r5);
                r8 = r0.substring(r6, r8);
                r5 = r0.indexOf(r5);
                r5 = r5 + r7;
                r9 = r0.length();
                r0 = r0.substring(r5, r9);
                goto L_0x006d;
            L_0x006b:
                r0 = r4;
                r8 = r0;
            L_0x006d:
                r5 = android.text.TextUtils.isEmpty(r8);
                if (r5 != 0) goto L_0x008c;
            L_0x0073:
                r5 = r8.length();
                r9 = 96;
                if (r5 != r9) goto L_0x008c;
            L_0x007b:
                r5 = android.text.TextUtils.isEmpty(r0);
                if (r5 != 0) goto L_0x008c;
            L_0x0081:
                r5 = r0.length();
                r9 = 24;
                if (r5 == r9) goto L_0x008a;
            L_0x0089:
                goto L_0x008c;
            L_0x008a:
                r5 = 0;
                goto L_0x008d;
            L_0x008c:
                r5 = 1;
            L_0x008d:
                r9 = com.tencent.smtt.utils.m.a();	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                if (r5 == 0) goto L_0x00af;	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
            L_0x0093:
                r8 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r8.<init>();	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r9 = r9.b();	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r8.append(r9);	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r9 = com.tencent.smtt.utils.g.a();	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r9 = r9.b();	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r8.append(r9);	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r8 = r8.toString();	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                goto L_0x00c2;	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
            L_0x00af:
                r10 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r10.<init>();	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r9 = r9.f();	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r10.append(r9);	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r10.append(r8);	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r8 = r10.toString();	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
            L_0x00c2:
                r9 = new java.net.URL;	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r9.<init>(r8);	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r8 = r9.openConnection();	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r8 = (java.net.HttpURLConnection) r8;	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r9 = "POST";	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r8.setRequestMethod(r9);	 Catch:{ IOException -> 0x0219, AssertionError -> 0x0203, NoClassDefFoundError -> 0x01ed }
                r8.setDoOutput(r7);
                r8.setDoInput(r7);
                r8.setUseCaches(r6);
                r6 = 20000; // 0x4e20 float:2.8026E-41 double:9.8813E-320;
                r8.setConnectTimeout(r6);
                r6 = android.os.Build.VERSION.SDK_INT;
                r7 = 13;
                if (r6 <= r7) goto L_0x00ed;
            L_0x00e6:
                r6 = "Connection";
                r7 = "close";
                r8.setRequestProperty(r6, r7);
            L_0x00ed:
                r6 = r2;	 Catch:{ Exception -> 0x00f6 }
                r7 = r3;	 Catch:{ Exception -> 0x00f6 }
                r1 = com.tencent.smtt.sdk.stat.b.c(r6, r7);	 Catch:{ Exception -> 0x00f6 }
                goto L_0x00fa;
            L_0x00f6:
                r6 = move-exception;
                com.tencent.smtt.utils.TbsLog.i(r6);
            L_0x00fa:
                if (r1 != 0) goto L_0x0102;
            L_0x00fc:
                r0 = "post -- jsonData is null!";
                com.tencent.smtt.utils.TbsLog.e(r3, r0);
                return;
            L_0x0102:
                r6 = r1.toString();	 Catch:{ all -> 0x01ec }
                r2 = r6.getBytes(r2);	 Catch:{ all -> 0x01ec }
                if (r5 == 0) goto L_0x0115;	 Catch:{ all -> 0x01ec }
            L_0x010c:
                r6 = com.tencent.smtt.utils.g.a();	 Catch:{ all -> 0x01ec }
                r2 = r6.a(r2);	 Catch:{ all -> 0x01ec }
                goto L_0x0119;	 Catch:{ all -> 0x01ec }
            L_0x0115:
                r2 = com.tencent.smtt.utils.g.a(r2, r0);	 Catch:{ all -> 0x01ec }
            L_0x0119:
                r6 = "Content-Type";
                r7 = "application/x-www-form-urlencoded";
                r8.setRequestProperty(r6, r7);
                r6 = r2.length;
                r6 = java.lang.String.valueOf(r6);
                r7 = "Content-Length";
                r8.setRequestProperty(r7, r6);
                r6 = 126; // 0x7e float:1.77E-43 double:6.23E-322;
                r7 = r8.getOutputStream();	 Catch:{ all -> 0x01b8 }
                r7.write(r2);	 Catch:{ all -> 0x01b8 }
                r7.flush();	 Catch:{ all -> 0x01b8 }
                r2 = r8.getResponseCode();	 Catch:{ all -> 0x01b8 }
                r7 = 200; // 0xc8 float:2.8E-43 double:9.9E-322;	 Catch:{ all -> 0x01b8 }
                if (r2 != r7) goto L_0x0171;	 Catch:{ all -> 0x01b8 }
            L_0x013e:
                r2 = "Post successful!";	 Catch:{ all -> 0x01b8 }
                com.tencent.smtt.utils.TbsLog.i(r3, r2);	 Catch:{ all -> 0x01b8 }
                r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01b8 }
                r2.<init>();	 Catch:{ all -> 0x01b8 }
                r4 = "SIGNATURE is ";	 Catch:{ all -> 0x01b8 }
                r2.append(r4);	 Catch:{ all -> 0x01b8 }
                r4 = "SIGNATURE";	 Catch:{ all -> 0x01b8 }
                r1 = r1.getString(r4);	 Catch:{ all -> 0x01b8 }
                r2.append(r1);	 Catch:{ all -> 0x01b8 }
                r1 = r2.toString();	 Catch:{ all -> 0x01b8 }
                com.tencent.smtt.utils.TbsLog.i(r3, r1);	 Catch:{ all -> 0x01b8 }
                r0 = com.tencent.smtt.sdk.stat.b.b(r8, r0, r5);	 Catch:{ all -> 0x01b8 }
                r1 = r3;	 Catch:{ all -> 0x01b8 }
                com.tencent.smtt.sdk.stat.b.b(r1, r0);	 Catch:{ all -> 0x01b8 }
                r0 = new com.tencent.smtt.sdk.TbsDownloadUpload;	 Catch:{ all -> 0x01b8 }
                r1 = r3;	 Catch:{ all -> 0x01b8 }
                r0.<init>(r1);	 Catch:{ all -> 0x01b8 }
                r0.clearUploadCode();	 Catch:{ all -> 0x01b8 }
                return;	 Catch:{ all -> 0x01b8 }
            L_0x0171:
                r0 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01b8 }
                r0.<init>();	 Catch:{ all -> 0x01b8 }
                r1 = "Post failed -- not 200 code is ";	 Catch:{ all -> 0x01b8 }
                r0.append(r1);	 Catch:{ all -> 0x01b8 }
                r1 = r8.getResponseCode();	 Catch:{ all -> 0x01b8 }
                r0.append(r1);	 Catch:{ all -> 0x01b8 }
                r0 = r0.toString();	 Catch:{ all -> 0x01b8 }
                com.tencent.smtt.utils.TbsLog.e(r3, r0);	 Catch:{ all -> 0x01b8 }
                r0 = r3;	 Catch:{ all -> 0x01b8 }
                r0 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r0);	 Catch:{ all -> 0x01b8 }
                r0 = r0.tbsLogInfo();	 Catch:{ all -> 0x01b8 }
                r0.setErrorCode(r6);	 Catch:{ all -> 0x01b8 }
                r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01b8 }
                r1.<init>();	 Catch:{ all -> 0x01b8 }
                r1.append(r4);	 Catch:{ all -> 0x01b8 }
                r2 = r8.getResponseCode();	 Catch:{ all -> 0x01b8 }
                r1.append(r2);	 Catch:{ all -> 0x01b8 }
                r1 = r1.toString();	 Catch:{ all -> 0x01b8 }
                r0.setFailDetail(r1);	 Catch:{ all -> 0x01b8 }
                r1 = r3;	 Catch:{ all -> 0x01b8 }
                r1 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r1);	 Catch:{ all -> 0x01b8 }
                r2 = com.tencent.smtt.sdk.TbsLogReport.EventType.TYPE_DOWNLOAD;	 Catch:{ all -> 0x01b8 }
                r1.eventReport(r2, r0);	 Catch:{ all -> 0x01b8 }
                return;
            L_0x01b8:
                r0 = move-exception;
                r1 = new java.lang.StringBuilder;
                r1.<init>();
                r2 = "Post failed -- exceptions:";
                r1.append(r2);
                r2 = r0.getMessage();
                r1.append(r2);
                r1 = r1.toString();
                com.tencent.smtt.utils.TbsLog.e(r3, r1);
                r1 = r3;
                r1 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r1);
                r1 = r1.tbsLogInfo();
                r1.setErrorCode(r6);
                r1.setFailDetail(r0);
                r0 = r3;
                r0 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r0);
                r2 = com.tencent.smtt.sdk.TbsLogReport.EventType.TYPE_DOWNLOAD;
                r0.eventReport(r2, r1);
            L_0x01ec:
                return;
            L_0x01ed:
                r0 = move-exception;
                r1 = new java.lang.StringBuilder;
                r1.<init>();
                r2 = "Post failed -- NoClassDefFoundError:";
                r1.append(r2);
                r1.append(r0);
                r0 = r1.toString();
                com.tencent.smtt.utils.TbsLog.e(r3, r0);
                return;
            L_0x0203:
                r0 = move-exception;
                r1 = new java.lang.StringBuilder;
                r1.<init>();
                r2 = "Post failed -- AssertionError:";
                r1.append(r2);
                r1.append(r0);
                r0 = r1.toString();
                com.tencent.smtt.utils.TbsLog.e(r3, r0);
                return;
            L_0x0219:
                r0 = move-exception;
                r1 = new java.lang.StringBuilder;
                r1.<init>();
                r2 = "Post failed -- IOException:";
                r1.append(r2);
                r1.append(r0);
                r0 = r1.toString();
                com.tencent.smtt.utils.TbsLog.e(r3, r0);
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.b.1.run():void");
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
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("received command,delete");
                        stringBuilder.append(str2);
                        TbsLog.i("HttpUtils", stringBuilder.toString());
                        FileUtil.b(file);
                    }
                    sharedPreferences.edit().putBoolean(str, true).apply();
                }
            } catch (Throwable e) {
                TbsLog.i(e);
            }
        } else {
            TbsPVConfig.getInstance(context).putData(str, str2);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(android.content.Context r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, boolean r11, long r12, boolean r14) {
        /*
        r0 = "";
        r1 = com.tencent.smtt.sdk.QbSdk.getSettings();
        if (r1 == 0) goto L_0x002c;
    L_0x0008:
        r1 = com.tencent.smtt.sdk.QbSdk.getSettings();
        r2 = "SET_SENDREQUEST_AND_UPLOAD";
        r1 = r1.containsKey(r2);
        if (r1 == 0) goto L_0x002c;
    L_0x0014:
        r1 = com.tencent.smtt.sdk.QbSdk.getSettings();
        r1 = r1.get(r2);
        r2 = "false";
        r1 = r1.equals(r2);
        if (r1 == 0) goto L_0x002c;
    L_0x0024:
        r6 = "sdkreport";
        r7 = "[HttpUtils.doReport] -- SET_SENDREQUEST_AND_UPLOAD is false";
        com.tencent.smtt.utils.TbsLog.i(r6, r7);
        return;
    L_0x002c:
        r1 = 0;
        r2 = r6.getApplicationInfo();	 Catch:{ Exception -> 0x006e }
        r3 = "com.tencent.mobileqq";
        r4 = r2.packageName;	 Catch:{ Exception -> 0x006e }
        r3 = r3.equals(r4);	 Catch:{ Exception -> 0x006e }
        if (r3 == 0) goto L_0x006c;
    L_0x003b:
        r3 = r6.getPackageManager();	 Catch:{ Exception -> 0x006e }
        r2 = r2.packageName;	 Catch:{ Exception -> 0x006e }
        r2 = r3.getPackageInfo(r2, r1);	 Catch:{ Exception -> 0x006e }
        r2 = r2.versionName;	 Catch:{ Exception -> 0x006e }
        r3 = com.tencent.smtt.sdk.QbSdk.getQQBuildNumber();	 Catch:{ Exception -> 0x006a }
        r3 = android.text.TextUtils.isEmpty(r3);	 Catch:{ Exception -> 0x006a }
        if (r3 != 0) goto L_0x0073;
    L_0x0051:
        r3 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x006a }
        r3.<init>();	 Catch:{ Exception -> 0x006a }
        r3.append(r2);	 Catch:{ Exception -> 0x006a }
        r4 = ".";
        r3.append(r4);	 Catch:{ Exception -> 0x006a }
        r4 = com.tencent.smtt.sdk.QbSdk.getQQBuildNumber();	 Catch:{ Exception -> 0x006a }
        r3.append(r4);	 Catch:{ Exception -> 0x006a }
        r2 = r3.toString();	 Catch:{ Exception -> 0x006a }
        goto L_0x0073;
    L_0x006a:
        r3 = move-exception;
        goto L_0x0070;
    L_0x006c:
        r2 = r0;
        goto L_0x0073;
    L_0x006e:
        r3 = move-exception;
        r2 = r0;
    L_0x0070:
        com.tencent.smtt.utils.TbsLog.i(r3);
    L_0x0073:
        r3 = new MTT.ThirdAppInfoNew;	 Catch:{ all -> 0x0146 }
        r3.<init>();	 Catch:{ all -> 0x0146 }
        r4 = r6.getApplicationContext();	 Catch:{ all -> 0x0146 }
        r4 = r4.getApplicationInfo();	 Catch:{ all -> 0x0146 }
        r4 = r4.packageName;	 Catch:{ all -> 0x0146 }
        r3.sAppName = r4;	 Catch:{ all -> 0x0146 }
        com.tencent.smtt.utils.m.a(r6);	 Catch:{ all -> 0x0146 }
        r4 = new java.text.SimpleDateFormat;	 Catch:{ all -> 0x0146 }
        r5 = "yyyy-MM-dd hh:mm:ss";
        r4.<init>(r5);	 Catch:{ all -> 0x0146 }
        r5 = "GMT+08";
        r5 = java.util.TimeZone.getTimeZone(r5);	 Catch:{ all -> 0x0146 }
        r4.setTimeZone(r5);	 Catch:{ all -> 0x0146 }
        r5 = java.util.Calendar.getInstance();	 Catch:{ all -> 0x0146 }
        r5 = r5.getTime();	 Catch:{ all -> 0x0146 }
        r4 = r4.format(r5);	 Catch:{ all -> 0x0146 }
        r3.sTime = r4;	 Catch:{ all -> 0x0146 }
        r4 = com.tencent.smtt.utils.b.d(r6);	 Catch:{ all -> 0x0146 }
        r3.sVersionCode = r4;	 Catch:{ all -> 0x0146 }
        r4 = "com.tencent.mm.BuildInfo.CLIENT_VERSION";
        r4 = com.tencent.smtt.utils.b.a(r6, r4);	 Catch:{ all -> 0x0146 }
        r5 = android.text.TextUtils.isEmpty(r4);	 Catch:{ all -> 0x0146 }
        if (r5 != 0) goto L_0x00b9;
    L_0x00b7:
        r3.sMetaData = r4;	 Catch:{ all -> 0x0146 }
    L_0x00b9:
        r3.sGuid = r7;	 Catch:{ all -> 0x0146 }
        if (r11 == 0) goto L_0x00c2;
    L_0x00bd:
        r3.sQua2 = r8;	 Catch:{ all -> 0x0146 }
        r3.bIsSandboxMode = r14;	 Catch:{ all -> 0x0146 }
        goto L_0x00c8;
    L_0x00c2:
        r7 = com.tencent.smtt.utils.j.a(r6);	 Catch:{ all -> 0x0146 }
        r3.sQua2 = r7;	 Catch:{ all -> 0x0146 }
    L_0x00c8:
        r3.sLc = r9;	 Catch:{ all -> 0x0146 }
        r7 = com.tencent.smtt.utils.b.h(r6);	 Catch:{ all -> 0x0146 }
        r8 = com.tencent.smtt.utils.b.f(r6);	 Catch:{ all -> 0x0146 }
        r9 = com.tencent.smtt.utils.b.g(r6);	 Catch:{ all -> 0x0146 }
        r4 = com.tencent.smtt.utils.b.i(r6);	 Catch:{ all -> 0x0146 }
        if (r8 == 0) goto L_0x00e4;
    L_0x00dc:
        r5 = r0.equals(r8);	 Catch:{ all -> 0x0146 }
        if (r5 != 0) goto L_0x00e4;
    L_0x00e2:
        r3.sImei = r8;	 Catch:{ all -> 0x0146 }
    L_0x00e4:
        if (r9 == 0) goto L_0x00ee;
    L_0x00e6:
        r8 = r0.equals(r9);	 Catch:{ all -> 0x0146 }
        if (r8 != 0) goto L_0x00ee;
    L_0x00ec:
        r3.sImsi = r9;	 Catch:{ all -> 0x0146 }
    L_0x00ee:
        r8 = android.text.TextUtils.isEmpty(r4);	 Catch:{ all -> 0x0146 }
        if (r8 != 0) goto L_0x00f6;
    L_0x00f4:
        r3.sAndroidID = r4;	 Catch:{ all -> 0x0146 }
    L_0x00f6:
        if (r7 == 0) goto L_0x0100;
    L_0x00f8:
        r8 = r0.equals(r7);	 Catch:{ all -> 0x0146 }
        if (r8 != 0) goto L_0x0100;
    L_0x00fe:
        r3.sMac = r7;	 Catch:{ all -> 0x0146 }
    L_0x0100:
        r7 = (long) r10;	 Catch:{ all -> 0x0146 }
        r3.iPv = r7;	 Catch:{ all -> 0x0146 }
        r7 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r6);	 Catch:{ all -> 0x0146 }
        r8 = 3;
        r9 = 1;
        if (r7 == 0) goto L_0x0121;
    L_0x010b:
        if (r11 == 0) goto L_0x011e;
    L_0x010d:
        r7 = com.tencent.smtt.sdk.TbsShareManager.getCoreFormOwn();	 Catch:{ all -> 0x0146 }
        if (r7 == 0) goto L_0x0117;
    L_0x0113:
        r7 = 2;
        r3.iCoreType = r7;	 Catch:{ all -> 0x0146 }
        goto L_0x0119;
    L_0x0117:
        r3.iCoreType = r9;	 Catch:{ all -> 0x0146 }
    L_0x0119:
        if (r14 == 0) goto L_0x012c;
    L_0x011b:
        r3.iCoreType = r8;	 Catch:{ all -> 0x0146 }
        goto L_0x012c;
    L_0x011e:
        r3.iCoreType = r1;	 Catch:{ all -> 0x0146 }
        goto L_0x012c;
    L_0x0121:
        if (r11 == 0) goto L_0x0124;
    L_0x0123:
        goto L_0x0125;
    L_0x0124:
        r9 = 0;
    L_0x0125:
        r3.iCoreType = r9;	 Catch:{ all -> 0x0146 }
        if (r11 == 0) goto L_0x012c;
    L_0x0129:
        if (r14 == 0) goto L_0x012c;
    L_0x012b:
        goto L_0x011b;
    L_0x012c:
        r3.sAppVersionName = r2;	 Catch:{ all -> 0x0146 }
        r7 = a(r6);	 Catch:{ all -> 0x0146 }
        r3.sAppSignature = r7;	 Catch:{ all -> 0x0146 }
        if (r11 != 0) goto L_0x013e;
    L_0x0136:
        r3.sWifiConnectedTime = r12;	 Catch:{ all -> 0x0146 }
        r7 = com.tencent.smtt.sdk.QbSdk.getTbsVersion(r6);	 Catch:{ all -> 0x0146 }
        r3.localCoreVersion = r7;	 Catch:{ all -> 0x0146 }
    L_0x013e:
        r6 = r6.getApplicationContext();	 Catch:{ all -> 0x0146 }
        a(r3, r6);	 Catch:{ all -> 0x0146 }
        goto L_0x014a;
    L_0x0146:
        r6 = move-exception;
        com.tencent.smtt.utils.TbsLog.i(r6);
    L_0x014a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.b.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, int, boolean, long, boolean):void");
    }

    private static String b(HttpURLConnection httpURLConnection, String str, boolean z) {
        Throwable e;
        StringBuilder stringBuilder;
        ByteArrayOutputStream byteArrayOutputStream = null;
        InputStream inflaterInputStream;
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            String contentEncoding = httpURLConnection.getContentEncoding();
            inflaterInputStream = (contentEncoding == null || !contentEncoding.equalsIgnoreCase(HttpHeaderValues.GZIP)) ? (contentEncoding == null || !contentEncoding.equalsIgnoreCase("deflate")) ? inputStream : new InflaterInputStream(inputStream, new Inflater(true)) : new GZIPInputStream(inputStream);
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    byte[] bArr = new byte[128];
                    while (true) {
                        int read = inflaterInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream2.write(bArr, 0, read);
                    }
                    str = z ? new String(g.a().c(byteArrayOutputStream2.toByteArray())) : new String(g.b(byteArrayOutputStream2.toByteArray(), str));
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Throwable e2) {
                        TbsLog.i(e2);
                    }
                    if (inflaterInputStream != null) {
                        try {
                            inflaterInputStream.close();
                        } catch (Throwable e3) {
                            TbsLog.i(e3);
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        TbsLog.i(e);
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable e5) {
                                TbsLog.i(e5);
                            }
                        }
                        if (inflaterInputStream != null) {
                            try {
                                inflaterInputStream.close();
                            } catch (Throwable e32) {
                                TbsLog.i(e32);
                            }
                        }
                        str = "";
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("getResponseFromConnection,response=");
                        stringBuilder.append(str);
                        stringBuilder.append(";isUseRSA=");
                        stringBuilder.append(z);
                        TbsLog.i("HttpUtils", stringBuilder.toString());
                        return str;
                    } catch (Throwable th) {
                        e5 = th;
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable e6) {
                                TbsLog.i(e6);
                            }
                        }
                        if (inflaterInputStream != null) {
                            try {
                                inflaterInputStream.close();
                            } catch (Throwable e322) {
                                TbsLog.i(e322);
                            }
                        }
                        throw e5;
                    }
                } catch (Throwable th2) {
                    e5 = th2;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    if (inflaterInputStream != null) {
                        inflaterInputStream.close();
                    }
                    throw e5;
                }
            } catch (Exception e7) {
                e5 = e7;
                TbsLog.i(e5);
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                if (inflaterInputStream != null) {
                    inflaterInputStream.close();
                }
                str = "";
                stringBuilder = new StringBuilder();
                stringBuilder.append("getResponseFromConnection,response=");
                stringBuilder.append(str);
                stringBuilder.append(";isUseRSA=");
                stringBuilder.append(z);
                TbsLog.i("HttpUtils", stringBuilder.toString());
                return str;
            }
        } catch (Throwable e3222) {
            e5 = e3222;
            inflaterInputStream = null;
            TbsLog.i(e5);
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            if (inflaterInputStream != null) {
                inflaterInputStream.close();
            }
            str = "";
            stringBuilder = new StringBuilder();
            stringBuilder.append("getResponseFromConnection,response=");
            stringBuilder.append(str);
            stringBuilder.append(";isUseRSA=");
            stringBuilder.append(z);
            TbsLog.i("HttpUtils", stringBuilder.toString());
            return str;
        } catch (Throwable e32222) {
            e5 = e32222;
            inflaterInputStream = null;
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            if (inflaterInputStream != null) {
                inflaterInputStream.close();
            }
            throw e5;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("getResponseFromConnection,response=");
        stringBuilder.append(str);
        stringBuilder.append(";isUseRSA=");
        stringBuilder.append(z);
        TbsLog.i("HttpUtils", stringBuilder.toString());
        return str;
    }

    private static void b(Context context, String str) {
        try {
            TbsPVConfig.releaseInstance();
            TbsPVConfig.getInstance(context).clear();
            if (!TextUtils.isEmpty(str)) {
                for (String split : str.split("\\|")) {
                    try {
                        String[] split2 = split.split("=");
                        if (split2.length == 2) {
                            a(context, split2[0], split2[1]);
                        }
                    } catch (Throwable e) {
                        TbsLog.i(e);
                    }
                }
                TbsPVConfig.getInstance(context).commit();
            }
        } catch (Throwable e2) {
            TbsLog.i(e2);
        }
    }

    private static org.json.JSONObject c(MTT.ThirdAppInfoNew r12, android.content.Context r13) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "com.tencent.mm";
        r1 = "sdkreport";
        r2 = ":";
        r3 = new org.json.JSONObject;	 Catch:{ Exception -> 0x0162 }
        r3.<init>();	 Catch:{ Exception -> 0x0162 }
        r4 = "APPNAME";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sAppName;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "TIME";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sTime;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "QUA2";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sQua2;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "LC";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sLc;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "GUID";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sGuid;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "IMEI";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sImei;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "IMSI";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sImsi;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "MAC";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sMac;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "PV";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.iPv;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "CORETYPE";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.iCoreType;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "APPVN";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sAppVersionName;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "APPMETADATA";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sMetaData;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "VERSION_CODE";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sVersionCode;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = "CPU";	 Catch:{ Exception -> 0x0162 }
        r5 = r12.sCpu;	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r5);	 Catch:{ Exception -> 0x0162 }
        r4 = r12.sAppName;	 Catch:{ Exception -> 0x0162 }
        r4 = r0.equals(r4);	 Catch:{ Exception -> 0x0162 }
        r5 = "com.tencent.mobileqq";
        r6 = "SIGNATURE";
        if (r4 != 0) goto L_0x0099;
    L_0x0079:
        r4 = r12.sAppName;	 Catch:{ Exception -> 0x0162 }
        r4 = r5.equals(r4);	 Catch:{ Exception -> 0x0162 }
        if (r4 != 0) goto L_0x0099;	 Catch:{ Exception -> 0x0162 }
    L_0x0081:
        r4 = "com.tencent.tbs";	 Catch:{ Exception -> 0x0162 }
        r7 = r12.sAppName;	 Catch:{ Exception -> 0x0162 }
        r4 = r4.equals(r7);	 Catch:{ Exception -> 0x0162 }
        if (r4 == 0) goto L_0x008c;	 Catch:{ Exception -> 0x0162 }
    L_0x008b:
        goto L_0x0099;	 Catch:{ Exception -> 0x0162 }
    L_0x008c:
        r2 = r12.sAppSignature;	 Catch:{ Exception -> 0x0162 }
        if (r2 != 0) goto L_0x0096;	 Catch:{ Exception -> 0x0162 }
    L_0x0090:
        r2 = "0";	 Catch:{ Exception -> 0x0162 }
    L_0x0092:
        r3.put(r6, r2);	 Catch:{ Exception -> 0x0162 }
        goto L_0x00d5;	 Catch:{ Exception -> 0x0162 }
    L_0x0096:
        r2 = r12.sAppSignature;	 Catch:{ Exception -> 0x0162 }
        goto L_0x0092;	 Catch:{ Exception -> 0x0162 }
    L_0x0099:
        r4 = new com.tencent.smtt.sdk.TbsDownloadUpload;	 Catch:{ Exception -> 0x0162 }
        r4.<init>(r13);	 Catch:{ Exception -> 0x0162 }
        r4.readTbsDownloadInfo(r13);	 Catch:{ Exception -> 0x0162 }
        r7 = r4.getNeedDownloadCode();	 Catch:{ Exception -> 0x0162 }
        r8 = r4.getStartDownloadCode();	 Catch:{ Exception -> 0x0162 }
        r9 = r4.getNeedDownloadReturn();	 Catch:{ Exception -> 0x0162 }
        r4 = r4.getLocalCoreVersion();	 Catch:{ Exception -> 0x0162 }
        r10 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0162 }
        r10.<init>();	 Catch:{ Exception -> 0x0162 }
        r11 = "";	 Catch:{ Exception -> 0x0162 }
        r10.append(r11);	 Catch:{ Exception -> 0x0162 }
        r10.append(r7);	 Catch:{ Exception -> 0x0162 }
        r10.append(r2);	 Catch:{ Exception -> 0x0162 }
        r10.append(r8);	 Catch:{ Exception -> 0x0162 }
        r10.append(r2);	 Catch:{ Exception -> 0x0162 }
        r10.append(r9);	 Catch:{ Exception -> 0x0162 }
        r10.append(r2);	 Catch:{ Exception -> 0x0162 }
        r10.append(r4);	 Catch:{ Exception -> 0x0162 }
        r2 = r10.toString();	 Catch:{ Exception -> 0x0162 }
        goto L_0x0092;	 Catch:{ Exception -> 0x0162 }
    L_0x00d5:
        r2 = "PROTOCOL_VERSION";	 Catch:{ Exception -> 0x0162 }
        r4 = 3;	 Catch:{ Exception -> 0x0162 }
        r3.put(r2, r4);	 Catch:{ Exception -> 0x0162 }
        r2 = "ANDROID_ID";	 Catch:{ Exception -> 0x0162 }
        r4 = r12.sAndroidID;	 Catch:{ Exception -> 0x0162 }
        r3.put(r2, r4);	 Catch:{ Exception -> 0x0162 }
        r2 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r13);	 Catch:{ Exception -> 0x0162 }
        r4 = "HOST_COREVERSION";
        if (r2 == 0) goto L_0x00f2;
    L_0x00ea:
        r6 = com.tencent.smtt.sdk.TbsShareManager.getHostCoreVersions(r13);	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r6);	 Catch:{ Exception -> 0x0162 }
        goto L_0x0102;	 Catch:{ Exception -> 0x0162 }
    L_0x00f2:
        r2 = com.tencent.smtt.sdk.TbsDownloader.getCoreShareDecoupleCoreVersionByContext(r13);	 Catch:{ Exception -> 0x0162 }
        r3.put(r4, r2);	 Catch:{ Exception -> 0x0162 }
        r2 = "DECOUPLE_COREVERSION";	 Catch:{ Exception -> 0x0162 }
        r4 = com.tencent.smtt.sdk.TbsDownloader.getCoreShareDecoupleCoreVersionByContext(r13);	 Catch:{ Exception -> 0x0162 }
        r3.put(r2, r4);	 Catch:{ Exception -> 0x0162 }
    L_0x0102:
        r2 = "WIFICONNECTEDTIME";	 Catch:{ Exception -> 0x0162 }
        r6 = r12.sWifiConnectedTime;	 Catch:{ Exception -> 0x0162 }
        r3.put(r2, r6);	 Catch:{ Exception -> 0x0162 }
        r2 = "CORE_EXIST";	 Catch:{ Exception -> 0x0162 }
        r4 = r12.localCoreVersion;	 Catch:{ Exception -> 0x0162 }
        r3.put(r2, r4);	 Catch:{ Exception -> 0x0162 }
        r2 = com.tencent.smtt.sdk.TbsCoreLoadStat.mLoadErrorCode;	 Catch:{ Exception -> 0x0162 }
        r4 = r12.localCoreVersion;	 Catch:{ Exception -> 0x0162 }
        r6 = "TBS_ERROR_CODE";
        if (r4 > 0) goto L_0x0124;
    L_0x0118:
        r4 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r13);	 Catch:{ Exception -> 0x0162 }
        r4 = r4.getDownloadInterruptCode();	 Catch:{ Exception -> 0x0162 }
        r3.put(r6, r4);	 Catch:{ Exception -> 0x0162 }
        goto L_0x0127;	 Catch:{ Exception -> 0x0162 }
    L_0x0124:
        r3.put(r6, r2);	 Catch:{ Exception -> 0x0162 }
    L_0x0127:
        r4 = -1;	 Catch:{ Exception -> 0x0162 }
        if (r2 != r4) goto L_0x012f;	 Catch:{ Exception -> 0x0162 }
    L_0x012a:
        r2 = "ATTENTION: Load errorCode missed!";	 Catch:{ Exception -> 0x0162 }
        com.tencent.smtt.utils.TbsLog.e(r1, r2);	 Catch:{ Exception -> 0x0162 }
    L_0x012f:
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r13);	 Catch:{ Exception -> 0x0162 }
        r2.uploadDownloadInterruptCodeIfNeeded(r13);	 Catch:{ Exception -> 0x0162 }
        r13 = com.tencent.smtt.sdk.QbSdk.getTID();	 Catch:{ Exception -> 0x0161 }
        if (r13 == 0) goto L_0x0161;	 Catch:{ Exception -> 0x0161 }
    L_0x013c:
        r13 = r12.sAppName;	 Catch:{ Exception -> 0x0161 }
        r13 = r13.equals(r5);	 Catch:{ Exception -> 0x0161 }
        r1 = 0;
        r2 = "TIDTYPE";
        r4 = "TID";
        if (r13 == 0) goto L_0x0154;
    L_0x0149:
        r12 = com.tencent.smtt.sdk.QbSdk.getTID();	 Catch:{ Exception -> 0x0161 }
    L_0x014d:
        r3.put(r4, r12);	 Catch:{ Exception -> 0x0161 }
        r3.put(r2, r1);	 Catch:{ Exception -> 0x0161 }
        goto L_0x0161;	 Catch:{ Exception -> 0x0161 }
    L_0x0154:
        r12 = r12.sAppName;	 Catch:{ Exception -> 0x0161 }
        r12 = r12.equals(r0);	 Catch:{ Exception -> 0x0161 }
        if (r12 == 0) goto L_0x0161;	 Catch:{ Exception -> 0x0161 }
    L_0x015c:
        r12 = com.tencent.smtt.sdk.QbSdk.getTID();	 Catch:{ Exception -> 0x0161 }
        goto L_0x014d;
    L_0x0161:
        return r3;
    L_0x0162:
        r12 = "getPostData exception!";
        com.tencent.smtt.utils.TbsLog.e(r1, r12);
        r12 = 0;
        return r12;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.stat.b.c(MTT.ThirdAppInfoNew, android.content.Context):org.json.JSONObject");
    }
}
