package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.lzy.okgo.model.HttpHeaders;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.a;
import com.tencent.smtt.utils.p;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class l {

    /* renamed from: e  reason: collision with root package name */
    public static int f7081e = 5;

    /* renamed from: f  reason: collision with root package name */
    public static int f7082f = 1;

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f7083g = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};
    public Handler A;
    public boolean D;

    /* renamed from: a  reason: collision with root package name */
    public String f7084a;

    /* renamed from: h  reason: collision with root package name */
    public Context f7088h;

    /* renamed from: i  reason: collision with root package name */
    public String f7089i;
    public String j;
    public String k;
    public File l;
    public long m;
    public boolean p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public HttpURLConnection u;
    public String v;
    public TbsLogReport.TbsLogInfo w;
    public String x;
    public int y;
    public boolean z;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7087d = false;
    public int n = 30000;
    public int o = 20000;
    public int C = f7081e;

    /* renamed from: b  reason: collision with root package name */
    public String[] f7085b = null;

    /* renamed from: c  reason: collision with root package name */
    public int f7086c = 0;
    public Set<String> B = new HashSet();

    public l(Context context) throws NullPointerException {
        this.f7088h = context.getApplicationContext();
        this.w = TbsLogReport.getInstance(this.f7088h).tbsLogInfo();
        this.v = "tbs_downloading_" + this.f7088h.getPackageName();
        o.a();
        this.l = o.s(this.f7088h);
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
    public static File a(Context context) {
        try {
            File file = Build.VERSION.SDK_INT >= 8 ? new File(FileUtil.a(context, 4)) : null;
            if (file != null && !file.exists() && !file.isDirectory()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e2) {
            e2.printStackTrace();
            TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e2.getMessage());
            return null;
        }
    }

    public static File a(Context context, int i2) {
        File file = new File(FileUtil.a(context, i2));
        if (file.exists() && file.isDirectory()) {
            if (new File(file, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)).exists()) {
                return file;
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
        } catch (Error e2) {
            e2.printStackTrace();
            return "";
        } catch (Exception e3) {
            e3.printStackTrace();
            return "";
        }
    }

    private void a(int i2, String str, boolean z) {
        if (z || this.q > this.C) {
            this.w.setErrorCode(i2);
            this.w.setFailDetail(str);
        }
    }

    private void a(long j) {
        this.q++;
        if (j <= 0) {
            try {
                j = n();
            } catch (Exception unused) {
                return;
            }
        }
        Thread.sleep(j);
    }

    private void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void a(File file, Context context) {
        boolean contains;
        synchronized (a.class) {
            if (file != null) {
                if (file.exists()) {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        try {
                            File a2 = a(context);
                            if (a2 != null) {
                                File file2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1 ? new File(a2, TbsDownloader.getBackupFileName(true)) : new File(a2, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                                file2.delete();
                                FileUtil.b(file, file2);
                                boolean contains2 = file2.getName().contains("tbs.org");
                                if (file2.getName().contains("x5.tbs.decouple") || contains2) {
                                    File[] listFiles = a2.listFiles();
                                    Pattern compile = Pattern.compile(a.a(contains) + "(.*)");
                                    for (File file3 : listFiles) {
                                        if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                            file3.delete();
                                        }
                                    }
                                    File file4 = new File(a2, a.a(contains) + InstructionFileId.DOT + TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                    if (file4.exists()) {
                                        TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]delete bacup config file error ");
                                        return;
                                    }
                                    file4.createNewFile();
                                }
                                if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1 && TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0) == a.a(context, file)) {
                                    int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                                    if (i2 == 5 || i2 == 3) {
                                        TbsLog.i("TbsApkDownloader", "response code=" + i2 + "return backup decouple apk");
                                    }
                                    File file5 = new File(a2, TbsDownloader.getBackupFileName(true));
                                    if (a.a(context, file) != a.a(context, file5)) {
                                        file5.delete();
                                        FileUtil.b(file, file5);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
    }

    private void a(String str) throws Exception {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = this.u;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.e(TbsDownloader.LOGTAG, "[initHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
        }
        this.u = (HttpURLConnection) url.openConnection();
        this.u.setRequestProperty("User-Agent", TbsDownloader.b(this.f7088h));
        this.u.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
        this.u.setRequestMethod("GET");
        this.u.setInstanceFollowRedirects(false);
        this.u.setConnectTimeout(this.o);
        this.u.setReadTimeout(this.n);
    }

    private boolean a(File file) {
        int i2 = TbsDownloadConfig.getInstance(this.f7088h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        if (i2 == 0) {
            i2 = TbsDownloadConfig.getInstance(this.f7088h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        }
        return a.a(this.f7088h, file, 0L, i2);
    }

    @TargetApi(8)
    public static File b(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 8) {
                return null;
            }
            File a2 = a(context, 4);
            if (a2 == null) {
                a2 = a(context, 3);
            }
            if (a2 == null) {
                a2 = a(context, 2);
            }
            return a2 == null ? a(context, 1) : a2;
        } catch (Exception e2) {
            e2.printStackTrace();
            TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e2.getMessage());
            return null;
        }
    }

    private boolean b(int i2) {
        try {
            File file = new File(this.l, "x5.tbs");
            File a2 = a(this.f7088h);
            if (a2 == null) {
                return false;
            }
            File file2 = new File(a2, TbsDownloader.getOverSea(this.f7088h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
            file.delete();
            FileUtil.b(file2, file);
            if (a.a(this.f7088h, file, 0L, i2)) {
                return true;
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] verifyTbsApk error!!");
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] Exception is " + e2.getMessage());
            return false;
        }
    }

    public static void c(Context context) {
        try {
            o.a();
            File s = o.s(context);
            new File(s, "x5.tbs").delete();
            new File(s, "x5.tbs.temp").delete();
            File a2 = a(context);
            if (a2 != null) {
                new File(a2, TbsDownloader.getBackupFileName(false)).delete();
                new File(a2, "x5.oversea.tbs.org").delete();
                File[] listFiles = a2.listFiles();
                Pattern compile = Pattern.compile(a.a(true) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        file.delete();
                    }
                }
                Pattern compile2 = Pattern.compile(a.a(false) + "(.*)");
                for (File file2 : listFiles) {
                    if (compile2.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
        if (r10 != r8) goto L_0x0087;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean c(boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.c(boolean, boolean):boolean");
    }

    private void d(boolean z) {
        Bundle a2;
        p.a(this.f7088h);
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(this.f7088h);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -123);
        instance.commit();
        QbSdk.m.onDownloadFinish(z ? 100 : 120);
        int i2 = instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean a3 = TbsDownloader.a(this.f7088h);
        if (i2 == 5) {
            a2 = a(i2, a3);
            if (a2 == null) {
                return;
            }
        } else if (i2 == 3 || i2 > 10000) {
            File a4 = a(this.f7088h);
            if (a4 != null) {
                a2 = a(i2, a4, a3);
            } else {
                c();
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                instance.commit();
                return;
            }
        } else {
            o.a().a(this.f7088h, new File(this.l, "x5.tbs").getAbsolutePath(), instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            a(new File(this.l, "x5.tbs"), this.f7088h);
            return;
        }
        o.a().b(this.f7088h, a2);
    }

    private boolean e(boolean z) {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.deleteFile] isApk=" + z);
        File file = z ? new File(this.l, "x5.tbs") : new File(this.l, "x5.tbs.temp");
        if (file.exists()) {
            FileUtil.b(file);
        }
        return true;
    }

    private void g() {
        this.q = 0;
        this.r = 0;
        this.m = -1L;
        this.k = null;
        this.p = false;
        this.s = false;
        this.t = false;
        this.z = false;
    }

    private void h() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest]");
        HttpURLConnection httpURLConnection = this.u;
        if (httpURLConnection != null) {
            if (!this.s) {
                this.w.setResolveIp(a(httpURLConnection.getURL()));
            }
            try {
                this.u.disconnect();
            } catch (Throwable th) {
                TbsLog.e(TbsDownloader.LOGTAG, "[closeHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
            this.u = null;
        }
        TbsLogReport.TbsLogInfo tbsLogInfo = this.w;
        int i2 = tbsLogInfo.f6880a;
        if (!this.s && this.z) {
            tbsLogInfo.setEventTime(System.currentTimeMillis());
            String apnInfo = Apn.getApnInfo(this.f7088h);
            if (apnInfo == null) {
                apnInfo = "";
            }
            int apnType = Apn.getApnType(this.f7088h);
            this.w.setApn(apnInfo);
            this.w.setNetworkType(apnType);
            if (apnType != this.y || !apnInfo.equals(this.x)) {
                this.w.setNetworkChange(0);
            }
            int i3 = this.w.f6880a;
            if ((i3 == 0 || i3 == 107) && this.w.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.f7088h) || !m())) {
                a(101, (String) null, true);
            }
            if (TbsDownloader.a(this.f7088h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f7088h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f7088h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, this.w);
            this.w.resetArgs();
            if (i2 != 100) {
                QbSdk.m.onDownloadFinish(i2);
            }
        } else if (!this.f7087d) {
            TbsDownloader.f6855a = false;
        }
    }

    private File i() {
        return TbsDownloader.a(this.f7088h) ? new File(FileUtil.a(this.f7088h, 4), TbsDownloader.getBackupFileName(true)) : new File(FileUtil.a(this.f7088h, 4), TbsDownloader.getOverSea(this.f7088h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
    }

    private void j() {
        try {
            File i2 = i();
            if (i2 != null && i2.exists()) {
                FileUtil.b(i2);
                File[] listFiles = i2.getParentFile().listFiles();
                Pattern compile = Pattern.compile(a.a(TbsDownloader.a(this.f7088h)) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        FileUtil.b(file);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean k() {
        return new File(this.l, "x5.tbs.temp").exists();
    }

    private long l() {
        File file = new File(this.l, "x5.tbs.temp");
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    private boolean m() {
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        Throwable th;
        boolean z = false;
        Closeable closeable = null;
        try {
            InputStream inputStream = Runtime.getRuntime().exec("ping www.qq.com").getInputStream();
            try {
                inputStreamReader = new InputStreamReader(inputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    int i2 = 0;
                    do {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            } else if (readLine.contains("TTL") || readLine.contains("ttl")) {
                                z = true;
                                break;
                            } else {
                                i2++;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            closeable = inputStream;
                            try {
                                th.printStackTrace();
                                a(closeable);
                                a(inputStreamReader);
                                a(bufferedReader);
                                return z;
                            } catch (Throwable th3) {
                                a(closeable);
                                a(inputStreamReader);
                                a(bufferedReader);
                                throw th3;
                            }
                        }
                    } while (i2 < 5);
                    a(inputStream);
                } catch (Throwable th4) {
                    th = th4;
                    closeable = inputStream;
                    bufferedReader = null;
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedReader = null;
                closeable = inputStream;
                inputStreamReader = null;
            }
        } catch (Throwable th6) {
            th = th6;
            inputStreamReader = null;
            bufferedReader = null;
        }
        a(inputStreamReader);
        a(bufferedReader);
        return z;
    }

    private long n() {
        int i2 = this.q;
        return (i2 == 1 || i2 == 2) ? this.q * 20000 : (i2 == 3 || i2 == 4) ? 100000L : 200000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x007c, code lost:
        if (r5 != null) goto L_0x007e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007e, code lost:
        r5.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008b, code lost:
        if (r5 == null) goto L_0x0096;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean o() {
        /*
            r8 = this;
            android.content.Context r0 = r8.f7088h
            int r0 = com.tencent.smtt.utils.Apn.getApnType(r0)
            r1 = 1
            r2 = 0
            r3 = 3
            if (r0 != r3) goto L_0x000d
            r0 = 1
            goto L_0x000e
        L_0x000d:
            r0 = 0
        L_0x000e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi="
            r3.append(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "TbsDownload"
            com.tencent.smtt.utils.TbsLog.i(r4, r3)
            r3 = 0
            if (r0 == 0) goto L_0x0095
            android.content.Context r0 = r8.f7088h
            java.lang.String r0 = com.tencent.smtt.utils.Apn.getWifiSSID(r0)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "[TbsApkDwonloader.detectWifiNetworkAvailable] localBSSID="
            r5.append(r6)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            com.tencent.smtt.utils.TbsLog.i(r4, r5)
            java.net.URL r5 = new java.net.URL     // Catch: all -> 0x0086
            java.lang.String r6 = "https://pms.mb.qq.com/rsp204"
            r5.<init>(r6)     // Catch: all -> 0x0086
            java.net.URLConnection r5 = r5.openConnection()     // Catch: all -> 0x0086
            java.net.HttpURLConnection r5 = (java.net.HttpURLConnection) r5     // Catch: all -> 0x0086
            r5.setInstanceFollowRedirects(r2)     // Catch: all -> 0x0084
            r3 = 10000(0x2710, float:1.4013E-41)
            r5.setConnectTimeout(r3)     // Catch: all -> 0x0084
            r5.setReadTimeout(r3)     // Catch: all -> 0x0084
            r5.setUseCaches(r2)     // Catch: all -> 0x0084
            r5.getInputStream()     // Catch: all -> 0x0084
            int r3 = r5.getResponseCode()     // Catch: all -> 0x0084
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x0084
            r6.<init>()     // Catch: all -> 0x0084
            java.lang.String r7 = "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode="
            r6.append(r7)     // Catch: all -> 0x0084
            r6.append(r3)     // Catch: all -> 0x0084
            java.lang.String r6 = r6.toString()     // Catch: all -> 0x0084
            com.tencent.smtt.utils.TbsLog.i(r4, r6)     // Catch: all -> 0x0084
            r4 = 204(0xcc, float:2.86E-43)
            if (r3 != r4) goto L_0x007c
            r2 = 1
        L_0x007c:
            if (r5 == 0) goto L_0x0096
        L_0x007e:
            r5.disconnect()     // Catch: Exception -> 0x0082
            goto L_0x0096
        L_0x0082:
            goto L_0x0096
        L_0x0084:
            r1 = move-exception
            goto L_0x0088
        L_0x0086:
            r1 = move-exception
            r5 = r3
        L_0x0088:
            r1.printStackTrace()     // Catch: all -> 0x008e
            if (r5 == 0) goto L_0x0096
            goto L_0x007e
        L_0x008e:
            r0 = move-exception
            if (r5 == 0) goto L_0x0094
            r5.disconnect()     // Catch: Exception -> 0x0094
        L_0x0094:
            throw r0
        L_0x0095:
            r0 = r3
        L_0x0096:
            if (r2 != 0) goto L_0x00be
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x00be
            java.util.Set<java.lang.String> r1 = r8.B
            boolean r1 = r1.contains(r0)
            if (r1 != 0) goto L_0x00be
            java.util.Set<java.lang.String> r1 = r8.B
            r1.add(r0)
            r8.p()
            android.os.Handler r1 = r8.A
            r3 = 150(0x96, float:2.1E-43)
            android.os.Message r1 = r1.obtainMessage(r3, r0)
            android.os.Handler r3 = r8.A
            r4 = 120000(0x1d4c0, double:5.9288E-319)
            r3.sendMessageDelayed(r1, r4)
        L_0x00be:
            if (r2 == 0) goto L_0x00cd
            java.util.Set<java.lang.String> r1 = r8.B
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto L_0x00cd
            java.util.Set<java.lang.String> r1 = r8.B
            r1.remove(r0)
        L_0x00cd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.o():boolean");
    }

    private void p() {
        if (this.A == null) {
            this.A = new Handler(n.a().getLooper()) { // from class: com.tencent.smtt.sdk.l.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message.what == 150) {
                        l.this.o();
                    }
                }
            };
        }
    }

    public Bundle a(int i2, File file, boolean z) {
        File file2;
        if (z) {
            file2 = new File(file, TbsDownloader.getBackupFileName(true));
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.f7088h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
        }
        int a2 = a.a(this.f7088h, file2);
        File file3 = new File(this.l, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i3 = TbsDownloadConfig.getInstance(this.f7088h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i2);
        bundle.putInt("old_core_ver", a2);
        bundle.putInt("new_core_ver", i3);
        bundle.putString("old_apk_location", file2.getAbsolutePath());
        bundle.putString("new_apk_location", absolutePath);
        bundle.putString("diff_file_location", absolutePath);
        return bundle;
    }

    public Bundle a(int i2, boolean z) {
        int i3;
        File file;
        o oVar;
        int i4;
        Context context;
        o a2 = o.a();
        Context context2 = this.f7088h;
        if (z) {
            file = a2.p(context2);
            i3 = o.a().h(this.f7088h);
        } else {
            file = a2.q(context2);
            i3 = o.a().i(this.f7088h);
        }
        File file2 = new File(this.l, "x5.tbs");
        String absolutePath = file2.exists() ? file2.getAbsolutePath() : null;
        if (absolutePath == null) {
            return null;
        }
        int i5 = TbsDownloadConfig.getInstance(this.f7088h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        if (z) {
            oVar = o.a();
            context = this.f7088h;
            i4 = 6;
        } else {
            oVar = o.a();
            context = this.f7088h;
            i4 = 5;
        }
        File f2 = oVar.f(context, i4);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i2);
        bundle.putInt("old_core_ver", i3);
        bundle.putInt("new_core_ver", i5);
        bundle.putString("old_apk_location", file.getAbsolutePath());
        bundle.putString("new_apk_location", f2.getAbsolutePath());
        bundle.putString("diff_file_location", absolutePath);
        String a3 = FileUtil.a(this.f7088h, 7);
        File file3 = new File(a3);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        bundle.putString("backup_apk", new File(a3, i5 + ".tbs").getAbsolutePath());
        return bundle;
    }

    public void a(int i2) {
        if (o.a().t(this.f7088h)) {
            o.a().b();
            try {
                File file = new File(this.l, "x5.tbs");
                int a2 = a.a(this.f7088h, file);
                if (-1 == a2 || (i2 > 0 && i2 == a2)) {
                    FileUtil.b(file);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void a(boolean z) {
        b(z, false);
    }

    public boolean a() {
        TbsLog.i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #1");
        try {
            File file = new File(FileUtil.a(this.f7088h, 4), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                TbsLog.i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #2");
            } else {
                File b2 = TbsDownloader.b(TbsDownloadConfig.getInstance(this.f7088h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1));
                if (b2 != null && b2.exists()) {
                    FileUtil.b(b2, file);
                }
            }
            if (!a.a(this.f7088h, file, 0L, TbsDownloadConfig.getInstance(this.f7088h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1))) {
                return false;
            }
            TbsLog.i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #3");
            return o.a().e(this.f7088h);
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean a(boolean z, boolean z2) {
        String str;
        boolean z3;
        File i2;
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        if (Build.VERSION.SDK_INT == 23) {
            return false;
        }
        int i3 = TbsDownloadConfig.getInstance(this.f7088h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        int i4 = o.a().i(this.f7088h);
        if (i3 == 0) {
            i3 = TbsDownloadConfig.getInstance(this.f7088h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            str = "by default key";
        } else {
            str = "by new key";
        }
        this.f7084a = str;
        if (!(i3 == 0 || i3 == i4)) {
            if (z2) {
                File a2 = TbsDownloader.a(i3);
                if (a2 != null && a2.exists()) {
                    File file = new File(FileUtil.a(this.f7088h, 4), TbsDownloader.getOverSea(this.f7088h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                    try {
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (TbsDownloadConfig.getInstance(this.f7088h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1) {
                        FileUtil.b(a2, file);
                        z3 = true;
                        i2 = i();
                        if (i2 != null || !i2.exists() || !a(i2)) {
                            j();
                            if (a2 != null && a2.exists() && !a.a(this.f7088h, a2, 0L, i3) && a2 != null && a2.exists()) {
                                FileUtil.b(a2);
                            }
                        } else if (b(i3)) {
                            TbsDownloadConfig.getInstance(this.f7088h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                            TbsDownloadConfig.getInstance(this.f7088h).setDownloadInterruptCode(-214);
                            d(false);
                            if (z3) {
                                a(100, "use local backup apk in startDownload" + this.f7084a, true);
                                if (TbsDownloader.a(this.f7088h)) {
                                    tbsLogReport = TbsLogReport.getInstance(this.f7088h);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                                } else {
                                    tbsLogReport = TbsLogReport.getInstance(this.f7088h);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
                                }
                                tbsLogReport.eventReport(eventType, this.w);
                                this.w.resetArgs();
                            }
                            return true;
                        }
                    }
                }
                z3 = false;
                i2 = i();
                if (i2 != null) {
                }
                j();
                if (a2 != null) {
                    FileUtil.b(a2);
                }
            }
            if (c(false, z2)) {
                TbsDownloadConfig.getInstance(this.f7088h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                TbsDownloadConfig.getInstance(this.f7088h).setDownloadInterruptCode(-214);
                d(false);
                return true;
            } else if (!e(true) && !e(true)) {
                TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader] delete file failed!");
                TbsDownloadConfig.getInstance(this.f7088h).setDownloadInterruptCode(-301);
            }
        }
        return false;
    }

    public void b() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        this.s = true;
        if (TbsShareManager.isThirdPartyApp(this.f7088h)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.f7088h).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            if (TbsDownloader.a(this.f7088h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f7088h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f7088h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, tbsLogInfo);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x03f5, code lost:
        if (r38 == false) goto L_0x03f7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x03f7, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).mSyncMap.put(r6, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x04db, code lost:
        if (r38 == false) goto L_0x03f7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x04e3, code lost:
        if (r38 == false) goto L_0x04e5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0583, code lost:
        if (r38 != false) goto L_0x0659;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0615, code lost:
        a(113, "tbsApkFileSize=" + r9 + "  but contentLength=" + r37.m, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).setDownloadInterruptCode(-310);
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0655, code lost:
        if (r38 == false) goto L_0x03f7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x06dd, code lost:
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...Canceled!", true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).setDownloadInterruptCode(-309);
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x06ee, code lost:
        r10 = r3;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x06ef, code lost:
        r32 = r4;
        r35 = r12;
        r10 = r10;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x06f3, code lost:
        r3 = false;
        r10 = r10;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x06f4, code lost:
        r10 = r10;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0710, code lost:
        if (r37.f7085b == null) goto L_0x0736;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0717, code lost:
        if (c(true, r4) != false) goto L_0x0736;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0719, code lost:
        if (r38 != false) goto L_0x0729;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x071f, code lost:
        if (b(false) == false) goto L_0x0729;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0721, code lost:
        r32 = r4;
        r35 = r12;
        r10 = r31;
        r3 = true;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0729, code lost:
        r37.t = true;
        r32 = r4;
        r35 = r12;
        r3 = false;
        r10 = 0;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0736, code lost:
        r37.t = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x073b, code lost:
        if (r37.f7085b == null) goto L_0x073f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x073d, code lost:
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x073f, code lost:
        r10 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0741, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).setDownloadInterruptCode(-311);
        r10 = r10;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x074d, code lost:
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0754, code lost:
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0755, code lost:
        r32 = r4;
        r4 = r9;
        r35 = r12;
        r9 = r14;
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0786, code lost:
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", true);
        a(112, "downloadFlow=" + r3 + " downloadMaxflow=" + r12, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).setDownloadInterruptCode(-307);
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x07b6, code lost:
        r18 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x0811, code lost:
        r35 = r12;
        r10 = r31;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x08a4, code lost:
        b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x08a9, code lost:
        if (com.tencent.smtt.sdk.QbSdk.m == null) goto L_0x08b2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x08ab, code lost:
        com.tencent.smtt.sdk.QbSdk.m.onDownloadFinish(111);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x08b2, code lost:
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "Download is paused due to NOT_WIFI error!", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x08c0, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).setDownloadInterruptCode(-304);
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x08c3, code lost:
        r10 = r31;
        r3 = false;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x08d1, code lost:
        if (r38 == false) goto L_0x0a9a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x08d9, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x08dc, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0983, code lost:
        a(r14);
        a(r7);
        a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x098e, code lost:
        if (r37.t != false) goto L_0x099b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x0990, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).setDownloadInterruptCode(-319);
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x099b, code lost:
        if (r38 != false) goto L_0x09b5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x099d, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0a35, code lost:
        if (r38 == false) goto L_0x0a37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0a37, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:442:0x0a78, code lost:
        if (r38 != false) goto L_0x0ab2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0ab2, code lost:
        r3 = r28;
        r4 = r32;
        r12 = r35;
        r10 = r10;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x0b4e, code lost:
        if (r38 == false) goto L_0x0a37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x016a, code lost:
        r5 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0209, code lost:
        r2.put(r6, r3);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f7088h).commit();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x09e4 A[Catch: all -> 0x0abd, TryCatch #17 {all -> 0x0abd, blocks: (B:423:0x09dd, B:425:0x09e4, B:429:0x09ec, B:431:0x09f4, B:436:0x0a53, B:438:0x0a5c, B:439:0x0a63, B:440:0x0a67, B:444:0x0a7e), top: B:526:0x09dd }] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0a5c A[Catch: all -> 0x0abd, TryCatch #17 {all -> 0x0abd, blocks: (B:423:0x09dd, B:425:0x09e4, B:429:0x09ec, B:431:0x09f4, B:436:0x0a53, B:438:0x0a5c, B:439:0x0a63, B:440:0x0a67, B:444:0x0a7e), top: B:526:0x09dd }] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0a67 A[Catch: all -> 0x0abd, TRY_LEAVE, TryCatch #17 {all -> 0x0abd, blocks: (B:423:0x09dd, B:425:0x09e4, B:429:0x09ec, B:431:0x09f4, B:436:0x0a53, B:438:0x0a5c, B:439:0x0a63, B:440:0x0a67, B:444:0x0a7e), top: B:526:0x09dd }] */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0af0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0baf  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0bc3  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0bee  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x06dd A[EDGE_INSN: B:517:0x06dd->B:274:0x06dd ?: BREAK  , EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:524:0x08c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:577:0x08d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0b43 A[EDGE_INSN: B:598:0x0b43->B:473:0x0b43 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0a7b A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r37v0, types: [com.tencent.smtt.sdk.l] */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v63 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(boolean r38, boolean r39) {
        /*
            Method dump skipped, instructions count: 3139
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.l.b(boolean, boolean):void");
    }

    public boolean b(boolean z) {
        String[] strArr;
        int i2;
        if ((z && !o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.f7088h))) || (strArr = this.f7085b) == null || (i2 = this.f7086c) < 0 || i2 >= strArr.length) {
            return false;
        }
        this.f7086c = i2 + 1;
        this.k = strArr[i2];
        this.q = 0;
        this.r = 0;
        this.m = -1L;
        this.p = false;
        this.s = false;
        this.t = false;
        this.z = false;
        return true;
    }

    public int c(boolean z) {
        File a2 = a(this.f7088h);
        if (z) {
            if (a2 == null) {
                return 0;
            }
            return a.a(this.f7088h, new File(a2, TbsDownloader.getBackupFileName(true)));
        } else if (a2 == null) {
            return 0;
        } else {
            Context context = this.f7088h;
            return a.a(context, new File(a2, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)));
        }
    }

    public void c() {
        b();
        e(false);
        e(true);
    }

    public boolean d() {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.isDownloadForeground] mIsDownloadForeground=" + this.D);
        return this.D;
    }

    public void e() {
        TbsLog.i(TbsDownloader.LOGTAG, "pauseDownload,isPause=" + this.f7087d + "isDownloading=" + TbsDownloader.isDownloading());
        if (!this.f7087d && TbsDownloader.isDownloading()) {
            b();
            this.f7087d = true;
            this.z = false;
        }
    }

    public void f() {
        TbsLog.i(TbsDownloader.LOGTAG, "resumeDownload,isPause=" + this.f7087d + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.f7087d && TbsDownloader.isDownloading()) {
            this.f7087d = false;
            a(false);
        }
    }
}
