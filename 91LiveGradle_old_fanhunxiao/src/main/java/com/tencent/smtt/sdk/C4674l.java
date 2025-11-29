package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.p002v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C4725a;
import com.tencent.smtt.utils.C4726b;
import com.tencent.smtt.utils.C4762p;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import javax.net.ssl.SSLHandshakeException;

/* access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.l */
public class C4674l {

    /* renamed from: e */
    private static int f2508e = 5;

    /* renamed from: f */
    private static int f2509f = 1;

    /* renamed from: g */
    private static final String[] f2510g = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};

    /* renamed from: A */
    private Handler f2511A;

    /* renamed from: B */
    private Set<String> f2512B;

    /* renamed from: C */
    private int f2513C = f2508e;

    /* renamed from: D */
    private boolean f2514D;

    /* renamed from: a */
    String f2515a;

    /* renamed from: b */
    String[] f2516b = null;

    /* renamed from: c */
    int f2517c = 0;

    /* renamed from: d */
    private boolean f2518d = false;

    /* renamed from: h */
    private Context f2519h;

    /* renamed from: i */
    private String f2520i;

    /* renamed from: j */
    private String f2521j;

    /* renamed from: k */
    private String f2522k;

    /* renamed from: l */
    private File f2523l;

    /* renamed from: m */
    private long f2524m;

    /* renamed from: n */
    private int f2525n = 30000;

    /* renamed from: o */
    private int f2526o = 20000;

    /* renamed from: p */
    private boolean f2527p;

    /* renamed from: q */
    private int f2528q;

    /* renamed from: r */
    private int f2529r;

    /* renamed from: s */
    private boolean f2530s;

    /* renamed from: t */
    private boolean f2531t;

    /* renamed from: u */
    private HttpURLConnection f2532u;

    /* renamed from: v */
    private String f2533v;

    /* renamed from: w */
    private TbsLogReport.TbsLogInfo f2534w;

    /* renamed from: x */
    private String f2535x;

    /* renamed from: y */
    private int f2536y;

    /* renamed from: z */
    private boolean f2537z;

    public C4674l(Context context) throws NullPointerException {
        this.f2519h = context.getApplicationContext();
        this.f2534w = TbsLogReport.getInstance(this.f2519h).tbsLogInfo();
        this.f2512B = new HashSet();
        this.f2533v = "tbs_downloading_" + this.f2519h.getPackageName();
        C4678o.m2633a();
        this.f2523l = C4678o.m2656s(this.f2519h);
        if (this.f2523l != null) {
            m2584g();
            this.f2535x = null;
            this.f2536y = -1;
            return;
        }
        throw new NullPointerException("TbsCorePrivateDir is null!");
    }

    /* renamed from: a */
    private long m2566a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f2534w.setDownConsumeTime(currentTimeMillis - j);
        this.f2534w.setDownloadSize(j2);
        return currentTimeMillis;
    }

    @TargetApi(8)
    /* renamed from: a */
    static File m2567a(Context context) {
        try {
            File file = Build.VERSION.SDK_INT >= 8 ? new File(FileUtil.m2935a(context, 4)) : null;
            if (file != null && !file.exists() && !file.isDirectory()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m2973e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static File m2568a(Context context, int i) {
        File file = new File(FileUtil.m2935a(context, i));
        if (file.exists() && file.isDirectory()) {
            if (new File(file, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)).exists()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: a */
    private String m2569a(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        return stackTraceString.length() > 1024 ? stackTraceString.substring(0, 1024) : stackTraceString;
    }

    /* renamed from: a */
    private String m2570a(URL url) {
        try {
            return InetAddress.getByName(url.getHost()).getHostAddress();
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Error e2) {
            e2.printStackTrace();
        }
        return "";
    }

    /* renamed from: a */
    private void m2571a(int i, String str, boolean z) {
        if (z || this.f2528q > this.f2513C) {
            this.f2534w.setErrorCode(i);
            this.f2534w.setFailDetail(str);
        }
    }

    /* renamed from: a */
    private void m2572a(long j) {
        this.f2528q++;
        if (j <= 0) {
            try {
                j = m2591n();
            } catch (Exception unused) {
                return;
            }
        }
        Thread.sleep(j);
    }

    /* renamed from: a */
    private void m2573a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m2574a(File file, Context context) {
        synchronized (C4725a.class) {
            if (file != null) {
                if (file.exists()) {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        try {
                            File a = m2567a(context);
                            if (a != null) {
                                File file2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1 ? new File(a, TbsDownloader.getBackupFileName(true)) : new File(a, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                                file2.delete();
                                FileUtil.m2956b(file, file2);
                                boolean contains = file2.getName().contains("tbs.org");
                                boolean contains2 = file2.getName().contains("x5.tbs.decouple");
                                if (contains2 || contains) {
                                    File[] listFiles = a.listFiles();
                                    Pattern compile = Pattern.compile(C4725a.m2992a(contains2) + "(.*)");
                                    for (File file3 : listFiles) {
                                        if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                            file3.delete();
                                        }
                                    }
                                    File file4 = new File(a, C4725a.m2992a(contains2) + "." + TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                    if (file4.exists()) {
                                        TbsLog.m2973e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]delete bacup config file error ");
                                        return;
                                    }
                                    file4.createNewFile();
                                }
                                if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1 && TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0) == C4725a.m2988a(context, file)) {
                                    int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                                    if (i == 5 || i == 3) {
                                        TbsLog.m2975i("TbsApkDownloader", "response code=" + i + "return backup decouple apk");
                                    }
                                    File file5 = new File(a, TbsDownloader.getBackupFileName(true));
                                    if (C4725a.m2988a(context, file) != C4725a.m2988a(context, file5)) {
                                        file5.delete();
                                        FileUtil.m2956b(file, file5);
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
    private void m2575a(String str) throws Exception {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = this.f2532u;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.m2973e(TbsDownloader.LOGTAG, "[initHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
        }
        this.f2532u = (HttpURLConnection) url.openConnection();
        this.f2532u.setRequestProperty("User-Agent", TbsDownloader.m2360b(this.f2519h));
        this.f2532u.setRequestProperty("Accept-Encoding", "identity");
        this.f2532u.setRequestMethod("GET");
        this.f2532u.setInstanceFollowRedirects(false);
        this.f2532u.setConnectTimeout(this.f2526o);
        this.f2532u.setReadTimeout(this.f2525n);
    }

    /* renamed from: a */
    private boolean m2577a(File file) {
        int i = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        }
        return C4725a.m2993a(this.f2519h, file, 0, i);
    }

    @TargetApi(8)
    /* renamed from: b */
    static File m2578b(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 8) {
                return null;
            }
            File a = m2568a(context, 4);
            if (a == null) {
                a = m2568a(context, 3);
            }
            if (a == null) {
                a = m2568a(context, 2);
            }
            return a == null ? m2568a(context, 1) : a;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m2973e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private boolean m2579b(int i) {
        try {
            File file = new File(this.f2523l, "x5.tbs");
            File a = m2567a(this.f2519h);
            if (a == null) {
                return false;
            }
            File file2 = new File(a, TbsDownloader.getOverSea(this.f2519h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
            file.delete();
            FileUtil.m2956b(file2, file);
            if (C4725a.m2993a(this.f2519h, file, 0, i)) {
                return true;
            }
            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] verifyTbsApk error!!");
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m2973e(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] Exception is " + e.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public static void m2580c(Context context) {
        try {
            C4678o.m2633a();
            File s = C4678o.m2656s(context);
            new File(s, "x5.tbs").delete();
            new File(s, "x5.tbs.temp").delete();
            File a = m2567a(context);
            if (a != null) {
                new File(a, TbsDownloader.getBackupFileName(false)).delete();
                new File(a, "x5.oversea.tbs.org").delete();
                File[] listFiles = a.listFiles();
                Pattern compile = Pattern.compile(C4725a.m2992a(true) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        file.delete();
                    }
                }
                Pattern compile2 = Pattern.compile(C4725a.m2992a(false) + "(.*)");
                for (File file2 : listFiles) {
                    if (compile2.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x008d, code lost:
        if (r10 != r8) goto L_0x008f;
     */
    /* renamed from: c */
    private boolean m2581c(boolean z, boolean z2) {
        boolean z3;
        int i;
        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z);
        File file = new File(this.f2523l, !z ? "x5.tbs" : "x5.tbs.temp");
        if (!file.exists()) {
            return false;
        }
        Exception exc = null;
        String string = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, null);
        String a = C4725a.m2991a(file);
        if (string == null || !string.equals(a)) {
            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " md5 failed");
            if (z) {
                this.f2534w.setCheckErrorDetail("fileMd5 not match");
            }
            return false;
        }
        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] md5(" + a + ") successful!");
        long j = 0;
        if (z) {
            long j2 = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0);
            if (file.exists()) {
                if (j2 > 0) {
                    j = file.length();
                }
            }
            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " filelength failed");
            TbsLogReport.TbsLogInfo tbsLogInfo = this.f2534w;
            tbsLogInfo.setCheckErrorDetail("fileLength:" + j + ",contentLength:" + j2);
            return false;
        }
        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] length(" + j + ") successful!");
        int i2 = -1;
        if (!z2 || z || (i = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)) == (i2 = C4725a.m2988a(this.f2519h, file))) {
            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] tbsApkVersionCode(" + i2 + ") successful!");
            if (z2 && !z) {
                String a2 = C4726b.m2999a(this.f2519h, false, file);
                if (!"3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a".equals(a2)) {
                    TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " signature failed");
                    if (z) {
                        TbsLogReport.TbsLogInfo tbsLogInfo2 = this.f2534w;
                        StringBuilder sb = new StringBuilder();
                        sb.append("signature:");
                        sb.append(a2 == null ? "null" : Integer.valueOf(a2.length()));
                        tbsLogInfo2.setCheckErrorDetail(sb.toString());
                    }
                    return false;
                }
            }
            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] signature successful!");
            if (z) {
                try {
                    z3 = file.renameTo(new File(this.f2523l, "x5.tbs"));
                } catch (Exception e) {
                    exc = e;
                    z3 = false;
                }
                if (!z3) {
                    m2571a(109, m2569a(exc), true);
                    return false;
                }
            } else {
                z3 = false;
            }
            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] rename(" + z3 + ") successful!");
            return true;
        }
        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " versionCode failed");
        if (z) {
            TbsLogReport.TbsLogInfo tbsLogInfo3 = this.f2534w;
            tbsLogInfo3.setCheckErrorDetail("fileVersion:" + i2 + ",configVersion:" + i);
        }
        return false;
    }

    /* renamed from: d */
    private void m2582d(boolean z) {
        Bundle a;
        C4762p.m3130a(this.f2519h);
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(this.f2519h);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -123);
        instance.commit();
        QbSdk.f2136m.onDownloadFinish(z ? 100 : 120);
        int i = instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean a2 = TbsDownloader.m2352a(this.f2519h);
        if (i == 5) {
            a = mo52321a(i, a2);
            if (a == null) {
                return;
            }
        } else if (i == 3 || i > 10000) {
            File a3 = m2567a(this.f2519h);
            if (a3 != null) {
                a = mo52320a(i, a3, a2);
            } else {
                mo52330c();
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                instance.commit();
                return;
            }
        } else {
            C4678o.m2633a().mo52359a(this.f2519h, new File(this.f2523l, "x5.tbs").getAbsolutePath(), instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            m2574a(new File(this.f2523l, "x5.tbs"), this.f2519h);
            return;
        }
        C4678o.m2633a().mo52367b(this.f2519h, a);
    }

    /* renamed from: e */
    private boolean m2583e(boolean z) {
        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.deleteFile] isApk=" + z);
        File file = z ? new File(this.f2523l, "x5.tbs") : new File(this.f2523l, "x5.tbs.temp");
        if (file.exists()) {
            FileUtil.m2954b(file);
        }
        return true;
    }

    /* renamed from: g */
    private void m2584g() {
        this.f2528q = 0;
        this.f2529r = 0;
        this.f2524m = -1;
        this.f2522k = null;
        this.f2527p = false;
        this.f2530s = false;
        this.f2531t = false;
        this.f2537z = false;
    }

    /* renamed from: h */
    private void m2585h() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest]");
        HttpURLConnection httpURLConnection = this.f2532u;
        if (httpURLConnection != null) {
            if (!this.f2530s) {
                this.f2534w.setResolveIp(m2570a(httpURLConnection.getURL()));
            }
            try {
                this.f2532u.disconnect();
            } catch (Throwable th) {
                TbsLog.m2973e(TbsDownloader.LOGTAG, "[closeHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
            this.f2532u = null;
        }
        TbsLogReport.TbsLogInfo tbsLogInfo = this.f2534w;
        int i = tbsLogInfo.f2270a;
        if (!this.f2530s && this.f2537z) {
            tbsLogInfo.setEventTime(System.currentTimeMillis());
            String apnInfo = Apn.getApnInfo(this.f2519h);
            if (apnInfo == null) {
                apnInfo = "";
            }
            int apnType = Apn.getApnType(this.f2519h);
            this.f2534w.setApn(apnInfo);
            this.f2534w.setNetworkType(apnType);
            if (apnType != this.f2536y || !apnInfo.equals(this.f2535x)) {
                this.f2534w.setNetworkChange(0);
            }
            int i2 = this.f2534w.f2270a;
            if ((i2 == 0 || i2 == 107) && this.f2534w.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.f2519h) || !m2590m())) {
                m2571a(101, (String) null, true);
            }
            if (TbsDownloader.m2352a(this.f2519h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f2519h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f2519h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, this.f2534w);
            this.f2534w.resetArgs();
            if (i != 100) {
                QbSdk.f2136m.onDownloadFinish(i);
            }
        } else if (!this.f2518d) {
            TbsDownloader.f2242a = false;
        }
    }

    /* renamed from: i */
    private File m2586i() {
        return TbsDownloader.m2352a(this.f2519h) ? new File(FileUtil.m2935a(this.f2519h, 4), TbsDownloader.getBackupFileName(true)) : new File(FileUtil.m2935a(this.f2519h, 4), TbsDownloader.getOverSea(this.f2519h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
    }

    /* renamed from: j */
    private void m2587j() {
        try {
            File i = m2586i();
            if (i != null && i.exists()) {
                FileUtil.m2954b(i);
                File[] listFiles = i.getParentFile().listFiles();
                Pattern compile = Pattern.compile(C4725a.m2992a(TbsDownloader.m2352a(this.f2519h)) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        FileUtil.m2954b(file);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: k */
    private boolean m2588k() {
        return new File(this.f2523l, "x5.tbs.temp").exists();
    }

    /* renamed from: l */
    private long m2589l() {
        File file = new File(this.f2523l, "x5.tbs.temp");
        if (file.exists()) {
            return file.length();
        }
        return 0;
    }

    /* renamed from: m */
    private boolean m2590m() {
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        Throwable th;
        boolean z = false;
        Closeable closeable = null;
        try {
            InputStream inputStream = Runtime.getRuntime().exec("ping " + "www.qq.com").getInputStream();
            try {
                inputStreamReader = new InputStreamReader(inputStream);
            } catch (Throwable th2) {
                bufferedReader = null;
                closeable = inputStream;
                th = th2;
                inputStreamReader = null;
                try {
                    th.printStackTrace();
                    m2573a(closeable);
                    m2573a(inputStreamReader);
                    m2573a(bufferedReader);
                    return z;
                } catch (Throwable th3) {
                    m2573a(closeable);
                    m2573a(inputStreamReader);
                    m2573a(bufferedReader);
                    throw th3;
                }
            }
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                int i = 0;
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            if (!readLine.contains("TTL") && !readLine.contains("ttl")) {
                                i++;
                                if (i >= 5) {
                                    break;
                                }
                            } else {
                                z = true;
                            }
                        } else {
                            break;
                        }
                    } catch (Throwable th4) {
                        closeable = inputStream;
                        th = th4;
                        th.printStackTrace();
                        m2573a(closeable);
                        m2573a(inputStreamReader);
                        m2573a(bufferedReader);
                        return z;
                    }
                }
                z = true;
                m2573a(inputStream);
            } catch (Throwable th5) {
                closeable = inputStream;
                th = th5;
                bufferedReader = null;
                th.printStackTrace();
                m2573a(closeable);
                m2573a(inputStreamReader);
                m2573a(bufferedReader);
                return z;
            }
        } catch (Throwable th6) {
            th = th6;
            inputStreamReader = null;
            bufferedReader = null;
            th.printStackTrace();
            m2573a(closeable);
            m2573a(inputStreamReader);
            m2573a(bufferedReader);
            return z;
        }
        m2573a(inputStreamReader);
        m2573a(bufferedReader);
        return z;
    }

    /* renamed from: n */
    private long m2591n() {
        int i = this.f2528q;
        return (i == 1 || i == 2) ? ((long) this.f2528q) * 20000 : (i == 3 || i == 4) ? 100000 : 200000;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0081, code lost:
        if (r5 != null) goto L_0x0083;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r5.disconnect();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0090, code lost:
        if (r5 != null) goto L_0x0083;
     */
    /* renamed from: o */
    private boolean m2592o() {
        String str;
        HttpURLConnection httpURLConnection;
        Throwable th;
        boolean z = false;
        boolean z2 = Apn.getApnType(this.f2519h) == 3;
        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi=" + z2);
        if (z2) {
            str = Apn.getWifiSSID(this.f2519h);
            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] localBSSID=" + str);
            try {
                httpURLConnection = (HttpURLConnection) new URL("https://pms.mb.qq.com/rsp204").openConnection();
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setConnectTimeout(ConstantUtils.MAX_ITEM_NUM);
                    httpURLConnection.setReadTimeout(ConstantUtils.MAX_ITEM_NUM);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.getInputStream();
                    int responseCode = httpURLConnection.getResponseCode();
                    TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode=" + responseCode);
                    if (responseCode == 204) {
                        z = true;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                    } catch (Throwable th3) {
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception unused) {
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
                th.printStackTrace();
            }
        } else {
            str = null;
        }
        if (!z && !TextUtils.isEmpty(str) && !this.f2512B.contains(str)) {
            this.f2512B.add(str);
            m2593p();
            this.f2511A.sendMessageDelayed(this.f2511A.obtainMessage(150, str), 120000);
        }
        if (z && this.f2512B.contains(str)) {
            this.f2512B.remove(str);
        }
        return z;
    }

    /* renamed from: p */
    private void m2593p() {
        if (this.f2511A == null) {
            this.f2511A = new Handler(HandlerThreadC4677n.m2627a().getLooper()) {
                /* class com.tencent.smtt.sdk.C4674l.HandlerC46751 */

                public void handleMessage(Message message) {
                    if (message.what == 150) {
                        C4674l.this.m2592o();
                    }
                }
            };
        }
    }

    /* renamed from: a */
    public Bundle mo52320a(int i, File file, boolean z) {
        File file2;
        if (z) {
            file2 = new File(file, TbsDownloader.getBackupFileName(true));
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.f2519h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
        }
        int a = C4725a.m2988a(this.f2519h, file2);
        File file3 = new File(this.f2523l, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i2 = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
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
    public Bundle mo52321a(int i, boolean z) {
        int i2;
        File file;
        C4678o oVar;
        int i3;
        Context context;
        C4678o a = C4678o.m2633a();
        Context context2 = this.f2519h;
        if (z) {
            file = a.mo52392p(context2);
            i2 = C4678o.m2633a().mo52384h(this.f2519h);
        } else {
            file = a.mo52393q(context2);
            i2 = C4678o.m2633a().mo52385i(this.f2519h);
        }
        File file2 = new File(this.f2523l, "x5.tbs");
        String absolutePath = file2.exists() ? file2.getAbsolutePath() : null;
        if (absolutePath == null) {
            return null;
        }
        int i4 = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        if (z) {
            oVar = C4678o.m2633a();
            context = this.f2519h;
            i3 = 6;
        } else {
            oVar = C4678o.m2633a();
            context = this.f2519h;
            i3 = 5;
        }
        File f = oVar.mo52380f(context, i3);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", i2);
        bundle.putInt("new_core_ver", i4);
        bundle.putString("old_apk_location", file.getAbsolutePath());
        bundle.putString("new_apk_location", f.getAbsolutePath());
        bundle.putString("diff_file_location", absolutePath);
        String a2 = FileUtil.m2935a(this.f2519h, 7);
        File file3 = new File(a2);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        bundle.putString("backup_apk", new File(a2, i4 + ".tbs").getAbsolutePath());
        return bundle;
    }

    /* renamed from: a */
    public void mo52322a(int i) {
        if (C4678o.m2633a().mo52395t(this.f2519h)) {
            C4678o.m2633a().mo52365b();
            try {
                File file = new File(this.f2523l, "x5.tbs");
                int a = C4725a.m2988a(this.f2519h, file);
                if (-1 == a || (i > 0 && i == a)) {
                    FileUtil.m2954b(file);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public void mo52323a(boolean z) {
        mo52327b(z, false);
    }

    /* renamed from: a */
    public boolean mo52324a() {
        TbsLog.m2975i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #1");
        try {
            File file = new File(FileUtil.m2935a(this.f2519h, 4), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                TbsLog.m2975i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #2");
            } else {
                File b = TbsDownloader.m2359b(TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1));
                if (b != null && b.exists()) {
                    FileUtil.m2956b(b, file);
                }
            }
            if (!C4725a.m2993a(this.f2519h, file, 0, TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1))) {
                return false;
            }
            TbsLog.m2975i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #3");
            return C4678o.m2633a().mo52379e(this.f2519h);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean mo52325a(boolean z, boolean z2) {
        String str;
        boolean z3;
        File i;
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        if (Build.VERSION.SDK_INT == 23) {
            return false;
        }
        int i2 = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        int i3 = C4678o.m2633a().mo52385i(this.f2519h);
        if (i2 == 0) {
            i2 = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            str = "by default key";
        } else {
            str = "by new key";
        }
        this.f2515a = str;
        if (!(i2 == 0 || i2 == i3)) {
            if (z2) {
                File a = TbsDownloader.m2346a(i2);
                if (a != null && a.exists()) {
                    File file = new File(FileUtil.m2935a(this.f2519h, 4), TbsDownloader.getOverSea(this.f2519h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                    try {
                        if (TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1) {
                            FileUtil.m2956b(a, file);
                            z3 = true;
                            i = m2586i();
                            if (i != null || !i.exists() || !m2577a(i)) {
                                m2587j();
                                if (a != null && a.exists() && !C4725a.m2993a(this.f2519h, a, 0, i2) && a != null && a.exists()) {
                                    FileUtil.m2954b(a);
                                }
                            } else if (m2579b(i2)) {
                                TbsDownloadConfig.getInstance(this.f2519h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                                TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-214);
                                m2582d(false);
                                if (z3) {
                                    m2571a(100, "use local backup apk in startDownload" + this.f2515a, true);
                                    if (TbsDownloader.m2352a(this.f2519h)) {
                                        tbsLogReport = TbsLogReport.getInstance(this.f2519h);
                                        eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                                    } else {
                                        tbsLogReport = TbsLogReport.getInstance(this.f2519h);
                                        eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
                                    }
                                    tbsLogReport.eventReport(eventType, this.f2534w);
                                    this.f2534w.resetArgs();
                                }
                                return true;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                z3 = false;
                i = m2586i();
                if (i != null) {
                }
                m2587j();
                FileUtil.m2954b(a);
            }
            if (m2581c(false, z2)) {
                TbsDownloadConfig.getInstance(this.f2519h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-214);
                m2582d(false);
                return true;
            } else if (!m2583e(true) && !m2583e(true)) {
                TbsLog.m2973e(TbsDownloader.LOGTAG, "[TbsApkDownloader] delete file failed!");
                TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-301);
            }
        }
        return false;
    }

    /* renamed from: b */
    public void mo52326b() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        this.f2530s = true;
        if (TbsShareManager.isThirdPartyApp(this.f2519h)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.f2519h).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            if (TbsDownloader.m2352a(this.f2519h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f2519h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f2519h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, tbsLogInfo);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0418, code lost:
        if (r38 == false) goto L_0x041a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x041a, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f2519h).mSyncMap.put(r6, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f2519h).commit();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0482, code lost:
        if (r38 == false) goto L_0x041a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x04e0, code lost:
        if (r38 == false) goto L_0x041a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x04ff, code lost:
        if (r38 == false) goto L_0x041a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x0507, code lost:
        if (r38 == false) goto L_0x0509;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:0x054c, code lost:
        if (r38 == false) goto L_0x041a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x0550, code lost:
        if (r38 == false) goto L_0x0509;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x057d, code lost:
        if (r38 == false) goto L_0x041a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:0x0581, code lost:
        if (r38 == false) goto L_0x0509;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:214:0x0599, code lost:
        if (r38 == false) goto L_0x0509;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:216:0x05a8, code lost:
        if (r38 != false) goto L_0x0685;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x0632, code lost:
        if (r38 == false) goto L_0x0509;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x0681, code lost:
        if (r38 == false) goto L_0x041a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:277:?, code lost:
        com.tencent.smtt.utils.TbsLog.m2976i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...Canceled!", true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f2519h).setDownloadInterruptCode(-309);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:0x071f, code lost:
        r10 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x0720, code lost:
        r32 = r4;
        r35 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:280:0x0724, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:282:0x0729, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x072a, code lost:
        r10 = r3;
        r32 = r4;
        r4 = r9;
        r35 = r12;
        r9 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:291:0x0741, code lost:
        if (r37.f2516b == null) goto L_0x0767;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:293:0x0748, code lost:
        if (m2581c(true, r4) != false) goto L_0x0767;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x074a, code lost:
        if (r38 != false) goto L_0x075a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:296:0x0750, code lost:
        if (mo52328b(false) == false) goto L_0x075a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x0752, code lost:
        r32 = r4;
        r35 = r12;
        r10 = r31;
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:298:0x075a, code lost:
        r37.f2531t = true;
        r32 = r4;
        r35 = r12;
        r3 = false;
        r10 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x0767, code lost:
        r37.f2531t = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x076c, code lost:
        if (r37.f2516b == null) goto L_0x0770;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x076e, code lost:
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x0770, code lost:
        r10 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:?, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f2519h).setDownloadInterruptCode(-311);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x077e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x077f, code lost:
        r3 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x0785, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x0786, code lost:
        r3 = r0;
        r32 = r4;
        r4 = r9;
        r35 = r12;
        r9 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:324:?, code lost:
        com.tencent.smtt.utils.TbsLog.m2976i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", true);
        m2571a(112, "downloadFlow=" + r3 + " downloadMaxflow=" + r12, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f2519h).setDownloadInterruptCode(-307);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:325:0x07ea, code lost:
        r18 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:326:0x07ed, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:328:0x07f2, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:329:0x07f3, code lost:
        r18 = r3;
        r4 = r9;
        r35 = r12;
        r9 = r14;
        r10 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:335:0x0848, code lost:
        r35 = r12;
        r10 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:367:0x08d7, code lost:
        mo52326b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:368:0x08dc, code lost:
        if (com.tencent.smtt.sdk.QbSdk.f2136m == null) goto L_0x08e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:369:0x08de, code lost:
        com.tencent.smtt.sdk.QbSdk.f2136m.onDownloadFinish(111);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:370:0x08e5, code lost:
        com.tencent.smtt.utils.TbsLog.m2976i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "Download is paused due to NOT_WIFI error!", false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:372:?, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f2519h).setDownloadInterruptCode(-304);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:373:0x08f7, code lost:
        r10 = r31;
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:377:0x0905, code lost:
        if (r38 == false) goto L_0x0ad0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:379:0x090d, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:380:0x0910, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:392:0x093a, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:445:0x0a6b, code lost:
        if (r38 == false) goto L_0x0a6d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:446:0x0a6d, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f2519h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f2519h).commit();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:453:0x0aae, code lost:
        if (r38 == false) goto L_0x0ad0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:455:0x0ace, code lost:
        if (r38 != false) goto L_0x0ae8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:456:0x0ad0, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f2519h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f2519h).commit();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:457:0x0ae8, code lost:
        r6 = r8;
        r3 = r28;
        r4 = r32;
        r12 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:484:0x0b86, code lost:
        if (r38 == false) goto L_0x0a6d;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x0734  */
    /* JADX WARNING: Removed duplicated region for block: B:375:0x08fc A[SYNTHETIC, Splitter:B:375:0x08fc] */
    /* JADX WARNING: Removed duplicated region for block: B:378:0x0909  */
    /* JADX WARNING: Removed duplicated region for block: B:392:0x093a A[ExcHandler: all (th java.lang.Throwable), Splitter:B:272:0x0709] */
    /* JADX WARNING: Removed duplicated region for block: B:437:0x0a18 A[Catch:{ all -> 0x0af3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:475:0x0b26 A[ADDED_TO_REGION, Catch:{ all -> 0x0c5f }] */
    /* JADX WARNING: Removed duplicated region for block: B:507:0x0be8  */
    /* JADX WARNING: Removed duplicated region for block: B:508:0x0bfd  */
    /* JADX WARNING: Removed duplicated region for block: B:514:0x0c29  */
    /* JADX WARNING: Removed duplicated region for block: B:533:0x0234 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:540:0x0b7b A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:549:0x070d A[EDGE_INSN: B:549:0x070d->B:275:0x070d ?: BREAK  , SYNTHETIC] */
    /* renamed from: b */
    public void mo52327b(boolean z, boolean z2) {
        boolean z3;
        int i;
        boolean z4;
        boolean z5;
        long j;
        String str;
        String str2;
        Throwable th;
        long j2;
        String str3;
        boolean z6;
        Throwable th2;
        long j3;
        boolean z7;
        Throwable th3;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        InputStream inputStream2;
        Throwable th4;
        FileOutputStream fileOutputStream2;
        InputStream inputStream3;
        IOException iOException;
        boolean z8;
        int i2;
        String a;
        IOException e;
        Throwable th5;
        boolean z9;
        IOException e2;
        Throwable th6;
        boolean z10;
        long j4;
        boolean z11;
        long j5;
        long l;
        Map<String, Object> map;
        Long valueOf;
        String str4 = TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME;
        if (!C4678o.m2633a().mo52374c(this.f2519h) || z) {
            int i3 = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            boolean z12 = true;
            boolean z13 = i3 == 1 || i3 == 2 || i3 == 4;
            if (z2 || !mo52325a(z, z13)) {
                this.f2514D = z;
                String str5 = null;
                this.f2520i = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null);
                String string = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, null);
                TbsLog.m2976i(TbsDownloader.LOGTAG, "backupUrlStrings:" + string, true);
                this.f2516b = null;
                this.f2517c = 0;
                if (!z && string != null && !"".equals(string.trim())) {
                    this.f2516b = string.trim().split(";");
                }
                TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mDownloadUrl=" + this.f2520i + " backupUrlStrings=" + string + " mLocation=" + this.f2522k + " mCanceled=" + this.f2530s + " mHttpRequest=" + this.f2532u);
                if (this.f2520i == null && this.f2522k == null) {
                    QbSdk.f2136m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-302);
                } else if (this.f2532u != null && !this.f2530s) {
                    QbSdk.f2136m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-303);
                } else if (z || !this.f2512B.contains(Apn.getWifiSSID(this.f2519h))) {
                    m2584g();
                    TbsLog.m2976i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...", true);
                    long downloadMaxflow = TbsDownloadConfig.getInstance(this.f2519h).getDownloadMaxflow();
                    SharedPreferences sharedPreferences = TbsDownloadConfig.getInstance(this.f2519h).mPreferences;
                    long j6 = 0;
                    String str6 = TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW;
                    long j7 = sharedPreferences.getLong(str6, 0);
                    this.f2513C = z ? f2509f : f2508e;
                    long j8 = j7;
                    boolean z14 = false;
                    while (true) {
                        if (this.f2528q > this.f2513C) {
                            break;
                        } else if (this.f2529r > 8) {
                            m2571a(123, str5, z12);
                            TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-306);
                            break;
                        } else {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!z) {
                                try {
                                    if (currentTimeMillis - TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getLong(str4, j6) > 86400000) {
                                        try {
                                            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] OVER DOWNLOAD_PERIOD");
                                            TbsDownloadConfig.getInstance(this.f2519h).mSyncMap.put(str4, Long.valueOf(currentTimeMillis));
                                            TbsDownloadConfig.getInstance(this.f2519h).mSyncMap.put(str6, Long.valueOf(j6));
                                            TbsDownloadConfig.getInstance(this.f2519h).commit();
                                            j8 = j6;
                                            if (!FileUtil.m2955b(this.f2519h)) {
                                                TbsLog.m2976i(TbsDownloader.LOGTAG, "DownloadBegin FreeSpace too small", z12);
                                                m2571a(105, str5, z12);
                                                TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-308);
                                                if (!z) {
                                                    map = TbsDownloadConfig.getInstance(this.f2519h).mSyncMap;
                                                    valueOf = Long.valueOf(j8);
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            th2 = th7;
                                        }
                                    } else {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("[TbsApkDownloader.startDownload] downloadFlow=");
                                        j6 = j8;
                                        try {
                                            sb.append(j6);
                                            TbsLog.m2975i(TbsDownloader.LOGTAG, sb.toString());
                                            if (j6 >= downloadMaxflow) {
                                                TbsLog.m2976i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", z12);
                                                m2571a(112, str5, z12);
                                                TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-307);
                                                if (!z) {
                                                    map = TbsDownloadConfig.getInstance(this.f2519h).mSyncMap;
                                                    valueOf = Long.valueOf(j6);
                                                }
                                            }
                                            j8 = j6;
                                            if (!FileUtil.m2955b(this.f2519h)) {
                                            }
                                        } catch (Throwable th8) {
                                            th2 = th8;
                                            str = str4;
                                            z3 = z13;
                                            str2 = str6;
                                            j = downloadMaxflow;
                                            j8 = j6;
                                            th = th2;
                                            try {
                                                if (th instanceof SSLHandshakeException) {
                                                }
                                                str3 = null;
                                                th.printStackTrace();
                                                j2 = 0;
                                                m2572a(0L);
                                                m2571a(107, m2569a(th), false);
                                                if (!this.f2530s) {
                                                }
                                            } finally {
                                                if (!z) {
                                                    TbsDownloadConfig.getInstance(this.f2519h).mSyncMap.put(str2, Long.valueOf(j8));
                                                    TbsDownloadConfig.getInstance(this.f2519h).commit();
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable th9) {
                                    th2 = th9;
                                    str = str4;
                                    z3 = z13;
                                    str2 = str6;
                                    j = downloadMaxflow;
                                    th = th2;
                                    if ((th instanceof SSLHandshakeException) || z || this.f2516b == null || !mo52328b(false)) {
                                        str3 = null;
                                        th.printStackTrace();
                                        j2 = 0;
                                        m2572a(0L);
                                        m2571a(107, m2569a(th), false);
                                        if (!this.f2530s) {
                                            TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-309);
                                        } else {
                                            z6 = z3;
                                        }
                                    } else {
                                        TbsLog.m2973e(TbsDownloader.LOGTAG, "[startdownload]url:" + this.f2522k + " download exception：" + th.toString());
                                        str3 = null;
                                        m2571a(125, (String) null, true);
                                        z6 = z3;
                                        j2 = 0;
                                    }
                                    TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-316);
                                    str5 = str3;
                                    j6 = j2;
                                    str6 = str2;
                                    downloadMaxflow = j;
                                    z12 = true;
                                    z13 = z6;
                                    str4 = str;
                                }
                            }
                            try {
                                this.f2537z = z12;
                                String str7 = this.f2522k != null ? this.f2522k : this.f2520i;
                                TbsLog.m2976i(TbsDownloader.LOGTAG, "try url:" + str7 + ",mRetryTimes:" + this.f2528q, z12);
                                if (!str7.equals(this.f2521j)) {
                                    this.f2534w.setDownloadUrl(str7);
                                }
                                this.f2521j = str7;
                                m2575a(str7);
                                if (!this.f2527p) {
                                    try {
                                        l = m2589l();
                                        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] range=" + l);
                                        z5 = z14;
                                    } catch (Throwable th10) {
                                        th2 = th10;
                                        str = str4;
                                        z3 = z13;
                                        str2 = str6;
                                        j = downloadMaxflow;
                                        th = th2;
                                        if (th instanceof SSLHandshakeException) {
                                        }
                                        str3 = null;
                                        th.printStackTrace();
                                        j2 = 0;
                                        m2572a(0L);
                                        m2571a(107, m2569a(th), false);
                                        if (!this.f2530s) {
                                        }
                                    }
                                    try {
                                        if (this.f2524m <= 0) {
                                            TbsLog.m2976i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...current" + l, z12);
                                            this.f2532u.setRequestProperty("Range", "bytes=" + l + "-");
                                            j3 = l;
                                        } else {
                                            TbsLog.m2976i(TbsDownloader.LOGTAG, "#1 STEP 1/2 begin downloading...current/total=" + l + "/" + this.f2524m, true);
                                            HttpURLConnection httpURLConnection = this.f2532u;
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append("bytes=");
                                            sb2.append(l);
                                            sb2.append("-");
                                            j3 = l;
                                            sb2.append(this.f2524m);
                                            httpURLConnection.setRequestProperty("Range", sb2.toString());
                                        }
                                    } catch (Throwable th11) {
                                        th2 = th11;
                                        str = str4;
                                        z3 = z13;
                                        z14 = z5;
                                        str2 = str6;
                                        j = downloadMaxflow;
                                        th = th2;
                                        if (th instanceof SSLHandshakeException) {
                                        }
                                        str3 = null;
                                        th.printStackTrace();
                                        j2 = 0;
                                        m2572a(0L);
                                        m2571a(107, m2569a(th), false);
                                        if (!this.f2530s) {
                                        }
                                    }
                                } else {
                                    boolean z15 = z14 ? 1 : 0;
                                    Object[] objArr = z14 ? 1 : 0;
                                    Object[] objArr2 = z14 ? 1 : 0;
                                    Object[] objArr3 = z14 ? 1 : 0;
                                    Object[] objArr4 = z14 ? 1 : 0;
                                    Object[] objArr5 = z14 ? 1 : 0;
                                    Object[] objArr6 = z14 ? 1 : 0;
                                    Object[] objArr7 = z14 ? 1 : 0;
                                    Object[] objArr8 = z14 ? 1 : 0;
                                    Object[] objArr9 = z14 ? 1 : 0;
                                    Object[] objArr10 = z14 ? 1 : 0;
                                    Object[] objArr11 = z14 ? 1 : 0;
                                    Object[] objArr12 = z14 ? 1 : 0;
                                    Object[] objArr13 = z14 ? 1 : 0;
                                    Object[] objArr14 = z14 ? 1 : 0;
                                    Object[] objArr15 = z14 ? 1 : 0;
                                    Object[] objArr16 = z14 ? 1 : 0;
                                    Object[] objArr17 = z14 ? 1 : 0;
                                    Object[] objArr18 = z14 ? 1 : 0;
                                    Object[] objArr19 = z14 ? 1 : 0;
                                    Object[] objArr20 = z14 ? 1 : 0;
                                    Object[] objArr21 = z14 ? 1 : 0;
                                    Object[] objArr22 = z14 ? 1 : 0;
                                    Object[] objArr23 = z14 ? 1 : 0;
                                    Object[] objArr24 = z14 ? 1 : 0;
                                    Object[] objArr25 = z14 ? 1 : 0;
                                    Object[] objArr26 = z14 ? 1 : 0;
                                    Object[] objArr27 = z14 ? 1 : 0;
                                    Object[] objArr28 = z14 ? 1 : 0;
                                    Object[] objArr29 = z14 ? 1 : 0;
                                    Object[] objArr30 = z14 ? 1 : 0;
                                    z5 = z15;
                                    j3 = 0;
                                }
                            } catch (Throwable th12) {
                                th2 = th12;
                                str = str4;
                                z3 = z13;
                                str2 = str6;
                                j = downloadMaxflow;
                                th = th2;
                                if (th instanceof SSLHandshakeException) {
                                }
                                str3 = null;
                                th.printStackTrace();
                                j2 = 0;
                                m2572a(0L);
                                m2571a(107, m2569a(th), false);
                                if (!this.f2530s) {
                                }
                            }
                            try {
                                this.f2534w.setDownloadCancel(j3 == 0 ? 0 : 1);
                                int apnType = Apn.getApnType(this.f2519h);
                                String apnInfo = Apn.getApnInfo(this.f2519h);
                                if (this.f2535x == null && this.f2536y == -1) {
                                    this.f2535x = apnInfo;
                                    this.f2536y = apnType;
                                } else if (apnType != this.f2536y || !apnInfo.equals(this.f2535x)) {
                                    this.f2534w.setNetworkChange(0);
                                    this.f2535x = apnInfo;
                                    this.f2536y = apnType;
                                }
                                if (this.f2528q >= 1) {
                                    this.f2532u.addRequestProperty("Referer", this.f2520i);
                                }
                                int responseCode = this.f2532u.getResponseCode();
                                TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] responseCode=" + responseCode);
                                this.f2534w.setHttpCode(responseCode);
                                if (!z && !TbsDownloader.getOverSea(this.f2519h) && ((Apn.getApnType(this.f2519h) != 3 || Apn.getApnType(this.f2519h) == 0) && !QbSdk.getDownloadWithoutWifi())) {
                                    mo52326b();
                                    if (QbSdk.f2136m != null) {
                                        QbSdk.f2136m.onDownloadFinish(111);
                                    }
                                    TbsLog.m2976i(TbsDownloader.LOGTAG, "Download is canceled due to NOT_WIFI error!", false);
                                }
                                if (this.f2530s) {
                                    TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-309);
                                } else {
                                    if (responseCode == 200 || responseCode == 206) {
                                        this.f2524m = ((long) this.f2532u.getContentLength()) + j3;
                                        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mContentLength=" + this.f2524m);
                                        this.f2534w.setPkgSize(this.f2524m);
                                        long j9 = TbsDownloadConfig.getInstance(this.f2519h).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0);
                                        if (j9 == 0 || this.f2524m == j9) {
                                            TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] begin readResponse");
                                            try {
                                                inputStream = this.f2532u.getInputStream();
                                                if (inputStream != null) {
                                                    try {
                                                        String contentEncoding = this.f2532u.getContentEncoding();
                                                        if (contentEncoding != null) {
                                                            try {
                                                                if (contentEncoding.contains("gzip")) {
                                                                    inputStream2 = new GZIPInputStream(inputStream);
                                                                    byte[] bArr = new byte[8192];
                                                                    str = str4;
                                                                    try {
                                                                        fileOutputStream = new FileOutputStream(new File(this.f2523l, "x5.tbs.temp"), true);
                                                                        try {
                                                                            long currentTimeMillis2 = System.currentTimeMillis();
                                                                            z10 = z5;
                                                                            str2 = str6;
                                                                            j4 = currentTimeMillis;
                                                                            long j10 = j3;
                                                                            while (true) {
                                                                                try {
                                                                                    if (!this.f2530s) {
                                                                                        break;
                                                                                    }
                                                                                    z9 = z10;
                                                                                    try {
                                                                                        int read = inputStream2.read(bArr, 0, 8192);
                                                                                        if (read <= 0) {
                                                                                            try {
                                                                                                break;
                                                                                            } catch (IOException e3) {
                                                                                                iOException = e3;
                                                                                                z3 = z13;
                                                                                                inputStream3 = inputStream;
                                                                                                j = downloadMaxflow;
                                                                                                fileOutputStream2 = fileOutputStream;
                                                                                                z14 = z9;
                                                                                                try {
                                                                                                    iOException.printStackTrace();
                                                                                                    if (!(iOException instanceof SocketTimeoutException)) {
                                                                                                    }
                                                                                                    this.f2525n = 100000;
                                                                                                    m2572a(0L);
                                                                                                    m2571a(103, m2569a(iOException), false);
                                                                                                    m2573a(fileOutputStream2);
                                                                                                    m2573a(inputStream2);
                                                                                                    m2573a(inputStream3);
                                                                                                } catch (Throwable th13) {
                                                                                                    th4 = th13;
                                                                                                    fileOutputStream = fileOutputStream2;
                                                                                                    inputStream = inputStream3;
                                                                                                    m2573a(fileOutputStream);
                                                                                                    m2573a(inputStream2);
                                                                                                    m2573a(inputStream);
                                                                                                    throw th4;
                                                                                                }
                                                                                            } catch (Throwable th14) {
                                                                                                th4 = th14;
                                                                                                m2573a(fileOutputStream);
                                                                                                m2573a(inputStream2);
                                                                                                m2573a(inputStream);
                                                                                                throw th4;
                                                                                            }
                                                                                        } else {
                                                                                            fileOutputStream.write(bArr, 0, read);
                                                                                            fileOutputStream.flush();
                                                                                            z3 = z13;
                                                                                            if (!z) {
                                                                                                long j11 = j8 + ((long) read);
                                                                                                if (j11 >= downloadMaxflow) {
                                                                                                    break;
                                                                                                }
                                                                                                j8 = j11;
                                                                                                try {
                                                                                                    if (!FileUtil.m2955b(this.f2519h)) {
                                                                                                        TbsLog.m2976i(TbsDownloader.LOGTAG, "DownloadEnd FreeSpace too small ", true);
                                                                                                        m2571a(105, "freespace=" + C4762p.m3129a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.f2519h).getDownloadMinFreeSpace(), true);
                                                                                                        TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-308);
                                                                                                        break;
                                                                                                    }
                                                                                                } catch (IOException e4) {
                                                                                                    iOException = e4;
                                                                                                    inputStream3 = inputStream;
                                                                                                    j = downloadMaxflow;
                                                                                                    fileOutputStream2 = fileOutputStream;
                                                                                                    z14 = z9;
                                                                                                    iOException.printStackTrace();
                                                                                                    if (!(iOException instanceof SocketTimeoutException)) {
                                                                                                    }
                                                                                                    this.f2525n = 100000;
                                                                                                    m2572a(0L);
                                                                                                    m2571a(103, m2569a(iOException), false);
                                                                                                    m2573a(fileOutputStream2);
                                                                                                    m2573a(inputStream2);
                                                                                                    m2573a(inputStream3);
                                                                                                } catch (Throwable th15) {
                                                                                                    th4 = th15;
                                                                                                    m2573a(fileOutputStream);
                                                                                                    m2573a(inputStream2);
                                                                                                    m2573a(inputStream);
                                                                                                    throw th4;
                                                                                                }
                                                                                            }
                                                                                            long j12 = (long) read;
                                                                                            try {
                                                                                                long a2 = m2566a(j4, j12);
                                                                                                long currentTimeMillis3 = System.currentTimeMillis();
                                                                                                long j13 = j3 + j12;
                                                                                                if (currentTimeMillis3 - currentTimeMillis2 > 1000) {
                                                                                                    StringBuilder sb3 = new StringBuilder();
                                                                                                    j5 = a2;
                                                                                                    sb3.append("#2 STEP 1/2 begin downloading...current/total=");
                                                                                                    sb3.append(j13);
                                                                                                    sb3.append("/");
                                                                                                    sb3.append(this.f2524m);
                                                                                                    TbsLog.m2976i(TbsDownloader.LOGTAG, sb3.toString(), true);
                                                                                                    if (QbSdk.f2136m != null) {
                                                                                                        j = downloadMaxflow;
                                                                                                        try {
                                                                                                            QbSdk.f2136m.onDownloadProgress((int) ((((double) j13) / ((double) this.f2524m)) * 100.0d));
                                                                                                        } catch (IOException e5) {
                                                                                                            iOException = e5;
                                                                                                            inputStream3 = inputStream;
                                                                                                        } catch (Throwable th16) {
                                                                                                            th4 = th16;
                                                                                                            m2573a(fileOutputStream);
                                                                                                            m2573a(inputStream2);
                                                                                                            m2573a(inputStream);
                                                                                                            throw th4;
                                                                                                        }
                                                                                                    } else {
                                                                                                        j = downloadMaxflow;
                                                                                                    }
                                                                                                    if (!z && j13 - j10 > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                                                                                                        try {
                                                                                                            if (!TbsDownloader.getOverSea(this.f2519h) && ((Apn.getApnType(this.f2519h) != 3 || Apn.getApnType(this.f2519h) == 0) && !QbSdk.getDownloadWithoutWifi())) {
                                                                                                                break;
                                                                                                            }
                                                                                                            j10 = j13;
                                                                                                        } catch (IOException e6) {
                                                                                                            e2 = e6;
                                                                                                            iOException = e2;
                                                                                                            inputStream3 = inputStream;
                                                                                                            fileOutputStream2 = fileOutputStream;
                                                                                                            z14 = z9;
                                                                                                            iOException.printStackTrace();
                                                                                                            if (!(iOException instanceof SocketTimeoutException)) {
                                                                                                            }
                                                                                                            this.f2525n = 100000;
                                                                                                            m2572a(0L);
                                                                                                            m2571a(103, m2569a(iOException), false);
                                                                                                            m2573a(fileOutputStream2);
                                                                                                            m2573a(inputStream2);
                                                                                                            m2573a(inputStream3);
                                                                                                        } catch (Throwable th17) {
                                                                                                            th6 = th17;
                                                                                                            th4 = th6;
                                                                                                            m2573a(fileOutputStream);
                                                                                                            m2573a(inputStream2);
                                                                                                            m2573a(inputStream);
                                                                                                            throw th4;
                                                                                                        }
                                                                                                    }
                                                                                                    currentTimeMillis2 = currentTimeMillis3;
                                                                                                } else {
                                                                                                    j5 = a2;
                                                                                                    j = downloadMaxflow;
                                                                                                }
                                                                                                j4 = j5;
                                                                                                downloadMaxflow = j;
                                                                                                j3 = j13;
                                                                                                z10 = z9;
                                                                                                z13 = z3;
                                                                                            } catch (IOException e7) {
                                                                                                e2 = e7;
                                                                                                j = downloadMaxflow;
                                                                                                iOException = e2;
                                                                                                inputStream3 = inputStream;
                                                                                                fileOutputStream2 = fileOutputStream;
                                                                                                z14 = z9;
                                                                                                iOException.printStackTrace();
                                                                                                if (!(iOException instanceof SocketTimeoutException)) {
                                                                                                }
                                                                                                this.f2525n = 100000;
                                                                                                m2572a(0L);
                                                                                                m2571a(103, m2569a(iOException), false);
                                                                                                m2573a(fileOutputStream2);
                                                                                                m2573a(inputStream2);
                                                                                                m2573a(inputStream3);
                                                                                            } catch (Throwable th18) {
                                                                                                th6 = th18;
                                                                                                th4 = th6;
                                                                                                m2573a(fileOutputStream);
                                                                                                m2573a(inputStream2);
                                                                                                m2573a(inputStream);
                                                                                                throw th4;
                                                                                            }
                                                                                        }
                                                                                    } catch (IOException e8) {
                                                                                        e2 = e8;
                                                                                        z3 = z13;
                                                                                        j = downloadMaxflow;
                                                                                        iOException = e2;
                                                                                        inputStream3 = inputStream;
                                                                                        fileOutputStream2 = fileOutputStream;
                                                                                        z14 = z9;
                                                                                        iOException.printStackTrace();
                                                                                        if (!(iOException instanceof SocketTimeoutException)) {
                                                                                        }
                                                                                        this.f2525n = 100000;
                                                                                        m2572a(0L);
                                                                                        m2571a(103, m2569a(iOException), false);
                                                                                        m2573a(fileOutputStream2);
                                                                                        m2573a(inputStream2);
                                                                                        m2573a(inputStream3);
                                                                                    } catch (Throwable th19) {
                                                                                        th6 = th19;
                                                                                        th4 = th6;
                                                                                        m2573a(fileOutputStream);
                                                                                        m2573a(inputStream2);
                                                                                        m2573a(inputStream);
                                                                                        throw th4;
                                                                                    }
                                                                                } catch (IOException e9) {
                                                                                    e2 = e9;
                                                                                    z9 = z10;
                                                                                    z3 = z13;
                                                                                    j = downloadMaxflow;
                                                                                    iOException = e2;
                                                                                    inputStream3 = inputStream;
                                                                                    fileOutputStream2 = fileOutputStream;
                                                                                    z14 = z9;
                                                                                    iOException.printStackTrace();
                                                                                    if (!(iOException instanceof SocketTimeoutException)) {
                                                                                    }
                                                                                    this.f2525n = 100000;
                                                                                    m2572a(0L);
                                                                                    m2571a(103, m2569a(iOException), false);
                                                                                    m2573a(fileOutputStream2);
                                                                                    m2573a(inputStream2);
                                                                                    m2573a(inputStream3);
                                                                                } catch (Throwable th20) {
                                                                                }
                                                                            }
                                                                            if (!z11) {
                                                                                try {
                                                                                    m2573a(fileOutputStream);
                                                                                    m2573a(inputStream2);
                                                                                    m2573a(inputStream);
                                                                                } catch (Throwable th21) {
                                                                                    th2 = th21;
                                                                                    th = th2;
                                                                                    if (th instanceof SSLHandshakeException) {
                                                                                    }
                                                                                    str3 = null;
                                                                                    th.printStackTrace();
                                                                                    j2 = 0;
                                                                                    m2572a(0L);
                                                                                    m2571a(107, m2569a(th), false);
                                                                                    if (!this.f2530s) {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                boolean z16 = z14 ? 1 : 0;
                                                                                Object[] objArr31 = z14 ? 1 : 0;
                                                                                Object[] objArr32 = z14 ? 1 : 0;
                                                                                Object[] objArr33 = z14 ? 1 : 0;
                                                                                Object[] objArr34 = z14 ? 1 : 0;
                                                                                Object[] objArr35 = z14 ? 1 : 0;
                                                                                z7 = z16;
                                                                            }
                                                                        } catch (IOException e10) {
                                                                            e2 = e10;
                                                                            z3 = z13;
                                                                            z9 = z5;
                                                                            str2 = str6;
                                                                            j = downloadMaxflow;
                                                                            iOException = e2;
                                                                            inputStream3 = inputStream;
                                                                            fileOutputStream2 = fileOutputStream;
                                                                            z14 = z9;
                                                                            iOException.printStackTrace();
                                                                            if (!(iOException instanceof SocketTimeoutException)) {
                                                                            }
                                                                            this.f2525n = 100000;
                                                                            m2572a(0L);
                                                                            m2571a(103, m2569a(iOException), false);
                                                                            m2573a(fileOutputStream2);
                                                                            m2573a(inputStream2);
                                                                            m2573a(inputStream3);
                                                                        } catch (Throwable th22) {
                                                                            th6 = th22;
                                                                            th4 = th6;
                                                                            m2573a(fileOutputStream);
                                                                            m2573a(inputStream2);
                                                                            m2573a(inputStream);
                                                                            throw th4;
                                                                        }
                                                                    } catch (IOException e11) {
                                                                        e = e11;
                                                                        z3 = z13;
                                                                        str2 = str6;
                                                                        j = downloadMaxflow;
                                                                        iOException = e;
                                                                        inputStream3 = inputStream;
                                                                        z14 = z5;
                                                                        fileOutputStream2 = null;
                                                                        iOException.printStackTrace();
                                                                        if (!(iOException instanceof SocketTimeoutException)) {
                                                                            if (!(iOException instanceof SocketException)) {
                                                                                if (z || FileUtil.m2955b(this.f2519h)) {
                                                                                    m2572a(0L);
                                                                                    if (!m2588k()) {
                                                                                        i2 = 106;
                                                                                        a = m2569a(iOException);
                                                                                        z8 = false;
                                                                                    } else {
                                                                                        z8 = false;
                                                                                        i2 = 104;
                                                                                        a = m2569a(iOException);
                                                                                    }
                                                                                    m2571a(i2, a, z8);
                                                                                    m2573a(fileOutputStream2);
                                                                                    m2573a(inputStream2);
                                                                                    m2573a(inputStream3);
                                                                                } else {
                                                                                    m2571a(105, "freespace=" + C4762p.m3129a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.f2519h).getDownloadMinFreeSpace(), true);
                                                                                    TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-308);
                                                                                    m2573a(fileOutputStream2);
                                                                                    m2573a(inputStream2);
                                                                                    m2573a(inputStream3);
                                                                                }
                                                                            }
                                                                        }
                                                                        this.f2525n = 100000;
                                                                        m2572a(0L);
                                                                        m2571a(103, m2569a(iOException), false);
                                                                        m2573a(fileOutputStream2);
                                                                        m2573a(inputStream2);
                                                                        m2573a(inputStream3);
                                                                    } catch (Throwable th23) {
                                                                        th5 = th23;
                                                                        th4 = th5;
                                                                        fileOutputStream = null;
                                                                        m2573a(fileOutputStream);
                                                                        m2573a(inputStream2);
                                                                        m2573a(inputStream);
                                                                        throw th4;
                                                                    }
                                                                }
                                                            } catch (IOException e12) {
                                                                e = e12;
                                                                str = str4;
                                                                z3 = z13;
                                                                z14 = z5;
                                                                str2 = str6;
                                                                inputStream3 = inputStream;
                                                                j = downloadMaxflow;
                                                                inputStream2 = null;
                                                                fileOutputStream2 = null;
                                                                iOException = e;
                                                                iOException.printStackTrace();
                                                                if (!(iOException instanceof SocketTimeoutException)) {
                                                                }
                                                                this.f2525n = 100000;
                                                                m2572a(0L);
                                                                m2571a(103, m2569a(iOException), false);
                                                                m2573a(fileOutputStream2);
                                                                m2573a(inputStream2);
                                                                m2573a(inputStream3);
                                                            } catch (Throwable th24) {
                                                                th6 = th24;
                                                                inputStream2 = null;
                                                                fileOutputStream = null;
                                                                th4 = th6;
                                                                m2573a(fileOutputStream);
                                                                m2573a(inputStream2);
                                                                m2573a(inputStream);
                                                                throw th4;
                                                            }
                                                        }
                                                        inputStream2 = (contentEncoding == null || !contentEncoding.contains("deflate")) ? inputStream : new InflaterInputStream(inputStream, new Inflater(true));
                                                        try {
                                                            byte[] bArr2 = new byte[8192];
                                                            str = str4;
                                                            fileOutputStream = new FileOutputStream(new File(this.f2523l, "x5.tbs.temp"), true);
                                                            long currentTimeMillis22 = System.currentTimeMillis();
                                                            z10 = z5;
                                                            str2 = str6;
                                                            j4 = currentTimeMillis;
                                                            long j102 = j3;
                                                            while (true) {
                                                                if (!this.f2530s) {
                                                                }
                                                                j4 = j5;
                                                                downloadMaxflow = j;
                                                                j3 = j13;
                                                                z10 = z9;
                                                                z13 = z3;
                                                            }
                                                            if (!z11) {
                                                            }
                                                        } catch (IOException e13) {
                                                            e = e13;
                                                            str = str4;
                                                            z3 = z13;
                                                            str2 = str6;
                                                            j = downloadMaxflow;
                                                            iOException = e;
                                                            inputStream3 = inputStream;
                                                            z14 = z5;
                                                            fileOutputStream2 = null;
                                                            iOException.printStackTrace();
                                                            if (!(iOException instanceof SocketTimeoutException)) {
                                                            }
                                                            this.f2525n = 100000;
                                                            m2572a(0L);
                                                            m2571a(103, m2569a(iOException), false);
                                                            m2573a(fileOutputStream2);
                                                            m2573a(inputStream2);
                                                            m2573a(inputStream3);
                                                        } catch (Throwable th25) {
                                                            th5 = th25;
                                                            th4 = th5;
                                                            fileOutputStream = null;
                                                            m2573a(fileOutputStream);
                                                            m2573a(inputStream2);
                                                            m2573a(inputStream);
                                                            throw th4;
                                                        }
                                                    } catch (IOException e14) {
                                                        str = str4;
                                                        z3 = z13;
                                                        str2 = str6;
                                                        j = downloadMaxflow;
                                                        iOException = e14;
                                                        inputStream3 = inputStream;
                                                        z14 = z5;
                                                        inputStream2 = null;
                                                        fileOutputStream2 = null;
                                                        iOException.printStackTrace();
                                                        if (!(iOException instanceof SocketTimeoutException)) {
                                                        }
                                                        this.f2525n = 100000;
                                                        m2572a(0L);
                                                        m2571a(103, m2569a(iOException), false);
                                                        m2573a(fileOutputStream2);
                                                        m2573a(inputStream2);
                                                        m2573a(inputStream3);
                                                    } catch (Throwable th26) {
                                                        th4 = th26;
                                                        inputStream2 = null;
                                                        fileOutputStream = null;
                                                        m2573a(fileOutputStream);
                                                        m2573a(inputStream2);
                                                        m2573a(inputStream);
                                                        throw th4;
                                                    }
                                                } else {
                                                    str = str4;
                                                    z3 = z13;
                                                    z7 = z5;
                                                    str2 = str6;
                                                    j = downloadMaxflow;
                                                    inputStream2 = null;
                                                    fileOutputStream = null;
                                                }
                                                try {
                                                    m2573a(fileOutputStream);
                                                    m2573a(inputStream2);
                                                    m2573a(inputStream);
                                                    if (!this.f2531t) {
                                                        TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-319);
                                                    }
                                                    if (!z) {
                                                        TbsDownloadConfig.getInstance(this.f2519h).mSyncMap.put(str2, Long.valueOf(j8));
                                                        TbsDownloadConfig.getInstance(this.f2519h).commit();
                                                    }
                                                    z14 = z7;
                                                } catch (Throwable th27) {
                                                    th3 = th27;
                                                    th = th3;
                                                    z14 = z7;
                                                    if (th instanceof SSLHandshakeException) {
                                                    }
                                                    str3 = null;
                                                    th.printStackTrace();
                                                    j2 = 0;
                                                    m2572a(0L);
                                                    m2571a(107, m2569a(th), false);
                                                    if (!this.f2530s) {
                                                    }
                                                }
                                            } catch (IOException e15) {
                                                str = str4;
                                                z3 = z13;
                                                str2 = str6;
                                                j = downloadMaxflow;
                                                iOException = e15;
                                                z14 = z5;
                                                inputStream3 = null;
                                                inputStream2 = null;
                                                fileOutputStream2 = null;
                                                iOException.printStackTrace();
                                                if (!(iOException instanceof SocketTimeoutException)) {
                                                }
                                                this.f2525n = 100000;
                                                m2572a(0L);
                                                m2571a(103, m2569a(iOException), false);
                                                m2573a(fileOutputStream2);
                                                m2573a(inputStream2);
                                                m2573a(inputStream3);
                                            } catch (Throwable th28) {
                                                th4 = th28;
                                                inputStream2 = null;
                                                inputStream = null;
                                                fileOutputStream = null;
                                                m2573a(fileOutputStream);
                                                m2573a(inputStream2);
                                                m2573a(inputStream);
                                                throw th4;
                                            }
                                        } else {
                                            TbsLog.m2976i(TbsDownloader.LOGTAG, "DownloadBegin tbsApkFileSize=" + j9 + "  but contentLength=" + this.f2524m, true);
                                            if (z || (!m2592o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.f2519h)))) {
                                                m2571a(101, "WifiNetworkUnAvailable", true);
                                                TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-304);
                                            } else if (this.f2516b == null || !mo52328b(false)) {
                                                m2571a(113, "tbsApkFileSize=" + j9 + "  but contentLength=" + this.f2524m, true);
                                                TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-310);
                                            }
                                        }
                                    } else if (responseCode < 300 || responseCode > 307) {
                                        m2571a(102, String.valueOf(responseCode), false);
                                        if (responseCode == 416) {
                                            if (m2581c(true, z13)) {
                                                try {
                                                    TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-214);
                                                    if (!z) {
                                                        TbsDownloadConfig.getInstance(this.f2519h).mSyncMap.put(str6, Long.valueOf(j8));
                                                        TbsDownloadConfig.getInstance(this.f2519h).commit();
                                                    }
                                                    z3 = z13;
                                                    z14 = true;
                                                } catch (Throwable th29) {
                                                    th2 = th29;
                                                    str = str4;
                                                    z3 = z13;
                                                    str2 = str6;
                                                    j = downloadMaxflow;
                                                    z14 = true;
                                                }
                                            } else {
                                                m2583e(false);
                                                TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-313);
                                            }
                                        } else if ((responseCode == 403 || responseCode == 406) && this.f2524m == -1) {
                                            TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-314);
                                        } else if (responseCode != 202) {
                                            if (this.f2528q < this.f2513C && responseCode == 503) {
                                                m2572a(Long.parseLong(this.f2532u.getHeaderField("Retry-After")));
                                                if (this.f2530s) {
                                                    TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-309);
                                                }
                                            } else if (this.f2528q < this.f2513C && (responseCode == 408 || responseCode == 504 || responseCode == 502 || responseCode == 408)) {
                                                m2572a(0L);
                                                if (this.f2530s) {
                                                    TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-309);
                                                }
                                            } else if (m2589l() > 0 || this.f2527p || responseCode == 410) {
                                                TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-315);
                                            } else {
                                                this.f2527p = true;
                                            }
                                        }
                                    } else {
                                        String headerField = this.f2532u.getHeaderField("Location");
                                        if (!TextUtils.isEmpty(headerField)) {
                                            this.f2522k = headerField;
                                            this.f2529r++;
                                            if (!z) {
                                                TbsDownloadConfig.getInstance(this.f2519h).mSyncMap.put(str6, Long.valueOf(j8));
                                                TbsDownloadConfig.getInstance(this.f2519h).commit();
                                            }
                                            z14 = z5;
                                            z12 = true;
                                            str5 = null;
                                            j6 = 0;
                                        } else {
                                            m2571a(124, (String) null, true);
                                            TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-312);
                                        }
                                    }
                                    TbsDownloadConfig.getInstance(this.f2519h).mSyncMap.put(str6, Long.valueOf(j8));
                                    TbsDownloadConfig.getInstance(this.f2519h).commit();
                                    z14 = z5;
                                    z12 = true;
                                    str5 = null;
                                    j6 = 0;
                                }
                            } catch (Throwable th30) {
                                th3 = th30;
                                str = str4;
                                z3 = z13;
                                z7 = z5;
                                str2 = str6;
                                j = downloadMaxflow;
                                th = th3;
                                z14 = z7;
                                if (th instanceof SSLHandshakeException) {
                                }
                                str3 = null;
                                th.printStackTrace();
                                j2 = 0;
                                m2572a(0L);
                                m2571a(107, m2569a(th), false);
                                if (!this.f2530s) {
                                }
                            }
                        }
                    }
                    map.put(str6, valueOf);
                    TbsDownloadConfig.getInstance(this.f2519h).commit();
                    z5 = z14;
                    z3 = z13;
                    z14 = z5;
                    if (!this.f2530s) {
                        if (this.f2531t) {
                            if (this.f2516b != null || z14) {
                                z4 = z3;
                            } else {
                                z4 = z3;
                                z14 = m2581c(true, z4);
                            }
                            TbsLogReport.TbsLogInfo tbsLogInfo = this.f2534w;
                            int i4 = z14 ? 1 : 0;
                            int i5 = z14 ? 1 : 0;
                            int i6 = z14 ? 1 : 0;
                            int i7 = z14 ? 1 : 0;
                            int i8 = z14 ? 1 : 0;
                            int i9 = z14 ? 1 : 0;
                            int i10 = z14 ? 1 : 0;
                            int i11 = z14 ? 1 : 0;
                            int i12 = z14 ? 1 : 0;
                            int i13 = z14 ? 1 : 0;
                            int i14 = z14 ? 1 : 0;
                            int i15 = z14 ? 1 : 0;
                            int i16 = z14 ? 1 : 0;
                            int i17 = z14 ? 1 : 0;
                            int i18 = z14 ? 1 : 0;
                            int i19 = z14 ? 1 : 0;
                            int i20 = z14 ? 1 : 0;
                            int i21 = z14 ? 1 : 0;
                            int i22 = z14 ? 1 : 0;
                            int i23 = z14 ? 1 : 0;
                            int i24 = z14 ? 1 : 0;
                            int i25 = z14 ? 1 : 0;
                            int i26 = z14 ? 1 : 0;
                            int i27 = z14 ? 1 : 0;
                            int i28 = z14 ? 1 : 0;
                            int i29 = z14 ? 1 : 0;
                            int i30 = z14 ? 1 : 0;
                            int i31 = z14 ? 1 : 0;
                            int i32 = z14 ? 1 : 0;
                            int i33 = z14 ? 1 : 0;
                            int i34 = z14 ? 1 : 0;
                            int i35 = z14 ? 1 : 0;
                            int i36 = z14 ? 1 : 0;
                            int i37 = z14 ? 1 : 0;
                            int i38 = z14 ? 1 : 0;
                            int i39 = z14 ? 1 : 0;
                            int i40 = z14 ? 1 : 0;
                            int i41 = z14 ? 1 : 0;
                            tbsLogInfo.setUnpkgFlag(i4);
                            this.f2534w.setPatchUpdateFlag(!z4 ? z14 ? 1 : 2 : 0);
                            if (z14) {
                                m2582d(true);
                                TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-317);
                                m2571a(100, "success", true);
                            } else {
                                TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-318);
                                i = 0;
                                m2583e(false);
                                TbsDownloadConfig instance = TbsDownloadConfig.getInstance(this.f2519h);
                                if (!z14) {
                                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, Integer.valueOf(instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, i) + 1));
                                } else {
                                    int i42 = instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, i) + 1;
                                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, Integer.valueOf(i42));
                                    if (i42 == instance.getDownloadFailedMaxRetrytimes()) {
                                        this.f2534w.setDownloadCancel(2);
                                    }
                                }
                                instance.commit();
                                TbsLogReport.TbsLogInfo tbsLogInfo2 = this.f2534w;
                                int i43 = z14 ? 1 : 0;
                                int i44 = z14 ? 1 : 0;
                                tbsLogInfo2.setDownFinalFlag(i43);
                            }
                        }
                        i = 0;
                        TbsDownloadConfig instance2 = TbsDownloadConfig.getInstance(this.f2519h);
                        if (!z14) {
                        }
                        instance2.commit();
                        TbsLogReport.TbsLogInfo tbsLogInfo22 = this.f2534w;
                        int i432 = z14 ? 1 : 0;
                        int i442 = z14 ? 1 : 0;
                        tbsLogInfo22.setDownFinalFlag(i432);
                    }
                    m2585h();
                } else {
                    TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] WIFI Unavailable");
                    QbSdk.f2136m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-304);
                }
            } else {
                TbsDownloader.f2242a = false;
            }
        } else {
            TbsDownloader.f2242a = false;
            TbsDownloadConfig.getInstance(this.f2519h).setDownloadInterruptCode(-322);
        }
    }

    /* renamed from: b */
    public boolean mo52328b(boolean z) {
        String[] strArr;
        int i;
        if ((z && !m2592o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.f2519h))) || (strArr = this.f2516b) == null || (i = this.f2517c) < 0 || i >= strArr.length) {
            return false;
        }
        this.f2517c = i + 1;
        this.f2522k = strArr[i];
        this.f2528q = 0;
        this.f2529r = 0;
        this.f2524m = -1;
        this.f2527p = false;
        this.f2530s = false;
        this.f2531t = false;
        this.f2537z = false;
        return true;
    }

    /* renamed from: c */
    public int mo52329c(boolean z) {
        File a = m2567a(this.f2519h);
        if (z) {
            if (a == null) {
                return 0;
            }
            return C4725a.m2988a(this.f2519h, new File(a, TbsDownloader.getBackupFileName(true)));
        } else if (a == null) {
            return 0;
        } else {
            Context context = this.f2519h;
            return C4725a.m2988a(context, new File(a, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)));
        }
    }

    /* renamed from: c */
    public void mo52330c() {
        mo52326b();
        m2583e(false);
        m2583e(true);
    }

    /* renamed from: d */
    public boolean mo52331d() {
        TbsLog.m2975i(TbsDownloader.LOGTAG, "[TbsApkDownloader.isDownloadForeground] mIsDownloadForeground=" + this.f2514D);
        return this.f2514D;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo52332e() {
        TbsLog.m2975i(TbsDownloader.LOGTAG, "pauseDownload,isPause=" + this.f2518d + "isDownloading=" + TbsDownloader.isDownloading());
        if (!this.f2518d && TbsDownloader.isDownloading()) {
            mo52326b();
            this.f2518d = true;
            this.f2537z = false;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: f */
    public void mo52333f() {
        TbsLog.m2975i(TbsDownloader.LOGTAG, "resumeDownload,isPause=" + this.f2518d + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.f2518d && TbsDownloader.isDownloading()) {
            this.f2518d = false;
            mo52323a(false);
        }
    }
}
