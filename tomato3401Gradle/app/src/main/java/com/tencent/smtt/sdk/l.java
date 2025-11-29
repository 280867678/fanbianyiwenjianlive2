package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.a;
import com.tencent.smtt.utils.b;
import com.tencent.smtt.utils.p;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.DateUtils;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class l {
    private static int e = 5;
    private static int f = 1;
    private static final String[] g = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};
    private Handler A;
    private boolean D;

    /* renamed from: a  reason: collision with root package name */
    String f1835a;
    private Context h;
    private String i;
    private String j;
    private String k;
    private File l;
    private long m;
    private boolean p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private HttpURLConnection u;
    private String v;
    private TbsLogReport.TbsLogInfo w;
    private String x;
    private int y;
    private boolean z;
    private boolean d = false;
    private int n = 30000;
    private int o = 20000;
    private int C = e;

    /* renamed from: b  reason: collision with root package name */
    String[] f1836b = null;
    int c = 0;
    private Set<String> B = new HashSet();

    public l(Context context) throws NullPointerException {
        this.h = context.getApplicationContext();
        this.w = TbsLogReport.getInstance(this.h).tbsLogInfo();
        this.v = "tbs_downloading_" + this.h.getPackageName();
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

    private static File a(Context context, int i) {
        File file = new File(FileUtil.a(context, i));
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

    private void a(int i, String str, boolean z) {
        if (z || this.q > this.C) {
            this.w.setErrorCode(i);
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
                                    File file4 = new File(a2, a.a(contains) + "." + TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                    if (file4.exists()) {
                                        TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]delete bacup config file error ");
                                        return;
                                    }
                                    file4.createNewFile();
                                }
                                if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1 && TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0) == a.a(context, file)) {
                                    int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                                    if (i == 5 || i == 3) {
                                        TbsLog.i("TbsApkDownloader", "response code=" + i + "return backup decouple apk");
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
        this.u.setRequestProperty("User-Agent", TbsDownloader.b(this.h));
        this.u.setRequestProperty("Accept-Encoding", "identity");
        this.u.setRequestMethod("GET");
        this.u.setInstanceFollowRedirects(false);
        this.u.setConnectTimeout(this.o);
        this.u.setReadTimeout(this.n);
    }

    private boolean a(File file) {
        int i = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        }
        return a.a(this.h, file, 0L, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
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

    private boolean b(int i) {
        try {
            File file = new File(this.l, "x5.tbs");
            File a2 = a(this.h);
            if (a2 == null) {
                return false;
            }
            File file2 = new File(a2, TbsDownloader.getOverSea(this.h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
            file.delete();
            FileUtil.b(file2, file);
            if (a.a(this.h, file, 0L, i)) {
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

    /* JADX WARN: Code restructure failed: missing block: B:20:0x008d, code lost:
        if (r10 != r8) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean c(boolean z, boolean z2) {
        boolean z3;
        int i;
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z);
        File file = new File(this.l, !z ? "x5.tbs" : "x5.tbs.temp");
        if (!file.exists()) {
            return false;
        }
        Exception e2 = null;
        String string = TbsDownloadConfig.getInstance(this.h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, null);
        String a2 = a.a(file);
        if (string == null || !string.equals(a2)) {
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " md5 failed");
            if (z) {
                this.w.setCheckErrorDetail("fileMd5 not match");
            }
            return false;
        }
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] md5(" + a2 + ") successful!");
        long j = 0;
        if (z) {
            long j2 = TbsDownloadConfig.getInstance(this.h).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0L);
            if (file.exists()) {
                if (j2 > 0) {
                    j = file.length();
                }
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " filelength failed");
            TbsLogReport.TbsLogInfo tbsLogInfo = this.w;
            tbsLogInfo.setCheckErrorDetail("fileLength:" + j + ",contentLength:" + j2);
            return false;
        }
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] length(" + j + ") successful!");
        int i2 = -1;
        if (!z2 || z || (i = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)) == (i2 = a.a(this.h, file))) {
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] tbsApkVersionCode(" + i2 + ") successful!");
            if (z2 && !z) {
                String a3 = b.a(this.h, false, file);
                if (!"3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a".equals(a3)) {
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " signature failed");
                    if (z) {
                        TbsLogReport.TbsLogInfo tbsLogInfo2 = this.w;
                        StringBuilder sb = new StringBuilder();
                        sb.append("signature:");
                        sb.append(a3 == null ? "null" : Integer.valueOf(a3.length()));
                        tbsLogInfo2.setCheckErrorDetail(sb.toString());
                    }
                    return false;
                }
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] signature successful!");
            if (z) {
                try {
                    z3 = file.renameTo(new File(this.l, "x5.tbs"));
                } catch (Exception e3) {
                    e2 = e3;
                    z3 = false;
                }
                if (!z3) {
                    a(109, a(e2), true);
                    return false;
                }
            } else {
                z3 = false;
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] rename(" + z3 + ") successful!");
            return true;
        }
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " versionCode failed");
        if (z) {
            TbsLogReport.TbsLogInfo tbsLogInfo3 = this.w;
            tbsLogInfo3.setCheckErrorDetail("fileVersion:" + i2 + ",configVersion:" + i);
        }
        return false;
    }

    private void d(boolean z) {
        Bundle a2;
        p.a(this.h);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(this.h);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -123);
        tbsDownloadConfig.commit();
        QbSdk.m.onDownloadFinish(z ? 100 : 120);
        int i = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean a3 = TbsDownloader.a(this.h);
        if (i == 5) {
            a2 = a(i, a3);
            if (a2 == null) {
                return;
            }
        } else if (i == 3 || i > 10000) {
            File a4 = a(this.h);
            if (a4 != null) {
                a2 = a(i, a4, a3);
            } else {
                c();
                tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                tbsDownloadConfig.commit();
                return;
            }
        } else {
            o.a().a(this.h, new File(this.l, "x5.tbs").getAbsolutePath(), tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            a(new File(this.l, "x5.tbs"), this.h);
            return;
        }
        o.a().b(this.h, a2);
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
        int i = tbsLogInfo.f1725a;
        if (!this.s && this.z) {
            tbsLogInfo.setEventTime(System.currentTimeMillis());
            String apnInfo = Apn.getApnInfo(this.h);
            if (apnInfo == null) {
                apnInfo = "";
            }
            int apnType = Apn.getApnType(this.h);
            this.w.setApn(apnInfo);
            this.w.setNetworkType(apnType);
            if (apnType != this.y || !apnInfo.equals(this.x)) {
                this.w.setNetworkChange(0);
            }
            int i2 = this.w.f1725a;
            if ((i2 == 0 || i2 == 107) && this.w.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.h) || !m())) {
                a(101, (String) null, true);
            }
            if (TbsDownloader.a(this.h)) {
                tbsLogReport = TbsLogReport.getInstance(this.h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, this.w);
            this.w.resetArgs();
            if (i != 100) {
                QbSdk.m.onDownloadFinish(i);
            }
        } else if (!this.d) {
            TbsDownloader.f1709a = false;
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
                Pattern compile = Pattern.compile(a.a(TbsDownloader.a(this.h)) + "(.*)");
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
                    } while (i < 5);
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
        int i = this.q;
        return (i == 1 || i == 2) ? this.q * 20000 : (i == 3 || i == 4) ? 100000L : 200000L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0081, code lost:
        if (r5 != null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0083, code lost:
        r5.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0090, code lost:
        if (r5 == null) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean o() {
        String str;
        HttpURLConnection httpURLConnection;
        Throwable th;
        boolean z = false;
        boolean z2 = Apn.getApnType(this.h) == 3;
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi=" + z2);
        if (z2) {
            str = Apn.getWifiSSID(this.h);
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] localBSSID=" + str);
            try {
                httpURLConnection = (HttpURLConnection) new URL("https://pms.mb.qq.com/rsp204").openConnection();
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setConnectTimeout(ConstantUtils.MAX_ITEM_NUM);
                    httpURLConnection.setReadTimeout(ConstantUtils.MAX_ITEM_NUM);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.getInputStream();
                    int responseCode = httpURLConnection.getResponseCode();
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode=" + responseCode);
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
            }
        } else {
            str = null;
        }
        if (!z && !TextUtils.isEmpty(str) && !this.B.contains(str)) {
            this.B.add(str);
            p();
            this.A.sendMessageDelayed(this.A.obtainMessage(150, str), 120000L);
        }
        if (z && this.B.contains(str)) {
            this.B.remove(str);
        }
        return z;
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

    public Bundle a(int i, File file, boolean z) {
        File file2;
        if (z) {
            file2 = new File(file, TbsDownloader.getBackupFileName(true));
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
        }
        int a2 = a.a(this.h, file2);
        File file3 = new File(this.l, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i2 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", a2);
        bundle.putInt("new_core_ver", i2);
        bundle.putString("old_apk_location", file2.getAbsolutePath());
        bundle.putString("new_apk_location", absolutePath);
        bundle.putString("diff_file_location", absolutePath);
        return bundle;
    }

    public Bundle a(int i, boolean z) {
        int i2;
        File file;
        o oVar;
        int i3;
        Context context;
        o a2 = o.a();
        Context context2 = this.h;
        if (z) {
            file = a2.p(context2);
            i2 = o.a().h(this.h);
        } else {
            file = a2.q(context2);
            i2 = o.a().i(this.h);
        }
        File file2 = new File(this.l, "x5.tbs");
        String absolutePath = file2.exists() ? file2.getAbsolutePath() : null;
        if (absolutePath == null) {
            return null;
        }
        int i4 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        if (z) {
            oVar = o.a();
            context = this.h;
            i3 = 6;
        } else {
            oVar = o.a();
            context = this.h;
            i3 = 5;
        }
        File f2 = oVar.f(context, i3);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", i2);
        bundle.putInt("new_core_ver", i4);
        bundle.putString("old_apk_location", file.getAbsolutePath());
        bundle.putString("new_apk_location", f2.getAbsolutePath());
        bundle.putString("diff_file_location", absolutePath);
        String a3 = FileUtil.a(this.h, 7);
        File file3 = new File(a3);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        bundle.putString("backup_apk", new File(a3, i4 + ".tbs").getAbsolutePath());
        return bundle;
    }

    public void a(int i) {
        if (o.a().t(this.h)) {
            o.a().b();
            try {
                File file = new File(this.l, "x5.tbs");
                int a2 = a.a(this.h, file);
                if (-1 == a2 || (i > 0 && i == a2)) {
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
            File file = new File(FileUtil.a(this.h, 4), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                TbsLog.i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #2");
            } else {
                File b2 = TbsDownloader.b(TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1));
                if (b2 != null && b2.exists()) {
                    FileUtil.b(b2, file);
                }
            }
            if (!a.a(this.h, file, 0L, TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1))) {
                return false;
            }
            TbsLog.i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #3");
            return o.a().e(this.h);
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean a(boolean z, boolean z2) {
        String str;
        boolean z3;
        File i;
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        if (Build.VERSION.SDK_INT == 23) {
            return false;
        }
        int i2 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        int i3 = o.a().i(this.h);
        if (i2 == 0) {
            i2 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            str = "by default key";
        } else {
            str = "by new key";
        }
        this.f1835a = str;
        if (!(i2 == 0 || i2 == i3)) {
            if (z2) {
                File a2 = TbsDownloader.a(i2);
                if (a2 != null && a2.exists()) {
                    File file = new File(FileUtil.a(this.h, 4), TbsDownloader.getOverSea(this.h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                    try {
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1) {
                        FileUtil.b(a2, file);
                        z3 = true;
                        i = i();
                        if (i != null || !i.exists() || !a(i)) {
                            j();
                            if (a2 != null && a2.exists() && !a.a(this.h, a2, 0L, i2) && a2 != null && a2.exists()) {
                                FileUtil.b(a2);
                            }
                        } else if (b(i2)) {
                            TbsDownloadConfig.getInstance(this.h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                            TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-214);
                            d(false);
                            if (z3) {
                                a(100, "use local backup apk in startDownload" + this.f1835a, true);
                                if (TbsDownloader.a(this.h)) {
                                    tbsLogReport = TbsLogReport.getInstance(this.h);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                                } else {
                                    tbsLogReport = TbsLogReport.getInstance(this.h);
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
                i = i();
                if (i != null) {
                }
                j();
                if (a2 != null) {
                    FileUtil.b(a2);
                }
            }
            if (c(false, z2)) {
                TbsDownloadConfig.getInstance(this.h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-214);
                d(false);
                return true;
            } else if (!e(true) && !e(true)) {
                TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader] delete file failed!");
                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-301);
            }
        }
        return false;
    }

    public void b() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        this.s = true;
        if (TbsShareManager.isThirdPartyApp(this.h)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.h).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            if (TbsDownloader.a(this.h)) {
                tbsLogReport = TbsLogReport.getInstance(this.h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, tbsLogInfo);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x0418, code lost:
        if (r38 == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x041a, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).mSyncMap.put(r6, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x04ff, code lost:
        if (r38 == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0507, code lost:
        if (r38 == false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x05a8, code lost:
        if (r38 != false) goto L246;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x063e, code lost:
        a(113, "tbsApkFileSize=" + r9 + "  but contentLength=" + r37.m, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-310);
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0681, code lost:
        if (r38 == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0685, code lost:
        r32 = r4;
        r10 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x070d, code lost:
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...Canceled!", true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-309);
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x071f, code lost:
        r10 = r3;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0720, code lost:
        r32 = r4;
        r35 = r12;
        r10 = r10;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0724, code lost:
        r3 = false;
        r10 = r10;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:278:0x0725, code lost:
        r10 = r10;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x0741, code lost:
        if (r37.f1836b == null) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0748, code lost:
        if (c(true, r4) != false) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x074a, code lost:
        if (r38 != false) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0750, code lost:
        if (b(false) == false) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0752, code lost:
        r32 = r4;
        r35 = r12;
        r10 = r31;
        r3 = true;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x075a, code lost:
        r37.t = true;
        r32 = r4;
        r35 = r12;
        r3 = false;
        r10 = 0;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0767, code lost:
        r37.t = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x076c, code lost:
        if (r37.f1836b == null) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x076e, code lost:
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0770, code lost:
        r10 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0772, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-311);
        r10 = r10;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x077e, code lost:
        r3 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x077f, code lost:
        r10 = r10 == 1 ? 1 : 0;
        r10 = r10 == 1 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0785, code lost:
        r3 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0786, code lost:
        r32 = r4;
        r4 = r9;
        r35 = r12;
        r9 = r14;
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x07b7, code lost:
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", true);
        a(112, "downloadFlow=" + r3 + " downloadMaxflow=" + r12, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-307);
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x07ea, code lost:
        r18 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x0848, code lost:
        r35 = r12;
        r10 = r31;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x08d7, code lost:
        b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x08dc, code lost:
        if (com.tencent.smtt.sdk.QbSdk.m == null) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x08de, code lost:
        com.tencent.smtt.sdk.QbSdk.m.onDownloadFinish(111);
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x08e5, code lost:
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "Download is paused due to NOT_WIFI error!", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x08f4, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-304);
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x08f7, code lost:
        r10 = r31;
        r3 = false;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0905, code lost:
        if (r38 == false) goto L445;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x090d, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0910, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x09b7, code lost:
        a(r14);
        a(r7);
        a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x09c2, code lost:
        if (r37.t != false) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x09c4, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-319);
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x09cf, code lost:
        if (r38 != false) goto L413;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x09d1, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x09e9, code lost:
        r10 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0a6b, code lost:
        if (r38 == false) goto L432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0a6d, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0aae, code lost:
        if (r38 != false) goto L446;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x0ae8, code lost:
        r6 = r8;
        r3 = r28;
        r4 = r32;
        r12 = r35;
        r10 = r10;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x0b86, code lost:
        if (r38 == false) goto L432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x017a, code lost:
        r5 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x021c, code lost:
        r2.put(r6, r3);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).commit();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0a18 A[Catch: all -> 0x0af3, TryCatch #13 {all -> 0x0af3, blocks: (B:421:0x0a11, B:423:0x0a18, B:427:0x0a20, B:429:0x0a28, B:434:0x0a89, B:436:0x0a92, B:437:0x0a99, B:438:0x0a9d, B:442:0x0ab4), top: B:517:0x0a11 }] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0a92 A[Catch: all -> 0x0af3, TryCatch #13 {all -> 0x0af3, blocks: (B:421:0x0a11, B:423:0x0a18, B:427:0x0a20, B:429:0x0a28, B:434:0x0a89, B:436:0x0a92, B:437:0x0a99, B:438:0x0a9d, B:442:0x0ab4), top: B:517:0x0a11 }] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0a9d A[Catch: all -> 0x0af3, TRY_LEAVE, TryCatch #13 {all -> 0x0af3, blocks: (B:421:0x0a11, B:423:0x0a18, B:427:0x0a20, B:429:0x0a28, B:434:0x0a89, B:436:0x0a92, B:437:0x0a99, B:438:0x0a9d, B:442:0x0ab4), top: B:517:0x0a11 }] */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0b26 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0bfd  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0c29  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x08fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:528:0x070d A[EDGE_INSN: B:528:0x070d->B:274:0x070d ?: BREAK  , EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0909 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0ab1 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0b7b A[EDGE_INSN: B:600:0x0b7b->B:471:0x0b7b ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r37v0, types: [com.tencent.smtt.sdk.l] */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v71 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(boolean z, boolean z2) {
        boolean z3;
        int i;
        int i2;
        int i3;
        boolean z4;
        int i4;
        long j;
        int i5;
        String str;
        String str2;
        Throwable th;
        long j2;
        String str3;
        boolean z5;
        int i6;
        int i7;
        long j3;
        Throwable th2;
        int responseCode;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        InputStream inputStream2;
        IOException e2;
        FileOutputStream fileOutputStream2;
        InputStream inputStream3;
        boolean z6;
        int i8;
        String a2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        IOException e3;
        Throwable th3;
        int i19;
        IOException e4;
        int i20;
        long j4;
        int i21;
        int i22;
        boolean z7;
        long j5;
        int i23;
        int i24;
        Map<String, Object> map;
        Long valueOf;
        int i25;
        String str4 = TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME;
        if (!o.a().c(this.h) || z) {
            int i26 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            boolean z8 = true;
            boolean z9 = i26 == 1 || i26 == 2 || i26 == 4;
            if (z2 || !a(z, z9)) {
                this.D = z;
                String str5 = null;
                this.i = TbsDownloadConfig.getInstance(this.h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null);
                String string = TbsDownloadConfig.getInstance(this.h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, null);
                TbsLog.i(TbsDownloader.LOGTAG, "backupUrlStrings:" + string, true);
                this.f1836b = null;
                this.c = 0;
                if (!z && string != null && !"".equals(string.trim())) {
                    this.f1836b = string.trim().split(";");
                }
                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mDownloadUrl=" + this.i + " backupUrlStrings=" + string + " mLocation=" + this.k + " mCanceled=" + this.s + " mHttpRequest=" + this.u);
                if (this.i == null && this.k == null) {
                    QbSdk.m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-302);
                } else if (this.u != null && !this.s) {
                    QbSdk.m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-303);
                } else if (z || !this.B.contains(Apn.getWifiSSID(this.h))) {
                    g();
                    TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...", true);
                    long downloadMaxflow = TbsDownloadConfig.getInstance(this.h).getDownloadMaxflow();
                    SharedPreferences sharedPreferences = TbsDownloadConfig.getInstance(this.h).mPreferences;
                    long j6 = 0;
                    String str6 = TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW;
                    long j7 = sharedPreferences.getLong(str6, 0L);
                    this.C = z ? f : e;
                    int i27 = 0;
                    while (true) {
                        if (this.q > this.C) {
                            break;
                        } else if (this.r > 8) {
                            a(123, str5, z8);
                            TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-306);
                            break;
                        } else {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!z) {
                                try {
                                    if (currentTimeMillis - TbsDownloadConfig.getInstance(this.h).mPreferences.getLong(str4, j6) > DateUtils.ONE_DAY_MILLIONS) {
                                        try {
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] OVER DOWNLOAD_PERIOD");
                                            TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str4, Long.valueOf(currentTimeMillis));
                                            TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str6, Long.valueOf(j6));
                                            TbsDownloadConfig.getInstance(this.h).commit();
                                        } catch (Throwable th4) {
                                            th = th4;
                                            str = str4;
                                            z3 = z9;
                                            i7 = i27;
                                            str2 = str6;
                                            i25 = i7;
                                            i6 = i5;
                                            j = downloadMaxflow;
                                            i27 = i25;
                                            i5 = i6;
                                            th = th;
                                            i27 = i27;
                                            i5 = i5;
                                            try {
                                                if (th instanceof SSLHandshakeException) {
                                                }
                                                str3 = null;
                                                th.printStackTrace();
                                                j2 = 0;
                                                a(0L);
                                                a(107, a(th), false);
                                                if (!this.s) {
                                                }
                                            } finally {
                                                if (!z) {
                                                    TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str2, Long.valueOf(j7));
                                                    TbsDownloadConfig.getInstance(this.h).commit();
                                                }
                                            }
                                        }
                                    } else {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("[TbsApkDownloader.startDownload] downloadFlow=");
                                        j6 = j7;
                                        try {
                                            sb.append(j6);
                                            TbsLog.i(TbsDownloader.LOGTAG, sb.toString());
                                            if (j6 >= downloadMaxflow) {
                                                TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", z8);
                                                a(112, str5, z8);
                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-307);
                                                if (!z) {
                                                    map = TbsDownloadConfig.getInstance(this.h).mSyncMap;
                                                    valueOf = Long.valueOf(j6);
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            str = str4;
                                            z3 = z9;
                                            str2 = str6;
                                            j = downloadMaxflow;
                                            j7 = j6;
                                            i27 = i27;
                                            i5 = i5;
                                            th = th;
                                            i27 = i27;
                                            i5 = i5;
                                            if (th instanceof SSLHandshakeException) {
                                            }
                                            str3 = null;
                                            th.printStackTrace();
                                            j2 = 0;
                                            a(0L);
                                            a(107, a(th), false);
                                            if (!this.s) {
                                            }
                                        }
                                    }
                                    j7 = j6;
                                    if (!FileUtil.b(this.h)) {
                                        TbsLog.i(TbsDownloader.LOGTAG, "DownloadBegin FreeSpace too small", z8);
                                        a(105, str5, z8);
                                        TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-308);
                                        if (!z) {
                                            map = TbsDownloadConfig.getInstance(this.h).mSyncMap;
                                            valueOf = Long.valueOf(j7);
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                }
                            }
                            try {
                                this.z = z8;
                                String str7 = this.k != null ? this.k : this.i;
                                TbsLog.i(TbsDownloader.LOGTAG, "try url:" + str7 + ",mRetryTimes:" + this.q, z8);
                                if (!str7.equals(this.j)) {
                                    this.w.setDownloadUrl(str7);
                                }
                                this.j = str7;
                                a(str7);
                                if (!this.p) {
                                    try {
                                        long l = l();
                                        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] range=" + l);
                                        int i28 = i27;
                                        try {
                                            if (this.m <= 0) {
                                                TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...current" + l, z8);
                                                this.u.setRequestProperty("Range", "bytes=" + l + "-");
                                                j3 = l;
                                                i4 = i28;
                                            } else {
                                                TbsLog.i(TbsDownloader.LOGTAG, "#1 STEP 1/2 begin downloading...current/total=" + l + "/" + this.m, true);
                                                HttpURLConnection httpURLConnection = this.u;
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append("bytes=");
                                                sb2.append(l);
                                                sb2.append("-");
                                                j3 = l;
                                                sb2.append(this.m);
                                                httpURLConnection.setRequestProperty("Range", sb2.toString());
                                                i4 = i28;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            str = str4;
                                            z3 = z9;
                                            i7 = i28;
                                            str2 = str6;
                                            i25 = i7;
                                            i6 = i5;
                                            j = downloadMaxflow;
                                            i27 = i25;
                                            i5 = i6;
                                            th = th;
                                            i27 = i27;
                                            i5 = i5;
                                            if (th instanceof SSLHandshakeException) {
                                            }
                                            str3 = null;
                                            th.printStackTrace();
                                            j2 = 0;
                                            a(0L);
                                            a(107, a(th), false);
                                            if (!this.s) {
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        str = str4;
                                        z3 = z9;
                                        i7 = i27;
                                        str2 = str6;
                                        i25 = i7;
                                        i6 = i5;
                                        j = downloadMaxflow;
                                        i27 = i25;
                                        i5 = i6;
                                        th = th;
                                        i27 = i27;
                                        i5 = i5;
                                        if (th instanceof SSLHandshakeException) {
                                        }
                                        str3 = null;
                                        th.printStackTrace();
                                        j2 = 0;
                                        a(0L);
                                        a(107, a(th), false);
                                        if (!this.s) {
                                        }
                                    }
                                } else {
                                    i4 = i27;
                                    j3 = 0;
                                }
                                try {
                                    this.w.setDownloadCancel(j3 == 0 ? 0 : 1);
                                    int apnType = Apn.getApnType(this.h);
                                    String apnInfo = Apn.getApnInfo(this.h);
                                    if (this.x == null && this.y == -1) {
                                        this.x = apnInfo;
                                        this.y = apnType;
                                    } else if (apnType != this.y || !apnInfo.equals(this.x)) {
                                        this.w.setNetworkChange(0);
                                        this.x = apnInfo;
                                        this.y = apnType;
                                    }
                                    if (this.q >= 1) {
                                        this.u.addRequestProperty("Referer", this.i);
                                    }
                                    responseCode = this.u.getResponseCode();
                                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] responseCode=" + responseCode);
                                    this.w.setHttpCode(responseCode);
                                    if (!z && !TbsDownloader.getOverSea(this.h) && ((Apn.getApnType(this.h) != 3 || Apn.getApnType(this.h) == 0) && !QbSdk.getDownloadWithoutWifi())) {
                                        b();
                                        if (QbSdk.m != null) {
                                            QbSdk.m.onDownloadFinish(111);
                                        }
                                        TbsLog.i(TbsDownloader.LOGTAG, "Download is canceled due to NOT_WIFI error!", false);
                                    }
                                } catch (Throwable th9) {
                                    th2 = th9;
                                    str = str4;
                                    z3 = z9;
                                    i5 = i4;
                                    str2 = str6;
                                    j = downloadMaxflow;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                str = str4;
                                z3 = z9;
                                str2 = str6;
                                int i29 = i27 == 1 ? 1 : 0;
                                boolean z10 = i27 == 1 ? 1 : 0;
                                boolean z11 = i27 == 1 ? 1 : 0;
                                boolean z12 = i27 == 1 ? 1 : 0;
                                boolean z13 = i27 == 1 ? 1 : 0;
                                boolean z14 = i27 == 1 ? 1 : 0;
                                boolean z15 = i27 == 1 ? 1 : 0;
                                boolean z16 = i27 == 1 ? 1 : 0;
                                boolean z17 = i27 == 1 ? 1 : 0;
                                boolean z18 = i27 == 1 ? 1 : 0;
                                boolean z19 = i27 == 1 ? 1 : 0;
                                boolean z20 = i27 == 1 ? 1 : 0;
                                i6 = i29;
                                i25 = i27;
                                j = downloadMaxflow;
                                i27 = i25;
                                i5 = i6;
                                th = th;
                                i27 = i27;
                                i5 = i5;
                                if (th instanceof SSLHandshakeException) {
                                }
                                str3 = null;
                                th.printStackTrace();
                                j2 = 0;
                                a(0L);
                                a(107, a(th), false);
                                if (!this.s) {
                                }
                            }
                            if (this.s) {
                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-309);
                            } else {
                                str2 = 200;
                                if (responseCode != 200) {
                                    str2 = 206;
                                    if (responseCode != 206) {
                                        if (responseCode < 300 || responseCode > 307) {
                                            a(102, String.valueOf(responseCode), false);
                                            if (responseCode == 416) {
                                                if (c(true, z9)) {
                                                    try {
                                                        TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-214);
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str6, Long.valueOf(j7));
                                                            TbsDownloadConfig.getInstance(this.h).commit();
                                                        }
                                                        z3 = z9;
                                                        i27 = 1;
                                                    } catch (Throwable th11) {
                                                        th = th11;
                                                        str = str4;
                                                        z3 = z9;
                                                        str2 = str6;
                                                        j = downloadMaxflow;
                                                        i27 = 1;
                                                        th = th;
                                                        i27 = i27;
                                                        i5 = i5;
                                                        if (th instanceof SSLHandshakeException) {
                                                        }
                                                        str3 = null;
                                                        th.printStackTrace();
                                                        j2 = 0;
                                                        a(0L);
                                                        a(107, a(th), false);
                                                        if (!this.s) {
                                                        }
                                                    }
                                                } else {
                                                    e(false);
                                                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-313);
                                                    if (!z) {
                                                    }
                                                }
                                            } else if ((responseCode == 403 || responseCode == 406) && this.m == -1) {
                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-314);
                                            } else {
                                                if (responseCode != 202) {
                                                    if (this.q < this.C && responseCode == 503) {
                                                        a(Long.parseLong(this.u.getHeaderField("Retry-After")));
                                                        if (this.s) {
                                                            TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-309);
                                                            if (!z) {
                                                            }
                                                        } else {
                                                            if (!z) {
                                                                TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str6, Long.valueOf(j7));
                                                                TbsDownloadConfig.getInstance(this.h).commit();
                                                            }
                                                            i27 = i4;
                                                            i5 = i5;
                                                        }
                                                    } else if (this.q < this.C && (responseCode == 408 || responseCode == 504 || responseCode == 502 || responseCode == 408)) {
                                                        a(0L);
                                                        if (this.s) {
                                                            TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-309);
                                                            if (!z) {
                                                            }
                                                        } else {
                                                            if (!z) {
                                                                TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str6, Long.valueOf(j7));
                                                                TbsDownloadConfig.getInstance(this.h).commit();
                                                            }
                                                            i27 = i4;
                                                            i5 = i5;
                                                        }
                                                    } else if (l() > 0 || this.p || responseCode == 410) {
                                                        break;
                                                    } else {
                                                        this.p = true;
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str6, Long.valueOf(j7));
                                                            TbsDownloadConfig.getInstance(this.h).commit();
                                                        }
                                                        i27 = i4;
                                                        i5 = i5;
                                                    }
                                                }
                                                z8 = true;
                                                str5 = null;
                                                j6 = 0;
                                            }
                                        } else {
                                            String headerField = this.u.getHeaderField("Location");
                                            if (!TextUtils.isEmpty(headerField)) {
                                                this.k = headerField;
                                                this.r++;
                                                if (!z) {
                                                    TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str6, Long.valueOf(j7));
                                                    TbsDownloadConfig.getInstance(this.h).commit();
                                                }
                                                i27 = i4;
                                                i5 = i5;
                                                z8 = true;
                                                str5 = null;
                                                j6 = 0;
                                            } else {
                                                a(124, null, true);
                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-312);
                                                if (!z) {
                                                }
                                            }
                                        }
                                    }
                                }
                                this.m = this.u.getContentLength() + j3;
                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mContentLength=" + this.m);
                                this.w.setPkgSize(this.m);
                                long j8 = TbsDownloadConfig.getInstance(this.h).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0L);
                                if (j8 == 0 || this.m == j8) {
                                    try {
                                        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] begin readResponse");
                                        try {
                                            inputStream3 = this.u.getInputStream();
                                            if (inputStream3 == null) {
                                                z3 = z9;
                                                i17 = i4;
                                                str2 = str6;
                                                inputStream = null;
                                                fileOutputStream2 = null;
                                                break;
                                            }
                                            try {
                                                String contentEncoding = this.u.getContentEncoding();
                                                try {
                                                    try {
                                                        try {
                                                            if (contentEncoding != null) {
                                                                try {
                                                                    if (contentEncoding.contains("gzip")) {
                                                                        inputStream = new GZIPInputStream(inputStream3);
                                                                        byte[] bArr = new byte[8192];
                                                                        str = str4;
                                                                        fileOutputStream2 = new FileOutputStream(new File(this.l, "x5.tbs.temp"), true);
                                                                        long currentTimeMillis2 = System.currentTimeMillis();
                                                                        i20 = i4;
                                                                        str2 = str6;
                                                                        j4 = currentTimeMillis;
                                                                        long j9 = j3;
                                                                        i21 = i5;
                                                                        while (true) {
                                                                            try {
                                                                                try {
                                                                                    if (!this.s) {
                                                                                        try {
                                                                                            break;
                                                                                        } catch (IOException e5) {
                                                                                            e = e5;
                                                                                            i22 = i20;
                                                                                            z3 = z9;
                                                                                            inputStream2 = inputStream3;
                                                                                            j = downloadMaxflow;
                                                                                            fileOutputStream = fileOutputStream2;
                                                                                            i23 = i21;
                                                                                            i18 = i22;
                                                                                            i24 = i23;
                                                                                            e2 = e;
                                                                                            i27 = i18;
                                                                                            i5 = i24;
                                                                                            try {
                                                                                                e2.printStackTrace();
                                                                                                if ((e2 instanceof SocketTimeoutException) && !(e2 instanceof SocketException)) {
                                                                                                    if (!z || FileUtil.b(this.h)) {
                                                                                                        a(0L);
                                                                                                        if (k()) {
                                                                                                            i8 = 106;
                                                                                                            a2 = a(e2);
                                                                                                            z6 = false;
                                                                                                        } else {
                                                                                                            z6 = false;
                                                                                                            i8 = 104;
                                                                                                            a2 = a(e2);
                                                                                                        }
                                                                                                        a(i8, a2, z6);
                                                                                                        a(fileOutputStream);
                                                                                                        a(inputStream);
                                                                                                        a(inputStream2);
                                                                                                        i12 = i27;
                                                                                                        i11 = i5;
                                                                                                        i10 = i27;
                                                                                                        i9 = i5;
                                                                                                    } else {
                                                                                                        a(105, "freespace=" + p.a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.h).getDownloadMinFreeSpace(), true);
                                                                                                        TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-308);
                                                                                                        a(fileOutputStream);
                                                                                                        a(inputStream);
                                                                                                        a(inputStream2);
                                                                                                    }
                                                                                                }
                                                                                                this.n = 100000;
                                                                                                a(0L);
                                                                                                a(103, a(e2), false);
                                                                                                a(fileOutputStream);
                                                                                                a(inputStream);
                                                                                                a(inputStream2);
                                                                                                i12 = i27;
                                                                                                i11 = i5;
                                                                                                i10 = i27;
                                                                                                i9 = i5;
                                                                                            } catch (Throwable th12) {
                                                                                                th = th12;
                                                                                                fileOutputStream2 = fileOutputStream;
                                                                                                boolean z21 = i27 == 1 ? 1 : 0;
                                                                                                boolean z22 = i27 == 1 ? 1 : 0;
                                                                                                boolean z23 = i27 == 1 ? 1 : 0;
                                                                                                boolean z24 = i27 == 1 ? 1 : 0;
                                                                                                boolean z25 = i27 == 1 ? 1 : 0;
                                                                                                boolean z26 = i27 == 1 ? 1 : 0;
                                                                                                boolean z27 = i27 == 1 ? 1 : 0;
                                                                                                boolean z28 = i27 == 1 ? 1 : 0;
                                                                                                boolean z29 = i27 == 1 ? 1 : 0;
                                                                                                boolean z30 = i27 == 1 ? 1 : 0;
                                                                                                boolean z31 = i27 == 1 ? 1 : 0;
                                                                                                boolean z32 = i27 == 1 ? 1 : 0;
                                                                                                boolean z33 = i27 == 1 ? 1 : 0;
                                                                                                boolean z34 = i27 == 1 ? 1 : 0;
                                                                                                inputStream3 = inputStream2;
                                                                                                a(fileOutputStream2);
                                                                                                a(inputStream);
                                                                                                a(inputStream3);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        i19 = i20;
                                                                                        try {
                                                                                            int read = inputStream.read(bArr, 0, 8192);
                                                                                            if (read <= 0) {
                                                                                                try {
                                                                                                    break;
                                                                                                } catch (IOException e6) {
                                                                                                    e2 = e6;
                                                                                                    z3 = z9;
                                                                                                    inputStream2 = inputStream3;
                                                                                                    j = downloadMaxflow;
                                                                                                    fileOutputStream = fileOutputStream2;
                                                                                                    int i30 = i19;
                                                                                                    i27 = i30;
                                                                                                    i5 = i19;
                                                                                                    e2.printStackTrace();
                                                                                                    if (e2 instanceof SocketTimeoutException) {
                                                                                                    }
                                                                                                    this.n = 100000;
                                                                                                    a(0L);
                                                                                                    a(103, a(e2), false);
                                                                                                    a(fileOutputStream);
                                                                                                    a(inputStream);
                                                                                                    a(inputStream2);
                                                                                                    i12 = i27;
                                                                                                    i11 = i5;
                                                                                                    i10 = i27;
                                                                                                    i9 = i5;
                                                                                                } catch (Throwable th13) {
                                                                                                    th = th13;
                                                                                                }
                                                                                            } else {
                                                                                                fileOutputStream2.write(bArr, 0, read);
                                                                                                fileOutputStream2.flush();
                                                                                                z3 = z9;
                                                                                                if (!z) {
                                                                                                    long j10 = j7 + read;
                                                                                                    if (j10 >= downloadMaxflow) {
                                                                                                        try {
                                                                                                            break;
                                                                                                        } catch (IOException e7) {
                                                                                                            e = e7;
                                                                                                            j7 = j10;
                                                                                                            inputStream2 = inputStream3;
                                                                                                            j = downloadMaxflow;
                                                                                                            fileOutputStream = fileOutputStream2;
                                                                                                            i22 = i19;
                                                                                                            i23 = i19;
                                                                                                            i18 = i22;
                                                                                                            i24 = i23;
                                                                                                            e2 = e;
                                                                                                            i27 = i18;
                                                                                                            i5 = i24;
                                                                                                            e2.printStackTrace();
                                                                                                            if (e2 instanceof SocketTimeoutException) {
                                                                                                            }
                                                                                                            this.n = 100000;
                                                                                                            a(0L);
                                                                                                            a(103, a(e2), false);
                                                                                                            a(fileOutputStream);
                                                                                                            a(inputStream);
                                                                                                            a(inputStream2);
                                                                                                            i12 = i27;
                                                                                                            i11 = i5;
                                                                                                            i10 = i27;
                                                                                                            i9 = i5;
                                                                                                        } catch (Throwable th14) {
                                                                                                            th = th14;
                                                                                                            th = th;
                                                                                                            a(fileOutputStream2);
                                                                                                            a(inputStream);
                                                                                                            a(inputStream3);
                                                                                                            throw th;
                                                                                                        }
                                                                                                    } else {
                                                                                                        j7 = j10;
                                                                                                        try {
                                                                                                            if (!FileUtil.b(this.h)) {
                                                                                                                TbsLog.i(TbsDownloader.LOGTAG, "DownloadEnd FreeSpace too small ", true);
                                                                                                                a(105, "freespace=" + p.a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.h).getDownloadMinFreeSpace(), true);
                                                                                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-308);
                                                                                                                break;
                                                                                                            }
                                                                                                        } catch (IOException e8) {
                                                                                                            e2 = e8;
                                                                                                            inputStream2 = inputStream3;
                                                                                                            j = downloadMaxflow;
                                                                                                            fileOutputStream = fileOutputStream2;
                                                                                                            int i302 = i19;
                                                                                                            i27 = i302;
                                                                                                            i5 = i19;
                                                                                                            e2.printStackTrace();
                                                                                                            if (e2 instanceof SocketTimeoutException) {
                                                                                                            }
                                                                                                            this.n = 100000;
                                                                                                            a(0L);
                                                                                                            a(103, a(e2), false);
                                                                                                            a(fileOutputStream);
                                                                                                            a(inputStream);
                                                                                                            a(inputStream2);
                                                                                                            i12 = i27;
                                                                                                            i11 = i5;
                                                                                                            i10 = i27;
                                                                                                            i9 = i5;
                                                                                                        } catch (Throwable th15) {
                                                                                                            th = th15;
                                                                                                            a(fileOutputStream2);
                                                                                                            a(inputStream);
                                                                                                            a(inputStream3);
                                                                                                            throw th;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                long j11 = read;
                                                                                                try {
                                                                                                    long a3 = a(j4, j11);
                                                                                                    long currentTimeMillis3 = System.currentTimeMillis();
                                                                                                    long j12 = j3 + j11;
                                                                                                    if (currentTimeMillis3 - currentTimeMillis2 > 1000) {
                                                                                                        StringBuilder sb3 = new StringBuilder();
                                                                                                        j5 = a3;
                                                                                                        sb3.append("#2 STEP 1/2 begin downloading...current/total=");
                                                                                                        sb3.append(j12);
                                                                                                        sb3.append("/");
                                                                                                        sb3.append(this.m);
                                                                                                        TbsLog.i(TbsDownloader.LOGTAG, sb3.toString(), true);
                                                                                                        if (QbSdk.m != null) {
                                                                                                            j = downloadMaxflow;
                                                                                                            try {
                                                                                                                QbSdk.m.onDownloadProgress((int) ((j12 / this.m) * 100.0d));
                                                                                                            } catch (IOException e9) {
                                                                                                                e2 = e9;
                                                                                                                inputStream2 = inputStream3;
                                                                                                                fileOutputStream = fileOutputStream2;
                                                                                                                int i3022 = i19;
                                                                                                                i27 = i3022;
                                                                                                                i5 = i19;
                                                                                                                e2.printStackTrace();
                                                                                                                if (e2 instanceof SocketTimeoutException) {
                                                                                                                    if (!z) {
                                                                                                                    }
                                                                                                                    a(0L);
                                                                                                                    if (k()) {
                                                                                                                    }
                                                                                                                    a(i8, a2, z6);
                                                                                                                    a(fileOutputStream);
                                                                                                                    a(inputStream);
                                                                                                                    a(inputStream2);
                                                                                                                    i12 = i27;
                                                                                                                    i11 = i5;
                                                                                                                    i10 = i27;
                                                                                                                    i9 = i5;
                                                                                                                }
                                                                                                                this.n = 100000;
                                                                                                                a(0L);
                                                                                                                a(103, a(e2), false);
                                                                                                                a(fileOutputStream);
                                                                                                                a(inputStream);
                                                                                                                a(inputStream2);
                                                                                                                i12 = i27;
                                                                                                                i11 = i5;
                                                                                                                i10 = i27;
                                                                                                                i9 = i5;
                                                                                                            } catch (Throwable th16) {
                                                                                                                th = th16;
                                                                                                                a(fileOutputStream2);
                                                                                                                a(inputStream);
                                                                                                                a(inputStream3);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        } else {
                                                                                                            j = downloadMaxflow;
                                                                                                        }
                                                                                                        if (!z && j12 - j9 > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                                                                                                            try {
                                                                                                                if (!TbsDownloader.getOverSea(this.h) && ((Apn.getApnType(this.h) != 3 || Apn.getApnType(this.h) == 0) && !QbSdk.getDownloadWithoutWifi())) {
                                                                                                                    break;
                                                                                                                }
                                                                                                                j9 = j12;
                                                                                                            } catch (IOException e10) {
                                                                                                                e4 = e10;
                                                                                                                e2 = e4;
                                                                                                                inputStream2 = inputStream3;
                                                                                                                fileOutputStream = fileOutputStream2;
                                                                                                                i27 = i19;
                                                                                                                i5 = i19;
                                                                                                                e2.printStackTrace();
                                                                                                                if (e2 instanceof SocketTimeoutException) {
                                                                                                                }
                                                                                                                this.n = 100000;
                                                                                                                a(0L);
                                                                                                                a(103, a(e2), false);
                                                                                                                a(fileOutputStream);
                                                                                                                a(inputStream);
                                                                                                                a(inputStream2);
                                                                                                                i12 = i27;
                                                                                                                i11 = i5;
                                                                                                                i10 = i27;
                                                                                                                i9 = i5;
                                                                                                            } catch (Throwable th17) {
                                                                                                                th = th17;
                                                                                                                th = th;
                                                                                                                a(fileOutputStream2);
                                                                                                                a(inputStream);
                                                                                                                a(inputStream3);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        }
                                                                                                        currentTimeMillis2 = currentTimeMillis3;
                                                                                                    } else {
                                                                                                        j5 = a3;
                                                                                                        j = downloadMaxflow;
                                                                                                    }
                                                                                                    j4 = j5;
                                                                                                    downloadMaxflow = j;
                                                                                                    j3 = j12;
                                                                                                    i20 = i19;
                                                                                                    z9 = z3;
                                                                                                    i21 = i19;
                                                                                                } catch (IOException e11) {
                                                                                                    e4 = e11;
                                                                                                    j = downloadMaxflow;
                                                                                                    e2 = e4;
                                                                                                    inputStream2 = inputStream3;
                                                                                                    fileOutputStream = fileOutputStream2;
                                                                                                    i27 = i19;
                                                                                                    i5 = i19;
                                                                                                    e2.printStackTrace();
                                                                                                    if (e2 instanceof SocketTimeoutException) {
                                                                                                    }
                                                                                                    this.n = 100000;
                                                                                                    a(0L);
                                                                                                    a(103, a(e2), false);
                                                                                                    a(fileOutputStream);
                                                                                                    a(inputStream);
                                                                                                    a(inputStream2);
                                                                                                    i12 = i27;
                                                                                                    i11 = i5;
                                                                                                    i10 = i27;
                                                                                                    i9 = i5;
                                                                                                } catch (Throwable th18) {
                                                                                                    th = th18;
                                                                                                    th = th;
                                                                                                    a(fileOutputStream2);
                                                                                                    a(inputStream);
                                                                                                    a(inputStream3);
                                                                                                    throw th;
                                                                                                }
                                                                                            }
                                                                                        } catch (IOException e12) {
                                                                                            e4 = e12;
                                                                                            z3 = z9;
                                                                                            j = downloadMaxflow;
                                                                                            e2 = e4;
                                                                                            inputStream2 = inputStream3;
                                                                                            fileOutputStream = fileOutputStream2;
                                                                                            i27 = i19;
                                                                                            i5 = i19;
                                                                                            e2.printStackTrace();
                                                                                            if (e2 instanceof SocketTimeoutException) {
                                                                                            }
                                                                                            this.n = 100000;
                                                                                            a(0L);
                                                                                            a(103, a(e2), false);
                                                                                            a(fileOutputStream);
                                                                                            a(inputStream);
                                                                                            a(inputStream2);
                                                                                            i12 = i27;
                                                                                            i11 = i5;
                                                                                            i10 = i27;
                                                                                            i9 = i5;
                                                                                        } catch (Throwable th19) {
                                                                                            th = th19;
                                                                                            th = th;
                                                                                            a(fileOutputStream2);
                                                                                            a(inputStream);
                                                                                            a(inputStream3);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th20) {
                                                                                    th = th20;
                                                                                }
                                                                            } catch (IOException e13) {
                                                                                e4 = e13;
                                                                                i19 = i20;
                                                                            }
                                                                        }
                                                                        if (z7) {
                                                                            int i31 = i27 == 1 ? 1 : 0;
                                                                            boolean z35 = i27 == 1 ? 1 : 0;
                                                                            boolean z36 = i27 == 1 ? 1 : 0;
                                                                            boolean z37 = i27 == 1 ? 1 : 0;
                                                                            boolean z38 = i27 == 1 ? 1 : 0;
                                                                            boolean z39 = i27 == 1 ? 1 : 0;
                                                                            i17 = i31;
                                                                            break;
                                                                        }
                                                                        try {
                                                                            a(fileOutputStream2);
                                                                            a(inputStream);
                                                                            a(inputStream3);
                                                                            i12 = i27;
                                                                            i11 = i5;
                                                                            i10 = i27;
                                                                            i9 = i5;
                                                                        } catch (Throwable th21) {
                                                                            th = th21;
                                                                            th = th;
                                                                            i27 = i27;
                                                                            i5 = i5;
                                                                            if ((th instanceof SSLHandshakeException) || z || this.f1836b == null || !b(false)) {
                                                                                str3 = null;
                                                                                th.printStackTrace();
                                                                                j2 = 0;
                                                                                a(0L);
                                                                                a(107, a(th), false);
                                                                                if (!this.s) {
                                                                                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-309);
                                                                                } else {
                                                                                    z5 = z3;
                                                                                }
                                                                            } else {
                                                                                TbsLog.e(TbsDownloader.LOGTAG, "[startdownload]url:" + this.k + " download exception：" + th.toString());
                                                                                str3 = null;
                                                                                a(125, null, true);
                                                                                z5 = z3;
                                                                                j2 = 0;
                                                                            }
                                                                            TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-316);
                                                                            if (!z) {
                                                                                TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str2, Long.valueOf(j7));
                                                                                TbsDownloadConfig.getInstance(this.h).commit();
                                                                            }
                                                                            str5 = str3;
                                                                            j6 = j2;
                                                                            str6 = str2;
                                                                            downloadMaxflow = j;
                                                                            z8 = true;
                                                                            z9 = z5;
                                                                            str4 = str;
                                                                        }
                                                                    }
                                                                } catch (IOException e14) {
                                                                    e = e14;
                                                                    str = str4;
                                                                    z3 = z9;
                                                                    i18 = i4;
                                                                    str2 = str6;
                                                                    inputStream2 = inputStream3;
                                                                    j = downloadMaxflow;
                                                                    inputStream = null;
                                                                    fileOutputStream = null;
                                                                    i24 = i5;
                                                                    e2 = e;
                                                                    i27 = i18;
                                                                    i5 = i24;
                                                                    e2.printStackTrace();
                                                                    if (e2 instanceof SocketTimeoutException) {
                                                                    }
                                                                    this.n = 100000;
                                                                    a(0L);
                                                                    a(103, a(e2), false);
                                                                    a(fileOutputStream);
                                                                    a(inputStream);
                                                                    a(inputStream2);
                                                                    i12 = i27;
                                                                    i11 = i5;
                                                                    i10 = i27;
                                                                    i9 = i5;
                                                                } catch (Throwable th22) {
                                                                    th = th22;
                                                                    inputStream = null;
                                                                    fileOutputStream2 = null;
                                                                    th = th;
                                                                    a(fileOutputStream2);
                                                                    a(inputStream);
                                                                    a(inputStream3);
                                                                    throw th;
                                                                }
                                                            }
                                                            long currentTimeMillis22 = System.currentTimeMillis();
                                                            i20 = i4;
                                                            str2 = str6;
                                                            j4 = currentTimeMillis;
                                                            long j92 = j3;
                                                            i21 = i5;
                                                            while (true) {
                                                                if (!this.s) {
                                                                }
                                                                j4 = j5;
                                                                downloadMaxflow = j;
                                                                j3 = j12;
                                                                i20 = i19;
                                                                z9 = z3;
                                                                i21 = i19;
                                                            }
                                                            if (z7) {
                                                            }
                                                        } catch (IOException e15) {
                                                            e4 = e15;
                                                            z3 = z9;
                                                            i19 = i4;
                                                            str2 = str6;
                                                        } catch (Throwable th23) {
                                                            th = th23;
                                                        }
                                                        fileOutputStream2 = new FileOutputStream(new File(this.l, "x5.tbs.temp"), true);
                                                    } catch (IOException e16) {
                                                        e3 = e16;
                                                        z3 = z9;
                                                        int i32 = i4;
                                                        str2 = str6;
                                                        j = downloadMaxflow;
                                                        e2 = e3;
                                                        inputStream2 = inputStream3;
                                                        i14 = i32;
                                                        i13 = i32;
                                                        fileOutputStream = null;
                                                        i27 = i14;
                                                        i5 = i13;
                                                        e2.printStackTrace();
                                                        if (e2 instanceof SocketTimeoutException) {
                                                        }
                                                        this.n = 100000;
                                                        a(0L);
                                                        a(103, a(e2), false);
                                                        a(fileOutputStream);
                                                        a(inputStream);
                                                        a(inputStream2);
                                                        i12 = i27;
                                                        i11 = i5;
                                                        i10 = i27;
                                                        i9 = i5;
                                                    } catch (Throwable th24) {
                                                        th3 = th24;
                                                        th = th3;
                                                        fileOutputStream2 = null;
                                                        a(fileOutputStream2);
                                                        a(inputStream);
                                                        a(inputStream3);
                                                        throw th;
                                                    }
                                                    byte[] bArr2 = new byte[8192];
                                                    str = str4;
                                                } catch (IOException e17) {
                                                    e3 = e17;
                                                    str = str4;
                                                } catch (Throwable th25) {
                                                    th3 = th25;
                                                }
                                                inputStream = (contentEncoding == null || !contentEncoding.contains("deflate")) ? inputStream3 : new InflaterInputStream(inputStream3, new Inflater(true));
                                            } catch (IOException e18) {
                                                e2 = e18;
                                                str = str4;
                                                z3 = z9;
                                                int i33 = i4;
                                                str2 = str6;
                                                j = downloadMaxflow;
                                                inputStream2 = inputStream3;
                                                i16 = i33;
                                                i15 = i33;
                                                inputStream = null;
                                                i14 = i16;
                                                i13 = i15;
                                                fileOutputStream = null;
                                                i27 = i14;
                                                i5 = i13;
                                                e2.printStackTrace();
                                                if (e2 instanceof SocketTimeoutException) {
                                                }
                                                this.n = 100000;
                                                a(0L);
                                                a(103, a(e2), false);
                                                a(fileOutputStream);
                                                a(inputStream);
                                                a(inputStream2);
                                                i12 = i27;
                                                i11 = i5;
                                                i10 = i27;
                                                i9 = i5;
                                            } catch (Throwable th26) {
                                                th = th26;
                                                inputStream = null;
                                            }
                                        } catch (IOException e19) {
                                            e2 = e19;
                                            str = str4;
                                            z3 = z9;
                                            int i34 = i4;
                                            str2 = str6;
                                            j = downloadMaxflow;
                                            i16 = i34;
                                            inputStream2 = null;
                                            i15 = i34;
                                        } catch (Throwable th27) {
                                            th = th27;
                                            inputStream = null;
                                            inputStream3 = null;
                                        }
                                    } catch (Throwable th28) {
                                        th2 = th28;
                                        th = th2;
                                        i27 = i5;
                                        i5 = i5;
                                        if (th instanceof SSLHandshakeException) {
                                        }
                                        str3 = null;
                                        th.printStackTrace();
                                        j2 = 0;
                                        a(0L);
                                        a(107, a(th), false);
                                        if (!this.s) {
                                        }
                                    }
                                } else {
                                    TbsLog.i(TbsDownloader.LOGTAG, "DownloadBegin tbsApkFileSize=" + j8 + "  but contentLength=" + this.m, true);
                                    if (z || (!o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.h)))) {
                                        break;
                                    } else if (this.f1836b == null || !b(false)) {
                                        break;
                                    } else {
                                        if (!z) {
                                            TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str6, Long.valueOf(j7));
                                            TbsDownloadConfig.getInstance(this.h).commit();
                                        }
                                        i27 = i4;
                                        i5 = i5;
                                        z8 = true;
                                        str5 = null;
                                        j6 = 0;
                                    }
                                }
                            }
                        }
                    }
                    if (!this.s) {
                        int i35 = i27;
                        if (this.t) {
                            if (this.f1836b == null && i27 == 0) {
                                z4 = z3;
                                i3 = c(true, z4);
                            } else {
                                z4 = z3;
                                i3 = i27;
                            }
                            TbsLogReport.TbsLogInfo tbsLogInfo = this.w;
                            int i36 = i3 == 1 ? 1 : 0;
                            int i37 = i3 == 1 ? 1 : 0;
                            int i38 = i3 == 1 ? 1 : 0;
                            int i39 = i3 == 1 ? 1 : 0;
                            int i40 = i3 == 1 ? 1 : 0;
                            int i41 = i3 == 1 ? 1 : 0;
                            int i42 = i3 == 1 ? 1 : 0;
                            int i43 = i3 == 1 ? 1 : 0;
                            int i44 = i3 == 1 ? 1 : 0;
                            int i45 = i3 == 1 ? 1 : 0;
                            int i46 = i3 == 1 ? 1 : 0;
                            int i47 = i3 == 1 ? 1 : 0;
                            int i48 = i3 == 1 ? 1 : 0;
                            int i49 = i3 == 1 ? 1 : 0;
                            int i50 = i3 == 1 ? 1 : 0;
                            int i51 = i3 == 1 ? 1 : 0;
                            int i52 = i3 == 1 ? 1 : 0;
                            int i53 = i3 == 1 ? 1 : 0;
                            int i54 = i3 == 1 ? 1 : 0;
                            int i55 = i3 == 1 ? 1 : 0;
                            int i56 = i3 == 1 ? 1 : 0;
                            int i57 = i3 == 1 ? 1 : 0;
                            int i58 = i3 == 1 ? 1 : 0;
                            int i59 = i3 == 1 ? 1 : 0;
                            int i60 = i3 == 1 ? 1 : 0;
                            int i61 = i3 == 1 ? 1 : 0;
                            int i62 = i3 == 1 ? 1 : 0;
                            int i63 = i3 == 1 ? 1 : 0;
                            int i64 = i3 == 1 ? 1 : 0;
                            int i65 = i3 == 1 ? 1 : 0;
                            int i66 = i3 == 1 ? 1 : 0;
                            int i67 = i3 == 1 ? 1 : 0;
                            int i68 = i3 == 1 ? 1 : 0;
                            tbsLogInfo.setUnpkgFlag(i36);
                            this.w.setPatchUpdateFlag(!z4 ? i3 != 0 ? 1 : 2 : 0);
                            if (i3 != 0) {
                                d(true);
                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-317);
                                a(100, "success", true);
                                i35 = i3;
                            } else {
                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-318);
                                i2 = 0;
                                e(false);
                                i = i3;
                                TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(this.h);
                                if (i == 0) {
                                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, Integer.valueOf(tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, i2) + 1));
                                } else {
                                    int i69 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, i2) + 1;
                                    tbsDownloadConfig.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, Integer.valueOf(i69));
                                    if (i69 == tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
                                        this.w.setDownloadCancel(2);
                                    }
                                }
                                tbsDownloadConfig.commit();
                                this.w.setDownFinalFlag(i);
                            }
                        }
                        i2 = 0;
                        i = i35;
                        TbsDownloadConfig tbsDownloadConfig2 = TbsDownloadConfig.getInstance(this.h);
                        if (i == 0) {
                        }
                        tbsDownloadConfig2.commit();
                        this.w.setDownFinalFlag(i);
                    }
                    h();
                } else {
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] WIFI Unavailable");
                    QbSdk.m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-304);
                }
            } else {
                TbsDownloader.f1709a = false;
            }
        } else {
            TbsDownloader.f1709a = false;
            TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-322);
        }
    }

    public boolean b(boolean z) {
        String[] strArr;
        int i;
        if ((z && !o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.h))) || (strArr = this.f1836b) == null || (i = this.c) < 0 || i >= strArr.length) {
            return false;
        }
        this.c = i + 1;
        this.k = strArr[i];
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
        File a2 = a(this.h);
        if (z) {
            if (a2 == null) {
                return 0;
            }
            return a.a(this.h, new File(a2, TbsDownloader.getBackupFileName(true)));
        } else if (a2 == null) {
            return 0;
        } else {
            Context context = this.h;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        TbsLog.i(TbsDownloader.LOGTAG, "pauseDownload,isPause=" + this.d + "isDownloading=" + TbsDownloader.isDownloading());
        if (!this.d && TbsDownloader.isDownloading()) {
            b();
            this.d = true;
            this.z = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        TbsLog.i(TbsDownloader.LOGTAG, "resumeDownload,isPause=" + this.d + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.d && TbsDownloader.isDownloading()) {
            this.d = false;
            a(false);
        }
    }
}
