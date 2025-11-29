package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C13264a;
import com.tencent.smtt.utils.C13301p;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.l */
/* loaded from: classes3.dex */
public class C13213l {

    /* renamed from: e */
    private static int f46215e = 5;

    /* renamed from: f */
    private static int f46216f = 1;

    /* renamed from: g */
    private static final String[] f46217g = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};

    /* renamed from: A */
    private Handler f46218A;

    /* renamed from: D */
    private boolean f46221D;

    /* renamed from: a */
    String f46222a;

    /* renamed from: h */
    private Context f46226h;

    /* renamed from: i */
    private String f46227i;

    /* renamed from: j */
    private String f46228j;

    /* renamed from: k */
    private String f46229k;

    /* renamed from: l */
    private File f46230l;

    /* renamed from: m */
    private long f46231m;

    /* renamed from: p */
    private boolean f46234p;

    /* renamed from: q */
    private int f46235q;

    /* renamed from: r */
    private int f46236r;

    /* renamed from: s */
    private boolean f46237s;

    /* renamed from: t */
    private boolean f46238t;

    /* renamed from: u */
    private HttpURLConnection f46239u;

    /* renamed from: v */
    private String f46240v;

    /* renamed from: w */
    private TbsLogReport.TbsLogInfo f46241w;

    /* renamed from: x */
    private String f46242x;

    /* renamed from: y */
    private int f46243y;

    /* renamed from: z */
    private boolean f46244z;

    /* renamed from: d */
    private boolean f46225d = false;

    /* renamed from: n */
    private int f46232n = BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH;

    /* renamed from: o */
    private int f46233o = 20000;

    /* renamed from: C */
    private int f46220C = f46215e;

    /* renamed from: b */
    String[] f46223b = null;

    /* renamed from: c */
    int f46224c = 0;

    /* renamed from: B */
    private Set<String> f46219B = new HashSet();

    public C13213l(Context context) throws NullPointerException {
        this.f46226h = context.getApplicationContext();
        this.f46241w = TbsLogReport.getInstance(this.f46226h).tbsLogInfo();
        this.f46240v = "tbs_downloading_" + this.f46226h.getPackageName();
        C13217o.m26933a();
        this.f46230l = C13217o.m26867s(this.f46226h);
        if (this.f46230l != null) {
            m26968g();
            this.f46242x = null;
            this.f46243y = -1;
            return;
        }
        throw new NullPointerException("TbsCorePrivateDir is null!");
    }

    /* renamed from: a */
    private long m26994a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f46241w.setDownConsumeTime(currentTimeMillis - j);
        this.f46241w.setDownloadSize(j2);
        return currentTimeMillis;
    }

    @TargetApi(8)
    /* renamed from: a */
    static File m26993a(Context context) {
        try {
            File file = Build.VERSION.SDK_INT >= 8 ? new File(FileUtil.m26635a(context, 4)) : null;
            if (file != null && !file.exists() && !file.isDirectory()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m26597e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static File m26992a(Context context, int i) {
        File file = new File(FileUtil.m26635a(context, i));
        if (file.exists() && file.isDirectory()) {
            if (new File(file, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)).exists()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: a */
    private String m26986a(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        return stackTraceString.length() > 1024 ? stackTraceString.substring(0, 1024) : stackTraceString;
    }

    /* renamed from: a */
    private String m26985a(URL url) {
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
    private void m26997a(int i, String str, boolean z) {
        if (z || this.f46235q > this.f46220C) {
            this.f46241w.setErrorCode(i);
            this.f46241w.setFailDetail(str);
        }
    }

    /* renamed from: a */
    private void m26995a(long j) {
        this.f46235q++;
        if (j <= 0) {
            try {
                j = m26961n();
            } catch (Exception unused) {
                return;
            }
        }
        Thread.sleep(j);
    }

    /* renamed from: a */
    private void m26990a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m26988a(File file, Context context) {
        boolean contains;
        synchronized (C13264a.class) {
            if (file != null) {
                if (file.exists()) {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        try {
                            File a = m26993a(context);
                            if (a != null) {
                                File file2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1 ? new File(a, TbsDownloader.getBackupFileName(true)) : new File(a, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                                file2.delete();
                                FileUtil.m26612b(file, file2);
                                boolean contains2 = file2.getName().contains("tbs.org");
                                if (file2.getName().contains("x5.tbs.decouple") || contains2) {
                                    File[] listFiles = a.listFiles();
                                    Pattern compile = Pattern.compile(C13264a.m26578a(contains) + "(.*)");
                                    for (File file3 : listFiles) {
                                        if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                            file3.delete();
                                        }
                                    }
                                    File file4 = new File(a, C13264a.m26578a(contains) + "." + TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                    if (file4.exists()) {
                                        TbsLog.m26597e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]delete bacup config file error ");
                                        return;
                                    }
                                    file4.createNewFile();
                                }
                                if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1 && TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0) == C13264a.m26582a(context, file)) {
                                    int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                                    if (i == 5 || i == 3) {
                                        TbsLog.m26595i("TbsApkDownloader", "response code=" + i + "return backup decouple apk");
                                    }
                                    File file5 = new File(a, TbsDownloader.getBackupFileName(true));
                                    if (C13264a.m26582a(context, file) != C13264a.m26582a(context, file5)) {
                                        file5.delete();
                                        FileUtil.m26612b(file, file5);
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
    private void m26987a(String str) throws Exception {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = this.f46239u;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.m26597e(TbsDownloader.LOGTAG, "[initHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
        }
        this.f46239u = (HttpURLConnection) url.openConnection();
        this.f46239u.setRequestProperty("User-Agent", TbsDownloader.m27201b(this.f46226h));
        this.f46239u.setRequestProperty("Accept-Encoding", "identity");
        this.f46239u.setRequestMethod("GET");
        this.f46239u.setInstanceFollowRedirects(false);
        this.f46239u.setConnectTimeout(this.f46233o);
        this.f46239u.setReadTimeout(this.f46232n);
    }

    /* renamed from: a */
    private boolean m26989a(File file) {
        int i = TbsDownloadConfig.getInstance(this.f46226h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.f46226h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        }
        return C13264a.m26581a(this.f46226h, file, 0L, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(8)
    /* renamed from: b */
    public static File m26980b(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 8) {
                return null;
            }
            File a = m26992a(context, 4);
            if (a == null) {
                a = m26992a(context, 3);
            }
            if (a == null) {
                a = m26992a(context, 2);
            }
            return a == null ? m26992a(context, 1) : a;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m26597e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private boolean m26981b(int i) {
        try {
            File file = new File(this.f46230l, "x5.tbs");
            File a = m26993a(this.f46226h);
            if (a == null) {
                return false;
            }
            File file2 = new File(a, TbsDownloader.getOverSea(this.f46226h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
            file.delete();
            FileUtil.m26612b(file2, file);
            if (C13264a.m26581a(this.f46226h, file, 0L, i)) {
                return true;
            }
            TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] verifyTbsApk error!!");
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m26597e(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] Exception is " + e.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public static void m26976c(Context context) {
        try {
            C13217o.m26933a();
            File s = C13217o.m26867s(context);
            new File(s, "x5.tbs").delete();
            new File(s, "x5.tbs.temp").delete();
            File a = m26993a(context);
            if (a != null) {
                new File(a, TbsDownloader.getBackupFileName(false)).delete();
                new File(a, "x5.oversea.tbs.org").delete();
                File[] listFiles = a.listFiles();
                Pattern compile = Pattern.compile(C13264a.m26578a(true) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        file.delete();
                    }
                }
                Pattern compile2 = Pattern.compile(C13264a.m26578a(false) + "(.*)");
                for (File file2 : listFiles) {
                    if (compile2.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0087, code lost:
        if (r10 != r8) goto L21;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m26974c(boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C13213l.m26974c(boolean, boolean):boolean");
    }

    /* renamed from: d */
    private void m26972d(boolean z) {
        Bundle a;
        C13301p.m26451a(this.f46226h);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(this.f46226h);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -123);
        tbsDownloadConfig.commit();
        QbSdk.f45843m.onDownloadFinish(z ? 100 : 120);
        int i = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean a2 = TbsDownloader.m27214a(this.f46226h);
        if (i == 5) {
            a = m26996a(i, a2);
            if (a == null) {
                return;
            }
        } else if (i == 3 || i > 10000) {
            File a3 = m26993a(this.f46226h);
            if (a3 != null) {
                a = m26998a(i, a3, a2);
            } else {
                m26977c();
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                tbsDownloadConfig.commit();
                return;
            }
        } else {
            C13217o.m26933a().m26921a(this.f46226h, new File(this.f46230l, "x5.tbs").getAbsolutePath(), tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            m26988a(new File(this.f46230l, "x5.tbs"), this.f46226h);
            return;
        }
        C13217o.m26933a().m26908b(this.f46226h, a);
    }

    /* renamed from: e */
    private boolean m26970e(boolean z) {
        TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsApkDownloader.deleteFile] isApk=" + z);
        File file = z ? new File(this.f46230l, "x5.tbs") : new File(this.f46230l, "x5.tbs.temp");
        if (file.exists()) {
            FileUtil.m26613b(file);
        }
        return true;
    }

    /* renamed from: g */
    private void m26968g() {
        this.f46235q = 0;
        this.f46236r = 0;
        this.f46231m = -1L;
        this.f46229k = null;
        this.f46234p = false;
        this.f46237s = false;
        this.f46238t = false;
        this.f46244z = false;
    }

    /* renamed from: h */
    private void m26967h() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest]");
        HttpURLConnection httpURLConnection = this.f46239u;
        if (httpURLConnection != null) {
            if (!this.f46237s) {
                this.f46241w.setResolveIp(m26985a(httpURLConnection.getURL()));
            }
            try {
                this.f46239u.disconnect();
            } catch (Throwable th) {
                TbsLog.m26597e(TbsDownloader.LOGTAG, "[closeHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
            this.f46239u = null;
        }
        int i = this.f46241w.f45977a;
        if (!this.f46237s && this.f46244z) {
            this.f46241w.setEventTime(System.currentTimeMillis());
            String apnInfo = Apn.getApnInfo(this.f46226h);
            if (apnInfo == null) {
                apnInfo = "";
            }
            int apnType = Apn.getApnType(this.f46226h);
            this.f46241w.setApn(apnInfo);
            this.f46241w.setNetworkType(apnType);
            if (apnType != this.f46243y || !apnInfo.equals(this.f46242x)) {
                this.f46241w.setNetworkChange(0);
            }
            if ((this.f46241w.f45977a == 0 || this.f46241w.f45977a == 107) && this.f46241w.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.f46226h) || !m26962m())) {
                m26997a(101, (String) null, true);
            }
            if (TbsDownloader.m27214a(this.f46226h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f46226h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f46226h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, this.f46241w);
            this.f46241w.resetArgs();
            if (i != 100) {
                QbSdk.f45843m.onDownloadFinish(i);
            }
        } else if (!this.f46225d) {
            TbsDownloader.f45949a = false;
        }
    }

    /* renamed from: i */
    private File m26966i() {
        return TbsDownloader.m27214a(this.f46226h) ? new File(FileUtil.m26635a(this.f46226h, 4), TbsDownloader.getBackupFileName(true)) : new File(FileUtil.m26635a(this.f46226h, 4), TbsDownloader.getOverSea(this.f46226h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
    }

    /* renamed from: j */
    private void m26965j() {
        try {
            File i = m26966i();
            if (i != null && i.exists()) {
                FileUtil.m26613b(i);
                File[] listFiles = i.getParentFile().listFiles();
                Pattern compile = Pattern.compile(C13264a.m26578a(TbsDownloader.m27214a(this.f46226h)) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        FileUtil.m26613b(file);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: k */
    private boolean m26964k() {
        return new File(this.f46230l, "x5.tbs.temp").exists();
    }

    /* renamed from: l */
    private long m26963l() {
        File file = new File(this.f46230l, "x5.tbs.temp");
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:17:0x004f
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: m */
    private boolean m26962m() {
        /*
            r9 = this;
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            java.lang.String r1 = "www.qq.com"
            r2 = 0
            r3 = 0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r4.<init>()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r5 = "ping "
            r4.append(r5)     // Catch: java.lang.Throwable -> L6c
            r4.append(r1)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L6c
            java.lang.Process r0 = r0.exec(r1)     // Catch: java.lang.Throwable -> L6c
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L6c
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L62
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L62
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L59
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L59
            r3 = 0
        L2d:
            java.lang.String r5 = r4.readLine()     // Catch: java.lang.Throwable -> L51
            r6 = 1
            if (r5 == 0) goto L4b
            java.lang.String r7 = "TTL"
            boolean r7 = r5.contains(r7)     // Catch: java.lang.Throwable -> L51
            if (r7 != 0) goto L4a
            java.lang.String r7 = "ttl"
            boolean r5 = r5.contains(r7)     // Catch: java.lang.Throwable -> L51
            if (r5 == 0) goto L45
            goto L4a
        L45:
            int r3 = r3 + r6
            r5 = 5
            if (r3 < r5) goto L2d
            goto L4b
        L4a:
            r2 = 1
        L4b:
            r9.m26990a(r0)
            goto L75
        L4f:
            r2 = move-exception
            goto L7e
        L51:
            r3 = move-exception
            r8 = r3
            r3 = r0
            r0 = r8
            goto L6f
        L56:
            r2 = move-exception
            r4 = r3
            goto L7e
        L59:
            r4 = move-exception
            r8 = r3
            r3 = r0
            r0 = r4
            r4 = r8
            goto L6f
        L5f:
            r2 = move-exception
            r4 = r3
            goto L7f
        L62:
            r1 = move-exception
            r4 = r3
            r3 = r0
            r0 = r1
            r1 = r4
            goto L6f
        L68:
            r2 = move-exception
            r0 = r3
            r4 = r0
            goto L7f
        L6c:
            r0 = move-exception
            r1 = r3
            r4 = r1
        L6f:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L7c
            r9.m26990a(r3)
        L75:
            r9.m26990a(r1)
            r9.m26990a(r4)
            return r2
        L7c:
            r2 = move-exception
            r0 = r3
        L7e:
            r3 = r1
        L7f:
            r9.m26990a(r0)
            r9.m26990a(r3)
            r9.m26990a(r4)
            goto L8a
        L89:
            throw r2
        L8a:
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C13213l.m26962m():boolean");
    }

    /* renamed from: n */
    private long m26961n() {
        int i = this.f46235q;
        return (i == 1 || i == 2) ? this.f46235q * 20000 : (i == 3 || i == 4) ? 100000L : 200000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public boolean m26960o() {
        String str;
        Throwable th;
        HttpURLConnection httpURLConnection;
        boolean z = false;
        boolean z2 = Apn.getApnType(this.f46226h) == 3;
        TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi=" + z2);
        HttpURLConnection httpURLConnection2 = null;
        if (z2) {
            str = Apn.getWifiSSID(this.f46226h);
            TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] localBSSID=" + str);
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL("https://pms.mb.qq.com/rsp204").openConnection();
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.getInputStream();
                    int responseCode = httpURLConnection.getResponseCode();
                    TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode=" + responseCode);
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
                            this.f46219B.add(str);
                            m26959p();
                            this.f46218A.sendMessageDelayed(this.f46218A.obtainMessage(150, str), 120000L);
                        }
                        if (z) {
                            this.f46219B.remove(str);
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
        if (!z && !TextUtils.isEmpty(str) && !this.f46219B.contains(str)) {
            this.f46219B.add(str);
            m26959p();
            this.f46218A.sendMessageDelayed(this.f46218A.obtainMessage(150, str), 120000L);
        }
        if (z && this.f46219B.contains(str)) {
            this.f46219B.remove(str);
        }
        return z;
    }

    /* renamed from: p */
    private void m26959p() {
        if (this.f46218A == null) {
            this.f46218A = new Handler(HandlerThreadC13216n.m26939a().getLooper()) { // from class: com.tencent.smtt.sdk.l.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message.what == 150) {
                        C13213l.this.m26960o();
                    }
                }
            };
        }
    }

    /* renamed from: a */
    public Bundle m26998a(int i, File file, boolean z) {
        File file2;
        if (z) {
            file2 = new File(file, TbsDownloader.getBackupFileName(true));
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.f46226h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
        }
        int a = C13264a.m26582a(this.f46226h, file2);
        File file3 = new File(this.f46230l, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i2 = TbsDownloadConfig.getInstance(this.f46226h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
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
    public Bundle m26996a(int i, boolean z) {
        int i2;
        File file;
        C13217o oVar;
        int i3;
        Context context;
        if (z) {
            file = C13217o.m26933a().m26870p(this.f46226h);
            i2 = C13217o.m26933a().m26881h(this.f46226h);
        } else {
            file = C13217o.m26933a().m26869q(this.f46226h);
            i2 = C13217o.m26933a().m26879i(this.f46226h);
        }
        File file2 = new File(this.f46230l, "x5.tbs");
        String absolutePath = file2.exists() ? file2.getAbsolutePath() : null;
        if (absolutePath == null) {
            return null;
        }
        int i4 = TbsDownloadConfig.getInstance(this.f46226h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        if (z) {
            oVar = C13217o.m26933a();
            context = this.f46226h;
            i3 = 6;
        } else {
            oVar = C13217o.m26933a();
            context = this.f46226h;
            i3 = 5;
        }
        File f = oVar.m26886f(context, i3);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", i2);
        bundle.putInt("new_core_ver", i4);
        bundle.putString("old_apk_location", file.getAbsolutePath());
        bundle.putString("new_apk_location", f.getAbsolutePath());
        bundle.putString("diff_file_location", absolutePath);
        String a = FileUtil.m26635a(this.f46226h, 7);
        File file3 = new File(a);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        bundle.putString("backup_apk", new File(a, i4 + ".tbs").getAbsolutePath());
        return bundle;
    }

    /* renamed from: a */
    public void m26999a(int i) {
        if (C13217o.m26933a().m26866t(this.f46226h)) {
            C13217o.m26933a().m26912b();
            try {
                File file = new File(this.f46230l, "x5.tbs");
                int a = C13264a.m26582a(this.f46226h, file);
                if (-1 == a || (i > 0 && i == a)) {
                    FileUtil.m26613b(file);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public void m26984a(boolean z) {
        m26978b(z, false);
    }

    /* renamed from: a */
    public boolean m27000a() {
        TbsLog.m26595i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #1");
        try {
            File file = new File(FileUtil.m26635a(this.f46226h, 4), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                TbsLog.m26595i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #2");
            } else {
                File b = TbsDownloader.m27202b(TbsDownloadConfig.getInstance(this.f46226h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1));
                if (b != null && b.exists()) {
                    FileUtil.m26612b(b, file);
                }
            }
            if (!C13264a.m26581a(this.f46226h, file, 0L, TbsDownloadConfig.getInstance(this.f46226h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1))) {
                return false;
            }
            TbsLog.m26595i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #3");
            return C13217o.m26933a().m26891e(this.f46226h);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m26983a(boolean z, boolean z2) {
        String str;
        boolean z3;
        File i;
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        if (Build.VERSION.SDK_INT == 23) {
            return false;
        }
        int i2 = TbsDownloadConfig.getInstance(this.f46226h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        int i3 = C13217o.m26933a().m26879i(this.f46226h);
        if (i2 == 0) {
            i2 = TbsDownloadConfig.getInstance(this.f46226h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            str = "by default key";
        } else {
            str = "by new key";
        }
        this.f46222a = str;
        if (!(i2 == 0 || i2 == i3)) {
            if (z2) {
                File a = TbsDownloader.m27215a(i2);
                if (a != null && a.exists()) {
                    File file = new File(FileUtil.m26635a(this.f46226h, 4), TbsDownloader.getOverSea(this.f46226h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                    try {
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (TbsDownloadConfig.getInstance(this.f46226h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1) {
                        FileUtil.m26612b(a, file);
                        z3 = true;
                        i = m26966i();
                        if (i != null || !i.exists() || !m26989a(i)) {
                            m26965j();
                            if (a != null && a.exists() && !C13264a.m26581a(this.f46226h, a, 0L, i2) && a != null && a.exists()) {
                                FileUtil.m26613b(a);
                            }
                        } else if (m26981b(i2)) {
                            TbsDownloadConfig.getInstance(this.f46226h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                            TbsDownloadConfig.getInstance(this.f46226h).setDownloadInterruptCode(-214);
                            m26972d(false);
                            if (z3) {
                                m26997a(100, "use local backup apk in startDownload" + this.f46222a, true);
                                if (TbsDownloader.m27214a(this.f46226h)) {
                                    tbsLogReport = TbsLogReport.getInstance(this.f46226h);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                                } else {
                                    tbsLogReport = TbsLogReport.getInstance(this.f46226h);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
                                }
                                tbsLogReport.eventReport(eventType, this.f46241w);
                                this.f46241w.resetArgs();
                            }
                            return true;
                        }
                    }
                }
                z3 = false;
                i = m26966i();
                if (i != null) {
                }
                m26965j();
                if (a != null) {
                    FileUtil.m26613b(a);
                }
            }
            if (m26974c(false, z2)) {
                TbsDownloadConfig.getInstance(this.f46226h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                TbsDownloadConfig.getInstance(this.f46226h).setDownloadInterruptCode(-214);
                m26972d(false);
                return true;
            } else if (!m26970e(true) && !m26970e(true)) {
                TbsLog.m26597e(TbsDownloader.LOGTAG, "[TbsApkDownloader] delete file failed!");
                TbsDownloadConfig.getInstance(this.f46226h).setDownloadInterruptCode(-301);
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m26982b() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        this.f46237s = true;
        if (TbsShareManager.isThirdPartyApp(this.f46226h)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.f46226h).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            if (TbsDownloader.m27214a(this.f46226h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f46226h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f46226h);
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
    public void m26978b(boolean r38, boolean r39) {
        /*
            Method dump skipped, instructions count: 3174
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C13213l.m26978b(boolean, boolean):void");
    }

    /* renamed from: b */
    public boolean m26979b(boolean z) {
        String[] strArr;
        int i;
        if ((z && !m26960o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.f46226h))) || (strArr = this.f46223b) == null || (i = this.f46224c) < 0 || i >= strArr.length) {
            return false;
        }
        this.f46224c = i + 1;
        this.f46229k = strArr[i];
        this.f46235q = 0;
        this.f46236r = 0;
        this.f46231m = -1L;
        this.f46234p = false;
        this.f46237s = false;
        this.f46238t = false;
        this.f46244z = false;
        return true;
    }

    /* renamed from: c */
    public int m26975c(boolean z) {
        File a = m26993a(this.f46226h);
        if (z) {
            if (a == null) {
                return 0;
            }
            return C13264a.m26582a(this.f46226h, new File(a, TbsDownloader.getBackupFileName(true)));
        } else if (a == null) {
            return 0;
        } else {
            Context context = this.f46226h;
            return C13264a.m26582a(context, new File(a, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)));
        }
    }

    /* renamed from: c */
    public void m26977c() {
        m26982b();
        m26970e(false);
        m26970e(true);
    }

    /* renamed from: d */
    public boolean m26973d() {
        TbsLog.m26595i(TbsDownloader.LOGTAG, "[TbsApkDownloader.isDownloadForeground] mIsDownloadForeground=" + this.f46221D);
        return this.f46221D;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m26971e() {
        TbsLog.m26595i(TbsDownloader.LOGTAG, "pauseDownload,isPause=" + this.f46225d + "isDownloading=" + TbsDownloader.isDownloading());
        if (!this.f46225d && TbsDownloader.isDownloading()) {
            m26982b();
            this.f46225d = true;
            this.f46244z = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m26969f() {
        TbsLog.m26595i(TbsDownloader.LOGTAG, "resumeDownload,isPause=" + this.f46225d + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.f46225d && TbsDownloader.isDownloading()) {
            this.f46225d = false;
            m26984a(false);
        }
    }
}
