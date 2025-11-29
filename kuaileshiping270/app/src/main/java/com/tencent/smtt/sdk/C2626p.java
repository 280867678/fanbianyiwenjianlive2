package com.tencent.smtt.sdk;

import android.content.Context;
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
import androidx.exifinterface.media.ExifInterface;
import androidx.multidex.MultiDexExtractor;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.C2673a;
import com.tencent.smtt.utils.C2717q;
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
import java.util.regex.Pattern;

/* renamed from: com.tencent.smtt.sdk.p */
/* loaded from: classes4.dex */
public class C2626p {

    /* renamed from: d */
    public static C2626p f1771d;

    /* renamed from: f */
    public FileLock f1780f;

    /* renamed from: g */
    public FileOutputStream f1781g;

    /* renamed from: i */
    public static final ReentrantLock f1772i = new ReentrantLock();

    /* renamed from: j */
    public static final Lock f1773j = new ReentrantLock();

    /* renamed from: l */
    public static FileLock f1774l = null;

    /* renamed from: a */
    public static ThreadLocal<Integer> f1768a = new ThreadLocal<Integer>() { // from class: com.tencent.smtt.sdk.p.1
        /* renamed from: a */
        public Integer initialValue() {
            return 0;
        }
    };

    /* renamed from: m */
    public static Handler f1775m = null;

    /* renamed from: n */
    public static final Long[][] f1776n = {new Long[]{44006L, 39094008L}, new Long[]{44005L, 39094008L}, new Long[]{43910L, 38917816L}, new Long[]{44027L, 39094008L}, new Long[]{44028L, 39094008L}, new Long[]{44029L, 39094008L}, new Long[]{44030L, 39094008L}, new Long[]{44032L, 39094008L}, new Long[]{44033L, 39094008L}, new Long[]{44034L, 39094008L}, new Long[]{43909L, 38917816L}};

    /* renamed from: b */
    public static boolean f1769b = false;

