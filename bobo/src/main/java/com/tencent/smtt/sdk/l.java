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
import com.amazonaws.http.HttpHeader;
import com.amazonaws.services.s3.internal.Constants;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.facebook.react.animated.InterpolationAnimatedNode;
import com.google.android.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.microsoft.appcenter.http.DefaultHttpClient;
import com.slzhibo.library.utils.DateUtils;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.a;
import com.tencent.smtt.utils.b;
import com.tencent.smtt.utils.p;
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
import org.objectweb.asm.Opcodes;

/* access modifiers changed from: package-private */
public class l {
    private static int e = 5;
    private static int f = 1;
    private static final String[] g = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};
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
    private int o = 20000;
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

    public l(Context context) throws NullPointerException {
        this.h = context.getApplicationContext();
        this.w = TbsLogReport.getInstance(this.h).tbsLogInfo();
        this.B = new HashSet();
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

    private long a(long j2, long j3) {
        long currentTimeMillis = System.currentTimeMillis();
        this.w.setDownConsumeTime(currentTimeMillis - j2);
        this.w.setDownloadSize(j3);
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

    private static File a(Context context, int i2) {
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
        } catch (Exception e2) {
            e2.printStackTrace();
        } catch (Error e3) {
            e3.printStackTrace();
        }
        return "";
    }

    private void a(int i2, String str, boolean z2) {
        if (z2 || this.q > this.C) {
            this.w.setErrorCode(i2);
            this.w.setFailDetail(str);
        }
    }

    private void a(long j2) {
        this.q++;
        if (j2 <= 0) {
            try {
                j2 = n();
            } catch (Exception unused) {
                return;
            }
        }
        Thread.sleep(j2);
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
                                boolean contains = file2.getName().contains("tbs.org");
                                boolean contains2 = file2.getName().contains("x5.tbs.decouple");
                                if (contains2 || contains) {
                                    File[] listFiles = a2.listFiles();
                                    Pattern compile = Pattern.compile(a.a(contains2) + "(.*)");
                                    for (File file3 : listFiles) {
                                        if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                            file3.delete();
                                        }
                                    }
                                    File file4 = new File(a2, a.a(contains2) + "." + TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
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
        this.u.setRequestProperty("User-Agent", TbsDownloader.b(this.h));
        this.u.setRequestProperty("Accept-Encoding", InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY);
        this.u.setRequestMethod(DefaultHttpClient.METHOD_GET);
        this.u.setInstanceFollowRedirects(false);
        this.u.setConnectTimeout(this.o);
        this.u.setReadTimeout(this.n);
    }

    private boolean a(File file) {
        int i2 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        if (i2 == 0) {
            i2 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        }
        return a.a(this.h, file, 0, i2);
    }

    @TargetApi(8)
    static File b(Context context) {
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
            File a2 = a(this.h);
            if (a2 == null) {
                return false;
            }
            File file2 = new File(a2, TbsDownloader.getOverSea(this.h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
            file.delete();
            FileUtil.b(file2, file);
            if (a.a(this.h, file, 0, i2)) {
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
            File s2 = o.s(context);
            new File(s2, "x5.tbs").delete();
            new File(s2, "x5.tbs.temp").delete();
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

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0085, code lost:
        if (r10 != r8) goto L_0x0087;
     */
    private boolean c(boolean z2, boolean z3) {
        boolean z4;
        int i2;
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z2);
        File file = new File(this.l, !z2 ? "x5.tbs" : "x5.tbs.temp");
        if (!file.exists()) {
            return false;
        }
        Exception exc = null;
        String string = TbsDownloadConfig.getInstance(this.h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, null);
        String a2 = a.a(file);
        if (string == null || !string.equals(a2)) {
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z2 + " md5 failed");
            if (z2) {
                this.w.setCheckErrorDetail("fileMd5 not match");
            }
            return false;
        }
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] md5(" + a2 + ") successful!");
        long j2 = 0;
        if (z2) {
            long j3 = TbsDownloadConfig.getInstance(this.h).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0);
            if (file.exists()) {
                if (j3 > 0) {
                    j2 = file.length();
                }
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z2 + " filelength failed");
            TbsLogReport.TbsLogInfo tbsLogInfo = this.w;
            tbsLogInfo.setCheckErrorDetail("fileLength:" + j2 + ",contentLength:" + j3);
            return false;
        }
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] length(" + j2 + ") successful!");
        int i3 = -1;
        if (!z3 || z2 || (i2 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)) == (i3 = a.a(this.h, file))) {
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] tbsApkVersionCode(" + i3 + ") successful!");
            if (z3 && !z2) {
                String a3 = b.a(this.h, false, file);
                if (!"3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a".equals(a3)) {
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z2 + " signature failed");
                    if (z2) {
                        TbsLogReport.TbsLogInfo tbsLogInfo2 = this.w;
                        StringBuilder sb = new StringBuilder();
                        sb.append("signature:");
                        sb.append(a3 == null ? Constants.NULL_VERSION_ID : Integer.valueOf(a3.length()));
                        tbsLogInfo2.setCheckErrorDetail(sb.toString());
                    }
                    return false;
                }
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] signature successful!");
            if (z2) {
                try {
                    z4 = file.renameTo(new File(this.l, "x5.tbs"));
                } catch (Exception e2) {
                    exc = e2;
                    z4 = false;
                }
                if (!z4) {
                    a(109, a(exc), true);
                    return false;
                }
            } else {
                z4 = false;
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] rename(" + z4 + ") successful!");
            return true;
        }
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z2 + " versionCode failed");
        if (z2) {
            TbsLogReport.TbsLogInfo tbsLogInfo3 = this.w;
            tbsLogInfo3.setCheckErrorDetail("fileVersion:" + i3 + ",configVersion:" + i2);
        }
        return false;
    }

    private void d(boolean z2) {
        Bundle a2;
        p.a(this.h);
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(this.h);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -123);
        instance.commit();
        QbSdk.m.onDownloadFinish(z2 ? 100 : 120);
        int i2 = instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean a3 = TbsDownloader.a(this.h);
        if (i2 == 5) {
            a2 = a(i2, a3);
            if (a2 == null) {
                return;
            }
        } else if (i2 == 3 || i2 > 10000) {
            File a4 = a(this.h);
            if (a4 != null) {
                a2 = a(i2, a4, a3);
            } else {
                c();
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                instance.commit();
                return;
            }
        } else {
            o.a().a(this.h, new File(this.l, "x5.tbs").getAbsolutePath(), instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            a(new File(this.l, "x5.tbs"), this.h);
            return;
        }
        o.a().b(this.h, a2);
    }

    private boolean e(boolean z2) {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.deleteFile] isApk=" + z2);
        File file = z2 ? new File(this.l, "x5.tbs") : new File(this.l, "x5.tbs.temp");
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
        int i2 = this.w.a;
        if (!this.s && this.z) {
            this.w.setEventTime(System.currentTimeMillis());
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
            if ((this.w.a == 0 || this.w.a == 107) && this.w.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.h) || !m())) {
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
            if (i2 != 100) {
                QbSdk.m.onDownloadFinish(i2);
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
            File i2 = i();
            if (i2 != null && i2.exists()) {
                FileUtil.b(i2);
                File[] listFiles = i2.getParentFile().listFiles();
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
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.tencent.smtt.sdk.l] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.Reader, java.io.InputStreamReader] */
    /* JADX WARNING: Unknown variable types count: 1 */
    private boolean m() {
        BufferedReader bufferedReader;
        Throwable th;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        InputStream inputStream4;
        Throwable th2;
        boolean z2 = false;
        InputStream inputStream5 = null;
        try {
            inputStream = Runtime.getRuntime().exec("ping " + "www.qq.com").getInputStream();
            try {
                ?? inputStreamReader = new InputStreamReader(inputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    int i2 = 0;
                    while (true) {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                if (!readLine.contains("TTL") && !readLine.contains("ttl")) {
                                    i2++;
                                    if (i2 >= 5) {
                                        break;
                                    }
                                } else {
                                    z2 = true;
                                }
                            } else {
                                break;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream2 = inputStreamReader;
                            inputStream5 = inputStream2;
                            a(inputStream);
                            a(inputStream5);
                            a(bufferedReader);
                            throw th;
                        }
                    }
                    z2 = true;
                    a(inputStream);
                    inputStream3 = inputStreamReader;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedReader = null;
                    inputStream2 = inputStreamReader;
                    inputStream5 = inputStream2;
                    a(inputStream);
                    a(inputStream5);
                    a(bufferedReader);
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedReader = null;
                a(inputStream);
                a(inputStream5);
                a(bufferedReader);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            inputStream = null;
            bufferedReader = null;
            a(inputStream);
            a(inputStream5);
            a(bufferedReader);
            throw th;
        }
        a(inputStream3);
        a(bufferedReader);
        return z2;
    }

    private long n() {
        int i2 = this.q;
        return (i2 == 1 || i2 == 2) ? ((long) this.q) * 20000 : (i2 == 3 || i2 == 4) ? 100000 : 200000;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0098 A[SYNTHETIC, Splitter:B:29:0x0098] */
    private boolean o() {
        String str;
        Throwable th;
        Throwable th2;
        boolean z2 = false;
        boolean z3 = Apn.getApnType(this.h) == 3;
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi=" + z3);
        HttpURLConnection httpURLConnection = null;
        if (z3) {
            str = Apn.getWifiSSID(this.h);
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] localBSSID=" + str);
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL("https://pms.mb.qq.com/rsp204").openConnection();
                try {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    httpURLConnection2.setConnectTimeout(10000);
                    httpURLConnection2.setReadTimeout(10000);
                    httpURLConnection2.setUseCaches(false);
                    httpURLConnection2.getInputStream();
                    int responseCode = httpURLConnection2.getResponseCode();
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode=" + responseCode);
                    if (responseCode == 204) {
                        z2 = true;
                    }
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th2 = th4;
                th2.printStackTrace();
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                this.B.add(str);
                p();
                this.A.sendMessageDelayed(this.A.obtainMessage(Opcodes.FCMPG, str), 120000);
                this.B.remove(str);
                return z2;
            }
        } else {
            str = null;
        }
        if (!z2 && !TextUtils.isEmpty(str) && !this.B.contains(str)) {
            this.B.add(str);
            p();
            this.A.sendMessageDelayed(this.A.obtainMessage(Opcodes.FCMPG, str), 120000);
        }
        if (z2 && this.B.contains(str)) {
            this.B.remove(str);
        }
        return z2;
    }

    private void p() {
        if (this.A == null) {
            this.A = new Handler(n.a().getLooper()) {
                /* class com.tencent.smtt.sdk.l.AnonymousClass1 */

                public void handleMessage(Message message) {
                    if (message.what == 150) {
                        l.this.o();
                    }
                }
            };
        }
    }

    public Bundle a(int i2, File file, boolean z2) {
        File file2;
        if (z2) {
            file2 = new File(file, TbsDownloader.getBackupFileName(true));
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
        }
        int a2 = a.a(this.h, file2);
        File file3 = new File(this.l, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i3 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i2);
        bundle.putInt("old_core_ver", a2);
        bundle.putInt("new_core_ver", i3);
        bundle.putString("old_apk_location", file2.getAbsolutePath());
        bundle.putString("new_apk_location", absolutePath);
        bundle.putString("diff_file_location", absolutePath);
        return bundle;
    }

    public Bundle a(int i2, boolean z2) {
        int i3;
        File file;
        o oVar;
        int i4;
        Context context;
        if (z2) {
            file = o.a().p(this.h);
            i3 = o.a().h(this.h);
        } else {
            file = o.a().q(this.h);
            i3 = o.a().i(this.h);
        }
        File file2 = new File(this.l, "x5.tbs");
        String absolutePath = file2.exists() ? file2.getAbsolutePath() : null;
        if (absolutePath == null) {
            return null;
        }
        int i5 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        if (z2) {
            oVar = o.a();
            context = this.h;
            i4 = 6;
        } else {
            oVar = o.a();
            context = this.h;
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
        String a2 = FileUtil.a(this.h, 7);
        File file3 = new File(a2);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        bundle.putString("backup_apk", new File(a2, i5 + ".tbs").getAbsolutePath());
        return bundle;
    }

    public void a(int i2) {
        if (o.a().t(this.h)) {
            o.a().b();
            try {
                File file = new File(this.l, "x5.tbs");
                int a2 = a.a(this.h, file);
                if (-1 == a2 || (i2 > 0 && i2 == a2)) {
                    FileUtil.b(file);
                }
            } catch (Exception unused) {
            }
        }
    }

    public void a(boolean z2) {
        b(z2, false);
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
            if (!a.a(this.h, file, 0, TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1))) {
                return false;
            }
            TbsLog.i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #3");
            return o.a().e(this.h);
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean a(boolean z2, boolean z3) {
        String str;
        boolean z4;
        File i2;
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        if (Build.VERSION.SDK_INT == 23) {
            return false;
        }
        int i3 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        int i4 = o.a().i(this.h);
        if (i3 == 0) {
            i3 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            str = "by default key";
        } else {
            str = "by new key";
        }
        this.a = str;
        if (!(i3 == 0 || i3 == i4)) {
            if (z3) {
                File a2 = TbsDownloader.a(i3);
                if (a2 != null && a2.exists()) {
                    File file = new File(FileUtil.a(this.h, 4), TbsDownloader.getOverSea(this.h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                    try {
                        if (TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1) {
                            FileUtil.b(a2, file);
                            z4 = true;
                            i2 = i();
                            if (i2 != null || !i2.exists() || !a(i2)) {
                                j();
                                if (a2 != null && a2.exists() && !a.a(this.h, a2, 0, i3) && a2 != null && a2.exists()) {
                                    FileUtil.b(a2);
                                }
                            } else if (b(i3)) {
                                TbsDownloadConfig.getInstance(this.h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-214);
                                d(false);
                                if (z4) {
                                    a(100, "use local backup apk in startDownload" + this.a, true);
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
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                z4 = false;
                i2 = i();
                if (i2 != null) {
                }
                j();
                FileUtil.b(a2);
            }
            if (c(false, z3)) {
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

    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0347, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0348, code lost:
        r28 = r3;
        r32 = r4;
        r10 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x034f, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x0405, code lost:
        if (r38 == false) goto L_0x0407;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x0407, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).mSyncMap.put(r6, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).commit();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x046e, code lost:
        if (r38 == false) goto L_0x0407;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x04b0, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x04b1, code lost:
        r28 = r3;
        r32 = r4;
        r8 = r6;
        r35 = r12;
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:175:0x04cc, code lost:
        if (r38 == false) goto L_0x0407;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x04eb, code lost:
        if (r38 == false) goto L_0x0407;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x04f3, code lost:
        if (r38 == false) goto L_0x04f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x0537, code lost:
        if (r38 == false) goto L_0x0407;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x053b, code lost:
        if (r38 == false) goto L_0x04f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x0568, code lost:
        if (r38 == false) goto L_0x0407;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x056c, code lost:
        if (r38 == false) goto L_0x04f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:220:0x0584, code lost:
        if (r38 == false) goto L_0x04f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:222:0x0593, code lost:
        if (r38 != false) goto L_0x0669;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x0619, code lost:
        if (r38 == false) goto L_0x04f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x0665, code lost:
        if (r38 != false) goto L_0x0669;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x0669, code lost:
        r32 = r4;
        r10 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:?, code lost:
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...Canceled!", true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-309);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:284:0x06fe, code lost:
        r10 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x06ff, code lost:
        r32 = r4;
        r35 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:286:0x0703, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:297:0x0720, code lost:
        if (r37.b == null) goto L_0x0746;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x0727, code lost:
        if (c(true, r4) != false) goto L_0x0746;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:300:0x0729, code lost:
        if (r38 != false) goto L_0x0739;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x072f, code lost:
        if (b(false) == false) goto L_0x0739;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x0731, code lost:
        r32 = r4;
        r35 = r12;
        r10 = r31;
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:304:0x0739, code lost:
        r37.t = true;
        r32 = r4;
        r35 = r12;
        r3 = false;
        r10 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x0746, code lost:
        r37.t = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x074b, code lost:
        if (r37.b == null) goto L_0x074f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x074d, code lost:
        r10 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x074f, code lost:
        r10 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:310:?, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-311);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:311:0x075d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x075e, code lost:
        r3 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:313:0x0764, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:314:0x0765, code lost:
        r3 = r0;
        r32 = r4;
        r4 = r9;
        r35 = r12;
        r9 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:330:?, code lost:
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", true);
        a(112, "downloadFlow=" + r3 + " downloadMaxflow=" + r12, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-307);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:331:0x07c6, code lost:
        r18 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:332:0x07c9, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:334:0x07ce, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:335:0x07cf, code lost:
        r18 = r3;
        r4 = r9;
        r35 = r12;
        r9 = r14;
        r10 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:341:0x0821, code lost:
        r35 = r12;
        r10 = r31;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:375:0x08b6, code lost:
        b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:376:0x08bb, code lost:
        if (com.tencent.smtt.sdk.QbSdk.m == null) goto L_0x08c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:377:0x08bd, code lost:
        com.tencent.smtt.sdk.QbSdk.m.onDownloadFinish(111);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:378:0x08c4, code lost:
        com.tencent.smtt.utils.TbsLog.i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "Download is paused due to NOT_WIFI error!", false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:380:?, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-304);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:381:0x08d5, code lost:
        r10 = r31;
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:385:0x08e3, code lost:
        if (r38 == false) goto L_0x0aac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:387:0x08eb, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:388:0x08ee, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:400:0x0918, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:403:0x091e, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:404:0x091f, code lost:
        r31 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:453:0x0a47, code lost:
        if (r38 == false) goto L_0x0a49;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:454:0x0a49, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).commit();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:461:0x0a8a, code lost:
        if (r38 == false) goto L_0x0aac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:463:0x0aaa, code lost:
        if (r38 == false) goto L_0x0aac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:464:0x0aac, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).commit();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:465:0x0ac4, code lost:
        r6 = r8;
        r3 = r28;
        r4 = r32;
        r12 = r35;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:475:0x0af1, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:476:0x0af2, code lost:
        r8 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x016a, code lost:
        r5 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:495:0x0b65, code lost:
        if (r38 == false) goto L_0x0a49;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:497:0x0b6b, code lost:
        if (r37.s != false) goto L_0x0c0b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:499:0x0b6f, code lost:
        if (r37.t == false) goto L_0x0bc4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:501:0x0b73, code lost:
        if (r37.b != null) goto L_0x0b7f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:502:0x0b75, code lost:
        if (r10 != false) goto L_0x0b7f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:503:0x0b77, code lost:
        r3 = r32;
        r10 = c(true, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:504:0x0b7f, code lost:
        r3 = r32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:505:0x0b81, code lost:
        r2 = r37.w;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:506:0x0b83, code lost:
        if (r10 == false) goto L_0x0b87;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:507:0x0b85, code lost:
        r4 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:508:0x0b87, code lost:
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:509:0x0b88, code lost:
        r2.setUnpkgFlag(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:510:0x0b8b, code lost:
        if (r3 != false) goto L_0x0b95;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:511:0x0b8d, code lost:
        r2 = r37.w;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:512:0x0b8f, code lost:
        if (r10 == false) goto L_0x0b93;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:513:0x0b91, code lost:
        r3 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:514:0x0b93, code lost:
        r3 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:515:0x0b95, code lost:
        r2 = r37.w;
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:516:0x0b98, code lost:
        r2.setPatchUpdateFlag(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:517:0x0b9b, code lost:
        if (r10 == false) goto L_0x0bb4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:518:0x0b9d, code lost:
        d(true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-317);
        a(100, "success", true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:519:0x0bb4, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).setDownloadInterruptCode(-318);
        r9 = 0;
        e(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:520:0x0bc4, code lost:
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:521:0x0bc5, code lost:
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:522:0x0bcb, code lost:
        if (r10 == false) goto L_0x0be1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:523:0x0bcd, code lost:
        r2.mSyncMap.put(com.tencent.smtt.sdk.TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, java.lang.Integer.valueOf(r2.mPreferences.getInt(com.tencent.smtt.sdk.TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, r9) + 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:524:0x0be1, code lost:
        r3 = r2.mPreferences.getInt(com.tencent.smtt.sdk.TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, r9) + 1;
        r2.mSyncMap.put(com.tencent.smtt.sdk.TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, java.lang.Integer.valueOf(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:525:0x0bf8, code lost:
        if (r3 != r2.getDownloadFailedMaxRetrytimes()) goto L_0x0c00;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:526:0x0bfa, code lost:
        r37.w.setDownloadCancel(2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:527:0x0c00, code lost:
        r2.commit();
        r2 = r37.w;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:528:0x0c05, code lost:
        if (r10 == false) goto L_0x0c08;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:529:0x0c07, code lost:
        r9 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:530:0x0c08, code lost:
        r2.setDownFinalFlag(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:531:0x0c0b, code lost:
        h();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:532:0x0c0e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:540:0x0c4a, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).commit();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0209, code lost:
        r2.put(r6, r3);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.h).commit();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0274, code lost:
        r0 = th;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:291:0x0713  */
    /* JADX WARNING: Removed duplicated region for block: B:383:0x08da A[SYNTHETIC, Splitter:B:383:0x08da] */
    /* JADX WARNING: Removed duplicated region for block: B:386:0x08e7  */
    /* JADX WARNING: Removed duplicated region for block: B:400:0x0918 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:278:0x06e9] */
    /* JADX WARNING: Removed duplicated region for block: B:445:0x09f6 A[Catch:{ all -> 0x0acf }] */
    /* JADX WARNING: Removed duplicated region for block: B:475:0x0af1 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:111:0x0356] */
    /* JADX WARNING: Removed duplicated region for block: B:486:0x0b07 A[ADDED_TO_REGION, Catch:{ all -> 0x0c45 }] */
    /* JADX WARNING: Removed duplicated region for block: B:533:0x0c0f  */
    /* JADX WARNING: Removed duplicated region for block: B:540:0x0c4a  */
    /* JADX WARNING: Removed duplicated region for block: B:549:0x0221 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:554:0x0b5a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:568:0x06ed A[EDGE_INSN: B:568:0x06ed->B:281:0x06ed ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0274 A[ExcHandler: all (th java.lang.Throwable), PHI: r18 
      PHI: (r18v10 long) = (r18v11 long), (r18v11 long), (r18v11 long), (r18v11 long), (r18v11 long), (r18v1 long), (r18v1 long) binds: [B:167:0x0486, B:168:?, B:98:0x02ae, B:99:?, B:101:0x02c7, B:59:0x01a1, B:60:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:59:0x01a1] */
    public void b(boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        String str;
        Throwable th;
        long j2;
        String str2;
        Throwable th2;
        long j3;
        String str3;
        boolean z6;
        Throwable th3;
        long j4;
        boolean z7;
        Throwable th4;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        InputStream inputStream2;
        Throwable th5;
        FileOutputStream fileOutputStream2;
        InputStream inputStream3;
        IOException iOException;
        boolean z8;
        int i2;
        String a2;
        IOException e2;
        Throwable th6;
        boolean z9;
        IOException e3;
        Throwable th7;
        boolean z10;
        long j5;
        boolean z11;
        long j6;
        Map<String, Object> map;
        Long valueOf;
        String str4 = TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME;
        if (!o.a().c(this.h) || z2) {
            int i3 = TbsDownloadConfig.getInstance(this.h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            boolean z12 = true;
            boolean z13 = i3 == 1 || i3 == 2 || i3 == 4;
            if (z3 || !a(z2, z13)) {
                this.D = z2;
                String str5 = null;
                this.i = TbsDownloadConfig.getInstance(this.h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null);
                String string = TbsDownloadConfig.getInstance(this.h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, null);
                TbsLog.i(TbsDownloader.LOGTAG, "backupUrlStrings:" + string, true);
                this.b = null;
                this.c = 0;
                if (!z2 && string != null && !"".equals(string.trim())) {
                    this.b = string.trim().split(";");
                }
                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mDownloadUrl=" + this.i + " backupUrlStrings=" + string + " mLocation=" + this.k + " mCanceled=" + this.s + " mHttpRequest=" + this.u);
                if (this.i == null && this.k == null) {
                    QbSdk.m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-302);
                } else if (this.u != null && !this.s) {
                    QbSdk.m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-303);
                } else if (z2 || !this.B.contains(Apn.getWifiSSID(this.h))) {
                    g();
                    TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...", true);
                    long downloadMaxflow = TbsDownloadConfig.getInstance(this.h).getDownloadMaxflow();
                    SharedPreferences sharedPreferences = TbsDownloadConfig.getInstance(this.h).mPreferences;
                    long j7 = 0;
                    String str6 = TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW;
                    long j8 = sharedPreferences.getLong(str6, 0);
                    this.C = z2 ? f : e;
                    long j9 = j8;
                    boolean z14 = false;
                    while (true) {
                        if (this.q > this.C) {
                            break;
                        } else if (this.r > 8) {
                            a(123, str5, z12);
                            TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-306);
                            break;
                        } else {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!z2) {
                                try {
                                    if (currentTimeMillis - TbsDownloadConfig.getInstance(this.h).mPreferences.getLong(str4, j7) > DateUtils.ONE_DAY_MILLIONS) {
                                        try {
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] OVER DOWNLOAD_PERIOD");
                                            TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str4, Long.valueOf(currentTimeMillis));
                                            TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str6, Long.valueOf(j7));
                                            TbsDownloadConfig.getInstance(this.h).commit();
                                            j9 = j7;
                                            if (!FileUtil.b(this.h)) {
                                                TbsLog.i(TbsDownloader.LOGTAG, "DownloadBegin FreeSpace too small", z12);
                                                a(105, str5, z12);
                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-308);
                                                if (!z2) {
                                                    map = TbsDownloadConfig.getInstance(this.h).mSyncMap;
                                                    valueOf = Long.valueOf(j9);
                                                }
                                            }
                                        } catch (Throwable th8) {
                                        }
                                    } else {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("[TbsApkDownloader.startDownload] downloadFlow=");
                                        j7 = j9;
                                        try {
                                            sb.append(j7);
                                            TbsLog.i(TbsDownloader.LOGTAG, sb.toString());
                                            if (j7 >= downloadMaxflow) {
                                                TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", z12);
                                                a(112, str5, z12);
                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-307);
                                                if (!z2) {
                                                    map = TbsDownloadConfig.getInstance(this.h).mSyncMap;
                                                    valueOf = Long.valueOf(j7);
                                                }
                                            }
                                            j9 = j7;
                                            if (!FileUtil.b(this.h)) {
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            str = str6;
                                            j9 = j7;
                                            if (!z2) {
                                            }
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    th = th;
                                    str = str6;
                                    if (!z2) {
                                    }
                                    throw th;
                                }
                            }
                            try {
                                this.z = z12;
                                String str7 = this.k != null ? this.k : this.i;
                                TbsLog.i(TbsDownloader.LOGTAG, "try url:" + str7 + ",mRetryTimes:" + this.q, z12);
                                if (!str7.equals(this.j)) {
                                    this.w.setDownloadUrl(str7);
                                }
                                this.j = str7;
                                a(str7);
                                if (!this.p) {
                                    long l2 = l();
                                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] range=" + l2);
                                    z5 = z14;
                                    if (this.m <= 0) {
                                        TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...current" + l2, z12);
                                        this.u.setRequestProperty("Range", "bytes=" + l2 + "-");
                                        j4 = l2;
                                    } else {
                                        TbsLog.i(TbsDownloader.LOGTAG, "#1 STEP 1/2 begin downloading...current/total=" + l2 + "/" + this.m, true);
                                        HttpURLConnection httpURLConnection = this.u;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append("bytes=");
                                        sb2.append(l2);
                                        sb2.append("-");
                                        j4 = l2;
                                        sb2.append(this.m);
                                        httpURLConnection.setRequestProperty("Range", sb2.toString());
                                    }
                                } else {
                                    z5 = z14;
                                    j4 = 0;
                                }
                            } catch (Throwable th11) {
                            }
                            try {
                                this.w.setDownloadCancel(j4 == 0 ? 0 : 1);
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
                                int responseCode = this.u.getResponseCode();
                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] responseCode=" + responseCode);
                                this.w.setHttpCode(responseCode);
                                if (!z2 && !TbsDownloader.getOverSea(this.h) && ((Apn.getApnType(this.h) != 3 || Apn.getApnType(this.h) == 0) && !QbSdk.getDownloadWithoutWifi())) {
                                    b();
                                    if (QbSdk.m != null) {
                                        QbSdk.m.onDownloadFinish(111);
                                    }
                                    TbsLog.i(TbsDownloader.LOGTAG, "Download is canceled due to NOT_WIFI error!", false);
                                }
                                if (this.s) {
                                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-309);
                                } else {
                                    if (responseCode == 200 || responseCode == 206) {
                                        this.m = ((long) this.u.getContentLength()) + j4;
                                        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mContentLength=" + this.m);
                                        this.w.setPkgSize(this.m);
                                        long j10 = TbsDownloadConfig.getInstance(this.h).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0);
                                        if (j10 == 0 || this.m == j10) {
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] begin readResponse");
                                            try {
                                                inputStream = this.u.getInputStream();
                                                if (inputStream != null) {
                                                    try {
                                                        String contentEncoding = this.u.getContentEncoding();
                                                        if (contentEncoding != null) {
                                                            try {
                                                                if (contentEncoding.contains("gzip")) {
                                                                    inputStream2 = new GZIPInputStream(inputStream);
                                                                    byte[] bArr = new byte[8192];
                                                                    str2 = str4;
                                                                    try {
                                                                        fileOutputStream = new FileOutputStream(new File(this.l, "x5.tbs.temp"), true);
                                                                        try {
                                                                            long currentTimeMillis2 = System.currentTimeMillis();
                                                                            z10 = z5;
                                                                            str = str6;
                                                                            j5 = currentTimeMillis;
                                                                            long j11 = j4;
                                                                            while (true) {
                                                                                try {
                                                                                    if (!this.s) {
                                                                                        break;
                                                                                    }
                                                                                    z9 = z10;
                                                                                    try {
                                                                                        int read = inputStream2.read(bArr, 0, 8192);
                                                                                        if (read <= 0) {
                                                                                            try {
                                                                                                break;
                                                                                            } catch (IOException e4) {
                                                                                                iOException = e4;
                                                                                                z4 = z13;
                                                                                                inputStream3 = inputStream;
                                                                                                j2 = downloadMaxflow;
                                                                                                fileOutputStream2 = fileOutputStream;
                                                                                                z14 = z9;
                                                                                                try {
                                                                                                    iOException.printStackTrace();
                                                                                                    if (!(iOException instanceof SocketTimeoutException)) {
                                                                                                        if (!(iOException instanceof SocketException)) {
                                                                                                            if (z2 || FileUtil.b(this.h)) {
                                                                                                                a(0L);
                                                                                                                if (!k()) {
                                                                                                                    i2 = 106;
                                                                                                                    a2 = a(iOException);
                                                                                                                    z8 = false;
                                                                                                                } else {
                                                                                                                    z8 = false;
                                                                                                                    i2 = 104;
                                                                                                                    a2 = a(iOException);
                                                                                                                }
                                                                                                                a(i2, a2, z8);
                                                                                                                a(fileOutputStream2);
                                                                                                                a(inputStream2);
                                                                                                                a(inputStream3);
                                                                                                            } else {
                                                                                                                a(105, "freespace=" + p.a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.h).getDownloadMinFreeSpace(), true);
                                                                                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-308);
                                                                                                                a(fileOutputStream2);
                                                                                                                a(inputStream2);
                                                                                                                a(inputStream3);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                                                                    a(0L);
                                                                                                    a(103, a(iOException), false);
                                                                                                    a(fileOutputStream2);
                                                                                                    a(inputStream2);
                                                                                                    a(inputStream3);
                                                                                                } catch (Throwable th12) {
                                                                                                    th5 = th12;
                                                                                                    fileOutputStream = fileOutputStream2;
                                                                                                    inputStream = inputStream3;
                                                                                                    a(fileOutputStream);
                                                                                                    a(inputStream2);
                                                                                                    a(inputStream);
                                                                                                    throw th5;
                                                                                                }
                                                                                            } catch (Throwable th13) {
                                                                                                th5 = th13;
                                                                                                a(fileOutputStream);
                                                                                                a(inputStream2);
                                                                                                a(inputStream);
                                                                                                throw th5;
                                                                                            }
                                                                                        } else {
                                                                                            fileOutputStream.write(bArr, 0, read);
                                                                                            fileOutputStream.flush();
                                                                                            if (!z2) {
                                                                                                z4 = z13;
                                                                                                long j12 = j9 + ((long) read);
                                                                                                if (j12 >= downloadMaxflow) {
                                                                                                    break;
                                                                                                }
                                                                                                j9 = j12;
                                                                                                try {
                                                                                                    if (!FileUtil.b(this.h)) {
                                                                                                        TbsLog.i(TbsDownloader.LOGTAG, "DownloadEnd FreeSpace too small ", true);
                                                                                                        a(105, "freespace=" + p.a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.h).getDownloadMinFreeSpace(), true);
                                                                                                        TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-308);
                                                                                                        break;
                                                                                                    }
                                                                                                } catch (IOException e5) {
                                                                                                    iOException = e5;
                                                                                                    inputStream3 = inputStream;
                                                                                                    j2 = downloadMaxflow;
                                                                                                    fileOutputStream2 = fileOutputStream;
                                                                                                    z14 = z9;
                                                                                                    iOException.printStackTrace();
                                                                                                    if (!(iOException instanceof SocketTimeoutException)) {
                                                                                                    }
                                                                                                    this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                                                                    a(0L);
                                                                                                    a(103, a(iOException), false);
                                                                                                    a(fileOutputStream2);
                                                                                                    a(inputStream2);
                                                                                                    a(inputStream3);
                                                                                                } catch (Throwable th14) {
                                                                                                    th5 = th14;
                                                                                                    a(fileOutputStream);
                                                                                                    a(inputStream2);
                                                                                                    a(inputStream);
                                                                                                    throw th5;
                                                                                                }
                                                                                            } else {
                                                                                                z4 = z13;
                                                                                            }
                                                                                            long j13 = (long) read;
                                                                                            try {
                                                                                                long a3 = a(j5, j13);
                                                                                                long currentTimeMillis3 = System.currentTimeMillis();
                                                                                                long j14 = j4 + j13;
                                                                                                if (currentTimeMillis3 - currentTimeMillis2 > 1000) {
                                                                                                    StringBuilder sb3 = new StringBuilder();
                                                                                                    j6 = a3;
                                                                                                    sb3.append("#2 STEP 1/2 begin downloading...current/total=");
                                                                                                    sb3.append(j14);
                                                                                                    sb3.append("/");
                                                                                                    sb3.append(this.m);
                                                                                                    TbsLog.i(TbsDownloader.LOGTAG, sb3.toString(), true);
                                                                                                    if (QbSdk.m != null) {
                                                                                                        double d2 = (double) j14;
                                                                                                        j2 = downloadMaxflow;
                                                                                                        try {
                                                                                                            double d3 = (double) this.m;
                                                                                                            Double.isNaN(d2);
                                                                                                            Double.isNaN(d3);
                                                                                                            QbSdk.m.onDownloadProgress((int) ((d2 / d3) * 100.0d));
                                                                                                        } catch (IOException e6) {
                                                                                                            iOException = e6;
                                                                                                            inputStream3 = inputStream;
                                                                                                            fileOutputStream2 = fileOutputStream;
                                                                                                            z14 = z9;
                                                                                                            iOException.printStackTrace();
                                                                                                            if (!(iOException instanceof SocketTimeoutException)) {
                                                                                                            }
                                                                                                            this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                                                                            a(0L);
                                                                                                            a(103, a(iOException), false);
                                                                                                            a(fileOutputStream2);
                                                                                                            a(inputStream2);
                                                                                                            a(inputStream3);
                                                                                                        } catch (Throwable th15) {
                                                                                                            th5 = th15;
                                                                                                            a(fileOutputStream);
                                                                                                            a(inputStream2);
                                                                                                            a(inputStream);
                                                                                                            throw th5;
                                                                                                        }
                                                                                                    } else {
                                                                                                        j2 = downloadMaxflow;
                                                                                                    }
                                                                                                    if (!z2 && j14 - j11 > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                                                                                                        try {
                                                                                                            if (!TbsDownloader.getOverSea(this.h) && ((Apn.getApnType(this.h) != 3 || Apn.getApnType(this.h) == 0) && !QbSdk.getDownloadWithoutWifi())) {
                                                                                                                break;
                                                                                                            }
                                                                                                            j11 = j14;
                                                                                                        } catch (IOException e7) {
                                                                                                            e3 = e7;
                                                                                                            iOException = e3;
                                                                                                            inputStream3 = inputStream;
                                                                                                            fileOutputStream2 = fileOutputStream;
                                                                                                            z14 = z9;
                                                                                                            iOException.printStackTrace();
                                                                                                            if (!(iOException instanceof SocketTimeoutException)) {
                                                                                                            }
                                                                                                            this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                                                                            a(0L);
                                                                                                            a(103, a(iOException), false);
                                                                                                            a(fileOutputStream2);
                                                                                                            a(inputStream2);
                                                                                                            a(inputStream3);
                                                                                                        } catch (Throwable th16) {
                                                                                                            th7 = th16;
                                                                                                            th5 = th7;
                                                                                                            a(fileOutputStream);
                                                                                                            a(inputStream2);
                                                                                                            a(inputStream);
                                                                                                            throw th5;
                                                                                                        }
                                                                                                    }
                                                                                                    currentTimeMillis2 = currentTimeMillis3;
                                                                                                } else {
                                                                                                    j6 = a3;
                                                                                                    j2 = downloadMaxflow;
                                                                                                }
                                                                                                j5 = j6;
                                                                                                downloadMaxflow = j2;
                                                                                                j4 = j14;
                                                                                                z10 = z9;
                                                                                                z13 = z4;
                                                                                            } catch (IOException e8) {
                                                                                                e3 = e8;
                                                                                                j2 = downloadMaxflow;
                                                                                                iOException = e3;
                                                                                                inputStream3 = inputStream;
                                                                                                fileOutputStream2 = fileOutputStream;
                                                                                                z14 = z9;
                                                                                                iOException.printStackTrace();
                                                                                                if (!(iOException instanceof SocketTimeoutException)) {
                                                                                                }
                                                                                                this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                                                                a(0L);
                                                                                                a(103, a(iOException), false);
                                                                                                a(fileOutputStream2);
                                                                                                a(inputStream2);
                                                                                                a(inputStream3);
                                                                                            } catch (Throwable th17) {
                                                                                                th7 = th17;
                                                                                                th5 = th7;
                                                                                                a(fileOutputStream);
                                                                                                a(inputStream2);
                                                                                                a(inputStream);
                                                                                                throw th5;
                                                                                            }
                                                                                        }
                                                                                    } catch (IOException e9) {
                                                                                        e3 = e9;
                                                                                        z4 = z13;
                                                                                        j2 = downloadMaxflow;
                                                                                        iOException = e3;
                                                                                        inputStream3 = inputStream;
                                                                                        fileOutputStream2 = fileOutputStream;
                                                                                        z14 = z9;
                                                                                        iOException.printStackTrace();
                                                                                        if (!(iOException instanceof SocketTimeoutException)) {
                                                                                        }
                                                                                        this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                                                        a(0L);
                                                                                        a(103, a(iOException), false);
                                                                                        a(fileOutputStream2);
                                                                                        a(inputStream2);
                                                                                        a(inputStream3);
                                                                                    } catch (Throwable th18) {
                                                                                        th7 = th18;
                                                                                        th5 = th7;
                                                                                        a(fileOutputStream);
                                                                                        a(inputStream2);
                                                                                        a(inputStream);
                                                                                        throw th5;
                                                                                    }
                                                                                } catch (IOException e10) {
                                                                                    e = e10;
                                                                                    z14 = z10;
                                                                                    z4 = z13;
                                                                                    inputStream3 = inputStream;
                                                                                    j2 = downloadMaxflow;
                                                                                    fileOutputStream2 = fileOutputStream;
                                                                                    iOException = e;
                                                                                    iOException.printStackTrace();
                                                                                    if (!(iOException instanceof SocketTimeoutException)) {
                                                                                    }
                                                                                    this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                                                    a(0L);
                                                                                    a(103, a(iOException), false);
                                                                                    a(fileOutputStream2);
                                                                                    a(inputStream2);
                                                                                    a(inputStream3);
                                                                                } catch (Throwable th19) {
                                                                                }
                                                                            }
                                                                            if (!z11) {
                                                                                try {
                                                                                    a(fileOutputStream);
                                                                                    a(inputStream2);
                                                                                    a(inputStream);
                                                                                } catch (Throwable th20) {
                                                                                    th3 = th20;
                                                                                    th2 = th3;
                                                                                    if (th2 instanceof SSLHandshakeException) {
                                                                                    }
                                                                                    str3 = null;
                                                                                    th2.printStackTrace();
                                                                                    j3 = 0;
                                                                                    a(0L);
                                                                                    a(107, a(th2), false);
                                                                                    if (this.s) {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                z7 = z14;
                                                                            }
                                                                        } catch (IOException e11) {
                                                                            e3 = e11;
                                                                            z4 = z13;
                                                                            z9 = z5;
                                                                            str = str6;
                                                                            j2 = downloadMaxflow;
                                                                            iOException = e3;
                                                                            inputStream3 = inputStream;
                                                                            fileOutputStream2 = fileOutputStream;
                                                                            z14 = z9;
                                                                            iOException.printStackTrace();
                                                                            if (!(iOException instanceof SocketTimeoutException)) {
                                                                            }
                                                                            this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                                            a(0L);
                                                                            a(103, a(iOException), false);
                                                                            a(fileOutputStream2);
                                                                            a(inputStream2);
                                                                            a(inputStream3);
                                                                        } catch (Throwable th21) {
                                                                            th7 = th21;
                                                                            th5 = th7;
                                                                            a(fileOutputStream);
                                                                            a(inputStream2);
                                                                            a(inputStream);
                                                                            throw th5;
                                                                        }
                                                                    } catch (IOException e12) {
                                                                        e2 = e12;
                                                                        z4 = z13;
                                                                        str = str6;
                                                                        j2 = downloadMaxflow;
                                                                        iOException = e2;
                                                                        inputStream3 = inputStream;
                                                                        z14 = z5;
                                                                        fileOutputStream2 = null;
                                                                        iOException.printStackTrace();
                                                                        if (!(iOException instanceof SocketTimeoutException)) {
                                                                        }
                                                                        this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                                        a(0L);
                                                                        a(103, a(iOException), false);
                                                                        a(fileOutputStream2);
                                                                        a(inputStream2);
                                                                        a(inputStream3);
                                                                    } catch (Throwable th22) {
                                                                        th6 = th22;
                                                                        th5 = th6;
                                                                        fileOutputStream = null;
                                                                        a(fileOutputStream);
                                                                        a(inputStream2);
                                                                        a(inputStream);
                                                                        throw th5;
                                                                    }
                                                                }
                                                            } catch (IOException e13) {
                                                                e = e13;
                                                                str2 = str4;
                                                                z4 = z13;
                                                                z14 = z5;
                                                                str = str6;
                                                                inputStream3 = inputStream;
                                                                j2 = downloadMaxflow;
                                                                inputStream2 = null;
                                                                fileOutputStream2 = null;
                                                                iOException = e;
                                                                iOException.printStackTrace();
                                                                if (!(iOException instanceof SocketTimeoutException)) {
                                                                }
                                                                this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                                a(0L);
                                                                a(103, a(iOException), false);
                                                                a(fileOutputStream2);
                                                                a(inputStream2);
                                                                a(inputStream3);
                                                            } catch (Throwable th23) {
                                                                th7 = th23;
                                                                inputStream2 = null;
                                                                fileOutputStream = null;
                                                                th5 = th7;
                                                                a(fileOutputStream);
                                                                a(inputStream2);
                                                                a(inputStream);
                                                                throw th5;
                                                            }
                                                        }
                                                        inputStream2 = (contentEncoding == null || !contentEncoding.contains("deflate")) ? inputStream : new InflaterInputStream(inputStream, new Inflater(true));
                                                    } catch (IOException e14) {
                                                        str2 = str4;
                                                        z4 = z13;
                                                        str = str6;
                                                        j2 = downloadMaxflow;
                                                        iOException = e14;
                                                        inputStream3 = inputStream;
                                                        z14 = z5;
                                                        inputStream2 = null;
                                                        fileOutputStream2 = null;
                                                        iOException.printStackTrace();
                                                        if (!(iOException instanceof SocketTimeoutException)) {
                                                        }
                                                        this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                        a(0L);
                                                        a(103, a(iOException), false);
                                                        a(fileOutputStream2);
                                                        a(inputStream2);
                                                        a(inputStream3);
                                                    } catch (Throwable th24) {
                                                        th5 = th24;
                                                        inputStream2 = null;
                                                        fileOutputStream = null;
                                                        a(fileOutputStream);
                                                        a(inputStream2);
                                                        a(inputStream);
                                                        throw th5;
                                                    }
                                                    try {
                                                        byte[] bArr2 = new byte[8192];
                                                        str2 = str4;
                                                        fileOutputStream = new FileOutputStream(new File(this.l, "x5.tbs.temp"), true);
                                                        long currentTimeMillis22 = System.currentTimeMillis();
                                                        z10 = z5;
                                                        str = str6;
                                                        j5 = currentTimeMillis;
                                                        long j112 = j4;
                                                        while (true) {
                                                            if (!this.s) {
                                                            }
                                                            j5 = j6;
                                                            downloadMaxflow = j2;
                                                            j4 = j14;
                                                            z10 = z9;
                                                            z13 = z4;
                                                        }
                                                        if (!z11) {
                                                        }
                                                    } catch (IOException e15) {
                                                        e2 = e15;
                                                        str2 = str4;
                                                        z4 = z13;
                                                        str = str6;
                                                        j2 = downloadMaxflow;
                                                        iOException = e2;
                                                        inputStream3 = inputStream;
                                                        z14 = z5;
                                                        fileOutputStream2 = null;
                                                        iOException.printStackTrace();
                                                        if (!(iOException instanceof SocketTimeoutException)) {
                                                        }
                                                        this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                        a(0L);
                                                        a(103, a(iOException), false);
                                                        a(fileOutputStream2);
                                                        a(inputStream2);
                                                        a(inputStream3);
                                                    } catch (Throwable th25) {
                                                        th6 = th25;
                                                        th5 = th6;
                                                        fileOutputStream = null;
                                                        a(fileOutputStream);
                                                        a(inputStream2);
                                                        a(inputStream);
                                                        throw th5;
                                                    }
                                                } else {
                                                    str2 = str4;
                                                    z4 = z13;
                                                    z7 = z5;
                                                    str = str6;
                                                    j2 = downloadMaxflow;
                                                    inputStream2 = null;
                                                    fileOutputStream = null;
                                                }
                                            } catch (IOException e16) {
                                                str2 = str4;
                                                z4 = z13;
                                                str = str6;
                                                j2 = downloadMaxflow;
                                                iOException = e16;
                                                z14 = z5;
                                                inputStream3 = null;
                                                inputStream2 = null;
                                                fileOutputStream2 = null;
                                                iOException.printStackTrace();
                                                if (!(iOException instanceof SocketTimeoutException)) {
                                                }
                                                this.n = DefaultOggSeeker.MATCH_BYTE_RANGE;
                                                a(0L);
                                                a(103, a(iOException), false);
                                                a(fileOutputStream2);
                                                a(inputStream2);
                                                a(inputStream3);
                                            } catch (Throwable th26) {
                                                th5 = th26;
                                                inputStream2 = null;
                                                inputStream = null;
                                                fileOutputStream = null;
                                                a(fileOutputStream);
                                                a(inputStream2);
                                                a(inputStream);
                                                throw th5;
                                            }
                                            try {
                                                a(fileOutputStream);
                                                a(inputStream2);
                                                a(inputStream);
                                                if (!this.t) {
                                                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-319);
                                                }
                                                if (!z2) {
                                                    TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str, Long.valueOf(j9));
                                                    TbsDownloadConfig.getInstance(this.h).commit();
                                                }
                                                z14 = z7;
                                            } catch (Throwable th27) {
                                                th4 = th27;
                                                th2 = th4;
                                                z14 = z7;
                                                if (th2 instanceof SSLHandshakeException) {
                                                }
                                                str3 = null;
                                                th2.printStackTrace();
                                                j3 = 0;
                                                a(0L);
                                                a(107, a(th2), false);
                                                if (this.s) {
                                                }
                                            }
                                        } else {
                                            TbsLog.i(TbsDownloader.LOGTAG, "DownloadBegin tbsApkFileSize=" + j10 + "  but contentLength=" + this.m, true);
                                            if (z2 || (!o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.h)))) {
                                                a(101, "WifiNetworkUnAvailable", true);
                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-304);
                                            } else if (this.b == null || !b(false)) {
                                                a(113, "tbsApkFileSize=" + j10 + "  but contentLength=" + this.m, true);
                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-310);
                                            }
                                        }
                                    } else if (responseCode < 300 || responseCode > 307) {
                                        a(102, String.valueOf(responseCode), false);
                                        if (responseCode == 416) {
                                            if (c(true, z13)) {
                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-214);
                                                if (!z2) {
                                                    TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str6, Long.valueOf(j9));
                                                    TbsDownloadConfig.getInstance(this.h).commit();
                                                }
                                                z4 = z13;
                                                z14 = true;
                                            } else {
                                                e(false);
                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-313);
                                            }
                                        } else if ((responseCode == 403 || responseCode == 406) && this.m == -1) {
                                            TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-314);
                                        } else if (responseCode != 202) {
                                            if (this.q < this.C && responseCode == 503) {
                                                a(Long.parseLong(this.u.getHeaderField("Retry-After")));
                                                if (this.s) {
                                                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-309);
                                                }
                                            } else if (this.q < this.C && (responseCode == 408 || responseCode == 504 || responseCode == 502 || responseCode == 408)) {
                                                a(0L);
                                                if (this.s) {
                                                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-309);
                                                }
                                            } else if (l() > 0 || this.p || responseCode == 410) {
                                                TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-315);
                                            } else {
                                                this.p = true;
                                            }
                                        }
                                    } else {
                                        String headerField = this.u.getHeaderField(HttpHeader.LOCATION);
                                        if (!TextUtils.isEmpty(headerField)) {
                                            this.k = headerField;
                                            this.r++;
                                            if (!z2) {
                                                TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str6, Long.valueOf(j9));
                                                TbsDownloadConfig.getInstance(this.h).commit();
                                            }
                                            z14 = z5;
                                            z12 = true;
                                            str5 = null;
                                            j7 = 0;
                                        } else {
                                            a(124, (String) null, true);
                                            TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-312);
                                        }
                                    }
                                    TbsDownloadConfig.getInstance(this.h).mSyncMap.put(str6, Long.valueOf(j9));
                                    TbsDownloadConfig.getInstance(this.h).commit();
                                    z14 = z5;
                                    z12 = true;
                                    str5 = null;
                                    j7 = 0;
                                }
                            } catch (Throwable th112) {
                            }
                        }
                    }
                    a(101, "WifiNetworkUnAvailable", true);
                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-304);
                } else {
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] WIFI Unavailable");
                    QbSdk.m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-304);
                }
            } else {
                TbsDownloader.a = false;
            }
        } else {
            TbsDownloader.a = false;
            TbsDownloadConfig.getInstance(this.h).setDownloadInterruptCode(-322);
        }
    }

    public boolean b(boolean z2) {
        String[] strArr;
        int i2;
        if ((z2 && !o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.h))) || (strArr = this.b) == null || (i2 = this.c) < 0 || i2 >= strArr.length) {
            return false;
        }
        this.c = i2 + 1;
        this.k = strArr[i2];
        this.q = 0;
        this.r = 0;
        this.m = -1;
        this.p = false;
        this.s = false;
        this.t = false;
        this.z = false;
        return true;
    }

    public int c(boolean z2) {
        File a2 = a(this.h);
        if (z2) {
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

    /* access modifiers changed from: package-private */
    public void e() {
        TbsLog.i(TbsDownloader.LOGTAG, "pauseDownload,isPause=" + this.d + "isDownloading=" + TbsDownloader.isDownloading());
        if (!this.d && TbsDownloader.isDownloading()) {
            b();
            this.d = true;
            this.z = false;
        }
    }

    /* access modifiers changed from: package-private */
    public void f() {
        TbsLog.i(TbsDownloader.LOGTAG, "resumeDownload,isPause=" + this.d + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.d && TbsDownloader.isDownloading()) {
            this.d = false;
            a(false);
        }
    }
}
