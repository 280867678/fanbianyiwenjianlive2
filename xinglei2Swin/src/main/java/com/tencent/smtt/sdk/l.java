package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import cn.droidlover.xrichtext.BaseImageLoader;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.tencent.smtt.sdk.TbsDownloadConfig.TbsConfigKey;
import com.tencent.smtt.sdk.TbsLogReport.EventType;
import com.tencent.smtt.sdk.TbsLogReport.TbsLogInfo;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.a;
import com.tencent.smtt.utils.p;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.HttpMethods;

class l {
    private static int e = 5;
    private static int f = 1;
    private static final String[] g = new String[]{"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};
    private Handler A;
    private Set<String> B;
    private int C = e;
    private boolean D;
    String a;
    String[] b = null;
    int c = 0;
    private boolean d = false;
    private Context h;
    private String i;
    private String j;
    private String k;
    private File l;
    private long m;
    private int n = HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT;
    private int o = BaseImageLoader.DEFAULT_HTTP_READ_TIMEOUT;
    private boolean p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private HttpURLConnection u;
    private String v;
    private TbsLogInfo w;
    private String x;
    private int y;
    private boolean z;

    public l(Context context) throws NullPointerException {
        this.h = context.getApplicationContext();
        this.w = TbsLogReport.getInstance(this.h).tbsLogInfo();
        this.B = new HashSet();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tbs_downloading_");
        stringBuilder.append(this.h.getPackageName());
        this.v = stringBuilder.toString();
        o.a();
        this.l = o.s(this.h);
        if (this.l != null) {
            g();
            this.x = null;
            this.y = -1;
            return;
        }
        throw new NullPointerException("TbsCorePrivateDir is null!");
    }

    private long a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        this.w.setDownConsumeTime(currentTimeMillis - j);
        this.w.setDownloadSize(j2);
        return currentTimeMillis;
    }

    @TargetApi(8)
    static File a(Context context) {
        try {
            File file = VERSION.SDK_INT >= 8 ? new File(FileUtil.a(context, 4)) : null;
            if (!(file == null || file.exists() || file.isDirectory())) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[TbsApkDownloader.backupApkPath] Exception is ");
            stringBuilder.append(e.getMessage());
            TbsLog.e(TbsDownloader.LOGTAG, stringBuilder.toString());
            return null;
        }
    }

