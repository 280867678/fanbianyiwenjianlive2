package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import cn.droidlover.xrichtext.BaseImageLoader;
import com.alipay.sdk.util.C1047i;
import com.amazonaws.services.p025s3.internal.Constants;
import com.facebook.imagepipeline.producers.HttpUrlConnectionNetworkFetcher;
import com.slzhibo.library.utils.DateUtils;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.C8626a;
import com.tencent.smtt.utils.C8627b;
import com.tencent.smtt.utils.C8663p;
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
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.HttpMethods;
import org.fourthline.cling.model.types.BytesRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.l */
/* loaded from: classes9.dex */
public class C8575l {

    /* renamed from: e */
    private static int f3758e = 5;

    /* renamed from: f */
    private static int f3759f = 1;

    /* renamed from: g */
    private static final String[] f3760g = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};

    /* renamed from: A */
    private Handler f3761A;

    /* renamed from: D */
    private boolean f3764D;

    /* renamed from: a */
    String f3765a;

    /* renamed from: h */
    private Context f3769h;

    /* renamed from: i */
    private String f3770i;

    /* renamed from: j */
    private String f3771j;

    /* renamed from: k */
    private String f3772k;

    /* renamed from: l */
    private File f3773l;

    /* renamed from: m */
    private long f3774m;

    /* renamed from: p */
    private boolean f3777p;

    /* renamed from: q */
    private int f3778q;

    /* renamed from: r */
    private int f3779r;

    /* renamed from: s */
    private boolean f3780s;

    /* renamed from: t */
    private boolean f3781t;

    /* renamed from: u */
    private HttpURLConnection f3782u;

    /* renamed from: v */
    private String f3783v;

    /* renamed from: w */
    private TbsLogReport.TbsLogInfo f3784w;

    /* renamed from: x */
    private String f3785x;

    /* renamed from: y */
    private int f3786y;

    /* renamed from: z */
    private boolean f3787z;

    /* renamed from: d */
    private boolean f3768d = false;

    /* renamed from: n */
    private int f3775n = HttpUrlConnectionNetworkFetcher.HTTP_DEFAULT_TIMEOUT;

    /* renamed from: o */
    private int f3776o = BaseImageLoader.DEFAULT_HTTP_READ_TIMEOUT;

    /* renamed from: C */
    private int f3763C = f3758e;

    /* renamed from: b */
    String[] f3766b = null;

    /* renamed from: c */
    int f3767c = 0;

    /* renamed from: B */
    private Set<String> f3762B = new HashSet();

    public C8575l(Context context) throws NullPointerException {
        this.f3769h = context.getApplicationContext();
        this.f3784w = TbsLogReport.getInstance(this.f3769h).tbsLogInfo();
        this.f3783v = "tbs_downloading_" + this.f3769h.getPackageName();
        C8579o.m732a();
        this.f3773l = C8579o.m666s(this.f3769h);
        if (this.f3773l != null) {
            m767g();
            this.f3785x = null;
            this.f3786y = -1;
            return;
        }
        throw new NullPointerException("TbsCorePrivateDir is null!");
    }

    /* renamed from: a */
    private long m793a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f3784w.setDownConsumeTime(currentTimeMillis - j);
        this.f3784w.setDownloadSize(j2);
        return currentTimeMillis;
    }

    @TargetApi(8)
    /* renamed from: a */
    static File m792a(Context context) {
        try {
            File file = Build.VERSION.SDK_INT >= 8 ? new File(FileUtil.m434a(context, 4)) : null;
            if (file != null && !file.exists() && !file.isDirectory()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m396e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static File m791a(Context context, int i) {
        File file = new File(FileUtil.m434a(context, i));
        if (file.exists() && file.isDirectory()) {
            if (new File(file, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)).exists()) {
                return file;
            }
        }
        return null;
    }

    /* renamed from: a */
    private String m785a(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        return stackTraceString.length() > 1024 ? stackTraceString.substring(0, 1024) : stackTraceString;
    }

    /* renamed from: a */
    private String m784a(URL url) {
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
    private void m796a(int i, String str, boolean z) {
        if (z || this.f3778q > this.f3763C) {
            this.f3784w.setErrorCode(i);
            this.f3784w.setFailDetail(str);
        }
    }

    /* renamed from: a */
    private void m794a(long j) {
        this.f3778q++;
        if (j <= 0) {
            try {
                j = m760n();
            } catch (Exception unused) {
                return;
            }
        }
        Thread.sleep(j);
    }

    /* renamed from: a */
    private void m789a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m787a(File file, Context context) {
        boolean contains;
        synchronized (C8626a.class) {
            if (file != null) {
                if (file.exists()) {
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        try {
                            File a = m792a(context);
                            if (a != null) {
                                File file2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1 ? new File(a, TbsDownloader.getBackupFileName(true)) : new File(a, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                                file2.delete();
                                FileUtil.m411b(file, file2);
                                boolean contains2 = file2.getName().contains("tbs.org");
                                if (file2.getName().contains("x5.tbs.decouple") || contains2) {
                                    File[] listFiles = a.listFiles();
                                    Pattern compile = Pattern.compile(C8626a.m377a(contains) + "(.*)");
                                    for (File file3 : listFiles) {
                                        if (compile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                            file3.delete();
                                        }
                                    }
                                    File file4 = new File(a, C8626a.m377a(contains) + "." + TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                    if (file4.exists()) {
                                        TbsLog.m396e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]delete bacup config file error ");
                                        return;
                                    }
                                    file4.createNewFile();
                                }
                                if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1 && TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0) == C8626a.m381a(context, file)) {
                                    int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                                    if (i == 5 || i == 3) {
                                        TbsLog.m394i("TbsApkDownloader", "response code=" + i + "return backup decouple apk");
                                    }
                                    File file5 = new File(a, TbsDownloader.getBackupFileName(true));
                                    if (C8626a.m381a(context, file) != C8626a.m381a(context, file5)) {
                                        file5.delete();
                                        FileUtil.m411b(file, file5);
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
    private void m786a(String str) throws Exception {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = this.f3782u;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.m396e(TbsDownloader.LOGTAG, "[initHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
        }
        this.f3782u = (HttpURLConnection) url.openConnection();
        this.f3782u.setRequestProperty("User-Agent", TbsDownloader.m1000b(this.f3769h));
        this.f3782u.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, "identity");
        this.f3782u.setRequestMethod(HttpMethods.GET);
        this.f3782u.setInstanceFollowRedirects(false);
        this.f3782u.setConnectTimeout(this.f3776o);
        this.f3782u.setReadTimeout(this.f3775n);
    }

    /* renamed from: a */
    private boolean m788a(File file) {
        int i = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        }
        return C8626a.m380a(this.f3769h, file, 0L, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(8)
    /* renamed from: b */
    public static File m779b(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 8) {
                return null;
            }
            File a = m791a(context, 4);
            if (a == null) {
                a = m791a(context, 3);
            }
            if (a == null) {
                a = m791a(context, 2);
            }
            return a == null ? m791a(context, 1) : a;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m396e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    private boolean m780b(int i) {
        try {
            File file = new File(this.f3773l, "x5.tbs");
            File a = m792a(this.f3769h);
            if (a == null) {
                return false;
            }
            File file2 = new File(a, TbsDownloader.getOverSea(this.f3769h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
            file.delete();
            FileUtil.m411b(file2, file);
            if (C8626a.m380a(this.f3769h, file, 0L, i)) {
                return true;
            }
            TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] verifyTbsApk error!!");
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLog.m396e(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] Exception is " + e.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public static void m775c(Context context) {
        try {
            C8579o.m732a();
            File s = C8579o.m666s(context);
            new File(s, "x5.tbs").delete();
            new File(s, "x5.tbs.temp").delete();
            File a = m792a(context);
            if (a != null) {
                new File(a, TbsDownloader.getBackupFileName(false)).delete();
                new File(a, "x5.oversea.tbs.org").delete();
                File[] listFiles = a.listFiles();
                Pattern compile = Pattern.compile(C8626a.m377a(true) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        file.delete();
                    }
                }
                Pattern compile2 = Pattern.compile(C8626a.m377a(false) + "(.*)");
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
    */
    private boolean m773c(boolean z, boolean z2) {
        boolean z3;
        int i;
        TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z);
        File file = new File(this.f3773l, !z ? "x5.tbs" : "x5.tbs.temp");
        if (!file.exists()) {
            return false;
        }
        Exception e = null;
        String string = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPK_MD5, null);
        String a = C8626a.m378a(file);
        if (string == null || !string.equals(a)) {
            TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " md5 failed");
            if (z) {
                this.f3784w.setCheckErrorDetail("fileMd5 not match");
            }
            return false;
        }
        TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] md5(" + a + ") successful!");
        long j = 0;
        if (z) {
            long j2 = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0L);
            if (file.exists()) {
                if (j2 > 0) {
                    j = file.length();
                }
            }
            TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " filelength failed");
            TbsLogReport.TbsLogInfo tbsLogInfo = this.f3784w;
            tbsLogInfo.setCheckErrorDetail("fileLength:" + j + ",contentLength:" + j2);
            return false;
        }
        TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] length(" + j + ") successful!");
        int i2 = -1;
        if (!z2 || z || (i = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)) == (i2 = C8626a.m381a(this.f3769h, file))) {
            TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] tbsApkVersionCode(" + i2 + ") successful!");
            if (z2 && !z) {
                String a2 = C8627b.m370a(this.f3769h, false, file);
                if (!"3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a".equals(a2)) {
                    TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " signature failed");
                    if (z) {
                        TbsLogReport.TbsLogInfo tbsLogInfo2 = this.f3784w;
                        StringBuilder sb = new StringBuilder();
                        sb.append("signature:");
                        sb.append(a2 == null ? Constants.NULL_VERSION_ID : Integer.valueOf(a2.length()));
                        tbsLogInfo2.setCheckErrorDetail(sb.toString());
                    }
                    return false;
                }
            }
            TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] signature successful!");
            if (z) {
                try {
                    z3 = file.renameTo(new File(this.f3773l, "x5.tbs"));
                } catch (Exception e2) {
                    e = e2;
                    z3 = false;
                }
                if (!z3) {
                    m796a(109, m785a(e), true);
                    return false;
                }
            } else {
                z3 = false;
            }
            TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] rename(" + z3 + ") successful!");
            return true;
        }
        TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.verifyTbsApk] isTempFile=" + z + " versionCode failed");
        if (z) {
            TbsLogReport.TbsLogInfo tbsLogInfo3 = this.f3784w;
            tbsLogInfo3.setCheckErrorDetail("fileVersion:" + i2 + ",configVersion:" + i);
        }
        return false;
    }

    /* renamed from: d */
    private void m771d(boolean z) {
        Bundle a;
        C8663p.m250a(this.f3769h);
        TbsDownloadConfig instance = TbsDownloadConfig.getInstance(this.f3769h);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -123);
        instance.commit();
        QbSdk.f3386m.onDownloadFinish(z ? 100 : 120);
        int i = instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean a2 = TbsDownloader.m1013a(this.f3769h);
        if (i == 5) {
            a = m795a(i, a2);
            if (a == null) {
                return;
            }
        } else if (i == 3 || i > 10000) {
            File a3 = m792a(this.f3769h);
            if (a3 != null) {
                a = m797a(i, a3, a2);
            } else {
                m776c();
                instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                instance.commit();
                return;
            }
        } else {
            C8579o.m732a().m720a(this.f3769h, new File(this.f3773l, "x5.tbs").getAbsolutePath(), instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            m787a(new File(this.f3773l, "x5.tbs"), this.f3769h);
            return;
        }
        C8579o.m732a().m707b(this.f3769h, a);
    }

    /* renamed from: e */
    private boolean m769e(boolean z) {
        TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.deleteFile] isApk=" + z);
        File file = z ? new File(this.f3773l, "x5.tbs") : new File(this.f3773l, "x5.tbs.temp");
        if (file.exists()) {
            FileUtil.m412b(file);
        }
        return true;
    }

    /* renamed from: g */
    private void m767g() {
        this.f3778q = 0;
        this.f3779r = 0;
        this.f3774m = -1L;
        this.f3772k = null;
        this.f3777p = false;
        this.f3780s = false;
        this.f3781t = false;
        this.f3787z = false;
    }

    /* renamed from: h */
    private void m766h() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest]");
        HttpURLConnection httpURLConnection = this.f3782u;
        if (httpURLConnection != null) {
            if (!this.f3780s) {
                this.f3784w.setResolveIp(m784a(httpURLConnection.getURL()));
            }
            try {
                this.f3782u.disconnect();
            } catch (Throwable th) {
                TbsLog.m396e(TbsDownloader.LOGTAG, "[closeHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
            this.f3782u = null;
        }
        TbsLogReport.TbsLogInfo tbsLogInfo = this.f3784w;
        int i = tbsLogInfo.f3520a;
        if (!this.f3780s && this.f3787z) {
            tbsLogInfo.setEventTime(System.currentTimeMillis());
            String apnInfo = Apn.getApnInfo(this.f3769h);
            if (apnInfo == null) {
                apnInfo = "";
            }
            int apnType = Apn.getApnType(this.f3769h);
            this.f3784w.setApn(apnInfo);
            this.f3784w.setNetworkType(apnType);
            if (apnType != this.f3786y || !apnInfo.equals(this.f3785x)) {
                this.f3784w.setNetworkChange(0);
            }
            int i2 = this.f3784w.f3520a;
            if ((i2 == 0 || i2 == 107) && this.f3784w.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.f3769h) || !m761m())) {
                m796a(101, (String) null, true);
            }
            if (TbsDownloader.m1013a(this.f3769h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f3769h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f3769h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, this.f3784w);
            this.f3784w.resetArgs();
            if (i != 100) {
                QbSdk.f3386m.onDownloadFinish(i);
            }
        } else if (!this.f3768d) {
            TbsDownloader.f3492a = false;
        }
    }

    /* renamed from: i */
    private File m765i() {
        return TbsDownloader.m1013a(this.f3769h) ? new File(FileUtil.m434a(this.f3769h, 4), TbsDownloader.getBackupFileName(true)) : new File(FileUtil.m434a(this.f3769h, 4), TbsDownloader.getOverSea(this.f3769h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
    }

    /* renamed from: j */
    private void m764j() {
        try {
            File i = m765i();
            if (i != null && i.exists()) {
                FileUtil.m412b(i);
                File[] listFiles = i.getParentFile().listFiles();
                Pattern compile = Pattern.compile(C8626a.m377a(TbsDownloader.m1013a(this.f3769h)) + "(.*)");
                for (File file : listFiles) {
                    if (compile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        FileUtil.m412b(file);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: k */
    private boolean m763k() {
        return new File(this.f3773l, "x5.tbs.temp").exists();
    }

    /* renamed from: l */
    private long m762l() {
        File file = new File(this.f3773l, "x5.tbs.temp");
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    /* renamed from: m */
    private boolean m761m() {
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
                                m789a(closeable);
                                m789a(inputStreamReader);
                                m789a(bufferedReader);
                                return z;
                            } catch (Throwable th3) {
                                m789a(closeable);
                                m789a(inputStreamReader);
                                m789a(bufferedReader);
                                throw th3;
                            }
                        }
                    } while (i < 5);
                    m789a(inputStream);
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
        m789a(inputStreamReader);
        m789a(bufferedReader);
        return z;
    }

    /* renamed from: n */
    private long m760n() {
        int i = this.f3778q;
        return (i == 1 || i == 2) ? this.f3778q * 20000 : (i == 3 || i == 4) ? 100000L : 200000L;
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
    */
    public boolean m759o() {
        String str;
        HttpURLConnection httpURLConnection;
        Throwable th;
        boolean z = false;
        boolean z2 = Apn.getApnType(this.f3769h) == 3;
        TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi=" + z2);
        if (z2) {
            str = Apn.getWifiSSID(this.f3769h);
            TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] localBSSID=" + str);
            try {
                httpURLConnection = (HttpURLConnection) new URL("https://pms.mb.qq.com/rsp204").openConnection();
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setUseCaches(false);
                    httpURLConnection.getInputStream();
                    int responseCode = httpURLConnection.getResponseCode();
                    TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode=" + responseCode);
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
        if (!z && !TextUtils.isEmpty(str) && !this.f3762B.contains(str)) {
            this.f3762B.add(str);
            m758p();
            this.f3761A.sendMessageDelayed(this.f3761A.obtainMessage(150, str), 120000L);
        }
        if (z && this.f3762B.contains(str)) {
            this.f3762B.remove(str);
        }
        return z;
    }

    /* renamed from: p */
    private void m758p() {
        if (this.f3761A == null) {
            this.f3761A = new Handler(HandlerThreadC8578n.m738a().getLooper()) { // from class: com.tencent.smtt.sdk.l.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message.what == 150) {
                        C8575l.this.m759o();
                    }
                }
            };
        }
    }

    /* renamed from: a */
    public Bundle m797a(int i, File file, boolean z) {
        File file2;
        if (z) {
            file2 = new File(file, TbsDownloader.getBackupFileName(true));
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.f3769h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
        }
        int a = C8626a.m381a(this.f3769h, file2);
        File file3 = new File(this.f3773l, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i2 = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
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
    public Bundle m795a(int i, boolean z) {
        int i2;
        File file;
        C8579o oVar;
        int i3;
        Context context;
        C8579o a = C8579o.m732a();
        Context context2 = this.f3769h;
        if (z) {
            file = a.m669p(context2);
            i2 = C8579o.m732a().m680h(this.f3769h);
        } else {
            file = a.m668q(context2);
            i2 = C8579o.m732a().m678i(this.f3769h);
        }
        File file2 = new File(this.f3773l, "x5.tbs");
        String absolutePath = file2.exists() ? file2.getAbsolutePath() : null;
        if (absolutePath == null) {
            return null;
        }
        int i4 = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        if (z) {
            oVar = C8579o.m732a();
            context = this.f3769h;
            i3 = 6;
        } else {
            oVar = C8579o.m732a();
            context = this.f3769h;
            i3 = 5;
        }
        File f = oVar.m685f(context, i3);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", i2);
        bundle.putInt("new_core_ver", i4);
        bundle.putString("old_apk_location", file.getAbsolutePath());
        bundle.putString("new_apk_location", f.getAbsolutePath());
        bundle.putString("diff_file_location", absolutePath);
        String a2 = FileUtil.m434a(this.f3769h, 7);
        File file3 = new File(a2);
        if (!file3.exists()) {
            file3.mkdirs();
        }
        bundle.putString("backup_apk", new File(a2, i4 + ".tbs").getAbsolutePath());
        return bundle;
    }

    /* renamed from: a */
    public void m798a(int i) {
        if (C8579o.m732a().m665t(this.f3769h)) {
            C8579o.m732a().m711b();
            try {
                File file = new File(this.f3773l, "x5.tbs");
                int a = C8626a.m381a(this.f3769h, file);
                if (-1 == a || (i > 0 && i == a)) {
                    FileUtil.m412b(file);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public void m783a(boolean z) {
        m777b(z, false);
    }

    /* renamed from: a */
    public boolean m799a() {
        TbsLog.m394i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #1");
        try {
            File file = new File(FileUtil.m434a(this.f3769h, 4), TbsDownloader.getBackupFileName(true));
            if (file.exists()) {
                TbsLog.m394i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #2");
            } else {
                File b = TbsDownloader.m1001b(TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1));
                if (b != null && b.exists()) {
                    FileUtil.m411b(b, file);
                }
            }
            if (!C8626a.m380a(this.f3769h, file, 0L, TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1))) {
                return false;
            }
            TbsLog.m394i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #3");
            return C8579o.m732a().m690e(this.f3769h);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public boolean m782a(boolean z, boolean z2) {
        String str;
        boolean z3;
        File i;
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        if (Build.VERSION.SDK_INT == 23) {
            return false;
        }
        int i2 = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        int i3 = C8579o.m732a().m678i(this.f3769h);
        if (i2 == 0) {
            i2 = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            str = "by default key";
        } else {
            str = "by new key";
        }
        this.f3765a = str;
        if (!(i2 == 0 || i2 == i3)) {
            if (z2) {
                File a = TbsDownloader.m1014a(i2);
                if (a != null && a.exists()) {
                    File file = new File(FileUtil.m434a(this.f3769h, 4), TbsDownloader.getOverSea(this.f3769h) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false));
                    try {
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    if (TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1) {
                        FileUtil.m411b(a, file);
                        z3 = true;
                        i = m765i();
                        if (i != null || !i.exists() || !m788a(i)) {
                            m764j();
                            if (a != null && a.exists() && !C8626a.m380a(this.f3769h, a, 0L, i2) && a != null && a.exists()) {
                                FileUtil.m412b(a);
                            }
                        } else if (m780b(i2)) {
                            TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                            TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-214);
                            m771d(false);
                            if (z3) {
                                m796a(100, "use local backup apk in startDownload" + this.f3765a, true);
                                if (TbsDownloader.m1013a(this.f3769h)) {
                                    tbsLogReport = TbsLogReport.getInstance(this.f3769h);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                                } else {
                                    tbsLogReport = TbsLogReport.getInstance(this.f3769h);
                                    eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
                                }
                                tbsLogReport.eventReport(eventType, this.f3784w);
                                this.f3784w.resetArgs();
                            }
                            return true;
                        }
                    }
                }
                z3 = false;
                i = m765i();
                if (i != null) {
                }
                m764j();
                if (a != null) {
                    FileUtil.m412b(a);
                }
            }
            if (m773c(false, z2)) {
                TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-214);
                m771d(false);
                return true;
            } else if (!m769e(true) && !m769e(true)) {
                TbsLog.m396e(TbsDownloader.LOGTAG, "[TbsApkDownloader] delete file failed!");
                TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-301);
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m781b() {
        TbsLogReport.EventType eventType;
        TbsLogReport tbsLogReport;
        this.f3780s = true;
        if (TbsShareManager.isThirdPartyApp(this.f3769h)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.f3769h).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            if (TbsDownloader.m1013a(this.f3769h)) {
                tbsLogReport = TbsLogReport.getInstance(this.f3769h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.f3769h);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, tbsLogInfo);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x03f5, code lost:
        if (r38 == false) goto L_0x03f7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x03f7, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).mSyncMap.put(r6, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).commit();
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
        m796a(113, "tbsApkFileSize=" + r9 + "  but contentLength=" + r37.f3774m, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).setDownloadInterruptCode(-310);
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0655, code lost:
        if (r38 == false) goto L_0x03f7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x06dd, code lost:
        com.tencent.smtt.utils.TbsLog.m393i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...Canceled!", true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).setDownloadInterruptCode(-309);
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
        if (r37.f3766b == null) goto L_0x0736;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0717, code lost:
        if (m773c(true, r4) != false) goto L_0x0736;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0719, code lost:
        if (r38 != false) goto L_0x0729;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x071f, code lost:
        if (m778b(false) == false) goto L_0x0729;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0721, code lost:
        r32 = r4;
        r35 = r12;
        r10 = r31;
        r3 = true;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x0729, code lost:
        r37.f3781t = true;
        r32 = r4;
        r35 = r12;
        r3 = false;
        r10 = 0;
        r31 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x0736, code lost:
        r37.f3781t = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x073b, code lost:
        if (r37.f3766b == null) goto L_0x073f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x073d, code lost:
        r10 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x073f, code lost:
        r10 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0741, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).setDownloadInterruptCode(-311);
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
        com.tencent.smtt.utils.TbsLog.m393i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", true);
        m796a(112, "downloadFlow=" + r3 + " downloadMaxflow=" + r12, true);
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).setDownloadInterruptCode(-307);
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
        m781b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x08a9, code lost:
        if (com.tencent.smtt.sdk.QbSdk.f3386m == null) goto L_0x08b2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x08ab, code lost:
        com.tencent.smtt.sdk.QbSdk.f3386m.onDownloadFinish(111);
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x08b2, code lost:
        com.tencent.smtt.utils.TbsLog.m393i(com.tencent.smtt.sdk.TbsDownloader.LOGTAG, "Download is paused due to NOT_WIFI error!", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x08c0, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).setDownloadInterruptCode(-304);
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
        m789a(r14);
        m789a(r7);
        m789a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x098e, code lost:
        if (r37.f3781t != false) goto L_0x099b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x0990, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).setDownloadInterruptCode(-319);
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x099b, code lost:
        if (r38 != false) goto L_0x09b5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x099d, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).commit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0a35, code lost:
        if (r38 == false) goto L_0x0a37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:434:0x0a37, code lost:
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).mSyncMap.put(r8, java.lang.Long.valueOf(r18));
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).commit();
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
        com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r37.f3769h).commit();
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
    */
    public void m777b(boolean z, boolean z2) {
        boolean z3;
        int i;
        int i2;
        int i3;
        boolean z4;
        int i4;
        String str;
        int i5;
        long j;
        int responseCode;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        InputStream inputStream2;
        IOException e;
        FileOutputStream fileOutputStream2;
        InputStream inputStream3;
        boolean z5;
        int i6;
        String a;
        int i7;
        int i8;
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
        int i19;
        boolean z6;
        int i20;
        int i21;
        int i22;
        Map<String, Object> map;
        Long valueOf;
        int i23;
        String str2 = TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME;
        if (!C8579o.m732a().m701c(this.f3769h) || z) {
            int i24 = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            boolean z7 = true;
            boolean z8 = i24 == 1 || i24 == 2 || i24 == 4;
            if (z2 || !m782a(z, z8)) {
                this.f3764D = z;
                String str3 = null;
                this.f3770i = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null);
                String string = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, null);
                TbsLog.m393i(TbsDownloader.LOGTAG, "backupUrlStrings:" + string, true);
                this.f3766b = null;
                this.f3767c = 0;
                if (!z && string != null && !"".equals(string.trim())) {
                    this.f3766b = string.trim().split(C1047i.f649b);
                }
                TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mDownloadUrl=" + this.f3770i + " backupUrlStrings=" + string + " mLocation=" + this.f3772k + " mCanceled=" + this.f3780s + " mHttpRequest=" + this.f3782u);
                if (this.f3770i == null && this.f3772k == null) {
                    QbSdk.f3386m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-302);
                } else if (this.f3782u != null && !this.f3780s) {
                    QbSdk.f3386m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-303);
                } else if (z || !this.f3762B.contains(Apn.getWifiSSID(this.f3769h))) {
                    m767g();
                    TbsLog.m393i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...", true);
                    long downloadMaxflow = TbsDownloadConfig.getInstance(this.f3769h).getDownloadMaxflow();
                    SharedPreferences sharedPreferences = TbsDownloadConfig.getInstance(this.f3769h).mPreferences;
                    long j2 = 0;
                    String str4 = TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW;
                    j2 = sharedPreferences.getLong(str4, 0L);
                    this.f3763C = z ? f3759f : f3758e;
                    int i25 = 0;
                    while (true) {
                        if (this.f3778q > this.f3763C) {
                            break;
                        } else if (this.f3779r > 8) {
                            m796a(123, str3, z7);
                            TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-306);
                            break;
                        } else {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (!z) {
                                try {
                                    if (currentTimeMillis - TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getLong(str2, j2) > DateUtils.ONE_DAY_MILLIONS) {
                                        try {
                                            TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] OVER DOWNLOAD_PERIOD");
                                            TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(str2, Long.valueOf(currentTimeMillis));
                                            TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(str4, Long.valueOf(j2));
                                            TbsDownloadConfig.getInstance(this.f3769h).commit();
                                        } catch (Throwable th) {
                                            th = th;
                                            str = str2;
                                            z3 = z8;
                                            i22 = i25;
                                            str4 = str4;
                                            i23 = i22;
                                            i5 = i4;
                                            downloadMaxflow = downloadMaxflow;
                                            i25 = i23;
                                            i4 = i5;
                                            i25 = i25;
                                            i4 = i4;
                                            try {
                                                if (th instanceof SSLHandshakeException) {
                                                }
                                                str3 = null;
                                                th.printStackTrace();
                                                j2 = 0;
                                                m794a(0L);
                                                m796a(107, m785a(th), false);
                                                if (!this.f3780s) {
                                                }
                                            } finally {
                                                if (!z) {
                                                    TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(str4, Long.valueOf(j2));
                                                    TbsDownloadConfig.getInstance(this.f3769h).commit();
                                                }
                                            }
                                        }
                                    } else {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("[TbsApkDownloader.startDownload] downloadFlow=");
                                        j2 = j2;
                                        try {
                                            sb.append(j2);
                                            TbsLog.m394i(TbsDownloader.LOGTAG, sb.toString());
                                            if (j2 >= downloadMaxflow) {
                                                TbsLog.m393i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", z7);
                                                m796a(112, str3, z7);
                                                TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-307);
                                                if (!z) {
                                                    map = TbsDownloadConfig.getInstance(this.f3769h).mSyncMap;
                                                    valueOf = Long.valueOf(j2);
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            str = str2;
                                            z3 = z8;
                                            str4 = str4;
                                            downloadMaxflow = downloadMaxflow;
                                            j2 = j2;
                                            i25 = i25;
                                            i4 = i4;
                                            i25 = i25;
                                            i4 = i4;
                                            if (th instanceof SSLHandshakeException) {
                                            }
                                            str3 = null;
                                            th.printStackTrace();
                                            j2 = 0;
                                            m794a(0L);
                                            m796a(107, m785a(th), false);
                                            if (!this.f3780s) {
                                            }
                                        }
                                    }
                                    if (!FileUtil.m415b(this.f3769h)) {
                                        TbsLog.m393i(TbsDownloader.LOGTAG, "DownloadBegin FreeSpace too small", z7);
                                        m796a(105, str3, z7);
                                        TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-308);
                                        if (!z) {
                                            map = TbsDownloadConfig.getInstance(this.f3769h).mSyncMap;
                                            valueOf = Long.valueOf(j2);
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            try {
                                this.f3787z = z7;
                                String str5 = this.f3772k != null ? this.f3772k : this.f3770i;
                                TbsLog.m393i(TbsDownloader.LOGTAG, "try url:" + str5 + ",mRetryTimes:" + this.f3778q, z7);
                                if (!str5.equals(this.f3771j)) {
                                    this.f3784w.setDownloadUrl(str5);
                                }
                                this.f3771j = str5;
                                m786a(str5);
                                if (!this.f3777p) {
                                    try {
                                        long l = m762l();
                                        TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] range=" + l);
                                        int i26 = i25;
                                        try {
                                            if (this.f3774m <= 0) {
                                                TbsLog.m393i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...current" + l, z7);
                                                this.f3782u.setRequestProperty("Range", BytesRange.PREFIX + l + HelpFormatter.DEFAULT_OPT_PREFIX);
                                                j = l;
                                                i25 = i26;
                                            } else {
                                                TbsLog.m393i(TbsDownloader.LOGTAG, "#1 STEP 1/2 begin downloading...current/total=" + l + "/" + this.f3774m, true);
                                                HttpURLConnection httpURLConnection = this.f3782u;
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append(BytesRange.PREFIX);
                                                sb2.append(l);
                                                sb2.append(HelpFormatter.DEFAULT_OPT_PREFIX);
                                                j = l;
                                                sb2.append(this.f3774m);
                                                httpURLConnection.setRequestProperty("Range", sb2.toString());
                                                i25 = i26;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            str = str2;
                                            z3 = z8;
                                            i22 = i26 == 1 ? 1 : 0;
                                            str4 = str4;
                                            i23 = i22;
                                            i5 = i4;
                                            downloadMaxflow = downloadMaxflow;
                                            i25 = i23;
                                            i4 = i5;
                                            i25 = i25;
                                            i4 = i4;
                                            if (th instanceof SSLHandshakeException) {
                                            }
                                            str3 = null;
                                            th.printStackTrace();
                                            j2 = 0;
                                            m794a(0L);
                                            m796a(107, m785a(th), false);
                                            if (!this.f3780s) {
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        str = str2;
                                        z3 = z8;
                                        i22 = i25;
                                        str4 = str4;
                                        i23 = i22;
                                        i5 = i4;
                                        downloadMaxflow = downloadMaxflow;
                                        i25 = i23;
                                        i4 = i5;
                                        i25 = i25;
                                        i4 = i4;
                                        if (th instanceof SSLHandshakeException) {
                                        }
                                        str3 = null;
                                        th.printStackTrace();
                                        j2 = 0;
                                        m794a(0L);
                                        m796a(107, m785a(th), false);
                                        if (!this.f3780s) {
                                        }
                                    }
                                } else {
                                    i25 = i25;
                                    j = 0;
                                }
                                try {
                                    this.f3784w.setDownloadCancel(j == 0 ? 0 : 1);
                                    int apnType = Apn.getApnType(this.f3769h);
                                    String apnInfo = Apn.getApnInfo(this.f3769h);
                                    if (this.f3785x == null && this.f3786y == -1) {
                                        this.f3785x = apnInfo;
                                        this.f3786y = apnType;
                                    } else if (apnType != this.f3786y || !apnInfo.equals(this.f3785x)) {
                                        this.f3784w.setNetworkChange(0);
                                        this.f3785x = apnInfo;
                                        this.f3786y = apnType;
                                    }
                                    if (this.f3778q >= 1) {
                                        this.f3782u.addRequestProperty(HttpHeaders.REFERER, this.f3770i);
                                    }
                                    responseCode = this.f3782u.getResponseCode();
                                    TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] responseCode=" + responseCode);
                                    this.f3784w.setHttpCode(responseCode);
                                    if (!z && !TbsDownloader.getOverSea(this.f3769h) && ((Apn.getApnType(this.f3769h) != 3 || Apn.getApnType(this.f3769h) == 0) && !QbSdk.getDownloadWithoutWifi())) {
                                        m781b();
                                        if (QbSdk.f3386m != null) {
                                            QbSdk.f3386m.onDownloadFinish(111);
                                        }
                                        TbsLog.m393i(TbsDownloader.LOGTAG, "Download is canceled due to NOT_WIFI error!", false);
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    str = str2;
                                    z3 = z8;
                                    int i27 = i25 == 1 ? 1 : 0;
                                    boolean z9 = i25 == 1 ? 1 : 0;
                                    boolean z10 = i25 == 1 ? 1 : 0;
                                    i4 = i27;
                                    str4 = str4;
                                    downloadMaxflow = downloadMaxflow;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                str = str2;
                                z3 = z8;
                                str4 = str4;
                                int i28 = i25 == 1 ? 1 : 0;
                                boolean z11 = i25 == 1 ? 1 : 0;
                                boolean z12 = i25 == 1 ? 1 : 0;
                                boolean z13 = i25 == 1 ? 1 : 0;
                                boolean z14 = i25 == 1 ? 1 : 0;
                                boolean z15 = i25 == 1 ? 1 : 0;
                                boolean z16 = i25 == 1 ? 1 : 0;
                                boolean z17 = i25 == 1 ? 1 : 0;
                                boolean z18 = i25 == 1 ? 1 : 0;
                                boolean z19 = i25 == 1 ? 1 : 0;
                                boolean z20 = i25 == 1 ? 1 : 0;
                                boolean z21 = i25 == 1 ? 1 : 0;
                                i5 = i28;
                                i23 = i25;
                                downloadMaxflow = downloadMaxflow;
                                i25 = i23;
                                i4 = i5;
                                i25 = i25;
                                i4 = i4;
                                if (th instanceof SSLHandshakeException) {
                                }
                                str3 = null;
                                th.printStackTrace();
                                j2 = 0;
                                m794a(0L);
                                m796a(107, m785a(th), false);
                                if (!this.f3780s) {
                                }
                            }
                            if (this.f3780s) {
                                TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-309);
                            } else {
                                str4 = 200;
                                if (responseCode != 200) {
                                    str4 = 206;
                                    if (responseCode != 206) {
                                        if (responseCode < 300 || responseCode > 307) {
                                            m796a(102, String.valueOf(responseCode), false);
                                            if (responseCode == 416) {
                                                if (m773c(true, z8)) {
                                                    try {
                                                        TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-214);
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(str4, Long.valueOf(j2));
                                                            TbsDownloadConfig.getInstance(this.f3769h).commit();
                                                        }
                                                        z3 = z8;
                                                        i25 = 1;
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        str = str2;
                                                        z3 = z8;
                                                        str4 = str4;
                                                        downloadMaxflow = downloadMaxflow;
                                                        i25 = 1;
                                                        i25 = i25;
                                                        i4 = i4;
                                                        if ((th instanceof SSLHandshakeException) || z || this.f3766b == null || !m778b(false)) {
                                                            str3 = null;
                                                            th.printStackTrace();
                                                            j2 = 0;
                                                            m794a(0L);
                                                            m796a(107, m785a(th), false);
                                                            if (!this.f3780s) {
                                                                TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-309);
                                                            } else {
                                                                z8 = z3;
                                                            }
                                                        } else {
                                                            TbsLog.m396e(TbsDownloader.LOGTAG, "[startdownload]url:" + this.f3772k + " download exception：" + th.toString());
                                                            str3 = null;
                                                            m796a(125, null, true);
                                                            z8 = z3;
                                                            j2 = 0;
                                                        }
                                                        TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-316);
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(str4, Long.valueOf(j2));
                                                            TbsDownloadConfig.getInstance(this.f3769h).commit();
                                                        }
                                                        str4 = str4;
                                                        downloadMaxflow = downloadMaxflow;
                                                        z7 = true;
                                                        str2 = str;
                                                    }
                                                } else {
                                                    m769e(false);
                                                    TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-313);
                                                    if (!z) {
                                                    }
                                                }
                                            } else if ((responseCode == 403 || responseCode == 406) && this.f3774m == -1) {
                                                TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-314);
                                            } else {
                                                if (responseCode != 202) {
                                                    if (this.f3778q < this.f3763C && responseCode == 503) {
                                                        m794a(Long.parseLong(this.f3782u.getHeaderField(HttpHeaders.RETRY_AFTER)));
                                                        if (this.f3780s) {
                                                            TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-309);
                                                            if (!z) {
                                                            }
                                                        } else {
                                                            if (!z) {
                                                                TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(str4, Long.valueOf(j2));
                                                                TbsDownloadConfig.getInstance(this.f3769h).commit();
                                                            }
                                                            i25 = i25;
                                                            i4 = i4;
                                                        }
                                                    } else if (this.f3778q < this.f3763C && (responseCode == 408 || responseCode == 504 || responseCode == 502 || responseCode == 408)) {
                                                        m794a(0L);
                                                        if (this.f3780s) {
                                                            TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-309);
                                                            if (!z) {
                                                            }
                                                        } else {
                                                            if (!z) {
                                                                TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(str4, Long.valueOf(j2));
                                                                TbsDownloadConfig.getInstance(this.f3769h).commit();
                                                            }
                                                            i25 = i25;
                                                            i4 = i4;
                                                        }
                                                    } else if (m762l() > 0 || this.f3777p || responseCode == 410) {
                                                        break;
                                                    } else {
                                                        this.f3777p = true;
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(str4, Long.valueOf(j2));
                                                            TbsDownloadConfig.getInstance(this.f3769h).commit();
                                                        }
                                                        i25 = i25;
                                                        i4 = i4;
                                                    }
                                                }
                                                z7 = true;
                                                str3 = null;
                                                j2 = 0;
                                            }
                                        } else {
                                            String headerField = this.f3782u.getHeaderField("Location");
                                            if (!TextUtils.isEmpty(headerField)) {
                                                this.f3772k = headerField;
                                                this.f3779r++;
                                                if (!z) {
                                                    TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(str4, Long.valueOf(j2));
                                                    TbsDownloadConfig.getInstance(this.f3769h).commit();
                                                }
                                                i25 = i25;
                                                i4 = i4;
                                                z7 = true;
                                                str3 = null;
                                                j2 = 0;
                                            } else {
                                                m796a(124, null, true);
                                                TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-312);
                                                if (!z) {
                                                }
                                            }
                                        }
                                    }
                                }
                                this.f3774m = this.f3782u.getContentLength() + j;
                                TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mContentLength=" + this.f3774m);
                                this.f3784w.setPkgSize(this.f3774m);
                                long j3 = TbsDownloadConfig.getInstance(this.f3769h).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0L);
                                if (j3 == 0 || this.f3774m == j3) {
                                    try {
                                        TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] begin readResponse");
                                        try {
                                            inputStream3 = this.f3782u.getInputStream();
                                            if (inputStream3 == null) {
                                                z3 = z8;
                                                i25 = i25;
                                                str4 = str4;
                                                inputStream = null;
                                                fileOutputStream2 = null;
                                                break;
                                            }
                                            try {
                                                String contentEncoding = this.f3782u.getContentEncoding();
                                                try {
                                                    try {
                                                        try {
                                                            if (contentEncoding != null) {
                                                                try {
                                                                    if (contentEncoding.contains(HttpHeaderValues.GZIP)) {
                                                                        inputStream = new GZIPInputStream(inputStream3);
                                                                        byte[] bArr = new byte[8192];
                                                                        str = str2;
                                                                        fileOutputStream2 = new FileOutputStream(new File(this.f3773l, "x5.tbs.temp"), true);
                                                                        long currentTimeMillis2 = System.currentTimeMillis();
                                                                        i17 = i25;
                                                                        str4 = str4;
                                                                        long j4 = currentTimeMillis;
                                                                        long j5 = j;
                                                                        i18 = i4;
                                                                        while (true) {
                                                                            try {
                                                                                try {
                                                                                    if (!this.f3780s) {
                                                                                        try {
                                                                                            break;
                                                                                        } catch (IOException e2) {
                                                                                            e = e2;
                                                                                            i19 = i17;
                                                                                            z3 = z8;
                                                                                            inputStream2 = inputStream3;
                                                                                            downloadMaxflow = downloadMaxflow;
                                                                                            fileOutputStream = fileOutputStream2;
                                                                                            i20 = i18;
                                                                                            i15 = i19;
                                                                                            i21 = i20;
                                                                                            i25 = i15;
                                                                                            i4 = i21;
                                                                                            try {
                                                                                                e.printStackTrace();
                                                                                                if ((e instanceof SocketTimeoutException) && !(e instanceof SocketException)) {
                                                                                                    if (!z || FileUtil.m415b(this.f3769h)) {
                                                                                                        m794a(0L);
                                                                                                        if (m763k()) {
                                                                                                            i6 = 106;
                                                                                                            a = m785a(e);
                                                                                                            z5 = false;
                                                                                                        } else {
                                                                                                            z5 = false;
                                                                                                            i6 = 104;
                                                                                                            a = m785a(e);
                                                                                                        }
                                                                                                        m796a(i6, a, z5);
                                                                                                        m789a(fileOutputStream);
                                                                                                        m789a(inputStream);
                                                                                                        m789a(inputStream2);
                                                                                                        i10 = i25;
                                                                                                        i9 = i4;
                                                                                                        i8 = i25;
                                                                                                        i7 = i4;
                                                                                                    } else {
                                                                                                        m796a(105, "freespace=" + C8663p.m251a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.f3769h).getDownloadMinFreeSpace(), true);
                                                                                                        TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-308);
                                                                                                        m789a(fileOutputStream);
                                                                                                        m789a(inputStream);
                                                                                                        m789a(inputStream2);
                                                                                                    }
                                                                                                }
                                                                                                this.f3775n = 100000;
                                                                                                m794a(0L);
                                                                                                m796a(103, m785a(e), false);
                                                                                                m789a(fileOutputStream);
                                                                                                m789a(inputStream);
                                                                                                m789a(inputStream2);
                                                                                                i10 = i25;
                                                                                                i9 = i4;
                                                                                                i8 = i25;
                                                                                                i7 = i4;
                                                                                            } catch (Throwable th9) {
                                                                                                th = th9;
                                                                                                fileOutputStream2 = fileOutputStream;
                                                                                                inputStream3 = inputStream2;
                                                                                                m789a(fileOutputStream2);
                                                                                                m789a(inputStream);
                                                                                                m789a(inputStream3);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        i16 = i17;
                                                                                        try {
                                                                                            int read = inputStream.read(bArr, 0, 8192);
                                                                                            if (read <= 0) {
                                                                                                try {
                                                                                                    break;
                                                                                                } catch (IOException e3) {
                                                                                                    e = e3;
                                                                                                    z3 = z8;
                                                                                                    inputStream2 = inputStream3;
                                                                                                    downloadMaxflow = downloadMaxflow;
                                                                                                    fileOutputStream = fileOutputStream2;
                                                                                                    int i29 = i16;
                                                                                                    i25 = i29;
                                                                                                    i4 = i16;
                                                                                                    e.printStackTrace();
                                                                                                    if (e instanceof SocketTimeoutException) {
                                                                                                    }
                                                                                                    this.f3775n = 100000;
                                                                                                    m794a(0L);
                                                                                                    m796a(103, m785a(e), false);
                                                                                                    m789a(fileOutputStream);
                                                                                                    m789a(inputStream);
                                                                                                    m789a(inputStream2);
                                                                                                    i10 = i25;
                                                                                                    i9 = i4;
                                                                                                    i8 = i25;
                                                                                                    i7 = i4;
                                                                                                } catch (Throwable th10) {
                                                                                                    th = th10;
                                                                                                }
                                                                                            } else {
                                                                                                fileOutputStream2.write(bArr, 0, read);
                                                                                                fileOutputStream2.flush();
                                                                                                z3 = z8;
                                                                                                if (!z) {
                                                                                                    long j6 = j2 + read;
                                                                                                    if (j6 >= downloadMaxflow) {
                                                                                                        try {
                                                                                                            break;
                                                                                                        } catch (IOException e4) {
                                                                                                            e = e4;
                                                                                                            j2 = j6;
                                                                                                            inputStream2 = inputStream3;
                                                                                                            downloadMaxflow = downloadMaxflow;
                                                                                                            fileOutputStream = fileOutputStream2;
                                                                                                            i19 = i16;
                                                                                                            i20 = i16;
                                                                                                            i15 = i19;
                                                                                                            i21 = i20;
                                                                                                            i25 = i15;
                                                                                                            i4 = i21;
                                                                                                            e.printStackTrace();
                                                                                                            if (e instanceof SocketTimeoutException) {
                                                                                                            }
                                                                                                            this.f3775n = 100000;
                                                                                                            m794a(0L);
                                                                                                            m796a(103, m785a(e), false);
                                                                                                            m789a(fileOutputStream);
                                                                                                            m789a(inputStream);
                                                                                                            m789a(inputStream2);
                                                                                                            i10 = i25;
                                                                                                            i9 = i4;
                                                                                                            i8 = i25;
                                                                                                            i7 = i4;
                                                                                                        } catch (Throwable th11) {
                                                                                                            th = th11;
                                                                                                            m789a(fileOutputStream2);
                                                                                                            m789a(inputStream);
                                                                                                            m789a(inputStream3);
                                                                                                            throw th;
                                                                                                        }
                                                                                                    } else {
                                                                                                        j2 = j6;
                                                                                                        try {
                                                                                                            if (!FileUtil.m415b(this.f3769h)) {
                                                                                                                TbsLog.m393i(TbsDownloader.LOGTAG, "DownloadEnd FreeSpace too small ", true);
                                                                                                                m796a(105, "freespace=" + C8663p.m251a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.f3769h).getDownloadMinFreeSpace(), true);
                                                                                                                TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-308);
                                                                                                                break;
                                                                                                            }
                                                                                                        } catch (IOException e5) {
                                                                                                            e = e5;
                                                                                                            inputStream2 = inputStream3;
                                                                                                            downloadMaxflow = downloadMaxflow;
                                                                                                            fileOutputStream = fileOutputStream2;
                                                                                                            int i292 = i16;
                                                                                                            i25 = i292;
                                                                                                            i4 = i16;
                                                                                                            e.printStackTrace();
                                                                                                            if (e instanceof SocketTimeoutException) {
                                                                                                            }
                                                                                                            this.f3775n = 100000;
                                                                                                            m794a(0L);
                                                                                                            m796a(103, m785a(e), false);
                                                                                                            m789a(fileOutputStream);
                                                                                                            m789a(inputStream);
                                                                                                            m789a(inputStream2);
                                                                                                            i10 = i25;
                                                                                                            i9 = i4;
                                                                                                            i8 = i25;
                                                                                                            i7 = i4;
                                                                                                        } catch (Throwable th12) {
                                                                                                            th = th12;
                                                                                                            m789a(fileOutputStream2);
                                                                                                            m789a(inputStream);
                                                                                                            m789a(inputStream3);
                                                                                                            throw th;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                long j7 = read;
                                                                                                try {
                                                                                                    long a2 = m793a(j4, j7);
                                                                                                    long currentTimeMillis3 = System.currentTimeMillis();
                                                                                                    long j8 = j + j7;
                                                                                                    if (currentTimeMillis3 - currentTimeMillis2 > 1000) {
                                                                                                        StringBuilder sb3 = new StringBuilder();
                                                                                                        j4 = a2;
                                                                                                        sb3.append("#2 STEP 1/2 begin downloading...current/total=");
                                                                                                        sb3.append(j8);
                                                                                                        sb3.append("/");
                                                                                                        sb3.append(this.f3774m);
                                                                                                        TbsLog.m393i(TbsDownloader.LOGTAG, sb3.toString(), true);
                                                                                                        if (QbSdk.f3386m != null) {
                                                                                                            double d = j8;
                                                                                                            downloadMaxflow = downloadMaxflow;
                                                                                                            try {
                                                                                                                double d2 = this.f3774m;
                                                                                                                Double.isNaN(d);
                                                                                                                Double.isNaN(d2);
                                                                                                                QbSdk.f3386m.onDownloadProgress((int) ((d / d2) * 100.0d));
                                                                                                            } catch (IOException e6) {
                                                                                                                e = e6;
                                                                                                                inputStream2 = inputStream3;
                                                                                                                fileOutputStream = fileOutputStream2;
                                                                                                                int i2922 = i16;
                                                                                                                i25 = i2922;
                                                                                                                i4 = i16;
                                                                                                                e.printStackTrace();
                                                                                                                if (e instanceof SocketTimeoutException) {
                                                                                                                }
                                                                                                                this.f3775n = 100000;
                                                                                                                m794a(0L);
                                                                                                                m796a(103, m785a(e), false);
                                                                                                                m789a(fileOutputStream);
                                                                                                                m789a(inputStream);
                                                                                                                m789a(inputStream2);
                                                                                                                i10 = i25;
                                                                                                                i9 = i4;
                                                                                                                i8 = i25;
                                                                                                                i7 = i4;
                                                                                                            } catch (Throwable th13) {
                                                                                                                th = th13;
                                                                                                                m789a(fileOutputStream2);
                                                                                                                m789a(inputStream);
                                                                                                                m789a(inputStream3);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        } else {
                                                                                                            downloadMaxflow = downloadMaxflow;
                                                                                                        }
                                                                                                        if (!z && j8 - j5 > 1048576) {
                                                                                                            try {
                                                                                                                if (!TbsDownloader.getOverSea(this.f3769h) && ((Apn.getApnType(this.f3769h) != 3 || Apn.getApnType(this.f3769h) == 0) && !QbSdk.getDownloadWithoutWifi())) {
                                                                                                                    break;
                                                                                                                }
                                                                                                                j5 = j8;
                                                                                                            } catch (IOException e7) {
                                                                                                                e = e7;
                                                                                                                inputStream2 = inputStream3;
                                                                                                                fileOutputStream = fileOutputStream2;
                                                                                                                i25 = i16;
                                                                                                                i4 = i16;
                                                                                                                e.printStackTrace();
                                                                                                                if (e instanceof SocketTimeoutException) {
                                                                                                                    if (!z) {
                                                                                                                    }
                                                                                                                    m794a(0L);
                                                                                                                    if (m763k()) {
                                                                                                                    }
                                                                                                                    m796a(i6, a, z5);
                                                                                                                    m789a(fileOutputStream);
                                                                                                                    m789a(inputStream);
                                                                                                                    m789a(inputStream2);
                                                                                                                    i10 = i25;
                                                                                                                    i9 = i4;
                                                                                                                    i8 = i25;
                                                                                                                    i7 = i4;
                                                                                                                }
                                                                                                                this.f3775n = 100000;
                                                                                                                m794a(0L);
                                                                                                                m796a(103, m785a(e), false);
                                                                                                                m789a(fileOutputStream);
                                                                                                                m789a(inputStream);
                                                                                                                m789a(inputStream2);
                                                                                                                i10 = i25;
                                                                                                                i9 = i4;
                                                                                                                i8 = i25;
                                                                                                                i7 = i4;
                                                                                                            } catch (Throwable th14) {
                                                                                                                th = th14;
                                                                                                                m789a(fileOutputStream2);
                                                                                                                m789a(inputStream);
                                                                                                                m789a(inputStream3);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        }
                                                                                                        currentTimeMillis2 = currentTimeMillis3;
                                                                                                    } else {
                                                                                                        j4 = a2;
                                                                                                        downloadMaxflow = downloadMaxflow;
                                                                                                    }
                                                                                                    j = j8;
                                                                                                    i17 = i16;
                                                                                                    z8 = z3;
                                                                                                    i18 = i16;
                                                                                                } catch (IOException e8) {
                                                                                                    e = e8;
                                                                                                    inputStream2 = inputStream3;
                                                                                                    fileOutputStream = fileOutputStream2;
                                                                                                    i25 = i16;
                                                                                                    i4 = i16;
                                                                                                    e.printStackTrace();
                                                                                                    if (e instanceof SocketTimeoutException) {
                                                                                                    }
                                                                                                    this.f3775n = 100000;
                                                                                                    m794a(0L);
                                                                                                    m796a(103, m785a(e), false);
                                                                                                    m789a(fileOutputStream);
                                                                                                    m789a(inputStream);
                                                                                                    m789a(inputStream2);
                                                                                                    i10 = i25;
                                                                                                    i9 = i4;
                                                                                                    i8 = i25;
                                                                                                    i7 = i4;
                                                                                                } catch (Throwable th15) {
                                                                                                    th = th15;
                                                                                                    m789a(fileOutputStream2);
                                                                                                    m789a(inputStream);
                                                                                                    m789a(inputStream3);
                                                                                                    throw th;
                                                                                                }
                                                                                            }
                                                                                        } catch (IOException e9) {
                                                                                            e = e9;
                                                                                            z3 = z8;
                                                                                            inputStream2 = inputStream3;
                                                                                            fileOutputStream = fileOutputStream2;
                                                                                            i25 = i16;
                                                                                            i4 = i16;
                                                                                            e.printStackTrace();
                                                                                            if (e instanceof SocketTimeoutException) {
                                                                                            }
                                                                                            this.f3775n = 100000;
                                                                                            m794a(0L);
                                                                                            m796a(103, m785a(e), false);
                                                                                            m789a(fileOutputStream);
                                                                                            m789a(inputStream);
                                                                                            m789a(inputStream2);
                                                                                            i10 = i25;
                                                                                            i9 = i4;
                                                                                            i8 = i25;
                                                                                            i7 = i4;
                                                                                        } catch (Throwable th16) {
                                                                                            th = th16;
                                                                                            m789a(fileOutputStream2);
                                                                                            m789a(inputStream);
                                                                                            m789a(inputStream3);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th17) {
                                                                                    th = th17;
                                                                                }
                                                                            } catch (IOException e10) {
                                                                                e = e10;
                                                                                i16 = i17;
                                                                            }
                                                                        }
                                                                        if (z6) {
                                                                            int i30 = i25 == 1 ? 1 : 0;
                                                                            boolean z22 = i25 == 1 ? 1 : 0;
                                                                            boolean z23 = i25 == 1 ? 1 : 0;
                                                                            boolean z24 = i25 == 1 ? 1 : 0;
                                                                            boolean z25 = i25 == 1 ? 1 : 0;
                                                                            boolean z26 = i25 == 1 ? 1 : 0;
                                                                            boolean z27 = i25 == 1 ? 1 : 0;
                                                                            boolean z28 = i25 == 1 ? 1 : 0;
                                                                            boolean z29 = i25 == 1 ? 1 : 0;
                                                                            boolean z30 = i25 == 1 ? 1 : 0;
                                                                            boolean z31 = i25 == 1 ? 1 : 0;
                                                                            boolean z32 = i25 == 1 ? 1 : 0;
                                                                            boolean z33 = i25 == 1 ? 1 : 0;
                                                                            boolean z34 = i25 == 1 ? 1 : 0;
                                                                            boolean z35 = i25 == 1 ? 1 : 0;
                                                                            boolean z36 = i25 == 1 ? 1 : 0;
                                                                            boolean z37 = i25 == 1 ? 1 : 0;
                                                                            boolean z38 = i25 == 1 ? 1 : 0;
                                                                            boolean z39 = i25 == 1 ? 1 : 0;
                                                                            i25 = i30;
                                                                            break;
                                                                        }
                                                                        try {
                                                                            m789a(fileOutputStream2);
                                                                            m789a(inputStream);
                                                                            m789a(inputStream3);
                                                                            i10 = i25;
                                                                            i9 = i4;
                                                                            i8 = i25;
                                                                            i7 = i4;
                                                                        } catch (Throwable th18) {
                                                                            th = th18;
                                                                            i25 = i25;
                                                                            i4 = i4;
                                                                            if (th instanceof SSLHandshakeException) {
                                                                            }
                                                                            str3 = null;
                                                                            th.printStackTrace();
                                                                            j2 = 0;
                                                                            m794a(0L);
                                                                            m796a(107, m785a(th), false);
                                                                            if (!this.f3780s) {
                                                                            }
                                                                        }
                                                                    }
                                                                } catch (IOException e11) {
                                                                    e = e11;
                                                                    str = str2;
                                                                    z3 = z8;
                                                                    i15 = i25;
                                                                    str4 = str4;
                                                                    inputStream2 = inputStream3;
                                                                    downloadMaxflow = downloadMaxflow;
                                                                    inputStream = null;
                                                                    fileOutputStream = null;
                                                                    i21 = i4;
                                                                    i25 = i15;
                                                                    i4 = i21;
                                                                    e.printStackTrace();
                                                                    if (e instanceof SocketTimeoutException) {
                                                                    }
                                                                    this.f3775n = 100000;
                                                                    m794a(0L);
                                                                    m796a(103, m785a(e), false);
                                                                    m789a(fileOutputStream);
                                                                    m789a(inputStream);
                                                                    m789a(inputStream2);
                                                                    i10 = i25;
                                                                    i9 = i4;
                                                                    i8 = i25;
                                                                    i7 = i4;
                                                                } catch (Throwable th19) {
                                                                    th = th19;
                                                                    inputStream = null;
                                                                    fileOutputStream2 = null;
                                                                    m789a(fileOutputStream2);
                                                                    m789a(inputStream);
                                                                    m789a(inputStream3);
                                                                    throw th;
                                                                }
                                                            }
                                                            long currentTimeMillis22 = System.currentTimeMillis();
                                                            i17 = i25;
                                                            str4 = str4;
                                                            long j42 = currentTimeMillis;
                                                            long j52 = j;
                                                            i18 = i4;
                                                            while (true) {
                                                                if (!this.f3780s) {
                                                                }
                                                                j = j8;
                                                                i17 = i16;
                                                                z8 = z3;
                                                                i18 = i16;
                                                            }
                                                            if (z6) {
                                                            }
                                                        } catch (IOException e12) {
                                                            e = e12;
                                                            z3 = z8;
                                                            i16 = i25;
                                                            str4 = str4;
                                                        } catch (Throwable th20) {
                                                            th = th20;
                                                        }
                                                        fileOutputStream2 = new FileOutputStream(new File(this.f3773l, "x5.tbs.temp"), true);
                                                    } catch (IOException e13) {
                                                        e = e13;
                                                        z3 = z8;
                                                        int i31 = i25;
                                                        str4 = str4;
                                                        downloadMaxflow = downloadMaxflow;
                                                        inputStream2 = inputStream3;
                                                        i12 = i31;
                                                        i11 = i31;
                                                        fileOutputStream = null;
                                                        i25 = i12;
                                                        i4 = i11;
                                                        e.printStackTrace();
                                                        if (e instanceof SocketTimeoutException) {
                                                        }
                                                        this.f3775n = 100000;
                                                        m794a(0L);
                                                        m796a(103, m785a(e), false);
                                                        m789a(fileOutputStream);
                                                        m789a(inputStream);
                                                        m789a(inputStream2);
                                                        i10 = i25;
                                                        i9 = i4;
                                                        i8 = i25;
                                                        i7 = i4;
                                                    } catch (Throwable th21) {
                                                        th = th21;
                                                        fileOutputStream2 = null;
                                                        m789a(fileOutputStream2);
                                                        m789a(inputStream);
                                                        m789a(inputStream3);
                                                        throw th;
                                                    }
                                                    byte[] bArr2 = new byte[8192];
                                                    str = str2;
                                                } catch (IOException e14) {
                                                    e = e14;
                                                    str = str2;
                                                } catch (Throwable th22) {
                                                    th = th22;
                                                }
                                                inputStream = (contentEncoding == null || !contentEncoding.contains("deflate")) ? inputStream3 : new InflaterInputStream(inputStream3, new Inflater(true));
                                            } catch (IOException e15) {
                                                e = e15;
                                                str = str2;
                                                z3 = z8;
                                                int i32 = i25;
                                                str4 = str4;
                                                downloadMaxflow = downloadMaxflow;
                                                inputStream2 = inputStream3;
                                                i14 = i32;
                                                i13 = i32;
                                                inputStream = null;
                                                i12 = i14;
                                                i11 = i13;
                                                fileOutputStream = null;
                                                i25 = i12;
                                                i4 = i11;
                                                e.printStackTrace();
                                                if (e instanceof SocketTimeoutException) {
                                                }
                                                this.f3775n = 100000;
                                                m794a(0L);
                                                m796a(103, m785a(e), false);
                                                m789a(fileOutputStream);
                                                m789a(inputStream);
                                                m789a(inputStream2);
                                                i10 = i25;
                                                i9 = i4;
                                                i8 = i25;
                                                i7 = i4;
                                            } catch (Throwable th23) {
                                                th = th23;
                                                inputStream = null;
                                            }
                                        } catch (IOException e16) {
                                            e = e16;
                                            str = str2;
                                            z3 = z8;
                                            int i33 = i25;
                                            str4 = str4;
                                            downloadMaxflow = downloadMaxflow;
                                            i14 = i33;
                                            inputStream2 = null;
                                            i13 = i33;
                                        } catch (Throwable th24) {
                                            th = th24;
                                            inputStream = null;
                                            inputStream3 = null;
                                        }
                                    } catch (Throwable th25) {
                                        th = th25;
                                        i25 = i4;
                                        i4 = i4;
                                        if (th instanceof SSLHandshakeException) {
                                        }
                                        str3 = null;
                                        th.printStackTrace();
                                        j2 = 0;
                                        m794a(0L);
                                        m796a(107, m785a(th), false);
                                        if (!this.f3780s) {
                                        }
                                    }
                                } else {
                                    TbsLog.m393i(TbsDownloader.LOGTAG, "DownloadBegin tbsApkFileSize=" + j3 + "  but contentLength=" + this.f3774m, true);
                                    if (z || (!m759o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.f3769h)))) {
                                        break;
                                    } else if (this.f3766b == null || !m778b(false)) {
                                        break;
                                    } else {
                                        if (!z) {
                                            TbsDownloadConfig.getInstance(this.f3769h).mSyncMap.put(str4, Long.valueOf(j2));
                                            TbsDownloadConfig.getInstance(this.f3769h).commit();
                                        }
                                        i25 = i25;
                                        i4 = i4;
                                        z7 = true;
                                        str3 = null;
                                        j2 = 0;
                                    }
                                }
                            }
                        }
                    }
                    z3 = z8;
                    if (!this.f3780s) {
                        int i34 = i25;
                        if (this.f3781t) {
                            if (this.f3766b == null && i25 == 0) {
                                z4 = z3;
                                i3 = m773c(true, z4);
                            } else {
                                z4 = z3;
                                i3 = i25;
                            }
                            TbsLogReport.TbsLogInfo tbsLogInfo = this.f3784w;
                            int i35 = i3 == 1 ? 1 : 0;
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
                            tbsLogInfo.setUnpkgFlag(i35);
                            this.f3784w.setPatchUpdateFlag(!z4 ? i3 != 0 ? 1 : 2 : 0);
                            if (i3 != 0) {
                                m771d(true);
                                TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-317);
                                m796a(100, "success", true);
                                i34 = i3;
                            } else {
                                TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-318);
                                i2 = 0;
                                m769e(false);
                                i = i3;
                                TbsDownloadConfig instance = TbsDownloadConfig.getInstance(this.f3769h);
                                if (i == 0) {
                                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, Integer.valueOf(instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, i2) + 1));
                                } else {
                                    int i68 = instance.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, i2) + 1;
                                    instance.mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, Integer.valueOf(i68));
                                    if (i68 == instance.getDownloadFailedMaxRetrytimes()) {
                                        this.f3784w.setDownloadCancel(2);
                                    }
                                }
                                instance.commit();
                                this.f3784w.setDownFinalFlag(i);
                            }
                        }
                        i2 = 0;
                        i = i34;
                        TbsDownloadConfig instance2 = TbsDownloadConfig.getInstance(this.f3769h);
                        if (i == 0) {
                        }
                        instance2.commit();
                        this.f3784w.setDownFinalFlag(i);
                    }
                    m766h();
                } else {
                    TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] WIFI Unavailable");
                    QbSdk.f3386m.onDownloadFinish(110);
                    TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-304);
                }
            } else {
                TbsDownloader.f3492a = false;
            }
        } else {
            TbsDownloader.f3492a = false;
            TbsDownloadConfig.getInstance(this.f3769h).setDownloadInterruptCode(-322);
        }
    }

    /* renamed from: b */
    public boolean m778b(boolean z) {
        String[] strArr;
        int i;
        if ((z && !m759o() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.f3769h))) || (strArr = this.f3766b) == null || (i = this.f3767c) < 0 || i >= strArr.length) {
            return false;
        }
        this.f3767c = i + 1;
        this.f3772k = strArr[i];
        this.f3778q = 0;
        this.f3779r = 0;
        this.f3774m = -1L;
        this.f3777p = false;
        this.f3780s = false;
        this.f3781t = false;
        this.f3787z = false;
        return true;
    }

    /* renamed from: c */
    public int m774c(boolean z) {
        File a = m792a(this.f3769h);
        if (z) {
            if (a == null) {
                return 0;
            }
            return C8626a.m381a(this.f3769h, new File(a, TbsDownloader.getBackupFileName(true)));
        } else if (a == null) {
            return 0;
        } else {
            Context context = this.f3769h;
            return C8626a.m381a(context, new File(a, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)));
        }
    }

    /* renamed from: c */
    public void m776c() {
        m781b();
        m769e(false);
        m769e(true);
    }

    /* renamed from: d */
    public boolean m772d() {
        TbsLog.m394i(TbsDownloader.LOGTAG, "[TbsApkDownloader.isDownloadForeground] mIsDownloadForeground=" + this.f3764D);
        return this.f3764D;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m770e() {
        TbsLog.m394i(TbsDownloader.LOGTAG, "pauseDownload,isPause=" + this.f3768d + "isDownloading=" + TbsDownloader.isDownloading());
        if (!this.f3768d && TbsDownloader.isDownloading()) {
            m781b();
            this.f3768d = true;
            this.f3787z = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m768f() {
        TbsLog.m394i(TbsDownloader.LOGTAG, "resumeDownload,isPause=" + this.f3768d + "isDownloading=" + TbsDownloader.isDownloading());
        if (this.f3768d && TbsDownloader.isDownloading()) {
            this.f3768d = false;
            m783a(false);
        }
    }
}
