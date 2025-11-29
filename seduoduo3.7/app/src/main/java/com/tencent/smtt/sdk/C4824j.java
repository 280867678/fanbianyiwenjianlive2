package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C4875a;
import com.tencent.smtt.utils.C4912p;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import de.robv.android.xposed.callbacks.XCallback;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: com.tencent.smtt.sdk.j */
/* loaded from: classes2.dex */
public class C4824j {

    /* renamed from: d */
    public static int f33526d = 5;

    /* renamed from: e */
    public static int f33527e = 1;

    /* renamed from: f */
    public static final String[] f33528f = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};

    /* renamed from: C */
    public boolean f33531C;

    /* renamed from: a */
    public String f33532a;

    /* renamed from: g */
    public Context f33535g;

    /* renamed from: h */
    public String f33536h;

    /* renamed from: i */
    public String f33537i;

    /* renamed from: j */
    public String f33538j;

    /* renamed from: k */
    public File f33539k;

    /* renamed from: l */
    public long f33540l;

    /* renamed from: o */
    public boolean f33543o;

    /* renamed from: p */
    public int f33544p;

    /* renamed from: q */
    public int f33545q;

    /* renamed from: r */
    public boolean f33546r;

    /* renamed from: s */
    public boolean f33547s;

    /* renamed from: t */
    public HttpURLConnection f33548t;

    /* renamed from: u */
    public String f33549u;

    /* renamed from: v */
    public TbsLogReport.TbsLogInfo f33550v;

    /* renamed from: w */
    public String f33551w;

    /* renamed from: x */
    public int f33552x;

    /* renamed from: y */
    public boolean f33553y;

    /* renamed from: z */
    public Handler f33554z;

    /* renamed from: m */
    public int f33541m = 30000;

    /* renamed from: n */
    public int f33542n = 20000;

    /* renamed from: B */
    public int f33530B = f33526d;

    /* renamed from: b */
    public String[] f33533b = null;

    /* renamed from: c */
    public int f33534c = 0;

    /* renamed from: A */
    public Set<String> f33529A = new HashSet();

    public C4824j(Context context) throws NullPointerException {
        this.f33535g = context.getApplicationContext();
        this.f33550v = TbsLogReport.getInstance(this.f33535g).tbsLogInfo();
        this.f33549u = "tbs_downloading_" + this.f33535g.getPackageName();
        C4828m.m7949a();
        this.f33539k = C4828m.m7883s(this.f33535g);
        if (this.f33539k != null) {
            m7984e();
            this.f33551w = null;
            this.f33552x = -1;
            return;
        }
        throw new NullPointerException("TbsCorePrivateDir is null!");
    }

    /* renamed from: a */
    private long m8007a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f33550v.setDownConsumeTime(currentTimeMillis - j);
        this.f33550v.setDownloadSize(j2);
        return currentTimeMillis;
    }

    @TargetApi(8)
    /* renamed from: a */
    public static File m8006a(Context context) {
        try {
            File file = Build.VERSION.SDK_INT >= 8 ? new File(FileUtil.m7652a(context, 4)) : null;
            if (file != null && !file.exists() && !file.isDirectory()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m7614e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static File m8005a(Context context, int i) {
        File file = new File(FileUtil.m7652a(context, i));
        if (file.exists() && file.isDirectory()) {
            if (new File(file, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)).exists()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: a */
    private String m7999a(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        return stackTraceString.length() > 1024 ? stackTraceString.substring(0, 1024) : stackTraceString;
    }

    /* renamed from: a */
    private String m7998a(URL url) {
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
    private void m8010a(int i, String str, boolean z) {
        if (z || this.f33544p > this.f33530B) {
            this.f33550v.setErrorCode(i);
            this.f33550v.setFailDetail(str);
        }
    }

    /* renamed from: a */
    private void m8008a(long j) {
        this.f33544p++;
        if (j <= 0) {
            try {
                j = m7977l();
            } catch (Exception unused) {
                return;
            }
        }
        Thread.sleep(j);
    }

    /* renamed from: a */
    private void m8003a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m8001a(File file, Context context) {
        boolean contains;
        synchronized (C4875a.class) {
            if (file != null) {
                if (file.exists()) {
                    try {
                        File a = m8006a(context);
                        if (a != null) {
                            File file2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1 ? new File(a, TbsDownloader.getBackupFileName(true)) : new File(a, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                            file2.delete();
                            FileUtil.m7629b(file, file2);
                            boolean contains2 = file2.getName().contains("tbs.org");
                            if (file2.getName().contains("x5.tbs.decouple") || contains2) {
                                File[] listFiles = a.listFiles();
                                Pattern compile = Pattern.compile(C4875a.m7596a(contains) + "(.*)");
                                for (File file3 : listFiles) {
                                    if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                        file3.delete();
                                    }
                                }
                                File file4 = new File(a, C4875a.m7596a(contains) + "." + TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                if (file4.exists()) {
                                    TbsLog.m7614e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]delete bacup config file error ");
                                    return;
                                }
                                file4.createNewFile();
                            }
                            if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1 && TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0) == C4875a.m7600a(context, file)) {
                                int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                                if (i == 5 || i == 3) {
                                    TbsLog.m7612i("TbsApkDownloader", "response code=" + i + "return backup decouple apk");
                                }
                                File file5 = new File(a, TbsDownloader.getBackupFileName(true));
                                if (C4875a.m7600a(context, file) != C4875a.m7600a(context, file5)) {
                                    file5.delete();
                                    FileUtil.m7629b(file, file5);
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private void m8000a(String str) throws Exception {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = this.f33548t;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.m7614e(TbsDownloader.LOGTAG, "[initHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
        }
        this.f33548t = (HttpURLConnection) url.openConnection();
        this.f33548t.setRequestProperty("User-Agent", TbsDownloader.m8161b(this.f33535g));
        this.f33548t.setRequestProperty("Accept-Encoding", "identity");
        this.f33548t.setRequestMethod("GET");
        this.f33548t.setInstanceFollowRedirects(false);
        this.f33548t.setConnectTimeout(this.f33542n);
        this.f33548t.setReadTimeout(this.f33541m);
    }

    /* renamed from: a */
    private boolean m8002a(File file) {
        int i = TbsDownloadConfig.getInstance(this.f33535g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.f33535g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        }
        return C4875a.m7599a(this.f33535g, file, 0L, i);
    }

    @TargetApi(8)
    /* renamed from: b */
    public static File m7993b(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 8) {
                return null;
            }
            File a = m8005a(context, 4);
            if (a == null) {
                a = m8005a(context, 3);
            }
            if (a == null) {
                a = m8005a(context, 2);
            }
            return a == null ? m8005a(context, 1) : a;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m7614e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private boolean m7994b(int i) {
        try {
            File file = new File(this.f33539k, "x5.tbs");
            File a = m8006a(this.f33535g);
            if (a == null) {
                return false;
            }
            File file2 = new File(a, TbsDownloader.getOverSea(this.f33535g) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
            file.delete();
            FileUtil.m7629b(file2, file);
            if (C4875a.m7599a(this.f33535g, file, 0L, i)) {
                return true;
            }
            TbsLog.m7612i(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] verifyTbsApk error!!");
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m7614e(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] Exception is " + e.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public static void m7989c(Context context) {
        try {
            C4828m.m7949a();
            File s = C4828m.m7883s(context);
            new File(s, "x5.tbs").delete();
            new File(s, "x5.tbs.temp").delete();
            File a = m8006a(context);
            if (a != null) {
                new File(a, TbsDownloader.getBackupFileName(false)).delete();
                new File(a, "x5.oversea.tbs.org").delete();
                File[] listFiles = a.listFiles();
                Pattern compile = Pattern.compile(C4875a.m7596a(true) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        file.delete();
                    }
                }
                Pattern compile2 = Pattern.compile(C4875a.m7596a(false) + "(.*)");
                for (File file2 : listFiles) {
                    if (compile2.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    private void m7988c(boolean z) {
        Bundle a;
        C4912p.m7472a(this.f33535g);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(this.f33535g);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -123);
        tbsDownloadConfig.commit();
        QbSdk.f33206m.onDownloadFinish(z ? 100 : 120);
        int i = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean a2 = TbsDownloader.m8174a(this.f33535g);
        if (i == 5) {
            a = m8009a(i, a2);
            if (a == null) {
                return;
            }
        } else if (i == 3 || i > 10000) {
            File a3 = m8006a(this.f33535g);
            if (a3 != null) {
                a = m8011a(i, a3, a2);
            } else {
                m7990c();
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                tbsDownloadConfig.commit();
                return;
            }
        } else {
            C4828m.m7949a().m7937a(this.f33535g, new File(this.f33539k, "x5.tbs").getAbsolutePath(), tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            m8001a(new File(this.f33539k, "x5.tbs"), this.f33535g);
            return;
        }
        C4828m.m7949a().m7924b(this.f33535g, a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0085, code lost:
        if (r10 != r8) goto L21;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m7987c(boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4824j.m7987c(boolean, boolean):boolean");
    }

    /* renamed from: d */
    private boolean m7985d(boolean z) {
        TbsLog.m7612i(TbsDownloader.LOGTAG, "[TbsApkDownloader.deleteFile] isApk=" + z);
        File file = z ? new File(this.f33539k, "x5.tbs") : new File(this.f33539k, "x5.tbs.temp");
        if (file.exists()) {
            FileUtil.m7630b(file);
        }
        return true;
    }

    /* renamed from: e */
    private void m7984e() {
        this.f33544p = 0;
        this.f33545q = 0;
        this.f33540l = -1L;
        this.f33538j = null;
        this.f33543o = false;
        this.f33546r = false;
        this.f33547s = false;
        this.f33553y = false;
    }

    /* renamed from: f */
    private void m7983f() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        TbsLog.m7612i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest]");
        HttpURLConnection httpURLConnection = this.f33548t;
        if (httpURLConnection != null) {
            if (!this.f33546r) {
                this.f33550v.setResolveIp(m7998a(httpURLConnection.getURL()));
            }
            try {
                this.f33548t.disconnect();
            } catch (Throwable th) {
                TbsLog.m7614e(TbsDownloader.LOGTAG, "[closeHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
            this.f33548t = null;
        }
        TbsLogReport.TbsLogInfo tbsLogInfo = this.f33550v;
        int i = tbsLogInfo.f33340a;
        if (this.f33546r || !this.f33553y) {
            TbsDownloader.f33313a = false;
            return;
        }
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        String apnInfo = Apn.getApnInfo(this.f33535g);
        if (apnInfo == null) {
            apnInfo = "";
        }
        int apnType = Apn.getApnType(this.f33535g);
        this.f33550v.setApn(apnInfo);
        this.f33550v.setNetworkType(apnType);
        if (apnType != this.f33552x || !apnInfo.equals(this.f33551w)) {
            this.f33550v.setNetworkChange(0);
        }
        int i2 = this.f33550v.f33340a;
        if ((i2 == 0 || i2 == 107) && this.f33550v.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.f33535g) || !m7978k())) {
            m8010a(101, (String) null, true);
        }
        if (TbsDownloader.m8174a(this.f33535g)) {
            tbsLogReport = TbsLogReport.getInstance(this.f33535g);
            eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
        } else {
            tbsLogReport = TbsLogReport.getInstance(this.f33535g);
            eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
        }
        tbsLogReport.eventReport(eventType, this.f33550v);
        this.f33550v.resetArgs();
        if (i != 100) {
            QbSdk.f33206m.onDownloadFinish(i);
        }
    }

    /* renamed from: g */
    private File m7982g() {
        return TbsDownloader.m8174a(this.f33535g) ? new File(FileUtil.m7652a(this.f33535g, 4), TbsDownloader.getBackupFileName(true)) : new File(FileUtil.m7652a(this.f33535g, 4), TbsDownloader.getOverSea(this.f33535g) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
    }

    /* renamed from: h */
    private void m7981h() {
        try {
            File g = m7982g();
            if (g != null && g.exists()) {
                FileUtil.m7630b(g);
                File[] listFiles = g.getParentFile().listFiles();
                Pattern compile = Pattern.compile(C4875a.m7596a(TbsDownloader.m8174a(this.f33535g)) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        FileUtil.m7630b(file);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    private boolean m7980i() {
        return new File(this.f33539k, "x5.tbs.temp").exists();
    }

    /* renamed from: j */
    private long m7979j() {
        File file = new File(this.f33539k, "x5.tbs.temp");
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:17:0x004e
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: k */
    private boolean m7978k() {
        /*
            r9 = this;
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            java.lang.String r1 = "www.qq.com"
            r2 = 0
            r3 = 0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6b
            r4.<init>()     // Catch: java.lang.Throwable -> L6b
            java.lang.String r5 = "ping "
            r4.append(r5)     // Catch: java.lang.Throwable -> L6b
            r4.append(r1)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L6b
            java.lang.Process r0 = r0.exec(r1)     // Catch: java.lang.Throwable -> L6b
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L6b
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L61
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L61
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L58
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L58
            r3 = 0
        L2c:
            java.lang.String r5 = r4.readLine()     // Catch: java.lang.Throwable -> L50
            r6 = 1
            if (r5 == 0) goto L4a
            java.lang.String r7 = "TTL"
            boolean r7 = r5.contains(r7)     // Catch: java.lang.Throwable -> L50
            if (r7 != 0) goto L49
            java.lang.String r7 = "ttl"
            boolean r5 = r5.contains(r7)     // Catch: java.lang.Throwable -> L50
            if (r5 == 0) goto L44
            goto L49
        L44:
            int r3 = r3 + r6
            r5 = 5
            if (r3 < r5) goto L2c
            goto L4a
        L49:
            r2 = 1
        L4a:
            r9.m8003a(r0)
            goto L74
        L4e:
            r2 = move-exception
            goto L7d
        L50:
            r3 = move-exception
            r8 = r3
            r3 = r0
            r0 = r8
            goto L6e
        L55:
            r2 = move-exception
            r4 = r3
            goto L7d
        L58:
            r4 = move-exception
            r8 = r3
            r3 = r0
            r0 = r4
            r4 = r8
            goto L6e
        L5e:
            r2 = move-exception
            r4 = r3
            goto L7e
        L61:
            r1 = move-exception
            r4 = r3
            r3 = r0
            r0 = r1
            r1 = r4
            goto L6e
        L67:
            r2 = move-exception
            r0 = r3
            r4 = r0
            goto L7e
        L6b:
            r0 = move-exception
            r1 = r3
            r4 = r1
        L6e:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L7b
            r9.m8003a(r3)
        L74:
            r9.m8003a(r1)
            r9.m8003a(r4)
            return r2
        L7b:
            r2 = move-exception
            r0 = r3
        L7d:
            r3 = r1
        L7e:
            r9.m8003a(r0)
            r9.m8003a(r3)
            r9.m8003a(r4)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4824j.m7978k():boolean");
    }

    /* renamed from: l */
    private long m7977l() {
        int i = this.f33544p;
        return (i == 1 || i == 2) ? this.f33544p * 20000 : (i == 3 || i == 4) ? 100000L : 200000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public boolean m7976m() {
        String str;
        Throwable th;
        HttpURLConnection httpURLConnection;
        boolean z = false;
        boolean z2 = Apn.getApnType(this.f33535g) == 3;
        TbsLog.m7612i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi=" + z2);
        HttpURLConnection httpURLConnection2 = null;
        if (z2) {
            str = Apn.getWifiSSID(this.f33535g);
            TbsLog.m7612i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] localBSSID=" + str);
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL("http://pms.mb.qq.com/rsp204").openConnection();
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setConnectTimeout(XCallback.PRIORITY_HIGHEST);
                    httpURLConnection.setReadTimeout(XCallback.PRIORITY_HIGHEST);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.getInputStream();
                    int responseCode = httpURLConnection.getResponseCode();
                    TbsLog.m7612i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode=" + responseCode);
                    if (responseCode == 204) {
                        z = true;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection2 = httpURLConnection;
                    try {
                        th.printStackTrace();
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        if (!z) {
                            this.f33529A.add(str);
                            m7975n();
                            this.f33554z.sendMessageDelayed(this.f33554z.obtainMessage(150, str), 120000L);
                        }
                        if (z) {
                            this.f33529A.remove(str);
                        }
                        return z;
                    } catch (Throwable th4) {
                        HttpURLConnection httpURLConnection3 = httpURLConnection2;
                        if (httpURLConnection3 != null) {
                            try {
                                httpURLConnection3.disconnect();
                            } catch (Exception unused) {
                            }
                        }
                        throw th4;
                    }
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            } catch (Exception unused2) {
            }
        } else {
            str = null;
        }
        if (!z && !TextUtils.isEmpty(str) && !this.f33529A.contains(str)) {
            this.f33529A.add(str);
            m7975n();
            this.f33554z.sendMessageDelayed(this.f33554z.obtainMessage(150, str), 120000L);
        }
        if (z && this.f33529A.contains(str)) {
            this.f33529A.remove(str);
        }
        return z;
    }

    /* renamed from: n */
    private void m7975n() {
        if (this.f33554z == null) {
            this.f33554z = new Handler(HandlerThreadC4827l.m7955a().getLooper()) { // from class: com.tencent.smtt.sdk.j.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message.what == 150) {
                        C4824j.this.m7976m();
                    }
                }
            };
        }
    }

    /* renamed from: a */
    public Bundle m8011a(int i, File file, boolean z) {
        File file2;
        if (z) {
            file2 = new File(file, TbsDownloader.getBackupFileName(true));
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.f33535g) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
        }
        int a = C4875a.m7600a(this.f33535g, file2);
        File file3 = new File(this.f33539k, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i2 = TbsDownloadConfig.getInstance(this.f33535g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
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
    public Bundle m8009a(int i, boolean z) {
        int i2;
        File file;
        C4828m mVar;
        int i3;
        Context context;
        if (z) {
            file = C4828m.m7949a().m7886p(this.f33535g);
            i2 = C4828m.m7949a().m7897h(this.f33535g);
        } else {
            file = C4828m.m7949a().m7885q(this.f33535g);
            i2 = C4828m.m7949a().m7895i(this.f33535g);
        }
        File file2 = new File(this.f33539k, "x5.tbs");
        String absolutePath = file2.exists() ? file2.getAbsolutePath() : null;
        if (absolutePath == null) {
            return null;
        }
        int i4 = TbsDownloadConfig.getInstance(this.f33535g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        if (z) {
            mVar = C4828m.m7949a();
            context = this.f33535g;
            i3 = 6;
        } else {
            mVar = C4828m.m7949a();
            context = this.f33535g;
            i3 = 5;
        }
        File f = mVar.m7902f(context, i3);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", i2);
        bundle.putInt("new_core_ver", i4);
        bundle.putString("old_apk_location", file.getAbsolutePath());
        bundle.putString("new_apk_location", f.getAbsolutePath());
        bundle.putString("diff_file_location", absolutePath);
        String a = FileUtil.m7652a(this.f33535g, 7);
        File file3 = new File(a);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        bundle.putString("backup_apk", new File(a, i4 + ".tbs").getAbsolutePath());
        return bundle;
    }

    /* renamed from: a */
    public void m8012a(int i) {
        if (C4828m.m7949a().m7882t(this.f33535g)) {
            C4828m.m7949a().m7928b();
            try {
                File file = new File(this.f33539k, "x5.tbs");
                int a = C4875a.m7600a(this.f33535g, file);
                if (-1 == a || (i > 0 && i == a)) {
                    FileUtil.m7630b(file);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public boolean m8013a() {
        TbsLog.m7612i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #1");
        try {
            File file = new File(FileUtil.m7652a(this.f33535g, 4), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                TbsLog.m7612i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #2");
            } else {
                File b = TbsDownloader.m8162b(TbsDownloadConfig.getInstance(this.f33535g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1));
                if (b != null && b.exists()) {
                    FileUtil.m7629b(b, file);
                }
            }
            if (!C4875a.m7599a(this.f33535g, file, 0L, TbsDownloadConfig.getInstance(this.f33535g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1))) {
                return false;
            }
            TbsLog.m7612i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #3");
            return C4828m.m7949a().m7907e(this.f33535g);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m7997a(boolean z) {
        String[] strArr;
        int i;
        if ((z && !m7976m() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.f33535g))) || (strArr = this.f33533b) == null || (i = this.f33534c) < 0 || i >= strArr.length) {
            return false;
        }
        this.f33534c = i + 1;
        this.f33538j = strArr[i];
        this.f33544p = 0;
        this.f33545q = 0;
        this.f33540l = -1L;
        this.f33543o = false;
        this.f33546r = false;
        this.f33547s = false;
        this.f33553y = false;
        return true;
    }

    /* renamed from: a */
    public boolean m7996a(boolean z, boolean z2) {
        String str;
        boolean z3;
        File g;
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        if (Build.VERSION.SDK_INT == 23) {
            return false;
        }
        int i = TbsDownloadConfig.getInstance(this.f33535g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        int i2 = C4828m.m7949a().m7895i(this.f33535g);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.f33535g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            str = "by default key";
        } else {
            str = "by new key";
        }
        this.f33532a = str;
        if (!(i == 0 || i == i2)) {
            if (z2) {
                File a = TbsDownloader.m8175a(i);
                if (a != null && a.exists()) {
                    File file = new File(FileUtil.m7652a(this.f33535g, 4), TbsDownloader.getOverSea(this.f33535g) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                    try {
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (TbsDownloadConfig.getInstance(this.f33535g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1) {
                        FileUtil.m7629b(a, file);
                        z3 = true;
                        g = m7982g();
                        if (g != null || !g.exists() || !m8002a(g)) {
                            m7981h();
                            if (a != null && a.exists() && !C4875a.m7599a(this.f33535g, a, 0L, i) && a != null && a.exists()) {
                                FileUtil.m7630b(a);
                            }
                        } else if (m7994b(i)) {
                            TbsDownloadConfig.getInstance(this.f33535g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                            TbsDownloadConfig.getInstance(this.f33535g).setDownloadInterruptCode(-214);
                            m7988c(false);
                            if (z3) {
                                m8010a(100, "use local backup apk in startDownload" + this.f33532a, true);
                                if (TbsDownloader.m8174a(this.f33535g)) {
                                    tbsLogReport = TbsLogReport.getInstance(this.f33535g);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                                } else {
                                    tbsLogReport = TbsLogReport.getInstance(this.f33535g);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
                                }
                                tbsLogReport.eventReport(eventType, this.f33550v);
                                this.f33550v.resetArgs();
                            }
                            return true;
                        }
                    }
                }
                z3 = false;
                g = m7982g();
                if (g != null) {
                }
                m7981h();
                if (a != null) {
                    FileUtil.m7630b(a);
                }
            }
            if (m7987c(false, z2)) {
                TbsDownloadConfig.getInstance(this.f33535g).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                TbsDownloadConfig.getInstance(this.f33535g).setDownloadInterruptCode(-214);
                m7988c(false);
                return true;
            } else if (!m7985d(true) && !m7985d(true)) {
                TbsLog.m7614e(TbsDownloader.LOGTAG, "[TbsApkDownloader] delete file failed!");
                TbsDownloadConfig.getInstance(this.f33535g).setDownloadInterruptCode(-301);
            }
        }
        return false;
    }

    /* renamed from: b */
    public int m7992b(boolean z) {
        File a = m8006a(this.f33535g);
        if (z) {
            if (a == null) {
                return 0;
            }
            return C4875a.m7600a(this.f33535g, new File(a, TbsDownloader.getBackupFileName(true)));
        } else if (a == null) {
            return 0;
        } else {
            Context context = this.f33535g;
            return C4875a.m7600a(context, new File(a, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)));
        }
    }

    /* renamed from: b */
    public void m7995b() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        this.f33546r = true;
        if (TbsShareManager.isThirdPartyApp(this.f33535g)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.f33535g).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            if (TbsDownloader.m8174a(this.f33535g)) {
                tbsLogReport = TbsLogReport.getInstance(this.f33535g);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f33535g);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, tbsLogInfo);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:74:0x0245
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: b */
    public void m7991b(boolean r38, boolean r39) {
        /*
            Method dump skipped, instructions count: 3165
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4824j.m7991b(boolean, boolean):void");
    }

    /* renamed from: c */
    public void m7990c() {
        m7995b();
        m7985d(false);
        m7985d(true);
    }

    /* renamed from: d */
    public boolean m7986d() {
        TbsLog.m7612i(TbsDownloader.LOGTAG, "[TbsApkDownloader.isDownloadForeground] mIsDownloadForeground=" + this.f33531C);
        return this.f33531C;
    }
}
