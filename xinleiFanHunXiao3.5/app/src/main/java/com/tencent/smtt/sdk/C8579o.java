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
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.hotfix.p082tk.shareutil.ShareConstants;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsLogReport;
import com.tencent.smtt.utils.C8626a;
import com.tencent.smtt.utils.C8627b;
import com.tencent.smtt.utils.C8660o;
import com.tencent.smtt.utils.C8663p;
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

/*  JADX ERROR: NullPointerException in pass: ProcessKotlinInternals
    java.lang.NullPointerException
    */
/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.o */
/* loaded from: classes9.dex */
public class C8579o {

    /* renamed from: d */
    private static C8579o f3795d;

    /* renamed from: f */
    private FileLock f3804f;

    /* renamed from: g */
    private FileOutputStream f3805g;

    /* renamed from: i */
    private static final ReentrantLock f3796i = new ReentrantLock();

    /* renamed from: j */
    private static final Lock f3797j = new ReentrantLock();

    /* renamed from: l */
    private static FileLock f3798l = null;

    /* renamed from: a */
    public static ThreadLocal<Integer> f3792a = new ThreadLocal<Integer>() { // from class: com.tencent.smtt.sdk.o.1
        /* renamed from: a */
        public Integer initialValue() {
            return 0;
        }
    };

    /* renamed from: m */
    private static Handler f3799m = null;

    /* renamed from: n */
    private static final Long[][] f3800n = {new Long[]{44006L, 39094008L}, new Long[]{44005L, 39094008L}, new Long[]{43910L, 38917816L}, new Long[]{44027L, 39094008L}, new Long[]{44028L, 39094008L}, new Long[]{44029L, 39094008L}, new Long[]{44030L, 39094008L}, new Long[]{44032L, 39094008L}, new Long[]{44033L, 39094008L}, new Long[]{44034L, 39094008L}, new Long[]{43909L, 38917816L}};

    /* renamed from: b */
    static boolean f3793b = false;