    private static File a(Context context, int i) {
        File file = new File(FileUtil.a(context, i));
        if (file.exists()) {
            if (file.isDirectory()) {
                if (new File(file, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)).exists()) {
                    return file;
                }
            }
        }
        return null;
    }

    private String a(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        return stackTraceString.length() > 1024 ? stackTraceString.substring(0, 1024) : stackTraceString;
    }

    private String a(URL url) {
        try {
            return InetAddress.getByName(url.getHost()).getHostAddress();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        } catch (Error e2) {
            e2.printStackTrace();
            return "";
        }
    }

    private void a(int i, String str, boolean z) {
        if (z || this.q > this.C) {
            this.w.setErrorCode(i);
            this.w.setFailDetail(str);
        }
    }

    private void a(long r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.q;
        r0 = r0 + 1;
        r3.q = r0;
        r0 = 0;
        r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1));
        if (r2 > 0) goto L_0x0010;
    L_0x000c:
        r4 = r3.n();	 Catch:{ Exception -> 0x0013 }
    L_0x0010:
        java.lang.Thread.sleep(r4);	 Catch:{ Exception -> 0x0013 }
    L_0x0013:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.a(long):void");
    }

    private void a(java.io.Closeable r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        if (r1 == 0) goto L_0x0005;
    L_0x0002:
        r1.close();	 Catch:{ IOException -> 0x0005 }
    L_0x0005:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.a(java.io.Closeable):void");
    }

    public static void a(java.io.File r11, android.content.Context r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = com.tencent.smtt.utils.a.class;
        monitor-enter(r0);
        if (r11 == 0) goto L_0x014b;
    L_0x0005:
        r1 = r11.exists();	 Catch:{ all -> 0x014d }
        if (r1 != 0) goto L_0x000d;	 Catch:{ all -> 0x014d }
    L_0x000b:
        goto L_0x014b;	 Catch:{ all -> 0x014d }
    L_0x000d:
        r1 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r12);	 Catch:{ all -> 0x014d }
        if (r1 == 0) goto L_0x0015;	 Catch:{ all -> 0x014d }
    L_0x0013:
        monitor-exit(r0);	 Catch:{ all -> 0x014d }
        return;
    L_0x0015:
        r1 = a(r12);	 Catch:{ Exception -> 0x0149 }
        if (r1 == 0) goto L_0x0149;	 Catch:{ Exception -> 0x0149 }
    L_0x001b:
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r12);	 Catch:{ Exception -> 0x0149 }
        r2 = r2.mPreferences;	 Catch:{ Exception -> 0x0149 }
        r3 = "tbs_download_version_type";	 Catch:{ Exception -> 0x0149 }
        r4 = 0;	 Catch:{ Exception -> 0x0149 }
        r2 = r2.getInt(r3, r4);	 Catch:{ Exception -> 0x0149 }
        r3 = 1;	 Catch:{ Exception -> 0x0149 }
        if (r2 != r3) goto L_0x0035;	 Catch:{ Exception -> 0x0149 }
    L_0x002b:
        r2 = new java.io.File;	 Catch:{ Exception -> 0x0149 }
        r5 = com.tencent.smtt.sdk.TbsDownloader.getBackupFileName(r3);	 Catch:{ Exception -> 0x0149 }
        r2.<init>(r1, r5);	 Catch:{ Exception -> 0x0149 }
        goto L_0x0047;	 Catch:{ Exception -> 0x0149 }
    L_0x0035:
        r2 = new java.io.File;	 Catch:{ Exception -> 0x0149 }
        r5 = com.tencent.smtt.sdk.TbsDownloader.getOverSea(r12);	 Catch:{ Exception -> 0x0149 }
        if (r5 == 0) goto L_0x0040;	 Catch:{ Exception -> 0x0149 }
    L_0x003d:
        r5 = "x5.oversea.tbs.org";	 Catch:{ Exception -> 0x0149 }
        goto L_0x0044;	 Catch:{ Exception -> 0x0149 }
    L_0x0040:
        r5 = com.tencent.smtt.sdk.TbsDownloader.getBackupFileName(r4);	 Catch:{ Exception -> 0x0149 }
    L_0x0044:
        r2.<init>(r1, r5);	 Catch:{ Exception -> 0x0149 }
    L_0x0047:
        r2.delete();	 Catch:{ Exception -> 0x0149 }
        com.tencent.smtt.utils.FileUtil.b(r11, r2);	 Catch:{ Exception -> 0x0149 }
        r5 = r2.getName();	 Catch:{ Exception -> 0x0149 }
        r6 = "tbs.org";	 Catch:{ Exception -> 0x0149 }
        r5 = r5.contains(r6);	 Catch:{ Exception -> 0x0149 }
        r2 = r2.getName();	 Catch:{ Exception -> 0x0149 }
        r6 = "x5.tbs.decouple";	 Catch:{ Exception -> 0x0149 }
        r2 = r2.contains(r6);	 Catch:{ Exception -> 0x0149 }
        if (r2 != 0) goto L_0x0065;	 Catch:{ Exception -> 0x0149 }
    L_0x0063:
        if (r5 == 0) goto L_0x00e3;	 Catch:{ Exception -> 0x0149 }
    L_0x0065:
        r5 = r1.listFiles();	 Catch:{ Exception -> 0x0149 }
        r6 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0149 }
        r6.<init>();	 Catch:{ Exception -> 0x0149 }
        r7 = com.tencent.smtt.utils.a.a(r2);	 Catch:{ Exception -> 0x0149 }
        r6.append(r7);	 Catch:{ Exception -> 0x0149 }
        r7 = "(.*)";	 Catch:{ Exception -> 0x0149 }
        r6.append(r7);	 Catch:{ Exception -> 0x0149 }
        r6 = r6.toString();	 Catch:{ Exception -> 0x0149 }
        r6 = java.util.regex.Pattern.compile(r6);	 Catch:{ Exception -> 0x0149 }
        r7 = r5.length;	 Catch:{ Exception -> 0x0149 }
        r8 = 0;	 Catch:{ Exception -> 0x0149 }
    L_0x0084:
        if (r8 >= r7) goto L_0x00a8;	 Catch:{ Exception -> 0x0149 }
    L_0x0086:
        r9 = r5[r8];	 Catch:{ Exception -> 0x0149 }
        r10 = r9.getName();	 Catch:{ Exception -> 0x0149 }
        r10 = r6.matcher(r10);	 Catch:{ Exception -> 0x0149 }
        r10 = r10.find();	 Catch:{ Exception -> 0x0149 }
        if (r10 == 0) goto L_0x00a5;	 Catch:{ Exception -> 0x0149 }
    L_0x0096:
        r10 = r9.isFile();	 Catch:{ Exception -> 0x0149 }
        if (r10 == 0) goto L_0x00a5;	 Catch:{ Exception -> 0x0149 }
    L_0x009c:
        r10 = r9.exists();	 Catch:{ Exception -> 0x0149 }
        if (r10 == 0) goto L_0x00a5;	 Catch:{ Exception -> 0x0149 }
    L_0x00a2:
        r9.delete();	 Catch:{ Exception -> 0x0149 }
    L_0x00a5:
        r8 = r8 + 1;	 Catch:{ Exception -> 0x0149 }
        goto L_0x0084;	 Catch:{ Exception -> 0x0149 }
    L_0x00a8:
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r12);	 Catch:{ Exception -> 0x0149 }
        r5 = r5.mPreferences;	 Catch:{ Exception -> 0x0149 }
        r6 = "tbs_download_version";	 Catch:{ Exception -> 0x0149 }
        r5 = r5.getInt(r6, r4);	 Catch:{ Exception -> 0x0149 }
        r6 = new java.io.File;	 Catch:{ Exception -> 0x0149 }
        r7 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0149 }
        r7.<init>();	 Catch:{ Exception -> 0x0149 }
        r2 = com.tencent.smtt.utils.a.a(r2);	 Catch:{ Exception -> 0x0149 }
        r7.append(r2);	 Catch:{ Exception -> 0x0149 }
        r2 = ".";	 Catch:{ Exception -> 0x0149 }
        r7.append(r2);	 Catch:{ Exception -> 0x0149 }
        r7.append(r5);	 Catch:{ Exception -> 0x0149 }
        r2 = r7.toString();	 Catch:{ Exception -> 0x0149 }
        r6.<init>(r1, r2);	 Catch:{ Exception -> 0x0149 }
        r2 = r6.exists();	 Catch:{ Exception -> 0x0149 }
        if (r2 == 0) goto L_0x00e0;	 Catch:{ Exception -> 0x0149 }
    L_0x00d7:
        r11 = "TbsDownload";	 Catch:{ Exception -> 0x0149 }
        r12 = "[TbsApkDownloader.backupTbsApk]delete bacup config file error ";	 Catch:{ Exception -> 0x0149 }
        com.tencent.smtt.utils.TbsLog.e(r11, r12);	 Catch:{ Exception -> 0x0149 }
        monitor-exit(r0);	 Catch:{ all -> 0x014d }
        return;
    L_0x00e0:
        r6.createNewFile();	 Catch:{ Exception -> 0x0149 }
    L_0x00e3:
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r12);	 Catch:{ Exception -> 0x0149 }
        r2 = r2.mPreferences;	 Catch:{ Exception -> 0x0149 }
        r5 = "tbs_download_version_type";	 Catch:{ Exception -> 0x0149 }
        r2 = r2.getInt(r5, r4);	 Catch:{ Exception -> 0x0149 }
        if (r2 == r3) goto L_0x0149;	 Catch:{ Exception -> 0x0149 }
    L_0x00f1:
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r12);	 Catch:{ Exception -> 0x0149 }
        r2 = r2.mPreferences;	 Catch:{ Exception -> 0x0149 }
        r5 = "tbs_decouplecoreversion";	 Catch:{ Exception -> 0x0149 }
        r2 = r2.getInt(r5, r4);	 Catch:{ Exception -> 0x0149 }
        r5 = com.tencent.smtt.utils.a.a(r12, r11);	 Catch:{ Exception -> 0x0149 }
        if (r2 != r5) goto L_0x0149;	 Catch:{ Exception -> 0x0149 }
    L_0x0103:
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r12);	 Catch:{ Exception -> 0x0149 }
        r2 = r2.mPreferences;	 Catch:{ Exception -> 0x0149 }
        r5 = "tbs_responsecode";	 Catch:{ Exception -> 0x0149 }
        r2 = r2.getInt(r5, r4);	 Catch:{ Exception -> 0x0149 }
        r4 = 5;	 Catch:{ Exception -> 0x0149 }
        if (r2 == r4) goto L_0x0115;	 Catch:{ Exception -> 0x0149 }
    L_0x0112:
        r4 = 3;	 Catch:{ Exception -> 0x0149 }
        if (r2 != r4) goto L_0x0130;	 Catch:{ Exception -> 0x0149 }
    L_0x0115:
        r4 = "TbsApkDownloader";	 Catch:{ Exception -> 0x0149 }
        r5 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0149 }
        r5.<init>();	 Catch:{ Exception -> 0x0149 }
        r6 = "response code=";	 Catch:{ Exception -> 0x0149 }
        r5.append(r6);	 Catch:{ Exception -> 0x0149 }
        r5.append(r2);	 Catch:{ Exception -> 0x0149 }
        r2 = "return backup decouple apk";	 Catch:{ Exception -> 0x0149 }
        r5.append(r2);	 Catch:{ Exception -> 0x0149 }
        r2 = r5.toString();	 Catch:{ Exception -> 0x0149 }
        com.tencent.smtt.utils.TbsLog.i(r4, r2);	 Catch:{ Exception -> 0x0149 }
    L_0x0130:
        r2 = new java.io.File;	 Catch:{ Exception -> 0x0149 }
        r3 = com.tencent.smtt.sdk.TbsDownloader.getBackupFileName(r3);	 Catch:{ Exception -> 0x0149 }
        r2.<init>(r1, r3);	 Catch:{ Exception -> 0x0149 }
        r1 = com.tencent.smtt.utils.a.a(r12, r11);	 Catch:{ Exception -> 0x0149 }
        r12 = com.tencent.smtt.utils.a.a(r12, r2);	 Catch:{ Exception -> 0x0149 }
        if (r1 == r12) goto L_0x0149;	 Catch:{ Exception -> 0x0149 }
    L_0x0143:
        r2.delete();	 Catch:{ Exception -> 0x0149 }
        com.tencent.smtt.utils.FileUtil.b(r11, r2);	 Catch:{ Exception -> 0x0149 }
    L_0x0149:
        monitor-exit(r0);	 Catch:{ all -> 0x014d }
        return;	 Catch:{ all -> 0x014d }
    L_0x014b:
        monitor-exit(r0);	 Catch:{ all -> 0x014d }
        return;	 Catch:{ all -> 0x014d }
    L_0x014d:
        r11 = move-exception;	 Catch:{ all -> 0x014d }
        monitor-exit(r0);	 Catch:{ all -> 0x014d }
        goto L_0x0151;
    L_0x0150:
        throw r11;
    L_0x0151:
        goto L_0x0150;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.a(java.io.File, android.content.Context):void");
    }

    private void a(String str) throws Exception {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = this.u;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("[initHttpRequest] mHttpRequest.disconnect() Throwable:");
                stringBuilder.append(th.toString());
                TbsLog.e(TbsDownloader.LOGTAG, stringBuilder.toString());
            }
        }
        this.u = (HttpURLConnection) url.openConnection();
        this.u.setRequestProperty("User-Agent", TbsDownloader.b(this.h));
        this.u.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, "identity");
        this.u.setRequestMethod(HttpMethods.GET);
        this.u.setInstanceFollowRedirects(false);
        this.u.setConnectTimeout(this.o);
        this.u.setReadTimeout(this.n);
    }

    private boolean a(File file) {
        int i = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        }
        return a.a(this.h, file, 0, i);
    }

    @TargetApi(8)
    static File b(Context context) {
        File file = null;
        try {
            if (VERSION.SDK_INT >= 8) {
                File a = a(context, 4);
                if (a == null) {
                    a = a(context, 3);
                }
                if (a == null) {
                    a = a(context, 2);
                }
                file = a == null ? a(context, 1) : a;
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[TbsApkDownloader.backupApkPath] Exception is ");
            stringBuilder.append(e.getMessage());
            TbsLog.e(TbsDownloader.LOGTAG, stringBuilder.toString());
            return null;
        }
    }

    private boolean b(int i) {
        String str = TbsDownloader.LOGTAG;
        try {
            File file = new File(this.l, "x5.tbs");
            File a = a(this.h);
            if (a == null) {
                return false;
            }
            File file2 = new File(a, TbsDownloader.getOverSea(this.h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
            file.delete();
            FileUtil.b(file2, file);
            if (a.a(this.h, file, 0, i)) {
                return true;
            }
            TbsLog.i(str, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] verifyTbsApk error!!");
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[TbsApkDownloader.copyTbsApkFromBackupToInstall] Exception is ");
            stringBuilder.append(e.getMessage());
            TbsLog.e(str, stringBuilder.toString());
            return false;
        }
    }

    public static void c(android.content.Context r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "(.*)";
        com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x00b8 }
        r1 = com.tencent.smtt.sdk.o.s(r7);	 Catch:{ Exception -> 0x00b8 }
        r2 = new java.io.File;	 Catch:{ Exception -> 0x00b8 }
        r3 = "x5.tbs";	 Catch:{ Exception -> 0x00b8 }
        r2.<init>(r1, r3);	 Catch:{ Exception -> 0x00b8 }
        r2.delete();	 Catch:{ Exception -> 0x00b8 }
        r2 = new java.io.File;	 Catch:{ Exception -> 0x00b8 }
        r3 = "x5.tbs.temp";	 Catch:{ Exception -> 0x00b8 }
        r2.<init>(r1, r3);	 Catch:{ Exception -> 0x00b8 }
        r2.delete();	 Catch:{ Exception -> 0x00b8 }
        r7 = a(r7);	 Catch:{ Exception -> 0x00b8 }
        if (r7 == 0) goto L_0x00b8;	 Catch:{ Exception -> 0x00b8 }
    L_0x0023:
        r1 = new java.io.File;	 Catch:{ Exception -> 0x00b8 }
        r2 = 0;	 Catch:{ Exception -> 0x00b8 }
        r3 = com.tencent.smtt.sdk.TbsDownloader.getBackupFileName(r2);	 Catch:{ Exception -> 0x00b8 }
        r1.<init>(r7, r3);	 Catch:{ Exception -> 0x00b8 }
        r1.delete();	 Catch:{ Exception -> 0x00b8 }
        r1 = new java.io.File;	 Catch:{ Exception -> 0x00b8 }
        r3 = "x5.oversea.tbs.org";	 Catch:{ Exception -> 0x00b8 }
        r1.<init>(r7, r3);	 Catch:{ Exception -> 0x00b8 }
        r1.delete();	 Catch:{ Exception -> 0x00b8 }
        r7 = r7.listFiles();	 Catch:{ Exception -> 0x00b8 }
        r1 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x00b8 }
        r1.<init>();	 Catch:{ Exception -> 0x00b8 }
        r3 = 1;	 Catch:{ Exception -> 0x00b8 }
        r3 = com.tencent.smtt.utils.a.a(r3);	 Catch:{ Exception -> 0x00b8 }
        r1.append(r3);	 Catch:{ Exception -> 0x00b8 }
        r1.append(r0);	 Catch:{ Exception -> 0x00b8 }
        r1 = r1.toString();	 Catch:{ Exception -> 0x00b8 }
        r1 = java.util.regex.Pattern.compile(r1);	 Catch:{ Exception -> 0x00b8 }
        r3 = r7.length;	 Catch:{ Exception -> 0x00b8 }
        r4 = 0;	 Catch:{ Exception -> 0x00b8 }
    L_0x0058:
        if (r4 >= r3) goto L_0x007c;	 Catch:{ Exception -> 0x00b8 }
    L_0x005a:
        r5 = r7[r4];	 Catch:{ Exception -> 0x00b8 }
        r6 = r5.getName();	 Catch:{ Exception -> 0x00b8 }
        r6 = r1.matcher(r6);	 Catch:{ Exception -> 0x00b8 }
        r6 = r6.find();	 Catch:{ Exception -> 0x00b8 }
        if (r6 == 0) goto L_0x0079;	 Catch:{ Exception -> 0x00b8 }
    L_0x006a:
        r6 = r5.isFile();	 Catch:{ Exception -> 0x00b8 }
        if (r6 == 0) goto L_0x0079;	 Catch:{ Exception -> 0x00b8 }
    L_0x0070:
        r6 = r5.exists();	 Catch:{ Exception -> 0x00b8 }
        if (r6 == 0) goto L_0x0079;	 Catch:{ Exception -> 0x00b8 }
    L_0x0076:
        r5.delete();	 Catch:{ Exception -> 0x00b8 }
    L_0x0079:
        r4 = r4 + 1;	 Catch:{ Exception -> 0x00b8 }
        goto L_0x0058;	 Catch:{ Exception -> 0x00b8 }
    L_0x007c:
        r1 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x00b8 }
        r1.<init>();	 Catch:{ Exception -> 0x00b8 }
        r3 = com.tencent.smtt.utils.a.a(r2);	 Catch:{ Exception -> 0x00b8 }
        r1.append(r3);	 Catch:{ Exception -> 0x00b8 }
        r1.append(r0);	 Catch:{ Exception -> 0x00b8 }
        r0 = r1.toString();	 Catch:{ Exception -> 0x00b8 }
        r0 = java.util.regex.Pattern.compile(r0);	 Catch:{ Exception -> 0x00b8 }
        r1 = r7.length;	 Catch:{ Exception -> 0x00b8 }
    L_0x0094:
        if (r2 >= r1) goto L_0x00b8;	 Catch:{ Exception -> 0x00b8 }
    L_0x0096:
        r3 = r7[r2];	 Catch:{ Exception -> 0x00b8 }
        r4 = r3.getName();	 Catch:{ Exception -> 0x00b8 }
        r4 = r0.matcher(r4);	 Catch:{ Exception -> 0x00b8 }
        r4 = r4.find();	 Catch:{ Exception -> 0x00b8 }
        if (r4 == 0) goto L_0x00b5;	 Catch:{ Exception -> 0x00b8 }
    L_0x00a6:
        r4 = r3.isFile();	 Catch:{ Exception -> 0x00b8 }
        if (r4 == 0) goto L_0x00b5;	 Catch:{ Exception -> 0x00b8 }
    L_0x00ac:
        r4 = r3.exists();	 Catch:{ Exception -> 0x00b8 }
        if (r4 == 0) goto L_0x00b5;	 Catch:{ Exception -> 0x00b8 }
    L_0x00b2:
        r3.delete();	 Catch:{ Exception -> 0x00b8 }
    L_0x00b5:
        r2 = r2 + 1;
        goto L_0x0094;
    L_0x00b8:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.c(android.content.Context):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean c(boolean r13, boolean r14) {
        /*
        r12 = this;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "[TbsApkDownloader.verifyTbsApk] isTempFile=";
        r0.append(r1);
        r0.append(r13);
        r0 = r0.toString();
        r2 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r2, r0);
        r0 = new java.io.File;
        r3 = r12.l;
        r4 = "x5.tbs";
        if (r13 != 0) goto L_0x0020;
    L_0x001e:
        r5 = r4;
        goto L_0x0022;
    L_0x0020:
        r5 = "x5.tbs.temp";
    L_0x0022:
        r0.<init>(r3, r5);
        r3 = r0.exists();
        r5 = 0;
        if (r3 != 0) goto L_0x002d;
    L_0x002c:
        return r5;
    L_0x002d:
        r3 = r12.h;
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r3);
        r3 = r3.mPreferences;
        r6 = 0;
        r7 = "tbs_apk_md5";
        r3 = r3.getString(r7, r6);
        r7 = com.tencent.smtt.utils.a.a(r0);
        if (r3 == 0) goto L_0x01c9;
    L_0x0042:
        r3 = r3.equals(r7);
        if (r3 != 0) goto L_0x004a;
    L_0x0048:
        goto L_0x01c9;
    L_0x004a:
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r8 = "[TbsApkDownloader.verifyTbsApk] md5(";
        r3.append(r8);
        r3.append(r7);
        r7 = ") successful!";
        r3.append(r7);
        r3 = r3.toString();
        com.tencent.smtt.utils.TbsLog.i(r2, r3);
        r8 = 0;
        if (r13 == 0) goto L_0x00bd;
    L_0x0067:
        r3 = r12.h;
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r3);
        r3 = r3.mPreferences;
        r10 = "tbs_apkfilesize";
        r10 = r3.getLong(r10, r8);
        r3 = r0.exists();
        if (r3 == 0) goto L_0x0087;
    L_0x007b:
        r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1));
        if (r3 <= 0) goto L_0x00bd;
    L_0x007f:
        r8 = r0.length();
        r3 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1));
        if (r3 == 0) goto L_0x00bd;
    L_0x0087:
        r14 = new java.lang.StringBuilder;
        r14.<init>();
        r14.append(r1);
        r14.append(r13);
        r13 = " filelength failed";
        r14.append(r13);
        r13 = r14.toString();
        com.tencent.smtt.utils.TbsLog.i(r2, r13);
        r13 = r12.w;
        r14 = new java.lang.StringBuilder;
        r14.<init>();
        r0 = "fileLength:";
        r14.append(r0);
        r14.append(r8);
        r0 = ",contentLength:";
        r14.append(r0);
        r14.append(r10);
        r14 = r14.toString();
        r13.setCheckErrorDetail(r14);
        return r5;
    L_0x00bd:
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r10 = "[TbsApkDownloader.verifyTbsApk] length(";
        r3.append(r10);
        r3.append(r8);
        r3.append(r7);
        r3 = r3.toString();
        com.tencent.smtt.utils.TbsLog.i(r2, r3);
        r3 = -1;
        if (r14 == 0) goto L_0x0127;
    L_0x00d7:
        if (r13 != 0) goto L_0x0127;
    L_0x00d9:
        r3 = r12.h;
        r3 = com.tencent.smtt.utils.a.a(r3, r0);
        r8 = r12.h;
        r8 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r8);
        r8 = r8.mPreferences;
        r9 = "tbs_download_version";
        r8 = r8.getInt(r9, r5);
        if (r8 == r3) goto L_0x0127;
    L_0x00ef:
        r14 = new java.lang.StringBuilder;
        r14.<init>();
        r14.append(r1);
        r14.append(r13);
        r0 = " versionCode failed";
        r14.append(r0);
        r14 = r14.toString();
        com.tencent.smtt.utils.TbsLog.i(r2, r14);
        if (r13 == 0) goto L_0x0126;
    L_0x0108:
        r13 = r12.w;
        r14 = new java.lang.StringBuilder;
        r14.<init>();
        r0 = "fileVersion:";
        r14.append(r0);
        r14.append(r3);
        r0 = ",configVersion:";
        r14.append(r0);
        r14.append(r8);
        r14 = r14.toString();
        r13.setCheckErrorDetail(r14);
    L_0x0126:
        return r5;
    L_0x0127:
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r9 = "[TbsApkDownloader.verifyTbsApk] tbsApkVersionCode(";
        r8.append(r9);
        r8.append(r3);
        r8.append(r7);
        r3 = r8.toString();
        com.tencent.smtt.utils.TbsLog.i(r2, r3);
        if (r14 == 0) goto L_0x018d;
    L_0x0140:
        if (r13 != 0) goto L_0x018d;
    L_0x0142:
        r14 = r12.h;
        r14 = com.tencent.smtt.utils.b.a(r14, r5, r0);
        r3 = "3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a";
        r3 = r3.equals(r14);
        if (r3 != 0) goto L_0x018d;
    L_0x0150:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r1);
        r0.append(r13);
        r1 = " signature failed";
        r0.append(r1);
        r0 = r0.toString();
        com.tencent.smtt.utils.TbsLog.i(r2, r0);
        if (r13 == 0) goto L_0x018c;
    L_0x0169:
        r13 = r12.w;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "signature:";
        r0.append(r1);
        if (r14 != 0) goto L_0x017a;
    L_0x0177:
        r14 = "null";
        goto L_0x0182;
    L_0x017a:
        r14 = r14.length();
        r14 = java.lang.Integer.valueOf(r14);
    L_0x0182:
        r0.append(r14);
        r14 = r0.toString();
        r13.setCheckErrorDetail(r14);
    L_0x018c:
        return r5;
    L_0x018d:
        r14 = "[TbsApkDownloader.verifyTbsApk] signature successful!";
        com.tencent.smtt.utils.TbsLog.i(r2, r14);
        r14 = 1;
        if (r13 == 0) goto L_0x01b0;
    L_0x0195:
        r13 = new java.io.File;	 Catch:{ Exception -> 0x01a1 }
        r1 = r12.l;	 Catch:{ Exception -> 0x01a1 }
        r13.<init>(r1, r4);	 Catch:{ Exception -> 0x01a1 }
        r13 = r0.renameTo(r13);	 Catch:{ Exception -> 0x01a1 }
        goto L_0x01a4;
    L_0x01a1:
        r13 = move-exception;
        r6 = r13;
        r13 = 0;
    L_0x01a4:
        if (r13 != 0) goto L_0x01b1;
    L_0x01a6:
        r13 = 109; // 0x6d float:1.53E-43 double:5.4E-322;
        r0 = r12.a(r6);
        r12.a(r13, r0, r14);
        return r5;
    L_0x01b0:
        r13 = 0;
    L_0x01b1:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "[TbsApkDownloader.verifyTbsApk] rename(";
        r0.append(r1);
        r0.append(r13);
        r0.append(r7);
        r13 = r0.toString();
        com.tencent.smtt.utils.TbsLog.i(r2, r13);
        return r14;
    L_0x01c9:
        r14 = new java.lang.StringBuilder;
        r14.<init>();
        r14.append(r1);
        r14.append(r13);
        r0 = " md5 failed";
        r14.append(r0);
        r14 = r14.toString();
        com.tencent.smtt.utils.TbsLog.i(r2, r14);
        if (r13 == 0) goto L_0x01e9;
    L_0x01e2:
        r13 = r12.w;
        r14 = "fileMd5 not match";
        r13.setCheckErrorDetail(r14);
    L_0x01e9:
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.c(boolean, boolean):boolean");
    }

    private void d(boolean z) {
        Bundle a;
        p.a(this.h);
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(this.h);
        Map map = instance.mSyncMap;
        Boolean valueOf = Boolean.valueOf(false);
        map.put(TbsConfigKey.KEY_FULL_PACKAGE, valueOf);
        map = instance.mSyncMap;
        String str = TbsConfigKey.KEY_NEEDDOWNLOAD;
        map.put(str, valueOf);
        instance.mSyncMap.put(TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, Integer.valueOf(-123));
        instance.commit();
        QbSdk.m.onDownloadFinish(z ? 100 : 120);
        int i = instance.mPreferences.getInt(TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean a2 = TbsDownloader.a(this.h);
        if (i == 5) {
            a = a(i, a2);
            if (a == null) {
                return;
            }
        }
        if (i != 3) {
            if (i <= 10000) {
                str = "x5.tbs";
                o.a().a(this.h, new File(this.l, str).getAbsolutePath(), instance.mPreferences.getInt(TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                a(new File(this.l, str), this.h);
            }
        }
        File a3 = a(this.h);
        if (a3 != null) {
            a = a(i, a3, a2);
        } else {
            c();
            instance.mSyncMap.put(str, Boolean.valueOf(true));
            instance.commit();
        }
        o.a().b(this.h, a);
    }

    private boolean e(boolean z) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[TbsApkDownloader.deleteFile] isApk=");
        stringBuilder.append(z);
        TbsLog.i(TbsDownloader.LOGTAG, stringBuilder.toString());
        File file = z ? new File(this.l, "x5.tbs") : new File(this.l, "x5.tbs.temp");
        if (file.exists()) {
            FileUtil.b(file);
        }
        return true;
    }

    private void g() {
        this.q = 0;
        this.r = 0;
        this.m = -1;
        this.k = null;
        this.p = false;
        this.s = false;
        this.t = false;
        this.z = false;
    }

    private void h() {
        String str = TbsDownloader.LOGTAG;
        TbsLog.i(str, "[TbsApkDownloader.closeHttpRequest]");
        HttpURLConnection httpURLConnection = this.u;
        if (httpURLConnection != null) {
            if (!this.s) {
                this.w.setResolveIp(a(httpURLConnection.getURL()));
            }
            try {
                this.u.disconnect();
            } catch (Throwable th) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("[closeHttpRequest] mHttpRequest.disconnect() Throwable:");
                stringBuilder.append(th.toString());
                TbsLog.e(str, stringBuilder.toString());
            }
            this.u = null;
        }
        TbsLogInfo tbsLogInfo = this.w;
        int i = tbsLogInfo.a;
        if (!this.s && this.z) {
            TbsLogReport instance;
            EventType eventType;
            tbsLogInfo.setEventTime(System.currentTimeMillis());
            str = Apn.getApnInfo(this.h);
            if (str == null) {
                str = "";
            }
            int apnType = Apn.getApnType(this.h);
            this.w.setApn(str);
            this.w.setNetworkType(apnType);
            if (!(apnType == this.y && str.equals(this.x))) {
                this.w.setNetworkChange(0);
            }
            int i2 = this.w.a;
            if ((i2 == 0 || i2 == 107) && this.w.getDownFinalFlag() == 0) {
                if (Apn.isNetworkAvailable(this.h)) {
                    if (!m()) {
                    }
                }
                a(101, null, true);
            }
            if (TbsDownloader.a(this.h)) {
                instance = TbsLogReport.getInstance(this.h);
                eventType = EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                instance = TbsLogReport.getInstance(this.h);
                eventType = EventType.TYPE_DOWNLOAD;
            }
            instance.eventReport(eventType, this.w);
            this.w.resetArgs();
            if (i != 100) {
                QbSdk.m.onDownloadFinish(i);
            }
        } else if (!this.d) {
            TbsDownloader.a = false;
        }
    }

    private File i() {
        return TbsDownloader.a(this.h) ? new File(FileUtil.a(this.h, 4), TbsDownloader.getBackupFileName(true)) : new File(FileUtil.a(this.h, 4), TbsDownloader.getOverSea(this.h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
    }

    private void j() {
        try {
            File i = i();
            if (i != null && i.exists()) {
                FileUtil.b(i);
                File[] listFiles = i.getParentFile().listFiles();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(a.a(TbsDownloader.a(this.h)));
                stringBuilder.append("(.*)");
                Pattern compile = Pattern.compile(stringBuilder.toString());
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        FileUtil.b(file);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean k() {
        return new File(this.l, "x5.tbs.temp").exists();
    }

    private long l() {
        File file = new File(this.l, "x5.tbs.temp");
        return file.exists() ? file.length() : 0;
    }

    private boolean m() {
        Closeable inputStreamReader;
        Closeable bufferedReader;
        Throwable th;
        Runtime runtime = Runtime.getRuntime();
        String str = "www.qq.com";
        boolean z = false;
        Closeable closeable = null;
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ping ");
            stringBuilder.append(str);
            Closeable inputStream = runtime.exec(stringBuilder.toString()).getInputStream();
            try {
                inputStreamReader = new InputStreamReader(inputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    int i = 0;
                    do {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                if (!readLine.contains("TTL")) {
                                    if (!readLine.contains("ttl")) {
                                        i++;
                                    }
                                }
                                z = true;
                                break;
                            }
                            break;
                        } catch (Throwable th2) {
                            Throwable th3 = th2;
                            closeable = inputStream;
                            th = th3;
                        }
                    } while (i < 5);
                    a(inputStream);
                } catch (Throwable th4) {
                    closeable = inputStream;
                    th = th4;
                    bufferedReader = null;
                    try {
                        th.printStackTrace();
                        a(closeable);
                        a(inputStreamReader);
                        a(bufferedReader);
                        return z;
                    } catch (Throwable th5) {
                        a(closeable);
                        a(inputStreamReader);
                        a(bufferedReader);
                    }
                }
            } catch (Throwable th6) {
                bufferedReader = null;
                closeable = inputStream;
                th = th6;
                inputStreamReader = bufferedReader;
                th.printStackTrace();
                a(closeable);
                a(inputStreamReader);
                a(bufferedReader);
                return z;
            }
        } catch (Throwable th7) {
            th = th7;
            inputStreamReader = null;
            bufferedReader = inputStreamReader;
            th.printStackTrace();
            a(closeable);
            a(inputStreamReader);
            a(bufferedReader);
            return z;
        }
        a(inputStreamReader);
        a(bufferedReader);
        return z;
    }

    private long n() {
        int i = this.q;
        return (i == 1 || i == 2) ? ((long) this.q) * 20000 : (i == 3 || i == 4) ? 100000 : 200000;
    }

    private boolean o() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.l.o():boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r8.h;
        r0 = com.tencent.smtt.utils.Apn.getApnType(r0);
        r1 = 1;
        r2 = 0;
        r3 = 3;
        if (r0 != r3) goto L_0x000d;
        r0 = 1;
        goto L_0x000e;
        r0 = 0;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi=";
        r3.append(r4);
        r3.append(r0);
        r3 = r3.toString();
        r4 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r4, r3);
        r3 = 0;
        if (r0 == 0) goto L_0x0095;
        r0 = r8.h;
        r0 = com.tencent.smtt.utils.Apn.getWifiSSID(r0);
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "[TbsApkDwonloader.detectWifiNetworkAvailable] localBSSID=";
        r5.append(r6);
        r5.append(r0);
        r5 = r5.toString();
        com.tencent.smtt.utils.TbsLog.i(r4, r5);
        r5 = new java.net.URL;
        r6 = "https://pms.mb.qq.com/rsp204";
        r5.<init>(r6);
        r5 = r5.openConnection();
        r5 = (java.net.HttpURLConnection) r5;
        r5.setInstanceFollowRedirects(r2);
        r3 = 10000; // 0x2710 float:1.4013E-41 double:4.9407E-320;
        r5.setConnectTimeout(r3);
        r5.setReadTimeout(r3);
        r5.setUseCaches(r2);
        r5.getInputStream();
        r3 = r5.getResponseCode();
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r7 = "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode=";
        r6.append(r7);
        r6.append(r3);
        r6 = r6.toString();
        com.tencent.smtt.utils.TbsLog.i(r4, r6);
        r4 = 204; // 0xcc float:2.86E-43 double:1.01E-321;
        if (r3 != r4) goto L_0x007c;
        r2 = 1;
        if (r5 == 0) goto L_0x0096;
        r5.disconnect();
        goto L_0x0096;
        goto L_0x0096;
    L_0x0084:
        r1 = move-exception;
        goto L_0x0088;
    L_0x0086:
        r1 = move-exception;
        r5 = r3;
        r1.printStackTrace();
        if (r5 == 0) goto L_0x0096;
        goto L_0x007e;
        r0 = move-exception;
        if (r5 == 0) goto L_0x0094;
        r5.disconnect();
        throw r0;
        r0 = r3;
        if (r2 != 0) goto L_0x00be;
        r1 = android.text.TextUtils.isEmpty(r0);
        if (r1 != 0) goto L_0x00be;
        r1 = r8.B;
        r1 = r1.contains(r0);
        if (r1 != 0) goto L_0x00be;
        r1 = r8.B;
        r1.add(r0);
        r8.p();
        r1 = r8.A;
        r3 = 150; // 0x96 float:2.1E-43 double:7.4E-322;
        r1 = r1.obtainMessage(r3, r0);
        r3 = r8.A;
        r4 = 120000; // 0x1d4c0 float:1.68156E-40 double:5.9288E-319;
        r3.sendMessageDelayed(r1, r4);
        if (r2 == 0) goto L_0x00cd;
        r1 = r8.B;
        r1 = r1.contains(r0);
        if (r1 == 0) goto L_0x00cd;
        r1 = r8.B;
        r1.remove(r0);
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.o():boolean");
    }

    private void p() {
        if (this.A == null) {
            this.A = new Handler(this, n.a().getLooper()) {
                final /* synthetic */ l a;

                public void handleMessage(Message message) {
                    if (message.what == 150) {
                        this.a.o();
                    }
                }
            };
        }
    }

    public Bundle a(int i, File file, boolean z) {
        File file2;
        if (z) {
            file2 = new File(file, TbsDownloader.getBackupFileName(true));
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
        }
        int a = a.a(this.h, file2);
        File file3 = new File(this.l, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i2 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", a);
        bundle.putInt("new_core_ver", i2);
        bundle.putString("old_apk_location", file2.getAbsolutePath());
        bundle.putString("new_apk_location", absolutePath);
        bundle.putString("diff_file_location", absolutePath);
        return bundle;
    }

    public Bundle a(int i, boolean z) {
        File p;
        int h;
        o a = o.a();
        Context context = this.h;
        if (z) {
            p = a.p(context);
            h = o.a().h(this.h);
        } else {
            p = a.q(context);
            h = o.a().i(this.h);
        }
        File file = new File(this.l, "x5.tbs");
        String absolutePath = file.exists() ? file.getAbsolutePath() : null;
        if (absolutePath == null) {
            return null;
        }
        o a2;
        Context context2;
        int i2;
        int i3 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        if (z) {
            a2 = o.a();
            context2 = this.h;
            i2 = 6;
        } else {
            a2 = o.a();
            context2 = this.h;
            i2 = 5;
        }
        File f = a2.f(context2, i2);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", h);
        bundle.putInt("new_core_ver", i3);
        bundle.putString("old_apk_location", p.getAbsolutePath());
        bundle.putString("new_apk_location", f.getAbsolutePath());
        bundle.putString("diff_file_location", absolutePath);
        String a3 = FileUtil.a(this.h, 7);
        f = new File(a3);
        if (!f.exists()) {
            f.mkdirs();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i3);
        stringBuilder.append(".tbs");
        bundle.putString("backup_apk", new File(a3, stringBuilder.toString()).getAbsolutePath());
        return bundle;
    }

    public void a(int r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = com.tencent.smtt.sdk.o.a();
        r1 = r3.h;
        r0 = r0.t(r1);
        if (r0 == 0) goto L_0x002c;
    L_0x000c:
        r0 = com.tencent.smtt.sdk.o.a();
        r0.b();
        r0 = new java.io.File;	 Catch:{ Exception -> 0x002c }
        r1 = r3.l;	 Catch:{ Exception -> 0x002c }
        r2 = "x5.tbs";	 Catch:{ Exception -> 0x002c }
        r0.<init>(r1, r2);	 Catch:{ Exception -> 0x002c }
        r1 = r3.h;	 Catch:{ Exception -> 0x002c }
        r1 = com.tencent.smtt.utils.a.a(r1, r0);	 Catch:{ Exception -> 0x002c }
        r2 = -1;	 Catch:{ Exception -> 0x002c }
        if (r2 == r1) goto L_0x0029;	 Catch:{ Exception -> 0x002c }
    L_0x0025:
        if (r4 <= 0) goto L_0x002c;	 Catch:{ Exception -> 0x002c }
    L_0x0027:
        if (r4 != r1) goto L_0x002c;	 Catch:{ Exception -> 0x002c }
    L_0x0029:
        com.tencent.smtt.utils.FileUtil.b(r0);	 Catch:{ Exception -> 0x002c }
    L_0x002c:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.a(int):void");
    }

    public void a(boolean z) {
        b(z, false);
    }

    public boolean a() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = "TbsApkDownloader";
        r1 = "verifyAndInstallDecoupleCoreFromBackup #1";
        com.tencent.smtt.utils.TbsLog.i(r0, r1);
        r1 = new java.io.File;	 Catch:{ Exception -> 0x0068 }
        r2 = r8.h;	 Catch:{ Exception -> 0x0068 }
        r3 = 4;	 Catch:{ Exception -> 0x0068 }
        r2 = com.tencent.smtt.utils.FileUtil.a(r2, r3);	 Catch:{ Exception -> 0x0068 }
        r3 = 1;	 Catch:{ Exception -> 0x0068 }
        r3 = com.tencent.smtt.sdk.TbsDownloader.getBackupFileName(r3);	 Catch:{ Exception -> 0x0068 }
        r1.<init>(r2, r3);	 Catch:{ Exception -> 0x0068 }
        r2 = r1.exists();	 Catch:{ Exception -> 0x0068 }
        r3 = -1;
        r4 = "tbs_decouplecoreversion";
        if (r2 == 0) goto L_0x0027;
    L_0x0021:
        r2 = "verifyAndInstallDecoupleCoreFromBackup #2";	 Catch:{ Exception -> 0x0068 }
        com.tencent.smtt.utils.TbsLog.i(r0, r2);	 Catch:{ Exception -> 0x0068 }
        goto L_0x0042;	 Catch:{ Exception -> 0x0068 }
    L_0x0027:
        r2 = r8.h;	 Catch:{ Exception -> 0x0068 }
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);	 Catch:{ Exception -> 0x0068 }
        r2 = r2.mPreferences;	 Catch:{ Exception -> 0x0068 }
        r2 = r2.getInt(r4, r3);	 Catch:{ Exception -> 0x0068 }
        r2 = com.tencent.smtt.sdk.TbsDownloader.b(r2);	 Catch:{ Exception -> 0x0068 }
        if (r2 == 0) goto L_0x0042;	 Catch:{ Exception -> 0x0068 }
    L_0x0039:
        r5 = r2.exists();	 Catch:{ Exception -> 0x0068 }
        if (r5 == 0) goto L_0x0042;	 Catch:{ Exception -> 0x0068 }
    L_0x003f:
        com.tencent.smtt.utils.FileUtil.b(r2, r1);	 Catch:{ Exception -> 0x0068 }
    L_0x0042:
        r2 = r8.h;	 Catch:{ Exception -> 0x0068 }
        r5 = 0;	 Catch:{ Exception -> 0x0068 }
        r7 = r8.h;	 Catch:{ Exception -> 0x0068 }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ Exception -> 0x0068 }
        r7 = r7.mPreferences;	 Catch:{ Exception -> 0x0068 }
        r3 = r7.getInt(r4, r3);	 Catch:{ Exception -> 0x0068 }
        r1 = com.tencent.smtt.utils.a.a(r2, r1, r5, r3);	 Catch:{ Exception -> 0x0068 }
        if (r1 == 0) goto L_0x0068;	 Catch:{ Exception -> 0x0068 }
    L_0x0058:
        r1 = "verifyAndInstallDecoupleCoreFromBackup #3";	 Catch:{ Exception -> 0x0068 }
        com.tencent.smtt.utils.TbsLog.i(r0, r1);	 Catch:{ Exception -> 0x0068 }
        r0 = com.tencent.smtt.sdk.o.a();	 Catch:{ Exception -> 0x0068 }
        r1 = r8.h;	 Catch:{ Exception -> 0x0068 }
        r0 = r0.e(r1);	 Catch:{ Exception -> 0x0068 }
        return r0;
    L_0x0068:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.a():boolean");
    }

    public boolean a(boolean z, boolean z2) {
        if (VERSION.SDK_INT == 23) {
            return false;
        }
        String str;
        int i = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        int i2 = o.a().i(this.h);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            str = "by default key";
        } else {
            str = "by new key";
        }
        this.a = str;
        if (i != 0) {
            if (i != i2) {
                String str2 = TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON;
                if (z2) {
                    Object obj;
                    File i3;
                    File a = TbsDownloader.a(i);
                    if (a != null && a.exists()) {
                        File file = new File(FileUtil.a(this.h, 4), TbsDownloader.getOverSea(this.h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                        try {
                            if (TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1) {
                                FileUtil.b(a, file);
                                obj = 1;
                                i3 = i();
                                if (i3 != null || !i3.exists() || !a(i3)) {
                                    j();
                                    if (!(a == null || !a.exists() || a.a(this.h, a, 0, i) || a == null || !a.exists())) {
                                        FileUtil.b(a);
                                    }
                                } else if (b(i)) {
                                    TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str2, Integer.valueOf(-214));
                                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-214);
                                    d(false);
                                    if (obj != null) {
                                        TbsLogReport instance;
                                        EventType eventType;
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("use local backup apk in startDownload");
                                        stringBuilder.append(this.a);
                                        a(100, stringBuilder.toString(), true);
                                        if (TbsDownloader.a(this.h)) {
                                            instance = TbsLogReport.getInstance(this.h);
                                            eventType = EventType.TYPE_DOWNLOAD_DECOUPLE;
                                        } else {
                                            instance = TbsLogReport.getInstance(this.h);
                                            eventType = EventType.TYPE_DOWNLOAD;
                                        }
                                        instance.eventReport(eventType, this.w);
                                        this.w.resetArgs();
                                    }
                                    return true;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    obj = null;
                    i3 = i();
                    if (i3 != null) {
                    }
                    j();
                    FileUtil.b(a);
                }
                if (c(false, z2)) {
                    TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str2, Integer.valueOf(-214));
                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-214);
                    d(false);
                    return true;
                } else if (!(e(true) || e(true))) {
                    TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader] delete file failed!");
                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-301);
                }
            }
        }
        return false;
    }

    public void b() {
        this.s = true;
        if (TbsShareManager.isThirdPartyApp(this.h)) {
            TbsLogReport instance;
            EventType eventType;
            TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.h).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            if (TbsDownloader.a(this.h)) {
                instance = TbsLogReport.getInstance(this.h);
                eventType = EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                instance = TbsLogReport.getInstance(this.h);
                eventType = EventType.TYPE_DOWNLOAD;
            }
            instance.eventReport(eventType, tbsLogInfo);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(boolean r38, boolean r39) {
        /*
        r37 = this;
        r1 = r37;
        r2 = r38;
        r3 = "tbs_downloadstarttime";
        r4 = com.tencent.smtt.sdk.o.a();
        r5 = r1.h;
        r4 = r4.c(r5);
        r5 = 0;
        if (r4 == 0) goto L_0x0023;
    L_0x0013:
        if (r2 != 0) goto L_0x0023;
    L_0x0015:
        com.tencent.smtt.sdk.TbsDownloader.a = r5;
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r3 = -322; // 0xfffffffffffffebe float:NaN double:NaN;
        r2.setDownloadInterruptCode(r3);
        return;
    L_0x0023:
        r4 = r1.h;
        r4 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r4);
        r4 = r4.mPreferences;
        r6 = "tbs_responsecode";
        r4 = r4.getInt(r6, r5);
        r6 = 2;
        r7 = 1;
        if (r4 == r7) goto L_0x003d;
    L_0x0035:
        if (r4 == r6) goto L_0x003d;
    L_0x0037:
        r8 = 4;
        if (r4 != r8) goto L_0x003b;
    L_0x003a:
        goto L_0x003d;
    L_0x003b:
        r4 = 0;
        goto L_0x003e;
    L_0x003d:
        r4 = 1;
    L_0x003e:
        if (r39 != 0) goto L_0x0049;
    L_0x0040:
        r8 = r1.a(r2, r4);
        if (r8 == 0) goto L_0x0049;
    L_0x0046:
        com.tencent.smtt.sdk.TbsDownloader.a = r5;
        return;
    L_0x0049:
        r1.D = r2;
        r8 = r1.h;
        r8 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r8);
        r8 = r8.mPreferences;
        r9 = 0;
        r10 = "tbs_downloadurl";
        r8 = r8.getString(r10, r9);
        r1.i = r8;
        r8 = r1.h;
        r8 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r8);
        r8 = r8.mPreferences;
        r10 = "tbs_downloadurl_list";
        r8 = r8.getString(r10, r9);
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r11 = "backupUrlStrings:";
        r10.append(r11);
        r10.append(r8);
        r10 = r10.toString();
        r11 = "TbsDownload";
        com.tencent.smtt.utils.TbsLog.i(r11, r10, r7);
        r1.b = r9;
        r1.c = r5;
        if (r2 != 0) goto L_0x00a0;
    L_0x0086:
        if (r8 == 0) goto L_0x00a0;
    L_0x0088:
        r10 = r8.trim();
        r12 = "";
        r10 = r12.equals(r10);
        if (r10 != 0) goto L_0x00a0;
    L_0x0094:
        r10 = r8.trim();
        r12 = ";";
        r10 = r10.split(r12);
        r1.b = r10;
    L_0x00a0:
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r12 = "[TbsApkDownloader.startDownload] mDownloadUrl=";
        r10.append(r12);
        r12 = r1.i;
        r10.append(r12);
        r12 = " backupUrlStrings=";
        r10.append(r12);
        r10.append(r8);
        r8 = " mLocation=";
        r10.append(r8);
        r8 = r1.k;
        r10.append(r8);
        r8 = " mCanceled=";
        r10.append(r8);
        r8 = r1.s;
        r10.append(r8);
        r8 = " mHttpRequest=";
        r10.append(r8);
        r8 = r1.u;
        r10.append(r8);
        r8 = r10.toString();
        com.tencent.smtt.utils.TbsLog.i(r11, r8);
        r8 = r1.i;
        r10 = 110; // 0x6e float:1.54E-43 double:5.43E-322;
        if (r8 != 0) goto L_0x00f7;
    L_0x00e2:
        r8 = r1.k;
        if (r8 != 0) goto L_0x00f7;
    L_0x00e6:
        r2 = com.tencent.smtt.sdk.QbSdk.m;
        r2.onDownloadFinish(r10);
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r3 = -302; // 0xfffffffffffffed2 float:NaN double:NaN;
        r2.setDownloadInterruptCode(r3);
        return;
    L_0x00f7:
        r8 = r1.u;
        if (r8 == 0) goto L_0x0110;
    L_0x00fb:
        r8 = r1.s;
        if (r8 != 0) goto L_0x0110;
    L_0x00ff:
        r2 = com.tencent.smtt.sdk.QbSdk.m;
        r2.onDownloadFinish(r10);
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r3 = -303; // 0xfffffffffffffed1 float:NaN double:NaN;
        r2.setDownloadInterruptCode(r3);
        return;
    L_0x0110:
        r8 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        if (r2 != 0) goto L_0x0136;
    L_0x0114:
        r12 = r1.B;
        r13 = r1.h;
        r13 = com.tencent.smtt.utils.Apn.getWifiSSID(r13);
        r12 = r12.contains(r13);
        if (r12 == 0) goto L_0x0136;
    L_0x0122:
        r2 = "[TbsApkDownloader.startDownload] WIFI Unavailable";
        com.tencent.smtt.utils.TbsLog.i(r11, r2);
        r2 = com.tencent.smtt.sdk.QbSdk.m;
        r2.onDownloadFinish(r10);
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2.setDownloadInterruptCode(r8);
        return;
    L_0x0136:
        r37.g();
        r10 = "STEP 1/2 begin downloading...";
        com.tencent.smtt.utils.TbsLog.i(r11, r10, r7);
        r10 = r1.h;
        r10 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r10);
        r12 = r10.getDownloadMaxflow();
        r10 = r1.h;
        r10 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r10);
        r10 = r10.mPreferences;
        r14 = 0;
        r6 = "tbs_downloadflow";
        r16 = r10.getLong(r6, r14);
        if (r2 == 0) goto L_0x015d;
    L_0x015a:
        r10 = f;
        goto L_0x015f;
    L_0x015d:
        r10 = e;
    L_0x015f:
        r1.C = r10;
        r18 = r16;
        r10 = 0;
    L_0x0164:
        r8 = r1.q;
        r5 = r1.C;
        if (r8 <= r5) goto L_0x016d;
    L_0x016a:
        r5 = r10;
        goto L_0x0659;
    L_0x016d:
        r5 = r1.r;
        r8 = 8;
        if (r5 <= r8) goto L_0x0184;
    L_0x0173:
        r2 = 123; // 0x7b float:1.72E-43 double:6.1E-322;
        r1.a(r2, r9, r7);
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r3 = -306; // 0xfffffffffffffece float:NaN double:NaN;
        r2.setDownloadInterruptCode(r3);
        goto L_0x016a;
    L_0x0184:
        r20 = java.lang.System.currentTimeMillis();
        if (r2 != 0) goto L_0x025b;
    L_0x018a:
        r5 = r1.h;	 Catch:{ all -> 0x0251 }
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r5);	 Catch:{ all -> 0x0251 }
        r5 = r5.mPreferences;	 Catch:{ all -> 0x0251 }
        r22 = r5.getLong(r3, r14);	 Catch:{ all -> 0x0251 }
        r22 = r20 - r22;
        r24 = 86400000; // 0x5265c00 float:7.82218E-36 double:4.2687272E-316;
        r5 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1));
        if (r5 <= 0) goto L_0x01cc;
    L_0x019f:
        r5 = "[TbsApkDownloader.startDownload] OVER DOWNLOAD_PERIOD";
        com.tencent.smtt.utils.TbsLog.i(r11, r5);	 Catch:{ all -> 0x0266 }
        r5 = r1.h;	 Catch:{ all -> 0x0266 }
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r5);	 Catch:{ all -> 0x0266 }
        r5 = r5.mSyncMap;	 Catch:{ all -> 0x0266 }
        r8 = java.lang.Long.valueOf(r20);	 Catch:{ all -> 0x0266 }
        r5.put(r3, r8);	 Catch:{ all -> 0x0266 }
        r5 = r1.h;	 Catch:{ all -> 0x0266 }
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r5);	 Catch:{ all -> 0x0266 }
        r5 = r5.mSyncMap;	 Catch:{ all -> 0x0266 }
        r8 = java.lang.Long.valueOf(r14);	 Catch:{ all -> 0x0266 }
        r5.put(r6, r8);	 Catch:{ all -> 0x0266 }
        r5 = r1.h;	 Catch:{ all -> 0x0266 }
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r5);	 Catch:{ all -> 0x0266 }
        r5.commit();	 Catch:{ all -> 0x0266 }
        goto L_0x0217;
    L_0x01cc:
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0251 }
        r5.<init>();	 Catch:{ all -> 0x0251 }
        r8 = "[TbsApkDownloader.startDownload] downloadFlow=";
        r5.append(r8);	 Catch:{ all -> 0x0251 }
        r14 = r18;
        r5.append(r14);	 Catch:{ all -> 0x0245 }
        r5 = r5.toString();	 Catch:{ all -> 0x0245 }
        com.tencent.smtt.utils.TbsLog.i(r11, r5);	 Catch:{ all -> 0x0245 }
        r5 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1));
        if (r5 < 0) goto L_0x0217;
    L_0x01e6:
        r5 = "STEP 1/2 begin downloading...failed because you exceeded max flow!";
        com.tencent.smtt.utils.TbsLog.i(r11, r5, r7);	 Catch:{ all -> 0x0245 }
        r5 = 112; // 0x70 float:1.57E-43 double:5.53E-322;
        r1.a(r5, r9, r7);	 Catch:{ all -> 0x0245 }
        r5 = r1.h;	 Catch:{ all -> 0x0245 }
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r5);	 Catch:{ all -> 0x0245 }
        r8 = -307; // 0xfffffffffffffecd float:NaN double:NaN;
        r5.setDownloadInterruptCode(r8);	 Catch:{ all -> 0x0245 }
        if (r2 != 0) goto L_0x016a;
    L_0x01fd:
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2 = r2.mSyncMap;
        r3 = java.lang.Long.valueOf(r14);
    L_0x0209:
        r2.put(r6, r3);
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2.commit();
        goto L_0x016a;
    L_0x0217:
        r18 = r14;
        r5 = r1.h;	 Catch:{ all -> 0x0266 }
        r5 = com.tencent.smtt.utils.FileUtil.b(r5);	 Catch:{ all -> 0x0266 }
        if (r5 != 0) goto L_0x025d;
    L_0x0221:
        r5 = "DownloadBegin FreeSpace too small";
        com.tencent.smtt.utils.TbsLog.i(r11, r5, r7);	 Catch:{ all -> 0x0266 }
        r5 = 105; // 0x69 float:1.47E-43 double:5.2E-322;
        r1.a(r5, r9, r7);	 Catch:{ all -> 0x0266 }
        r5 = r1.h;	 Catch:{ all -> 0x0266 }
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r5);	 Catch:{ all -> 0x0266 }
        r8 = -308; // 0xfffffffffffffecc float:NaN double:NaN;
        r5.setDownloadInterruptCode(r8);	 Catch:{ all -> 0x0266 }
        if (r2 != 0) goto L_0x016a;
    L_0x0238:
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2 = r2.mSyncMap;
        r3 = java.lang.Long.valueOf(r18);
        goto L_0x0209;
    L_0x0245:
        r0 = move-exception;
        r28 = r3;
        r32 = r4;
        r8 = r6;
        r35 = r12;
        r18 = r14;
        goto L_0x0ae9;
    L_0x0251:
        r0 = move-exception;
        r14 = r18;
    L_0x0254:
        r28 = r3;
        r32 = r4;
    L_0x0258:
        r8 = r6;
        goto L_0x0ae7;
    L_0x025b:
        r14 = r18;
    L_0x025d:
        r1.z = r7;	 Catch:{ all -> 0x0adf }
        r5 = r1.k;	 Catch:{ all -> 0x0adf }
        if (r5 == 0) goto L_0x0268;
    L_0x0263:
        r5 = r1.k;	 Catch:{ all -> 0x0266 }
        goto L_0x026a;
    L_0x0266:
        r0 = move-exception;
        goto L_0x0254;
    L_0x0268:
        r5 = r1.i;	 Catch:{ all -> 0x0adf }
    L_0x026a:
        r8 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0adf }
        r8.<init>();	 Catch:{ all -> 0x0adf }
        r14 = "try url:";
        r8.append(r14);	 Catch:{ all -> 0x0adf }
        r8.append(r5);	 Catch:{ all -> 0x0adf }
        r14 = ",mRetryTimes:";
        r8.append(r14);	 Catch:{ all -> 0x0adf }
        r14 = r1.q;	 Catch:{ all -> 0x0adf }
        r8.append(r14);	 Catch:{ all -> 0x0adf }
        r8 = r8.toString();	 Catch:{ all -> 0x0adf }
        com.tencent.smtt.utils.TbsLog.i(r11, r8, r7);	 Catch:{ all -> 0x0adf }
        r8 = r1.j;	 Catch:{ all -> 0x0adf }
        r8 = r5.equals(r8);	 Catch:{ all -> 0x0adf }
        if (r8 != 0) goto L_0x0295;
    L_0x0290:
        r8 = r1.w;	 Catch:{ all -> 0x0266 }
        r8.setDownloadUrl(r5);	 Catch:{ all -> 0x0266 }
    L_0x0295:
        r1.j = r5;	 Catch:{ all -> 0x0adf }
        r1.a(r5);	 Catch:{ all -> 0x0adf }
        r5 = r1.p;	 Catch:{ all -> 0x0adf }
        if (r5 != 0) goto L_0x0343;
    L_0x029e:
        r14 = r37.l();	 Catch:{ all -> 0x033f }
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x033f }
        r5.<init>();	 Catch:{ all -> 0x033f }
        r8 = "[TbsApkDownloader.startDownload] range=";
        r5.append(r8);	 Catch:{ all -> 0x033f }
        r5.append(r14);	 Catch:{ all -> 0x033f }
        r5 = r5.toString();	 Catch:{ all -> 0x033f }
        com.tencent.smtt.utils.TbsLog.i(r11, r5);	 Catch:{ all -> 0x033f }
        r5 = r10;
        r9 = r1.m;	 Catch:{ all -> 0x0337 }
        r23 = 0;
        r25 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1));
        if (r25 > 0) goto L_0x02f3;
    L_0x02bf:
        r9 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0337 }
        r9.<init>();	 Catch:{ all -> 0x0337 }
        r10 = "STEP 1/2 begin downloading...current";
        r9.append(r10);	 Catch:{ all -> 0x0337 }
        r9.append(r14);	 Catch:{ all -> 0x0337 }
        r9 = r9.toString();	 Catch:{ all -> 0x0337 }
        com.tencent.smtt.utils.TbsLog.i(r11, r9, r7);	 Catch:{ all -> 0x0337 }
        r9 = r1.u;	 Catch:{ all -> 0x0337 }
        r10 = "Range";
        r8 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0337 }
        r8.<init>();	 Catch:{ all -> 0x0337 }
        r7 = "bytes=";
        r8.append(r7);	 Catch:{ all -> 0x0337 }
        r8.append(r14);	 Catch:{ all -> 0x0337 }
        r7 = "-";
        r8.append(r7);	 Catch:{ all -> 0x0337 }
        r7 = r8.toString();	 Catch:{ all -> 0x0337 }
        r9.setRequestProperty(r10, r7);	 Catch:{ all -> 0x0337 }
        r26 = r14;
        goto L_0x0346;
    L_0x02f3:
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0337 }
        r7.<init>();	 Catch:{ all -> 0x0337 }
        r8 = "#1 STEP 1/2 begin downloading...current/total=";
        r7.append(r8);	 Catch:{ all -> 0x0337 }
        r7.append(r14);	 Catch:{ all -> 0x0337 }
        r8 = "/";
        r7.append(r8);	 Catch:{ all -> 0x0337 }
        r8 = r1.m;	 Catch:{ all -> 0x0337 }
        r7.append(r8);	 Catch:{ all -> 0x0337 }
        r7 = r7.toString();	 Catch:{ all -> 0x0337 }
        r8 = 1;
        com.tencent.smtt.utils.TbsLog.i(r11, r7, r8);	 Catch:{ all -> 0x0337 }
        r7 = r1.u;	 Catch:{ all -> 0x0337 }
        r8 = "Range";
        r9 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0337 }
        r9.<init>();	 Catch:{ all -> 0x0337 }
        r10 = "bytes=";
        r9.append(r10);	 Catch:{ all -> 0x0337 }
        r9.append(r14);	 Catch:{ all -> 0x0337 }
        r10 = "-";
        r9.append(r10);	 Catch:{ all -> 0x0337 }
        r26 = r14;
        r14 = r1.m;	 Catch:{ all -> 0x0337 }
        r9.append(r14);	 Catch:{ all -> 0x0337 }
        r9 = r9.toString();	 Catch:{ all -> 0x0337 }
        r7.setRequestProperty(r8, r9);	 Catch:{ all -> 0x0337 }
        goto L_0x0346;
    L_0x0337:
        r0 = move-exception;
        r28 = r3;
        r32 = r4;
        r10 = r5;
        goto L_0x0258;
    L_0x033f:
        r0 = move-exception;
        r5 = r10;
        goto L_0x0254;
    L_0x0343:
        r5 = r10;
        r26 = 0;
    L_0x0346:
        r7 = r1.w;	 Catch:{ all -> 0x0acf }
        r8 = 0;
        r10 = (r26 > r8 ? 1 : (r26 == r8 ? 0 : -1));
        if (r10 != 0) goto L_0x0350;
    L_0x034e:
        r8 = 0;
        goto L_0x0351;
    L_0x0350:
        r8 = 1;
    L_0x0351:
        r7.setDownloadCancel(r8);	 Catch:{ all -> 0x0acf }
        r7 = r1.h;	 Catch:{ all -> 0x0acf }
        r7 = com.tencent.smtt.utils.Apn.getApnType(r7);	 Catch:{ all -> 0x0acf }
        r8 = r1.h;	 Catch:{ all -> 0x0acf }
        r8 = com.tencent.smtt.utils.Apn.getApnInfo(r8);	 Catch:{ all -> 0x0acf }
        r9 = r1.x;	 Catch:{ all -> 0x0acf }
        if (r9 != 0) goto L_0x036e;
    L_0x0364:
        r9 = r1.y;	 Catch:{ all -> 0x0337 }
        r10 = -1;
        if (r9 != r10) goto L_0x036e;
    L_0x0369:
        r1.x = r8;	 Catch:{ all -> 0x0337 }
        r1.y = r7;	 Catch:{ all -> 0x0337 }
        goto L_0x0384;
    L_0x036e:
        r9 = r1.y;	 Catch:{ all -> 0x0acf }
        if (r7 != r9) goto L_0x037a;
    L_0x0372:
        r9 = r1.x;	 Catch:{ all -> 0x0337 }
        r9 = r8.equals(r9);	 Catch:{ all -> 0x0337 }
        if (r9 != 0) goto L_0x0384;
    L_0x037a:
        r9 = r1.w;	 Catch:{ all -> 0x0acf }
        r10 = 0;
        r9.setNetworkChange(r10);	 Catch:{ all -> 0x0acf }
        r1.x = r8;	 Catch:{ all -> 0x0acf }
        r1.y = r7;	 Catch:{ all -> 0x0acf }
    L_0x0384:
        r7 = r1.q;	 Catch:{ all -> 0x0acf }
        r8 = 1;
        if (r7 < r8) goto L_0x0392;
    L_0x0389:
        r7 = r1.u;	 Catch:{ all -> 0x0337 }
        r8 = "Referer";
        r9 = r1.i;	 Catch:{ all -> 0x0337 }
        r7.addRequestProperty(r8, r9);	 Catch:{ all -> 0x0337 }
    L_0x0392:
        r7 = r1.u;	 Catch:{ all -> 0x0acf }
        r7 = r7.getResponseCode();	 Catch:{ all -> 0x0acf }
        r8 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0acf }
        r8.<init>();	 Catch:{ all -> 0x0acf }
        r9 = "[TbsApkDownloader.startDownload] responseCode=";
        r8.append(r9);	 Catch:{ all -> 0x0acf }
        r8.append(r7);	 Catch:{ all -> 0x0acf }
        r8 = r8.toString();	 Catch:{ all -> 0x0acf }
        com.tencent.smtt.utils.TbsLog.i(r11, r8);	 Catch:{ all -> 0x0acf }
        r8 = r1.w;	 Catch:{ all -> 0x0acf }
        r8.setHttpCode(r7);	 Catch:{ all -> 0x0acf }
        if (r2 != 0) goto L_0x03e6;
    L_0x03b3:
        r8 = r1.h;	 Catch:{ all -> 0x0337 }
        r8 = com.tencent.smtt.sdk.TbsDownloader.getOverSea(r8);	 Catch:{ all -> 0x0337 }
        if (r8 != 0) goto L_0x03e6;
    L_0x03bb:
        r8 = r1.h;	 Catch:{ all -> 0x0337 }
        r8 = com.tencent.smtt.utils.Apn.getApnType(r8);	 Catch:{ all -> 0x0337 }
        r9 = 3;
        if (r8 != r9) goto L_0x03cc;
    L_0x03c4:
        r8 = r1.h;	 Catch:{ all -> 0x0337 }
        r8 = com.tencent.smtt.utils.Apn.getApnType(r8);	 Catch:{ all -> 0x0337 }
        if (r8 != 0) goto L_0x03e6;
    L_0x03cc:
        r8 = com.tencent.smtt.sdk.QbSdk.getDownloadWithoutWifi();	 Catch:{ all -> 0x0337 }
        if (r8 != 0) goto L_0x03e6;
    L_0x03d2:
        r37.b();	 Catch:{ all -> 0x0337 }
        r8 = com.tencent.smtt.sdk.QbSdk.m;	 Catch:{ all -> 0x0337 }
        if (r8 == 0) goto L_0x03e0;
    L_0x03d9:
        r8 = com.tencent.smtt.sdk.QbSdk.m;	 Catch:{ all -> 0x0337 }
        r9 = 111; // 0x6f float:1.56E-43 double:5.5E-322;
        r8.onDownloadFinish(r9);	 Catch:{ all -> 0x0337 }
    L_0x03e0:
        r8 = "Download is canceled due to NOT_WIFI error!";
        r9 = 0;
        com.tencent.smtt.utils.TbsLog.i(r11, r8, r9);	 Catch:{ all -> 0x0337 }
    L_0x03e6:
        r8 = r1.s;	 Catch:{ all -> 0x0acf }
        if (r8 == 0) goto L_0x0411;
    L_0x03ea:
        r7 = r1.h;	 Catch:{ all -> 0x0337 }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ all -> 0x0337 }
        r8 = -309; // 0xfffffffffffffecb float:NaN double:NaN;
        r7.setDownloadInterruptCode(r8);	 Catch:{ all -> 0x0337 }
        if (r2 != 0) goto L_0x0659;
    L_0x03f7:
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2 = r2.mSyncMap;
        r3 = java.lang.Long.valueOf(r18);
        r2.put(r6, r3);
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2.commit();
        goto L_0x0659;
    L_0x0411:
        r8 = 200; // 0xc8 float:2.8E-43 double:9.9E-322;
        if (r7 == r8) goto L_0x0587;
    L_0x0415:
        r8 = 206; // 0xce float:2.89E-43 double:1.02E-321;
        if (r7 != r8) goto L_0x041b;
    L_0x0419:
        goto L_0x0587;
    L_0x041b:
        r8 = 300; // 0x12c float:4.2E-43 double:1.48E-321;
        if (r7 < r8) goto L_0x0461;
    L_0x041f:
        r8 = 307; // 0x133 float:4.3E-43 double:1.517E-321;
        if (r7 > r8) goto L_0x0461;
    L_0x0423:
        r7 = r1.u;	 Catch:{ all -> 0x0337 }
        r8 = "Location";
        r7 = r7.getHeaderField(r8);	 Catch:{ all -> 0x0337 }
        r8 = android.text.TextUtils.isEmpty(r7);	 Catch:{ all -> 0x0337 }
        if (r8 != 0) goto L_0x044c;
    L_0x0431:
        r1.k = r7;	 Catch:{ all -> 0x0337 }
        r7 = r1.r;	 Catch:{ all -> 0x0337 }
        r8 = 1;
        r7 = r7 + r8;
        r1.r = r7;	 Catch:{ all -> 0x0337 }
        if (r2 != 0) goto L_0x060d;
    L_0x043b:
        r7 = r1.h;
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);
        r7 = r7.mSyncMap;
        r8 = java.lang.Long.valueOf(r18);
        r7.put(r6, r8);
        goto L_0x04f4;
    L_0x044c:
        r7 = 124; // 0x7c float:1.74E-43 double:6.13E-322;
        r8 = 0;
        r9 = 1;
        r1.a(r7, r8, r9);	 Catch:{ all -> 0x0337 }
        r7 = r1.h;	 Catch:{ all -> 0x0337 }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ all -> 0x0337 }
        r9 = -312; // 0xfffffffffffffec8 float:NaN double:NaN;
        r7.setDownloadInterruptCode(r9);	 Catch:{ all -> 0x0337 }
        if (r2 != 0) goto L_0x0659;
    L_0x0460:
        goto L_0x03f7;
    L_0x0461:
        r9 = 102; // 0x66 float:1.43E-43 double:5.04E-322;
        r10 = java.lang.String.valueOf(r7);	 Catch:{ all -> 0x0337 }
        r14 = 0;
        r1.a(r9, r10, r14);	 Catch:{ all -> 0x0337 }
        r9 = 416; // 0x1a0 float:5.83E-43 double:2.055E-321;
        if (r7 != r9) goto L_0x04c0;
    L_0x046f:
        r9 = 1;
        r7 = r1.c(r9, r4);	 Catch:{ all -> 0x0337 }
        if (r7 == 0) goto L_0x04ad;
    L_0x0476:
        r5 = r1.h;	 Catch:{ all -> 0x04a0 }
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r5);	 Catch:{ all -> 0x04a0 }
        r7 = -214; // 0xffffffffffffff2a float:NaN double:NaN;
        r5.setDownloadInterruptCode(r7);	 Catch:{ all -> 0x04a0 }
        if (r2 != 0) goto L_0x049b;
    L_0x0483:
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2 = r2.mSyncMap;
        r3 = java.lang.Long.valueOf(r18);
        r2.put(r6, r3);
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2.commit();
    L_0x049b:
        r32 = r4;
        r10 = 1;
        goto L_0x0b52;
    L_0x04a0:
        r0 = move-exception;
        r28 = r3;
        r32 = r4;
        r8 = r6;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r10 = 1;
        goto L_0x0aeb;
    L_0x04ad:
        r7 = 0;
        r1.e(r7);	 Catch:{ all -> 0x0337 }
        r7 = r1.h;	 Catch:{ all -> 0x0337 }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ all -> 0x0337 }
        r9 = -313; // 0xfffffffffffffec7 float:NaN double:NaN;
        r7.setDownloadInterruptCode(r9);	 Catch:{ all -> 0x0337 }
        if (r2 != 0) goto L_0x0659;
    L_0x04be:
        goto L_0x03f7;
    L_0x04c0:
        r9 = 403; // 0x193 float:5.65E-43 double:1.99E-321;
        if (r7 == r9) goto L_0x04c8;
    L_0x04c4:
        r9 = 406; // 0x196 float:5.69E-43 double:2.006E-321;
        if (r7 != r9) goto L_0x04df;
    L_0x04c8:
        r9 = r1.m;	 Catch:{ all -> 0x0337 }
        r14 = -1;
        r17 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1));
        if (r17 != 0) goto L_0x04df;
    L_0x04d0:
        r7 = r1.h;	 Catch:{ all -> 0x0337 }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ all -> 0x0337 }
        r9 = -314; // 0xfffffffffffffec6 float:NaN double:NaN;
        r7.setDownloadInterruptCode(r9);	 Catch:{ all -> 0x0337 }
        if (r2 != 0) goto L_0x0659;
    L_0x04dd:
        goto L_0x03f7;
    L_0x04df:
        r9 = 202; // 0xca float:2.83E-43 double:1.0E-321;
        if (r7 != r9) goto L_0x04ff;
    L_0x04e3:
        if (r2 != 0) goto L_0x060d;
    L_0x04e5:
        r7 = r1.h;
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);
        r7 = r7.mSyncMap;
        r9 = java.lang.Long.valueOf(r18);
        r7.put(r6, r9);
    L_0x04f4:
        r7 = r1.h;
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);
        r7.commit();
        goto L_0x060d;
    L_0x04ff:
        r9 = r1.q;	 Catch:{ all -> 0x0337 }
        r10 = r1.C;	 Catch:{ all -> 0x0337 }
        if (r9 >= r10) goto L_0x052e;
    L_0x0505:
        r9 = 503; // 0x1f7 float:7.05E-43 double:2.485E-321;
        if (r7 != r9) goto L_0x052e;
    L_0x0509:
        r7 = r1.u;	 Catch:{ all -> 0x0337 }
        r9 = "Retry-After";
        r7 = r7.getHeaderField(r9);	 Catch:{ all -> 0x0337 }
        r9 = java.lang.Long.parseLong(r7);	 Catch:{ all -> 0x0337 }
        r1.a(r9);	 Catch:{ all -> 0x0337 }
        r7 = r1.s;	 Catch:{ all -> 0x0337 }
        if (r7 == 0) goto L_0x052b;
    L_0x051c:
        r7 = r1.h;	 Catch:{ all -> 0x0337 }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ all -> 0x0337 }
        r9 = -309; // 0xfffffffffffffecb float:NaN double:NaN;
        r7.setDownloadInterruptCode(r9);	 Catch:{ all -> 0x0337 }
        if (r2 != 0) goto L_0x0659;
    L_0x0529:
        goto L_0x03f7;
    L_0x052b:
        if (r2 != 0) goto L_0x060d;
    L_0x052d:
        goto L_0x04e5;
    L_0x052e:
        r9 = r1.q;	 Catch:{ all -> 0x0337 }
        r10 = r1.C;	 Catch:{ all -> 0x0337 }
        if (r9 >= r10) goto L_0x055f;
    L_0x0534:
        r9 = 408; // 0x198 float:5.72E-43 double:2.016E-321;
        if (r7 == r9) goto L_0x0544;
    L_0x0538:
        r9 = 504; // 0x1f8 float:7.06E-43 double:2.49E-321;
        if (r7 == r9) goto L_0x0544;
    L_0x053c:
        r9 = 502; // 0x1f6 float:7.03E-43 double:2.48E-321;
        if (r7 == r9) goto L_0x0544;
    L_0x0540:
        r9 = 408; // 0x198 float:5.72E-43 double:2.016E-321;
        if (r7 != r9) goto L_0x055f;
    L_0x0544:
        r9 = 0;
        r1.a(r9);	 Catch:{ all -> 0x0337 }
        r7 = r1.s;	 Catch:{ all -> 0x0337 }
        if (r7 == 0) goto L_0x055c;
    L_0x054d:
        r7 = r1.h;	 Catch:{ all -> 0x0337 }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ all -> 0x0337 }
        r9 = -309; // 0xfffffffffffffecb float:NaN double:NaN;
        r7.setDownloadInterruptCode(r9);	 Catch:{ all -> 0x0337 }
        if (r2 != 0) goto L_0x0659;
    L_0x055a:
        goto L_0x03f7;
    L_0x055c:
        if (r2 != 0) goto L_0x060d;
    L_0x055e:
        goto L_0x04e5;
    L_0x055f:
        r9 = r37.l();	 Catch:{ all -> 0x0337 }
        r14 = 0;
        r17 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1));
        if (r17 > 0) goto L_0x0578;
    L_0x0569:
        r9 = r1.p;	 Catch:{ all -> 0x0337 }
        if (r9 != 0) goto L_0x0578;
    L_0x056d:
        r9 = 410; // 0x19a float:5.75E-43 double:2.026E-321;
        if (r7 == r9) goto L_0x0578;
    L_0x0571:
        r7 = 1;
        r1.p = r7;	 Catch:{ all -> 0x0337 }
        if (r2 != 0) goto L_0x060d;
    L_0x0576:
        goto L_0x04e5;
    L_0x0578:
        r7 = r1.h;	 Catch:{ all -> 0x0337 }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ all -> 0x0337 }
        r9 = -315; // 0xfffffffffffffec5 float:NaN double:NaN;
        r7.setDownloadInterruptCode(r9);	 Catch:{ all -> 0x0337 }
        if (r2 != 0) goto L_0x0659;
    L_0x0585:
        goto L_0x03f7;
    L_0x0587:
        r7 = r1.u;	 Catch:{ all -> 0x0acf }
        r7 = r7.getContentLength();	 Catch:{ all -> 0x0acf }
        r9 = (long) r7;	 Catch:{ all -> 0x0acf }
        r9 = r9 + r26;
        r1.m = r9;	 Catch:{ all -> 0x0acf }
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0acf }
        r7.<init>();	 Catch:{ all -> 0x0acf }
        r9 = "[TbsApkDownloader.startDownload] mContentLength=";
        r7.append(r9);	 Catch:{ all -> 0x0acf }
        r9 = r1.m;	 Catch:{ all -> 0x0acf }
        r7.append(r9);	 Catch:{ all -> 0x0acf }
        r7 = r7.toString();	 Catch:{ all -> 0x0acf }
        com.tencent.smtt.utils.TbsLog.i(r11, r7);	 Catch:{ all -> 0x0acf }
        r7 = r1.w;	 Catch:{ all -> 0x0acf }
        r9 = r1.m;	 Catch:{ all -> 0x0acf }
        r7.setPkgSize(r9);	 Catch:{ all -> 0x0acf }
        r7 = r1.h;	 Catch:{ all -> 0x0acf }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ all -> 0x0acf }
        r7 = r7.mPreferences;	 Catch:{ all -> 0x0acf }
        r9 = "tbs_apkfilesize";
        r14 = 0;
        r9 = r7.getLong(r9, r14);	 Catch:{ all -> 0x0acf }
        r7 = (r9 > r14 ? 1 : (r9 == r14 ? 0 : -1));
        if (r7 == 0) goto L_0x065e;
    L_0x05c3:
        r14 = r1.m;	 Catch:{ all -> 0x0337 }
        r7 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1));
        if (r7 == 0) goto L_0x065e;
    L_0x05c9:
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0337 }
        r7.<init>();	 Catch:{ all -> 0x0337 }
        r14 = "DownloadBegin tbsApkFileSize=";
        r7.append(r14);	 Catch:{ all -> 0x0337 }
        r7.append(r9);	 Catch:{ all -> 0x0337 }
        r14 = "  but contentLength=";
        r7.append(r14);	 Catch:{ all -> 0x0337 }
        r14 = r1.m;	 Catch:{ all -> 0x0337 }
        r7.append(r14);	 Catch:{ all -> 0x0337 }
        r7 = r7.toString();	 Catch:{ all -> 0x0337 }
        r14 = 1;
        com.tencent.smtt.utils.TbsLog.i(r11, r7, r14);	 Catch:{ all -> 0x0337 }
        if (r2 != 0) goto L_0x0642;
    L_0x05ea:
        r7 = r37.o();	 Catch:{ all -> 0x0337 }
        if (r7 != 0) goto L_0x05fe;
    L_0x05f0:
        r7 = com.tencent.smtt.sdk.QbSdk.getDownloadWithoutWifi();	 Catch:{ all -> 0x0337 }
        if (r7 == 0) goto L_0x0642;
    L_0x05f6:
        r7 = r1.h;	 Catch:{ all -> 0x0337 }
        r7 = com.tencent.smtt.utils.Apn.isNetworkAvailable(r7);	 Catch:{ all -> 0x0337 }
        if (r7 == 0) goto L_0x0642;
    L_0x05fe:
        r7 = r1.b;	 Catch:{ all -> 0x0337 }
        if (r7 == 0) goto L_0x0615;
    L_0x0602:
        r7 = 0;
        r14 = r1.b(r7);	 Catch:{ all -> 0x0337 }
        if (r14 == 0) goto L_0x0615;
    L_0x0609:
        if (r2 != 0) goto L_0x060d;
    L_0x060b:
        goto L_0x04e5;
    L_0x060d:
        r10 = r5;
    L_0x060e:
        r5 = 0;
        r7 = 1;
        r9 = 0;
        r14 = 0;
        goto L_0x0164;
    L_0x0615:
        r7 = 113; // 0x71 float:1.58E-43 double:5.6E-322;
        r14 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0337 }
        r14.<init>();	 Catch:{ all -> 0x0337 }
        r15 = "tbsApkFileSize=";
        r14.append(r15);	 Catch:{ all -> 0x0337 }
        r14.append(r9);	 Catch:{ all -> 0x0337 }
        r9 = "  but contentLength=";
        r14.append(r9);	 Catch:{ all -> 0x0337 }
        r9 = r1.m;	 Catch:{ all -> 0x0337 }
        r14.append(r9);	 Catch:{ all -> 0x0337 }
        r9 = r14.toString();	 Catch:{ all -> 0x0337 }
        r10 = 1;
        r1.a(r7, r9, r10);	 Catch:{ all -> 0x0337 }
        r7 = r1.h;	 Catch:{ all -> 0x0337 }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ all -> 0x0337 }
        r9 = -310; // 0xfffffffffffffeca float:NaN double:NaN;
        r7.setDownloadInterruptCode(r9);	 Catch:{ all -> 0x0337 }
        goto L_0x0655;
    L_0x0642:
        r7 = 101; // 0x65 float:1.42E-43 double:5.0E-322;
        r9 = "WifiNetworkUnAvailable";
        r10 = 1;
        r1.a(r7, r9, r10);	 Catch:{ all -> 0x0337 }
        r7 = r1.h;	 Catch:{ all -> 0x0337 }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r7);	 Catch:{ all -> 0x0337 }
        r9 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r7.setDownloadInterruptCode(r9);	 Catch:{ all -> 0x0337 }
    L_0x0655:
        if (r2 != 0) goto L_0x0659;
    L_0x0657:
        goto L_0x03f7;
    L_0x0659:
        r32 = r4;
        r10 = r5;
        goto L_0x0b52;
    L_0x065e:
        r7 = "[TbsApkDownloader.startDownload] begin readResponse";
        com.tencent.smtt.utils.TbsLog.i(r11, r7);	 Catch:{ all -> 0x0acf }
        r7 = r1.u;	 Catch:{ IOException -> 0x09cb, all -> 0x09b9 }
        r9 = r7.getInputStream();	 Catch:{ IOException -> 0x09cb, all -> 0x09b9 }
        if (r9 == 0) goto L_0x0976;
    L_0x066b:
        r7 = r1.u;	 Catch:{ IOException -> 0x0964, all -> 0x0954 }
        r7 = r7.getContentEncoding();	 Catch:{ IOException -> 0x0964, all -> 0x0954 }
        if (r7 == 0) goto L_0x06a3;
    L_0x0673:
        r10 = "gzip";
        r10 = r7.contains(r10);	 Catch:{ IOException -> 0x0692, all -> 0x0681 }
        if (r10 == 0) goto L_0x06a3;
    L_0x067b:
        r7 = new java.util.zip.GZIPInputStream;	 Catch:{ IOException -> 0x0692, all -> 0x0681 }
        r7.<init>(r9);	 Catch:{ IOException -> 0x0692, all -> 0x0681 }
        goto L_0x06ba;
    L_0x0681:
        r0 = move-exception;
        r28 = r3;
        r32 = r4;
        r31 = r5;
        r8 = r6;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r7 = 0;
        r14 = 0;
    L_0x068f:
        r3 = r0;
        goto L_0x0ac3;
    L_0x0692:
        r0 = move-exception;
        r28 = r3;
        r32 = r4;
        r10 = r5;
        r8 = r6;
        r4 = r9;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r7 = 0;
        r9 = 0;
    L_0x06a0:
        r3 = r0;
        goto L_0x09dd;
    L_0x06a3:
        if (r7 == 0) goto L_0x06b9;
    L_0x06a5:
        r10 = "deflate";
        r7 = r7.contains(r10);	 Catch:{ IOException -> 0x0692, all -> 0x0681 }
        if (r7 == 0) goto L_0x06b9;
    L_0x06ad:
        r7 = new java.util.zip.InflaterInputStream;	 Catch:{ IOException -> 0x0692, all -> 0x0681 }
        r10 = new java.util.zip.Inflater;	 Catch:{ IOException -> 0x0692, all -> 0x0681 }
        r14 = 1;
        r10.<init>(r14);	 Catch:{ IOException -> 0x0692, all -> 0x0681 }
        r7.<init>(r9, r10);	 Catch:{ IOException -> 0x0692, all -> 0x0681 }
        goto L_0x06ba;
    L_0x06b9:
        r7 = r9;
    L_0x06ba:
        r10 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r10 = new byte[r10];	 Catch:{ IOException -> 0x0942, all -> 0x0933 }
        r14 = new java.io.FileOutputStream;	 Catch:{ IOException -> 0x0942, all -> 0x0933 }
        r15 = new java.io.File;	 Catch:{ IOException -> 0x0942, all -> 0x0933 }
        r8 = r1.l;	 Catch:{ IOException -> 0x0942, all -> 0x0933 }
        r28 = r3;
        r3 = "x5.tbs.temp";
        r15.<init>(r8, r3);	 Catch:{ IOException -> 0x0931, all -> 0x092f }
        r3 = 1;
        r14.<init>(r15, r3);	 Catch:{ IOException -> 0x0931, all -> 0x092f }
        r29 = java.lang.System.currentTimeMillis();	 Catch:{ IOException -> 0x091e, all -> 0x0912 }
        r3 = r5;
        r8 = r6;
        r5 = r20;
        r20 = r26;
    L_0x06d9:
        r15 = r1.s;	 Catch:{ IOException -> 0x090c, all -> 0x0906 }
        if (r15 == 0) goto L_0x0703;
    L_0x06dd:
        r5 = "STEP 1/2 begin downloading...Canceled!";
        r6 = 1;
        com.tencent.smtt.utils.TbsLog.i(r11, r5, r6);	 Catch:{ IOException -> 0x06f8, all -> 0x0906 }
        r5 = r1.h;	 Catch:{ IOException -> 0x06f8, all -> 0x0906 }
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r5);	 Catch:{ IOException -> 0x06f8, all -> 0x0906 }
        r6 = -309; // 0xfffffffffffffecb float:NaN double:NaN;
        r5.setDownloadInterruptCode(r6);	 Catch:{ IOException -> 0x06f8, all -> 0x0906 }
        r10 = r3;
    L_0x06ef:
        r32 = r4;
        r35 = r12;
    L_0x06f3:
        r3 = 0;
    L_0x06f4:
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        goto L_0x08c6;
    L_0x06f8:
        r0 = move-exception;
        r10 = r3;
        r32 = r4;
        r4 = r9;
        r35 = r12;
        r9 = r14;
    L_0x0700:
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        goto L_0x06a0;
    L_0x0703:
        r15 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r31 = r3;
        r3 = 0;
        r15 = r7.read(r10, r3, r15);	 Catch:{ IOException -> 0x0904, all -> 0x0902 }
        if (r15 > 0) goto L_0x0775;
    L_0x070e:
        r5 = r1.b;	 Catch:{ IOException -> 0x0767, all -> 0x075d }
        if (r5 == 0) goto L_0x0736;
    L_0x0712:
        r5 = 1;
        r6 = r1.c(r5, r4);	 Catch:{ IOException -> 0x0767, all -> 0x075d }
        if (r6 != 0) goto L_0x0736;
    L_0x0719:
        if (r2 != 0) goto L_0x0729;
    L_0x071b:
        r5 = r1.b(r3);	 Catch:{ IOException -> 0x0767, all -> 0x075d }
        if (r5 == 0) goto L_0x0729;
    L_0x0721:
        r32 = r4;
        r35 = r12;
        r10 = r31;
        r3 = 1;
        goto L_0x06f4;
    L_0x0729:
        r3 = 1;
        r1.t = r3;	 Catch:{ IOException -> 0x0767, all -> 0x075d }
        r32 = r4;
        r35 = r12;
        r3 = 0;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r10 = 0;
        goto L_0x08c6;
    L_0x0736:
        r3 = 1;
        r1.t = r3;	 Catch:{ IOException -> 0x0767, all -> 0x075d }
        r3 = r1.b;	 Catch:{ IOException -> 0x0767, all -> 0x075d }
        if (r3 == 0) goto L_0x073f;
    L_0x073d:
        r10 = 1;
        goto L_0x0741;
    L_0x073f:
        r10 = r31;
    L_0x0741:
        r3 = r1.h;	 Catch:{ IOException -> 0x0754, all -> 0x074d }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r3);	 Catch:{ IOException -> 0x0754, all -> 0x074d }
        r5 = -311; // 0xfffffffffffffec9 float:NaN double:NaN;
        r3.setDownloadInterruptCode(r5);	 Catch:{ IOException -> 0x0754, all -> 0x074d }
        goto L_0x06ef;
    L_0x074d:
        r0 = move-exception;
        r3 = r0;
        r32 = r4;
        r31 = r10;
        goto L_0x0761;
    L_0x0754:
        r0 = move-exception;
        r3 = r0;
        r32 = r4;
        r4 = r9;
        r35 = r12;
        r9 = r14;
        goto L_0x0771;
    L_0x075d:
        r0 = move-exception;
        r3 = r0;
        r32 = r4;
    L_0x0761:
        r35 = r12;
    L_0x0763:
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        goto L_0x0ac3;
    L_0x0767:
        r0 = move-exception;
        r3 = r0;
        r32 = r4;
    L_0x076b:
        r4 = r9;
        r35 = r12;
    L_0x076e:
        r9 = r14;
        r10 = r31;
    L_0x0771:
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        goto L_0x09dd;
    L_0x0775:
        r14.write(r10, r3, r15);	 Catch:{ IOException -> 0x0904, all -> 0x0902 }
        r14.flush();	 Catch:{ IOException -> 0x0904, all -> 0x0902 }
        r32 = r4;
        if (r2 != 0) goto L_0x081f;
    L_0x077f:
        r3 = (long) r15;
        r3 = r18 + r3;
        r18 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1));
        if (r18 < 0) goto L_0x07c9;
    L_0x0786:
        r5 = "STEP 1/2 begin downloading...failed because you exceeded max flow!";
        r6 = 1;
        com.tencent.smtt.utils.TbsLog.i(r11, r5, r6);	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r5 = 112; // 0x70 float:1.57E-43 double:5.53E-322;
        r6 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r6.<init>();	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r10 = "downloadFlow=";
        r6.append(r10);	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r6.append(r3);	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r10 = " downloadMaxflow=";
        r6.append(r10);	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r6.append(r12);	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r6 = r6.toString();	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r10 = 1;
        r1.a(r5, r6, r10);	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r5 = r1.h;	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r5);	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r6 = -307; // 0xfffffffffffffecd float:NaN double:NaN;
        r5.setDownloadInterruptCode(r6);	 Catch:{ IOException -> 0x07be, all -> 0x07b9 }
        r18 = r3;
        goto L_0x0811;
    L_0x07b9:
        r0 = move-exception;
        r18 = r3;
        goto L_0x0918;
    L_0x07be:
        r0 = move-exception;
        r18 = r3;
        r4 = r9;
        r35 = r12;
        r9 = r14;
        r10 = r31;
        goto L_0x0700;
    L_0x07c9:
        r18 = r3;
        r3 = r1.h;	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r3 = com.tencent.smtt.utils.FileUtil.b(r3);	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        if (r3 != 0) goto L_0x081f;
    L_0x07d3:
        r3 = "DownloadEnd FreeSpace too small ";
        r4 = 1;
        com.tencent.smtt.utils.TbsLog.i(r11, r3, r4);	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r3 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r3.<init>();	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r4 = "freespace=";
        r3.append(r4);	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r4 = com.tencent.smtt.utils.p.a();	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r3.append(r4);	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r4 = ",and minFreeSpace=";
        r3.append(r4);	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r4 = r1.h;	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r4 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r4);	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r4 = r4.getDownloadMinFreeSpace();	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r3.append(r4);	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r3 = r3.toString();	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r4 = 105; // 0x69 float:1.47E-43 double:5.2E-322;
        r5 = 1;
        r1.a(r4, r3, r5);	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r3 = r1.h;	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r3);	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
        r4 = -308; // 0xfffffffffffffecc float:NaN double:NaN;
        r3.setDownloadInterruptCode(r4);	 Catch:{ IOException -> 0x081b, all -> 0x0817 }
    L_0x0811:
        r35 = r12;
        r10 = r31;
        goto L_0x06f3;
    L_0x0817:
        r0 = move-exception;
        r3 = r0;
        goto L_0x0761;
    L_0x081b:
        r0 = move-exception;
        r3 = r0;
        goto L_0x076b;
    L_0x081f:
        r3 = (long) r15;
        r5 = r1.a(r5, r3);	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        r33 = java.lang.System.currentTimeMillis();	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        r3 = r26 + r3;
        r26 = r33 - r29;
        r35 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r15 = (r26 > r35 ? 1 : (r26 == r35 ? 0 : -1));
        if (r15 <= 0) goto L_0x08ec;
    L_0x0832:
        r15 = new java.lang.StringBuilder;	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        r15.<init>();	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        r26 = r5;
        r5 = "#2 STEP 1/2 begin downloading...current/total=";
        r15.append(r5);	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        r15.append(r3);	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        r5 = "/";
        r15.append(r5);	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        r5 = r1.m;	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        r15.append(r5);	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        r5 = r15.toString();	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        r6 = 1;
        com.tencent.smtt.utils.TbsLog.i(r11, r5, r6);	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        r5 = com.tencent.smtt.sdk.QbSdk.m;	 Catch:{ IOException -> 0x0900, all -> 0x08fe }
        if (r5 == 0) goto L_0x0878;
    L_0x0857:
        r5 = (double) r3;
        r35 = r12;
        r12 = r1.m;	 Catch:{ IOException -> 0x0873, all -> 0x086f }
        r12 = (double) r12;
        java.lang.Double.isNaN(r5);
        java.lang.Double.isNaN(r12);
        r5 = r5 / r12;
        r12 = 4636737291354636288; // 0x4059000000000000 float:0.0 double:100.0;
        r5 = r5 * r12;
        r5 = (int) r5;
        r6 = com.tencent.smtt.sdk.QbSdk.m;	 Catch:{ IOException -> 0x0873, all -> 0x086f }
        r6.onDownloadProgress(r5);	 Catch:{ IOException -> 0x0873, all -> 0x086f }
        goto L_0x087a;
    L_0x086f:
        r0 = move-exception;
        r3 = r0;
        goto L_0x0763;
    L_0x0873:
        r0 = move-exception;
        r3 = r0;
        r4 = r9;
        goto L_0x076e;
    L_0x0878:
        r35 = r12;
    L_0x087a:
        if (r2 != 0) goto L_0x08e7;
    L_0x087c:
        r5 = r3 - r20;
        r12 = 1048576; // 0x100000 float:1.469368E-39 double:5.180654E-318;
        r15 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1));
        if (r15 <= 0) goto L_0x08e7;
    L_0x0885:
        r5 = r1.h;	 Catch:{ IOException -> 0x08e5, all -> 0x08e3 }
        r5 = com.tencent.smtt.sdk.TbsDownloader.getOverSea(r5);	 Catch:{ IOException -> 0x08e5, all -> 0x08e3 }
        if (r5 != 0) goto L_0x08de;
    L_0x088d:
        r5 = r1.h;	 Catch:{ IOException -> 0x08e5, all -> 0x08e3 }
        r5 = com.tencent.smtt.utils.Apn.getApnType(r5);	 Catch:{ IOException -> 0x08e5, all -> 0x08e3 }
        r6 = 3;
        if (r5 != r6) goto L_0x089e;
    L_0x0896:
        r5 = r1.h;	 Catch:{ IOException -> 0x0873, all -> 0x086f }
        r5 = com.tencent.smtt.utils.Apn.getApnType(r5);	 Catch:{ IOException -> 0x0873, all -> 0x086f }
        if (r5 != 0) goto L_0x08de;
    L_0x089e:
        r5 = com.tencent.smtt.sdk.QbSdk.getDownloadWithoutWifi();	 Catch:{ IOException -> 0x08e5, all -> 0x08e3 }
        if (r5 != 0) goto L_0x08de;
    L_0x08a4:
        r37.b();	 Catch:{ IOException -> 0x08e5, all -> 0x08e3 }
        r3 = com.tencent.smtt.sdk.QbSdk.m;	 Catch:{ IOException -> 0x08e5, all -> 0x08e3 }
        if (r3 == 0) goto L_0x08b2;
    L_0x08ab:
        r3 = com.tencent.smtt.sdk.QbSdk.m;	 Catch:{ IOException -> 0x0873, all -> 0x086f }
        r4 = 111; // 0x6f float:1.56E-43 double:5.5E-322;
        r3.onDownloadFinish(r4);	 Catch:{ IOException -> 0x0873, all -> 0x086f }
    L_0x08b2:
        r3 = "Download is paused due to NOT_WIFI error!";
        r4 = 0;
        com.tencent.smtt.utils.TbsLog.i(r11, r3, r4);	 Catch:{ IOException -> 0x08e5, all -> 0x08e3 }
        r3 = r1.h;	 Catch:{ IOException -> 0x08e5, all -> 0x08e3 }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r3);	 Catch:{ IOException -> 0x08e5, all -> 0x08e3 }
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r3.setDownloadInterruptCode(r5);	 Catch:{ IOException -> 0x08dc, all -> 0x08d9 }
        r10 = r31;
        r3 = 0;
    L_0x08c6:
        if (r3 == 0) goto L_0x08d5;
    L_0x08c8:
        r1.a(r14);	 Catch:{ all -> 0x0abb }
        r1.a(r7);	 Catch:{ all -> 0x0abb }
        r1.a(r9);	 Catch:{ all -> 0x0abb }
        if (r2 != 0) goto L_0x0ab2;
    L_0x08d3:
        goto L_0x0a9a;
    L_0x08d5:
        r31 = r10;
        goto L_0x0983;
    L_0x08d9:
        r0 = move-exception;
        goto L_0x068f;
    L_0x08dc:
        r0 = move-exception;
        goto L_0x0928;
    L_0x08de:
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r20 = r3;
        goto L_0x08e9;
    L_0x08e3:
        r0 = move-exception;
        goto L_0x091a;
    L_0x08e5:
        r0 = move-exception;
        goto L_0x0926;
    L_0x08e7:
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
    L_0x08e9:
        r29 = r33;
        goto L_0x08f2;
    L_0x08ec:
        r26 = r5;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
    L_0x08f2:
        r5 = r26;
        r12 = r35;
        r26 = r3;
        r3 = r31;
        r4 = r32;
        goto L_0x06d9;
    L_0x08fe:
        r0 = move-exception;
        goto L_0x0918;
    L_0x0900:
        r0 = move-exception;
        goto L_0x0924;
    L_0x0902:
        r0 = move-exception;
        goto L_0x0909;
    L_0x0904:
        r0 = move-exception;
        goto L_0x090f;
    L_0x0906:
        r0 = move-exception;
        r31 = r3;
    L_0x0909:
        r32 = r4;
        goto L_0x0918;
    L_0x090c:
        r0 = move-exception;
        r31 = r3;
    L_0x090f:
        r32 = r4;
        goto L_0x0924;
    L_0x0912:
        r0 = move-exception;
        r32 = r4;
        r31 = r5;
        r8 = r6;
    L_0x0918:
        r35 = r12;
    L_0x091a:
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        goto L_0x068f;
    L_0x091e:
        r0 = move-exception;
        r32 = r4;
        r31 = r5;
        r8 = r6;
    L_0x0924:
        r35 = r12;
    L_0x0926:
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
    L_0x0928:
        r3 = r0;
        r4 = r9;
        r9 = r14;
        r10 = r31;
        goto L_0x09dd;
    L_0x092f:
        r0 = move-exception;
        goto L_0x0936;
    L_0x0931:
        r0 = move-exception;
        goto L_0x0945;
    L_0x0933:
        r0 = move-exception;
        r28 = r3;
    L_0x0936:
        r32 = r4;
        r31 = r5;
        r8 = r6;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r3 = r0;
        goto L_0x09c8;
    L_0x0942:
        r0 = move-exception;
        r28 = r3;
    L_0x0945:
        r32 = r4;
        r31 = r5;
        r8 = r6;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r3 = r0;
        r4 = r9;
        r10 = r31;
        goto L_0x09dc;
    L_0x0954:
        r0 = move-exception;
        r28 = r3;
        r32 = r4;
        r31 = r5;
        r8 = r6;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r3 = r0;
        r7 = 0;
        goto L_0x09c8;
    L_0x0964:
        r0 = move-exception;
        r28 = r3;
        r32 = r4;
        r31 = r5;
        r8 = r6;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r3 = r0;
        r4 = r9;
        r10 = r31;
        goto L_0x09db;
    L_0x0976:
        r28 = r3;
        r32 = r4;
        r31 = r5;
        r8 = r6;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r7 = 0;
        r14 = 0;
    L_0x0983:
        r1.a(r14);	 Catch:{ all -> 0x0acd }
        r1.a(r7);	 Catch:{ all -> 0x0acd }
        r1.a(r9);	 Catch:{ all -> 0x0acd }
        r3 = r1.t;	 Catch:{ all -> 0x0acd }
        if (r3 != 0) goto L_0x099b;
    L_0x0990:
        r3 = r1.h;	 Catch:{ all -> 0x0acd }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r3);	 Catch:{ all -> 0x0acd }
        r4 = -319; // 0xfffffffffffffec1 float:NaN double:NaN;
        r3.setDownloadInterruptCode(r4);	 Catch:{ all -> 0x0acd }
    L_0x099b:
        if (r2 != 0) goto L_0x09b5;
    L_0x099d:
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2 = r2.mSyncMap;
        r3 = java.lang.Long.valueOf(r18);
        r2.put(r8, r3);
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2.commit();
    L_0x09b5:
        r10 = r31;
        goto L_0x0b52;
    L_0x09b9:
        r0 = move-exception;
        r28 = r3;
        r32 = r4;
        r31 = r5;
        r8 = r6;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r3 = r0;
        r7 = 0;
        r9 = 0;
    L_0x09c8:
        r14 = 0;
        goto L_0x0ac3;
    L_0x09cb:
        r0 = move-exception;
        r28 = r3;
        r32 = r4;
        r31 = r5;
        r8 = r6;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
        r3 = r0;
        r10 = r31;
        r4 = 0;
    L_0x09db:
        r7 = 0;
    L_0x09dc:
        r9 = 0;
    L_0x09dd:
        r3.printStackTrace();	 Catch:{ all -> 0x0abd }
        r6 = r3 instanceof java.net.SocketTimeoutException;	 Catch:{ all -> 0x0abd }
        if (r6 != 0) goto L_0x0a7b;
    L_0x09e4:
        r6 = r3 instanceof java.net.SocketException;	 Catch:{ all -> 0x0abd }
        if (r6 == 0) goto L_0x09ea;
    L_0x09e8:
        goto L_0x0a7b;
    L_0x09ea:
        if (r2 != 0) goto L_0x0a51;
    L_0x09ec:
        r6 = r1.h;	 Catch:{ all -> 0x0abd }
        r6 = com.tencent.smtt.utils.FileUtil.b(r6);	 Catch:{ all -> 0x0abd }
        if (r6 != 0) goto L_0x0a51;
    L_0x09f4:
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0abd }
        r3.<init>();	 Catch:{ all -> 0x0abd }
        r6 = "freespace=";
        r3.append(r6);	 Catch:{ all -> 0x0abd }
        r12 = com.tencent.smtt.utils.p.a();	 Catch:{ all -> 0x0abd }
        r3.append(r12);	 Catch:{ all -> 0x0abd }
        r6 = ",and minFreeSpace=";
        r3.append(r6);	 Catch:{ all -> 0x0abd }
        r6 = r1.h;	 Catch:{ all -> 0x0abd }
        r6 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r6);	 Catch:{ all -> 0x0abd }
        r12 = r6.getDownloadMinFreeSpace();	 Catch:{ all -> 0x0abd }
        r3.append(r12);	 Catch:{ all -> 0x0abd }
        r3 = r3.toString();	 Catch:{ all -> 0x0abd }
        r6 = 105; // 0x69 float:1.47E-43 double:5.2E-322;
        r12 = 1;
        r1.a(r6, r3, r12);	 Catch:{ all -> 0x0abd }
        r3 = r1.h;	 Catch:{ all -> 0x0abd }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r3);	 Catch:{ all -> 0x0abd }
        r6 = -308; // 0xfffffffffffffecc float:NaN double:NaN;
        r3.setDownloadInterruptCode(r6);	 Catch:{ all -> 0x0abd }
        r1.a(r9);	 Catch:{ all -> 0x0abb }
        r1.a(r7);	 Catch:{ all -> 0x0abb }
        r1.a(r4);	 Catch:{ all -> 0x0abb }
        if (r2 != 0) goto L_0x0b52;
    L_0x0a37:
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2 = r2.mSyncMap;
        r3 = java.lang.Long.valueOf(r18);
        r2.put(r8, r3);
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2.commit();
        goto L_0x0b52;
    L_0x0a51:
        r12 = 0;
        r1.a(r12);	 Catch:{ all -> 0x0abd }
        r6 = r37.k();	 Catch:{ all -> 0x0abd }
        if (r6 != 0) goto L_0x0a67;
    L_0x0a5c:
        r6 = 106; // 0x6a float:1.49E-43 double:5.24E-322;
        r3 = r1.a(r3);	 Catch:{ all -> 0x0abd }
        r12 = 0;
    L_0x0a63:
        r1.a(r6, r3, r12);	 Catch:{ all -> 0x0abd }
        goto L_0x0a6f;
    L_0x0a67:
        r12 = 0;
        r6 = 104; // 0x68 float:1.46E-43 double:5.14E-322;
        r3 = r1.a(r3);	 Catch:{ all -> 0x0abd }
        goto L_0x0a63;
    L_0x0a6f:
        r1.a(r9);	 Catch:{ all -> 0x0abb }
        r1.a(r7);	 Catch:{ all -> 0x0abb }
        r1.a(r4);	 Catch:{ all -> 0x0abb }
        if (r2 != 0) goto L_0x0ab2;
    L_0x0a7a:
        goto L_0x0a9a;
    L_0x0a7b:
        r6 = 100000; // 0x186a0 float:1.4013E-40 double:4.94066E-319;
        r1.n = r6;	 Catch:{ all -> 0x0abd }
        r12 = 0;
        r1.a(r12);	 Catch:{ all -> 0x0abd }
        r6 = 103; // 0x67 float:1.44E-43 double:5.1E-322;
        r3 = r1.a(r3);	 Catch:{ all -> 0x0abd }
        r12 = 0;
        r1.a(r6, r3, r12);	 Catch:{ all -> 0x0abd }
        r1.a(r9);	 Catch:{ all -> 0x0abb }
        r1.a(r7);	 Catch:{ all -> 0x0abb }
        r1.a(r4);	 Catch:{ all -> 0x0abb }
        if (r2 != 0) goto L_0x0ab2;
    L_0x0a9a:
        r3 = r1.h;
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r3);
        r3 = r3.mSyncMap;
        r4 = java.lang.Long.valueOf(r18);
        r3.put(r8, r4);
        r3 = r1.h;
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r3);
        r3.commit();
    L_0x0ab2:
        r6 = r8;
        r3 = r28;
        r4 = r32;
        r12 = r35;
        goto L_0x060e;
    L_0x0abb:
        r0 = move-exception;
        goto L_0x0aeb;
    L_0x0abd:
        r0 = move-exception;
        r3 = r0;
        r14 = r9;
        r31 = r10;
        r9 = r4;
    L_0x0ac3:
        r1.a(r14);	 Catch:{ all -> 0x0acd }
        r1.a(r7);	 Catch:{ all -> 0x0acd }
        r1.a(r9);	 Catch:{ all -> 0x0acd }
        throw r3;	 Catch:{ all -> 0x0acd }
    L_0x0acd:
        r0 = move-exception;
        goto L_0x0adb;
    L_0x0acf:
        r0 = move-exception;
        r28 = r3;
        r32 = r4;
        r31 = r5;
        r8 = r6;
        r35 = r12;
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
    L_0x0adb:
        r3 = r0;
        r10 = r31;
        goto L_0x0aec;
    L_0x0adf:
        r0 = move-exception;
        r28 = r3;
        r32 = r4;
        r8 = r6;
        r31 = r10;
    L_0x0ae7:
        r35 = r12;
    L_0x0ae9:
        r5 = -304; // 0xfffffffffffffed0 float:NaN double:NaN;
    L_0x0aeb:
        r3 = r0;
    L_0x0aec:
        r4 = r3 instanceof javax.net.ssl.SSLHandshakeException;	 Catch:{ all -> 0x0c24 }
        if (r4 == 0) goto L_0x0b2c;
    L_0x0af0:
        if (r2 != 0) goto L_0x0b2c;
    L_0x0af2:
        r4 = r1.b;	 Catch:{ all -> 0x0c24 }
        if (r4 == 0) goto L_0x0b2c;
    L_0x0af6:
        r4 = 0;
        r6 = r1.b(r4);	 Catch:{ all -> 0x0c24 }
        if (r6 == 0) goto L_0x0b2c;
    L_0x0afd:
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0c24 }
        r4.<init>();	 Catch:{ all -> 0x0c24 }
        r6 = "[startdownload]url:";
        r4.append(r6);	 Catch:{ all -> 0x0c24 }
        r6 = r1.k;	 Catch:{ all -> 0x0c24 }
        r4.append(r6);	 Catch:{ all -> 0x0c24 }
        r6 = " download exception：";
        r4.append(r6);	 Catch:{ all -> 0x0c24 }
        r3 = r3.toString();	 Catch:{ all -> 0x0c24 }
        r4.append(r3);	 Catch:{ all -> 0x0c24 }
        r3 = r4.toString();	 Catch:{ all -> 0x0c24 }
        com.tencent.smtt.utils.TbsLog.e(r11, r3);	 Catch:{ all -> 0x0c24 }
        r3 = 125; // 0x7d float:1.75E-43 double:6.2E-322;
        r4 = 0;
        r6 = 1;
        r1.a(r3, r4, r6);	 Catch:{ all -> 0x0c24 }
        r3 = r32;
        r6 = 0;
        goto L_0x0bf0;
    L_0x0b2c:
        r4 = 0;
        r3.printStackTrace();	 Catch:{ all -> 0x0c24 }
        r6 = 0;
        r1.a(r6);	 Catch:{ all -> 0x0c24 }
        r9 = 107; // 0x6b float:1.5E-43 double:5.3E-322;
        r3 = r1.a(r3);	 Catch:{ all -> 0x0c24 }
        r12 = 0;
        r1.a(r9, r3, r12);	 Catch:{ all -> 0x0c24 }
        r3 = r1.s;	 Catch:{ all -> 0x0c24 }
        if (r3 == 0) goto L_0x0bee;
    L_0x0b43:
        r3 = r1.h;	 Catch:{ all -> 0x0c24 }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r3);	 Catch:{ all -> 0x0c24 }
        r4 = -309; // 0xfffffffffffffecb float:NaN double:NaN;
        r3.setDownloadInterruptCode(r4);	 Catch:{ all -> 0x0c24 }
        if (r2 != 0) goto L_0x0b52;
    L_0x0b50:
        goto L_0x0a37;
    L_0x0b52:
        r2 = r1.s;
        if (r2 != 0) goto L_0x0bea;
    L_0x0b56:
        r2 = r1.t;
        if (r2 == 0) goto L_0x0ba6;
    L_0x0b5a:
        r2 = r1.b;
        if (r2 != 0) goto L_0x0b68;
    L_0x0b5e:
        if (r10 != 0) goto L_0x0b68;
    L_0x0b60:
        r3 = r32;
        r2 = 1;
        r10 = r1.c(r2, r3);
        goto L_0x0b6a;
    L_0x0b68:
        r3 = r32;
    L_0x0b6a:
        r2 = r1.w;
        r2.setUnpkgFlag(r10);
        r2 = r1.w;
        if (r3 != 0) goto L_0x0b79;
    L_0x0b73:
        if (r10 == 0) goto L_0x0b77;
    L_0x0b75:
        r3 = 1;
        goto L_0x0b7a;
    L_0x0b77:
        r3 = 2;
        goto L_0x0b7a;
    L_0x0b79:
        r3 = 0;
    L_0x0b7a:
        r2.setPatchUpdateFlag(r3);
        if (r10 == 0) goto L_0x0b96;
    L_0x0b7f:
        r2 = 1;
        r1.d(r2);
        r3 = r1.h;
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r3);
        r4 = -317; // 0xfffffffffffffec3 float:NaN double:NaN;
        r3.setDownloadInterruptCode(r4);
        r3 = 100;
        r4 = "success";
        r1.a(r3, r4, r2);
        goto L_0x0ba6;
    L_0x0b96:
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r3 = -318; // 0xfffffffffffffec2 float:NaN double:NaN;
        r2.setDownloadInterruptCode(r3);
        r9 = 0;
        r1.e(r9);
        goto L_0x0ba7;
    L_0x0ba6:
        r9 = 0;
    L_0x0ba7:
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        if (r10 == 0) goto L_0x0bc3;
    L_0x0baf:
        r3 = r2.mPreferences;
        r4 = "tbs_download_success_retrytimes";
        r3 = r3.getInt(r4, r9);
        r5 = r2.mSyncMap;
        r12 = 1;
        r3 = r3 + r12;
        r3 = java.lang.Integer.valueOf(r3);
        r5.put(r4, r3);
        goto L_0x0be2;
    L_0x0bc3:
        r12 = 1;
        r3 = r2.mPreferences;
        r4 = "tbs_download_failed_retrytimes";
        r3 = r3.getInt(r4, r9);
        r5 = r2.mSyncMap;
        r3 = r3 + r12;
        r6 = java.lang.Integer.valueOf(r3);
        r5.put(r4, r6);
        r4 = r2.getDownloadFailedMaxRetrytimes();
        if (r3 != r4) goto L_0x0be2;
    L_0x0bdc:
        r3 = r1.w;
        r13 = 2;
        r3.setDownloadCancel(r13);
    L_0x0be2:
        r2.commit();
        r2 = r1.w;
        r2.setDownFinalFlag(r10);
    L_0x0bea:
        r37.h();
        return;
    L_0x0bee:
        r3 = r32;
    L_0x0bf0:
        r9 = 0;
        r12 = 1;
        r13 = 2;
        r14 = r1.h;	 Catch:{ all -> 0x0c24 }
        r14 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r14);	 Catch:{ all -> 0x0c24 }
        r15 = -316; // 0xfffffffffffffec4 float:NaN double:NaN;
        r14.setDownloadInterruptCode(r15);	 Catch:{ all -> 0x0c24 }
        if (r2 != 0) goto L_0x0c18;
    L_0x0c00:
        r14 = r1.h;
        r14 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r14);
        r14 = r14.mSyncMap;
        r15 = java.lang.Long.valueOf(r18);
        r14.put(r8, r15);
        r14 = r1.h;
        r14 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r14);
        r14.commit();
    L_0x0c18:
        r9 = r4;
        r14 = r6;
        r6 = r8;
        r12 = r35;
        r5 = 0;
        r7 = 1;
        r4 = r3;
        r3 = r28;
        goto L_0x0164;
    L_0x0c24:
        r0 = move-exception;
        r3 = r0;
        if (r2 != 0) goto L_0x0c40;
    L_0x0c28:
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2 = r2.mSyncMap;
        r4 = java.lang.Long.valueOf(r18);
        r2.put(r8, r4);
        r2 = r1.h;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r2);
        r2.commit();
    L_0x0c40:
        goto L_0x0c42;
    L_0x0c41:
        throw r3;
    L_0x0c42:
        goto L_0x0c41;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.b(boolean, boolean):void");
    }

    public boolean b(boolean z) {
        if (z && !o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.h))) {
            return false;
        }
        String[] strArr = this.b;
        if (strArr != null) {
            int i = this.c;
            if (i >= 0 && i < strArr.length) {
                this.c = i + 1;
                this.k = strArr[i];
                this.q = 0;
                this.r = 0;
                this.m = -1;
                this.p = false;
                this.s = false;
                this.t = false;
                this.z = false;
                return true;
            }
        }
        return false;
    }

    public int c(boolean z) {
        File a = a(this.h);
        int i = 0;
        if (z) {
            if (a != null) {
                i = a.a(this.h, new File(a, TbsDownloader.getBackupFileName(true)));
            }
            return i;
        }
        if (a != null) {
            Context context = this.h;
            i = a.a(context, new File(a, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)));
        }
        return i;
    }

    public void c() {
        b();
        e(false);
        e(true);
    }

    public boolean d() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[TbsApkDownloader.isDownloadForeground] mIsDownloadForeground=");
        stringBuilder.append(this.D);
        TbsLog.i(TbsDownloader.LOGTAG, stringBuilder.toString());
        return this.D;
    }

    void e() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("pauseDownload,isPause=");
        stringBuilder.append(this.d);
        stringBuilder.append("isDownloading=");
        stringBuilder.append(TbsDownloader.isDownloading());
        TbsLog.i(TbsDownloader.LOGTAG, stringBuilder.toString());
        if (!this.d && TbsDownloader.isDownloading()) {
            b();
            this.d = true;
            this.z = false;
        }
    }

    void f() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("resumeDownload,isPause=");
        stringBuilder.append(this.d);
        stringBuilder.append("isDownloading=");
        stringBuilder.append(TbsDownloader.isDownloading());
        TbsLog.i(TbsDownloader.LOGTAG, stringBuilder.toString());
        if (this.d && TbsDownloader.isDownloading()) {
            this.d = false;
            a(false);
        }
    }
}
