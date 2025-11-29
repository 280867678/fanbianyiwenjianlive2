package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.model.LazyHeaders;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C2673a;
import com.tencent.smtt.utils.C2717q;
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

/* renamed from: com.tencent.smtt.sdk.m */
/* loaded from: classes4.dex */
public class C2622m {

    /* renamed from: e */
    public static int f1733e = 5;

    /* renamed from: f */
    public static int f1734f = 1;

    /* renamed from: g */
    public static final String[] f1735g = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};

    /* renamed from: A */
    public boolean f1736A;

    /* renamed from: B */
    public Handler f1737B;

    /* renamed from: E */
    public boolean f1740E;

    /* renamed from: a */
    public String f1741a;

    /* renamed from: h */
    public Context f1745h;

    /* renamed from: i */
    public String f1746i;

    /* renamed from: j */
    public String f1747j;

    /* renamed from: k */
    public String f1748k;

    /* renamed from: l */
    public File f1749l;

    /* renamed from: m */
    public File f1750m;

    /* renamed from: n */
    public long f1751n;

    /* renamed from: q */
    public boolean f1754q;

    /* renamed from: r */
    public int f1755r;

    /* renamed from: s */
    public int f1756s;

    /* renamed from: t */
    public boolean f1757t;

    /* renamed from: u */
    public boolean f1758u;

    /* renamed from: v */
    public HttpURLConnection f1759v;

    /* renamed from: w */
    public String f1760w;

    /* renamed from: x */
    public TbsLogReport.TbsLogInfo f1761x;

    /* renamed from: y */
    public String f1762y;

    /* renamed from: z */
    public int f1763z;

    /* renamed from: d */
    public boolean f1744d = false;

    /* renamed from: o */
    public int f1752o = 30000;

    /* renamed from: p */
    public int f1753p = 20000;

    /* renamed from: D */
    public int f1739D = f1733e;

    /* renamed from: b */
    public String[] f1742b = null;

    /* renamed from: c */
    public int f1743c = 0;

    /* renamed from: C */
    public Set<String> f1738C = new HashSet();

    public C2622m(Context context) throws NullPointerException {
        Context applicationContext = context.getApplicationContext();
        this.f1745h = applicationContext;
        this.f1761x = TbsLogReport.getInstance(applicationContext).tbsLogInfo();
        this.f1760w = "tbs_downloading_" + this.f1745h.getPackageName();
        C2626p.m563a();
        File t = C2626p.m495t(this.f1745h);
        this.f1749l = t;
        if (t != null) {
            try {
                Context packageContext = TbsShareManager.getPackageContext(context, TbsConfig.APP_WX, false);
                if (packageContext == null) {
                    this.f1750m = new File(FileUtil.m255a(context, TbsConfig.APP_WX, 4, true));
                } else {
                    this.f1750m = new File(FileUtil.m258a(packageContext, 4));
                }
            } catch (Throwable unused) {
            }
            m599g();
            this.f1762y = null;
            this.f1763z = -1;
            return;
        }
        throw new NullPointerException("TbsCorePrivateDir is null!");
    }

    /* renamed from: a */
    private long m628a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f1761x.setDownConsumeTime(currentTimeMillis - j);
        this.f1761x.setDownloadSize(j2);
        return currentTimeMillis;
    }

    /* renamed from: a */
    public static File m626a(Context context, int i) {
        File file = new File(FileUtil.m258a(context, i));
        if (file.exists() && file.isDirectory()) {
            if (new File(file, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)).exists()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: a */
    private String m620a(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        return stackTraceString.length() > 1024 ? stackTraceString.substring(0, 1024) : stackTraceString;
    }

    /* renamed from: a */
    private String m619a(URL url) {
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
    private void m631a(int i, String str, boolean z) {
        if (z || this.f1755r > this.f1739D) {
            this.f1761x.setErrorCode(i);
            this.f1761x.setFailDetail(str);
        }
    }

    /* renamed from: a */
    private void m629a(long j) {
        this.f1755r++;
        if (j <= 0) {
            try {
                j = m592n();
            } catch (Exception unused) {
                return;
            }
        }
        Thread.sleep(j);
    }

    /* renamed from: a */
    public static void m627a(Context context) {
        try {
            TbsLog.m215i(TbsDownloader.LOGTAG, "clearDecoupleDirOld #00");
            File a = C2626p.m563a().m555a(context, context.getDir("tbs_64", 0));
            FileUtil.m235b(a);
            if (a != null) {
                TbsLog.m215i(TbsDownloader.LOGTAG, "clearDecoupleDirOld dir is " + a.getAbsolutePath());
            }
            File a2 = C2626p.m563a().m555a(context, context.getDir("tbs", 0));
            FileUtil.m235b(a2);
            if (a2 != null) {
                TbsLog.m215i(TbsDownloader.LOGTAG, "clearDecoupleDirOld dir is " + a2.getAbsolutePath());
            }
        } catch (Throwable th) {
            TbsLog.m215i(TbsDownloader.LOGTAG, "clearDecoupleDirOld stack is " + Log.getStackTraceString(th));
        }
    }

    /* renamed from: a */
    private void m624a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m622a(File file, Context context) {
        boolean contains;
        synchronized (C2673a.class) {
            if (file != null) {
                if (file.exists()) {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        try {
                            File c = m609c(context);
                            if (c != null) {
                                File file2 = new File(c, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                                file2.delete();
                                FileUtil.m234b(file, file2);
                                boolean contains2 = file2.getName().contains("tbs.org");
                                if (file2.getName().contains("x5.tbs.decouple") || contains2) {
                                    File[] listFiles = c.listFiles();
                                    Pattern compile = Pattern.compile(C2673a.m195a(contains) + "(.*)");
                                    for (File file3 : listFiles) {
                                        if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                            file3.delete();
                                        }
                                    }
                                    File file4 = new File(c, C2673a.m195a(contains) + "." + TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                    if (file4.exists()) {
                                        TbsLog.m218e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]delete bacup config file error ");
                                        return;
                                    }
                                    file4.createNewFile();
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
    private void m621a(String str) throws Exception {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = this.f1759v;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.m218e(TbsDownloader.LOGTAG, "[initHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
        }
        HttpURLConnection httpURLConnection2 = (HttpURLConnection) url.openConnection();
        this.f1759v = httpURLConnection2;
        httpURLConnection2.setRequestProperty(LazyHeaders.Builder.USER_AGENT_HEADER, TbsDownloader.m855b(this.f1745h));
        this.f1759v.setRequestProperty("Accept-Encoding", HlsPlaylistParser.KEYFORMAT_IDENTITY);
        this.f1759v.setRequestMethod("GET");
        this.f1759v.setInstanceFollowRedirects(false);
        this.f1759v.setConnectTimeout(this.f1753p);
        this.f1759v.setReadTimeout(this.f1752o);
    }

    /* renamed from: a */
    private boolean m623a(File file) {
        int i = TbsDownloadConfig.getInstance(this.f1745h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.f1745h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        }
        return C2673a.m198a(this.f1745h, file, 0L, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
        if (r10 != r8) goto L29;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m616a(boolean r13, boolean r14, java.io.File r15) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2622m.m616a(boolean, boolean, java.io.File):boolean");
    }

    /* renamed from: b */
    public static void m613b(Context context) {
        try {
            if (!TbsShareManager.isThirdPartyApp(context) && !C2717q.m37g(context)) {
                return;
            }
            TbsLog.m215i(TbsDownloader.LOGTAG, "clearOldBackup #00");
            File file = new File(FileUtil.m258a(context, 3));
            FileUtil.m235b(file);
            TbsLog.m215i(TbsDownloader.LOGTAG, "clearOldBackup dir is " + file.getAbsolutePath());
        } catch (Throwable th) {
            TbsLog.m215i(TbsDownloader.LOGTAG, "clearOldBackup stack is " + Log.getStackTraceString(th));
        }
    }

    /* renamed from: b */
    private boolean m614b(int i) {
        try {
            File file = new File(this.f1749l, "x5.tbs");
            File c = m609c(this.f1745h);
            if (c == null) {
                return false;
            }
            File file2 = new File(c, TbsDownloader.getOverSea(this.f1745h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
            file.delete();
            FileUtil.m234b(file2, file);
            if (C2673a.m198a(this.f1745h, file, 0L, i)) {
                return true;
            }
            TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] verifyTbsApk error!!");
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m218e(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] Exception is " + e.getMessage());
            return false;
        }
    }

    @TargetApi(8)
    /* renamed from: c */
    public static File m609c(Context context) {
        try {
            File file = Build.VERSION.SDK_INT >= 8 ? new File(FileUtil.m258a(context, 4)) : null;
            if (file != null && !file.exists() && !file.isDirectory()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m218e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* renamed from: c */
    private boolean m607c(boolean z, boolean z2) {
        return m616a(z, z2, (File) null);
    }

    @TargetApi(8)
    /* renamed from: d */
    public static File m605d(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 8) {
                return null;
            }
            File a = m626a(context, 4);
            if (a == null) {
                a = m626a(context, 3);
            }
            if (a == null) {
                a = m626a(context, 2);
            }
            return a == null ? m626a(context, 1) : a;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m218e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x01ff, code lost:
        if (r3 == 64) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0370  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m604d(boolean r22) {
        /*
            Method dump skipped, instructions count: 1112
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2622m.m604d(boolean):void");
    }

    /* renamed from: e */
    public static void m602e(Context context) {
        try {
            C2626p.m563a();
            File t = C2626p.m495t(context);
            new File(t, "x5.tbs").delete();
            new File(t, "x5.tbs.temp").delete();
            File c = m609c(context);
            if (c != null) {
                new File(c, TbsDownloader.getBackupFileName(false)).delete();
                new File(c, "x5.oversea.tbs.org").delete();
                File[] listFiles = c.listFiles();
                Pattern compile = Pattern.compile(C2673a.m195a(true) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        file.delete();
                    }
                }
                Pattern compile2 = Pattern.compile(C2673a.m195a(false) + "(.*)");
                for (File file2 : listFiles) {
                    if (compile2.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    private boolean m601e(boolean z) {
        TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsApkDownloader.deleteFile] isApk=" + z);
        File file = z ? new File(this.f1749l, "x5.tbs") : new File(this.f1749l, "x5.tbs.temp");
        if (file.exists()) {
            FileUtil.m235b(file);
        }
        return true;
    }

    /* renamed from: g */
    private void m599g() {
        this.f1755r = 0;
        this.f1756s = 0;
        this.f1751n = -1L;
        this.f1748k = null;
        this.f1754q = false;
        this.f1757t = false;
        this.f1758u = false;
        this.f1736A = false;
    }

    /* renamed from: h */
    private void m598h() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest]");
        HttpURLConnection httpURLConnection = this.f1759v;
        if (httpURLConnection != null) {
            if (!this.f1757t) {
                this.f1761x.setResolveIp(m619a(httpURLConnection.getURL()));
            }
            try {
                this.f1759v.disconnect();
            } catch (Throwable th) {
                TbsLog.m218e(TbsDownloader.LOGTAG, "[closeHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
            this.f1759v = null;
            TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest] mHttpRequest set null");
        }
        TbsLogReport.TbsLogInfo tbsLogInfo = this.f1761x;
        int i = tbsLogInfo.f1489a;
        if (!this.f1757t && this.f1736A) {
            tbsLogInfo.setEventTime(System.currentTimeMillis());
            String apnInfo = Apn.getApnInfo(this.f1745h);
            if (apnInfo == null) {
                apnInfo = "";
            }
            int apnType = Apn.getApnType(this.f1745h);
            this.f1761x.setApn(apnInfo);
            this.f1761x.setNetworkType(apnType);
            if (apnType != this.f1763z || !apnInfo.equals(this.f1762y)) {
                this.f1761x.setNetworkChange(0);
            }
            int i2 = this.f1761x.f1489a;
            if ((i2 == 0 || i2 == 107) && this.f1761x.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.f1745h) || !m593m())) {
                m631a(101, (String) null, true);
            }
            if (TbsDownloader.m868a(this.f1745h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f1745h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f1745h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, this.f1761x);
            this.f1761x.resetArgs();
            if (i != 100) {
                QbSdk.f1347n.onDownloadFinish(i);
            }
        } else if (!this.f1744d) {
            TbsDownloader.f1452a = false;
        }
    }

    /* renamed from: i */
    private File m597i() {
        return TbsDownloader.m868a(this.f1745h) ? new File(FileUtil.m258a(this.f1745h, 4), TbsDownloader.getBackupFileName(true)) : new File(FileUtil.m258a(this.f1745h, 4), TbsDownloader.getOverSea(this.f1745h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
    }

    /* renamed from: j */
    private void m596j() {
        try {
            File i = m597i();
            if (i != null && i.exists()) {
                FileUtil.m235b(i);
                File[] listFiles = i.getParentFile().listFiles();
                Pattern compile = Pattern.compile(C2673a.m195a(TbsDownloader.m868a(this.f1745h)) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        FileUtil.m235b(file);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: k */
    private boolean m595k() {
        return new File(this.f1749l, "x5.tbs.temp").exists();
    }

    /* renamed from: l */
    private long m594l() {
        File file = new File(this.f1749l, "x5.tbs.temp");
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    /* renamed from: m */
    private boolean m593m() {
        BufferedReader bufferedReader;
        Throwable th;
        InputStreamReader inputStreamReader;
        InputStream inputStream;
        boolean z = false;
        try {
            inputStream = Runtime.getRuntime().exec("ping www.qq.com").getInputStream();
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
                            try {
                                th.printStackTrace();
                                return z;
                            } finally {
                                m624a(inputStream);
                                m624a(inputStreamReader);
                                m624a(bufferedReader);
                            }
                        }
                    } while (i < 5);
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
                inputStreamReader = null;
            }
        } catch (Throwable th5) {
            th = th5;
            inputStreamReader = null;
            bufferedReader = null;
            inputStream = null;
        }
        return z;
    }

    /* renamed from: n */
    private long m592n() {
        int i = this.f1755r;
        return (i == 1 || i == 2) ? this.f1755r * SilenceSkippingAudioProcessor.PADDING_SILENCE_US : (i == 3 || i == 4) ? 100000L : 200000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public boolean m591o() {
        Throwable th;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = Apn.getApnType(this.f1745h) == 3;
        TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi=" + z3);
        String str = null;
        HttpURLConnection httpURLConnection = null;
        if (z3) {
            String wifiSSID = Apn.getWifiSSID(this.f1745h);
            TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] localBSSID=" + wifiSSID);
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL("https://pms.mb.qq.com/rsp204").openConnection();
                try {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    httpURLConnection2.setConnectTimeout(10000);
                    httpURLConnection2.setReadTimeout(10000);
                    httpURLConnection2.setUseCaches(false);
                    httpURLConnection2.getInputStream();
                    int responseCode = httpURLConnection2.getResponseCode();
                    TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode=" + responseCode);
                    if (responseCode != 204) {
                        z = false;
                    }
                    str = wifiSSID;
                    z2 = z;
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = httpURLConnection2;
                    try {
                        th.printStackTrace();
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception unused) {
                            }
                        }
                        str = wifiSSID;
                        if (!z2) {
                            this.f1738C.add(str);
                            m590p();
                            this.f1737B.sendMessageDelayed(this.f1737B.obtainMessage(150, str), 120000L);
                        }
                        if (z2) {
                            this.f1738C.remove(str);
                        }
                        return z2;
                    } finally {
                        if (httpURLConnection != null) {
                            try {
                                httpURLConnection.disconnect();
                            } catch (Exception unused2) {
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        if (!z2 && !TextUtils.isEmpty(str) && !this.f1738C.contains(str)) {
            this.f1738C.add(str);
            m590p();
            this.f1737B.sendMessageDelayed(this.f1737B.obtainMessage(150, str), 120000L);
        }
        if (z2 && this.f1738C.contains(str)) {
            this.f1738C.remove(str);
        }
        return z2;
    }

    /* renamed from: p */
    private void m590p() {
        if (this.f1737B == null) {
            this.f1737B = new Handler(HandlerThreadC2625o.m570a().getLooper()) { // from class: com.tencent.smtt.sdk.m.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message.what == 150) {
                        C2622m.this.m591o();
                    }
                }
            };
        }
    }

    /* renamed from: a */
    public Bundle m632a(int i, File file, boolean z) {
        File file2;
        if (z) {
            file2 = new File(file, TbsDownloader.getBackupFileName(true));
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.f1745h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
        }
        int a = C2673a.m199a(this.f1745h, file2);
        File file3 = new File(this.f1749l, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i2 = TbsDownloadConfig.getInstance(this.f1745h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", a);
        bundle.putInt("new_core_ver", i2);
        bundle.putString("old_apk_location", file2.getAbsolutePath());
        bundle.putString("new_apk_location", absolutePath);
        bundle.putString("diff_file_location", absolutePath);
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0198  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Bundle m630a(int r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2622m.m630a(int, boolean):android.os.Bundle");
    }

    /* renamed from: a */
    public void m633a(int i) {
        if (C2626p.m563a().m494u(this.f1745h)) {
            C2626p.m563a().m542b();
            try {
                File file = new File(this.f1749l, "x5.tbs");
                int a = C2673a.m199a(this.f1745h, file);
                if (-1 == a || (i > 0 && i == a)) {
                    FileUtil.m235b(file);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public void m618a(boolean z) {
        m611b(z, false);
    }

    /* renamed from: a */
    public boolean m634a() {
        String str;
        TbsLog.m215i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #1");
        try {
            File file = C2717q.m46b(this.f1745h) ? new File(FileUtil.m255a(this.f1745h, TbsConfig.APP_WX, 4, true), TbsDownloader.getBackupFileName(false)) : new File(FileUtil.m258a(this.f1745h, 4), TbsDownloader.getBackupFileName(true));
            TbsLog.m215i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup backupFile is " + file.getAbsolutePath());
            if (file.exists()) {
                TbsLog.m215i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #2");
            } else {
                File b = TbsDownloader.m856b(TbsDownloadConfig.getInstance(this.f1745h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1));
                if (b != null) {
                    TbsLog.m215i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup getExistBackupCoreForDecouple is " + b.getAbsolutePath());
                }
                if (b != null && b.exists()) {
                    FileUtil.m234b(b, file);
                }
                String name = b.getName();
                TbsLog.m215i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup fileNameSource is " + name);
                int i = 32;
                if (name.contains("64")) {
                    i = 64;
                }
                if (C2717q.m46b(this.f1745h)) {
                    File[] listFiles = this.f1750m.listFiles();
                    Pattern compile = Pattern.compile(C2673a.m194a(false, i));
                    for (File file2 : listFiles) {
                        if (compile.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                            file2.delete();
                            TbsLog.m215i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup delete file " + file2.getAbsolutePath());
                        }
                    }
                    File file3 = new File(this.f1750m, C2673a.m194a(false, i) + "." + TbsDownloadConfig.getInstance(this.f1745h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1));
                    if (file3.exists()) {
                        str = "verifyAndInstallDecoupleCoreFromBackup  file already exist " + file3.getAbsolutePath();
                    } else {
                        file3.createNewFile();
                        str = "verifyAndInstallDecoupleCoreFromBackup create file " + file3.getAbsolutePath();
                    }
                    TbsLog.m215i("TbsApkDownloader", str);
                }
            }
            if (C2673a.m198a(this.f1745h, file, 0L, TbsDownloadConfig.getInstance(this.f1745h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1))) {
                TbsLog.m215i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #3");
                if (C2717q.m46b(this.f1745h)) {
                    TbsLog.m215i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup isStableCoreForHostEnable and return true");
                    return true;
                }
                TbsLog.m215i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup goto installDecoupleCoreFromBackup");
                return C2626p.m563a().m516f(this.f1745h);
            }
        } catch (Exception e) {
            TbsLog.m215i("TbsApkDownloader", "stack is " + Log.getStackTraceString(e));
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00fe  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m617a(boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2622m.m617a(boolean, boolean):boolean");
    }

    /* renamed from: b */
    public void m615b() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        this.f1757t = true;
        if (TbsShareManager.isThirdPartyApp(this.f1745h)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.f1745h).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            if (TbsDownloader.m868a(this.f1745h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f1745h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f1745h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, tbsLogInfo);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x04d1, code lost:
        if (r43 == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x04d3, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).mSyncMap.put(r13, java.lang.Long.valueOf(r5));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x05c8, code lost:
        if (r43 == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x05ca, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).mSyncMap.put(r13, java.lang.Long.valueOf(r5));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x05e8, code lost:
        if (r43 == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0687, code lost:
        if (r43 != false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x071c, code lost:
        m631a(113, "tbsApkFileSize=" + r10 + "  but contentLength=" + r42.f1751n, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).setDownloadInterruptCode(-310);
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x075c, code lost:
        if (r43 == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0760, code lost:
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x084d, code lost:
        com.tencent.smtt.utils.TbsLog.m213i(r12, "STEP 1/2 begin downloading...Canceled!", true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).setDownloadInterruptCode(-309);
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x085e, code lost:
        r35 = r3;
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x08d8, code lost:
        com.tencent.smtt.utils.TbsLog.m213i(r12, "STEP 1/2 begin downloading...failed because you exceeded max flow!", true);
        r9 = new java.lang.StringBuilder();
        r9.append("downloadFlow=");
        r9.append(r3);
        r9.append(" downloadMaxflow=");
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x08f2, code lost:
        r10 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x08f4, code lost:
        r9.append(r10);
        m631a(112, r9.toString(), true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).setDownloadInterruptCode(-307);
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x090a, code lost:
        r22 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x090d, code lost:
        r4 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x090e, code lost:
        r3 = r5;
        r7 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x091b, code lost:
        r5 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x091c, code lost:
        r31 = r3;
        r3 = r5;
        r22 = r10;
        r4 = r26;
        r11 = r7;
        r7 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0a0f, code lost:
        m615b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0a14, code lost:
        if (com.tencent.smtt.sdk.QbSdk.f1347n == null) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0a16, code lost:
        com.tencent.smtt.sdk.QbSdk.f1347n.onDownloadFinish(111);
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0a1d, code lost:
        com.tencent.smtt.utils.TbsLog.m213i(r12, "Download is paused due to NOT_WIFI error!", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0a2b, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).setDownloadInterruptCode(-304);
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0a2e, code lost:
        r4 = r26;
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0a61, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0a62, code lost:
        r7 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0a65, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0a66, code lost:
        r7 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0afd, code lost:
        m624a(r3);
        m624a(r8);
        m624a(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0b08, code lost:
        if (r42.f1758u != false) goto L433;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0b0a, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).setDownloadInterruptCode(-319);
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0b15, code lost:
        if (r43 != false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0b17, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).mSyncMap.put(r13, java.lang.Long.valueOf(r31));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0b64, code lost:
        m631a(105, "freespace=" + com.tencent.smtt.utils.C2717q.m53a() + ",and minFreeSpace=" + com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).getDownloadMinFreeSpace(), true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).setDownloadInterruptCode(-308);
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x0b9c, code lost:
        m624a(r3);
        m624a(r8);
        m624a(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0ba5, code lost:
        if (r43 == false) goto L452;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x0ba7, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).mSyncMap.put(r13, java.lang.Long.valueOf(r31));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x0bcc, code lost:
        r9 = 106;
        r5 = m620a(r5);
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:458:0x0bd7, code lost:
        r10 = false;
        r9 = 104;
        r5 = m620a(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x0be8, code lost:
        if (r43 != false) goto L532;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x0c08, code lost:
        if (r43 == false) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x0c9a, code lost:
        if (r43 == false) goto L452;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0215, code lost:
        r26 = r4;
        r12 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0218, code lost:
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02b8, code lost:
        if (r43 == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x02ba, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).mSyncMap.put(r13, java.lang.Long.valueOf(r5));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r42.f1745h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x02f1, code lost:
        if (r43 == false) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0b54 A[Catch: all -> 0x0c0e, TryCatch #29 {all -> 0x0c0e, blocks: (B:441:0x0b4d, B:443:0x0b54, B:447:0x0b5c, B:449:0x0b64, B:454:0x0bc3, B:456:0x0bcc, B:457:0x0bd3, B:458:0x0bd7, B:462:0x0bee), top: B:554:0x0b4d }] */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0bcc A[Catch: all -> 0x0c0e, TryCatch #29 {all -> 0x0c0e, blocks: (B:441:0x0b4d, B:443:0x0b54, B:447:0x0b5c, B:449:0x0b64, B:454:0x0bc3, B:456:0x0bcc, B:457:0x0bd3, B:458:0x0bd7, B:462:0x0bee), top: B:554:0x0b4d }] */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0bd7 A[Catch: all -> 0x0c0e, TRY_LEAVE, TryCatch #29 {all -> 0x0c0e, blocks: (B:441:0x0b4d, B:443:0x0b54, B:447:0x0b5c, B:449:0x0b64, B:454:0x0bc3, B:456:0x0bcc, B:457:0x0bd3, B:458:0x0bd7, B:462:0x0bee), top: B:554:0x0b4d }] */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0c3c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0d5b  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0d6f  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0d9a  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0a33 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:566:0x084d A[EDGE_INSN: B:566:0x084d->B:307:0x084d ?: BREAK  , EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:570:0x07c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:610:0x0a5a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0c8f A[EDGE_INSN: B:611:0x0c8f->B:490:0x0c8f ?: BREAK  , SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m611b(boolean r43, boolean r44) {
        /*
            Method dump skipped, instructions count: 3565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2622m.m611b(boolean, boolean):void");
    }

    /* renamed from: b */
    public boolean m612b(boolean z) {
        String[] strArr;
        int i;
        if ((z && !m591o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.f1745h))) || (strArr = this.f1742b) == null || (i = this.f1743c) < 0 || i >= strArr.length) {
            return false;
        }
        this.f1743c = i + 1;
        this.f1748k = strArr[i];
        this.f1755r = 0;
        this.f1756s = 0;
        this.f1751n = -1L;
        this.f1754q = false;
        this.f1757t = false;
        this.f1758u = false;
        this.f1736A = false;
        return true;
    }

    /* renamed from: c */
    public int m608c(boolean z) {
        File c = m609c(this.f1745h);
        if (z) {
            if (c == null) {
                return 0;
            }
            return C2673a.m199a(this.f1745h, new File(c, TbsDownloader.getBackupFileName(true)));
        } else if (c == null) {
            return 0;
        } else {
            return C2673a.m199a(this.f1745h, new File(c, TbsDownloader.getOverSea(this.f1745h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)));
        }
    }

    /* renamed from: c */
    public void m610c() {
        m615b();
        m601e(false);
        m601e(true);
    }

    /* renamed from: d */
    public boolean m606d() {
        TbsLog.m215i(TbsDownloader.LOGTAG, "[TbsApkDownloader.isDownloadForeground] mIsDownloadForeground=" + this.f1740E);
        return this.f1740E;
    }

    /* renamed from: e */
    public void m603e() {
        TbsLog.m215i(TbsDownloader.LOGTAG, "pauseDownload,isPause=" + this.f1744d + "isDownloading=" + TbsDownloader.isDownloading());
        if (!this.f1744d && TbsDownloader.isDownloading()) {
            m615b();
            this.f1744d = true;
            this.f1736A = false;
        }
    }

    /* renamed from: f */
    public void m600f() {
        TbsLog.m215i(TbsDownloader.LOGTAG, "resumeDownload,isPause=" + this.f1744d + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.f1744d && TbsDownloader.isDownloading()) {
            this.f1744d = false;
            m618a(false);
        }
    }
}