    /* renamed from: c */
    public static final FileFilter f1770c = new FileFilter() { // from class: com.tencent.smtt.sdk.p.2
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            String name = file.getName();
            if (name == null || name.endsWith(".jar_is_first_load_dex_flag_file")) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 21 && name.endsWith(MultiDexExtractor.DEX_SUFFIX)) {
                return false;
            }
            if (Build.VERSION.SDK_INT < 26 || !name.endsWith(".prof")) {
                return Build.VERSION.SDK_INT < 26 || !name.equals("oat");
            }
            return false;
        }
    };

    /* renamed from: o */
    public static int f1777o = 0;

    /* renamed from: p */
    public static boolean f1778p = false;

    /* renamed from: e */
    public int f1779e = 0;

    /* renamed from: h */
    public boolean f1782h = false;

    /* renamed from: k */
    public boolean f1783k = false;

    public C2626p() {
        if (f1775m == null) {
            f1775m = new Handler(HandlerThreadC2625o.m570a().getLooper()) { // from class: com.tencent.smtt.sdk.p.3
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    QbSdk.setTBSInstallingStatus(true);
                    int i = message.what;
                    if (i == 1) {
                        TbsLog.m215i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE");
                        Object[] objArr = (Object[]) message.obj;
                        C2626p.this.m534b((Context) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue());
                    } else if (i == 2) {
                        TbsLog.m215i("TbsInstaller", "TbsInstaller--handleMessage--MSG_COPY_TBS_CORE");
                        Object[] objArr2 = (Object[]) message.obj;
                        C2626p.this.m557a((Context) objArr2[0], (Context) objArr2[1], ((Integer) objArr2[2]).intValue());
                    } else if (i == 3) {
                        TbsLog.m215i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE_EX");
                        Object[] objArr3 = (Object[]) message.obj;
                        C2626p.this.m538b((Context) objArr3[0], (Bundle) objArr3[1]);
                    } else if (i == 4) {
                        TbsLog.m215i("TbsInstaller", "TbsInstaller--handleMessage--MSG_UNZIP_TBS_CORE");
                        Object[] objArr4 = (Object[]) message.obj;
                        C2626p.this.m536b((Context) objArr4[0], (File) objArr4[1], ((Integer) objArr4[2]).intValue());
                        QbSdk.setTBSInstallingStatus(false);
                        super.handleMessage(message);
                    }
                }
            };
        }
    }

    /* renamed from: A */
    private void m569A(Context context) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromCopy");
        if (!m491x(context)) {
            TbsLog.m215i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m568B(context);
            m566D(context);
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsShareManager.writeCoreInfoForThirdPartyApp(context, m501n(context), true);
            } else {
                TbsShareManager.m797a(context);
            }
            C2624n.m586a(context).m587a(0, 3);
            C2624n.m586a(context).m584a("tpatch_num", 0);
            if (!TbsShareManager.isThirdPartyApp(context)) {
                int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                if (i <= 0 || i == m563a().m508i(context) || i != m563a().m506j(context)) {
                    TbsLog.m215i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromCopy #1 deCoupleCoreVersion is " + i + " getTbsCoreShareDecoupleCoreVersion is " + m563a().m508i(context) + " getTbsCoreInstalledVerInNolock is " + m563a().m506j(context));
                } else {
                    m500o(context);
                }
            }
            f1768a.set(0);
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
            tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.RENAME_EXCEPTION, "exception when renameing from copy:" + e.toString());
        }
        m510h(context);
    }

    /* renamed from: B */
    private void m568B(Context context) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller--deleteOldCore");
        FileUtil.m248a(m497r(context), false);
    }

    /* renamed from: C */
    private void m567C(Context context) {
        int i;
        TbsLogReport tbsLogReport;
        TbsLog.m215i("TbsInstaller", "TbsInstaller--renameShareDir");
        File f = m515f(context, 0);
        File r = m497r(context);
        if (f == null || r == null) {
            TbsLog.m215i("TbsInstaller", "renameTbsCoreShareDir return,tmpTbsCoreUnzipDir=" + f + "tbsSharePath=" + r);
            return;
        }
        boolean renameTo = f.renameTo(r);
        TbsLog.m215i("TbsInstaller", "renameTbsCoreShareDir rename success=" + renameTo);
        C2717q.m48a("8is" + renameTo);
        if (context != null && TbsConfig.APP_WX.equals(context.getApplicationContext().getApplicationInfo().packageName)) {
            if (renameTo) {
                tbsLogReport = TbsLogReport.getInstance(context);
                i = TbsListener.ErrorCode.RENAME_SUCCESS;
            } else {
                tbsLogReport = TbsLogReport.getInstance(context);
                i = 231;
            }
            tbsLogReport.setInstallErrorCode(i, " ");
        }
        m511g(context, false);
    }

    /* renamed from: D */
    private void m566D(Context context) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller--renameTbsCoreCopyDir");
        File f = m515f(context, 1);
        File r = m497r(context);
        if (f != null && r != null) {
            f.renameTo(r);
            m511g(context, false);
        }
    }

    /* renamed from: E */
    private void m565E(Context context) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller--renameTbsTpatchCoreDir");
        File f = m515f(context, 5);
        File r = m497r(context);
        if (f != null && r != null) {
            f.renameTo(r);
            m511g(context, false);
        }
    }

    /* renamed from: F */
    private void m564F(Context context) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller--clearNewTbsCore");
        File f = m515f(context, 0);
        if (f != null) {
            FileUtil.m248a(f, false);
        }
        C2624n.m586a(context).m576c(0, 5);
        C2624n.m586a(context).m577c(-1);
        QbSdk.m892a(context, "TbsInstaller::clearNewTbsCore forceSysWebViewInner!");
    }

    /* renamed from: a */
    public static synchronized C2626p m563a() {
        C2626p pVar;
        synchronized (C2626p.class) {
            if (f1771d == null) {
                synchronized (C2626p.class) {
                    if (f1771d == null) {
                        f1771d = new C2626p();
                    }
                }
            }
            pVar = f1771d;
        }
        return pVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008f -> B:51:0x00a9). Please submit an issue!!! */
    /* renamed from: a */
    private void m562a(int i, String str, Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        new File(str).delete();
        TbsLog.m213i("TbsInstaller", "Local tbs apk(" + str + ") is deleted!", true);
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
                            TbsLog.m213i("TbsInstaller", "TBS_LOCAL_INSTALLATION is set!", true);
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
    public static void m561a(Context context) {
        String str;
        if (!m492w(context)) {
            if (m552a(context, "core_unzip_tmp")) {
                TbsCoreLoadStat.getInstance().m873a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_TBS_UNZIP_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_UNZIP_FOLDER_NAME";
            } else if (m552a(context, "core_share_backup_tmp")) {
                TbsCoreLoadStat.getInstance().m873a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_BACKUP_TBSCORE_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_BACKUP_TBSCORE_FOLDER_NAME";
            } else if (m552a(context, "core_copy_tmp")) {
                TbsCoreLoadStat.getInstance().m873a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_TBS_COPY_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_COPY_FOLDER_NAME";
            } else {
                return;
            }
            TbsLog.m218e("TbsInstaller", str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02f7 A[Catch: Exception -> 0x04f2, all -> 0x050c, TryCatch #7 {all -> 0x050c, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d6, B:27:0x00f0, B:30:0x011e, B:35:0x012e, B:42:0x013e, B:43:0x0147, B:45:0x014d, B:49:0x0194, B:51:0x019a, B:53:0x01a0, B:56:0x01a7, B:61:0x01d0, B:63:0x01da, B:66:0x01fc, B:67:0x0204, B:69:0x020e, B:71:0x0214, B:72:0x0219, B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:133:0x0355, B:135:0x035b, B:136:0x0377, B:138:0x03a6, B:140:0x03ae, B:143:0x03c6, B:146:0x03f1, B:148:0x0400, B:150:0x0406, B:153:0x0411, B:154:0x0417, B:155:0x041d, B:157:0x0429, B:158:0x0431, B:159:0x0435, B:160:0x043e, B:162:0x0461, B:163:0x046a, B:167:0x0489, B:168:0x04a1, B:172:0x04aa, B:175:0x04b0, B:176:0x04b3, B:177:0x04b4, B:179:0x04dd, B:183:0x04f7, B:188:0x0512, B:190:0x0529, B:193:0x0537), top: B:212:0x00a2, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0400 A[Catch: Exception -> 0x04f2, all -> 0x050c, TryCatch #7 {all -> 0x050c, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d6, B:27:0x00f0, B:30:0x011e, B:35:0x012e, B:42:0x013e, B:43:0x0147, B:45:0x014d, B:49:0x0194, B:51:0x019a, B:53:0x01a0, B:56:0x01a7, B:61:0x01d0, B:63:0x01da, B:66:0x01fc, B:67:0x0204, B:69:0x020e, B:71:0x0214, B:72:0x0219, B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:133:0x0355, B:135:0x035b, B:136:0x0377, B:138:0x03a6, B:140:0x03ae, B:143:0x03c6, B:146:0x03f1, B:148:0x0400, B:150:0x0406, B:153:0x0411, B:154:0x0417, B:155:0x041d, B:157:0x0429, B:158:0x0431, B:159:0x0435, B:160:0x043e, B:162:0x0461, B:163:0x046a, B:167:0x0489, B:168:0x04a1, B:172:0x04aa, B:175:0x04b0, B:176:0x04b3, B:177:0x04b4, B:179:0x04dd, B:183:0x04f7, B:188:0x0512, B:190:0x0529, B:193:0x0537), top: B:212:0x00a2, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0411 A[Catch: Exception -> 0x04f2, all -> 0x050c, TryCatch #7 {all -> 0x050c, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d6, B:27:0x00f0, B:30:0x011e, B:35:0x012e, B:42:0x013e, B:43:0x0147, B:45:0x014d, B:49:0x0194, B:51:0x019a, B:53:0x01a0, B:56:0x01a7, B:61:0x01d0, B:63:0x01da, B:66:0x01fc, B:67:0x0204, B:69:0x020e, B:71:0x0214, B:72:0x0219, B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:133:0x0355, B:135:0x035b, B:136:0x0377, B:138:0x03a6, B:140:0x03ae, B:143:0x03c6, B:146:0x03f1, B:148:0x0400, B:150:0x0406, B:153:0x0411, B:154:0x0417, B:155:0x041d, B:157:0x0429, B:158:0x0431, B:159:0x0435, B:160:0x043e, B:162:0x0461, B:163:0x046a, B:167:0x0489, B:168:0x04a1, B:172:0x04aa, B:175:0x04b0, B:176:0x04b3, B:177:0x04b4, B:179:0x04dd, B:183:0x04f7, B:188:0x0512, B:190:0x0529, B:193:0x0537), top: B:212:0x00a2, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0429 A[Catch: Exception -> 0x04f2, all -> 0x050c, TryCatch #7 {all -> 0x050c, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d6, B:27:0x00f0, B:30:0x011e, B:35:0x012e, B:42:0x013e, B:43:0x0147, B:45:0x014d, B:49:0x0194, B:51:0x019a, B:53:0x01a0, B:56:0x01a7, B:61:0x01d0, B:63:0x01da, B:66:0x01fc, B:67:0x0204, B:69:0x020e, B:71:0x0214, B:72:0x0219, B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:133:0x0355, B:135:0x035b, B:136:0x0377, B:138:0x03a6, B:140:0x03ae, B:143:0x03c6, B:146:0x03f1, B:148:0x0400, B:150:0x0406, B:153:0x0411, B:154:0x0417, B:155:0x041d, B:157:0x0429, B:158:0x0431, B:159:0x0435, B:160:0x043e, B:162:0x0461, B:163:0x046a, B:167:0x0489, B:168:0x04a1, B:172:0x04aa, B:175:0x04b0, B:176:0x04b3, B:177:0x04b4, B:179:0x04dd, B:183:0x04f7, B:188:0x0512, B:190:0x0529, B:193:0x0537), top: B:212:0x00a2, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0435 A[Catch: Exception -> 0x04f2, all -> 0x050c, TryCatch #7 {all -> 0x050c, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d6, B:27:0x00f0, B:30:0x011e, B:35:0x012e, B:42:0x013e, B:43:0x0147, B:45:0x014d, B:49:0x0194, B:51:0x019a, B:53:0x01a0, B:56:0x01a7, B:61:0x01d0, B:63:0x01da, B:66:0x01fc, B:67:0x0204, B:69:0x020e, B:71:0x0214, B:72:0x0219, B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:133:0x0355, B:135:0x035b, B:136:0x0377, B:138:0x03a6, B:140:0x03ae, B:143:0x03c6, B:146:0x03f1, B:148:0x0400, B:150:0x0406, B:153:0x0411, B:154:0x0417, B:155:0x041d, B:157:0x0429, B:158:0x0431, B:159:0x0435, B:160:0x043e, B:162:0x0461, B:163:0x046a, B:167:0x0489, B:168:0x04a1, B:172:0x04aa, B:175:0x04b0, B:176:0x04b3, B:177:0x04b4, B:179:0x04dd, B:183:0x04f7, B:188:0x0512, B:190:0x0529, B:193:0x0537), top: B:212:0x00a2, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0461 A[Catch: Exception -> 0x04f2, all -> 0x050c, TryCatch #7 {all -> 0x050c, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d6, B:27:0x00f0, B:30:0x011e, B:35:0x012e, B:42:0x013e, B:43:0x0147, B:45:0x014d, B:49:0x0194, B:51:0x019a, B:53:0x01a0, B:56:0x01a7, B:61:0x01d0, B:63:0x01da, B:66:0x01fc, B:67:0x0204, B:69:0x020e, B:71:0x0214, B:72:0x0219, B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:133:0x0355, B:135:0x035b, B:136:0x0377, B:138:0x03a6, B:140:0x03ae, B:143:0x03c6, B:146:0x03f1, B:148:0x0400, B:150:0x0406, B:153:0x0411, B:154:0x0417, B:155:0x041d, B:157:0x0429, B:158:0x0431, B:159:0x0435, B:160:0x043e, B:162:0x0461, B:163:0x046a, B:167:0x0489, B:168:0x04a1, B:172:0x04aa, B:175:0x04b0, B:176:0x04b3, B:177:0x04b4, B:179:0x04dd, B:183:0x04f7, B:188:0x0512, B:190:0x0529, B:193:0x0537), top: B:212:0x00a2, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x046a A[Catch: Exception -> 0x04f2, all -> 0x050c, TRY_LEAVE, TryCatch #7 {all -> 0x050c, blocks: (B:20:0x00a2, B:22:0x00bc, B:25:0x00d6, B:27:0x00f0, B:30:0x011e, B:35:0x012e, B:42:0x013e, B:43:0x0147, B:45:0x014d, B:49:0x0194, B:51:0x019a, B:53:0x01a0, B:56:0x01a7, B:61:0x01d0, B:63:0x01da, B:66:0x01fc, B:67:0x0204, B:69:0x020e, B:71:0x0214, B:72:0x0219, B:75:0x0221, B:77:0x024a, B:78:0x024d, B:80:0x026a, B:82:0x0273, B:97:0x02ce, B:100:0x02d4, B:110:0x02eb, B:113:0x02f1, B:116:0x02f7, B:117:0x0305, B:119:0x0308, B:121:0x0314, B:123:0x0320, B:125:0x032c, B:127:0x0332, B:130:0x033f, B:133:0x0355, B:135:0x035b, B:136:0x0377, B:138:0x03a6, B:140:0x03ae, B:143:0x03c6, B:146:0x03f1, B:148:0x0400, B:150:0x0406, B:153:0x0411, B:154:0x0417, B:155:0x041d, B:157:0x0429, B:158:0x0431, B:159:0x0435, B:160:0x043e, B:162:0x0461, B:163:0x046a, B:167:0x0489, B:168:0x04a1, B:172:0x04aa, B:175:0x04b0, B:176:0x04b3, B:177:0x04b4, B:179:0x04dd, B:183:0x04f7, B:188:0x0512, B:190:0x0529, B:193:0x0537), top: B:212:0x00a2, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @android.annotation.TargetApi(11)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m557a(android.content.Context r22, android.content.Context r23, int r24) {
        /*
            Method dump skipped, instructions count: 1412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2626p.m557a(android.content.Context, android.content.Context, int):void");
    }

    /* renamed from: a */
    private boolean m553a(Context context, File file, boolean z) {
        StringBuilder sb;
        TbsDownloadConfig tbsDownloadConfig;
        int i;
        TbsLog.m215i("TbsInstaller", "TbsInstaller-unzipTbs start isDecoupleCore is " + z);
        if (!FileUtil.m230c(file)) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.APK_INVALID, "apk is invalid!");
            tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
            i = -520;
        } else {
            try {
                File tbsFolderDir = QbSdk.getTbsFolderDir(context);
                File file2 = z ? new File(tbsFolderDir, "core_share_decouple") : new File(tbsFolderDir, "core_unzip_tmp");
                if (file2.exists() && !TbsDownloader.m868a(context)) {
                    FileUtil.m235b(file2);
                }
            } catch (Throwable th) {
                TbsLog.m218e("TbsInstaller", "TbsInstaller-unzipTbs -- delete unzip folder if exists exception" + Log.getStackTraceString(th));
            }
            File f = z ? m515f(context, 2) : m515f(context, 0);
            if (f == null) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_DIR_ERROR, "tmp unzip dir is null!");
                tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
                i = -521;
            } else {
                boolean z2 = true;
                try {
                    try {
                        FileUtil.m252a(f);
                        if (z) {
                            FileUtil.m248a(f, true);
                        }
                        boolean a = FileUtil.m251a(file, f);
                        if (a) {
                            a = m545a(f, context);
                        }
                        if (z) {
                            for (String str : f.list()) {
                                File file3 = new File(f, str);
                                if (file3.getName().endsWith(MultiDexExtractor.DEX_SUFFIX)) {
                                    file3.delete();
                                }
                            }
                            try {
                                new File(m495t(context), "x5.tbs").delete();
                            } catch (Exception unused) {
                            }
                        }
                        if (!a) {
                            FileUtil.m235b(f);
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-522);
                            TbsLog.m218e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#1! exist:" + f.exists());
                        } else {
                            m511g(context, true);
                            if (z) {
                                File q = m498q(context);
                                FileUtil.m248a(q, true);
                                f.renameTo(q);
                                TbsShareManager.m792b(context);
                            }
                        }
                        return a;
                    } finally {
                        TbsLog.m215i("TbsInstaller", "TbsInstaller-unzipTbs done");
                        C2717q.m48a("11");
                    }
                } catch (IOException e) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_IO_ERROR, e);
                    if (f == null || !f.exists()) {
                        z2 = false;
                    }
                    if (z2 && f != null) {
                        try {
                            FileUtil.m235b(f);
                            TbsLog.m218e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + f.exists());
                        } catch (Throwable th2) {
                            th = th2;
                            sb = new StringBuilder();
                            sb.append("copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:");
                            sb.append(Log.getStackTraceString(th));
                            TbsLog.m218e("TbsInstaller", sb.toString());
                            TbsLog.m215i("TbsInstaller", "TbsInstaller-unzipTbs done");
                            C2717q.m48a("11");
                            return false;
                        }
                    }
                    TbsLog.m215i("TbsInstaller", "TbsInstaller-unzipTbs done");
                    C2717q.m48a("11");
                    return false;
                } catch (Exception e2) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, e2);
                    if (f == null || !f.exists()) {
                        z2 = false;
                    }
                    if (z2 && f != null) {
                        try {
                            FileUtil.m235b(f);
                            TbsLog.m218e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + f.exists());
                        } catch (Throwable th3) {
                            th = th3;
                            sb = new StringBuilder();
                            sb.append("copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:");
                            sb.append(Log.getStackTraceString(th));
                            TbsLog.m218e("TbsInstaller", sb.toString());
                            TbsLog.m215i("TbsInstaller", "TbsInstaller-unzipTbs done");
                            C2717q.m48a("11");
                            return false;
                        }
                    }
                    TbsLog.m215i("TbsInstaller", "TbsInstaller-unzipTbs done");
                    C2717q.m48a("11");
                    return false;
                }
            }
        }
        tbsDownloadConfig.setInstallInterruptCode(i);
        return false;
    }

    /* renamed from: a */
    public static boolean m552a(Context context, String str) {
        StringBuilder sb;
        String str2;
        File file = new File(QbSdk.getTbsFolderDir(context), str);
        if (!file.exists()) {
            sb = new StringBuilder();
            str2 = "#1# ";
        } else if (!new File(file, "tbs.conf").exists()) {
            sb = new StringBuilder();
            str2 = "#2# ";
        } else {
            TbsLog.m214i("TbsInstaller", "isPrepareTbsCore", "#3# " + str);
            return true;
        }
        sb.append(str2);
        sb.append(str);
        TbsLog.m214i("TbsInstaller", "isPrepareTbsCore", sb.toString());
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m545a(java.io.File r13, android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2626p.m545a(java.io.File, android.content.Context):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @android.annotation.TargetApi(11)
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m534b(android.content.Context r17, java.lang.String r18, int r19) {
        /*
            Method dump skipped, instructions count: 1690
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2626p.m534b(android.content.Context, java.lang.String, int):void");
    }

    /* renamed from: b */
    private boolean m537b(Context context, File file) {
        return m553a(context, file, false);
    }

    /* renamed from: c */
    private int m529c(Context context, Bundle bundle) {
        Exception e;
        int i;
        int i2;
        int i3;
        TbsLogReport tbsLogReport;
        int i4;
        TbsDownloadConfig tbsDownloadConfig;
        try {
            Bundle a = QbSdk.m894a(context, bundle);
            TbsLog.m215i("TbsInstaller", "tpatch finished,ret is" + a);
            i = a.getInt("patch_result");
        } catch (Exception e2) {
            e = e2;
        }
        try {
        } catch (Exception e3) {
            e = e3;
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, "patch exception" + Log.getStackTraceString(e));
            return 1;
        }
        if (i == 0) {
            String string = bundle.getString("new_apk_location");
            int i5 = bundle.getInt("new_core_ver");
            try {
                i2 = bundle.getInt("for_stable_core");
            } catch (Throwable unused) {
                i2 = 0;
            }
            if (i2 == 1) {
                File file = new File(FileUtil.m255a(context, TbsConfig.APP_WX, 4, true));
                int i6 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_CPUTYPE_OTHER_STABLE_CORE, 0);
                File[] listFiles = file.listFiles();
                Pattern compile = Pattern.compile(C2673a.m194a(false, i6));
                for (File file2 : listFiles) {
                    if (compile.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                        file2.delete();
                    }
                }
                File file3 = new File(file, C2673a.m194a(false, i6) + "." + tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                if (!file3.exists()) {
                    file3.createNewFile();
                }
                i3 = TbsShareManager.getTbsStableCoreVersion(context, i6);
                C2717q.m45b(context, "tpatch_mid_bundle_ok", ("patchVersion=is=" + i3) + "_targetVersion=is=" + i5);
            } else {
                try {
                    i3 = m546a(new File(string));
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        C2717q.m49a(context, "tpatch_mid_bundle_ok", ("patchVersion=is=" + i3) + "_targetVersion=is=" + i5);
                    }
                } catch (Exception e4) {
                    e = e4;
                    e.printStackTrace();
                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, "patch exception" + Log.getStackTraceString(e));
                    return 1;
                }
            }
            TbsLog.m215i("TbsInstaller", "doTpatch wholeFile is " + i2 + " version is " + i5 + " patchVersion is " + i3);
            if (i5 != i3) {
                TbsLog.m215i("TbsInstaller", "version not equals!!!" + i5 + "patchVersion:" + i3);
                TbsLogReport.getInstance(context).setInstallErrorCode(240, "version=" + i5 + ",patchVersion=" + i3);
                return 1;
            }
            if (i2 == 1) {
                C2717q.m45b(context, "tpatch_last_bundle_ok", "coreversion=is=" + i3);
            }
            if (TbsShareManager.isThirdPartyApp(context)) {
                C2717q.m49a(context, "tpatch_last_bundle_ok", "coreversion=is=" + i3);
            }
            if (TbsDownloader.m868a(context)) {
                TbsLog.m215i("TbsInstaller", "Tpatch decouple success!");
                tbsLogReport = TbsLogReport.getInstance(context);
                i4 = TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS;
            } else {
                TbsLog.m215i("TbsInstaller", "Tpatch success!");
                tbsLogReport = TbsLogReport.getInstance(context);
                i4 = TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS;
            }
            tbsLogReport.setInstallErrorCode(i4, "");
            return 0;
        }
        String string2 = bundle.getString("new_apk_location");
        if (!TextUtils.isEmpty(string2)) {
            FileUtil.m235b(new File(string2));
        }
        TbsLogReport.getInstance(context).setInstallErrorCode(i, "tpatch fail,patch error_code=" + i);
        return 1;
    }

    /* renamed from: c */
    private boolean m528c(Context context, File file) {
        try {
            File[] listFiles = file.listFiles(new FileFilter() { // from class: com.tencent.smtt.sdk.p.5
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    return file2.getName().endsWith(".jar");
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
                TbsLog.m215i("TbsInstaller", "jarFile: " + listFiles[i].getAbsolutePath());
                new DexClassLoader(listFiles[i].getAbsolutePath(), file.getAbsolutePath(), null, classLoader);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(209, e.toString());
            TbsLog.m215i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
            return false;
        }
    }

    /* renamed from: c */
    private synchronized boolean m526c(Context context, boolean z) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch");
        boolean z2 = false;
        if (!m494u(context)) {
            return false;
        }
        boolean tryLock = f1772i.tryLock();
        TbsLog.m215i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch Locked =" + tryLock);
        if (tryLock) {
            int b = C2624n.m586a(context).m579b("tpatch_status");
            int a = m543a(false, context);
            TbsLog.m215i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch copyStatus =" + b);
            TbsLog.m215i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer =" + a);
            if (b == 1) {
                if (a == 0) {
                    TbsLog.m213i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer = 0", true);
                } else if (z) {
                    TbsLog.m213i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer != 0", true);
                }
                m489z(context);
                z2 = true;
            }
            f1772i.unlock();
        }
        m542b();
        return z2;
    }

    /* renamed from: d */
    private boolean m523d(Context context, File file) {
        File[] listFiles;
        try {
            File file2 = new File(file, "tbs_sdk_extension_dex.jar");
            File file3 = new File(file, "tbs_sdk_extension_dex.dex");
            new DexClassLoader(file2.getAbsolutePath(), file.getAbsolutePath(), null, context.getClassLoader());
            String a = C2607f.m664a(context, file3.getAbsolutePath());
            if (TextUtils.isEmpty(a)) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, "can not find oat command");
                return false;
            }
            for (File file4 : file.listFiles(new FileFilter() { // from class: com.tencent.smtt.sdk.p.6
                @Override // java.io.FileFilter
                public boolean accept(File file5) {
                    return file5.getName().endsWith(".jar");
                }
            })) {
                String substring = file4.getName().substring(0, file4.getName().length() - 4);
                Runtime.getRuntime().exec("/system/bin/dex2oat " + a.replaceAll("tbs_sdk_extension_dex", substring) + " --dex-location=" + m563a().m497r(context) + File.separator + substring + ".jar").waitFor();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, e);
            return false;
        }
    }

    /* renamed from: d */
    private synchronized boolean m521d(Context context, boolean z) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy");
        boolean z2 = false;
        if (!m494u(context)) {
            return false;
        }
        boolean tryLock = f1772i.tryLock();
        TbsLog.m215i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy Locked =" + tryLock);
        if (tryLock) {
            int b = C2624n.m586a(context).m579b("copy_status");
            int a = m543a(false, context);
            TbsLog.m215i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy copyStatus =" + b);
            TbsLog.m215i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer =" + a);
            if (b == 1) {
                if (a == 0) {
                    TbsLog.m213i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer = 0", true);
                } else if (z) {
                    TbsLog.m213i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer != 0", true);
                }
                m569A(context);
                z2 = true;
            }
            f1772i.unlock();
        }
        m542b();
        return z2;
    }

    /* renamed from: e */
    private boolean m518e(Context context, String str) {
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
    private synchronized boolean m517e(Context context, boolean z) {
        if (context != null) {
            if (TbsConfig.APP_WX.equals(context.getApplicationContext().getApplicationInfo().packageName)) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INSTALL_FROM_UNZIP, " ");
            }
        }
        TbsLog.m214i("TbsInstaller", "enableTbsCoreFromUnzip", "canRenameTmpDir =" + z);
        TbsLog.m214i("TbsInstaller", "enableTbsCoreFromUnzip", "#1#");
        boolean z2 = false;
        try {
        } catch (Exception e) {
            QbSdk.m892a(context, "TbsInstaller::enableTbsCoreFromUnzip Exception: " + e);
            e.printStackTrace();
        }
        if (!m494u(context)) {
            return false;
        }
        TbsLog.m214i("TbsInstaller", "enableTbsCoreFromUnzip", "#2# getInstallFileLock Success!!");
        boolean tryLock = f1772i.tryLock();
        TbsLog.m214i("TbsInstaller", "enableTbsCoreFromUnzip", "locked=" + tryLock);
        if (tryLock) {
            try {
                int c = C2624n.m586a(context).m578c();
                TbsLog.m215i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip installStatus=" + c);
                int a = m543a(false, context);
                if (c == 2) {
                    TbsLog.m214i("TbsInstaller", "enableTbsCoreFromUnzip", "#4# In Rename Logic");
                    if (a == 0) {
                        TbsLog.m213i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer = 0", false);
                    } else if (z) {
                        TbsLog.m213i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer != 0", false);
                    }
                    m490y(context);
                    z2 = true;
                }
                f1772i.unlock();
            } catch (Throwable th) {
                f1772i.unlock();
                throw th;
            }
        }
        m542b();
        return z2;
    }

    /* renamed from: f */
    private synchronized boolean m514f(Context context, boolean z) {
        return false;
    }

    /* renamed from: g */
    private void m511g(Context context, boolean z) {
        if (context == null) {
            TbsLogReport.getInstance(context).setInstallErrorCode(225, "setTmpFolderCoreToRead context is null");
            return;
        }
        try {
            File file = new File(QbSdk.getTbsFolderDir(context), "tmp_folder_core_to_read.conf");
            if (!z) {
                FileUtil.m235b(file);
            } else if (!file.exists()) {
                file.createNewFile();
            }
        } catch (Exception e) {
            TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
            tbsLogReport.setInstallErrorCode(225, "setTmpFolderCoreToRead Exception message is " + e.getMessage() + " Exception cause is " + e.getCause());
        }
    }

    /* renamed from: h */
    private void m509h(Context context, int i) {
        TbsLog.m215i("TbsInstaller", "proceedTpatchStatus,result=" + i);
        if (i == 0) {
            if (TbsDownloader.m868a(context)) {
                m507i(context, 6);
            } else {
                m511g(context, true);
                C2624n.m586a(context).m580b(TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0), 1);
            }
        }
        QbSdk.setTBSInstallingStatus(false);
    }

    /* renamed from: i */
    private void m507i(Context context, int i) {
        File f = m563a().m515f(context, i);
        m563a().m511g(context, true);
        File q = m498q(context);
        FileUtil.m248a(q, true);
        f.renameTo(q);
        TbsShareManager.m792b(context);
    }

    /* renamed from: j */
    private boolean m505j(Context context, int i) {
        File file;
        boolean z;
        TbsLog.m215i("TbsInstaller", "TbsInstaller-doTbsDexOpt start - dirMode: " + i);
        boolean z2 = false;
        try {
            if (i != 0) {
                if (i == 1) {
                    file = m515f(context, 1);
                } else if (i != 2) {
                    TbsLog.m218e("TbsInstaller", "doDexoptOrDexoat mode error: " + i);
                    return false;
                } else {
                    file = m497r(context);
                }
            } else if (TbsDownloader.m868a(context)) {
                return true;
            } else {
                file = m515f(context, 0);
            }
            String property = System.getProperty("java.vm.version");
            z = property != null && property.startsWith(ExifInterface.GPS_MEASUREMENT_2D);
            boolean z3 = Build.VERSION.SDK_INT == 23;
            boolean z4 = TbsDownloadConfig.getInstance(context).mPreferences.getBoolean(TbsDownloadConfig.TbsConfigKey.KEY_STOP_PRE_OAT, false);
            if (z && z3 && !z4) {
                z2 = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(209, e.toString());
        }
        if (z2 && m523d(context, file)) {
            TbsLog.m215i("TbsInstaller", "doTbsDexOpt -- doDexoatForArtVm");
            return true;
        } else if (z) {
            TbsLog.m215i("TbsInstaller", "doTbsDexOpt -- is ART mode, skip!");
            TbsLog.m215i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
            return true;
        } else {
            TbsLog.m215i("TbsInstaller", "doTbsDexOpt -- doDexoptForDavlikVM");
            return m528c(context, file);
        }
    }

    /* renamed from: t */
    public static File m495t(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_private");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* renamed from: v */
    private int m493v(Context context) {
        boolean z = true;
        if (C2624n.m586a(context).m574d() != 1) {
            z = false;
        }
        boolean a = TbsDownloader.m868a(context);
        if (z) {
            return a ? TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS : TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS;
        }
        if (a) {
            return TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS;
        }
        return 200;
    }

    /* renamed from: w */
    public static boolean m492w(Context context) {
        String str;
        if (context == null) {
            str = "#1#";
        } else {
            try {
                if (new File(QbSdk.getTbsFolderDir(context), "tmp_folder_core_to_read.conf").exists()) {
                    TbsLog.m214i("TbsInstaller", "getTmpFolderCoreToRead", "#2#");
                    return true;
                }
                TbsLog.m214i("TbsInstaller", "getTmpFolderCoreToRead", "#3#");
                return false;
            } catch (Exception unused) {
                str = "#4#";
            }
        }
        TbsLog.m214i("TbsInstaller", "getTmpFolderCoreToRead", str);
        return true;
    }

    /* renamed from: x */
    private boolean m491x(Context context) {
        TbsLog.m215i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock #1 ");
        FileLock f = FileUtil.m226f(context);
        f1774l = f;
        if (f == null) {
            TbsLog.m215i("TbsInstaller", "getTbsCoreRenameFileLock## failed!");
            return false;
        }
        TbsLog.m215i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock true ");
        return true;
    }

    /* renamed from: y */
    private void m490y(Context context) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip");
        if (!m491x(context)) {
            TbsLog.m215i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m568B(context);
            m567C(context);
            TbsLog.m215i("TbsInstaller", "after renameTbsCoreShareDir");
            if (!TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.m215i("TbsInstaller", "prepare to shareTbsCore");
                TbsShareManager.m797a(context);
            } else {
                TbsLog.m215i("TbsInstaller", "is thirdapp and not chmod");
            }
            C2624n.m586a(context).m588a(0);
            C2624n.m586a(context).m581b(0);
            C2624n.m586a(context).m573d(0);
            C2624n.m586a(context).m584a("incrupdate_retry_num", 0);
            C2624n.m586a(context).m576c(0, 3);
            C2624n.m586a(context).m585a("");
            C2624n.m586a(context).m584a("tpatch_num", 0);
            C2624n.m586a(context).m577c(-1);
            if (!TbsShareManager.isThirdPartyApp(context)) {
                int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                if (i <= 0 || i == m563a().m508i(context) || i != m563a().m506j(context)) {
                    TbsLog.m215i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip #1 deCoupleCoreVersion is " + i + " getTbsCoreShareDecoupleCoreVersion is " + m563a().m508i(context) + " getTbsCoreInstalledVerInNolock is " + m563a().m506j(context));
                } else {
                    m500o(context);
                }
            }
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsShareManager.writeCoreInfoForThirdPartyApp(context, m501n(context), true);
            }
            f1768a.set(0);
            f1777o = 0;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
            tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.RENAME_EXCEPTION, "exception when renameing from unzip:" + th.toString());
            TbsLog.m216e("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip Exception", true);
        }
        m510h(context);
    }

    /* renamed from: z */
    private void m489z(Context context) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromTpatch");
        if (!m491x(context)) {
            TbsLog.m215i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m568B(context);
            m565E(context);
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsShareManager.writeCoreInfoForThirdPartyApp(context, m501n(context), true);
            } else {
                TbsShareManager.m797a(context);
            }
            C2624n.m586a(context).m580b(0, -1);
            C2624n.m586a(context).m584a("tpatch_num", 0);
            f1768a.set(0);
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
            tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, "exception when renameing from tpatch:" + e.toString());
        }
        m510h(context);
    }

    /* renamed from: a */
    public int m546a(File file) {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsVersion  tbsShareDir is " + file);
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

    /* renamed from: a */
    public int m544a(String str) {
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
    public int m543a(boolean z, Context context) {
        if (z || f1768a.get().intValue() <= 0) {
            f1768a.set(Integer.valueOf(m506j(context)));
        }
        return f1768a.get().intValue();
    }

    /* renamed from: a */
    public File m559a(Context context, int i, boolean z) {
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
        TbsLog.m215i("TbsInstaller", "type=" + i + "needMakeDir=" + z + "folder=" + str);
        File file = new File(tbsFolderDir, str);
        if (!file.isDirectory()) {
            if (!z) {
                str2 = "getCoreDir,no need mkdir";
            } else if (!file.mkdir()) {
                str2 = "getCoreDir,mkdir false";
            }
            TbsLog.m215i("TbsInstaller", str2);
            return null;
        }
        return file;
    }

    /* renamed from: a */
    public File m555a(Context context, File file) {
        File file2 = new File(file, "core_share_decouple");
        if (file2.isDirectory() || file2.mkdir()) {
            return file2;
        }
        return null;
    }

    /* renamed from: a */
    public void m560a(Context context, int i) {
        m511g(context, true);
        C2624n.m586a(context).m576c(i, 2);
    }

    /* renamed from: a */
    public void m556a(Context context, Bundle bundle) {
        if (bundle != null && context != null) {
            Object[] objArr = {context, bundle};
            Message message = new Message();
            message.what = 3;
            message.obj = objArr;
            f1775m.sendMessage(message);
        }
    }

    /* renamed from: a */
    public void m554a(Context context, File file, int i) {
        TbsLog.m215i("TbsInstaller", "unzipTbsCoreToThirdAppTmp,ctx=" + context + "File=" + file + "coreVersion=" + i);
        if (file != null && context != null) {
            Object[] objArr = {context, file, Integer.valueOf(i)};
            Message message = new Message();
            message.what = 4;
            message.obj = objArr;
            f1775m.sendMessage(message);
        }
    }

    /* renamed from: a */
    public void m551a(Context context, String str, int i) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller-installTbsCore tbsApkPath=" + str);
        TbsLog.m215i("TbsInstaller", "TbsInstaller-installTbsCore tbsCoreTargetVer=" + i);
        TbsLog.m215i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m215i("TbsInstaller", "TbsInstaller-installTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m215i("TbsInstaller", "TbsInstaller-installTbsCore currentThreadName=" + Thread.currentThread().getName());
        Object[] objArr = {context, str, Integer.valueOf(i)};
        Message message = new Message();
        message.what = 1;
        message.obj = objArr;
        f1775m.sendMessage(message);
    }

    /* renamed from: a */
    public void m550a(Context context, boolean z) {
        int c;
        int b;
        int c2;
        int b2;
        boolean z2 = true;
        if (z) {
            this.f1783k = true;
        }
        TbsLog.m215i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m215i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m215i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentThreadName=" + Thread.currentThread().getName());
        if (m494u(context)) {
            String d = null;
            if (f1772i.tryLock()) {
                try {
                    c = C2624n.m586a(context).m578c();
                    b = C2624n.m586a(context).m582b();
                    d = C2624n.m586a(context).m572d("install_apk_path");
                    c2 = C2624n.m586a(context).m575c("copy_core_ver");
                    b2 = C2624n.m586a(context).m579b("copy_status");
                } finally {
                    f1772i.unlock();
                }
            } else {
                c = -1;
                b = 0;
                c2 = 0;
                b2 = -1;
            }
            m542b();
            TbsLog.m215i("TbsInstaller", "TbsInstaller-continueInstallTbsCore installStatus=" + c);
            TbsLog.m215i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreInstallVer=" + b);
            TbsLog.m215i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsApkPath=" + d);
            TbsLog.m215i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreCopyVer=" + c2);
            TbsLog.m215i("TbsInstaller", "TbsInstaller-continueInstallTbsCore copyStatus=" + b2);
            if (TbsShareManager.isThirdPartyApp(context)) {
                m531c(context, TbsShareManager.m793a(context, false));
                return;
            }
            int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            if (!(i == 1 || i == 2 || i == 4)) {
                z2 = false;
            }
            if (!(z2 || i == 0 || i == 5)) {
                Bundle bundle = new Bundle();
                bundle.putInt("operation", 10001);
                m556a(context, bundle);
            }
            if (c > -1 && c < 2) {
                m551a(context, d, b);
            }
            if (b2 == 0) {
                m540b(context, c2);
            }
        }
    }

    /* renamed from: a */
    public synchronized boolean m558a(final Context context, final Context context2) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp");
        if (f1778p) {
            return true;
        }
        f1778p = true;
        new Thread() { // from class: com.tencent.smtt.sdk.p.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                File file;
                C2626p pVar;
                Context context3;
                TbsLog.m215i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp thread start");
                try {
                    if (context2 == null) {
                        file = new File(TbsShareManager.getHostCorePathAppDefined());
                    } else {
                        if (!TbsShareManager.isThirdPartyApp(context)) {
                            pVar = C2626p.this;
                            context3 = context2;
                        } else if (TbsShareManager.m790c(context) == null || !TbsShareManager.m790c(context).contains("decouple")) {
                            pVar = C2626p.this;
                            context3 = context2;
                        } else {
                            file = C2626p.this.m498q(context2);
                        }
                        file = pVar.m497r(context3);
                    }
                    File r = C2626p.this.m497r(context);
                    int i = Build.VERSION.SDK_INT;
                    if (i != 19 && i < 21) {
                        FileUtil.m250a(file, r, new FileFilter() { // from class: com.tencent.smtt.sdk.p.4.1
                            @Override // java.io.FileFilter
                            public boolean accept(File file2) {
                                return file2.getName().endsWith(MultiDexExtractor.DEX_SUFFIX);
                            }
                        });
                    }
                    FileUtil.m250a(file, r, new FileFilter() { // from class: com.tencent.smtt.sdk.p.4.2
                        @Override // java.io.FileFilter
                        public boolean accept(File file2) {
                            return file2.getName().endsWith("tbs.conf");
                        }
                    });
                    TbsLog.m215i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp thread done");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.start();
        return true;
    }

    /* renamed from: a */
    public boolean m549a(Context context, File[] fileArr) {
        return false;
    }

    /* renamed from: b */
    public int m541b(Context context) {
        if (!m492w(context)) {
            return 0;
        }
        if (m552a(context, "core_unzip_tmp")) {
            return -1;
        }
        if (m552a(context, "core_share_backup_tmp")) {
            return -2;
        }
        if (m552a(context, "core_copy_tmp")) {
            return -3;
        }
        return m552a(context, "tpatch_tmp") ? -4 : 1;
    }

    /* renamed from: b */
    public Context m535b(Context context, String str) {
        try {
            if (context.getPackageName() == str || !TbsPVConfig.getInstance(context).isEnableNoCoreGray()) {
                return context.createPackageContext(str, 2);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public File m539b(Context context, Context context2) {
        File file = new File(QbSdk.getTbsFolderDir(context2), "core_share");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        TbsLog.m215i("TbsInstaller", "getTbsCoreShareDir,mkdir false");
        return null;
    }

    /* renamed from: b */
    public synchronized void m542b() {
        if (this.f1779e <= 0) {
            TbsLog.m215i("TbsInstaller", "releaseTbsInstallingFileLock currentTbsFileLockStackCount=" + this.f1779e + "call stack:" + Log.getStackTraceString(new Throwable()));
        } else if (this.f1779e > 1) {
            TbsLog.m215i("TbsInstaller", "releaseTbsInstallingFileLock with skip");
            this.f1779e--;
        } else {
            if (this.f1779e == 1) {
                TbsLog.m215i("TbsInstaller", "releaseTbsInstallingFileLock without skip");
                FileUtil.m239a(this.f1780f, this.f1781g);
                this.f1779e = 0;
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 20, insn: 0x02ad: MOVE  (r10 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:102:0x02a8 */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0797  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m538b(android.content.Context r28, android.os.Bundle r29) {
        /*
            Method dump skipped, instructions count: 2061
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2626p.m538b(android.content.Context, android.os.Bundle):void");
    }

    /* renamed from: b */
    public void m536b(Context context, File file, int i) {
        FileOutputStream b = FileUtil.m236b(context, true, "core_unzip.lock");
        FileLock a = FileUtil.m257a(context, b);
        if (a != null) {
            TbsLog.m215i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread #1");
            boolean a2 = m553a(context, file, false);
            TbsLog.m215i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread result is " + a2);
            C2717q.m49a(context, "copy_host_core_v3", ("coreVersionIs" + i) + "_ret=is=" + a2);
            if (a2) {
                m563a().m560a(context, i);
            }
            FileUtil.m239a(a, b);
            return;
        }
        TbsLog.m215i("TbsInstaller", "can not get Core unzip FileLock,skip!!!");
    }

    /* renamed from: b */
    public void m533b(Context context, boolean z) {
        String str;
        if (!QbSdk.f1335b) {
            if (Build.VERSION.SDK_INT < 8) {
                TbsLog.m216e("TbsInstaller", "android version < 2.1 no need install X5 core", true);
                return;
            }
            TbsLog.m214i("TbsInstaller", "installTbsCoreIfNeeded", "#1# check local x5core prepared to install");
            if (TbsShareManager.isThirdPartyApp(context) && C2624n.m586a(context).m579b("remove_old_core") == 1 && z) {
                try {
                    FileUtil.m235b(m563a().m497r(context));
                    TbsLog.m214i("TbsInstaller", "installTbsCoreIfNeeded", "thirdAPP success--> delete old core_share Directory");
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                C2624n.m586a(context).m584a("remove_old_core", 0);
            }
            if (m492w(context)) {
                if (TbsShareManager.isThirdPartyApp(context)) {
                    C2717q.m49a(context, "has_tmpfile_torename", "");
                }
                TbsLog.m214i("TbsInstaller", "installTbsCoreIfNeeded", "#2# try to install tbs core from tmp dir");
                if (m552a(context, "core_unzip_tmp") && m517e(context, z)) {
                    TbsLog.m213i("TbsInstaller", "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromUnzip !!", true);
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        str = "enableTbsCoreFromUnzip";
                    } else {
                        return;
                    }
                } else if (m552a(context, "core_share_backup_tmp") && m514f(context, z)) {
                    TbsLog.m213i("TbsInstaller", "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromBackup !!", true);
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        str = "enableTbsCoreFromBackup";
                    } else {
                        return;
                    }
                } else if (m552a(context, "core_copy_tmp") && m521d(context, z)) {
                    TbsLog.m213i("TbsInstaller", "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromCopy !!", true);
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        str = "enableTbsCoreFromCopy";
                    } else {
                        return;
                    }
                } else if (m552a(context, "tpatch_tmp") && m526c(context, z)) {
                    TbsLog.m213i("TbsInstaller", "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromTpatch !!", true);
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        str = "enableTbsCoreFromTpatch";
                    } else {
                        return;
                    }
                } else {
                    TbsLog.m213i("TbsInstaller", "TbsInstaller-installTbsCoreIfNeeded, error !!", true);
                    return;
                }
                C2717q.m49a(context, "rename_ok", str);
            }
        }
    }

    /* renamed from: b */
    public boolean m540b(Context context, int i) {
        if (TbsDownloader.getOverSea(context)) {
            return false;
        }
        TbsLog.m215i("TbsInstaller", "TbsInstaller-installLocalTbsCore targetTbsCoreVer=" + i);
        TbsLog.m215i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m215i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m215i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentThreadName=" + Thread.currentThread().getName());
        Context d = m524d(context, i);
        if (d != null) {
            Object[] objArr = {d, context, Integer.valueOf(i)};
            Message message = new Message();
            message.what = 2;
            message.obj = objArr;
            f1775m.sendMessage(message);
            return true;
        }
        TbsLog.m215i("TbsInstaller", "TbsInstaller--installLocalTbsCore copy from null");
        return false;
    }

    /* renamed from: c */
    public int m527c(Context context, String str) {
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 0);
        if (packageArchiveInfo != null) {
            return packageArchiveInfo.versionCode;
        }
        return 0;
    }

    /* renamed from: c */
    public File m530c(Context context, Context context2) {
        File file = new File(QbSdk.getTbsFolderDir(context2), "core_share_decouple");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        return null;
    }

    /* renamed from: c */
    public void m532c(Context context) {
        m511g(context, true);
        C2624n.m586a(context).m576c(m508i(context), 2);
    }

    /* renamed from: c */
    public void m531c(Context context, int i) {
        int j;
        TbsLog.m215i("TbsInstaller", "TbsInstaller-installTbsCoreForThirdPartyApp");
        if (i > 0 && (j = m506j(context)) != i) {
            Context e = TbsShareManager.m786e(context);
            if (e != null || TbsShareManager.getHostCorePathAppDefined() != null) {
                TbsLog.m215i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp hostContext != null");
                m558a(context, e);
            } else if (j <= 0) {
                TbsLog.m215i("TbsInstaller", "TbsInstaller--installTbsCoreForThirdPartyApp hostContext == null");
                QbSdk.m892a(context, "TbsInstaller::installTbsCoreForThirdPartyApp forceSysWebViewInner #2");
            }
        }
    }

    /* renamed from: d */
    public Context m524d(Context context, int i) {
        Context b;
        TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreHostContext tbsCoreTargetVer=" + i);
        if (i <= 0) {
            return null;
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        for (int i2 = 0; i2 < coreProviderAppList.length; i2++) {
            if (!context.getPackageName().equalsIgnoreCase(coreProviderAppList[i2]) && m518e(context, coreProviderAppList[i2]) && (b = m535b(context, coreProviderAppList[i2])) != null) {
                if (!m513g(b)) {
                    TbsLog.m218e("TbsInstaller", "TbsInstaller--getTbsCoreHostContext " + coreProviderAppList[i2] + " illegal signature go on next");
                } else {
                    int j = m506j(b);
                    TbsLog.m215i("TbsInstaller", "TbsInstaller-getTbsCoreHostContext hostTbsCoreVer=" + j);
                    if (j != 0 && j == i) {
                        TbsLog.m215i("TbsInstaller", "TbsInstaller-getTbsCoreHostContext targetApp=" + coreProviderAppList[i2]);
                        return b;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public String m522d(Context context, String str) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        BufferedInputStream bufferedInputStream2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File file = new File(m497r(context), "tbs.conf");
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

    /* renamed from: d */
    public boolean m525d(Context context) {
        Throwable th;
        File file = new File(m497r(context), "tbs.conf");
        boolean z = false;
        if (!file.exists()) {
            return false;
        }
        Properties properties = new Properties();
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream2);
                boolean booleanValue = Boolean.valueOf(properties.getProperty("tbs_local_installation", "false")).booleanValue();
                if (booleanValue) {
                    try {
                        if (System.currentTimeMillis() - file.lastModified() > 259200000) {
                            z = true;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z = booleanValue;
                        bufferedInputStream = bufferedInputStream2;
                        try {
                            th.printStackTrace();
                            return z;
                        } finally {
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                }
                TbsLog.m215i("TbsInstaller", "TBS_LOCAL_INSTALLATION is:" + booleanValue + " expired=" + z);
                boolean z2 = booleanValue & (!z);
                try {
                    bufferedInputStream2.close();
                    return z2;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return z2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: e */
    public int m519e(Context context, int i) {
        return m546a(m515f(context, i));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: AttachTryCatchVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Null type added to not empty exception handler: IOException -> 0x0048
        	at jadx.core.dex.trycatch.ExceptionHandler.addCatchType(ExceptionHandler.java:54)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.createHandler(AttachTryCatchVisitor.java:136)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.convertToHandlers(AttachTryCatchVisitor.java:123)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.initTryCatches(AttachTryCatchVisitor.java:59)
        	at jadx.core.dex.visitors.AttachTryCatchVisitor.visit(AttachTryCatchVisitor.java:47)
        */
    /* renamed from: e */
    public void m520e(android.content.Context r6) {
        /*
            r5 = this;
            r5.m497r(r6)     // Catch: java.io.IOException -> L48
            r6 = move-result     // Catch: java.io.IOException -> L48
            java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L48
            java.lang.String r1 = "tbs.conf"     // Catch: java.io.IOException -> L48
            r0.<init>(r6, r1)     // Catch: java.io.IOException -> L48
            java.util.Properties r6 = new java.util.Properties     // Catch: java.io.IOException -> L48
            r6.<init>()     // Catch: java.io.IOException -> L48
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3d
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L3d
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L3d
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L3d
            r6.load(r3)     // Catch: java.lang.Throwable -> L3b
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L3b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L3b
            java.io.BufferedOutputStream r0 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L3b
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r2 = "tbs_local_installation"     // Catch: java.lang.Throwable -> L39
            java.lang.String r4 = "false"     // Catch: java.lang.Throwable -> L39
            r6.setProperty(r2, r4)     // Catch: java.lang.Throwable -> L39
            r6.store(r0, r1)     // Catch: java.lang.Throwable -> L39
            r0.close()     // Catch: java.io.IOException -> L35 java.io.IOException -> L48
        L35:
            r3.close()
            goto L48
        L39:
            r1 = r0
            goto L3e
        L3b:
            goto L3e
        L3d:
            r3 = r1
            if (r1 == 0) goto L45
            r1.close()
            goto L45
            if (r3 == 0) goto L48
            goto L35
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C2626p.m520e(android.content.Context):void");
    }

    /* renamed from: f */
    public File m515f(Context context, int i) {
        return m559a(context, i, true);
    }

    /* renamed from: f */
    public boolean m516f(Context context) {
        try {
            File file = new File(FileUtil.m258a(context, 4), TbsDownloader.getBackupFileName(true));
            File f = m563a().m515f(context, 2);
            FileUtil.m252a(f);
            FileUtil.m248a(f, true);
            FileUtil.m251a(file, f);
            for (String str : f.list()) {
                File file2 = new File(f, str);
                if (file2.getName().endsWith(MultiDexExtractor.DEX_SUFFIX)) {
                    file2.delete();
                }
            }
            m507i(context, 2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: g */
    public boolean m513g(Context context) {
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
            TbsLog.m215i("TbsInstaller", "TbsInstaller-installLocalTbsCore getPackageInfo fail");
            return false;
        }
    }

    /* renamed from: g */
    public boolean m512g(Context context, int i) {
        File file;
        String str;
        try {
            boolean isThirdPartyApp = TbsShareManager.isThirdPartyApp(context);
            if (!isThirdPartyApp) {
                file = m497r(context);
            } else if (TbsShareManager.m781j(context)) {
                file = new File(TbsShareManager.m790c(context));
                if (file.getAbsolutePath().contains(TbsConfig.APP_DEMO)) {
                    return true;
                }
            } else {
                TbsLog.m218e("TbsInstaller", "321");
                return false;
            }
            if (file != null) {
                Long[][] lArr = f1776n;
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
                                FileUtil.m235b(QbSdk.getTbsFolderDir(context));
                            }
                            f1768a.set(0);
                            str = "322";
                        } else {
                            TbsLog.m221d("TbsInstaller", "check so success: " + i + "; file: " + file2);
                        }
                    } else {
                        i2++;
                    }
                }
                return true;
            }
            str = "323";
            TbsLog.m218e("TbsInstaller", str);
            return false;
        } catch (Throwable th) {
            TbsLog.m218e("TbsInstaller", "ISTBSCORELEGAL exception getMessage is " + th.getMessage());
            TbsLog.m218e("TbsInstaller", "ISTBSCORELEGAL exception getCause is " + th.getCause());
            return false;
        }
    }

    /* renamed from: h */
    public void m510h(Context context) {
        FileLock fileLock = f1774l;
        if (fileLock != null) {
            FileUtil.m254a(context, fileLock);
        }
    }

    /* renamed from: i */
    public int m508i(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(m498q(context), "tbs.conf");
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

    /* renamed from: j */
    public int m506j(Context context) {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(m497r(context), "tbs.conf");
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
                            TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e2.toString());
                        }
                        return 0;
                    }
                    int parseInt = Integer.parseInt(property);
                    if (f1777o == 0) {
                        f1777o = parseInt;
                    }
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e3) {
                        TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e3.toString());
                    }
                    return parseInt;
                } catch (Exception e4) {
                    e = e4;
                    bufferedInputStream = bufferedInputStream2;
                    TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock Exception=" + e.toString());
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e5) {
                            TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e5.toString());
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
                            TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e6.toString());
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

    /* renamed from: k */
    public int m504k(Context context) {
        int i = f1777o;
        return i != 0 ? i : m506j(context);
    }

    /* renamed from: l */
    public void m503l(Context context) {
        if (f1777o == 0) {
            f1777o = m506j(context);
        }
    }

    /* renamed from: m */
    public boolean m502m(Context context) {
        return new File(m497r(context), "tbs.conf").exists();
    }

    /* renamed from: n */
    public int m501n(Context context) {
        Throwable th;
        Exception e;
        if (!m494u(context)) {
            return -1;
        }
        boolean tryLock = f1772i.tryLock();
        TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock locked=" + tryLock);
        if (tryLock) {
            BufferedInputStream bufferedInputStream = null;
            try {
                try {
                    File file = new File(m497r(context), "tbs.conf");
                    if (!file.exists()) {
                        try {
                            if (f1772i.isHeldByCurrentThread()) {
                                f1772i.unlock();
                            }
                        } catch (Throwable th2) {
                            TbsLog.m218e("TbsInstaller", "TbsRenameLock.unlock exception: " + th2);
                        }
                        m542b();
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
                                TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e2.toString());
                            }
                            try {
                                if (f1772i.isHeldByCurrentThread()) {
                                    f1772i.unlock();
                                }
                            } catch (Throwable th3) {
                                TbsLog.m218e("TbsInstaller", "TbsRenameLock.unlock exception: " + th3);
                            }
                            m542b();
                            return 0;
                        }
                        f1768a.set(Integer.valueOf(Integer.parseInt(property)));
                        int intValue = f1768a.get().intValue();
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e3) {
                            TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e3.toString());
                        }
                        try {
                            if (f1772i.isHeldByCurrentThread()) {
                                f1772i.unlock();
                            }
                        } catch (Throwable th4) {
                            TbsLog.m218e("TbsInstaller", "TbsRenameLock.unlock exception: " + th4);
                        }
                        m542b();
                        return intValue;
                    } catch (Exception e4) {
                        e = e4;
                        bufferedInputStream = bufferedInputStream2;
                        TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock Exception=" + e.toString());
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e5) {
                                TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e5.toString());
                            }
                        }
                        try {
                            if (f1772i.isHeldByCurrentThread()) {
                                f1772i.unlock();
                            }
                        } catch (Throwable th5) {
                            TbsLog.m218e("TbsInstaller", "TbsRenameLock.unlock exception: " + th5);
                        }
                        m542b();
                        return 0;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e6) {
                                TbsLog.m215i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e6.toString());
                            }
                        }
                        try {
                            if (f1772i.isHeldByCurrentThread()) {
                                f1772i.unlock();
                            }
                        } catch (Throwable th7) {
                            TbsLog.m218e("TbsInstaller", "TbsRenameLock.unlock exception: " + th7);
                        }
                        m542b();
                        throw th;
                    }
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } else {
            m542b();
            return 0;
        }
    }

    /* renamed from: o */
    public boolean m500o(Context context) {
        return true;
    }

    /* renamed from: p */
    public void m499p(Context context) {
        TbsLog.m215i("TbsInstaller", "TbsInstaller--cleanStatusAndTmpDir");
        C2624n.m586a(context).m588a(0);
        C2624n.m586a(context).m581b(0);
        C2624n.m586a(context).m573d(0);
        C2624n.m586a(context).m584a("incrupdate_retry_num", 0);
        if (!TbsDownloader.m868a(context)) {
            C2624n.m586a(context).m576c(0, -1);
            C2624n.m586a(context).m585a("");
            C2624n.m586a(context).m584a("copy_retry_num", 0);
            C2624n.m586a(context).m577c(-1);
            C2624n.m586a(context).m587a(0, -1);
            FileUtil.m248a(m515f(context, 0), true);
            FileUtil.m248a(m515f(context, 1), true);
        }
    }

    /* renamed from: q */
    public File m498q(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share_decouple");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* renamed from: r */
    public File m497r(Context context) {
        return m539b((Context) null, context);
    }

    /* renamed from: s */
    public File m496s(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "share");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* renamed from: u */
    public synchronized boolean m494u(Context context) {
        if (this.f1779e > 0) {
            TbsLog.m215i("TbsInstaller", "getTbsInstallingFileLock success,is cached= true");
            this.f1779e++;
            return true;
        }
        FileOutputStream b = FileUtil.m236b(context, true, "tbslock.txt");
        this.f1781g = b;
        if (b != null) {
            FileLock a = FileUtil.m257a(context, b);
            this.f1780f = a;
            if (a == null) {
                TbsLog.m215i("TbsInstaller", "getTbsInstallingFileLock tbsFileLockFileLock == null");
                return false;
            }
            TbsLog.m215i("TbsInstaller", "getTbsInstallingFileLock success,is cached= false");
            this.f1779e++;
            return true;
        }
        TbsLog.m215i("TbsInstaller", "getTbsInstallingFileLock get install fos failed");
        return false;
    }
}
