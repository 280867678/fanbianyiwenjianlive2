package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.lzy.okgo.model.HttpHeaders;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C3788a;
import com.tencent.smtt.utils.C3825p;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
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

/* renamed from: com.tencent.smtt.sdk.l */
/* loaded from: classes2.dex */
public class C3737l {

    /* renamed from: e */
    public static int f11163e = 5;

    /* renamed from: f */
    public static int f11164f = 1;

    /* renamed from: g */
    public static final String[] f11165g = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};

    /* renamed from: A */
    public Handler f11166A;

    /* renamed from: D */
    public boolean f11169D;

    /* renamed from: a */
    public String f11170a;

    /* renamed from: h */
    public Context f11174h;

    /* renamed from: i */
    public String f11175i;

    /* renamed from: j */
    public String f11176j;

    /* renamed from: k */
    public String f11177k;

    /* renamed from: l */
    public File f11178l;

    /* renamed from: m */
    public long f11179m;

    /* renamed from: p */
    public boolean f11182p;

    /* renamed from: q */
    public int f11183q;

    /* renamed from: r */
    public int f11184r;

    /* renamed from: s */
    public boolean f11185s;

    /* renamed from: t */
    public boolean f11186t;

    /* renamed from: u */
    public HttpURLConnection f11187u;

    /* renamed from: v */
    public String f11188v;

    /* renamed from: w */
    public TbsLogReport.TbsLogInfo f11189w;

    /* renamed from: x */
    public String f11190x;

    /* renamed from: y */
    public int f11191y;

    /* renamed from: z */
    public boolean f11192z;

    /* renamed from: d */
    public boolean f11173d = false;

    /* renamed from: n */
    public int f11180n = 30000;

    /* renamed from: o */
    public int f11181o = 20000;

    /* renamed from: C */
    public int f11168C = f11163e;

    /* renamed from: b */
    public String[] f11171b = null;

    /* renamed from: c */
    public int f11172c = 0;

    /* renamed from: B */
    public Set<String> f11167B = new HashSet();

    public C3737l(Context context) throws NullPointerException {
        this.f11174h = context.getApplicationContext();
        this.f11189w = TbsLogReport.getInstance(this.f11174h).tbsLogInfo();
        this.f11188v = "tbs_downloading_" + this.f11174h.getPackageName();
        C3741o.m11672a();
        this.f11178l = C3741o.m11606s(this.f11174h);
        if (this.f11178l != null) {
            m11707g();
            this.f11190x = null;
            this.f11191y = -1;
            return;
        }
        throw new NullPointerException("TbsCorePrivateDir is null!");
    }

    /* renamed from: a */
    private long m11733a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f11189w.setDownConsumeTime(currentTimeMillis - j);
        this.f11189w.setDownloadSize(j2);
        return currentTimeMillis;
    }

    @TargetApi(8)
    /* renamed from: a */
    public static File m11732a(Context context) {
        try {
            File file = Build.VERSION.SDK_INT >= 8 ? new File(FileUtil.m11374a(context, 4)) : null;
            if (file != null && !file.exists() && !file.isDirectory()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m11336e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static File m11731a(Context context, int i) {
        File file = new File(FileUtil.m11374a(context, i));
        if (file.exists() && file.isDirectory()) {
            if (new File(file, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)).exists()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: a */
    private String m11725a(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        return stackTraceString.length() > 1024 ? stackTraceString.substring(0, 1024) : stackTraceString;
    }

    /* renamed from: a */
    private String m11724a(URL url) {
        try {
            return InetAddress.getByName(url.getHost()).getHostAddress();
        } catch (Error e) {
            e.printStackTrace();
            return "";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    private void m11736a(int i, String str, boolean z) {
        if (z || this.f11183q > this.f11168C) {
            this.f11189w.setErrorCode(i);
            this.f11189w.setFailDetail(str);
        }
    }

    /* renamed from: a */
    private void m11734a(long j) {
        this.f11183q++;
        if (j <= 0) {
            try {
                j = m11700n();
            } catch (Exception unused) {
                return;
            }
        }
        Thread.sleep(j);
    }

    /* renamed from: a */
    private void m11729a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m11727a(File file, Context context) {
        boolean contains;
        synchronized (C3788a.class) {
            if (file != null) {
                if (file.exists()) {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        try {
                            File a = m11732a(context);
                            if (a != null) {
                                File file2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1 ? new File(a, TbsDownloader.getBackupFileName(true)) : new File(a, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                                file2.delete();
                                FileUtil.m11351b(file, file2);
                                boolean contains2 = file2.getName().contains("tbs.org");
                                if (file2.getName().contains("x5.tbs.decouple") || contains2) {
                                    File[] listFiles = a.listFiles();
                                    Pattern compile = Pattern.compile(C3788a.m11317a(contains) + "(.*)");
                                    for (File file3 : listFiles) {
                                        if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                            file3.delete();
                                        }
                                    }
                                    File file4 = new File(a, C3788a.m11317a(contains) + InstructionFileId.DOT + TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                    if (file4.exists()) {
                                        TbsLog.m11336e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]delete bacup config file error ");
                                        return;
                                    }
                                    file4.createNewFile();
                                }
                                if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1 && TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0) == C3788a.m11321a(context, file)) {
                                    int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                                    if (i == 5 || i == 3) {
                                        TbsLog.m11334i("TbsApkDownloader", "response code=" + i + "return backup decouple apk");
                                    }
                                    File file5 = new File(a, TbsDownloader.getBackupFileName(true));
                                    if (C3788a.m11321a(context, file) != C3788a.m11321a(context, file5)) {
                                        file5.delete();
                                        FileUtil.m11351b(file, file5);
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

    /* renamed from: a */
    private void m11726a(String str) throws Exception {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = this.f11187u;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.m11336e(TbsDownloader.LOGTAG, "[initHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
        }
        this.f11187u = (HttpURLConnection) url.openConnection();
        this.f11187u.setRequestProperty("User-Agent", TbsDownloader.m11940b(this.f11174h));
        this.f11187u.setRequestProperty(HttpHeaders.HEAD_KEY_ACCEPT_ENCODING, "identity");
        this.f11187u.setRequestMethod("GET");
        this.f11187u.setInstanceFollowRedirects(false);
        this.f11187u.setConnectTimeout(this.f11181o);
        this.f11187u.setReadTimeout(this.f11180n);
    }

    /* renamed from: a */
    private boolean m11728a(File file) {
        int i = TbsDownloadConfig.getInstance(this.f11174h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.f11174h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        }
        return C3788a.m11320a(this.f11174h, file, 0L, i);
    }

    @TargetApi(8)
    /* renamed from: b */
    public static File m11719b(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 8) {
                return null;
            }
            File a = m11731a(context, 4);
            if (a == null) {
                a = m11731a(context, 3);
            }
            if (a == null) {
                a = m11731a(context, 2);
            }
            return a == null ? m11731a(context, 1) : a;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m11336e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private boolean m11720b(int i) {
        try {
            File file = new File(this.f11178l, "x5.tbs");
            File a = m11732a(this.f11174h);
            if (a == null) {
                return false;
            }
            File file2 = new File(a, TbsDownloader.getOverSea(this.f11174h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
            file.delete();
            FileUtil.m11351b(file2, file);
            if (C3788a.m11320a(this.f11174h, file, 0L, i)) {
                return true;
            }
            TbsLog.m11334i(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] verifyTbsApk error!!");
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m11336e(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] Exception is " + e.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public static void m11715c(Context context) {
        try {
            C3741o.m11672a();
            File s = C3741o.m11606s(context);
            new File(s, "x5.tbs").delete();
            new File(s, "x5.tbs.temp").delete();
            File a = m11732a(context);
            if (a != null) {
                new File(a, TbsDownloader.getBackupFileName(false)).delete();
                new File(a, "x5.oversea.tbs.org").delete();
                File[] listFiles = a.listFiles();
                Pattern compile = Pattern.compile(C3788a.m11317a(true) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        file.delete();
                    }
                }
                Pattern compile2 = Pattern.compile(C3788a.m11317a(false) + "(.*)");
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
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m11713c(boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C3737l.m11713c(boolean, boolean):boolean");
    }

    /* renamed from: d */
    private void m11711d(boolean z) {
        Bundle a;
        C3825p.m11190a(this.f11174h);
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(this.f11174h);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -123);
        instance.commit();
        QbSdk.f10791m.onDownloadFinish(z ? 100 : 120);
        int i = instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean a2 = TbsDownloader.m11953a(this.f11174h);
        if (i == 5) {
            a = m11735a(i, a2);
            if (a == null) {
                return;
            }
        } else if (i == 3 || i > 10000) {
            File a3 = m11732a(this.f11174h);
            if (a3 != null) {
                a = m11737a(i, a3, a2);
            } else {
                m11716c();
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                instance.commit();
                return;
            }
        } else {
            C3741o.m11672a().m11660a(this.f11174h, new File(this.f11178l, "x5.tbs").getAbsolutePath(), instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            m11727a(new File(this.f11178l, "x5.tbs"), this.f11174h);
            return;
        }
        C3741o.m11672a().m11647b(this.f11174h, a);
    }

    /* renamed from: e */
    private boolean m11709e(boolean z) {
        TbsLog.m11334i(TbsDownloader.LOGTAG, "[TbsApkDownloader.deleteFile] isApk=" + z);
        File file = z ? new File(this.f11178l, "x5.tbs") : new File(this.f11178l, "x5.tbs.temp");
        if (file.exists()) {
            FileUtil.m11352b(file);
        }
        return true;
    }

    /* renamed from: g */
    private void m11707g() {
        this.f11183q = 0;
        this.f11184r = 0;
        this.f11179m = -1L;
        this.f11177k = null;
        this.f11182p = false;
        this.f11185s = false;
        this.f11186t = false;
        this.f11192z = false;
    }

    /* renamed from: h */
    private void m11706h() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        TbsLog.m11334i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest]");
        HttpURLConnection httpURLConnection = this.f11187u;
        if (httpURLConnection != null) {
            if (!this.f11185s) {
                this.f11189w.setResolveIp(m11724a(httpURLConnection.getURL()));
            }
            try {
                this.f11187u.disconnect();
            } catch (Throwable th) {
                TbsLog.m11336e(TbsDownloader.LOGTAG, "[closeHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
            this.f11187u = null;
        }
        TbsLogReport.TbsLogInfo tbsLogInfo = this.f11189w;
        int i = tbsLogInfo.f10925a;
        if (!this.f11185s && this.f11192z) {
            tbsLogInfo.setEventTime(System.currentTimeMillis());
            String apnInfo = Apn.getApnInfo(this.f11174h);
            if (apnInfo == null) {
                apnInfo = "";
            }
            int apnType = Apn.getApnType(this.f11174h);
            this.f11189w.setApn(apnInfo);
            this.f11189w.setNetworkType(apnType);
            if (apnType != this.f11191y || !apnInfo.equals(this.f11190x)) {
                this.f11189w.setNetworkChange(0);
            }
            int i2 = this.f11189w.f10925a;
            if ((i2 == 0 || i2 == 107) && this.f11189w.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.f11174h) || !m11701m())) {
                m11736a(101, (String) null, true);
            }
            if (TbsDownloader.m11953a(this.f11174h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f11174h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f11174h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, this.f11189w);
            this.f11189w.resetArgs();
            if (i != 100) {
                QbSdk.f10791m.onDownloadFinish(i);
            }
        } else if (!this.f11173d) {
            TbsDownloader.f10897a = false;
        }
    }

    /* renamed from: i */
    private File m11705i() {
        return TbsDownloader.m11953a(this.f11174h) ? new File(FileUtil.m11374a(this.f11174h, 4), TbsDownloader.getBackupFileName(true)) : new File(FileUtil.m11374a(this.f11174h, 4), TbsDownloader.getOverSea(this.f11174h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
    }

    /* renamed from: j */
    private void m11704j() {
        try {
            File i = m11705i();
            if (i != null && i.exists()) {
                FileUtil.m11352b(i);
                File[] listFiles = i.getParentFile().listFiles();
                Pattern compile = Pattern.compile(C3788a.m11317a(TbsDownloader.m11953a(this.f11174h)) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        FileUtil.m11352b(file);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: k */
    private boolean m11703k() {
        return new File(this.f11178l, "x5.tbs.temp").exists();
    }

    /* renamed from: l */
    private long m11702l() {
        File file = new File(this.f11178l, "x5.tbs.temp");
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    /* renamed from: m */
    private boolean m11701m() {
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
                    int i = 0;
                    do {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            } else if (readLine.contains("TTL") || readLine.contains("ttl")) {
                                z = true;
                                break;
                            } else {
                                i++;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            closeable = inputStream;
                            try {
                                th.printStackTrace();
                                m11729a(closeable);
                                m11729a(inputStreamReader);
                                m11729a(bufferedReader);
                                return z;
                            } catch (Throwable th3) {
                                m11729a(closeable);
                                m11729a(inputStreamReader);
                                m11729a(bufferedReader);
                                throw th3;
                            }
                        }
                    } while (i < 5);
                    m11729a(inputStream);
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
        m11729a(inputStreamReader);
        m11729a(bufferedReader);
        return z;
    }

    /* renamed from: n */
    private long m11700n() {
        int i = this.f11183q;
        return (i == 1 || i == 2) ? this.f11183q * 20000 : (i == 3 || i == 4) ? 100000L : 200000L;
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
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m11699o() {
        /*
            r8 = this;
            android.content.Context r0 = r8.f11174h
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
            com.tencent.smtt.utils.TbsLog.m11334i(r4, r3)
            r3 = 0
            if (r0 == 0) goto L_0x0095
            android.content.Context r0 = r8.f11174h
            java.lang.String r0 = com.tencent.smtt.utils.Apn.getWifiSSID(r0)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "[TbsApkDwonloader.detectWifiNetworkAvailable] localBSSID="
            r5.append(r6)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            com.tencent.smtt.utils.TbsLog.m11334i(r4, r5)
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
            com.tencent.smtt.utils.TbsLog.m11334i(r4, r6)     // Catch: all -> 0x0084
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
            java.util.Set<java.lang.String> r1 = r8.f11167B
            boolean r1 = r1.contains(r0)
            if (r1 != 0) goto L_0x00be
            java.util.Set<java.lang.String> r1 = r8.f11167B
            r1.add(r0)
            r8.m11698p()
            android.os.Handler r1 = r8.f11166A
            r3 = 150(0x96, float:2.1E-43)
            android.os.Message r1 = r1.obtainMessage(r3, r0)
            android.os.Handler r3 = r8.f11166A
            r4 = 120000(0x1d4c0, double:5.9288E-319)
            r3.sendMessageDelayed(r1, r4)
        L_0x00be:
            if (r2 == 0) goto L_0x00cd
            java.util.Set<java.lang.String> r1 = r8.f11167B
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto L_0x00cd
            java.util.Set<java.lang.String> r1 = r8.f11167B
            r1.remove(r0)
        L_0x00cd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C3737l.m11699o():boolean");
    }

    /* renamed from: p */
    private void m11698p() {
        if (this.f11166A == null) {
            this.f11166A = new Handler(HandlerThreadC3740n.m11678a().getLooper()) { // from class: com.tencent.smtt.sdk.l.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message.what == 150) {
                        C3737l.this.m11699o();
                    }
                }
            };
        }
    }

    /* renamed from: a */
    public Bundle m11737a(int i, File file, boolean z) {
        File file2;
        if (z) {
            file2 = new File(file, TbsDownloader.getBackupFileName(true));
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.f11174h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
        }
        int a = C3788a.m11321a(this.f11174h, file2);
        File file3 = new File(this.f11178l, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i2 = TbsDownloadConfig.getInstance(this.f11174h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", a);
        bundle.putInt("new_core_ver", i2);
        bundle.putString("old_apk_location", file2.getAbsolutePath());
        bundle.putString("new_apk_location", absolutePath);
        bundle.putString("diff_file_location", absolutePath);
        return bundle;
    }

    /* renamed from: a */
    public Bundle m11735a(int i, boolean z) {
        int i2;
        File file;
        C3741o oVar;
        int i3;
        Context context;
        C3741o a = C3741o.m11672a();
        Context context2 = this.f11174h;
        if (z) {
            file = a.m11609p(context2);
            i2 = C3741o.m11672a().m11620h(this.f11174h);
        } else {
            file = a.m11608q(context2);
            i2 = C3741o.m11672a().m11618i(this.f11174h);
        }
        File file2 = new File(this.f11178l, "x5.tbs");
        String absolutePath = file2.exists() ? file2.getAbsolutePath() : null;
        if (absolutePath == null) {
            return null;
        }
        int i4 = TbsDownloadConfig.getInstance(this.f11174h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        if (z) {
            oVar = C3741o.m11672a();
            context = this.f11174h;
            i3 = 6;
        } else {
            oVar = C3741o.m11672a();
            context = this.f11174h;
            i3 = 5;
        }
        File f = oVar.m11625f(context, i3);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", i2);
        bundle.putInt("new_core_ver", i4);
        bundle.putString("old_apk_location", file.getAbsolutePath());
        bundle.putString("new_apk_location", f.getAbsolutePath());
        bundle.putString("diff_file_location", absolutePath);
        String a2 = FileUtil.m11374a(this.f11174h, 7);
        File file3 = new File(a2);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        bundle.putString("backup_apk", new File(a2, i4 + ".tbs").getAbsolutePath());
        return bundle;
    }

    /* renamed from: a */
    public void m11738a(int i) {
        if (C3741o.m11672a().m11605t(this.f11174h)) {
            C3741o.m11672a().m11651b();
            try {
                File file = new File(this.f11178l, "x5.tbs");
                int a = C3788a.m11321a(this.f11174h, file);
                if (-1 == a || (i > 0 && i == a)) {
                    FileUtil.m11352b(file);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public void m11723a(boolean z) {
        m11717b(z, false);
    }

    /* renamed from: a */
    public boolean m11739a() {
        TbsLog.m11334i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #1");
        try {
            File file = new File(FileUtil.m11374a(this.f11174h, 4), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                TbsLog.m11334i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #2");
            } else {
                File b = TbsDownloader.m11941b(TbsDownloadConfig.getInstance(this.f11174h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1));
                if (b != null && b.exists()) {
                    FileUtil.m11351b(b, file);
                }
            }
            if (!C3788a.m11320a(this.f11174h, file, 0L, TbsDownloadConfig.getInstance(this.f11174h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1))) {
                return false;
            }
            TbsLog.m11334i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #3");
            return C3741o.m11672a().m11630e(this.f11174h);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m11722a(boolean z, boolean z2) {
        String str;
        boolean z3;
        File i;
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        if (Build.VERSION.SDK_INT == 23) {
            return false;
        }
        int i2 = TbsDownloadConfig.getInstance(this.f11174h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        int i3 = C3741o.m11672a().m11618i(this.f11174h);
        if (i2 == 0) {
            i2 = TbsDownloadConfig.getInstance(this.f11174h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            str = "by default key";
        } else {
            str = "by new key";
        }
        this.f11170a = str;
        if (!(i2 == 0 || i2 == i3)) {
            if (z2) {
                File a = TbsDownloader.m11954a(i2);
                if (a != null && a.exists()) {
                    File file = new File(FileUtil.m11374a(this.f11174h, 4), TbsDownloader.getOverSea(this.f11174h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                    try {
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (TbsDownloadConfig.getInstance(this.f11174h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1) {
                        FileUtil.m11351b(a, file);
                        z3 = true;
                        i = m11705i();
                        if (i != null || !i.exists() || !m11728a(i)) {
                            m11704j();
                            if (a != null && a.exists() && !C3788a.m11320a(this.f11174h, a, 0L, i2) && a != null && a.exists()) {
                                FileUtil.m11352b(a);
                            }
                        } else if (m11720b(i2)) {
                            TbsDownloadConfig.getInstance(this.f11174h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                            TbsDownloadConfig.getInstance(this.f11174h).setDownloadInterruptCode(-214);
                            m11711d(false);
                            if (z3) {
                                m11736a(100, "use local backup apk in startDownload" + this.f11170a, true);
                                if (TbsDownloader.m11953a(this.f11174h)) {
                                    tbsLogReport = TbsLogReport.getInstance(this.f11174h);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                                } else {
                                    tbsLogReport = TbsLogReport.getInstance(this.f11174h);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
                                }
                                tbsLogReport.eventReport(eventType, this.f11189w);
                                this.f11189w.resetArgs();
                            }
                            return true;
                        }
                    }
                }
                z3 = false;
                i = m11705i();
                if (i != null) {
                }
                m11704j();
                if (a != null) {
                    FileUtil.m11352b(a);
                }
            }
            if (m11713c(false, z2)) {
                TbsDownloadConfig.getInstance(this.f11174h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                TbsDownloadConfig.getInstance(this.f11174h).setDownloadInterruptCode(-214);
                m11711d(false);
                return true;
            } else if (!m11709e(true) && !m11709e(true)) {
                TbsLog.m11336e(TbsDownloader.LOGTAG, "[TbsApkDownloader] delete file failed!");
                TbsDownloadConfig.getInstance(this.f11174h).setDownloadInterruptCode(-301);
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m11721b() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        this.f11185s = true;
        if (TbsShareManager.isThirdPartyApp(this.f11174h)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.f11174h).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            if (TbsDownloader.m11953a(this.f11174h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f11174h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f11174h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, tbsLogInfo);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x03f5, code lost:
        if (r38 == false) goto L_0x03f7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x03f7, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).mSyncMap.put(r6, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).commit();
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
        m11736a(113, "tbsApkFileSize=" + r9 + "  but contentLength=" + r37.f11179m, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).setDownloadInterruptCode(-310);
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0655, code lost:
        if (r38 == false) goto L_0x03f7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x06dd, code lost:
        com.tencent.smtt.utils.TbsLog.m11333i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...Canceled!", true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).setDownloadInterruptCode(-309);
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
        if (r37.f11171b == null) goto L_0x0736;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0717, code lost:
        if (m11713c(true, r4) != false) goto L_0x0736;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0719, code lost:
        if (r38 != false) goto L_0x0729;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x071f, code lost:
        if (m11718b(false) == false) goto L_0x0729;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0721, code lost:
        r32 = r4;
        r35 = r12;
        r10 = r31;
        r3 = true;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0729, code lost:
        r37.f11186t = true;
        r32 = r4;
        r35 = r12;
        r3 = false;
        r10 = 0;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0736, code lost:
        r37.f11186t = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x073b, code lost:
        if (r37.f11171b == null) goto L_0x073f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x073d, code lost:
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x073f, code lost:
        r10 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0741, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).setDownloadInterruptCode(-311);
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
        com.tencent.smtt.utils.TbsLog.m11333i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", true);
        m11736a(112, "downloadFlow=" + r3 + " downloadMaxflow=" + r12, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).setDownloadInterruptCode(-307);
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
        m11721b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x08a9, code lost:
        if (com.tencent.smtt.sdk.QbSdk.f10791m == null) goto L_0x08b2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x08ab, code lost:
        com.tencent.smtt.sdk.QbSdk.f10791m.onDownloadFinish(111);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x08b2, code lost:
        com.tencent.smtt.utils.TbsLog.m11333i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "Download is paused due to NOT_WIFI error!", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x08c0, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).setDownloadInterruptCode(-304);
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
        m11729a(r14);
        m11729a(r7);
        m11729a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x098e, code lost:
        if (r37.f11186t != false) goto L_0x099b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x0990, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).setDownloadInterruptCode(-319);
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x099b, code lost:
        if (r38 != false) goto L_0x09b5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x099d, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0a35, code lost:
        if (r38 == false) goto L_0x0a37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0a37, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).commit();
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
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f11174h).commit();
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
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m11717b(boolean r38, boolean r39) {
        /*
            Method dump skipped, instructions count: 3139
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C3737l.m11717b(boolean, boolean):void");
    }

    /* renamed from: b */
    public boolean m11718b(boolean z) {
        String[] strArr;
        int i;
        if ((z && !m11699o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.f11174h))) || (strArr = this.f11171b) == null || (i = this.f11172c) < 0 || i >= strArr.length) {
            return false;
        }
        this.f11172c = i + 1;
        this.f11177k = strArr[i];
        this.f11183q = 0;
        this.f11184r = 0;
        this.f11179m = -1L;
        this.f11182p = false;
        this.f11185s = false;
        this.f11186t = false;
        this.f11192z = false;
        return true;
    }

    /* renamed from: c */
    public int m11714c(boolean z) {
        File a = m11732a(this.f11174h);
        if (z) {
            if (a == null) {
                return 0;
            }
            return C3788a.m11321a(this.f11174h, new File(a, TbsDownloader.getBackupFileName(true)));
        } else if (a == null) {
            return 0;
        } else {
            Context context = this.f11174h;
            return C3788a.m11321a(context, new File(a, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)));
        }
    }

    /* renamed from: c */
    public void m11716c() {
        m11721b();
        m11709e(false);
        m11709e(true);
    }

    /* renamed from: d */
    public boolean m11712d() {
        TbsLog.m11334i(TbsDownloader.LOGTAG, "[TbsApkDownloader.isDownloadForeground] mIsDownloadForeground=" + this.f11169D);
        return this.f11169D;
    }

    /* renamed from: e */
    public void m11710e() {
        TbsLog.m11334i(TbsDownloader.LOGTAG, "pauseDownload,isPause=" + this.f11173d + "isDownloading=" + TbsDownloader.isDownloading());
        if (!this.f11173d && TbsDownloader.isDownloading()) {
            m11721b();
            this.f11173d = true;
            this.f11192z = false;
        }
    }

    /* renamed from: f */
    public void m11708f() {
        TbsLog.m11334i(TbsDownloader.LOGTAG, "resumeDownload,isPause=" + this.f11173d + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.f11173d && TbsDownloader.isDownloading()) {
            this.f11173d = false;
            m11723a(false);
        }
    }
}