    /* renamed from: c */
    static final FileFilter f3794c = new FileFilter() { // from class: com.tencent.smtt.sdk.o.2
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (name == null || name.endsWith(".jar_is_first_load_dex_flag_file")) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 21 && name.endsWith(ShareConstants.DEX_SUFFIX)) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 26 || !name.endsWith(".prof")) {
                return Build.VERSION.SDK_INT < 26 || !name.equals(ShareConstants.ANDROID_O_DEX_OPTIMIZE_PATH);
            }
            return false;
        }
    };

    /* renamed from: o */
    private static int f3801o = 0;

    /* renamed from: p */
    private static boolean f3802p = false;

    /* renamed from: e */
    private int f3803e = 0;

    /* renamed from: h */
    private boolean f3806h = false;

    /* renamed from: k */
    private boolean f3807k = false;

    private C8579o() {
        if (f3799m == null) {
            f3799m = new Handler(HandlerThreadC8578n.m738a().getLooper()) { // from class: com.tencent.smtt.sdk.o.3
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    QbSdk.setTBSInstallingStatus(true);
                    int i = message.what;
                    if (i == 1) {
                        TbsLog.m394i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE");
                        Object[] objArr = (Object[]) message.obj;
                        C8579o.this.m703b((Context) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue());
                    } else if (i == 2) {
                        TbsLog.m394i("TbsInstaller", "TbsInstaller--handleMessage--MSG_COPY_TBS_CORE");
                        Object[] objArr2 = (Object[]) message.obj;
                        C8579o.this.m726a((Context) objArr2[0], (Context) objArr2[1], ((Integer) objArr2[2]).intValue());
                    } else if (i == 3) {
                        TbsLog.m394i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE_EX");
                        Object[] objArr3 = (Object[]) message.obj;
                        C8579o.this.m707b((Context) objArr3[0], (Bundle) objArr3[1]);
                    } else if (i == 4) {
                        TbsLog.m394i("TbsInstaller", "TbsInstaller--handleMessage--MSG_UNZIP_TBS_CORE");
                        Object[] objArr4 = (Object[]) message.obj;
                        C8579o.this.m705b((Context) objArr4[0], (File) objArr4[1], ((Integer) objArr4[2]).intValue());
                        QbSdk.setTBSInstallingStatus(false);
                        super.handleMessage(message);
                    }
                }
            };
        }
    }

    /* renamed from: A */
    private void m737A(Context context) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller--deleteOldCore");
        FileUtil.m424a(m668q(context), false);
    }

    /* renamed from: B */
    private void m736B(Context context) {
        int i;
        TbsLogReport tbsLogReport;
        TbsLog.m394i("TbsInstaller", "TbsInstaller--renameShareDir");
        File f = m685f(context, 0);
        File q = m668q(context);
        if (f == null || q == null) {
            TbsLog.m394i("TbsInstaller", "renameTbsCoreShareDir return,tmpTbsCoreUnzipDir=" + f + "tbsSharePath=" + q);
            return;
        }
        boolean renameTo = f.renameTo(q);
        TbsLog.m394i("TbsInstaller", "renameTbsCoreShareDir rename success=" + renameTo);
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
        m681g(context, false);
    }

    /* renamed from: C */
    private void m735C(Context context) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller--renameTbsCoreCopyDir");
        File f = m685f(context, 1);
        File q = m668q(context);
        if (f != null && q != null) {
            f.renameTo(q);
            m681g(context, false);
        }
    }

    /* renamed from: D */
    private void m734D(Context context) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller--renameTbsTpatchCoreDir");
        File f = m685f(context, 5);
        File q = m668q(context);
        if (f != null && q != null) {
            f.renameTo(q);
            m681g(context, false);
        }
    }

    /* renamed from: E */
    private void m733E(Context context) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller--clearNewTbsCore");
        File f = m685f(context, 0);
        if (f != null) {
            FileUtil.m424a(f, false);
        }
        C8577m.m754a(context).m744c(0, 5);
        C8577m.m754a(context).m745c(-1);
        QbSdk.m1038a(context, "TbsInstaller::clearNewTbsCore forceSysWebViewInner!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized C8579o m732a() {
        C8579o oVar;
        synchronized (C8579o.class) {
            if (f3795d == null) {
                synchronized (C8579o.class) {
                    if (f3795d == null) {
                        f3795d = new C8579o();
                    }
                }
            }
            oVar = f3795d;
        }
        return oVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008f -> B:51:0x00a9). Please submit an issue!!! */
    /* renamed from: a */
    private void m731a(int i, String str, Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        new File(str).delete();
        TbsLog.m393i("TbsInstaller", "Local tbs apk(" + str + ") is deleted!", true);
        File file = new File(QbSdk.getTbsFolderDir(context), "core_unzip_tmp");
        if (file.canRead()) {
            File file2 = new File(file, "tbs.conf");
            Properties properties = new Properties();
            BufferedOutputStream bufferedOutputStream = null;
            try {
                try {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                    try {
                        properties.load(bufferedInputStream);
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
                        try {
                            properties.setProperty("tbs_local_installation", "true");
                            properties.store(bufferedOutputStream2, (String) null);
                            TbsLog.m393i("TbsInstaller", "TBS_LOCAL_INSTALLATION is set!", true);
                            try {
                                bufferedOutputStream2.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            bufferedInputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedOutputStream = bufferedOutputStream2;
                            try {
                                th.printStackTrace();
                                if (bufferedOutputStream != null) {
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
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
                    }
                } catch (Throwable th5) {
                    th = th5;
                    bufferedInputStream = null;
                }
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m730a(Context context) {
        String str;
        if (!m663v(context)) {
            if (m721a(context, "core_unzip_tmp")) {
                TbsCoreLoadStat.getInstance().m1017a(context, 417, new Throwable("TMP_TBS_UNZIP_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_UNZIP_FOLDER_NAME";
            } else if (m721a(context, "core_share_backup_tmp")) {
                TbsCoreLoadStat.getInstance().m1017a(context, 417, new Throwable("TMP_BACKUP_TBSCORE_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_BACKUP_TBSCORE_FOLDER_NAME";
            } else if (m721a(context, "core_copy_tmp")) {
                TbsCoreLoadStat.getInstance().m1017a(context, 417, new Throwable("TMP_TBS_COPY_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_COPY_FOLDER_NAME";
            } else {
                return;
            }
            TbsLog.m396e("TbsInstaller", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02f7 A[Catch: Exception -> 0x04ee, all -> 0x0508, TryCatch #1 {Exception -> 0x04ee, blocks: (B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:132:0x0351, B:134:0x0357, B:135:0x0375, B:136:0x03a4, B:138:0x03aa, B:141:0x03c2, B:144:0x03ed, B:146:0x03fc, B:148:0x0402, B:151:0x040d, B:152:0x0413, B:153:0x0419, B:155:0x0425, B:156:0x042d, B:157:0x0431, B:158:0x043a, B:160:0x045d, B:161:0x0466, B:165:0x0485, B:166:0x049d, B:170:0x04a6, B:173:0x04ac, B:174:0x04af, B:175:0x04b0, B:177:0x04d9, B:181:0x04f3), top: B:199:0x021d }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03fc A[Catch: Exception -> 0x04ee, all -> 0x0508, TryCatch #1 {Exception -> 0x04ee, blocks: (B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:132:0x0351, B:134:0x0357, B:135:0x0375, B:136:0x03a4, B:138:0x03aa, B:141:0x03c2, B:144:0x03ed, B:146:0x03fc, B:148:0x0402, B:151:0x040d, B:152:0x0413, B:153:0x0419, B:155:0x0425, B:156:0x042d, B:157:0x0431, B:158:0x043a, B:160:0x045d, B:161:0x0466, B:165:0x0485, B:166:0x049d, B:170:0x04a6, B:173:0x04ac, B:174:0x04af, B:175:0x04b0, B:177:0x04d9, B:181:0x04f3), top: B:199:0x021d }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x040d A[Catch: Exception -> 0x04ee, all -> 0x0508, TryCatch #1 {Exception -> 0x04ee, blocks: (B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:132:0x0351, B:134:0x0357, B:135:0x0375, B:136:0x03a4, B:138:0x03aa, B:141:0x03c2, B:144:0x03ed, B:146:0x03fc, B:148:0x0402, B:151:0x040d, B:152:0x0413, B:153:0x0419, B:155:0x0425, B:156:0x042d, B:157:0x0431, B:158:0x043a, B:160:0x045d, B:161:0x0466, B:165:0x0485, B:166:0x049d, B:170:0x04a6, B:173:0x04ac, B:174:0x04af, B:175:0x04b0, B:177:0x04d9, B:181:0x04f3), top: B:199:0x021d }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0425 A[Catch: Exception -> 0x04ee, all -> 0x0508, TryCatch #1 {Exception -> 0x04ee, blocks: (B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:132:0x0351, B:134:0x0357, B:135:0x0375, B:136:0x03a4, B:138:0x03aa, B:141:0x03c2, B:144:0x03ed, B:146:0x03fc, B:148:0x0402, B:151:0x040d, B:152:0x0413, B:153:0x0419, B:155:0x0425, B:156:0x042d, B:157:0x0431, B:158:0x043a, B:160:0x045d, B:161:0x0466, B:165:0x0485, B:166:0x049d, B:170:0x04a6, B:173:0x04ac, B:174:0x04af, B:175:0x04b0, B:177:0x04d9, B:181:0x04f3), top: B:199:0x021d }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0431 A[Catch: Exception -> 0x04ee, all -> 0x0508, TryCatch #1 {Exception -> 0x04ee, blocks: (B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:132:0x0351, B:134:0x0357, B:135:0x0375, B:136:0x03a4, B:138:0x03aa, B:141:0x03c2, B:144:0x03ed, B:146:0x03fc, B:148:0x0402, B:151:0x040d, B:152:0x0413, B:153:0x0419, B:155:0x0425, B:156:0x042d, B:157:0x0431, B:158:0x043a, B:160:0x045d, B:161:0x0466, B:165:0x0485, B:166:0x049d, B:170:0x04a6, B:173:0x04ac, B:174:0x04af, B:175:0x04b0, B:177:0x04d9, B:181:0x04f3), top: B:199:0x021d }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x045d A[Catch: Exception -> 0x04ee, all -> 0x0508, TryCatch #1 {Exception -> 0x04ee, blocks: (B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:132:0x0351, B:134:0x0357, B:135:0x0375, B:136:0x03a4, B:138:0x03aa, B:141:0x03c2, B:144:0x03ed, B:146:0x03fc, B:148:0x0402, B:151:0x040d, B:152:0x0413, B:153:0x0419, B:155:0x0425, B:156:0x042d, B:157:0x0431, B:158:0x043a, B:160:0x045d, B:161:0x0466, B:165:0x0485, B:166:0x049d, B:170:0x04a6, B:173:0x04ac, B:174:0x04af, B:175:0x04b0, B:177:0x04d9, B:181:0x04f3), top: B:199:0x021d }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0466 A[Catch: Exception -> 0x04ee, all -> 0x0508, TRY_LEAVE, TryCatch #1 {Exception -> 0x04ee, blocks: (B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:132:0x0351, B:134:0x0357, B:135:0x0375, B:136:0x03a4, B:138:0x03aa, B:141:0x03c2, B:144:0x03ed, B:146:0x03fc, B:148:0x0402, B:151:0x040d, B:152:0x0413, B:153:0x0419, B:155:0x0425, B:156:0x042d, B:157:0x0431, B:158:0x043a, B:160:0x045d, B:161:0x0466, B:165:0x0485, B:166:0x049d, B:170:0x04a6, B:173:0x04ac, B:174:0x04af, B:175:0x04b0, B:177:0x04d9, B:181:0x04f3), top: B:199:0x021d }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @TargetApi(11)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m726a(Context context, Context context2, int i) {
        File file;
        Exception e;
        int c;
        int b;
        BufferedInputStream bufferedInputStream;
        Properties properties;
        Exception e2;
        boolean z;
        boolean z2;
        File b2;
        TbsLogReport instance;
        String str;
        int i2;
        SharedPreferences sharedPreferences;
        int i3;
        BufferedInputStream bufferedInputStream2;
        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-524);
        if (!m701c(context2)) {
            TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread start!  tbsCoreTargetVer is " + i);
            if ((Build.VERSION.SDK_INT >= 11 ? context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context2.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).getInt("tbs_precheck_disable_version", -1) == i) {
                TbsLog.m396e("TbsInstaller", "TbsInstaller-copyTbsCoreInThread -- version:" + i + " is disabled by preload_x5_check!");
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-525);
            } else if (!m665t(context2)) {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-526);
            } else {
                boolean tryLock = f3797j.tryLock();
                TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread #1 locked is " + tryLock);
                if (tryLock) {
                    f3796i.lock();
                    try {
                        try {
                            c = C8577m.m754a(context2).m743c("copy_core_ver");
                            b = C8577m.m754a(context2).m747b("copy_status");
                        } catch (Exception e3) {
                            e = e3;
                            file = null;
                        }
                        if (c == i) {
                            QbSdk.f3386m.onInstallFinish(TbsListener.ErrorCode.COPY_INSTALL_SUCCESS);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-528);
                            f3796i.unlock();
                            f3797j.unlock();
                            m711b();
                            return;
                        }
                        int i4 = m678i(context2);
                        TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread tbsCoreInstalledVer=" + i4);
                        if (i4 == i) {
                            QbSdk.f3386m.onInstallFinish(TbsListener.ErrorCode.COPY_INSTALL_SUCCESS);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-528);
                            TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread return have same version is " + i4);
                            f3796i.unlock();
                            f3797j.unlock();
                            m711b();
                            return;
                        }
                        int b3 = C8577m.m754a(context2).m750b();
                        if ((b3 > 0 && i > b3) || (c > 0 && i > c)) {
                            m670o(context2);
                        }
                        if (b == 3 && i4 > 0 && (i > i4 || i == 88888888)) {
                            m670o(context2);
                            TbsLog.m393i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread -- update TBS.....", true);
                            b = -1;
                        }
                        if (!FileUtil.m415b(context2)) {
                            long a = C8663p.m251a();
                            long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context2).getDownloadMinFreeSpace();
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-529);
                            TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.ROM_NOT_ENOUGH, "rom is not enough when copying tbs core! curAvailROM=" + a + ",minReqRom=" + downloadMinFreeSpace);
                            f3796i.unlock();
                            f3797j.unlock();
                            m711b();
                            return;
                        }
                        if (b > 0 && (TbsShareManager.isThirdPartyApp(context2) || !TbsDownloader.m1013a(context2) || i == m680h(context2))) {
                            TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread return have copied is " + m680h(context2));
                            f3796i.unlock();
                            f3797j.unlock();
                            m711b();
                            return;
                        }
                        if (b == 0) {
                            int c2 = C8577m.m754a(context2).m743c("copy_retry_num");
                            if (c2 > 2) {
                                TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, "exceed copy retry num!");
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-530);
                                f3796i.unlock();
                                f3797j.unlock();
                                m711b();
                                return;
                            }
                            C8577m.m754a(context2).m752a("copy_retry_num", c2 + 1);
                        }
                        File q = m668q(context);
                        file = (TbsShareManager.isThirdPartyApp(context2) || !TbsDownloader.m1013a(context2)) ? m685f(context2, 1) : m669p(context2);
                        try {
                            if (q == null || file == null) {
                                if (q == null) {
                                    TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_SRCDIR_ERROR, "src-dir is null when copying tbs core!");
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-535);
                                }
                                if (file == null) {
                                    TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_TMPDIR_ERROR, "dst-dir is null when copying tbs core!");
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-536);
                                }
                            } else {
                                C8577m.m754a(context2).m755a(i, 0);
                                C8660o oVar = new C8660o();
                                oVar.m258a(q);
                                long currentTimeMillis = System.currentTimeMillis();
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-551);
                                boolean a2 = FileUtil.m426a(q, file, f3794c);
                                if (TbsDownloader.m1013a(context2)) {
                                    TbsShareManager.m941b(context2);
                                }
                                TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread time=" + (System.currentTimeMillis() - currentTimeMillis));
                                if (a2) {
                                    oVar.m257b(q);
                                    if (!oVar.m260a()) {
                                        TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread copy-verify fail!");
                                        FileUtil.m424a(file, true);
                                        TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_SRCDIR_ERROR, "TbsCopy-Verify fail after copying tbs core!");
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-531);
                                        f3796i.unlock();
                                        f3797j.unlock();
                                        m711b();
                                        return;
                                    }
                                    try {
                                        try {
                                            File file2 = new File(file, "1");
                                            properties = new Properties();
                                            try {
                                                if (file2.exists()) {
                                                    BufferedInputStream bufferedInputStream3 = new BufferedInputStream(new FileInputStream(file2));
                                                    try {
                                                        properties.load(bufferedInputStream3);
                                                        bufferedInputStream2 = bufferedInputStream3;
                                                        z = true;
                                                    } catch (Exception e4) {
                                                        e2 = e4;
                                                        bufferedInputStream = bufferedInputStream3;
                                                        try {
                                                            e2.printStackTrace();
                                                            if (bufferedInputStream != null) {
                                                            }
                                                            z = true;
                                                            if (z) {
                                                            }
                                                            z2 = true;
                                                            TbsLog.m394i("TbsInstaller", "copyTbsCoreInThread - md5_check_success:" + z2);
                                                            if (z) {
                                                            }
                                                            TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success!");
                                                            m681g(context2, true);
                                                            b2 = C8575l.m779b(context);
                                                            if (b2 != null) {
                                                            }
                                                            C8577m.m754a(context2).m755a(i, 1);
                                                            if (this.f3807k) {
                                                            }
                                                            instance.setInstallErrorCode(i2, str);
                                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-533);
                                                            TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success -- version:" + i);
                                                            if (Build.VERSION.SDK_INT >= 11) {
                                                            }
                                                            try {
                                                                SharedPreferences.Editor edit = sharedPreferences.edit();
                                                                edit.putInt("tbs_preload_x5_counter", i3);
                                                                edit.putInt("tbs_preload_x5_recorder", i3);
                                                                edit.putInt("tbs_preload_x5_version", i);
                                                                edit.commit();
                                                            } catch (Throwable th) {
                                                                TbsLog.m396e("TbsInstaller", "Init tbs_preload_x5_counter#2 exception:" + Log.getStackTraceString(th));
                                                            }
                                                            C8663p.m250a(context2);
                                                            f3796i.unlock();
                                                            f3797j.unlock();
                                                            m711b();
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            if (bufferedInputStream != null) {
                                                                try {
                                                                    bufferedInputStream.close();
                                                                } catch (IOException e5) {
                                                                    e5.printStackTrace();
                                                                }
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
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
                                                    } catch (IOException e6) {
                                                        e6.printStackTrace();
                                                    }
                                                }
                                            } catch (Exception e7) {
                                                e2 = e7;
                                                bufferedInputStream = null;
                                                e2.printStackTrace();
                                                if (bufferedInputStream != null) {
                                                    try {
                                                        bufferedInputStream.close();
                                                    } catch (IOException e8) {
                                                        e8.printStackTrace();
                                                    }
                                                }
                                                z = true;
                                                if (z) {
                                                }
                                                z2 = true;
                                                TbsLog.m394i("TbsInstaller", "copyTbsCoreInThread - md5_check_success:" + z2);
                                                if (z) {
                                                }
                                                TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success!");
                                                m681g(context2, true);
                                                b2 = C8575l.m779b(context);
                                                if (b2 != null) {
                                                    C8575l.m787a(new File(b2, !TbsDownloader.getOverSea(context2) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)), context2);
                                                }
                                                C8577m.m754a(context2).m755a(i, 1);
                                                if (this.f3807k) {
                                                }
                                                instance.setInstallErrorCode(i2, str);
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-533);
                                                TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success -- version:" + i);
                                                if (Build.VERSION.SDK_INT >= 11) {
                                                }
                                                SharedPreferences.Editor edit2 = sharedPreferences.edit();
                                                edit2.putInt("tbs_preload_x5_counter", i3);
                                                edit2.putInt("tbs_preload_x5_recorder", i3);
                                                edit2.putInt("tbs_preload_x5_version", i);
                                                edit2.commit();
                                                C8663p.m250a(context2);
                                                f3796i.unlock();
                                                f3797j.unlock();
                                                m711b();
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            bufferedInputStream = null;
                                        }
                                    } catch (Exception e9) {
                                        e2 = e9;
                                        properties = null;
                                    }
                                    if (z) {
                                        File[] listFiles = file.listFiles();
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-552);
                                        for (File file3 : listFiles) {
                                            if (!"1".equals(file3.getName()) && !file3.getName().endsWith(ShareConstants.DEX_SUFFIX) && !"tbs.conf".equals(file3.getName()) && !file3.isDirectory() && !file3.getName().endsWith(".prof")) {
                                                String a3 = C8626a.m378a(file3);
                                                String property = properties.getProperty(file3.getName(), "");
                                                if (property.equals("") || !a3.equals(property)) {
                                                    TbsLog.m396e("TbsInstaller", "md5_check_failure for (" + file3.getName() + ") targetMd5:" + property + ", realMd5:" + a3);
                                                    z2 = false;
                                                    break;
                                                }
                                                TbsLog.m394i("TbsInstaller", "md5_check_success for (" + file3.getName() + ")");
                                            }
                                        }
                                    }
                                    z2 = true;
                                    TbsLog.m394i("TbsInstaller", "copyTbsCoreInThread - md5_check_success:" + z2);
                                    if (z || z2) {
                                        TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success!");
                                        m681g(context2, true);
                                        b2 = C8575l.m779b(context);
                                        if (b2 != null && b2.exists()) {
                                            C8575l.m787a(new File(b2, !TbsDownloader.getOverSea(context2) ? "x5.oversea.tbs.org" : TbsDownloader.getBackupFileName(false)), context2);
                                        }
                                        C8577m.m754a(context2).m755a(i, 1);
                                        if (this.f3807k) {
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
                                        TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread success -- version:" + i);
                                        if (Build.VERSION.SDK_INT >= 11) {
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
                                        C8663p.m250a(context2);
                                    } else {
                                        TbsLog.m396e("TbsInstaller", "copyTbsCoreInThread - md5 incorrect -> delete destTmpDir!");
                                        FileUtil.m424a(file, true);
                                        TbsLogReport.getInstance(context2).setInstallErrorCode(TbsListener.ErrorCode.COPY_SRCDIR_ERROR, "TbsCopy-Verify md5 fail after copying tbs core!");
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-532);
                                        f3796i.unlock();
                                        f3797j.unlock();
                                        m711b();
                                        return;
                                    }
                                } else {
                                    TbsLog.m394i("TbsInstaller", "TbsInstaller-copyTbsCoreInThread fail!");
                                    C8577m.m754a(context2).m755a(i, 2);
                                    FileUtil.m424a(file, false);
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-534);
                                    TbsLogReport.getInstance(context2).setInstallErrorCode(212, "copy fail!");
                                }
                            }
                        } catch (Exception e10) {
                            e = e10;
                            TbsLogReport.getInstance(context2).setInstallErrorCode(215, e.toString());
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-537);
                            try {
                                FileUtil.m424a(file, false);
                                C8577m.m754a(context2).m755a(0, -1);
                            } catch (Exception e11) {
                                TbsLog.m396e("TbsInstaller", "[TbsInstaller-copyTbsCoreInThread] delete dstTmpDir throws exception:" + e11.getMessage() + CommonUtils.COMMA_STR + e11.getCause());
                            }
                            f3796i.unlock();
                            f3797j.unlock();
                            m711b();
                        }
                        f3796i.unlock();
                        f3797j.unlock();
                        m711b();
                    } catch (Throwable th5) {
                        f3796i.unlock();
                        f3797j.unlock();
                        m711b();
                        throw th5;
                    }
                } else {
                    m711b();
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-538);
                }
            }
        }
    }

    /* renamed from: a */
    private boolean m724a(Context context, File file) {
        return m722a(context, file, false);
    }

    /* renamed from: a */
    private boolean m722a(Context context, File file, boolean z) {
        TbsDownloadConfig instance;
        int i;
        TbsLog.m394i("TbsInstaller", "TbsInstaller-unzipTbs start");
        if (!FileUtil.m407c(file)) {
            TbsLogReport.getInstance(context).setInstallErrorCode(204, "apk is invalid!");
            instance = TbsDownloadConfig.getInstance(context);
            i = -520;
        } else {
            try {
                File tbsFolderDir = QbSdk.getTbsFolderDir(context);
                File file2 = z ? new File(tbsFolderDir, "core_share_decouple") : new File(tbsFolderDir, "core_unzip_tmp");
                if (file2.exists() && !TbsDownloader.m1013a(context)) {
                    FileUtil.m412b(file2);
                }
            } catch (Throwable th) {
                TbsLog.m396e("TbsInstaller", "TbsInstaller-unzipTbs -- delete unzip folder if exists exception" + Log.getStackTraceString(th));
            }
            File f = z ? m685f(context, 2) : m685f(context, 0);
            if (f == null) {
                TbsLogReport.getInstance(context).setInstallErrorCode(205, "tmp unzip dir is null!");
                instance = TbsDownloadConfig.getInstance(context);
                i = -521;
            } else {
                boolean z2 = true;
                try {
                    FileUtil.m428a(f);
                    if (z) {
                        FileUtil.m424a(f, true);
                    }
                    boolean a = FileUtil.m427a(file, f);
                    if (a) {
                        a = m714a(f, context);
                    }
                    if (z) {
                        for (String str : f.list()) {
                            File file3 = new File(f, str);
                            if (file3.getName().endsWith(ShareConstants.DEX_SUFFIX)) {
                                file3.delete();
                            }
                        }
                        try {
                            new File(m666s(context), "x5.tbs").delete();
                        } catch (Exception unused) {
                        }
                    }
                    if (!a) {
                        FileUtil.m412b(f);
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-522);
                        TbsLog.m396e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#1! exist:" + f.exists());
                    } else {
                        m681g(context, true);
                        if (z) {
                            File p = m669p(context);
                            FileUtil.m424a(p, true);
                            f.renameTo(p);
                            TbsShareManager.m941b(context);
                        }
                    }
                    return a;
                } catch (IOException e) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                    TbsLogReport.getInstance(context).setInstallErrorCode(206, e);
                    if (f == null || !f.exists()) {
                        z2 = false;
                    }
                    if (z2 && f != null) {
                        try {
                            FileUtil.m412b(f);
                            TbsLog.m396e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + f.exists());
                        } catch (Throwable th2) {
                            TbsLog.m396e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:" + Log.getStackTraceString(th2));
                        }
                    }
                    return false;
                } catch (Exception e2) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                    TbsLogReport.getInstance(context).setInstallErrorCode(207, e2);
                    if (f == null || !f.exists()) {
                        z2 = false;
                    }
                    if (z2 && f != null) {
                        try {
                            FileUtil.m412b(f);
                            TbsLog.m396e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + f.exists());
                        } catch (Throwable th3) {
                            TbsLog.m396e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:" + Log.getStackTraceString(th3));
                        }
                    }
                    return false;
                } finally {
                    TbsLog.m394i("TbsInstaller", "TbsInstaller-unzipTbs done");
                }
            }
        }
        instance.setInstallInterruptCode(i);
        return false;
    }

    /* renamed from: a */
    static boolean m721a(Context context, String str) {
        String str2;
        File file = new File(QbSdk.getTbsFolderDir(context), str);
        if (!file.exists()) {
            str2 = "TbsInstaller-isPrepareTbsCore, #1";
        } else if (!new File(file, "tbs.conf").exists()) {
            str2 = "TbsInstaller-isPrepareTbsCore, #2";
        } else {
            TbsLog.m394i("TbsInstaller", "TbsInstaller-isPrepareTbsCore, #3");
            return true;
        }
        TbsLog.m394i("TbsInstaller", str2);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m714a(File file, Context context) {
        Throwable th;
        Properties properties;
        boolean z;
        boolean z2;
        File[] listFiles;
        Exception e;
        TbsLog.m394i("TbsInstaller", "finalCheckForTbsCoreValidity - " + file + ", " + context);
        BufferedInputStream bufferedInputStream = null;
        try {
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
                            e.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            z = true;
                            TbsLog.m394i("TbsInstaller", "finalCheckForTbsCoreValidity - need_check:" + z);
                            if (z) {
                            }
                            z2 = true;
                            TbsLog.m394i("TbsInstaller", "finalCheckForTbsCoreValidity - md5_check_success:" + z2);
                            if (z) {
                            }
                            TbsLog.m394i("TbsInstaller", "finalCheckForTbsCoreValidity success!");
                            return true;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedInputStream = bufferedInputStream2;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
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
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                }
            } catch (Exception e7) {
                e = e7;
                properties = null;
            }
            TbsLog.m394i("TbsInstaller", "finalCheckForTbsCoreValidity - need_check:" + z);
            if (z) {
                for (File file3 : file.listFiles()) {
                    if (!"1".equals(file3.getName()) && !file3.getName().endsWith(ShareConstants.DEX_SUFFIX) && !"tbs.conf".equals(file3.getName()) && !file3.isDirectory() && !file3.getName().endsWith(".prof")) {
                        String a = C8626a.m378a(file3);
                        String property = properties.getProperty(file3.getName(), "");
                        if (property.equals("") || !property.equals(a)) {
                            TbsLog.m396e("TbsInstaller", "md5_check_failure for (" + file3.getName() + ") targetMd5:" + property + ", realMd5:" + a);
                            z2 = false;
                            break;
                        }
                        TbsLog.m394i("TbsInstaller", "md5_check_success for (" + file3.getName() + ")");
                    }
                }
            }
            z2 = true;
            TbsLog.m394i("TbsInstaller", "finalCheckForTbsCoreValidity - md5_check_success:" + z2);
            if (z || z2) {
                TbsLog.m394i("TbsInstaller", "finalCheckForTbsCoreValidity success!");
                return true;
            }
            TbsLog.m396e("TbsInstaller", "finalCheckForTbsCoreValidity - Verify failed after unzipping!");
            return false;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:236:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @TargetApi(11)
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m703b(Context context, String str, int i) {
        boolean z;
        Throwable th;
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
        if (m701c(context)) {
            TbsLog.m393i("TbsInstaller", "isTbsLocalInstalled --> no installation!", true);
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-502);
            return;
        }
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsApkPath=" + str);
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreTargetVer=" + i);
        TbsLog.m394i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread currentProcessId=" + Process.myPid());
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread currentThreadName=" + Thread.currentThread().getName());
        if ((Build.VERSION.SDK_INT >= 11 ? context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4) : context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0)).getInt("tbs_precheck_disable_version", -1) == i) {
            TbsLog.m396e("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- version:" + i + " is disabled by preload_x5_check!");
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-503);
        } else if (!FileUtil.m415b(context)) {
            long a = C8663p.m251a();
            long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-504);
            TbsLogReport instance3 = TbsLogReport.getInstance(context);
            instance3.setInstallErrorCode(TbsListener.ErrorCode.ROM_NOT_ENOUGH, "rom is not enough when installing tbs core! curAvailROM=" + a + ",minReqRom=" + downloadMinFreeSpace);
        } else if (!m665t(context)) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-505);
        } else {
            boolean tryLock = f3797j.tryLock();
            TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread locked =" + tryLock);
            if (tryLock) {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-507);
                f3796i.lock();
                try {
                    int c = C8577m.m754a(context).m743c("copy_core_ver");
                    int b = C8577m.m754a(context).m750b();
                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreCopyVer =" + c);
                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreInstallVer =" + b);
                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreTargetVer =" + i);
                    if ((b > 0 && i > b) || (c > 0 && i > c)) {
                        try {
                            m670o(context);
                        } catch (Throwable th2) {
                            th = th2;
                            z = false;
                            try {
                                f3796i.unlock();
                                f3797j.unlock();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            try {
                                m711b();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            if (z) {
                                QbSdk.f3386m.onInstallFinish(TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
                            }
                            throw th;
                        }
                    }
                    int c2 = C8577m.m754a(context).m746c();
                    int i5 = m678i(context);
                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread installStatus1=" + c2);
                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread tbsCoreInstalledVer=" + i5);
                    if (c2 >= 0 && c2 < 2) {
                        TbsLog.m393i("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- retry.....", true);
                        z2 = true;
                    } else if (c2 != 3 || i5 < 0 || (i <= i5 && i != 88888888)) {
                        z2 = false;
                    } else {
                        m670o(context);
                        TbsLog.m393i("TbsInstaller", "TbsInstaller-installTbsCoreInThread -- update TBS.....", true);
                        z2 = false;
                        c2 = -1;
                    }
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-508);
                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread installStatus2=" + c2);
                    if (c2 < 1) {
                        TbsLog.m393i("TbsInstaller", "STEP 2/2 begin installation.....", true);
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-509);
                        if (z2) {
                            int c3 = C8577m.m754a(context).m743c("unzip_retry_num");
                            if (c3 > 10) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(201, "exceed unzip retry num!");
                                m733E(context);
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-510);
                                try {
                                    f3796i.unlock();
                                    f3797j.unlock();
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                                try {
                                    m711b();
                                    return;
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                    return;
                                }
                            } else {
                                C8577m.m754a(context).m749b(c3 + 1);
                            }
                        }
                        if (str == null) {
                            str4 = C8577m.m754a(context).m740d("install_apk_path");
                            if (str4 == null) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(202, "apk path is null!");
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-511);
                                try {
                                    f3796i.unlock();
                                    f3797j.unlock();
                                } catch (Exception e5) {
                                    e5.printStackTrace();
                                }
                                try {
                                    m711b();
                                    return;
                                } catch (Exception e6) {
                                    e6.printStackTrace();
                                    return;
                                }
                            }
                        } else {
                            str4 = str;
                        }
                        TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreInThread apkPath =" + str4);
                        i2 = m696c(context, str4);
                        if (i2 == 0) {
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-512);
                            TbsLogReport.getInstance(context).setInstallErrorCode(203, "apk version is 0!");
                            try {
                                f3796i.unlock();
                                f3797j.unlock();
                            } catch (Exception e7) {
                                e7.printStackTrace();
                            }
                            try {
                                m711b();
                                return;
                            } catch (Exception e8) {
                                e8.printStackTrace();
                                return;
                            }
                        } else {
                            C8577m.m754a(context).m751a("install_apk_path", str4);
                            C8577m.m754a(context).m744c(i2, 0);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-548);
                            if (TbsDownloader.m1013a(context)) {
                                if (!m722a(context, new File(str4), true)) {
                                    TbsLogReport.getInstance(context).setInstallErrorCode(207, "unzipTbsApk failed", TbsLogReport.EventType.TYPE_INSTALL_DECOUPLE);
                                    try {
                                        f3796i.unlock();
                                        f3797j.unlock();
                                    } catch (Exception e9) {
                                        e9.printStackTrace();
                                    }
                                    try {
                                        m711b();
                                        return;
                                    } catch (Exception e10) {
                                        e10.printStackTrace();
                                        return;
                                    }
                                }
                            } else if (!m724a(context, new File(str4))) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(207, "unzipTbsApk failed");
                                try {
                                    f3796i.unlock();
                                    f3797j.unlock();
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                }
                                try {
                                    m711b();
                                    return;
                                } catch (Exception e12) {
                                    e12.printStackTrace();
                                    return;
                                }
                            }
                            if (z2) {
                                int b2 = C8577m.m754a(context).m747b("unlzma_status");
                                if (b2 > 5) {
                                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, "exceed unlzma retry num!");
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-553);
                                    m733E(context);
                                    C8575l.m775c(context);
                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, true);
                                    TbsDownloadConfig.getInstance(context).commit();
                                    try {
                                        f3796i.unlock();
                                        f3797j.unlock();
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                    }
                                    try {
                                        m711b();
                                        return;
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                        return;
                                    }
                                } else {
                                    C8577m.m754a(context).m741d(b2 + 1);
                                }
                            }
                            TbsLog.m394i("TbsInstaller", "unlzma begin");
                            int i6 = TbsDownloadConfig.getInstance().mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
                            if (m678i(context) != 0) {
                                Object a2 = QbSdk.m1037a(context, "can_unlzma", (Bundle) null);
                                if ((a2 == null || !(a2 instanceof Boolean)) ? false : ((Boolean) a2).booleanValue()) {
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("responseCode", i6);
                                    if (TbsDownloader.m1013a(context)) {
                                        str5 = "unzip_temp_path";
                                        absolutePath = m669p(context).getAbsolutePath();
                                    } else {
                                        str5 = "unzip_temp_path";
                                        absolutePath = m685f(context, 0).getAbsolutePath();
                                    }
                                    bundle.putString(str5, absolutePath);
                                    Object a3 = QbSdk.m1037a(context, "unlzma", bundle);
                                    if (a3 == null) {
                                        TbsLog.m394i("TbsInstaller", "unlzma return null");
                                        instance2 = TbsLogReport.getInstance(context);
                                        str6 = "unlzma is null";
                                    } else {
                                        if (a3 instanceof Boolean) {
                                            if (((Boolean) a3).booleanValue()) {
                                                TbsLog.m394i("TbsInstaller", "unlzma success");
                                            } else {
                                                TbsLog.m394i("TbsInstaller", "unlzma return false");
                                                instance2 = TbsLogReport.getInstance(context);
                                                str6 = "unlzma return false";
                                            }
                                        } else if (!(a3 instanceof Bundle)) {
                                            if (a3 instanceof Throwable) {
                                                TbsLog.m394i("TbsInstaller", "unlzma failure because Throwable" + Log.getStackTraceString((Throwable) a3));
                                                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNLZMA_FAIURE, (Throwable) a3);
                                            }
                                            z3 = false;
                                            if (!z3) {
                                                try {
                                                    f3796i.unlock();
                                                    f3797j.unlock();
                                                } catch (Exception e15) {
                                                    e15.printStackTrace();
                                                }
                                                try {
                                                    m711b();
                                                    return;
                                                } catch (Exception e16) {
                                                    e16.printStackTrace();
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
                            TbsLog.m394i("TbsInstaller", "unlzma finished");
                            C8577m.m754a(context).m744c(i2, 1);
                            i3 = 2;
                        }
                    } else {
                        if (TbsDownloader.m1013a(context)) {
                            if (str == null) {
                                str3 = C8577m.m754a(context).m740d("install_apk_path");
                                if (str3 == null) {
                                    TbsLogReport.getInstance(context).setInstallErrorCode(202, "apk path is null!");
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-511);
                                    try {
                                        f3796i.unlock();
                                        f3797j.unlock();
                                    } catch (Exception e17) {
                                        e17.printStackTrace();
                                    }
                                    try {
                                        m711b();
                                        return;
                                    } catch (Exception e18) {
                                        e18.printStackTrace();
                                        return;
                                    }
                                }
                            } else {
                                str3 = str;
                            }
                            m722a(context, new File(str3), true);
                        }
                        i3 = 2;
                        i2 = 0;
                    }
                    if (c2 < i3) {
                        if (z2) {
                            int c4 = C8577m.m754a(context).m743c("dexopt_retry_num");
                            if (c4 > 10) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(208, "exceed dexopt retry num!");
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-514);
                                m733E(context);
                                try {
                                    f3796i.unlock();
                                    f3797j.unlock();
                                } catch (Exception e19) {
                                    e19.printStackTrace();
                                }
                                try {
                                    m711b();
                                    return;
                                } catch (Exception e20) {
                                    e20.printStackTrace();
                                    return;
                                }
                            } else {
                                C8577m.m754a(context).m756a(c4 + 1);
                            }
                        }
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-549);
                        if (!m675j(context, 0)) {
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-515);
                            try {
                                f3796i.unlock();
                                f3797j.unlock();
                            } catch (Exception e21) {
                                e21.printStackTrace();
                            }
                            try {
                                m711b();
                                return;
                            } catch (Exception e22) {
                                e22.printStackTrace();
                                return;
                            }
                        } else {
                            C8577m.m754a(context).m744c(i2, 2);
                            TbsLog.m393i("TbsInstaller", "STEP 2/2 installation completed! you can restart!", true);
                            TbsLog.m394i("TbsInstaller", "STEP 2/2 installation completed! you can restart! version:" + i);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-516);
                            if (Build.VERSION.SDK_INT >= 11) {
                                sharedPreferences = context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 4);
                                i4 = 0;
                            } else {
                                i4 = 0;
                                sharedPreferences = context.getSharedPreferences("tbs_preloadx5_check_cfg_file", 0);
                            }
                            SharedPreferences.Editor edit = sharedPreferences.edit();
                            edit.putInt("tbs_preload_x5_counter", i4);
                            edit.putInt("tbs_preload_x5_recorder", i4);
                            edit.putInt("tbs_preload_x5_version", i);
                            edit.commit();
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-517);
                            if (i == 88888888) {
                                m731a(i, str, context);
                            }
                            if (this.f3807k) {
                                instance = TbsLogReport.getInstance(context);
                                u = m664u(context);
                                str2 = "continueInstallWithout core success";
                            } else {
                                instance = TbsLogReport.getInstance(context);
                                u = m664u(context);
                                str2 = "success";
                            }
                            instance.setInstallErrorCode(u, str2);
                        }
                    } else if (c2 == 2) {
                        try {
                            QbSdk.f3386m.onInstallFinish(200);
                        } catch (Throwable th3) {
                            th = th3;
                            z = true;
                            f3796i.unlock();
                            f3797j.unlock();
                            m711b();
                            if (z) {
                            }
                            throw th;
                        }
                    } else {
                        z4 = false;
                    }
                    try {
                        f3796i.unlock();
                        f3797j.unlock();
                    } catch (Exception e23) {
                        e23.printStackTrace();
                    }
                    try {
                        m711b();
                    } catch (Exception e24) {
                        e24.printStackTrace();
                    }
                    if (z4) {
                        QbSdk.f3386m.onInstallFinish(TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } else {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-519);
                m711b();
            }
        }
    }

    /* renamed from: b */
    private boolean m706b(Context context, File file) {
        try {
            File[] listFiles = file.listFiles(new FileFilter() { // from class: com.tencent.smtt.sdk.o.6
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    return file2.getName().endsWith(ShareConstants.JAR_SUFFIX);
                }
            });
            int length = listFiles.length;
            if (Build.VERSION.SDK_INT < 16 && context.getPackageName() != null && context.getPackageName().equalsIgnoreCase(TbsConfig.APP_DEMO)) {
                try {
                    Thread.sleep(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                } catch (Exception unused) {
                }
            }
            ClassLoader classLoader = context.getClassLoader();
            for (int i = 0; i < length; i++) {
                TbsLog.m394i("TbsInstaller", "jarFile: " + listFiles[i].getAbsolutePath());
                new DexClassLoader(listFiles[i].getAbsolutePath(), file.getAbsolutePath(), null, classLoader);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOPT_EXCEPTION, e.toString());
            TbsLog.m394i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
            return false;
        }
    }

    /* renamed from: c */
    private int m698c(Context context, Bundle bundle) {
        TbsLogReport instance;
        int i;
        try {
            Bundle a = QbSdk.m1040a(context, bundle);
            TbsLog.m394i("TbsInstaller", "tpatch finished,ret is" + a);
            int i2 = a.getInt("patch_result");
            if (i2 == 0) {
                String string = bundle.getString("new_apk_location");
                int i3 = bundle.getInt("new_core_ver");
                int a2 = m715a(new File(string));
                if (i3 != a2) {
                    TbsLog.m394i("TbsInstaller", "version not equals!!!" + i3 + "patchVersion:" + a2);
                    TbsLogReport instance2 = TbsLogReport.getInstance(context);
                    instance2.setInstallErrorCode(240, "version=" + i3 + ",patchVersion=" + a2);
                    return 1;
                }
                File file = new File(bundle.getString("backup_apk"));
                String a3 = C8627b.m370a(context, true, file);
                if (!"3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a".equals(a3)) {
                    TbsLog.m394i("TbsInstaller", "tpatch sig not equals!!!" + file + "signature:" + a3);
                    TbsLogReport instance3 = TbsLogReport.getInstance(context);
                    instance3.setInstallErrorCode(TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, "version=" + i3 + ",patchVersion=" + a2);
                    FileUtil.m412b(file);
                    return 0;
                }
                if (TbsDownloader.m1013a(context)) {
                    TbsLog.m394i("TbsInstaller", "Tpatch decouple success!");
                    instance = TbsLogReport.getInstance(context);
                    i = TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS;
                } else {
                    TbsLog.m394i("TbsInstaller", "Tpatch success!");
                    instance = TbsLogReport.getInstance(context);
                    i = TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS;
                }
                instance.setInstallErrorCode(i, "");
                return 0;
            }
            String string2 = bundle.getString("new_apk_location");
            if (!TextUtils.isEmpty(string2)) {
                FileUtil.m412b(new File(string2));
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
    private boolean m697c(Context context, File file) {
        File[] listFiles;
        try {
            File file2 = new File(file, "tbs_sdk_extension_dex.jar");
            File file3 = new File(file, "tbs_sdk_extension_dex.dex");
            new DexClassLoader(file2.getAbsolutePath(), file.getAbsolutePath(), null, context.getClassLoader());
            String a = C8558d.m833a(context, file3.getAbsolutePath());
            if (TextUtils.isEmpty(a)) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, "can not find oat command");
                return false;
            }
            for (File file4 : file.listFiles(new FileFilter() { // from class: com.tencent.smtt.sdk.o.7
                @Override // java.io.FileFilter
                public boolean accept(File file5) {
                    return file5.getName().endsWith(ShareConstants.JAR_SUFFIX);
                }
            })) {
                String substring = file4.getName().substring(0, file4.getName().length() - 4);
                Runtime.getRuntime().exec("/system/bin/dex2oat " + a.replaceAll("tbs_sdk_extension_dex", substring) + " --dex-location=" + m732a().m668q(context) + File.separator + substring + ShareConstants.JAR_SUFFIX).waitFor();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, e);
            return false;
        }
    }

    /* renamed from: c */
    private synchronized boolean m695c(Context context, boolean z) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch");
        boolean z2 = false;
        if (!m665t(context)) {
            return false;
        }
        boolean tryLock = f3796i.tryLock();
        TbsLog.m394i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch Locked =" + tryLock);
        if (tryLock) {
            int b = C8577m.m754a(context).m747b("tpatch_status");
            int a = m712a(false, context);
            TbsLog.m394i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch copyStatus =" + b);
            TbsLog.m394i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer =" + a);
            if (b == 1) {
                if (a == 0) {
                    TbsLog.m393i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer = 0", true);
                } else if (z) {
                    TbsLog.m393i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer != 0", true);
                }
                m660y(context);
                z2 = true;
            }
            f3796i.unlock();
        }
        m711b();
        return z2;
    }

    /* renamed from: d */
    private synchronized boolean m691d(Context context, boolean z) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy");
        boolean z2 = false;
        if (!m665t(context)) {
            return false;
        }
        boolean tryLock = f3796i.tryLock();
        TbsLog.m394i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy Locked =" + tryLock);
        if (tryLock) {
            int b = C8577m.m754a(context).m747b("copy_status");
            int a = m712a(false, context);
            TbsLog.m394i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy copyStatus =" + b);
            TbsLog.m394i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer =" + a);
            if (b == 1) {
                if (a == 0) {
                    TbsLog.m393i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer = 0", true);
                } else if (z) {
                    TbsLog.m393i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer != 0", true);
                }
                m659z(context);
                z2 = true;
            }
            f3796i.unlock();
        }
        m711b();
        return z2;
    }

    /* renamed from: e */
    private boolean m688e(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: e */
    private synchronized boolean m687e(Context context, boolean z) {
        if (context != null) {
            if (TbsConfig.APP_WX.equals(context.getApplicationContext().getApplicationInfo().packageName)) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INSTALL_FROM_UNZIP, ConstantUtils.PLACEHOLDER_STR_ONE);
            }
        }
        TbsLog.m394i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip canRenameTmpDir =" + z);
        TbsLog.m394i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #1 ");
        boolean z2 = false;
        try {
        } catch (Exception e) {
            QbSdk.m1038a(context, "TbsInstaller::enableTbsCoreFromUnzip Exception: " + e);
            e.printStackTrace();
        }
        if (!m665t(context)) {
            return false;
        }
        TbsLog.m394i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #2 ");
        boolean tryLock = f3796i.tryLock();
        TbsLog.m394i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip locked=" + tryLock);
        if (tryLock) {
            try {
                int c = C8577m.m754a(context).m746c();
                TbsLog.m394i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip installStatus=" + c);
                int a = m712a(false, context);
                if (c == 2) {
                    TbsLog.m394i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #4 ");
                    if (a == 0) {
                        TbsLog.m393i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer = 0", false);
                    } else if (z) {
                        TbsLog.m393i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer != 0", false);
                    }
                    m661x(context);
                    z2 = true;
                }
                f3796i.unlock();
            } catch (Throwable th) {
                f3796i.unlock();
                throw th;
            }
        }
        m711b();
        return z2;
    }

    /* renamed from: f */
    private synchronized boolean m684f(Context context, boolean z) {
        return false;
    }

    /* renamed from: g */
    private void m681g(Context context, boolean z) {
        if (context == null) {
            TbsLogReport.getInstance(context).setInstallErrorCode(225, "setTmpFolderCoreToRead context is null");
            return;
        }
        try {
            File file = new File(QbSdk.getTbsFolderDir(context), "tmp_folder_core_to_read.conf");
            if (!z) {
                FileUtil.m412b(file);
            } else if (!file.exists()) {
                file.createNewFile();
            }
        } catch (Exception e) {
            TbsLogReport instance = TbsLogReport.getInstance(context);
            instance.setInstallErrorCode(225, "setTmpFolderCoreToRead Exception message is " + e.getMessage() + " Exception cause is " + e.getCause());
        }
    }

    /* renamed from: h */
    private void m679h(Context context, int i) {
        TbsLog.m394i("TbsInstaller", "proceedTpatchStatus,result=" + i);
        if (i == 0) {
            if (TbsDownloader.m1013a(context)) {
                m677i(context, 6);
            } else {
                m681g(context, true);
                C8577m.m754a(context).m748b(TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0), 1);
            }
        }
        QbSdk.setTBSInstallingStatus(false);
    }

    /* renamed from: i */
    private void m677i(Context context, int i) {
        File f = m732a().m685f(context, i);
        m732a().m681g(context, true);
        File p = m669p(context);
        FileUtil.m424a(p, true);
        f.renameTo(p);
        TbsShareManager.m941b(context);
    }

    /* renamed from: j */
    private boolean m675j(Context context, int i) {
        File file;
        boolean z;
        TbsLog.m394i("TbsInstaller", "TbsInstaller-doTbsDexOpt start - dirMode: " + i);
        boolean z2 = false;
        try {
            if (i != 0) {
                if (i == 1) {
                    file = m685f(context, 1);
                } else if (i != 2) {
                    TbsLog.m396e("TbsInstaller", "doDexoptOrDexoat mode error: " + i);
                    return false;
                } else {
                    file = m668q(context);
                }
            } else if (TbsDownloader.m1013a(context)) {
                return true;
            } else {
                file = m685f(context, 0);
            }
            String property = System.getProperty("java.vm.version");
            z = property != null && property.startsWith("2");
            boolean z3 = Build.VERSION.SDK_INT == 23;
            boolean z4 = TbsDownloadConfig.getInstance(context).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, false);
            if (z && z3 && !z4) {
                z2 = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOPT_EXCEPTION, e.toString());
        }
        if (z2 && m697c(context, file)) {
            TbsLog.m394i("TbsInstaller", "doTbsDexOpt -- doDexoatForArtVm");
            return true;
        } else if (z) {
            TbsLog.m394i("TbsInstaller", "doTbsDexOpt -- is ART mode, skip!");
            TbsLog.m394i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
            return true;
        } else {
            TbsLog.m394i("TbsInstaller", "doTbsDexOpt -- doDexoptForDavlikVM");
            return m706b(context, file);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: s */
    public static File m666s(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_private");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* renamed from: u */
    private int m664u(Context context) {
        boolean z = true;
        if (C8577m.m754a(context).m742d() != 1) {
            z = false;
        }
        boolean a = TbsDownloader.m1013a(context);
        if (z) {
            return a ? TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS : TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS;
        }
        if (a) {
            return TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS;
        }
        return 200;
    }

    /* renamed from: v */
    private static boolean m663v(Context context) {
        String str;
        if (context == null) {
            str = "TbsInstaller-getTmpFolderCoreToRead, #1";
        } else {
            try {
                if (new File(QbSdk.getTbsFolderDir(context), "tmp_folder_core_to_read.conf").exists()) {
                    TbsLog.m394i("TbsInstaller", "TbsInstaller-getTmpFolderCoreToRead, #2");
                    return true;
                }
                TbsLog.m394i("TbsInstaller", "TbsInstaller-getTmpFolderCoreToRead, #3");
                return false;
            } catch (Exception unused) {
                str = "TbsInstaller-getTmpFolderCoreToRead, #4";
            }
        }
        TbsLog.m394i("TbsInstaller", str);
        return true;
    }

    /* renamed from: w */
    private boolean m662w(Context context) {
        boolean z;
        TbsLog.m394i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock #1 ");
        try {
            z = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            z = true;
        }
        TbsLog.m394i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock #2  enabled is " + z);
        f3798l = !z ? C8615w.m526a().m522b(context) : FileUtil.m403f(context);
        if (f3798l == null) {
            TbsLog.m394i("TbsInstaller", "getTbsCoreRenameFileLock## failed!");
            return false;
        }
        TbsLog.m394i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock true ");
        return true;
    }

    /* renamed from: x */
    private void m661x(Context context) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip");
        if (!m662w(context)) {
            TbsLog.m394i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m737A(context);
            m736B(context);
            TbsLog.m394i("TbsInstaller", "after renameTbsCoreShareDir");
            if (!TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.m394i("TbsInstaller", "prepare to shareTbsCore");
                TbsShareManager.m945a(context);
            } else {
                TbsLog.m394i("TbsInstaller", "is thirdapp and not chmod");
            }
            C8577m.m754a(context).m756a(0);
            C8577m.m754a(context).m749b(0);
            C8577m.m754a(context).m741d(0);
            C8577m.m754a(context).m752a("incrupdate_retry_num", 0);
            C8577m.m754a(context).m744c(0, 3);
            C8577m.m754a(context).m753a("");
            C8577m.m754a(context).m752a("tpatch_num", 0);
            C8577m.m754a(context).m745c(-1);
            if (!TbsShareManager.isThirdPartyApp(context)) {
                int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                if (i <= 0 || i == m732a().m680h(context) || i != m732a().m678i(context)) {
                    TbsLog.m394i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip #1 deCoupleCoreVersion is " + i + " getTbsCoreShareDecoupleCoreVersion is " + m732a().m680h(context) + " getTbsCoreInstalledVerInNolock is " + m732a().m678i(context));
                } else {
                    m671n(context);
                }
            }
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsShareManager.writeCoreInfoForThirdPartyApp(context, m672m(context), true);
            }
            f3792a.set(0);
            f3801o = 0;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLogReport instance = TbsLogReport.getInstance(context);
            instance.setInstallErrorCode(TbsListener.ErrorCode.RENAME_EXCEPTION, "exception when renameing from unzip:" + th.toString());
            TbsLog.m395e("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip Exception", true);
        }
        m683g(context);
    }

    /* renamed from: y */
    private void m660y(Context context) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromTpatch");
        if (!m662w(context)) {
            TbsLog.m394i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m737A(context);
            m734D(context);
            TbsShareManager.m945a(context);
            C8577m.m754a(context).m748b(0, -1);
            C8577m.m754a(context).m752a("tpatch_num", 0);
            f3792a.set(0);
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport instance = TbsLogReport.getInstance(context);
            instance.setInstallErrorCode(TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, "exception when renameing from tpatch:" + e.toString());
        }
        m683g(context);
    }

    /* renamed from: z */
    private void m659z(Context context) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromCopy");
        if (!m662w(context)) {
            TbsLog.m394i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m737A(context);
            m735C(context);
            TbsShareManager.m945a(context);
            C8577m.m754a(context).m755a(0, 3);
            C8577m.m754a(context).m752a("tpatch_num", 0);
            if (!TbsShareManager.isThirdPartyApp(context)) {
                int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                if (i <= 0 || i == m732a().m680h(context) || i != m732a().m678i(context)) {
                    TbsLog.m394i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromCopy #1 deCoupleCoreVersion is " + i + " getTbsCoreShareDecoupleCoreVersion is " + m732a().m680h(context) + " getTbsCoreInstalledVerInNolock is " + m732a().m678i(context));
                } else {
                    m671n(context);
                }
            }
            f3792a.set(0);
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport instance = TbsLogReport.getInstance(context);
            instance.setInstallErrorCode(TbsListener.ErrorCode.RENAME_EXCEPTION, "exception when renameing from copy:" + e.toString());
        }
        m683g(context);
    }

    /* renamed from: a */
    int m715a(File file) {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsVersion  tbsShareDir is " + file);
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
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                return 0;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        } catch (Exception unused6) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m713a(String str) {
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
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                return 0;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        } catch (Exception unused6) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public int m712a(boolean z, Context context) {
        if (z || f3792a.get().intValue() <= 0) {
            f3792a.set(Integer.valueOf(m678i(context)));
        }
        return f3792a.get().intValue();
    }

    /* renamed from: a */
    File m728a(Context context, int i, boolean z) {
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
        TbsLog.m394i("TbsInstaller", "type=" + i + "needMakeDir=" + z + "folder=" + str);
        File file = new File(tbsFolderDir, str);
        if (!file.isDirectory()) {
            if (!z) {
                str2 = "getCoreDir,no need mkdir";
            } else if (!file.mkdir()) {
                str2 = "getCoreDir,mkdir false";
            }
            TbsLog.m394i("TbsInstaller", str2);
            return null;
        }
        return file;
    }

    /* renamed from: a */
    public void m729a(Context context, int i) {
        m681g(context, true);
        C8577m.m754a(context).m744c(i, 2);
    }

    /* renamed from: a */
    void m725a(Context context, Bundle bundle) {
        if (bundle != null && context != null) {
            Object[] objArr = {context, bundle};
            Message message = new Message();
            message.what = 3;
            message.obj = objArr;
            f3799m.sendMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m723a(Context context, File file, int i) {
        TbsLog.m394i("TbsInstaller", "unzipTbsCoreToThirdAppTmp,ctx=" + context + "File=" + file + "coreVersion=" + i);
        if (file != null && context != null) {
            Object[] objArr = {context, file, Integer.valueOf(i)};
            Message message = new Message();
            message.what = 4;
            message.obj = objArr;
            f3799m.sendMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m720a(Context context, String str, int i) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCore tbsApkPath=" + str);
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCore tbsCoreTargetVer=" + i);
        TbsLog.m394i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCore currentThreadName=" + Thread.currentThread().getName());
        Object[] objArr = {context, str, Integer.valueOf(i)};
        Message message = new Message();
        message.what = 1;
        message.obj = objArr;
        f3799m.sendMessage(message);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m719a(Context context, boolean z) {
        int c;
        int b;
        int c2;
        int b2;
        boolean z2 = true;
        if (z) {
            this.f3807k = true;
        }
        TbsLog.m394i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m394i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m394i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentThreadName=" + Thread.currentThread().getName());
        if (m665t(context)) {
            String d = null;
            if (f3796i.tryLock()) {
                try {
                    c = C8577m.m754a(context).m746c();
                    b = C8577m.m754a(context).m750b();
                    d = C8577m.m754a(context).m740d("install_apk_path");
                    c2 = C8577m.m754a(context).m743c("copy_core_ver");
                    b2 = C8577m.m754a(context).m747b("copy_status");
                } finally {
                    f3796i.unlock();
                }
            } else {
                c = -1;
                b = 0;
                c2 = 0;
                b2 = -1;
            }
            m711b();
            TbsLog.m394i("TbsInstaller", "TbsInstaller-continueInstallTbsCore installStatus=" + c);
            TbsLog.m394i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreInstallVer=" + b);
            TbsLog.m394i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsApkPath=" + d);
            TbsLog.m394i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreCopyVer=" + c2);
            TbsLog.m394i("TbsInstaller", "TbsInstaller-continueInstallTbsCore copyStatus=" + b2);
            if (TbsShareManager.isThirdPartyApp(context)) {
                m700c(context, TbsShareManager.m942a(context, false));
                return;
            }
            int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            if (!(i == 1 || i == 2 || i == 4)) {
                z2 = false;
            }
            if (!(z2 || i == 0 || i == 5)) {
                Bundle bundle = new Bundle();
                bundle.putInt("operation", 10001);
                m725a(context, bundle);
            }
            if (c > -1 && c < 2) {
                m720a(context, d, b);
            }
            if (b2 == 0) {
                m709b(context, c2);
            }
        }
    }

    /* renamed from: a */
    public synchronized boolean m727a(final Context context, final Context context2) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp");
        if (f3802p) {
            return true;
        }
        f3802p = true;
        new Thread() { // from class: com.tencent.smtt.sdk.o.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                File file;
                C8579o oVar;
                Context context3;
                TbsLog.m394i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp thread start");
                try {
                    if (context2 == null) {
                        file = new File(TbsShareManager.getHostCorePathAppDefined());
                    } else {
                        if (!TbsShareManager.isThirdPartyApp(context)) {
                            oVar = C8579o.this;
                            context3 = context2;
                        } else if (TbsShareManager.m939c(context) == null || !TbsShareManager.m939c(context).contains("decouple")) {
                            oVar = C8579o.this;
                            context3 = context2;
                        } else {
                            file = C8579o.this.m669p(context2);
                        }
                        file = oVar.m668q(context3);
                    }
                    File q = C8579o.this.m668q(context);
                    int i = Build.VERSION.SDK_INT;
                    if (i != 19 && i < 21) {
                        FileUtil.m426a(file, q, new FileFilter() { // from class: com.tencent.smtt.sdk.o.4.1
                            @Override // java.io.FileFilter
                            public boolean accept(File file2) {
                                return file2.getName().endsWith(ShareConstants.DEX_SUFFIX);
                            }
                        });
                    }
                    FileUtil.m426a(file, q, new FileFilter() { // from class: com.tencent.smtt.sdk.o.4.2
                        @Override // java.io.FileFilter
                        public boolean accept(File file2) {
                            return file2.getName().endsWith("tbs.conf");
                        }
                    });
                    TbsLog.m394i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp thread done");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.start();
        return true;
    }

    /* renamed from: a */
    public boolean m718a(Context context, File[] fileArr) {
        return false;
    }

    /* renamed from: b */
    Context m704b(Context context, String str) {
        try {
            if (context.getPackageName() == str || !TbsPVConfig.getInstance(context).isEnableNoCoreGray()) {
                return context.createPackageContext(str, 2);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public File m708b(Context context, Context context2) {
        File file = new File(QbSdk.getTbsFolderDir(context2), "core_share");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        TbsLog.m394i("TbsInstaller", "getTbsCoreShareDir,mkdir false");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void m711b() {
        if (this.f3803e <= 0) {
            TbsLog.m394i("TbsInstaller", "releaseTbsInstallingFileLock currentTbsFileLockStackCount=" + this.f3803e + "call stack:" + Log.getStackTraceString(new Throwable()));
        } else if (this.f3803e > 1) {
            TbsLog.m394i("TbsInstaller", "releaseTbsInstallingFileLock with skip");
            this.f3803e--;
        } else {
            if (this.f3803e == 1) {
                TbsLog.m394i("TbsInstaller", "releaseTbsInstallingFileLock without skip");
                FileUtil.m416a(this.f3804f, this.f3805g);
                this.f3803e = 0;
            }
        }
    }

    /* renamed from: b */
    public void m710b(Context context) {
        m681g(context, true);
        C8577m.m754a(context).m744c(m680h(context), 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ee A[Catch: all -> 0x03cd, Exception -> 0x03d2, TryCatch #9 {Exception -> 0x03d2, all -> 0x03cd, blocks: (B:20:0x00d0, B:53:0x01c2, B:55:0x01c8, B:68:0x01e4, B:70:0x01ee, B:72:0x020b, B:73:0x0213, B:75:0x0219, B:76:0x0221, B:78:0x0227, B:79:0x022f, B:86:0x0265, B:88:0x0273, B:90:0x0280, B:122:0x03b2), top: B:169:0x00d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0265 A[Catch: all -> 0x03cd, Exception -> 0x03d2, TRY_ENTER, TryCatch #9 {Exception -> 0x03d2, all -> 0x03cd, blocks: (B:20:0x00d0, B:53:0x01c2, B:55:0x01c8, B:68:0x01e4, B:70:0x01ee, B:72:0x020b, B:73:0x0213, B:75:0x0219, B:76:0x0221, B:78:0x0227, B:79:0x022f, B:86:0x0265, B:88:0x0273, B:90:0x0280, B:122:0x03b2), top: B:169:0x00d0 }] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v21, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m707b(Context context, Bundle bundle) {
        Exception e;
        int i;
        String str;
        TbsLogReport tbsLogReport;
        int i2;
        String str2;
        TbsLogReport tbsLogReport2;
        boolean z;
        int i3;
        Bundle bundle2;
        int i4;
        String str3;
        TbsLogReport tbsLogReport3;
        int c;
        int i5;
        String str4;
        TbsLog.m394i("TbsInstaller", "TbsInstaller installLocalTbsCoreExInThreadthread " + Thread.currentThread().getName() + Log.getStackTraceString(new Throwable()));
        if (m701c(context)) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-539);
            return;
        }
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread");
        if (bundle != null && context != null) {
            if (!FileUtil.m415b(context)) {
                long a = C8663p.m251a();
                long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.ROM_NOT_ENOUGH, "rom is not enough when patching tbs core! curAvailROM=" + a + ",minReqRom=" + downloadMinFreeSpace);
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-540);
            } else if (!m665t(context)) {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-541);
            } else {
                boolean tryLock = f3797j.tryLock();
                TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread locked=" + tryLock);
                if (tryLock) {
                    SharedPreferences sharedPreferences = TbsDownloadConfig.getInstance(context).mPreferences;
                    Bundle bundle3 = TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE;
                    int i6 = sharedPreferences.getInt(bundle3, 0);
                    int i7 = 1;
                    try {
                        try {
                            try {
                                QbSdk.setTBSInstallingStatus(true);
                                if (i6 == 5) {
                                    try {
                                        int c2 = m698c(context, bundle);
                                        if (c2 == 1) {
                                            try {
                                                C8577m.m754a(context).m752a("tpatch_num", C8577m.m754a(context).m743c("tpatch_num") + 1);
                                            } catch (Exception e2) {
                                                e = e2;
                                                TbsLog.m394i("TbsInstaller", "installLocalTbsCoreExInThread exception:" + Log.getStackTraceString(e));
                                                e.printStackTrace();
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                f3797j.unlock();
                                                m711b();
                                                if (i6 == 5) {
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                i7 = c2;
                                                bundle3 = 0;
                                                f3797j.unlock();
                                                m711b();
                                                if (i6 == 5) {
                                                    m679h(context, i7);
                                                    return;
                                                }
                                                if (i7 == 0) {
                                                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                    C8577m.m754a(context).m752a("incrupdate_retry_num", 0);
                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                    C8577m.m754a(context).m744c(0, -1);
                                                    C8577m.m754a(context).m745c(1);
                                                    String string = bundle3.getString("apk_path");
                                                    C8575l.m787a(new File(string), context);
                                                    m703b(context, string, bundle3.getInt("tbs_core_ver"));
                                                    if (TbsDownloader.m1013a(context)) {
                                                        C8577m.m754a(context).m745c(-1);
                                                    }
                                                } else if (i7 != 2) {
                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                    TbsDownloadConfig.getInstance(context).commit();
                                                    boolean a2 = TbsDownloader.m1013a(context);
                                                    TbsLogReport instance = TbsLogReport.getInstance(context);
                                                    if (a2) {
                                                        str4 = "decouple incrUpdate fail! patch ret=" + i7;
                                                        i5 = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                    } else {
                                                        str4 = "incrUpdate fail! patch ret=" + i7;
                                                        i5 = 217;
                                                    }
                                                    instance.setInstallErrorCode(i5, str4);
                                                } else {
                                                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                                }
                                                QbSdk.setTBSInstallingStatus(false);
                                                throw th;
                                            }
                                        }
                                        f3797j.unlock();
                                        m711b();
                                        if (i6 == 5) {
                                            m679h(context, c2);
                                            return;
                                        }
                                        if (c2 == 0) {
                                            TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                            C8577m.m754a(context).m752a("incrupdate_retry_num", 0);
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                            C8577m.m754a(context).m744c(0, -1);
                                            C8577m.m754a(context).m745c(1);
                                            Bundle bundle4 = null;
                                            String string2 = bundle4.getString("apk_path");
                                            C8575l.m787a(new File(string2), context);
                                            m703b(context, string2, bundle4.getInt("tbs_core_ver"));
                                            if (TbsDownloader.m1013a(context)) {
                                                C8577m.m754a(context).m745c(-1);
                                            }
                                        } else if (c2 == 2) {
                                            TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                        } else {
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                            TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                            TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                            TbsDownloadConfig.getInstance(context).commit();
                                            if (TbsDownloader.m1013a(context)) {
                                                tbsLogReport2 = TbsLogReport.getInstance(context);
                                                str2 = "decouple incrUpdate fail! patch ret=" + c2;
                                                i2 = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                            } else {
                                                tbsLogReport2 = TbsLogReport.getInstance(context);
                                                str2 = "incrUpdate fail! patch ret=" + c2;
                                                i2 = 217;
                                            }
                                            tbsLogReport2.setInstallErrorCode(i2, str2);
                                        }
                                        QbSdk.setTBSInstallingStatus(false);
                                    } catch (Exception e3) {
                                        e = e3;
                                        TbsLog.m394i("TbsInstaller", "installLocalTbsCoreExInThread exception:" + Log.getStackTraceString(e));
                                        e.printStackTrace();
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                        TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                        f3797j.unlock();
                                        m711b();
                                        if (i6 == 5) {
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bundle3 = 0;
                                        i7 = 2;
                                        f3797j.unlock();
                                        m711b();
                                        if (i6 == 5) {
                                        }
                                    }
                                } else {
                                    if (m678i(context) > 0 && C8577m.m754a(context).m742d() != 1) {
                                        if (!(i6 == 1 || i6 == 2 || i6 == 4)) {
                                            z = false;
                                            if (!z && i6 != 0) {
                                                c = C8577m.m754a(context).m743c("incrupdate_retry_num");
                                                if (c <= 5) {
                                                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread exceed incrupdate num");
                                                    String string3 = bundle.getString("old_apk_location");
                                                    String string4 = bundle.getString("new_apk_location");
                                                    String string5 = bundle.getString("diff_file_location");
                                                    if (!TextUtils.isEmpty(string3)) {
                                                        FileUtil.m412b(new File(string3));
                                                    }
                                                    if (!TextUtils.isEmpty(string4)) {
                                                        FileUtil.m412b(new File(string4));
                                                    }
                                                    if (!TextUtils.isEmpty(string5)) {
                                                        FileUtil.m412b(new File(string5));
                                                    }
                                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                    TbsDownloadConfig.getInstance(context).commit();
                                                    TbsLogReport.getInstance(context).setInstallErrorCode(224, "incrUpdate exceed retry max num");
                                                    f3797j.unlock();
                                                    m711b();
                                                    if (i6 == 5) {
                                                        m679h(context, 2);
                                                        return;
                                                    }
                                                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                                    QbSdk.setTBSInstallingStatus(false);
                                                    return;
                                                }
                                                C8577m.m754a(context).m752a("incrupdate_retry_num", c + 1);
                                                File s = m666s(context);
                                                if (s != null && new File(s, "x5.tbs").exists()) {
                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-550);
                                                    bundle3 = QbSdk.m1040a(context, bundle);
                                                    if (bundle3 == 0) {
                                                        try {
                                                            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_ERROR_DETAIL, "result null : " + bundle.getInt("new_core_ver"));
                                                            i3 = 1;
                                                            bundle2 = bundle3;
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            TbsLog.m394i("TbsInstaller", "installLocalTbsCoreExInThread exception:" + Log.getStackTraceString(e));
                                                            e.printStackTrace();
                                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                            TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                            f3797j.unlock();
                                                            m711b();
                                                            if (i6 == 5) {
                                                            }
                                                        }
                                                    } else {
                                                        try {
                                                            i3 = bundle3.getInt("patch_result");
                                                            bundle2 = bundle3;
                                                            if (i3 != 0) {
                                                                try {
                                                                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INCR_ERROR_DETAIL, "result " + i3 + " : " + bundle.getInt("new_core_ver"));
                                                                    bundle2 = bundle3;
                                                                } catch (Exception e5) {
                                                                    e = e5;
                                                                    TbsLog.m394i("TbsInstaller", "installLocalTbsCoreExInThread exception:" + Log.getStackTraceString(e));
                                                                    e.printStackTrace();
                                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                                    TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                                    f3797j.unlock();
                                                                    m711b();
                                                                    if (i6 == 5) {
                                                                        m679h(context, 1);
                                                                        return;
                                                                    }
                                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                                    TbsDownloadConfig.getInstance(context).commit();
                                                                    if (TbsDownloader.m1013a(context)) {
                                                                        tbsLogReport = TbsLogReport.getInstance(context);
                                                                        str = "decouple incrUpdate fail! patch ret=1";
                                                                        i = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                                    } else {
                                                                        tbsLogReport = TbsLogReport.getInstance(context);
                                                                        str = "incrUpdate fail! patch ret=1";
                                                                        i = 217;
                                                                    }
                                                                    tbsLogReport.setInstallErrorCode(i, str);
                                                                    QbSdk.setTBSInstallingStatus(false);
                                                                    return;
                                                                }
                                                            }
                                                        } catch (Exception e6) {
                                                            e = e6;
                                                            TbsLog.m394i("TbsInstaller", "installLocalTbsCoreExInThread exception:" + Log.getStackTraceString(e));
                                                            e.printStackTrace();
                                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                            TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                            f3797j.unlock();
                                                            m711b();
                                                            if (i6 == 5) {
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            i7 = 2;
                                                            f3797j.unlock();
                                                            m711b();
                                                            if (i6 == 5) {
                                                            }
                                                        }
                                                    }
                                                    f3797j.unlock();
                                                    m711b();
                                                    if (i6 == 5) {
                                                        m679h(context, i3);
                                                        return;
                                                    }
                                                    if (i3 == 0) {
                                                        TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                        C8577m.m754a(context).m752a("incrupdate_retry_num", 0);
                                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                        C8577m.m754a(context).m744c(0, -1);
                                                        C8577m.m754a(context).m745c(1);
                                                        String string6 = bundle2.getString("apk_path");
                                                        C8575l.m787a(new File(string6), context);
                                                        m703b(context, string6, bundle2.getInt("tbs_core_ver"));
                                                        if (TbsDownloader.m1013a(context)) {
                                                            C8577m.m754a(context).m745c(-1);
                                                        }
                                                    } else if (i3 == 2) {
                                                        TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                                    } else {
                                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                        TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL");
                                                        TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
                                                        TbsDownloadConfig.getInstance(context).commit();
                                                        if (TbsDownloader.m1013a(context)) {
                                                            tbsLogReport3 = TbsLogReport.getInstance(context);
                                                            str3 = "decouple incrUpdate fail! patch ret=" + i3;
                                                            i4 = TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                        } else {
                                                            tbsLogReport3 = TbsLogReport.getInstance(context);
                                                            str3 = "incrUpdate fail! patch ret=" + i3;
                                                            i4 = 217;
                                                        }
                                                        tbsLogReport3.setInstallErrorCode(i4, str3);
                                                    }
                                                    QbSdk.setTBSInstallingStatus(false);
                                                    return;
                                                }
                                            }
                                            bundle2 = null;
                                            i3 = 2;
                                            f3797j.unlock();
                                            m711b();
                                            if (i6 == 5) {
                                            }
                                        }
                                        z = true;
                                        if (!z) {
                                            c = C8577m.m754a(context).m743c("incrupdate_retry_num");
                                            if (c <= 5) {
                                            }
                                        }
                                        bundle2 = null;
                                        i3 = 2;
                                        f3797j.unlock();
                                        m711b();
                                        if (i6 == 5) {
                                        }
                                    }
                                    QbSdk.setTBSInstallingStatus(false);
                                    f3797j.unlock();
                                    m711b();
                                    if (i6 == 5) {
                                        m679h(context, 2);
                                        return;
                                    }
                                    TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH");
                                    QbSdk.setTBSInstallingStatus(false);
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                i7 = 1;
                            }
                        } catch (Exception e7) {
                            e = e7;
                        } catch (Throwable th5) {
                            th = th5;
                            bundle3 = 0;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } else {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-547);
                    m711b();
                }
            }
        }
    }

    /* renamed from: b */
    public void m705b(Context context, File file, int i) {
        FileOutputStream b = FileUtil.m413b(context, true, "core_unzip.lock");
        FileLock a = FileUtil.m433a(context, b);
        if (a != null) {
            TbsLog.m394i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread #1");
            boolean a2 = m722a(context, file, false);
            TbsLog.m394i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread result is " + a2);
            if (a2) {
                m732a().m729a(context, i);
            }
            FileUtil.m416a(a, b);
            return;
        }
        TbsLog.m394i("TbsInstaller", "can not get Core unzip FileLock,skip!!!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m702b(Context context, boolean z) {
        String str;
        if (!QbSdk.f3375b) {
            if (Build.VERSION.SDK_INT < 8) {
                TbsLog.m395e("TbsInstaller", "android version < 2.1 no need install X5 core", true);
                return;
            }
            TbsLog.m394i("TbsInstaller", "Tbsinstaller installTbsCoreIfNeeded #1 ");
            if (TbsShareManager.isThirdPartyApp(context) && C8577m.m754a(context).m747b("remove_old_core") == 1 && z) {
                try {
                    FileUtil.m412b(m732a().m668q(context));
                    TbsLog.m394i("TbsInstaller", "thirdAPP success--> delete old core_share Directory");
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                C8577m.m754a(context).m752a("remove_old_core", 0);
            }
            if (m663v(context)) {
                TbsLog.m394i("TbsInstaller", "Tbsinstaller installTbsCoreIfNeeded #2 ");
                if (m721a(context, "core_unzip_tmp") && m687e(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromUnzip!!";
                } else if (m721a(context, "core_share_backup_tmp") && m684f(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromBackup!!";
                } else if (m721a(context, "core_copy_tmp") && m691d(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromCopy!!";
                } else if (m721a(context, "tpatch_tmp") && m695c(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromTpatch!!";
                } else {
                    TbsLog.m393i("TbsInstaller", "TbsInstaller-installTbsCoreIfNeeded, error !!", true);
                    return;
                }
                TbsLog.m393i("TbsInstaller", str, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m709b(Context context, int i) {
        if (TbsDownloader.getOverSea(context)) {
            return false;
        }
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTbsCore targetTbsCoreVer=" + i);
        TbsLog.m394i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentThreadName=" + Thread.currentThread().getName());
        Context d = m693d(context, i);
        if (d != null) {
            Object[] objArr = {d, context, Integer.valueOf(i)};
            Message message = new Message();
            message.what = 2;
            message.obj = objArr;
            f3799m.sendMessage(message);
            return true;
        }
        TbsLog.m394i("TbsInstaller", "TbsInstaller--installLocalTbsCore copy from null");
        return false;
    }

    /* renamed from: c */
    int m696c(Context context, String str) {
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 0);
        if (packageArchiveInfo != null) {
            return packageArchiveInfo.versionCode;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public File m699c(Context context, Context context2) {
        File file = new File(QbSdk.getTbsFolderDir(context2), "core_share_decouple");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        return null;
    }

    /* renamed from: c */
    void m700c(Context context, int i) {
        int i2;
        TbsLog.m394i("TbsInstaller", "TbsInstaller-installTbsCoreForThirdPartyApp");
        if (i > 0 && (i2 = m678i(context)) != i) {
            Context e = TbsShareManager.m935e(context);
            if (e != null || TbsShareManager.getHostCorePathAppDefined() != null) {
                TbsLog.m394i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp hostContext != null");
                m727a(context, e);
            } else if (i2 <= 0) {
                TbsLog.m394i("TbsInstaller", "TbsInstaller--installTbsCoreForThirdPartyApp hostContext == null");
                QbSdk.m1038a(context, "TbsInstaller::installTbsCoreForThirdPartyApp forceSysWebViewInner #2");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080 A[Catch: IOException -> 0x006f, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x006f, blocks: (B:15:0x006b, B:25:0x0080), top: B:42:0x0019 }] */
    /* JADX WARN: Type inference failed for: r10v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m701c(Context context) {
        Throwable th;
        File file = new File(m668q(context), "tbs.conf");
        boolean z = false;
        z = false;
        if (!file.exists()) {
            return false;
        }
        boolean properties = new Properties();
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    properties.load(bufferedInputStream);
                    properties = Boolean.valueOf(properties.getProperty("tbs_local_installation", "false")).booleanValue();
                    if (properties != 0) {
                        try {
                            if (System.currentTimeMillis() - file.lastModified() > 259200000) {
                                z = true;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                th.printStackTrace();
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                    properties = properties;
                                }
                                return properties;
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
                    TbsLog.m394i("TbsInstaller", "TBS_LOCAL_INSTALLATION is:" + ((boolean) properties) + " expired=" + z);
                    int i = properties & (!z ? 1 : 0 ? 1 : 0);
                    bufferedInputStream.close();
                    properties = i;
                } catch (Throwable th4) {
                    th = th4;
                    properties = 0;
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                    }
                    return properties;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return properties;
    }

    /* renamed from: d */
    public Context m693d(Context context, int i) {
        Context b;
        TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreHostContext tbsCoreTargetVer=" + i);
        if (i <= 0) {
            return null;
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        for (int i2 = 0; i2 < coreProviderAppList.length; i2++) {
            if (!context.getPackageName().equalsIgnoreCase(coreProviderAppList[i2]) && m688e(context, coreProviderAppList[i2]) && (b = m704b(context, coreProviderAppList[i2])) != null) {
                if (!m686f(b)) {
                    TbsLog.m396e("TbsInstaller", "TbsInstaller--getTbsCoreHostContext " + coreProviderAppList[i2] + " illegal signature go on next");
                } else {
                    int i3 = m678i(b);
                    TbsLog.m394i("TbsInstaller", "TbsInstaller-getTbsCoreHostContext hostTbsCoreVer=" + i3);
                    if (i3 != 0 && i3 == i) {
                        TbsLog.m394i("TbsInstaller", "TbsInstaller-getTbsCoreHostContext targetApp=" + coreProviderAppList[i2]);
                        return b;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public String m692d(Context context, String str) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        BufferedInputStream bufferedInputStream2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File file = new File(m668q(context), "tbs.conf");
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
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream2 = bufferedInputStream;
                if (bufferedInputStream2 != null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            bufferedInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: IOException -> 0x0048
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    /* renamed from: d */
    public void m694d(android.content.Context r6) {
        /*
            r5 = this;
            r5.m668q(r6)     // Catch: IOException -> 0x0048
            r6 = move-result     // Catch: IOException -> 0x0048
            java.io.File r0 = new java.io.File     // Catch: IOException -> 0x0048
            java.lang.String r1 = "tbs.conf"     // Catch: IOException -> 0x0048
            r0.<init>(r6, r1)     // Catch: IOException -> 0x0048
            java.util.Properties r6 = new java.util.Properties     // Catch: IOException -> 0x0048
            r6.<init>()     // Catch: IOException -> 0x0048
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: all -> 0x003d
            r2.<init>(r0)     // Catch: all -> 0x003d
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: all -> 0x003d
            r3.<init>(r2)     // Catch: all -> 0x003d
            r6.load(r3)     // Catch: all -> 0x003b
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: all -> 0x003b
            r2.<init>(r0)     // Catch: all -> 0x003b
            java.io.BufferedOutputStream r0 = new java.io.BufferedOutputStream     // Catch: all -> 0x003b
            r0.<init>(r2)     // Catch: all -> 0x003b
            java.lang.String r2 = "tbs_local_installation"     // Catch: all -> 0x0039
            java.lang.String r4 = "false"     // Catch: all -> 0x0039
            r6.setProperty(r2, r4)     // Catch: all -> 0x0039
            r6.store(r0, r1)     // Catch: all -> 0x0039
            r0.close()     // Catch: IOException -> 0x0035, IOException -> 0x0048
        L_0x0035:
            r3.close()
            goto L_0x0048
        L_0x0039:
            r1 = r0
            goto L_0x003e
        L_0x003b:
            goto L_0x003e
        L_0x003d:
            r3 = r1
            if (r1 == 0) goto L_0x0045
            r1.close()
            goto L_0x0045
            if (r3 == 0) goto L_0x0048
            goto L_0x0035
        L_0x0048:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C8579o.m694d(android.content.Context):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public int m689e(Context context, int i) {
        return m715a(m685f(context, i));
    }

    /* renamed from: e */
    public boolean m690e(Context context) {
        try {
            File file = new File(FileUtil.m434a(context, 4), TbsDownloader.getBackupFileName(true));
            File f = m732a().m685f(context, 2);
            FileUtil.m428a(f);
            FileUtil.m424a(f, true);
            FileUtil.m427a(file, f);
            for (String str : f.list()) {
                File file2 = new File(f, str);
                if (file2.getName().endsWith(ShareConstants.DEX_SUFFIX)) {
                    file2.delete();
                }
            }
            m677i(context, 2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public File m685f(Context context, int i) {
        return m728a(context, i, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m686f(Context context) {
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
            } else if (context.getPackageName().equals(TbsConfig.APP_QZONE)) {
                if (!signature.toCharsString().equals("308202ad30820216a00302010202044c26cea2300d06092a864886f70d010105050030819a310b3009060355040613023836311530130603550408130c4265696a696e672043697479311530130603550407130c4265696a696e67204369747931263024060355040a131d515a6f6e65205465616d206f662054656e63656e7420436f6d70616e7931183016060355040b130f54656e63656e7420436f6d70616e79311b301906035504031312416e64726f696420515a6f6e65205465616d301e170d3130303632373034303830325a170d3335303632313034303830325a30819a310b3009060355040613023836311530130603550408130c4265696a696e672043697479311530130603550407130c4265696a696e67204369747931263024060355040a131d515a6f6e65205465616d206f662054656e63656e7420436f6d70616e7931183016060355040b130f54656e63656e7420436f6d70616e79311b301906035504031312416e64726f696420515a6f6e65205465616d30819f300d06092a864886f70d010101050003818d003081890281810082d6aca037a9843fbbe88b6dd19f36e9c24ce174c1b398f3a529e2a7fe02de99c27539602c026edf96ad8d43df32a85458bca1e6fbf11958658a7d6751a1d9b782bf43a8c19bd1c06bdbfd94c0516326ae3cf638ac42bb470580e340c46e6f306a772c1ef98f10a559edf867f3f31fe492808776b7bd953b2cba2d2b2d66a44f0203010001300d06092a864886f70d0101050500038181006003b04a8a8c5be9650f350cda6896e57dd13e6e83e7f891fc70f6a3c2eaf75cfa4fc998365deabbd1b9092159edf4b90df5702a0d101f8840b5d4586eb92a1c3cd19d95fbc1c2ac956309eda8eef3944baf08c4a49d3b9b3ffb06bc13dab94ecb5b8eb74e8789aa0ba21cb567f538bbc59c2a11e6919924a24272eb79251677")) {
                    return false;
                }
            } else if (context.getPackageName().equals("com.tencent.qqpimsecure") && !signature.toCharsString().equals("30820239308201a2a00302010202044c96f48f300d06092a864886f70d01010505003060310b300906035504061302434e310b300906035504081302474431123010060355040713094775616e677a686f753110300e060355040a130754656e63656e74310b3009060355040b130233473111300f0603550403130857696c736f6e57753020170d3130303932303035343334335a180f32303635303632333035343334335a3060310b300906035504061302434e310b300906035504081302474431123010060355040713094775616e677a686f753110300e060355040a130754656e63656e74310b3009060355040b130233473111300f0603550403130857696c736f6e577530819f300d06092a864886f70d010101050003818d0030818902818100b56e79dbb1185a79e52d792bb3d0bb3da8010d9b87da92ec69f7dc5ad66ab6bfdff2a6a1ed285dd2358f28b72a468be7c10a2ce30c4c27323ed4edcc936080e5bedc2cbbca0b7e879c08a631182793f44bb3ea284179b263410c298e5f6831032c9702ba4a74e2ccfc9ef857f12201451602fc8e774ac59d6398511586c83d1d0203010001300d06092a864886f70d0101050500038181002475615bb65b8d8786b890535802948840387d06b1692ff3ea47ef4c435719ba1865b81e6bfa6293ce31747c3cd6b34595b485cc1563fd90107ba5845c28b95c79138f0dec288940395bc10f92f2b69d8dc410999deb38900974ce9984b678030edfba8816582f56160d87e38641288d8588d2a31e20b89f223d788dd35cc9c8")) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            TbsLog.m394i("TbsInstaller", "TbsInstaller-installLocalTbsCore getPackageInfo fail");
            return false;
        }
    }

    /* renamed from: g */
    public void m683g(Context context) {
        boolean z;
        FileLock fileLock;
        try {
            z = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            z = true;
        }
        if (z && (fileLock = f3798l) != null) {
            FileUtil.m430a(context, fileLock);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m682g(Context context, int i) {
        File file;
        String str;
        try {
            boolean isThirdPartyApp = TbsShareManager.isThirdPartyApp(context);
            if (!isThirdPartyApp) {
                file = m668q(context);
            } else if (TbsShareManager.m930j(context)) {
                file = new File(TbsShareManager.m939c(context));
                if (file.getAbsolutePath().contains(TbsConfig.APP_DEMO)) {
                    return true;
                }
            } else {
                TbsLog.m396e("TbsInstaller", "321");
                return false;
            }
            if (file != null) {
                Long[][] lArr = f3800n;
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
                                FileUtil.m412b(QbSdk.getTbsFolderDir(context));
                            }
                            f3792a.set(0);
                            str = "322";
                        } else {
                            TbsLog.m398d("TbsInstaller", "check so success: " + i + "; file: " + file2);
                        }
                    } else {
                        i2++;
                    }
                }
                return true;
            }
            str = "323";
            TbsLog.m396e("TbsInstaller", str);
            return false;
        } catch (Throwable th) {
            TbsLog.m396e("TbsInstaller", "ISTBSCORELEGAL exception getMessage is " + th.getMessage());
            TbsLog.m396e("TbsInstaller", "ISTBSCORELEGAL exception getCause is " + th.getCause());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public int m680h(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(m669p(context), "tbs.conf");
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
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                return 0;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        } catch (Exception unused6) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public int m678i(Context context) {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(m668q(context), "tbs.conf");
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
                            TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e2.toString());
                        }
                        return 0;
                    }
                    int parseInt = Integer.parseInt(property);
                    if (f3801o == 0) {
                        f3801o = parseInt;
                    }
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e3) {
                        TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e3.toString());
                    }
                    return parseInt;
                } catch (Exception e4) {
                    e = e4;
                    bufferedInputStream = bufferedInputStream2;
                    TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock Exception=" + e.toString());
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e5) {
                            TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e5.toString());
                        }
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e6) {
                            TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e6.toString());
                        }
                    }
                    throw th;
                }
            } catch (Exception e7) {
                e = e7;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public int m676j(Context context) {
        int i = f3801o;
        return i != 0 ? i : m678i(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m674k(Context context) {
        if (f3801o == 0) {
            f3801o = m678i(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public boolean m673l(Context context) {
        return new File(m668q(context), "tbs.conf").exists();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public int m672m(Context context) {
        Throwable th;
        Exception e;
        if (!m665t(context)) {
            return -1;
        }
        boolean tryLock = f3796i.tryLock();
        TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock locked=" + tryLock);
        if (tryLock) {
            BufferedInputStream bufferedInputStream = null;
            try {
                try {
                    File file = new File(m668q(context), "tbs.conf");
                    if (!file.exists()) {
                        try {
                            if (f3796i.isHeldByCurrentThread()) {
                                f3796i.unlock();
                            }
                        } catch (Throwable th2) {
                            TbsLog.m396e("TbsInstaller", "TbsRenameLock.unlock exception: " + th2);
                        }
                        m711b();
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
                                TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e2.toString());
                            }
                            try {
                                if (f3796i.isHeldByCurrentThread()) {
                                    f3796i.unlock();
                                }
                            } catch (Throwable th3) {
                                TbsLog.m396e("TbsInstaller", "TbsRenameLock.unlock exception: " + th3);
                            }
                            m711b();
                            return 0;
                        }
                        f3792a.set(Integer.valueOf(Integer.parseInt(property)));
                        int intValue = f3792a.get().intValue();
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e3) {
                            TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e3.toString());
                        }
                        try {
                            if (f3796i.isHeldByCurrentThread()) {
                                f3796i.unlock();
                            }
                        } catch (Throwable th4) {
                            TbsLog.m396e("TbsInstaller", "TbsRenameLock.unlock exception: " + th4);
                        }
                        m711b();
                        return intValue;
                    } catch (Exception e4) {
                        e = e4;
                        bufferedInputStream = bufferedInputStream2;
                        TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock Exception=" + e.toString());
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e5) {
                                TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e5.toString());
                            }
                        }
                        try {
                            if (f3796i.isHeldByCurrentThread()) {
                                f3796i.unlock();
                            }
                        } catch (Throwable th5) {
                            TbsLog.m396e("TbsInstaller", "TbsRenameLock.unlock exception: " + th5);
                        }
                        m711b();
                        return 0;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e6) {
                                TbsLog.m394i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e6.toString());
                            }
                        }
                        try {
                            if (f3796i.isHeldByCurrentThread()) {
                                f3796i.unlock();
                            }
                        } catch (Throwable th7) {
                            TbsLog.m396e("TbsInstaller", "TbsRenameLock.unlock exception: " + th7);
                        }
                        m711b();
                        throw th;
                    }
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } else {
            m711b();
            return 0;
        }
    }

    /* renamed from: n */
    public boolean m671n(Context context) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller--coreShareCopyToDecouple #0");
        File q = m668q(context);
        File p = m669p(context);
        try {
            FileUtil.m424a(p, true);
            FileUtil.m426a(q, p, new FileFilter() { // from class: com.tencent.smtt.sdk.o.5
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    return !file.getName().endsWith(ShareConstants.DEX_SUFFIX) && !file.getName().endsWith(".jar_is_first_load_dex_flag_file");
                }
            });
            TbsShareManager.m941b(context);
            TbsLog.m394i("TbsInstaller", "TbsInstaller--coreShareCopyToDecouple success!!!");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void m670o(Context context) {
        TbsLog.m394i("TbsInstaller", "TbsInstaller--cleanStatusAndTmpDir");
        C8577m.m754a(context).m756a(0);
        C8577m.m754a(context).m749b(0);
        C8577m.m754a(context).m741d(0);
        C8577m.m754a(context).m752a("incrupdate_retry_num", 0);
        if (!TbsDownloader.m1013a(context)) {
            C8577m.m754a(context).m744c(0, -1);
            C8577m.m754a(context).m753a("");
            C8577m.m754a(context).m752a("copy_retry_num", 0);
            C8577m.m754a(context).m745c(-1);
            C8577m.m754a(context).m755a(0, -1);
            FileUtil.m424a(m685f(context, 0), true);
            FileUtil.m424a(m685f(context, 1), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public File m669p(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share_decouple");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public File m668q(Context context) {
        return m708b((Context) null, context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public File m667r(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "share");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public synchronized boolean m665t(Context context) {
        if (this.f3803e > 0) {
            TbsLog.m394i("TbsInstaller", "getTbsInstallingFileLock success,is cached= true");
            this.f3803e++;
            return true;
        }
        this.f3805g = FileUtil.m413b(context, true, "tbslock.txt");
        if (this.f3805g != null) {
            this.f3804f = FileUtil.m433a(context, this.f3805g);
            if (this.f3804f == null) {
                TbsLog.m394i("TbsInstaller", "getTbsInstallingFileLock tbsFileLockFileLock == null");
                return false;
            }
            TbsLog.m394i("TbsInstaller", "getTbsInstallingFileLock success,is cached= false");
            this.f3803e++;
            return true;
        }
        TbsLog.m394i("TbsInstaller", "getTbsInstallingFileLock get install fos failed");
        return false;
    }
}
