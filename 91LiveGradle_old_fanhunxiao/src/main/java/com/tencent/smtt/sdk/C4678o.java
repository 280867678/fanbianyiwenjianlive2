package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.C4725a;
import com.tencent.smtt.utils.C4726b;
import com.tencent.smtt.utils.C4759o;
import com.tencent.smtt.utils.C4762p;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import dalvik.system.DexClassLoader;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.util.Properties;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.o */
public class C4678o {

    /* renamed from: a */
    public static ThreadLocal<Integer> f2542a = new ThreadLocal<Integer>() {
        /* class com.tencent.smtt.sdk.C4678o.C46791 */

        /* renamed from: a */
        public Integer initialValue() {
            return 0;
        }
    };

    /* renamed from: b */
    static boolean f2543b = false;

    /* renamed from: c */
    static final FileFilter f2544c = new FileFilter() {
        /* class com.tencent.smtt.sdk.C4678o.C46802 */

        public boolean accept(File file) {
            String name = file.getName();
            if (name == null || name.endsWith(".jar_is_first_load_dex_flag_file")) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 21 && name.endsWith(".dex")) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 26 || !name.endsWith(".prof")) {
                return Build.VERSION.SDK_INT < 26 || !name.equals("oat");
            }
            return false;
        }
    };

    /* renamed from: d */
    private static C4678o f2545d;

    /* renamed from: i */
    private static final ReentrantLock f2546i = new ReentrantLock();

    /* renamed from: j */
    private static final Lock f2547j = new ReentrantLock();

    /* renamed from: l */
    private static FileLock f2548l = null;

    /* renamed from: m */
    private static Handler f2549m = null;

    /* renamed from: n */
    private static final Long[][] f2550n = {new Long[]{44006L, 39094008L}, new Long[]{44005L, 39094008L}, new Long[]{43910L, 38917816L}, new Long[]{44027L, 39094008L}, new Long[]{44028L, 39094008L}, new Long[]{44029L, 39094008L}, new Long[]{44030L, 39094008L}, new Long[]{44032L, 39094008L}, new Long[]{44033L, 39094008L}, new Long[]{44034L, 39094008L}, new Long[]{43909L, 38917816L}};

    /* renamed from: o */
    private static int f2551o = 0;

    /* renamed from: p */
    private static boolean f2552p = false;

    /* renamed from: e */
    private int f2553e = 0;

    /* renamed from: f */
    private FileLock f2554f;

    /* renamed from: g */
    private FileOutputStream f2555g;

    /* renamed from: h */
    private boolean f2556h = false;

    /* renamed from: k */
    private boolean f2557k = false;

    private C4678o() {
        if (f2549m == null) {
            f2549m = new Handler(HandlerThreadC4677n.m2627a().getLooper()) {
                /* class com.tencent.smtt.sdk.C4678o.HandlerC46813 */

                public void handleMessage(Message message) {
                    QbSdk.setTBSInstallingStatus(true);
                    int i = message.what;
                    if (i == 1) {
                        TbsLog.m2975i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE");
                        Object[] objArr = (Object[]) message.obj;
                        C4678o.this.m2643b((C4678o) ((Context) objArr[0]), (Context) ((String) objArr[1]), (String) ((Integer) objArr[2]).intValue());
                    } else if (i == 2) {
                        TbsLog.m2975i("TbsInstaller", "TbsInstaller--handleMessage--MSG_COPY_TBS_CORE");
                        Object[] objArr2 = (Object[]) message.obj;
                        C4678o.this.m2636a((C4678o) ((Context) objArr2[0]), (Context) objArr2[1], (Context) ((Integer) objArr2[2]).intValue());
                    } else if (i == 3) {
                        TbsLog.m2975i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE_EX");
                        Object[] objArr3 = (Object[]) message.obj;
                        C4678o.this.mo52367b((Context) objArr3[0], (Bundle) objArr3[1]);
                    } else if (i == 4) {
                        TbsLog.m2975i("TbsInstaller", "TbsInstaller--handleMessage--MSG_UNZIP_TBS_CORE");
                        Object[] objArr4 = (Object[]) message.obj;
                        C4678o.this.mo52368b((Context) objArr4[0], (File) objArr4[1], ((Integer) objArr4[2]).intValue());
                        QbSdk.setTBSInstallingStatus(false);
                        super.handleMessage(message);
                    }
                }
            };
        }
    }

    /* renamed from: A */
    private void m2628A(Context context) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--deleteOldCore");
        FileUtil.m2939a(mo52393q(context), false);
    }

    /* renamed from: B */
    private void m2629B(Context context) {
        int i;
        TbsLogReport tbsLogReport;
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--renameShareDir");
        File f = mo52380f(context, 0);
        File q = mo52393q(context);
        if (f == null || q == null) {
            TbsLog.m2975i("TbsInstaller", "renameTbsCoreShareDir return,tmpTbsCoreUnzipDir=" + f + "tbsSharePath=" + q);
            return;
        }
        boolean renameTo = f.renameTo(q);
        TbsLog.m2975i("TbsInstaller", "renameTbsCoreShareDir rename success=" + renameTo);
        if (context != null && TbsConfig.APP_WX.equals(context.getApplicationContext().getApplicationInfo().packageName)) {
            if (renameTo) {
                tbsLogReport = TbsLogReport.getInstance(context);
                i = TbsListener.ErrorCode.RENAME_SUCCESS;
            } else {
                tbsLogReport = TbsLogReport.getInstance(context);
                i = TbsListener.ErrorCode.RENAME_FAIL;
            }
            tbsLogReport.setInstallErrorCode(i, ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        m2652g(context, false);
    }

    /* renamed from: C */
    private void m2630C(Context context) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--renameTbsCoreCopyDir");
        File f = mo52380f(context, 1);
        File q = mo52393q(context);
        if (f != null && q != null) {
            f.renameTo(q);
            m2652g(context, false);
        }
    }

    /* renamed from: D */
    private void m2631D(Context context) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--renameTbsTpatchCoreDir");
        File f = mo52380f(context, 5);
        File q = mo52393q(context);
        if (f != null && q != null) {
            f.renameTo(q);
            m2652g(context, false);
        }
    }

    /* renamed from: E */
    private void m2632E(Context context) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--clearNewTbsCore");
        File f = mo52380f(context, 0);
        if (f != null) {
            FileUtil.m2939a(f, false);
        }
        C4676m.m2608a(context).mo52348c(0, 5);
        C4676m.m2608a(context).mo52347c(-1);
        QbSdk.m2321a(context, "TbsInstaller::clearNewTbsCore forceSysWebViewInner!");
    }

    /* renamed from: a */
    static synchronized C4678o m2633a() {
        C4678o oVar;
        synchronized (C4678o.class) {
            if (f2545d == null) {
                synchronized (C4678o.class) {
                    if (f2545d == null) {
                        f2545d = new C4678o();
                    }
                }
            }
            oVar = f2545d;
        }
        return oVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0088 A[SYNTHETIC, Splitter:B:24:0x0088] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    private void m2634a(int i, String str, Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        new File(str).delete();
        TbsLog.m2976i("TbsInstaller", "Local tbs apk(" + str + ") is deleted!", true);
        File file = new File(QbSdk.getTbsFolderDir(context), "core_unzip_tmp");
        if (file.canRead()) {
            File file2 = new File(file, "tbs.conf");
            Properties properties = new Properties();
            BufferedOutputStream bufferedOutputStream = null;
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                try {
                    properties.load(bufferedInputStream);
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
                    try {
                        properties.setProperty("tbs_local_installation", "true");
                        properties.store(bufferedOutputStream2, (String) null);
                        TbsLog.m2976i("TbsInstaller", "TBS_LOCAL_INSTALLATION is set!", true);
                        try {
                            bufferedOutputStream2.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = bufferedOutputStream2;
                        try {
                            th.printStackTrace();
                            if (bufferedOutputStream != null) {
                            }
                            if (bufferedInputStream != null) {
                            }
                        } catch (Throwable th3) {
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th.printStackTrace();
                    if (bufferedOutputStream != null) {
                    }
                    if (bufferedInputStream != null) {
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
                th.printStackTrace();
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m2635a(Context context) {
        String str;
        if (!m2658v(context)) {
            if (m2641a(context, "core_unzip_tmp")) {
                TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_TBS_UNZIP_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_UNZIP_FOLDER_NAME";
            } else if (m2641a(context, "core_share_backup_tmp")) {
                TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_BACKUP_TBSCORE_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_BACKUP_TBSCORE_FOLDER_NAME";
            } else if (m2641a(context, "core_copy_tmp")) {
                TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_TBS_COPY_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_COPY_FOLDER_NAME";
            } else {
                return;
            }
            TbsLog.m2973e("TbsInstaller", str);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02f1, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x02f2, code lost:
        r3 = r0;
        r16 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x02f7, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x02f8, code lost:
        r6 = r0;
        r9 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:?, code lost:
        r16.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0305, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0306, code lost:
        r0.printStackTrace();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:?, code lost:
        r16.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x04d5, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x04d6, code lost:
        r0.printStackTrace();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x02f1 A[ExcHandler: all (r0v9 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:80:0x02b3] */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0301 A[SYNTHETIC, Splitter:B:109:0x0301] */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x030d  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x03e0 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x042d  */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x0431  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0449  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0456  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x0484  */
    /* JADX WARNING: Removed duplicated region for block: B:158:0x048d  */
    /* JADX WARNING: Removed duplicated region for block: B:167:0x04d1 A[SYNTHETIC, Splitter:B:167:0x04d1] */
    @TargetApi(11)
    /* renamed from: a */
    private void m2636a(Context context, Context context2, int i) {
        File file;
        Exception exc;
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Properties properties;
        boolean z;
        boolean z2;
        File b;
        TbsLogReport instance;
        String str;
        int i2;
        SharedPreferences sharedPreferences;
        int i3;
        Exception exc2;
        BufferedInputStream bufferedInputStream2;
        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-524);
        if (!mo52374c(context2)) {
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread start!  tbsCoreTargetVer is " + i);
            if ((Build.VERSION.SDK_INT >= 11 ? context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).getInt("tbs_precheck_disable_version", -1) == i) {
                TbsLog.m2973e("TbsInstaller", "TbsInstaller-copyTbsCoreInThread -- version:" + i + " is disabled by preload_x5_check!");
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-525);
            } else if (!mo52395t(context2)) {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-526);
            } else {
                boolean tryLock = f2547j.tryLock();
                TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread #1 locked is " + tryLock);
                if (tryLock) {
                    f2546i.lock();
                    try {
                        int c = C4676m.m2608a(context2).mo52346c("copy_core_ver");
                        int b2 = C4676m.m2608a(context2).mo52342b("copy_status");
                        if (c == i) {
                            QbSdk.f2136m.onInstallFinish(TbsListener.ErrorCode.COPY_INSTALL_SUCCESS);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-528);
                            f2546i.unlock();
                            f2547j.unlock();
                            mo52365b();
                            return;
                        }
                        int i4 = mo52385i(context2);
                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread tbsCoreInstalledVer=" + i4);
                        if (i4 == i) {
                            QbSdk.f2136m.onInstallFinish(TbsListener.ErrorCode.COPY_INSTALL_SUCCESS);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-528);
                            TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread return have same version is " + i4);
                            f2546i.unlock();
                            f2547j.unlock();
                            mo52365b();
                            return;
                        }
                        int b3 = C4676m.m2608a(context2).mo52341b();
                        if ((b3 > 0 && i > b3) || (c > 0 && i > c)) {
                            mo52391o(context2);
                        }
                        if (b2 == 3 && i4 > 0 && (i > i4 || i == 88888888)) {
                            mo52391o(context2);
                            TbsLog.m2976i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread -- update TBS.....", true);
                            b2 = -1;
                        }
                        if (!FileUtil.m2955b(context2)) {
                            long a = C4762p.m3129a();
                            long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context2).getDownloadMinFreeSpace();
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-529);
                            TbsLogReport instance2 = TbsLogReport.getInstance(context2);
                            instance2.setInstallErrorCode(TbsListener.ErrorCode.ROM_NOT_ENOUGH, "rom is not enough when copying tbs core! curAvailROM=" + a + ",minReqRom=" + downloadMinFreeSpace);
                            f2546i.unlock();
                            f2547j.unlock();
                            mo52365b();
                        } else if (b2 <= 0 || (!TbsShareManager.isThirdPartyApp(context2) && TbsDownloader.m2352a(context2) && i != mo52384h(context2))) {
                            if (b2 == 0) {
                                int c2 = C4676m.m2608a(context2).mo52346c("copy_retry_num");
                                if (c2 > 2) {
                                    TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, "exceed copy retry num!");
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-530);
                                    f2546i.unlock();
                                    f2547j.unlock();
                                    mo52365b();
                                    return;
                                }
                                C4676m.m2608a(context2).mo52339a("copy_retry_num", c2 + 1);
                            }
                            File q = mo52393q(context);
                            file = (TbsShareManager.isThirdPartyApp(context2) || !TbsDownloader.m2352a(context2)) ? mo52380f(context2, 1) : mo52392p(context2);
                            if (q == null || file == null) {
                                if (q == null) {
                                    TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_SRCDIR_ERROR, "src-dir is null when copying tbs core!");
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-535);
                                }
                                if (file == null) {
                                    TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_TMPDIR_ERROR, "dst-dir is null when copying tbs core!");
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-536);
                                }
                            }
                            try {
                                C4676m.m2608a(context2).mo52337a(i, 0);
                                C4759o oVar = new C4759o();
                                oVar.mo52647a(q);
                                long currentTimeMillis = System.currentTimeMillis();
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-551);
                                boolean a2 = FileUtil.m2945a(q, file, f2544c);
                                if (TbsDownloader.m2352a(context2)) {
                                    TbsShareManager.m2423b(context2);
                                }
                                TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread time=" + (System.currentTimeMillis() - currentTimeMillis));
                                if (a2) {
                                    oVar.mo52649b(q);
                                    if (!oVar.mo52648a()) {
                                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread copy-verify fail!");
                                        FileUtil.m2939a(file, true);
                                        TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_SRCDIR_ERROR, "TbsCopy-Verify fail after copying tbs core!");
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-531);
                                        f2546i.unlock();
                                        f2547j.unlock();
                                        mo52365b();
                                        return;
                                    }
                                    try {
                                        File file2 = new File(file, "1");
                                        properties = new Properties();
                                        if (file2.exists()) {
                                            BufferedInputStream bufferedInputStream3 = new BufferedInputStream(new FileInputStream(file2));
                                            try {
                                                properties.load(bufferedInputStream3);
                                                bufferedInputStream2 = bufferedInputStream3;
                                                z = true;
                                            } catch (Exception e) {
                                                bufferedInputStream = bufferedInputStream3;
                                                exc2 = e;
                                                try {
                                                    exc2.printStackTrace();
                                                    if (bufferedInputStream != null) {
                                                    }
                                                    z = true;
                                                    if (z) {
                                                    }
                                                    z2 = true;
                                                    TbsLog.m2975i("TbsInstaller", "copyTbsCoreInThread - md5_check_success:" + z2);
                                                    if (z) {
                                                    }
                                                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success!");
                                                    m2652g(context2, true);
                                                    b = C4674l.m2578b(context);
                                                    C4674l.m2574a(new File(b, !TbsDownloader.getOverSea(context2) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)), context2);
                                                    C4676m.m2608a(context2).mo52337a(i, 1);
                                                    if (!this.f2557k) {
                                                    }
                                                    instance.setInstallErrorCode(i2, str);
                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-533);
                                                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success -- version:" + i);
                                                    if (Build.VERSION.SDK_INT < 11) {
                                                    }
                                                    try {
                                                        SharedPreferences.Editor edit = sharedPreferences.edit();
                                                        edit.putInt("tbs_preload_x5_counter", i3);
                                                        edit.putInt("tbs_preload_x5_recorder", i3);
                                                        edit.putInt("tbs_preload_x5_version", i);
                                                        edit.commit();
                                                    } catch (Throwable th2) {
                                                        TbsLog.m2973e("TbsInstaller", "Init tbs_preload_x5_counter#2 exception:" + Log.getStackTraceString(th2));
                                                    }
                                                    C4762p.m3130a(context2);
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    if (bufferedInputStream != null) {
                                                    }
                                                    throw th;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                bufferedInputStream = bufferedInputStream3;
                                                if (bufferedInputStream != null) {
                                                }
                                                throw th;
                                            }
                                        } else {
                                            z = false;
                                            bufferedInputStream2 = null;
                                        }
                                        if (bufferedInputStream2 != null) {
                                            try {
                                                bufferedInputStream2.close();
                                            } catch (IOException e2) {
                                                e2.printStackTrace();
                                            }
                                        }
                                    } catch (Exception e3) {
                                        exc2 = e3;
                                        bufferedInputStream = null;
                                        exc2.printStackTrace();
                                        if (bufferedInputStream != null) {
                                        }
                                        z = true;
                                        if (z) {
                                        }
                                        z2 = true;
                                        TbsLog.m2975i("TbsInstaller", "copyTbsCoreInThread - md5_check_success:" + z2);
                                        if (z) {
                                        }
                                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success!");
                                        m2652g(context2, true);
                                        b = C4674l.m2578b(context);
                                        C4674l.m2574a(new File(b, !TbsDownloader.getOverSea(context2) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)), context2);
                                        C4676m.m2608a(context2).mo52337a(i, 1);
                                        if (!this.f2557k) {
                                        }
                                        instance.setInstallErrorCode(i2, str);
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-533);
                                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success -- version:" + i);
                                        if (Build.VERSION.SDK_INT < 11) {
                                        }
                                        SharedPreferences.Editor edit2 = sharedPreferences.edit();
                                        edit2.putInt("tbs_preload_x5_counter", i3);
                                        edit2.putInt("tbs_preload_x5_recorder", i3);
                                        edit2.putInt("tbs_preload_x5_version", i);
                                        edit2.commit();
                                        C4762p.m3130a(context2);
                                    } catch (Throwable th5) {
                                    }
                                    if (z) {
                                        File[] listFiles = file.listFiles();
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-552);
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 >= listFiles.length) {
                                                break;
                                            }
                                            File file3 = listFiles[i5];
                                            if (!"1".equals(file3.getName()) && !file3.getName().endsWith(".dex") && !"tbs.conf".equals(file3.getName()) && !file3.isDirectory() && !file3.getName().endsWith(".prof")) {
                                                String a3 = C4725a.m2991a(file3);
                                                String property = properties.getProperty(file3.getName(), "");
                                                if (property.equals("") || !a3.equals(property)) {
                                                    TbsLog.m2973e("TbsInstaller", "md5_check_failure for (" + file3.getName() + ")" + " targetMd5:" + property + ", realMd5:" + a3);
                                                    z2 = false;
                                                } else {
                                                    TbsLog.m2975i("TbsInstaller", "md5_check_success for (" + file3.getName() + ")");
                                                }
                                            }
                                            i5++;
                                        }
                                    }
                                    z2 = true;
                                    TbsLog.m2975i("TbsInstaller", "copyTbsCoreInThread - md5_check_success:" + z2);
                                    if (z || z2) {
                                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success!");
                                        m2652g(context2, true);
                                        b = C4674l.m2578b(context);
                                        if (b != null && b.exists()) {
                                            C4674l.m2574a(new File(b, !TbsDownloader.getOverSea(context2) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)), context2);
                                        }
                                        C4676m.m2608a(context2).mo52337a(i, 1);
                                        if (!this.f2557k) {
                                            instance = TbsLogReport.getInstance(context2);
                                            str = "continueInstallWithout core success";
                                            i2 = TbsListener.ErrorCode.COPY_INSTALL_SUCCESS;
                                        } else {
                                            instance = TbsLogReport.getInstance(context2);
                                            str = "success";
                                            i2 = TbsListener.ErrorCode.COPY_INSTALL_SUCCESS;
                                        }
                                        instance.setInstallErrorCode(i2, str);
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-533);
                                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success -- version:" + i);
                                        if (Build.VERSION.SDK_INT < 11) {
                                            sharedPreferences = context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4);
                                            i3 = 0;
                                        } else {
                                            i3 = 0;
                                            sharedPreferences = context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0);
                                        }
                                        SharedPreferences.Editor edit22 = sharedPreferences.edit();
                                        edit22.putInt("tbs_preload_x5_counter", i3);
                                        edit22.putInt("tbs_preload_x5_recorder", i3);
                                        edit22.putInt("tbs_preload_x5_version", i);
                                        edit22.commit();
                                        C4762p.m3130a(context2);
                                    } else {
                                        TbsLog.m2973e("TbsInstaller", "copyTbsCoreInThread - md5 incorrect -> delete destTmpDir!");
                                        FileUtil.m2939a(file, true);
                                        TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_SRCDIR_ERROR, "TbsCopy-Verify md5 fail after copying tbs core!");
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-532);
                                        f2546i.unlock();
                                        f2547j.unlock();
                                        mo52365b();
                                    }
                                } else {
                                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread fail!");
                                    C4676m.m2608a(context2).mo52337a(i, 2);
                                    FileUtil.m2939a(file, false);
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-534);
                                    TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_FAIL, "copy fail!");
                                }
                            } catch (Exception e4) {
                                exc = e4;
                                try {
                                    TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_EXCEPTION, exc.toString());
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-537);
                                    try {
                                        FileUtil.m2939a(file, false);
                                        C4676m.m2608a(context2).mo52337a(0, -1);
                                    } catch (Exception e5) {
                                        TbsLog.m2973e("TbsInstaller", "[TbsInstaller-copyTbsCoreInThread] delete dstTmpDir throws exception:" + e5.getMessage() + "," + e5.getCause());
                                    }
                                } finally {
                                    f2546i.unlock();
                                    f2547j.unlock();
                                    mo52365b();
                                }
                            }
                        } else {
                            TbsLog.m2975i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread return have copied is " + mo52384h(context2));
                            f2546i.unlock();
                            f2547j.unlock();
                            mo52365b();
                        }
                    } catch (Exception e6) {
                        exc = e6;
                        file = null;
                        TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_EXCEPTION, exc.toString());
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-537);
                        FileUtil.m2939a(file, false);
                        C4676m.m2608a(context2).mo52337a(0, -1);
                    }
                } else {
                    mo52365b();
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-538);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m2639a(Context context, File file) {
        return m2640a(context, file, false);
    }

    /* renamed from: a */
    private boolean m2640a(Context context, File file, boolean z) {
        String[] list;
        TbsDownloadConfig instance;
        int i;
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-unzipTbs start");
        if (!FileUtil.m2960c(file)) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.APK_INVALID, "apk is invalid!");
            instance = TbsDownloadConfig.getInstance(context);
            i = -520;
        } else {
            try {
                File tbsFolderDir = QbSdk.getTbsFolderDir(context);
                File file2 = z ? new File(tbsFolderDir, "core_share_decouple") : new File(tbsFolderDir, "core_unzip_tmp");
                if (file2.exists() && !TbsDownloader.m2352a(context)) {
                    FileUtil.m2954b(file2);
                }
            } catch (Throwable th) {
                TbsLog.m2973e("TbsInstaller", "TbsInstaller-unzipTbs -- delete unzip folder if exists exception" + Log.getStackTraceString(th));
            }
            File f = z ? mo52380f(context, 2) : mo52380f(context, 0);
            if (f == null) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_DIR_ERROR, "tmp unzip dir is null!");
                instance = TbsDownloadConfig.getInstance(context);
                i = -521;
            } else {
                boolean z2 = true;
                try {
                    FileUtil.m2943a(f);
                    if (z) {
                        FileUtil.m2939a(f, true);
                    }
                    boolean a = FileUtil.m2944a(file, f);
                    if (a) {
                        a = m2642a(f, context);
                    }
                    if (z) {
                        for (String str : f.list()) {
                            File file3 = new File(f, str);
                            if (file3.getName().endsWith(".dex")) {
                                file3.delete();
                            }
                        }
                        try {
                            new File(m2656s(context), "x5.tbs").delete();
                        } catch (Exception unused) {
                        }
                    }
                    if (!a) {
                        FileUtil.m2954b(f);
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-522);
                        TbsLog.m2973e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#1! exist:" + f.exists());
                    } else {
                        m2652g(context, true);
                        if (z) {
                            File p = mo52392p(context);
                            FileUtil.m2939a(p, true);
                            f.renameTo(p);
                            TbsShareManager.m2423b(context);
                        }
                    }
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-unzipTbs done");
                    return a;
                } catch (IOException e) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_IO_ERROR, e);
                    if (f == null || !f.exists()) {
                        z2 = false;
                    }
                    if (z2 && f != null) {
                        FileUtil.m2954b(f);
                        TbsLog.m2973e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + f.exists());
                    }
                } catch (Exception e2) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, e2);
                    if (f == null || !f.exists()) {
                        z2 = false;
                    }
                    if (z2 && f != null) {
                        FileUtil.m2954b(f);
                        TbsLog.m2973e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + f.exists());
                    }
                } catch (Throwable th2) {
                    TbsLog.m2973e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:" + Log.getStackTraceString(th2));
                }
            }
        }
        instance.setInstallInterruptCode(i);
        return false;
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-unzipTbs done");
        return false;
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-unzipTbs done");
        return false;
    }

    /* renamed from: a */
    static boolean m2641a(Context context, String str) {
        String str2;
        File file = new File(QbSdk.getTbsFolderDir(context), str);
        if (!file.exists()) {
            str2 = "TbsInstaller-isPrepareTbsCore, #1";
        } else if (!new File(file, "tbs.conf").exists()) {
            str2 = "TbsInstaller-isPrepareTbsCore, #2";
        } else {
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-isPrepareTbsCore, #3");
            return true;
        }
        TbsLog.m2975i("TbsInstaller", str2);
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0068 A[SYNTHETIC, Splitter:B:27:0x0068] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0151 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0163 A[SYNTHETIC, Splitter:B:63:0x0163] */
    /* renamed from: a */
    private boolean m2642a(File file, Context context) {
        Throwable th;
        Properties properties;
        boolean z;
        boolean z2;
        Exception e;
        TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity - " + file + ", " + context);
        BufferedInputStream bufferedInputStream = null;
        try {
            File file2 = new File(file, "1");
            properties = new Properties();
            try {
                if (file2.exists()) {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2));
                    try {
                        properties.load(bufferedInputStream2);
                        bufferedInputStream = bufferedInputStream2;
                        z = true;
                    } catch (Exception e2) {
                        e = e2;
                        bufferedInputStream = bufferedInputStream2;
                        try {
                            e.printStackTrace();
                            if (bufferedInputStream != null) {
                            }
                            z = true;
                            TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity - need_check:" + z);
                            if (z) {
                            }
                            z2 = true;
                            TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity - md5_check_success:" + z2);
                            if (z) {
                            }
                            TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity success!");
                            return true;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedInputStream != null) {
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } else {
                    z = false;
                }
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
            } catch (Exception e5) {
                e = e5;
                e.printStackTrace();
                if (bufferedInputStream != null) {
                }
                z = true;
                TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity - need_check:" + z);
                if (z) {
                }
                z2 = true;
                TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity - md5_check_success:" + z2);
                if (z) {
                }
                TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity success!");
                return true;
            }
        } catch (Exception e6) {
            e = e6;
            properties = null;
            e.printStackTrace();
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            z = true;
            TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity - need_check:" + z);
            if (z) {
            }
            z2 = true;
            TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity - md5_check_success:" + z2);
            if (z) {
            }
            TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity success!");
            return true;
        }
        TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity - need_check:" + z);
        if (z) {
            File[] listFiles = file.listFiles();
            int i = 0;
            while (true) {
                if (i >= listFiles.length) {
                    break;
                }
                File file3 = listFiles[i];
                if (!"1".equals(file3.getName()) && !file3.getName().endsWith(".dex") && !"tbs.conf".equals(file3.getName()) && !file3.isDirectory() && !file3.getName().endsWith(".prof")) {
                    String a = C4725a.m2991a(file3);
                    String property = properties.getProperty(file3.getName(), "");
                    if (property.equals("") || !property.equals(a)) {
                        TbsLog.m2973e("TbsInstaller", "md5_check_failure for (" + file3.getName() + ")" + " targetMd5:" + property + ", realMd5:" + a);
                        z2 = false;
                    } else {
                        TbsLog.m2975i("TbsInstaller", "md5_check_success for (" + file3.getName() + ")");
                    }
                }
                i++;
            }
        }
        z2 = true;
        TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity - md5_check_success:" + z2);
        if (z || z2) {
            TbsLog.m2975i("TbsInstaller", "finalCheckForTbsCoreValidity success!");
            return true;
        }
        TbsLog.m2973e("TbsInstaller", "finalCheckForTbsCoreValidity - Verify failed after unzipping!");
        return false;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x04de A[SYNTHETIC, Splitter:B:152:0x04de] */
    @TargetApi(11)
    /* renamed from: b */
    private void m2643b(Context context, String str, int i) {
        boolean z;
        Throwable th;
        Throwable th2;
        boolean z2;
        int i2;
        int i3;
        int i4;
        SharedPreferences sharedPreferences;
        TbsLogReport instance;
        int u;
        String str2;
        String str3;
        String str4;
        String str5;
        String absolutePath;
        boolean z3;
        TbsLogReport instance2;
        String str6;
        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-501);
        boolean z4 = true;
        if (mo52374c(context)) {
            TbsLog.m2976i("TbsInstaller", "isTbsLocalInstalled --> no installation!", true);
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-502);
            return;
        }
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsApkPath=" + str);
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreTargetVer=" + i);
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread currentProcessId=" + Process.myPid());
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread currentThreadName=" + Thread.currentThread().getName());
        if ((Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).getInt("tbs_precheck_disable_version", -1) == i) {
            TbsLog.m2973e("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- version:" + i + " is disabled by preload_x5_check!");
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-503);
        } else if (!FileUtil.m2955b(context)) {
            long a = C4762p.m3129a();
            long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-504);
            TbsLogReport instance3 = TbsLogReport.getInstance(context);
            instance3.setInstallErrorCode(TbsListener.ErrorCode.ROM_NOT_ENOUGH, "rom is not enough when installing tbs core! curAvailROM=" + a + ",minReqRom=" + downloadMinFreeSpace);
        } else if (!mo52395t(context)) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-505);
        } else {
            boolean tryLock = f2547j.tryLock();
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread locked =" + tryLock);
            if (tryLock) {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-507);
                f2546i.lock();
                try {
                    int c = C4676m.m2608a(context).mo52346c("copy_core_ver");
                    int b = C4676m.m2608a(context).mo52341b();
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreCopyVer =" + c);
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreInstallVer =" + b);
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreTargetVer =" + i);
                    if ((b > 0 && i > b) || (c > 0 && i > c)) {
                        try {
                            mo52391o(context);
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    int c2 = C4676m.m2608a(context).mo52345c();
                    int i5 = mo52385i(context);
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread installStatus1=" + c2);
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreInstalledVer=" + i5);
                    if (c2 >= 0 && c2 < 2) {
                        TbsLog.m2976i("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- retry.....", true);
                        z2 = true;
                    } else if (c2 != 3 || i5 < 0 || (i <= i5 && i != 88888888)) {
                        z2 = false;
                    } else {
                        mo52391o(context);
                        TbsLog.m2976i("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- update TBS.....", true);
                        z2 = false;
                        c2 = -1;
                    }
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-508);
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread installStatus2=" + c2);
                    if (c2 < 1) {
                        TbsLog.m2976i("TbsInstaller", "STEP 2/2 begin installation.....", true);
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-509);
                        if (z2) {
                            int c3 = C4676m.m2608a(context).mo52346c("unzip_retry_num");
                            if (c3 > 10) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, "exceed unzip retry num!");
                                m2632E(context);
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-510);
                                try {
                                    f2546i.unlock();
                                    f2547j.unlock();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                                try {
                                    mo52365b();
                                    return;
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                    return;
                                }
                            } else {
                                C4676m.m2608a(context).mo52343b(c3 + 1);
                            }
                        }
                        if (str == null) {
                            str4 = C4676m.m2608a(context).mo52350d("install_apk_path");
                            if (str4 == null) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.APK_PATH_ERROR, "apk path is null!");
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-511);
                                try {
                                    f2546i.unlock();
                                    f2547j.unlock();
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                                try {
                                    mo52365b();
                                    return;
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                    return;
                                }
                            }
                        } else {
                            str4 = str;
                        }
                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreInThread apkPath =" + str4);
                        i2 = mo52371c(context, str4);
                        if (i2 == 0) {
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-512);
                            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.APK_VERSION_ERROR, "apk version is 0!");
                            try {
                                f2546i.unlock();
                                f2547j.unlock();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                            try {
                                mo52365b();
                                return;
                            } catch (Exception e6) {
                                e6.printStackTrace();
                                return;
                            }
                        } else {
                            C4676m.m2608a(context).mo52340a("install_apk_path", str4);
                            C4676m.m2608a(context).mo52348c(i2, 0);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-548);
                            if (TbsDownloader.m2352a(context)) {
                                if (!m2640a(context, new File(str4), true)) {
                                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, "unzipTbsApk failed", TbsLogReport.EventType.TYPE_INSTALL_DECOUPLE);
                                    try {
                                        f2546i.unlock();
                                        f2547j.unlock();
                                    } catch (Exception e7) {
                                        e7.printStackTrace();
                                    }
                                    try {
                                        mo52365b();
                                        return;
                                    } catch (Exception e8) {
                                        e8.printStackTrace();
                                        return;
                                    }
                                }
                            } else if (!m2639a(context, new File(str4))) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, "unzipTbsApk failed");
                                try {
                                    f2546i.unlock();
                                    f2547j.unlock();
                                } catch (Exception e9) {
                                    e9.printStackTrace();
                                }
                                try {
                                    mo52365b();
                                    return;
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                    return;
                                }
                            }
                            if (z2) {
                                int b2 = C4676m.m2608a(context).mo52342b("unlzma_status");
                                if (b2 > 5) {
                                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, "exceed unlzma retry num!");
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-553);
                                    m2632E(context);
                                    C4674l.m2580c(context);
                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, true);
                                    TbsDownloadConfig.getInstance(context).commit();
                                    try {
                                        f2546i.unlock();
                                        f2547j.unlock();
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                    }
                                    try {
                                        mo52365b();
                                        return;
                                    } catch (Exception e12) {
                                        e12.printStackTrace();
                                        return;
                                    }
                                } else {
                                    C4676m.m2608a(context).mo52351d(b2 + 1);
                                }
                            }
                            TbsLog.m2975i("TbsInstaller", "unlzma begin");
                            int i6 = TbsDownloadConfig.getInstance().mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                            if (mo52385i(context) != 0) {
                                Object a2 = QbSdk.m2318a(context, "can_unlzma", (Bundle) null);
                                if ((a2 == null || !(a2 instanceof Boolean)) ? false : ((Boolean) a2).booleanValue()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("responseCode", i6);
                                    if (TbsDownloader.m2352a(context)) {
                                        str5 = "unzip_temp_path";
                                        absolutePath = mo52392p(context).getAbsolutePath();
                                    } else {
                                        str5 = "unzip_temp_path";
                                        absolutePath = mo52380f(context, 0).getAbsolutePath();
                                    }
                                    bundle.putString(str5, absolutePath);
                                    Object a3 = QbSdk.m2318a(context, "unlzma", bundle);
                                    if (a3 == null) {
                                        TbsLog.m2975i("TbsInstaller", "unlzma return null");
                                        instance2 = TbsLogReport.getInstance(context);
                                        str6 = "unlzma is null";
                                    } else {
                                        if (a3 instanceof Boolean) {
                                            if (((Boolean) a3).booleanValue()) {
                                                TbsLog.m2975i("TbsInstaller", "unlzma success");
                                            } else {
                                                TbsLog.m2975i("TbsInstaller", "unlzma return false");
                                                instance2 = TbsLogReport.getInstance(context);
                                                str6 = "unlzma return false";
                                            }
                                        } else if (!(a3 instanceof Bundle)) {
                                            if (a3 instanceof Throwable) {
                                                TbsLog.m2975i("TbsInstaller", "unlzma failure because Throwable" + Log.getStackTraceString((Throwable) a3));
                                                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNLZMA_FAIURE, (Throwable) a3);
                                            }
                                            z3 = false;
                                            if (!z3) {
                                                try {
                                                    f2546i.unlock();
                                                    f2547j.unlock();
                                                } catch (Exception e13) {
                                                    e13.printStackTrace();
                                                }
                                                try {
                                                    mo52365b();
                                                    return;
                                                } catch (Exception e14) {
                                                    e14.printStackTrace();
                                                    return;
                                                }
                                            }
                                        }
                                        z3 = true;
                                        if (!z3) {
                                        }
                                    }
                                    instance2.setInstallErrorCode(TbsListener.ErrorCode.UNLZMA_FAIURE, str6);
                                    z3 = false;
                                    if (!z3) {
                                    }
                                }
                            }
                            TbsLog.m2975i("TbsInstaller", "unlzma finished");
                            C4676m.m2608a(context).mo52348c(i2, 1);
                            i3 = 2;
                        }
                    } else {
                        if (TbsDownloader.m2352a(context)) {
                            if (str == null) {
                                str3 = C4676m.m2608a(context).mo52350d("install_apk_path");
                                if (str3 == null) {
                                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.APK_PATH_ERROR, "apk path is null!");
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-511);
                                    try {
                                        f2546i.unlock();
                                        f2547j.unlock();
                                    } catch (Exception e15) {
                                        e15.printStackTrace();
                                    }
                                    try {
                                        mo52365b();
                                        return;
                                    } catch (Exception e16) {
                                        e16.printStackTrace();
                                        return;
                                    }
                                }
                            } else {
                                str3 = str;
                            }
                            m2640a(context, new File(str3), true);
                        }
                        i3 = 2;
                        i2 = 0;
                    }
                    if (c2 < i3) {
                        if (z2) {
                            int c4 = C4676m.m2608a(context).mo52346c("dexopt_retry_num");
                            if (c4 > 10) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, "exceed dexopt retry num!");
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-514);
                                m2632E(context);
                                try {
                                    f2546i.unlock();
                                    f2547j.unlock();
                                } catch (Exception e17) {
                                    e17.printStackTrace();
                                }
                                try {
                                    mo52365b();
                                    return;
                                } catch (Exception e18) {
                                    e18.printStackTrace();
                                    return;
                                }
                            } else {
                                C4676m.m2608a(context).mo52336a(c4 + 1);
                            }
                        }
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-549);
                        if (!m2655j(context, 0)) {
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-515);
                            try {
                                f2546i.unlock();
                                f2547j.unlock();
                            } catch (Exception e19) {
                                e19.printStackTrace();
                            }
                            try {
                                mo52365b();
                                return;
                            } catch (Exception e20) {
                                e20.printStackTrace();
                                return;
                            }
                        } else {
                            C4676m.m2608a(context).mo52348c(i2, 2);
                            TbsLog.m2976i("TbsInstaller", "STEP 2/2 installation completed! you can restart!", true);
                            TbsLog.m2975i("TbsInstaller", "STEP 2/2 installation completed! you can restart! version:" + i);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-516);
                            if (Build.VERSION.SDK_INT >= 11) {
                                sharedPreferences = context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4);
                                i4 = 0;
                            } else {
                                i4 = 0;
                                sharedPreferences = context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0);
                            }
                            try {
                                SharedPreferences.Editor edit = sharedPreferences.edit();
                                edit.putInt("tbs_preload_x5_counter", i4);
                                edit.putInt("tbs_preload_x5_recorder", i4);
                                edit.putInt("tbs_preload_x5_version", i);
                                edit.commit();
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-517);
                            } catch (Throwable th4) {
                                TbsLog.m2973e("TbsInstaller", "Init tbs_preload_x5_counter#1 exception:" + Log.getStackTraceString(th4));
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-518);
                            }
                            if (i == 88888888) {
                                m2634a(i, str, context);
                            }
                            if (this.f2557k) {
                                instance = TbsLogReport.getInstance(context);
                                u = m2657u(context);
                                str2 = "continueInstallWithout core success";
                            } else {
                                instance = TbsLogReport.getInstance(context);
                                u = m2657u(context);
                                str2 = "success";
                            }
                            instance.setInstallErrorCode(u, str2);
                        }
                    } else if (c2 == 2) {
                        try {
                            QbSdk.f2136m.onInstallFinish(200);
                        } catch (Throwable th5) {
                            th = th5;
                            z = true;
                        }
                    } else {
                        z4 = false;
                    }
                    try {
                        f2546i.unlock();
                        f2547j.unlock();
                    } catch (Exception e21) {
                        e21.printStackTrace();
                    }
                    try {
                        mo52365b();
                    } catch (Exception e22) {
                        e22.printStackTrace();
                    }
                    if (z4) {
                        QbSdk.f2136m.onInstallFinish(TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                    th = th2;
                    z = false;
                    try {
                        f2546i.unlock();
                        f2547j.unlock();
                    } catch (Exception e23) {
                        e23.printStackTrace();
                    }
                    try {
                        mo52365b();
                    } catch (Exception e24) {
                        e24.printStackTrace();
                    }
                    if (z) {
                        QbSdk.f2136m.onInstallFinish(TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
                    }
                    throw th;
                }
            } else {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-519);
                mo52365b();
            }
        }
    }

    /* renamed from: b */
    private boolean m2644b(Context context, File file) {
        try {
            File[] listFiles = file.listFiles(new FileFilter() {
                /* class com.tencent.smtt.sdk.C4678o.C46866 */

                public boolean accept(File file) {
                    return file.getName().endsWith(".jar");
                }
            });
            int length = listFiles.length;
            if (Build.VERSION.SDK_INT < 16 && context.getPackageName() != null && context.getPackageName().equalsIgnoreCase(TbsConfig.APP_DEMO)) {
                try {
                    Thread.sleep(5000);
                } catch (Exception unused) {
                }
            }
            ClassLoader classLoader = context.getClassLoader();
            for (int i = 0; i < length; i++) {
                TbsLog.m2975i("TbsInstaller", "jarFile: " + listFiles[i].getAbsolutePath());
                new DexClassLoader(listFiles[i].getAbsolutePath(), file.getAbsolutePath(), null, classLoader);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOPT_EXCEPTION, e.toString());
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
            return false;
        }
    }

    /* renamed from: c */
    private int m2645c(Context context, Bundle bundle) {
        TbsLogReport instance;
        int i;
        try {
            Bundle a = QbSdk.m2316a(context, bundle);
            TbsLog.m2975i("TbsInstaller", "tpatch finished,ret is" + a);
            int i2 = a.getInt("patch_result");
            if (i2 == 0) {
                String string = bundle.getString("new_apk_location");
                int i3 = bundle.getInt("new_core_ver");
                int a2 = mo52352a(new File(string));
                if (i3 != a2) {
                    TbsLog.m2975i("TbsInstaller", "version not equals!!!" + i3 + "patchVersion:" + a2);
                    TbsLogReport instance2 = TbsLogReport.getInstance(context);
                    instance2.setInstallErrorCode(TbsListener.ErrorCode.TPATCH_VERSION_FAILED, "version=" + i3 + ",patchVersion=" + a2);
                    return 1;
                }
                File file = new File(bundle.getString("backup_apk"));
                String a3 = C4726b.m2999a(context, true, file);
                if (!"3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a".equals(a3)) {
                    TbsLog.m2975i("TbsInstaller", "tpatch sig not equals!!!" + file + "signature:" + a3);
                    TbsLogReport instance3 = TbsLogReport.getInstance(context);
                    instance3.setInstallErrorCode(TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, "version=" + i3 + ",patchVersion=" + a2);
                    FileUtil.m2954b(file);
                    return 0;
                }
                if (TbsDownloader.m2352a(context)) {
                    TbsLog.m2975i("TbsInstaller", "Tpatch decouple success!");
                    instance = TbsLogReport.getInstance(context);
                    i = TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS;
                } else {
                    TbsLog.m2975i("TbsInstaller", "Tpatch success!");
                    instance = TbsLogReport.getInstance(context);
                    i = TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS;
                }
                instance.setInstallErrorCode(i, "");
                return 0;
            }
            String string2 = bundle.getString("new_apk_location");
            if (!TextUtils.isEmpty(string2)) {
                FileUtil.m2954b(new File(string2));
            }
            TbsLogReport instance4 = TbsLogReport.getInstance(context);
            instance4.setInstallErrorCode(i2, "tpatch fail,patch error_code=" + i2);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport instance5 = TbsLogReport.getInstance(context);
            instance5.setInstallErrorCode(TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, "patch exception" + Log.getStackTraceString(e));
            return 1;
        }
    }

    /* renamed from: c */
    private boolean m2646c(Context context, File file) {
        try {
            File file2 = new File(file, "tbs_sdk_extension_dex.jar");
            File file3 = new File(file, "tbs_sdk_extension_dex.dex");
            new DexClassLoader(file2.getAbsolutePath(), file.getAbsolutePath(), null, context.getClassLoader());
            String a = C4657d.m2532a(context, file3.getAbsolutePath());
            if (TextUtils.isEmpty(a)) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, "can not find oat command");
                return false;
            }
            File[] listFiles = file.listFiles(new FileFilter() {
                /* class com.tencent.smtt.sdk.C4678o.C46877 */

                public boolean accept(File file) {
                    return file.getName().endsWith(".jar");
                }
            });
            for (File file4 : listFiles) {
                String substring = file4.getName().substring(0, file4.getName().length() - 4);
                Runtime.getRuntime().exec("/system/bin/dex2oat " + a.replaceAll("tbs_sdk_extension_dex", substring) + " --dex-location=" + m2633a().mo52393q(context) + File.separator + substring + ".jar").waitFor();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, e);
            return false;
        }
    }

    /* renamed from: c */
    private synchronized boolean m2647c(Context context, boolean z) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch");
        boolean z2 = false;
        try {
            if (!mo52395t(context)) {
                return false;
            }
            boolean tryLock = f2546i.tryLock();
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch Locked =" + tryLock);
            if (tryLock) {
                try {
                    int b = C4676m.m2608a(context).mo52342b("tpatch_status");
                    int a = mo52354a(false, context);
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch copyStatus =" + b);
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer =" + a);
                    if (b == 1) {
                        if (a == 0) {
                            TbsLog.m2976i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer = 0", true);
                        } else if (z) {
                            TbsLog.m2976i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer != 0", true);
                        }
                        m2661y(context);
                        z2 = true;
                    }
                } finally {
                    f2546i.unlock();
                }
            }
            mo52365b();
            return z2;
        } catch (Throwable th) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.COPY_EXCEPTION, th.toString());
            QbSdk.m2321a(context, "TbsInstaller::enableTbsCoreFromTpatch exception:" + Log.getStackTraceString(th));
        }
    }

    /* renamed from: d */
    private synchronized boolean m2648d(Context context, boolean z) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy");
        boolean z2 = false;
        try {
            if (!mo52395t(context)) {
                return false;
            }
            boolean tryLock = f2546i.tryLock();
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy Locked =" + tryLock);
            if (tryLock) {
                try {
                    int b = C4676m.m2608a(context).mo52342b("copy_status");
                    int a = mo52354a(false, context);
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy copyStatus =" + b);
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer =" + a);
                    if (b == 1) {
                        if (a == 0) {
                            TbsLog.m2976i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer = 0", true);
                        } else if (z) {
                            TbsLog.m2976i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer != 0", true);
                        }
                        m2662z(context);
                        z2 = true;
                    }
                } finally {
                    f2546i.unlock();
                }
            }
            mo52365b();
            return z2;
        } catch (Throwable th) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.COPY_EXCEPTION, th.toString());
            QbSdk.m2321a(context, "TbsInstaller::enableTbsCoreFromCopy exception:" + Log.getStackTraceString(th));
        }
    }

    /* renamed from: e */
    private boolean m2649e(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    /* renamed from: e */
    private synchronized boolean m2650e(Context context, boolean z) {
        if (context != null) {
            if (TbsConfig.APP_WX.equals(context.getApplicationContext().getApplicationInfo().packageName)) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INSTALL_FROM_UNZIP, ConstantUtils.PLACEHOLDER_STR_ONE);
            }
        }
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip canRenameTmpDir =" + z);
        TbsLog.m2975i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #1 ");
        boolean z2 = false;
        try {
            if (!mo52395t(context)) {
                return false;
            }
            TbsLog.m2975i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #2 ");
            boolean tryLock = f2546i.tryLock();
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip locked=" + tryLock);
            if (tryLock) {
                try {
                    int c = C4676m.m2608a(context).mo52345c();
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip installStatus=" + c);
                    int a = mo52354a(false, context);
                    if (c == 2) {
                        TbsLog.m2975i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #4 ");
                        if (a == 0) {
                            TbsLog.m2976i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer = 0", false);
                        } else if (z) {
                            TbsLog.m2976i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer != 0", false);
                        }
                        m2660x(context);
                        z2 = true;
                    }
                } finally {
                    f2546i.unlock();
                }
            }
            mo52365b();
            return z2;
        } catch (Exception e) {
            QbSdk.m2321a(context, "TbsInstaller::enableTbsCoreFromUnzip Exception: " + e);
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    private synchronized boolean m2651f(Context context, boolean z) {
        return false;
    }

    /* renamed from: g */
    private void m2652g(Context context, boolean z) {
        if (context == null) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, "setTmpFolderCoreToRead context is null");
            return;
        }
        try {
            File file = new File(QbSdk.getTbsFolderDir(context), "tmp_folder_core_to_read.conf");
            if (!z) {
                FileUtil.m2954b(file);
            } else if (!file.exists()) {
                file.createNewFile();
            }
        } catch (Exception e) {
            TbsLogReport instance = TbsLogReport.getInstance(context);
            instance.setInstallErrorCode(TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, "setTmpFolderCoreToRead Exception message is " + e.getMessage() + " Exception cause is " + e.getCause());
        }
    }

    /* renamed from: h */
    private void m2653h(Context context, int i) {
        TbsLog.m2975i("TbsInstaller", "proceedTpatchStatus,result=" + i);
        if (i == 0) {
            if (TbsDownloader.m2352a(context)) {
                m2654i(context, 6);
            } else {
                m2652g(context, true);
                C4676m.m2608a(context).mo52344b(TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0), 1);
            }
        }
        QbSdk.setTBSInstallingStatus(false);
    }

    /* renamed from: i */
    private void m2654i(Context context, int i) {
        File f = m2633a().mo52380f(context, i);
        m2633a().m2652g(context, true);
        File p = mo52392p(context);
        FileUtil.m2939a(p, true);
        f.renameTo(p);
        TbsShareManager.m2423b(context);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00a0  */
    /* renamed from: j */
    private boolean m2655j(Context context, int i) {
        File file;
        boolean z;
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-doTbsDexOpt start - dirMode: " + i);
        boolean z2 = false;
        if (i != 0) {
            if (i == 1) {
                file = mo52380f(context, 1);
            } else if (i != 2) {
                try {
                    TbsLog.m2973e("TbsInstaller", "doDexoptOrDexoat mode error: " + i);
                    return false;
                } catch (Exception e) {
                    e.printStackTrace();
                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOPT_EXCEPTION, e.toString());
                }
            } else {
                file = mo52393q(context);
            }
        } else if (TbsDownloader.m2352a(context)) {
            return true;
        } else {
            file = mo52380f(context, 0);
        }
        try {
            String property = System.getProperty("java.vm.version");
            if (property != null && property.startsWith("2")) {
                z = true;
                boolean z3 = Build.VERSION.SDK_INT != 23;
                boolean z4 = TbsDownloadConfig.getInstance(context).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, false);
                if (z && z3 && !z4) {
                    z2 = true;
                }
                if (!z2 && m2646c(context, file)) {
                    TbsLog.m2975i("TbsInstaller", "doTbsDexOpt -- doDexoatForArtVm");
                    return true;
                } else if (!z) {
                    TbsLog.m2975i("TbsInstaller", "doTbsDexOpt -- is ART mode, skip!");
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
                    return true;
                } else {
                    TbsLog.m2975i("TbsInstaller", "doTbsDexOpt -- doDexoptForDavlikVM");
                    return m2644b(context, file);
                }
            }
        } catch (Throwable th) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, th);
        }
        z = false;
        if (Build.VERSION.SDK_INT != 23) {
        }
        boolean z42 = TbsDownloadConfig.getInstance(context).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, false);
        z2 = true;
        if (!z2) {
        }
        if (!z) {
        }
    }

    /* renamed from: s */
    static File m2656s(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_private");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* renamed from: u */
    private int m2657u(Context context) {
        boolean z = true;
        if (C4676m.m2608a(context).mo52349d() != 1) {
            z = false;
        }
        boolean a = TbsDownloader.m2352a(context);
        if (z) {
            return a ? TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS : TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS;
        }
        if (a) {
            return TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS;
        }
        return 200;
    }

    /* renamed from: v */
    private static boolean m2658v(Context context) {
        String str;
        if (context == null) {
            str = "TbsInstaller-getTmpFolderCoreToRead, #1";
        } else {
            try {
                if (new File(QbSdk.getTbsFolderDir(context), "tmp_folder_core_to_read.conf").exists()) {
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-getTmpFolderCoreToRead, #2");
                    return true;
                }
                TbsLog.m2975i("TbsInstaller", "TbsInstaller-getTmpFolderCoreToRead, #3");
                return false;
            } catch (Exception unused) {
                str = "TbsInstaller-getTmpFolderCoreToRead, #4";
            }
        }
        TbsLog.m2975i("TbsInstaller", str);
        return true;
    }

    /* renamed from: w */
    private boolean m2659w(Context context) {
        boolean z;
        TbsLog.m2975i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock #1 ");
        try {
            z = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            z = true;
        }
        TbsLog.m2975i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock #2  enabled is " + z);
        f2548l = !z ? C4714w.m2839a().mo52499b(context) : FileUtil.m2964f(context);
        if (f2548l == null) {
            TbsLog.m2975i("TbsInstaller", "getTbsCoreRenameFileLock## failed!");
            return false;
        }
        TbsLog.m2975i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock true ");
        return true;
    }

    /* renamed from: x */
    private void m2660x(Context context) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip");
        if (!m2659w(context)) {
            TbsLog.m2975i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m2628A(context);
            m2629B(context);
            TbsLog.m2975i("TbsInstaller", "after renameTbsCoreShareDir");
            if (!TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.m2975i("TbsInstaller", "prepare to shareTbsCore");
                TbsShareManager.m2420a(context);
            } else {
                TbsLog.m2975i("TbsInstaller", "is thirdapp and not chmod");
            }
            C4676m.m2608a(context).mo52336a(0);
            C4676m.m2608a(context).mo52343b(0);
            C4676m.m2608a(context).mo52351d(0);
            C4676m.m2608a(context).mo52339a("incrupdate_retry_num", 0);
            C4676m.m2608a(context).mo52348c(0, 3);
            C4676m.m2608a(context).mo52338a("");
            C4676m.m2608a(context).mo52339a("tpatch_num", 0);
            C4676m.m2608a(context).mo52347c(-1);
            if (!TbsShareManager.isThirdPartyApp(context)) {
                int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                if (i <= 0 || i == m2633a().mo52384h(context) || i != m2633a().mo52385i(context)) {
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip #1 deCoupleCoreVersion is " + i + " getTbsCoreShareDecoupleCoreVersion is " + m2633a().mo52384h(context) + " getTbsCoreInstalledVerInNolock is " + m2633a().mo52385i(context));
                } else {
                    mo52390n(context);
                }
            }
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsShareManager.writeCoreInfoForThirdPartyApp(context, mo52389m(context), true);
            }
            f2542a.set(0);
            f2551o = 0;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLogReport instance = TbsLogReport.getInstance(context);
            instance.setInstallErrorCode(TbsListener.ErrorCode.RENAME_EXCEPTION, "exception when renameing from unzip:" + th.toString());
            TbsLog.m2974e("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip Exception", true);
        }
        mo52382g(context);
    }

    /* renamed from: y */
    private void m2661y(Context context) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromTpatch");
        if (!m2659w(context)) {
            TbsLog.m2975i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m2628A(context);
            m2631D(context);
            TbsShareManager.m2420a(context);
            C4676m.m2608a(context).mo52344b(0, -1);
            C4676m.m2608a(context).mo52339a("tpatch_num", 0);
            f2542a.set(0);
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport instance = TbsLogReport.getInstance(context);
            instance.setInstallErrorCode(TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, "exception when renameing from tpatch:" + e.toString());
        }
        mo52382g(context);
    }

    /* renamed from: z */
    private void m2662z(Context context) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromCopy");
        if (!m2659w(context)) {
            TbsLog.m2975i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m2628A(context);
            m2630C(context);
            TbsShareManager.m2420a(context);
            C4676m.m2608a(context).mo52337a(0, 3);
            C4676m.m2608a(context).mo52339a("tpatch_num", 0);
            if (!TbsShareManager.isThirdPartyApp(context)) {
                int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                if (i <= 0 || i == m2633a().mo52384h(context) || i != m2633a().mo52385i(context)) {
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromCopy #1 deCoupleCoreVersion is " + i + " getTbsCoreShareDecoupleCoreVersion is " + m2633a().mo52384h(context) + " getTbsCoreInstalledVerInNolock is " + m2633a().mo52385i(context));
                } else {
                    mo52390n(context);
                }
            }
            f2542a.set(0);
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport instance = TbsLogReport.getInstance(context);
            instance.setInstallErrorCode(TbsListener.ErrorCode.RENAME_EXCEPTION, "exception when renameing from copy:" + e.toString());
        }
        mo52382g(context);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005b A[SYNTHETIC, Splitter:B:24:0x005b] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0062 A[SYNTHETIC, Splitter:B:30:0x0062] */
    /* renamed from: a */
    public int mo52352a(File file) {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsVersion  tbsShareDir is " + file);
            File file2 = new File(file, "tbs.conf");
            if (!file2.exists()) {
                return 0;
            }
            Properties properties = new Properties();
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2));
            try {
                properties.load(bufferedInputStream2);
                bufferedInputStream2.close();
                String property = properties.getProperty("tbs_core_version");
                if (property == null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return 0;
                }
                int parseInt = Integer.parseInt(property);
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused2) {
                }
                return parseInt;
            } catch (Exception unused3) {
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                }
                return 0;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                }
                throw th;
            }
        } catch (Exception unused4) {
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException unused5) {
                }
            }
            return 0;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException unused6) {
                }
            }
            throw th;
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x004b A[SYNTHETIC, Splitter:B:27:0x004b] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0052 A[SYNTHETIC, Splitter:B:33:0x0052] */
    /* renamed from: a */
    public int mo52353a(String str) {
        Throwable th;
        if (str == null) {
            return 0;
        }
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(new File(str), "tbs.conf");
            if (!file.exists()) {
                return 0;
            }
            Properties properties = new Properties();
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream2);
                bufferedInputStream2.close();
                String property = properties.getProperty("tbs_core_version");
                if (property == null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return 0;
                }
                int parseInt = Integer.parseInt(property);
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused2) {
                }
                return parseInt;
            } catch (Exception unused3) {
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                }
                return 0;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                }
                throw th;
            }
        } catch (Exception unused4) {
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException unused5) {
                }
            }
            return 0;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException unused6) {
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    public int mo52354a(boolean z, Context context) {
        if (z || f2542a.get().intValue() <= 0) {
            f2542a.set(Integer.valueOf(mo52385i(context)));
        }
        return f2542a.get().intValue();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public File mo52355a(Context context, int i, boolean z) {
        String str;
        String str2;
        File tbsFolderDir = QbSdk.getTbsFolderDir(context);
        switch (i) {
            case 0:
                str = "core_unzip_tmp";
                break;
            case 1:
                str = "core_copy_tmp";
                break;
            case 2:
                str = "core_unzip_tmp_decouple";
                break;
            case 3:
                str = "core_share_backup";
                break;
            case 4:
                str = "core_share_backup_tmp";
                break;
            case 5:
                str = "tpatch_tmp";
                break;
            case 6:
                str = "tpatch_decouple_tmp";
                break;
            default:
                str = "";
                break;
        }
        TbsLog.m2975i("TbsInstaller", "type=" + i + "needMakeDir=" + z + "folder=" + str);
        File file = new File(tbsFolderDir, str);
        if (!file.isDirectory()) {
            if (!z) {
                str2 = "getCoreDir,no need mkdir";
            } else if (!file.mkdir()) {
                str2 = "getCoreDir,mkdir false";
            }
            TbsLog.m2975i("TbsInstaller", str2);
            return null;
        }
        return file;
    }

    /* renamed from: a */
    public void mo52356a(Context context, int i) {
        m2652g(context, true);
        C4676m.m2608a(context).mo52348c(i, 2);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52357a(Context context, Bundle bundle) {
        if (bundle != null && context != null) {
            Object[] objArr = {context, bundle};
            Message message = new Message();
            message.what = 3;
            message.obj = objArr;
            f2549m.sendMessage(message);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52358a(Context context, File file, int i) {
        TbsLog.m2975i("TbsInstaller", "unzipTbsCoreToThirdAppTmp,ctx=" + context + "File=" + file + "coreVersion=" + i);
        if (file != null && context != null) {
            Object[] objArr = {context, file, Integer.valueOf(i)};
            Message message = new Message();
            message.what = 4;
            message.obj = objArr;
            f2549m.sendMessage(message);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52359a(Context context, String str, int i) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCore tbsApkPath=" + str);
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCore tbsCoreTargetVer=" + i);
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCore currentThreadName=" + Thread.currentThread().getName());
        Object[] objArr = {context, str, Integer.valueOf(i)};
        Message message = new Message();
        message.what = 1;
        message.obj = objArr;
        f2549m.sendMessage(message);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52360a(Context context, boolean z) {
        int i;
        int i2;
        int i3;
        String str;
        int i4;
        boolean z2 = true;
        if (z) {
            this.f2557k = true;
        }
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentThreadName=" + Thread.currentThread().getName());
        if (mo52395t(context)) {
            if (f2546i.tryLock()) {
                try {
                    i = C4676m.m2608a(context).mo52345c();
                    i4 = C4676m.m2608a(context).mo52341b();
                    str = C4676m.m2608a(context).mo52350d("install_apk_path");
                    i3 = C4676m.m2608a(context).mo52346c("copy_core_ver");
                    i2 = C4676m.m2608a(context).mo52342b("copy_status");
                } finally {
                    f2546i.unlock();
                }
            } else {
                str = null;
                i = -1;
                i4 = 0;
                i3 = 0;
                i2 = -1;
            }
            mo52365b();
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-continueInstallTbsCore installStatus=" + i);
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreInstallVer=" + i4);
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsApkPath=" + str);
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreCopyVer=" + i3);
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-continueInstallTbsCore copyStatus=" + i2);
            if (TbsShareManager.isThirdPartyApp(context)) {
                mo52373c(context, TbsShareManager.m2418a(context, false));
                return;
            }
            int i5 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            if (!(i5 == 1 || i5 == 2 || i5 == 4)) {
                z2 = false;
            }
            if (!(z2 || i5 == 0 || i5 == 5)) {
                Bundle bundle = new Bundle();
                bundle.putInt("operation", 10001);
                mo52357a(context, bundle);
            }
            if (i > -1 && i < 2) {
                mo52359a(context, str, i4);
            }
            if (i2 == 0) {
                mo52370b(context, i3);
            }
        }
    }

    /* renamed from: a */
    public synchronized boolean mo52361a(final Context context, final Context context2) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp");
        if (f2552p) {
            return true;
        }
        f2552p = true;
        new Thread() {
            /* class com.tencent.smtt.sdk.C4678o.C46824 */

            public void run() {
                File file;
                C4678o oVar;
                Context context;
                TbsLog.m2975i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp thread start");
                try {
                    if (context2 == null) {
                        file = new File(TbsShareManager.getHostCorePathAppDefined());
                    } else {
                        if (!TbsShareManager.isThirdPartyApp(context)) {
                            oVar = C4678o.this;
                            context = context2;
                        } else if (TbsShareManager.m2425c(context) == null || !TbsShareManager.m2425c(context).contains("decouple")) {
                            oVar = C4678o.this;
                            context = context2;
                        } else {
                            file = C4678o.this.mo52392p(context2);
                        }
                        file = oVar.mo52393q(context);
                    }
                    File q = C4678o.this.mo52393q(context);
                    int i = Build.VERSION.SDK_INT;
                    if (i != 19 && i < 21) {
                        FileUtil.m2945a(file, q, new FileFilter() {
                            /* class com.tencent.smtt.sdk.C4678o.C46824.C46831 */

                            public boolean accept(File file) {
                                return file.getName().endsWith(".dex");
                            }
                        });
                    }
                    FileUtil.m2945a(file, q, new FileFilter() {
                        /* class com.tencent.smtt.sdk.C4678o.C46824.C46842 */

                        public boolean accept(File file) {
                            return file.getName().endsWith("tbs.conf");
                        }
                    });
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp thread done");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.start();
        return true;
    }

    /* renamed from: a */
    public boolean mo52362a(Context context, File[] fileArr) {
        return false;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public Context mo52363b(Context context, String str) {
        try {
            if (context.getPackageName() == str || !TbsPVConfig.getInstance(context).isEnableNoCoreGray()) {
                return context.createPackageContext(str, 2);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public File mo52364b(Context context, Context context2) {
        File file = new File(QbSdk.getTbsFolderDir(context2), "core_share");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        TbsLog.m2975i("TbsInstaller", "getTbsCoreShareDir,mkdir false");
        return null;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void mo52365b() {
        if (this.f2553e <= 0) {
            TbsLog.m2975i("TbsInstaller", "releaseTbsInstallingFileLock currentTbsFileLockStackCount=" + this.f2553e + "call stack:" + Log.getStackTraceString(new Throwable()));
        } else if (this.f2553e > 1) {
            TbsLog.m2975i("TbsInstaller", "releaseTbsInstallingFileLock with skip");
            this.f2553e--;
        } else {
            if (this.f2553e == 1) {
                TbsLog.m2975i("TbsInstaller", "releaseTbsInstallingFileLock without skip");
                FileUtil.m2941a(this.f2554f, this.f2555g);
                this.f2553e = 0;
            }
        }
    }

    /* renamed from: b */
    public void mo52366b(Context context) {
        m2652g(context, true);
        C4676m.m2608a(context).mo52348c(mo52384h(context), 2);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x031a  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x031e  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x0433  */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x0438  */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x04a2  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x04a6  */
    /* renamed from: b */
    public void mo52367b(Context context, Bundle bundle) {
        int i;
        Bundle bundle2;
        Throwable th;
        int i2;
        String str;
        Exception e;
        int i3;
        String str2;
        TbsLogReport tbsLogReport;
        int i4;
        String str3;
        TbsLogReport tbsLogReport2;
        int i5;
        String str4;
        TbsLogReport tbsLogReport3;
        TbsLog.m2975i("TbsInstaller", "TbsInstaller installLocalTbsCoreExInThreadthread " + Thread.currentThread().getName() + Log.getStackTraceString(new Throwable()));
        if (mo52374c(context)) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-539);
            return;
        }
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread");
        if (bundle != null && context != null) {
            if (!FileUtil.m2955b(context)) {
                long a = C4762p.m3129a();
                long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.ROM_NOT_ENOUGH, "rom is not enough when patching tbs core! curAvailROM=" + a + ",minReqRom=" + downloadMinFreeSpace);
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-540);
            } else if (!mo52395t(context)) {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-541);
            } else {
                boolean tryLock = f2547j.tryLock();
                TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread locked=" + tryLock);
                if (tryLock) {
                    int i6 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                    try {
                        QbSdk.setTBSInstallingStatus(true);
                        if (i6 == 5) {
                            try {
                                int c = m2645c(context, bundle);
                                if (c == 1) {
                                    try {
                                        C4676m.m2608a(context).mo52339a("tpatch_num", C4676m.m2608a(context).mo52346c("tpatch_num") + 1);
                                    } catch (Exception e2) {
                                        e = e2;
                                        i = c;
                                        bundle2 = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        i = c;
                                        bundle2 = null;
                                        f2547j.unlock();
                                        mo52365b();
                                        if (i6 != 5) {
                                        }
                                    }
                                }
                                f2547j.unlock();
                                mo52365b();
                                if (i6 == 5) {
                                    m2653h(context, c);
                                    return;
                                }
                                if (c == 0) {
                                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                    C4676m.m2608a(context).mo52339a("incrupdate_retry_num", 0);
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                    C4676m.m2608a(context).mo52348c(0, -1);
                                    C4676m.m2608a(context).mo52347c(1);
                                    Bundle bundle3 = null;
                                    String string = bundle3.getString("apk_path");
                                    C4674l.m2574a(new File(string), context);
                                    m2643b(context, string, bundle3.getInt("tbs_core_ver"));
                                    if (TbsDownloader.m2352a(context)) {
                                        C4676m.m2608a(context).mo52347c(-1);
                                    }
                                } else if (c == 2) {
                                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                } else {
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                    TbsDownloadConfig.getInstance(context).commit();
                                    if (TbsDownloader.m2352a(context)) {
                                        tbsLogReport3 = TbsLogReport.getInstance(context);
                                        str4 = "decouple incrUpdate fail! patch ret=" + c;
                                        i5 = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                    } else {
                                        tbsLogReport3 = TbsLogReport.getInstance(context);
                                        str4 = "incrUpdate fail! patch ret=" + c;
                                        i5 = TbsListener.ErrorCode.INCR_UPDATE_FAIL;
                                    }
                                    tbsLogReport3.setInstallErrorCode(i5, str4);
                                }
                                QbSdk.setTBSInstallingStatus(false);
                            } catch (Exception e3) {
                                e = e3;
                                bundle2 = null;
                                i = 2;
                                try {
                                    TbsLog.m2975i("TbsInstaller", "installLocalTbsCoreExInThread exception:" + Log.getStackTraceString(e));
                                    e.printStackTrace();
                                } catch (Throwable th3) {
                                    th = th3;
                                    f2547j.unlock();
                                    mo52365b();
                                    if (i6 != 5) {
                                    }
                                }
                                try {
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, e.toString());
                                    f2547j.unlock();
                                    mo52365b();
                                    if (i6 != 5) {
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    i = 1;
                                    f2547j.unlock();
                                    mo52365b();
                                    if (i6 != 5) {
                                        m2653h(context, i);
                                        return;
                                    }
                                    if (i == 0) {
                                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                        C4676m.m2608a(context).mo52339a("incrupdate_retry_num", 0);
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                        C4676m.m2608a(context).mo52348c(0, -1);
                                        C4676m.m2608a(context).mo52347c(1);
                                        String string2 = bundle2.getString("apk_path");
                                        C4674l.m2574a(new File(string2), context);
                                        m2643b(context, string2, bundle2.getInt("tbs_core_ver"));
                                        if (TbsDownloader.m2352a(context)) {
                                            C4676m.m2608a(context).mo52347c(-1);
                                        }
                                    } else if (i != 2) {
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                        TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                        TbsDownloadConfig.getInstance(context).commit();
                                        boolean a2 = TbsDownloader.m2352a(context);
                                        TbsLogReport instance = TbsLogReport.getInstance(context);
                                        if (a2) {
                                            str = "decouple incrUpdate fail! patch ret=" + i;
                                            i2 = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                        } else {
                                            str = "incrUpdate fail! patch ret=" + i;
                                            i2 = TbsListener.ErrorCode.INCR_UPDATE_FAIL;
                                        }
                                        instance.setInstallErrorCode(i2, str);
                                    } else {
                                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                    }
                                    QbSdk.setTBSInstallingStatus(false);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                bundle2 = null;
                                i = 2;
                                f2547j.unlock();
                                mo52365b();
                                if (i6 != 5) {
                                }
                            }
                        } else if (mo52385i(context) <= 0 || C4676m.m2608a(context).mo52349d() == 1) {
                            QbSdk.setTBSInstallingStatus(false);
                            f2547j.unlock();
                            mo52365b();
                            if (i6 == 5) {
                                m2653h(context, 2);
                                return;
                            }
                            TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                            QbSdk.setTBSInstallingStatus(false);
                        } else {
                            if (!(i6 == 1 || i6 == 2 || i6 == 4) && i6 != 0) {
                                int c2 = C4676m.m2608a(context).mo52346c("incrupdate_retry_num");
                                if (c2 > 5) {
                                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread exceed incrupdate num");
                                    String string3 = bundle.getString("old_apk_location");
                                    String string4 = bundle.getString("new_apk_location");
                                    String string5 = bundle.getString("diff_file_location");
                                    if (!TextUtils.isEmpty(string3)) {
                                        FileUtil.m2954b(new File(string3));
                                    }
                                    if (!TextUtils.isEmpty(string4)) {
                                        FileUtil.m2954b(new File(string4));
                                    }
                                    if (!TextUtils.isEmpty(string5)) {
                                        FileUtil.m2954b(new File(string5));
                                    }
                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                    TbsDownloadConfig.getInstance(context).commit();
                                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.EXCEED_INCR_UPDATE, "incrUpdate exceed retry max num");
                                    f2547j.unlock();
                                    mo52365b();
                                    if (i6 == 5) {
                                        m2653h(context, 2);
                                        return;
                                    }
                                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                    QbSdk.setTBSInstallingStatus(false);
                                    return;
                                }
                                C4676m.m2608a(context).mo52339a("incrupdate_retry_num", c2 + 1);
                                File s = m2656s(context);
                                if (s != null && new File(s, "x5.tbs").exists()) {
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-550);
                                    bundle2 = QbSdk.m2316a(context, bundle);
                                    if (bundle2 == null) {
                                        try {
                                            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_ERROR_DETAIL, "result null : " + bundle.getInt("new_core_ver"));
                                            i = 1;
                                            f2547j.unlock();
                                            mo52365b();
                                            if (i6 == 5) {
                                                m2653h(context, i);
                                                return;
                                            }
                                            if (i == 0) {
                                                TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                C4676m.m2608a(context).mo52339a("incrupdate_retry_num", 0);
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                C4676m.m2608a(context).mo52348c(0, -1);
                                                C4676m.m2608a(context).mo52347c(1);
                                                String string6 = bundle2.getString("apk_path");
                                                C4674l.m2574a(new File(string6), context);
                                                m2643b(context, string6, bundle2.getInt("tbs_core_ver"));
                                                if (TbsDownloader.m2352a(context)) {
                                                    C4676m.m2608a(context).mo52347c(-1);
                                                }
                                            } else if (i == 2) {
                                                TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                            } else {
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                                TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                TbsDownloadConfig.getInstance(context).commit();
                                                if (TbsDownloader.m2352a(context)) {
                                                    tbsLogReport2 = TbsLogReport.getInstance(context);
                                                    str3 = "decouple incrUpdate fail! patch ret=" + i;
                                                    i4 = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                } else {
                                                    tbsLogReport2 = TbsLogReport.getInstance(context);
                                                    str3 = "incrUpdate fail! patch ret=" + i;
                                                    i4 = TbsListener.ErrorCode.INCR_UPDATE_FAIL;
                                                }
                                                tbsLogReport2.setInstallErrorCode(i4, str3);
                                            }
                                            QbSdk.setTBSInstallingStatus(false);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            i = 1;
                                            TbsLog.m2975i("TbsInstaller", "installLocalTbsCoreExInThread exception:" + Log.getStackTraceString(e));
                                            e.printStackTrace();
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, e.toString());
                                            f2547j.unlock();
                                            mo52365b();
                                            if (i6 != 5) {
                                            }
                                        }
                                    } else {
                                        try {
                                            i = bundle2.getInt("patch_result");
                                            if (i != 0) {
                                                try {
                                                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_ERROR_DETAIL, "result " + i + " : " + bundle.getInt("new_core_ver"));
                                                } catch (Exception e5) {
                                                    e = e5;
                                                }
                                            }
                                            f2547j.unlock();
                                            mo52365b();
                                            if (i6 == 5) {
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            i = 2;
                                            TbsLog.m2975i("TbsInstaller", "installLocalTbsCoreExInThread exception:" + Log.getStackTraceString(e));
                                            e.printStackTrace();
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, e.toString());
                                            f2547j.unlock();
                                            mo52365b();
                                            if (i6 != 5) {
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            i = 2;
                                            f2547j.unlock();
                                            mo52365b();
                                            if (i6 != 5) {
                                            }
                                        }
                                    }
                                }
                            }
                            bundle2 = null;
                            i = 2;
                            f2547j.unlock();
                            mo52365b();
                            if (i6 == 5) {
                            }
                        }
                    } catch (Exception e7) {
                        e = e7;
                        bundle2 = null;
                        i = 2;
                        TbsLog.m2975i("TbsInstaller", "installLocalTbsCoreExInThread exception:" + Log.getStackTraceString(e));
                        e.printStackTrace();
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                        TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, e.toString());
                        f2547j.unlock();
                        mo52365b();
                        if (i6 != 5) {
                            m2653h(context, 1);
                            return;
                        }
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                        TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                        TbsDownloadConfig.getInstance(context).commit();
                        if (TbsDownloader.m2352a(context)) {
                            tbsLogReport = TbsLogReport.getInstance(context);
                            str2 = "decouple incrUpdate fail! patch ret=" + 1;
                            i3 = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                        } else {
                            tbsLogReport = TbsLogReport.getInstance(context);
                            str2 = "incrUpdate fail! patch ret=" + 1;
                            i3 = TbsListener.ErrorCode.INCR_UPDATE_FAIL;
                        }
                        tbsLogReport.setInstallErrorCode(i3, str2);
                        QbSdk.setTBSInstallingStatus(false);
                    } catch (Throwable th7) {
                        th = th7;
                        bundle2 = null;
                        i = 2;
                        f2547j.unlock();
                        mo52365b();
                        if (i6 != 5) {
                        }
                    }
                } else {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-547);
                    mo52365b();
                }
            }
        }
    }

    /* renamed from: b */
    public void mo52368b(Context context, File file, int i) {
        FileOutputStream b = FileUtil.m2952b(context, true, "core_unzip.lock");
        FileLock a = FileUtil.m2937a(context, b);
        if (a != null) {
            TbsLog.m2975i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread #1");
            boolean a2 = m2640a(context, file, false);
            TbsLog.m2975i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread result is " + a2);
            if (a2) {
                m2633a().mo52356a(context, i);
            }
            FileUtil.m2941a(a, b);
            return;
        }
        TbsLog.m2975i("TbsInstaller", "can not get Core unzip FileLock,skip!!!");
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo52369b(Context context, boolean z) {
        String str;
        if (!QbSdk.f2125b) {
            if (Build.VERSION.SDK_INT < 8) {
                TbsLog.m2974e("TbsInstaller", "android version < 2.1 no need install X5 core", true);
                return;
            }
            TbsLog.m2975i("TbsInstaller", "Tbsinstaller installTbsCoreIfNeeded #1 ");
            if (TbsShareManager.isThirdPartyApp(context) && C4676m.m2608a(context).mo52342b("remove_old_core") == 1 && z) {
                try {
                    FileUtil.m2954b(m2633a().mo52393q(context));
                    TbsLog.m2975i("TbsInstaller", "thirdAPP success--> delete old core_share Directory");
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                C4676m.m2608a(context).mo52339a("remove_old_core", 0);
            }
            if (m2658v(context)) {
                TbsLog.m2975i("TbsInstaller", "Tbsinstaller installTbsCoreIfNeeded #2 ");
                if (m2641a(context, "core_unzip_tmp") && m2650e(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromUnzip!!";
                } else if (m2641a(context, "core_share_backup_tmp") && m2651f(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromBackup!!";
                } else if (m2641a(context, "core_copy_tmp") && m2648d(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromCopy!!";
                } else if (m2641a(context, "tpatch_tmp") && m2647c(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromTpatch!!";
                } else {
                    TbsLog.m2976i("TbsInstaller", "TbsInstaller-installTbsCoreIfNeeded, error !!", true);
                    return;
                }
                TbsLog.m2976i("TbsInstaller", str, true);
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean mo52370b(Context context, int i) {
        if (TbsDownloader.getOverSea(context)) {
            return false;
        }
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTbsCore targetTbsCoreVer=" + i);
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentThreadName=" + Thread.currentThread().getName());
        Context d = mo52375d(context, i);
        if (d != null) {
            Object[] objArr = {d, context, Integer.valueOf(i)};
            Message message = new Message();
            message.what = 2;
            message.obj = objArr;
            f2549m.sendMessage(message);
            return true;
        }
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--installLocalTbsCore copy from null");
        return false;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public int mo52371c(Context context, String str) {
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 0);
        if (packageArchiveInfo != null) {
            return packageArchiveInfo.versionCode;
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public File mo52372c(Context context, Context context2) {
        File file = new File(QbSdk.getTbsFolderDir(context2), "core_share_decouple");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo52373c(Context context, int i) {
        int i2;
        TbsLog.m2975i("TbsInstaller", "TbsInstaller-installTbsCoreForThirdPartyApp");
        if (i > 0 && (i2 = mo52385i(context)) != i) {
            Context e = TbsShareManager.m2429e(context);
            if (e != null || TbsShareManager.getHostCorePathAppDefined() != null) {
                TbsLog.m2975i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp hostContext != null");
                mo52361a(context, e);
            } else if (i2 <= 0) {
                TbsLog.m2975i("TbsInstaller", "TbsInstaller--installTbsCoreForThirdPartyApp hostContext == null");
                QbSdk.m2321a(context, "TbsInstaller::installTbsCoreForThirdPartyApp forceSysWebViewInner #2");
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0086  */
    /* renamed from: c */
    public boolean mo52374c(Context context) {
        boolean z;
        BufferedInputStream bufferedInputStream;
        Throwable th;
        File file = new File(mo52393q(context), "tbs.conf");
        boolean z2 = false;
        if (!file.exists()) {
            return false;
        }
        Properties properties = new Properties();
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream);
                z = Boolean.valueOf(properties.getProperty("tbs_local_installation", "false")).booleanValue();
                if (z) {
                    try {
                        if (System.currentTimeMillis() - file.lastModified() > 259200000) {
                            z2 = true;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            th.printStackTrace();
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            return z;
                        } catch (Throwable th3) {
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                            throw th3;
                        }
                    }
                }
                TbsLog.m2975i("TbsInstaller", "TBS_LOCAL_INSTALLATION is:" + z + " expired=" + z2);
                z &= !z2;
                try {
                    bufferedInputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
                th.printStackTrace();
                if (bufferedInputStream != null) {
                }
                return z;
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
            z = false;
            th.printStackTrace();
            if (bufferedInputStream != null) {
            }
            return z;
        }
        return z;
    }

    /* renamed from: d */
    public Context mo52375d(Context context, int i) {
        Context b;
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreHostContext tbsCoreTargetVer=" + i);
        if (i <= 0) {
            return null;
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        for (int i2 = 0; i2 < coreProviderAppList.length; i2++) {
            if (!context.getPackageName().equalsIgnoreCase(coreProviderAppList[i2]) && m2649e(context, coreProviderAppList[i2]) && (b = mo52363b(context, coreProviderAppList[i2])) != null) {
                if (!mo52381f(b)) {
                    TbsLog.m2973e("TbsInstaller", "TbsInstaller--getTbsCoreHostContext " + coreProviderAppList[i2] + " illegal signature go on next");
                } else {
                    int i3 = mo52385i(b);
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller-getTbsCoreHostContext hostTbsCoreVer=" + i3);
                    if (i3 != 0 && i3 == i) {
                        TbsLog.m2975i("TbsInstaller", "TbsInstaller-getTbsCoreHostContext targetApp=" + coreProviderAppList[i2]);
                        return b;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0040 A[SYNTHETIC, Splitter:B:19:0x0040] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0047 A[SYNTHETIC, Splitter:B:26:0x0047] */
    /* renamed from: d */
    public String mo52376d(Context context, String str) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        BufferedInputStream bufferedInputStream2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File file = new File(mo52393q(context), "tbs.conf");
            if (!file.exists()) {
                return null;
            }
            Properties properties = new Properties();
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream);
                bufferedInputStream.close();
                String property = properties.getProperty(str);
                try {
                    bufferedInputStream.close();
                } catch (IOException unused) {
                }
                return property;
            } catch (Exception unused2) {
                if (bufferedInputStream != null) {
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream2 = bufferedInputStream;
                if (bufferedInputStream2 != null) {
                }
                throw th;
            }
        } catch (Exception unused3) {
            bufferedInputStream = null;
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException unused4) {
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0038 */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043 A[SYNTHETIC, Splitter:B:18:0x0043] */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* renamed from: d */
    public void mo52377d(Context context) {
        BufferedInputStream bufferedInputStream;
        File file = new File(mo52393q(context), "tbs.conf");
        Properties properties = new Properties();
        BufferedOutputStream bufferedOutputStream = null;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream);
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    properties.setProperty("tbs_local_installation", "false");
                    properties.store(bufferedOutputStream2, (String) null);
                    bufferedOutputStream2.close();
                } catch (Throwable unused) {
                    bufferedOutputStream = bufferedOutputStream2;
                    if (bufferedOutputStream != null) {
                    }
                    if (bufferedInputStream == null) {
                    }
                    bufferedInputStream.close();
                }
            } catch (Throwable unused2) {
                if (bufferedOutputStream != null) {
                }
                if (bufferedInputStream == null) {
                }
                bufferedInputStream.close();
            }
        } catch (Throwable unused3) {
            bufferedInputStream = null;
            if (bufferedOutputStream != null) {
                try {
                    bufferedOutputStream.close();
                } catch (IOException unused4) {
                }
            }
            if (bufferedInputStream == null) {
                return;
            }
            bufferedInputStream.close();
        }
        try {
            bufferedInputStream.close();
        } catch (Throwable unused5) {
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: e */
    public int mo52378e(Context context, int i) {
        return mo52352a(mo52380f(context, i));
    }

    /* renamed from: e */
    public boolean mo52379e(Context context) {
        String[] list;
        try {
            File file = new File(FileUtil.m2935a(context, 4), TbsDownloader.getBackupFileName(true));
            File f = m2633a().mo52380f(context, 2);
            FileUtil.m2943a(f);
            FileUtil.m2939a(f, true);
            FileUtil.m2944a(file, f);
            for (String str : f.list()) {
                File file2 = new File(f, str);
                if (file2.getName().endsWith(".dex")) {
                    file2.delete();
                }
            }
            m2654i(context, 2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: f */
    public File mo52380f(Context context, int i) {
        return mo52355a(context, i, true);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean mo52381f(Context context) {
        if (TbsShareManager.getHostCorePathAppDefined() != null) {
            return true;
        }
        try {
            Signature signature = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0];
            if (context.getPackageName().equals(TbsConfig.APP_QB)) {
                if (!signature.toCharsString().equals("3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a")) {
                    return false;
                }
            } else if (context.getPackageName().equals(TbsConfig.APP_WX)) {
                if (!signature.toCharsString().equals("308202eb30820254a00302010202044d36f7a4300d06092a864886f70d01010505003081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e74301e170d3131303131393134333933325a170d3431303131313134333933325a3081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e7430819f300d06092a864886f70d010101050003818d0030818902818100c05f34b231b083fb1323670bfbe7bdab40c0c0a6efc87ef2072a1ff0d60cc67c8edb0d0847f210bea6cbfaa241be70c86daf56be08b723c859e52428a064555d80db448cdcacc1aea2501eba06f8bad12a4fa49d85cacd7abeb68945a5cb5e061629b52e3254c373550ee4e40cb7c8ae6f7a8151ccd8df582d446f39ae0c5e930203010001300d06092a864886f70d0101050500038181009c8d9d7f2f908c42081b4c764c377109a8b2c70582422125ce545842d5f520aea69550b6bd8bfd94e987b75a3077eb04ad341f481aac266e89d3864456e69fba13df018acdc168b9a19dfd7ad9d9cc6f6ace57c746515f71234df3a053e33ba93ece5cd0fc15f3e389a3f365588a9fcb439e069d3629cd7732a13fff7b891499")) {
                    return false;
                }
            } else if (context.getPackageName().equals(TbsConfig.APP_QQ)) {
                if (!signature.toCharsString().equals("30820253308201bca00302010202044bbb0361300d06092a864886f70d0101050500306d310e300c060355040613054368696e61310f300d06035504080c06e58c97e4baac310f300d06035504070c06e58c97e4baac310f300d060355040a0c06e885bee8aeaf311b3019060355040b0c12e697a0e7babfe4b89ae58aa1e7b3bbe7bb9f310b30090603550403130251513020170d3130303430363039343831375a180f32323834303132303039343831375a306d310e300c060355040613054368696e61310f300d06035504080c06e58c97e4baac310f300d06035504070c06e58c97e4baac310f300d060355040a0c06e885bee8aeaf311b3019060355040b0c12e697a0e7babfe4b89ae58aa1e7b3bbe7bb9f310b300906035504031302515130819f300d06092a864886f70d010101050003818d0030818902818100a15e9756216f694c5915e0b529095254367c4e64faeff07ae13488d946615a58ddc31a415f717d019edc6d30b9603d3e2a7b3de0ab7e0cf52dfee39373bc472fa997027d798d59f81d525a69ecf156e885fd1e2790924386b2230cc90e3b7adc95603ddcf4c40bdc72f22db0f216a99c371d3bf89cba6578c60699e8a0d536950203010001300d06092a864886f70d01010505000381810094a9b80e80691645dd42d6611775a855f71bcd4d77cb60a8e29404035a5e00b21bcc5d4a562482126bd91b6b0e50709377ceb9ef8c2efd12cc8b16afd9a159f350bb270b14204ff065d843832720702e28b41491fbc3a205f5f2f42526d67f17614d8a974de6487b2c866efede3b4e49a0f916baa3c1336fd2ee1b1629652049")) {
                    return false;
                }
            } else if (context.getPackageName().equals(TbsConfig.APP_DEMO)) {
                if (!signature.toCharsString().equals("3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a")) {
                    return false;
                }
            } else if (!context.getPackageName().equals(TbsConfig.APP_QZONE)) {
                return !context.getPackageName().equals("com.tencent.qqpimsecure") || signature.toCharsString().equals("30820239308201a2a00302010202044c96f48f300d06092a864886f70d01010505003060310b300906035504061302434e310b300906035504081302474431123010060355040713094775616e677a686f753110300e060355040a130754656e63656e74310b3009060355040b130233473111300f0603550403130857696c736f6e57753020170d3130303932303035343334335a180f32303635303632333035343334335a3060310b300906035504061302434e310b300906035504081302474431123010060355040713094775616e677a686f753110300e060355040a130754656e63656e74310b3009060355040b130233473111300f0603550403130857696c736f6e577530819f300d06092a864886f70d010101050003818d0030818902818100b56e79dbb1185a79e52d792bb3d0bb3da8010d9b87da92ec69f7dc5ad66ab6bfdff2a6a1ed285dd2358f28b72a468be7c10a2ce30c4c27323ed4edcc936080e5bedc2cbbca0b7e879c08a631182793f44bb3ea284179b263410c298e5f6831032c9702ba4a74e2ccfc9ef857f12201451602fc8e774ac59d6398511586c83d1d0203010001300d06092a864886f70d0101050500038181002475615bb65b8d8786b890535802948840387d06b1692ff3ea47ef4c435719ba1865b81e6bfa6293ce31747c3cd6b34595b485cc1563fd90107ba5845c28b95c79138f0dec288940395bc10f92f2b69d8dc410999deb38900974ce9984b678030edfba8816582f56160d87e38641288d8588d2a31e20b89f223d788dd35cc9c8");
            } else {
                if (!signature.toCharsString().equals("308202ad30820216a00302010202044c26cea2300d06092a864886f70d010105050030819a310b3009060355040613023836311530130603550408130c4265696a696e672043697479311530130603550407130c4265696a696e67204369747931263024060355040a131d515a6f6e65205465616d206f662054656e63656e7420436f6d70616e7931183016060355040b130f54656e63656e7420436f6d70616e79311b301906035504031312416e64726f696420515a6f6e65205465616d301e170d3130303632373034303830325a170d3335303632313034303830325a30819a310b3009060355040613023836311530130603550408130c4265696a696e672043697479311530130603550407130c4265696a696e67204369747931263024060355040a131d515a6f6e65205465616d206f662054656e63656e7420436f6d70616e7931183016060355040b130f54656e63656e7420436f6d70616e79311b301906035504031312416e64726f696420515a6f6e65205465616d30819f300d06092a864886f70d010101050003818d003081890281810082d6aca037a9843fbbe88b6dd19f36e9c24ce174c1b398f3a529e2a7fe02de99c27539602c026edf96ad8d43df32a85458bca1e6fbf11958658a7d6751a1d9b782bf43a8c19bd1c06bdbfd94c0516326ae3cf638ac42bb470580e340c46e6f306a772c1ef98f10a559edf867f3f31fe492808776b7bd953b2cba2d2b2d66a44f0203010001300d06092a864886f70d0101050500038181006003b04a8a8c5be9650f350cda6896e57dd13e6e83e7f891fc70f6a3c2eaf75cfa4fc998365deabbd1b9092159edf4b90df5702a0d101f8840b5d4586eb92a1c3cd19d95fbc1c2ac956309eda8eef3944baf08c4a49d3b9b3ffb06bc13dab94ecb5b8eb74e8789aa0ba21cb567f538bbc59c2a11e6919924a24272eb79251677")) {
                    return false;
                }
            }
        } catch (Exception unused) {
            TbsLog.m2975i("TbsInstaller", "TbsInstaller-installLocalTbsCore getPackageInfo fail");
            return false;
        }
    }

    /* renamed from: g */
    public void mo52382g(Context context) {
        boolean z;
        FileLock fileLock;
        try {
            z = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            z = true;
        }
        if (z && (fileLock = f2548l) != null) {
            FileUtil.m2938a(context, fileLock);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean mo52383g(Context context, int i) {
        File file;
        String str;
        try {
            boolean isThirdPartyApp = TbsShareManager.isThirdPartyApp(context);
            if (!isThirdPartyApp) {
                file = mo52393q(context);
            } else if (TbsShareManager.m2434j(context)) {
                file = new File(TbsShareManager.m2425c(context));
                if (file.getAbsolutePath().contains(TbsConfig.APP_DEMO)) {
                    return true;
                }
            } else {
                TbsLog.m2973e("TbsInstaller", "321");
                return false;
            }
            if (file != null) {
                Long[][] lArr = f2550n;
                int length = lArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    Long[] lArr2 = lArr[i2];
                    if (i == lArr2[0].intValue()) {
                        File file2 = new File(file, "libmttwebview.so");
                        if (!file2.exists() || file2.length() != lArr2[1].longValue()) {
                            if (!isThirdPartyApp) {
                                FileUtil.m2954b(QbSdk.getTbsFolderDir(context));
                            }
                            f2542a.set(0);
                            str = "322";
                        } else {
                            TbsLog.m2971d("TbsInstaller", "check so success: " + i + "; file: " + file2);
                        }
                    } else {
                        i2++;
                    }
                }
                return true;
            }
            str = "323";
            TbsLog.m2973e("TbsInstaller", str);
            return false;
        } catch (Throwable th) {
            TbsLog.m2973e("TbsInstaller", "ISTBSCORELEGAL exception getMessage is " + th.getMessage());
            TbsLog.m2973e("TbsInstaller", "ISTBSCORELEGAL exception getCause is " + th.getCause());
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0047 A[SYNTHETIC, Splitter:B:24:0x0047] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x004e A[SYNTHETIC, Splitter:B:30:0x004e] */
    /* renamed from: h */
    public int mo52384h(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(mo52392p(context), "tbs.conf");
            if (!file.exists()) {
                return 0;
            }
            Properties properties = new Properties();
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream2);
                bufferedInputStream2.close();
                String property = properties.getProperty("tbs_core_version");
                if (property == null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return 0;
                }
                int parseInt = Integer.parseInt(property);
                try {
                    bufferedInputStream2.close();
                } catch (IOException unused2) {
                }
                return parseInt;
            } catch (Exception unused3) {
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                }
                return 0;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                }
                throw th;
            }
        } catch (Exception unused4) {
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException unused5) {
                }
            }
            return 0;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException unused6) {
                }
            }
            throw th;
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009f A[SYNTHETIC, Splitter:B:31:0x009f] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bd A[SYNTHETIC, Splitter:B:37:0x00bd] */
    /* renamed from: i */
    public int mo52385i(Context context) {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(mo52393q(context), "tbs.conf");
            if (!file.exists()) {
                return 0;
            }
            Properties properties = new Properties();
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream2);
                bufferedInputStream2.close();
                String property = properties.getProperty("tbs_core_version");
                if (property == null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e2) {
                        TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e2.toString());
                    }
                    return 0;
                }
                int parseInt = Integer.parseInt(property);
                if (f2551o == 0) {
                    f2551o = parseInt;
                }
                try {
                    bufferedInputStream2.close();
                } catch (IOException e3) {
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e3.toString());
                }
                return parseInt;
            } catch (Exception e4) {
                e = e4;
                bufferedInputStream = bufferedInputStream2;
                try {
                    TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock Exception=" + e.toString());
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e5) {
                            TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e5.toString());
                        }
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e6) {
                            TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e6.toString());
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                }
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock Exception=" + e.toString());
            if (bufferedInputStream != null) {
            }
            return 0;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: j */
    public int mo52386j(Context context) {
        int i = f2551o;
        return i != 0 ? i : mo52385i(context);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: k */
    public void mo52387k(Context context) {
        if (f2551o == 0) {
            f2551o = mo52385i(context);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: l */
    public boolean mo52388l(Context context) {
        return new File(mo52393q(context), "tbs.conf").exists();
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0142 A[SYNTHETIC, Splitter:B:55:0x0142] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0165 A[Catch:{ all -> 0x016b }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0184 A[SYNTHETIC, Splitter:B:68:0x0184] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01a7 A[Catch:{ all -> 0x01ad }] */
    /* renamed from: m */
    public int mo52389m(Context context) {
        Throwable th;
        Exception e;
        if (!mo52395t(context)) {
            return -1;
        }
        boolean tryLock = f2546i.tryLock();
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock locked=" + tryLock);
        if (tryLock) {
            BufferedInputStream bufferedInputStream = null;
            try {
                File file = new File(mo52393q(context), "tbs.conf");
                if (!file.exists()) {
                    try {
                        if (f2546i.isHeldByCurrentThread()) {
                            f2546i.unlock();
                        }
                    } catch (Throwable th2) {
                        TbsLog.m2973e("TbsInstaller", "TbsRenameLock.unlock exception: " + th2);
                    }
                    mo52365b();
                    return 0;
                }
                Properties properties = new Properties();
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    properties.load(bufferedInputStream2);
                    bufferedInputStream2.close();
                    String property = properties.getProperty("tbs_core_version");
                    if (property == null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e2) {
                            TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e2.toString());
                        }
                        try {
                            if (f2546i.isHeldByCurrentThread()) {
                                f2546i.unlock();
                            }
                        } catch (Throwable th3) {
                            TbsLog.m2973e("TbsInstaller", "TbsRenameLock.unlock exception: " + th3);
                        }
                        mo52365b();
                        return 0;
                    }
                    f2542a.set(Integer.valueOf(Integer.parseInt(property)));
                    int intValue = f2542a.get().intValue();
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e3) {
                        TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e3.toString());
                    }
                    try {
                        if (f2546i.isHeldByCurrentThread()) {
                            f2546i.unlock();
                        }
                    } catch (Throwable th4) {
                        TbsLog.m2973e("TbsInstaller", "TbsRenameLock.unlock exception: " + th4);
                    }
                    mo52365b();
                    return intValue;
                } catch (Exception e4) {
                    e = e4;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock Exception=" + e.toString());
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e5) {
                                TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e5.toString());
                            }
                        }
                        try {
                            if (f2546i.isHeldByCurrentThread()) {
                                f2546i.unlock();
                            }
                        } catch (Throwable th5) {
                            TbsLog.m2973e("TbsInstaller", "TbsRenameLock.unlock exception: " + th5);
                        }
                        mo52365b();
                        return 0;
                    } catch (Throwable th6) {
                        th = th6;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e6) {
                                TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e6.toString());
                            }
                        }
                        try {
                            if (f2546i.isHeldByCurrentThread()) {
                                f2546i.unlock();
                            }
                        } catch (Throwable th7) {
                            TbsLog.m2973e("TbsInstaller", "TbsRenameLock.unlock exception: " + th7);
                        }
                        mo52365b();
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                    }
                    if (f2546i.isHeldByCurrentThread()) {
                    }
                    mo52365b();
                    throw th;
                }
            } catch (Exception e7) {
                e = e7;
                TbsLog.m2975i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock Exception=" + e.toString());
                if (bufferedInputStream != null) {
                }
                if (f2546i.isHeldByCurrentThread()) {
                }
                mo52365b();
                return 0;
            }
        } else {
            mo52365b();
            return 0;
        }
    }

    /* renamed from: n */
    public boolean mo52390n(Context context) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--coreShareCopyToDecouple #0");
        File q = mo52393q(context);
        File p = mo52392p(context);
        try {
            FileUtil.m2939a(p, true);
            FileUtil.m2945a(q, p, new FileFilter() {
                /* class com.tencent.smtt.sdk.C4678o.C46855 */

                public boolean accept(File file) {
                    return !file.getName().endsWith(".dex") && !file.getName().endsWith(".jar_is_first_load_dex_flag_file");
                }
            });
            TbsShareManager.m2423b(context);
            TbsLog.m2975i("TbsInstaller", "TbsInstaller--coreShareCopyToDecouple success!!!");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: o */
    public void mo52391o(Context context) {
        TbsLog.m2975i("TbsInstaller", "TbsInstaller--cleanStatusAndTmpDir");
        C4676m.m2608a(context).mo52336a(0);
        C4676m.m2608a(context).mo52343b(0);
        C4676m.m2608a(context).mo52351d(0);
        C4676m.m2608a(context).mo52339a("incrupdate_retry_num", 0);
        if (!TbsDownloader.m2352a(context)) {
            C4676m.m2608a(context).mo52348c(0, -1);
            C4676m.m2608a(context).mo52338a("");
            C4676m.m2608a(context).mo52339a("copy_retry_num", 0);
            C4676m.m2608a(context).mo52347c(-1);
            C4676m.m2608a(context).mo52337a(0, -1);
            FileUtil.m2939a(mo52380f(context, 0), true);
            FileUtil.m2939a(mo52380f(context, 1), true);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: p */
    public File mo52392p(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share_decouple");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: q */
    public File mo52393q(Context context) {
        return mo52364b((Context) null, context);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: r */
    public File mo52394r(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "share");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: t */
    public synchronized boolean mo52395t(Context context) {
        if (this.f2553e > 0) {
            TbsLog.m2975i("TbsInstaller", "getTbsInstallingFileLock success,is cached= true");
            this.f2553e++;
            return true;
        }
        this.f2555g = FileUtil.m2952b(context, true, "tbslock.txt");
        if (this.f2555g != null) {
            this.f2554f = FileUtil.m2937a(context, this.f2555g);
            if (this.f2554f == null) {
                TbsLog.m2975i("TbsInstaller", "getTbsInstallingFileLock tbsFileLockFileLock == null");
                return false;
            }
            TbsLog.m2975i("TbsInstaller", "getTbsInstallingFileLock success,is cached= false");
            this.f2553e++;
            return true;
        }
        TbsLog.m2975i("TbsInstaller", "getTbsInstallingFileLock get install fos failed");
        return false;
    }
}
