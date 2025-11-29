package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.content.pm.PackageInfo;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsDownloadConfig.TbsConfigKey;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import com.tencent.smtt.sdk.TbsLogReport.EventType;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.a;
import com.tencent.smtt.utils.b;
import com.tencent.smtt.utils.p;
import dalvik.system.DexClassLoader;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileLock;
import java.util.Properties;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class o {
    public static ThreadLocal<Integer> a = new ThreadLocal<Integer>() {
        public Integer a() {
            return Integer.valueOf(0);
        }

        public /* synthetic */ Object initialValue() {
            return a();
        }
    };
    static boolean b = false;
    static final FileFilter c = new FileFilter() {
        public boolean accept(File file) {
            String name = file.getName();
            return (name == null || name.endsWith(".jar_is_first_load_dex_flag_file")) ? false : (VERSION.SDK_INT < 21 || !name.endsWith(ShareConstants.DEX_SUFFIX)) ? (VERSION.SDK_INT < 26 || !name.endsWith(".prof")) ? VERSION.SDK_INT < 26 || !name.equals(ShareConstants.ANDROID_O_DEX_OPTIMIZE_PATH) : false : false;
        }
    };
    private static o d;
    private static final ReentrantLock i = new ReentrantLock();
    private static final Lock j = new ReentrantLock();
    private static FileLock l = null;
    private static Handler m = null;
    private static final Long[][] n;
    private static int o = 0;
    private static boolean p = false;
    private int e = 0;
    private FileLock f;
    private FileOutputStream g;
    private boolean h = false;
    private boolean k = false;

    static {
        r0 = new Long[11][];
        Long[] lArr = new Long[2];
        lArr[0] = Long.valueOf(44006);
        lArr[1] = Long.valueOf(39094008);
        r0[0] = lArr;
        r0[1] = new Long[]{Long.valueOf(44005), r3};
        lArr = new Long[2];
        lArr[0] = Long.valueOf(43910);
        lArr[1] = Long.valueOf(38917816);
        r0[2] = lArr;
        r0[3] = new Long[]{Long.valueOf(44027), r3};
        r0[4] = new Long[]{Long.valueOf(44028), r3};
        r0[5] = new Long[]{Long.valueOf(44029), r3};
        r0[6] = new Long[]{Long.valueOf(44030), r3};
        r0[7] = new Long[]{Long.valueOf(44032), r3};
        r0[8] = new Long[]{Long.valueOf(44033), r3};
        r0[9] = new Long[]{Long.valueOf(44034), r3};
        r0[10] = new Long[]{Long.valueOf(43909), r6};
        n = r0;
    }

    private o() {
        if (m == null) {
            m = new Handler(this, n.a().getLooper()) {
                final /* synthetic */ o a;

                public void handleMessage(Message message) {
                    QbSdk.setTBSInstallingStatus(true);
                    int i = message.what;
                    String str = "TbsInstaller";
                    Object[] objArr;
                    if (i == 1) {
                        TbsLog.i(str, "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE");
                        objArr = (Object[]) message.obj;
                        this.a.b((Context) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue());
                    } else if (i == 2) {
                        TbsLog.i(str, "TbsInstaller--handleMessage--MSG_COPY_TBS_CORE");
                        objArr = (Object[]) message.obj;
                        this.a.a((Context) objArr[0], (Context) objArr[1], ((Integer) objArr[2]).intValue());
                    } else if (i == 3) {
                        TbsLog.i(str, "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE_EX");
                        objArr = (Object[]) message.obj;
                        this.a.b((Context) objArr[0], (Bundle) objArr[1]);
                    } else if (i == 4) {
                        TbsLog.i(str, "TbsInstaller--handleMessage--MSG_UNZIP_TBS_CORE");
                        Object[] objArr2 = (Object[]) message.obj;
                        this.a.b((Context) objArr2[0], (File) objArr2[1], ((Integer) objArr2[2]).intValue());
                        QbSdk.setTBSInstallingStatus(false);
                        super.handleMessage(message);
                    }
                }
            };
        }
    }

    private void A(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--deleteOldCore");
        FileUtil.a(q(context), false);
    }

    private void B(Context context) {
        String str = "TbsInstaller";
        TbsLog.i(str, "TbsInstaller--renameShareDir");
        File f = f(context, 0);
        File q = q(context);
        if (f != null) {
            if (q != null) {
                boolean renameTo = f.renameTo(q);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("renameTbsCoreShareDir rename success=");
                stringBuilder.append(renameTo);
                TbsLog.i(str, stringBuilder.toString());
                if (context != null) {
                    if (TbsConfig.APP_WX.equals(context.getApplicationContext().getApplicationInfo().packageName)) {
                        TbsLogReport instance;
                        int i;
                        str = ConstantUtils.PLACEHOLDER_STR_ONE;
                        if (renameTo) {
                            instance = TbsLogReport.getInstance(context);
                            i = ErrorCode.RENAME_SUCCESS;
                        } else {
                            instance = TbsLogReport.getInstance(context);
                            i = ErrorCode.RENAME_FAIL;
                        }
                        instance.setInstallErrorCode(i, str);
                    }
                }
                g(context, false);
                return;
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("renameTbsCoreShareDir return,tmpTbsCoreUnzipDir=");
        stringBuilder2.append(f);
        stringBuilder2.append("tbsSharePath=");
        stringBuilder2.append(q);
        TbsLog.i(str, stringBuilder2.toString());
    }

    private void C(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--renameTbsCoreCopyDir");
        File f = f(context, 1);
        File q = q(context);
        if (f == null) {
            return;
        }
        if (q != null) {
            f.renameTo(q);
            g(context, false);
        }
    }

    private void D(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--renameTbsTpatchCoreDir");
        File f = f(context, 5);
        File q = q(context);
        if (f == null) {
            return;
        }
        if (q != null) {
            f.renameTo(q);
            g(context, false);
        }
    }

    private void E(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--clearNewTbsCore");
        File f = f(context, 0);
        if (f != null) {
            FileUtil.a(f, false);
        }
        m.a(context).c(0, 5);
        m.a(context).c(-1);
        QbSdk.a(context, "TbsInstaller::clearNewTbsCore forceSysWebViewInner!");
    }

    static synchronized o a() {
        o oVar;
        Class cls = o.class;
        synchronized (cls) {
            if (d == null) {
                synchronized (cls) {
                    if (d == null) {
                        d = new o();
                    }
                }
            }
            oVar = d;
        }
        return oVar;
    }

    private void a(int i, String str, Context context) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        new File(str).delete();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Local tbs apk(");
        stringBuilder.append(str);
        stringBuilder.append(") is deleted!");
        String str2 = "TbsInstaller";
        TbsLog.i(str2, stringBuilder.toString(), true);
        File file = new File(QbSdk.getTbsFolderDir(context), "core_unzip_tmp");
        if (file.canRead()) {
            File file2 = new File(file, "tbs.conf");
            Properties properties = new Properties();
            BufferedOutputStream bufferedOutputStream = null;
            try {
                OutputStream bufferedOutputStream2;
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                try {
                    properties.load(bufferedInputStream);
                    bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        if (bufferedInputStream == null) {
                            bufferedInputStream.close();
                        }
                    } catch (Throwable th3) {
                        if (bufferedOutputStream != null) {
                            try {
                                bufferedOutputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e22) {
                                e22.printStackTrace();
                            }
                        }
                    }
                }
                try {
                    properties.setProperty("tbs_local_installation", "true");
                    properties.store(bufferedOutputStream2, null);
                    TbsLog.i(str2, "TBS_LOCAL_INSTALLATION is set!", true);
                    try {
                        bufferedOutputStream2.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    bufferedOutputStream = bufferedOutputStream2;
                    th.printStackTrace();
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    if (bufferedInputStream == null) {
                        bufferedInputStream.close();
                    }
                }
                try {
                    bufferedInputStream.close();
                } catch (IOException e32) {
                    e32.printStackTrace();
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
                th.printStackTrace();
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                if (bufferedInputStream == null) {
                    bufferedInputStream.close();
                }
            }
        }
    }

    public static void a(Context context) {
        if (!v(context)) {
            String str;
            String str2 = "TbsInstaller";
            if (a(context, "core_unzip_tmp")) {
                TbsCoreLoadStat.getInstance().a(context, 417, new Throwable("TMP_TBS_UNZIP_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_UNZIP_FOLDER_NAME";
            } else if (a(context, "core_share_backup_tmp")) {
                TbsCoreLoadStat.getInstance().a(context, 417, new Throwable("TMP_BACKUP_TBSCORE_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_BACKUP_TBSCORE_FOLDER_NAME";
            } else if (a(context, "core_copy_tmp")) {
                TbsCoreLoadStat.getInstance().a(context, 417, new Throwable("TMP_TBS_COPY_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_COPY_FOLDER_NAME";
            } else {
                return;
            }
            TbsLog.e(str2, str);
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @android.annotation.TargetApi(11)
    private void a(android.content.Context r22, android.content.Context r23, int r24) {
        /*
        r21 = this;
        r1 = r21;
        r2 = r23;
        r3 = r24;
        r4 = "";
        r5 = "1";
        r6 = "copy_retry_num";
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);
        r8 = -524; // 0xfffffffffffffdf4 float:NaN double:NaN;
        r7.setInstallInterruptCode(r8);
        r7 = r1.c(r2);
        if (r7 == 0) goto L_0x001c;
    L_0x001b:
        return;
    L_0x001c:
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r8 = "TbsInstaller-copyTbsCoreInThread start!  tbsCoreTargetVer is ";
        r7.append(r8);
        r7.append(r3);
        r7 = r7.toString();
        r8 = "TbsInstaller";
        com.tencent.smtt.utils.TbsLog.i(r8, r7);
        r7 = android.os.Build.VERSION.SDK_INT;
        r9 = 4;
        r10 = 11;
        r11 = "tbs_preloadx5_check_cfg_file";
        r12 = 0;
        if (r7 < r10) goto L_0x0041;
    L_0x003c:
        r7 = r2.getSharedPreferences(r11, r9);
        goto L_0x0045;
    L_0x0041:
        r7 = r2.getSharedPreferences(r11, r12);
    L_0x0045:
        r13 = -1;
        r14 = "tbs_precheck_disable_version";
        r7 = r7.getInt(r14, r13);
        if (r7 != r3) goto L_0x0071;
    L_0x004e:
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r4 = "TbsInstaller-copyTbsCoreInThread -- version:";
        r2.append(r4);
        r2.append(r3);
        r3 = " is disabled by preload_x5_check!";
        r2.append(r3);
        r2 = r2.toString();
        com.tencent.smtt.utils.TbsLog.e(r8, r2);
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);
        r3 = -525; // 0xfffffffffffffdf3 float:NaN double:NaN;
        r2.setInstallInterruptCode(r3);
        return;
    L_0x0071:
        r7 = r1.t(r2);
        if (r7 != 0) goto L_0x0081;
    L_0x0077:
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);
        r3 = -526; // 0xfffffffffffffdf2 float:NaN double:NaN;
        r2.setInstallInterruptCode(r3);
        return;
    L_0x0081:
        r7 = j;
        r7 = r7.tryLock();
        r14 = new java.lang.StringBuilder;
        r14.<init>();
        r15 = "TbsInstaller-copyTbsCoreInThread #1 locked is ";
        r14.append(r15);
        r14.append(r7);
        r14 = r14.toString();
        com.tencent.smtt.utils.TbsLog.i(r8, r14);
        if (r7 == 0) goto L_0x0573;
    L_0x009d:
        r7 = i;
        r7.lock();
        r14 = com.tencent.smtt.sdk.m.a(r23);	 Catch:{ Exception -> 0x050b }
        r15 = "copy_core_ver";
        r14 = r14.c(r15);	 Catch:{ Exception -> 0x050b }
        r15 = com.tencent.smtt.sdk.m.a(r23);	 Catch:{ Exception -> 0x050b }
        r7 = "copy_status";
        r7 = r15.b(r7);	 Catch:{ Exception -> 0x050b }
        r15 = -528; // 0xfffffffffffffdf0 float:NaN double:NaN;
        r13 = 220; // 0xdc float:3.08E-43 double:1.087E-321;
        if (r14 != r3) goto L_0x00d6;
    L_0x00bc:
        r3 = com.tencent.smtt.sdk.QbSdk.m;	 Catch:{ Exception -> 0x050b }
        r3.onInstallFinish(r13);	 Catch:{ Exception -> 0x050b }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x050b }
        r3.setInstallInterruptCode(r15);	 Catch:{ Exception -> 0x050b }
        r2 = i;
        r2.unlock();
        r2 = j;
        r2.unlock();
        r21.b();
        return;
    L_0x00d6:
        r9 = r1.i(r2);	 Catch:{ Exception -> 0x050b }
        r10 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x050b }
        r10.<init>();	 Catch:{ Exception -> 0x050b }
        r12 = "TbsInstaller-copyTbsCoreInThread tbsCoreInstalledVer=";
        r10.append(r12);	 Catch:{ Exception -> 0x050b }
        r10.append(r9);	 Catch:{ Exception -> 0x050b }
        r10 = r10.toString();	 Catch:{ Exception -> 0x050b }
        com.tencent.smtt.utils.TbsLog.i(r8, r10);	 Catch:{ Exception -> 0x050b }
        if (r9 != r3) goto L_0x011e;
    L_0x00f0:
        r3 = com.tencent.smtt.sdk.QbSdk.m;	 Catch:{ Exception -> 0x050b }
        r3.onInstallFinish(r13);	 Catch:{ Exception -> 0x050b }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x050b }
        r3.setInstallInterruptCode(r15);	 Catch:{ Exception -> 0x050b }
        r3 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x050b }
        r3.<init>();	 Catch:{ Exception -> 0x050b }
        r4 = "TbsInstaller-copyTbsCoreInThread return have same version is ";
        r3.append(r4);	 Catch:{ Exception -> 0x050b }
        r3.append(r9);	 Catch:{ Exception -> 0x050b }
        r3 = r3.toString();	 Catch:{ Exception -> 0x050b }
        com.tencent.smtt.utils.TbsLog.i(r8, r3);	 Catch:{ Exception -> 0x050b }
        r2 = i;
        r2.unlock();
        r2 = j;
        r2.unlock();
        r21.b();
        return;
    L_0x011e:
        r10 = com.tencent.smtt.sdk.m.a(r23);	 Catch:{ Exception -> 0x050b }
        r10 = r10.b();	 Catch:{ Exception -> 0x050b }
        if (r10 <= 0) goto L_0x012a;
    L_0x0128:
        if (r3 > r10) goto L_0x012e;
    L_0x012a:
        if (r14 <= 0) goto L_0x0131;
    L_0x012c:
        if (r3 <= r14) goto L_0x0131;
    L_0x012e:
        r1.o(r2);	 Catch:{ Exception -> 0x050b }
    L_0x0131:
        r10 = 3;
        r12 = 1;
        if (r7 != r10) goto L_0x0147;
    L_0x0135:
        if (r9 <= 0) goto L_0x0147;
    L_0x0137:
        if (r3 > r9) goto L_0x013e;
    L_0x0139:
        r9 = 88888888; // 0x54c5638 float:9.60787E-36 double:4.3916946E-316;
        if (r3 != r9) goto L_0x0147;
    L_0x013e:
        r1.o(r2);	 Catch:{ Exception -> 0x050b }
        r7 = "TbsInstaller-copyTbsCoreInThread -- update TBS.....";
        com.tencent.smtt.utils.TbsLog.i(r8, r7, r12);	 Catch:{ Exception -> 0x050b }
        r7 = -1;
    L_0x0147:
        r9 = com.tencent.smtt.utils.FileUtil.b(r23);	 Catch:{ Exception -> 0x050b }
        if (r9 != 0) goto L_0x0192;
    L_0x014d:
        r3 = com.tencent.smtt.utils.p.a();	 Catch:{ Exception -> 0x050b }
        r5 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r23);	 Catch:{ Exception -> 0x050b }
        r5 = r5.getDownloadMinFreeSpace();	 Catch:{ Exception -> 0x050b }
        r7 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x050b }
        r9 = -529; // 0xfffffffffffffdef float:NaN double:NaN;
        r7.setInstallInterruptCode(r9);	 Catch:{ Exception -> 0x050b }
        r7 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r23);	 Catch:{ Exception -> 0x050b }
        r9 = 210; // 0xd2 float:2.94E-43 double:1.04E-321;
        r10 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x050b }
        r10.<init>();	 Catch:{ Exception -> 0x050b }
        r11 = "rom is not enough when copying tbs core! curAvailROM=";
        r10.append(r11);	 Catch:{ Exception -> 0x050b }
        r10.append(r3);	 Catch:{ Exception -> 0x050b }
        r3 = ",minReqRom=";
        r10.append(r3);	 Catch:{ Exception -> 0x050b }
        r10.append(r5);	 Catch:{ Exception -> 0x050b }
        r3 = r10.toString();	 Catch:{ Exception -> 0x050b }
        r7.setInstallErrorCode(r9, r3);	 Catch:{ Exception -> 0x050b }
        r2 = i;
        r2.unlock();
        r2 = j;
        r2.unlock();
        r21.b();
        return;
    L_0x0192:
        if (r7 <= 0) goto L_0x01cd;
    L_0x0194:
        r9 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r23);	 Catch:{ Exception -> 0x050b }
        if (r9 != 0) goto L_0x01a7;
    L_0x019a:
        r9 = com.tencent.smtt.sdk.TbsDownloader.a(r23);	 Catch:{ Exception -> 0x050b }
        if (r9 == 0) goto L_0x01a7;
    L_0x01a0:
        r9 = r1.h(r2);	 Catch:{ Exception -> 0x050b }
        if (r3 == r9) goto L_0x01a7;
    L_0x01a6:
        goto L_0x01cd;
    L_0x01a7:
        r3 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x050b }
        r3.<init>();	 Catch:{ Exception -> 0x050b }
        r4 = "TbsInstaller-copyTbsCoreInThread return have copied is ";
        r3.append(r4);	 Catch:{ Exception -> 0x050b }
        r4 = r1.h(r2);	 Catch:{ Exception -> 0x050b }
        r3.append(r4);	 Catch:{ Exception -> 0x050b }
        r3 = r3.toString();	 Catch:{ Exception -> 0x050b }
        com.tencent.smtt.utils.TbsLog.i(r8, r3);	 Catch:{ Exception -> 0x050b }
        r2 = i;
        r2.unlock();
        r2 = j;
        r2.unlock();
        r21.b();
        return;
    L_0x01cd:
        r9 = 2;
        if (r7 != 0) goto L_0x0204;
    L_0x01d0:
        r7 = com.tencent.smtt.sdk.m.a(r23);	 Catch:{ Exception -> 0x050b }
        r7 = r7.c(r6);	 Catch:{ Exception -> 0x050b }
        if (r7 <= r9) goto L_0x01fc;
    L_0x01da:
        r3 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r23);	 Catch:{ Exception -> 0x050b }
        r4 = 211; // 0xd3 float:2.96E-43 double:1.042E-321;
        r5 = "exceed copy retry num!";
        r3.setInstallErrorCode(r4, r5);	 Catch:{ Exception -> 0x050b }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x050b }
        r4 = -530; // 0xfffffffffffffdee float:NaN double:NaN;
        r3.setInstallInterruptCode(r4);	 Catch:{ Exception -> 0x050b }
        r2 = i;
        r2.unlock();
        r2 = j;
        r2.unlock();
        r21.b();
        return;
    L_0x01fc:
        r10 = com.tencent.smtt.sdk.m.a(r23);	 Catch:{ Exception -> 0x050b }
        r7 = r7 + r12;
        r10.a(r6, r7);	 Catch:{ Exception -> 0x050b }
    L_0x0204:
        r6 = r21.q(r22);	 Catch:{ Exception -> 0x050b }
        r7 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r23);	 Catch:{ Exception -> 0x050b }
        if (r7 != 0) goto L_0x0219;
    L_0x020e:
        r7 = com.tencent.smtt.sdk.TbsDownloader.a(r23);	 Catch:{ Exception -> 0x050b }
        if (r7 == 0) goto L_0x0219;
    L_0x0214:
        r7 = r1.p(r2);	 Catch:{ Exception -> 0x050b }
        goto L_0x021d;
    L_0x0219:
        r7 = r1.f(r2, r12);	 Catch:{ Exception -> 0x050b }
    L_0x021d:
        if (r6 == 0) goto L_0x04d7;
    L_0x021f:
        if (r7 == 0) goto L_0x04d7;
    L_0x0221:
        r14 = com.tencent.smtt.sdk.m.a(r23);	 Catch:{ Exception -> 0x04ee }
        r15 = 0;
        r14.a(r3, r15);	 Catch:{ Exception -> 0x04ee }
        r14 = new com.tencent.smtt.utils.o;	 Catch:{ Exception -> 0x04ee }
        r14.<init>();	 Catch:{ Exception -> 0x04ee }
        r14.a(r6);	 Catch:{ Exception -> 0x04ee }
        r17 = java.lang.System.currentTimeMillis();	 Catch:{ Exception -> 0x04ee }
        r15 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x04ee }
        r9 = -551; // 0xfffffffffffffdd9 float:NaN double:NaN;
        r15.setInstallInterruptCode(r9);	 Catch:{ Exception -> 0x04ee }
        r9 = c;	 Catch:{ Exception -> 0x04ee }
        r9 = com.tencent.smtt.utils.FileUtil.a(r6, r7, r9);	 Catch:{ Exception -> 0x04ee }
        r15 = com.tencent.smtt.sdk.TbsDownloader.a(r23);	 Catch:{ Exception -> 0x04ee }
        if (r15 == 0) goto L_0x024d;
    L_0x024a:
        com.tencent.smtt.sdk.TbsShareManager.b(r23);	 Catch:{ Exception -> 0x04ee }
    L_0x024d:
        r15 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x04ee }
        r15.<init>();	 Catch:{ Exception -> 0x04ee }
        r13 = "TbsInstaller-copyTbsCoreInThread time=";
        r15.append(r13);	 Catch:{ Exception -> 0x04ee }
        r19 = java.lang.System.currentTimeMillis();	 Catch:{ Exception -> 0x04ee }
        r13 = r11;
        r10 = r19 - r17;
        r15.append(r10);	 Catch:{ Exception -> 0x04ee }
        r10 = r15.toString();	 Catch:{ Exception -> 0x04ee }
        com.tencent.smtt.utils.TbsLog.i(r8, r10);	 Catch:{ Exception -> 0x04ee }
        if (r9 == 0) goto L_0x04b0;
    L_0x026a:
        r14.b(r6);	 Catch:{ Exception -> 0x04ee }
        r6 = r14.a();	 Catch:{ Exception -> 0x04ee }
        if (r6 != 0) goto L_0x029d;
    L_0x0273:
        r3 = "TbsInstaller-copyTbsCoreInThread copy-verify fail!";
        com.tencent.smtt.utils.TbsLog.i(r8, r3);	 Catch:{ Exception -> 0x04ee }
        com.tencent.smtt.utils.FileUtil.a(r7, r12);	 Catch:{ Exception -> 0x04ee }
        r3 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r23);	 Catch:{ Exception -> 0x04ee }
        r4 = "TbsCopy-Verify fail after copying tbs core!";
        r5 = 213; // 0xd5 float:2.98E-43 double:1.05E-321;
        r3.setInstallErrorCode(r5, r4);	 Catch:{ Exception -> 0x04ee }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x04ee }
        r4 = -531; // 0xfffffffffffffded float:NaN double:NaN;
        r3.setInstallInterruptCode(r4);	 Catch:{ Exception -> 0x04ee }
        r2 = i;
        r2.unlock();
        r2 = j;
        r2.unlock();
        r21.b();
        return;
    L_0x029d:
        r6 = new java.io.File;	 Catch:{ Exception -> 0x02e1, all -> 0x02db }
        r6.<init>(r7, r5);	 Catch:{ Exception -> 0x02e1, all -> 0x02db }
        r9 = new java.util.Properties;	 Catch:{ Exception -> 0x02e1, all -> 0x02db }
        r9.<init>();	 Catch:{ Exception -> 0x02e1, all -> 0x02db }
        r10 = r6.exists();	 Catch:{ Exception -> 0x02d8, all -> 0x02db }
        if (r10 == 0) goto L_0x02c9;
    L_0x02ad:
        r10 = new java.io.FileInputStream;	 Catch:{ Exception -> 0x02d8, all -> 0x02db }
        r10.<init>(r6);	 Catch:{ Exception -> 0x02d8, all -> 0x02db }
        r6 = new java.io.BufferedInputStream;	 Catch:{ Exception -> 0x02d8, all -> 0x02db }
        r6.<init>(r10);	 Catch:{ Exception -> 0x02d8, all -> 0x02db }
        r9.load(r6);	 Catch:{ Exception -> 0x02c4, all -> 0x02be }
        r16 = r6;
        r6 = 1;
        goto L_0x02cc;
    L_0x02be:
        r0 = move-exception;
        r3 = r0;
        r16 = r6;
        goto L_0x04a4;
    L_0x02c4:
        r0 = move-exception;
        r16 = r6;
        r6 = r0;
        goto L_0x02e6;
    L_0x02c9:
        r6 = 0;
        r16 = 0;
    L_0x02cc:
        if (r16 == 0) goto L_0x02f5;
    L_0x02ce:
        r16.close();	 Catch:{ IOException -> 0x02d2 }
        goto L_0x02f5;
    L_0x02d2:
        r0 = move-exception;
        r10 = r0;
        r10.printStackTrace();	 Catch:{ Exception -> 0x04ee }
        goto L_0x02f5;
    L_0x02d8:
        r0 = move-exception;
        r6 = r0;
        goto L_0x02e4;
    L_0x02db:
        r0 = move-exception;
        r3 = r0;
        r16 = 0;
        goto L_0x04a4;
    L_0x02e1:
        r0 = move-exception;
        r6 = r0;
        r9 = 0;
    L_0x02e4:
        r16 = 0;
    L_0x02e6:
        r6.printStackTrace();	 Catch:{ all -> 0x04a2 }
        if (r16 == 0) goto L_0x02f4;
    L_0x02eb:
        r16.close();	 Catch:{ IOException -> 0x02ef }
        goto L_0x02f4;
    L_0x02ef:
        r0 = move-exception;
        r6 = r0;
        r6.printStackTrace();	 Catch:{ Exception -> 0x04ee }
    L_0x02f4:
        r6 = 1;
    L_0x02f5:
        if (r6 == 0) goto L_0x03a9;
    L_0x02f7:
        r10 = r7.listFiles();	 Catch:{ Exception -> 0x04ee }
        r11 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x04ee }
        r14 = -552; // 0xfffffffffffffdd8 float:NaN double:NaN;
        r11.setInstallInterruptCode(r14);	 Catch:{ Exception -> 0x04ee }
        r11 = 0;
    L_0x0305:
        r14 = r10.length;	 Catch:{ Exception -> 0x04ee }
        if (r11 >= r14) goto L_0x03a9;
    L_0x0308:
        r14 = r10[r11];	 Catch:{ Exception -> 0x04ee }
        r15 = r14.getName();	 Catch:{ Exception -> 0x04ee }
        r15 = r5.equals(r15);	 Catch:{ Exception -> 0x04ee }
        if (r15 != 0) goto L_0x03a4;
    L_0x0314:
        r15 = r14.getName();	 Catch:{ Exception -> 0x04ee }
        r12 = ".dex";
        r12 = r15.endsWith(r12);	 Catch:{ Exception -> 0x04ee }
        if (r12 != 0) goto L_0x03a4;
    L_0x0320:
        r12 = "tbs.conf";
        r15 = r14.getName();	 Catch:{ Exception -> 0x04ee }
        r12 = r12.equals(r15);	 Catch:{ Exception -> 0x04ee }
        if (r12 != 0) goto L_0x03a4;
    L_0x032c:
        r12 = r14.isDirectory();	 Catch:{ Exception -> 0x04ee }
        if (r12 != 0) goto L_0x03a4;
    L_0x0332:
        r12 = r14.getName();	 Catch:{ Exception -> 0x04ee }
        r15 = ".prof";
        r12 = r12.endsWith(r15);	 Catch:{ Exception -> 0x04ee }
        if (r12 == 0) goto L_0x033f;
    L_0x033e:
        goto L_0x03a4;
    L_0x033f:
        r12 = com.tencent.smtt.utils.a.a(r14);	 Catch:{ Exception -> 0x04ee }
        r15 = r14.getName();	 Catch:{ Exception -> 0x04ee }
        r15 = r9.getProperty(r15, r4);	 Catch:{ Exception -> 0x04ee }
        r16 = r15.equals(r4);	 Catch:{ Exception -> 0x04ee }
        if (r16 != 0) goto L_0x0375;
    L_0x0351:
        r16 = r12.equals(r15);	 Catch:{ Exception -> 0x04ee }
        if (r16 == 0) goto L_0x0375;
    L_0x0357:
        r12 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x04ee }
        r12.<init>();	 Catch:{ Exception -> 0x04ee }
        r15 = "md5_check_success for (";
        r12.append(r15);	 Catch:{ Exception -> 0x04ee }
        r14 = r14.getName();	 Catch:{ Exception -> 0x04ee }
        r12.append(r14);	 Catch:{ Exception -> 0x04ee }
        r14 = ")";
        r12.append(r14);	 Catch:{ Exception -> 0x04ee }
        r12 = r12.toString();	 Catch:{ Exception -> 0x04ee }
        com.tencent.smtt.utils.TbsLog.i(r8, r12);	 Catch:{ Exception -> 0x04ee }
        goto L_0x03a4;
    L_0x0375:
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x04ee }
        r4.<init>();	 Catch:{ Exception -> 0x04ee }
        r5 = "md5_check_failure for (";
        r4.append(r5);	 Catch:{ Exception -> 0x04ee }
        r5 = r14.getName();	 Catch:{ Exception -> 0x04ee }
        r4.append(r5);	 Catch:{ Exception -> 0x04ee }
        r5 = ")";
        r4.append(r5);	 Catch:{ Exception -> 0x04ee }
        r5 = " targetMd5:";
        r4.append(r5);	 Catch:{ Exception -> 0x04ee }
        r4.append(r15);	 Catch:{ Exception -> 0x04ee }
        r5 = ", realMd5:";
        r4.append(r5);	 Catch:{ Exception -> 0x04ee }
        r4.append(r12);	 Catch:{ Exception -> 0x04ee }
        r4 = r4.toString();	 Catch:{ Exception -> 0x04ee }
        com.tencent.smtt.utils.TbsLog.e(r8, r4);	 Catch:{ Exception -> 0x04ee }
        r4 = 0;
        goto L_0x03aa;
    L_0x03a4:
        r11 = r11 + 1;
        r12 = 1;
        goto L_0x0305;
    L_0x03a9:
        r4 = 1;
    L_0x03aa:
        r5 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x04ee }
        r5.<init>();	 Catch:{ Exception -> 0x04ee }
        r9 = "copyTbsCoreInThread - md5_check_success:";
        r5.append(r9);	 Catch:{ Exception -> 0x04ee }
        r5.append(r4);	 Catch:{ Exception -> 0x04ee }
        r5 = r5.toString();	 Catch:{ Exception -> 0x04ee }
        com.tencent.smtt.utils.TbsLog.i(r8, r5);	 Catch:{ Exception -> 0x04ee }
        if (r6 == 0) goto L_0x03ed;
    L_0x03c0:
        if (r4 != 0) goto L_0x03ed;
    L_0x03c2:
        r3 = "copyTbsCoreInThread - md5 incorrect -> delete destTmpDir!";
        com.tencent.smtt.utils.TbsLog.e(r8, r3);	 Catch:{ Exception -> 0x04ee }
        r3 = 1;
        com.tencent.smtt.utils.FileUtil.a(r7, r3);	 Catch:{ Exception -> 0x04ee }
        r3 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r23);	 Catch:{ Exception -> 0x04ee }
        r4 = "TbsCopy-Verify md5 fail after copying tbs core!";
        r5 = 213; // 0xd5 float:2.98E-43 double:1.05E-321;
        r3.setInstallErrorCode(r5, r4);	 Catch:{ Exception -> 0x04ee }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x04ee }
        r4 = -532; // 0xfffffffffffffdec float:NaN double:NaN;
        r3.setInstallInterruptCode(r4);	 Catch:{ Exception -> 0x04ee }
        r2 = i;
        r2.unlock();
        r2 = j;
        r2.unlock();
        r21.b();
        return;
    L_0x03ed:
        r4 = "TbsInstaller-copyTbsCoreInThread success!";
        com.tencent.smtt.utils.TbsLog.i(r8, r4);	 Catch:{ Exception -> 0x04ee }
        r4 = 1;
        r1.g(r2, r4);	 Catch:{ Exception -> 0x04ee }
        r4 = com.tencent.smtt.sdk.l.b(r22);	 Catch:{ Exception -> 0x04ee }
        if (r4 == 0) goto L_0x0419;
    L_0x03fc:
        r5 = r4.exists();	 Catch:{ Exception -> 0x04ee }
        if (r5 == 0) goto L_0x0419;
    L_0x0402:
        r5 = new java.io.File;	 Catch:{ Exception -> 0x04ee }
        r6 = com.tencent.smtt.sdk.TbsDownloader.getOverSea(r23);	 Catch:{ Exception -> 0x04ee }
        if (r6 == 0) goto L_0x040d;
    L_0x040a:
        r6 = "x5.oversea.tbs.org";
        goto L_0x0413;
    L_0x040d:
        r6 = 0;
        r9 = com.tencent.smtt.sdk.TbsDownloader.getBackupFileName(r6);	 Catch:{ Exception -> 0x04ee }
        r6 = r9;
    L_0x0413:
        r5.<init>(r4, r6);	 Catch:{ Exception -> 0x04ee }
        com.tencent.smtt.sdk.l.a(r5, r2);	 Catch:{ Exception -> 0x04ee }
    L_0x0419:
        r4 = com.tencent.smtt.sdk.m.a(r23);	 Catch:{ Exception -> 0x04ee }
        r5 = 1;
        r4.a(r3, r5);	 Catch:{ Exception -> 0x04ee }
        r4 = r1.k;	 Catch:{ Exception -> 0x04ee }
        if (r4 == 0) goto L_0x0431;
    L_0x0425:
        r4 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r23);	 Catch:{ Exception -> 0x04ee }
        r5 = "continueInstallWithout core success";
        r6 = 220; // 0xdc float:3.08E-43 double:1.087E-321;
    L_0x042d:
        r4.setInstallErrorCode(r6, r5);	 Catch:{ Exception -> 0x04ee }
        goto L_0x043a;
    L_0x0431:
        r4 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r23);	 Catch:{ Exception -> 0x04ee }
        r5 = "success";
        r6 = 220; // 0xdc float:3.08E-43 double:1.087E-321;
        goto L_0x042d;
    L_0x043a:
        r4 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x04ee }
        r5 = -533; // 0xfffffffffffffdeb float:NaN double:NaN;
        r4.setInstallInterruptCode(r5);	 Catch:{ Exception -> 0x04ee }
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x04ee }
        r4.<init>();	 Catch:{ Exception -> 0x04ee }
        r5 = "TbsInstaller-copyTbsCoreInThread success -- version:";
        r4.append(r5);	 Catch:{ Exception -> 0x04ee }
        r4.append(r3);	 Catch:{ Exception -> 0x04ee }
        r4 = r4.toString();	 Catch:{ Exception -> 0x04ee }
        com.tencent.smtt.utils.TbsLog.i(r8, r4);	 Catch:{ Exception -> 0x04ee }
        r4 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x04ee }
        r5 = 11;
        if (r4 < r5) goto L_0x0466;
    L_0x045d:
        r5 = r13;
        r4 = 4;
        r4 = r2.getSharedPreferences(r5, r4);	 Catch:{ Exception -> 0x04ee }
        r5 = r4;
        r4 = 0;
        goto L_0x046c;
    L_0x0466:
        r5 = r13;
        r4 = 0;
        r5 = r2.getSharedPreferences(r5, r4);	 Catch:{ Exception -> 0x04ee }
    L_0x046c:
        r5 = r5.edit();	 Catch:{ all -> 0x0483 }
        r6 = "tbs_preload_x5_counter";
        r5.putInt(r6, r4);	 Catch:{ all -> 0x0483 }
        r6 = "tbs_preload_x5_recorder";
        r5.putInt(r6, r4);	 Catch:{ all -> 0x0483 }
        r4 = "tbs_preload_x5_version";
        r5.putInt(r4, r3);	 Catch:{ all -> 0x0483 }
        r5.commit();	 Catch:{ all -> 0x0483 }
        goto L_0x049d;
    L_0x0483:
        r0 = move-exception;
        r3 = r0;
        r4 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x04ee }
        r4.<init>();	 Catch:{ Exception -> 0x04ee }
        r5 = "Init tbs_preload_x5_counter#2 exception:";
        r4.append(r5);	 Catch:{ Exception -> 0x04ee }
        r3 = android.util.Log.getStackTraceString(r3);	 Catch:{ Exception -> 0x04ee }
        r4.append(r3);	 Catch:{ Exception -> 0x04ee }
        r3 = r4.toString();	 Catch:{ Exception -> 0x04ee }
        com.tencent.smtt.utils.TbsLog.e(r8, r3);	 Catch:{ Exception -> 0x04ee }
    L_0x049d:
        com.tencent.smtt.utils.p.a(r23);	 Catch:{ Exception -> 0x04ee }
        goto L_0x0557;
    L_0x04a2:
        r0 = move-exception;
        r3 = r0;
    L_0x04a4:
        if (r16 == 0) goto L_0x04af;
    L_0x04a6:
        r16.close();	 Catch:{ IOException -> 0x04aa }
        goto L_0x04af;
    L_0x04aa:
        r0 = move-exception;
        r4 = r0;
        r4.printStackTrace();	 Catch:{ Exception -> 0x04ee }
    L_0x04af:
        throw r3;	 Catch:{ Exception -> 0x04ee }
    L_0x04b0:
        r4 = "TbsInstaller-copyTbsCoreInThread fail!";
        com.tencent.smtt.utils.TbsLog.i(r8, r4);	 Catch:{ Exception -> 0x04ee }
        r4 = com.tencent.smtt.sdk.m.a(r23);	 Catch:{ Exception -> 0x04ee }
        r5 = 2;
        r4.a(r3, r5);	 Catch:{ Exception -> 0x04ee }
        r3 = 0;
        com.tencent.smtt.utils.FileUtil.a(r7, r3);	 Catch:{ Exception -> 0x04ee }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x04ee }
        r4 = -534; // 0xfffffffffffffdea float:NaN double:NaN;
        r3.setInstallInterruptCode(r4);	 Catch:{ Exception -> 0x04ee }
        r3 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r23);	 Catch:{ Exception -> 0x04ee }
        r4 = 212; // 0xd4 float:2.97E-43 double:1.047E-321;
        r5 = "copy fail!";
        r3.setInstallErrorCode(r4, r5);	 Catch:{ Exception -> 0x04ee }
        goto L_0x0557;
    L_0x04d7:
        if (r6 != 0) goto L_0x04f1;
    L_0x04d9:
        r3 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r23);	 Catch:{ Exception -> 0x04ee }
        r4 = "src-dir is null when copying tbs core!";
        r5 = 213; // 0xd5 float:2.98E-43 double:1.05E-321;
        r3.setInstallErrorCode(r5, r4);	 Catch:{ Exception -> 0x04ee }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x04ee }
        r4 = -535; // 0xfffffffffffffde9 float:NaN double:NaN;
        r3.setInstallInterruptCode(r4);	 Catch:{ Exception -> 0x04ee }
        goto L_0x04f1;
    L_0x04ee:
        r0 = move-exception;
        r3 = r0;
        goto L_0x050e;
    L_0x04f1:
        if (r7 != 0) goto L_0x0557;
    L_0x04f3:
        r3 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r23);	 Catch:{ Exception -> 0x04ee }
        r4 = 214; // 0xd6 float:3.0E-43 double:1.057E-321;
        r5 = "dst-dir is null when copying tbs core!";
        r3.setInstallErrorCode(r4, r5);	 Catch:{ Exception -> 0x04ee }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ Exception -> 0x04ee }
        r4 = -536; // 0xfffffffffffffde8 float:NaN double:NaN;
        r3.setInstallInterruptCode(r4);	 Catch:{ Exception -> 0x04ee }
        goto L_0x0557;
    L_0x0508:
        r0 = move-exception;
        r2 = r0;
        goto L_0x0565;
    L_0x050b:
        r0 = move-exception;
        r3 = r0;
        r7 = 0;
    L_0x050e:
        r4 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r23);	 Catch:{ all -> 0x0508 }
        r5 = 215; // 0xd7 float:3.01E-43 double:1.06E-321;
        r3 = r3.toString();	 Catch:{ all -> 0x0508 }
        r4.setInstallErrorCode(r5, r3);	 Catch:{ all -> 0x0508 }
        r3 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);	 Catch:{ all -> 0x0508 }
        r4 = -537; // 0xfffffffffffffde7 float:NaN double:NaN;
        r3.setInstallInterruptCode(r4);	 Catch:{ all -> 0x0508 }
        r3 = 0;
        com.tencent.smtt.utils.FileUtil.a(r7, r3);	 Catch:{ Exception -> 0x0531 }
        r2 = com.tencent.smtt.sdk.m.a(r23);	 Catch:{ Exception -> 0x0531 }
        r4 = -1;
        r2.a(r3, r4);	 Catch:{ Exception -> 0x0531 }
        goto L_0x0557;
    L_0x0531:
        r0 = move-exception;
        r2 = r0;
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0508 }
        r3.<init>();	 Catch:{ all -> 0x0508 }
        r4 = "[TbsInstaller-copyTbsCoreInThread] delete dstTmpDir throws exception:";
        r3.append(r4);	 Catch:{ all -> 0x0508 }
        r4 = r2.getMessage();	 Catch:{ all -> 0x0508 }
        r3.append(r4);	 Catch:{ all -> 0x0508 }
        r4 = ",";
        r3.append(r4);	 Catch:{ all -> 0x0508 }
        r2 = r2.getCause();	 Catch:{ all -> 0x0508 }
        r3.append(r2);	 Catch:{ all -> 0x0508 }
        r2 = r3.toString();	 Catch:{ all -> 0x0508 }
        com.tencent.smtt.utils.TbsLog.e(r8, r2);	 Catch:{ all -> 0x0508 }
    L_0x0557:
        r2 = i;
        r2.unlock();
        r2 = j;
        r2.unlock();
        r21.b();
        goto L_0x057f;
    L_0x0565:
        r3 = i;
        r3.unlock();
        r3 = j;
        r3.unlock();
        r21.b();
        throw r2;
    L_0x0573:
        r21.b();
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r22);
        r3 = -538; // 0xfffffffffffffde6 float:NaN double:NaN;
        r2.setInstallInterruptCode(r3);
    L_0x057f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.a(android.content.Context, android.content.Context, int):void");
    }

    private boolean a(Context context, File file) {
        return a(context, file, false);
    }

    private boolean a(android.content.Context r1, java.io.File r2, boolean r3) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.o.a(android.content.Context, java.io.File, boolean):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = r16;
        r2 = r17;
        r3 = "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:";
        r4 = "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:";
        r5 = "TbsInstaller-unzipTbs done";
        r6 = "TbsInstaller";
        r0 = "TbsInstaller-unzipTbs start";
        com.tencent.smtt.utils.TbsLog.i(r6, r0);
        r0 = com.tencent.smtt.utils.FileUtil.c(r18);
        r7 = 0;
        if (r0 != 0) goto L_0x002d;
        r0 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r17);
        r3 = 204; // 0xcc float:2.86E-43 double:1.01E-321;
        r4 = "apk is invalid!";
        r0.setInstallErrorCode(r3, r4);
        r0 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r17);
        r2 = -520; // 0xfffffffffffffdf8 float:NaN double:NaN;
        r0.setInstallInterruptCode(r2);
        return r7;
        r0 = com.tencent.smtt.sdk.QbSdk.getTbsFolderDir(r17);
        if (r19 == 0) goto L_0x003b;
        r8 = new java.io.File;
        r9 = "core_share_decouple";
        r8.<init>(r0, r9);
        goto L_0x0042;
        r8 = new java.io.File;
        r9 = "core_unzip_tmp";
        r8.<init>(r0, r9);
        r0 = r8.exists();
        if (r0 == 0) goto L_0x006b;
        r0 = com.tencent.smtt.sdk.TbsDownloader.a(r17);
        if (r0 != 0) goto L_0x006b;
        com.tencent.smtt.utils.FileUtil.b(r8);
        goto L_0x006b;
    L_0x0052:
        r0 = move-exception;
        r8 = new java.lang.StringBuilder;
        r8.<init>();
        r9 = "TbsInstaller-unzipTbs -- delete unzip folder if exists exception";
        r8.append(r9);
        r0 = android.util.Log.getStackTraceString(r0);
        r8.append(r0);
        r0 = r8.toString();
        com.tencent.smtt.utils.TbsLog.e(r6, r0);
        if (r19 == 0) goto L_0x0073;
        r0 = 2;
        r0 = r1.f(r2, r0);
        goto L_0x0077;
        r0 = r1.f(r2, r7);
        r8 = r0;
        if (r8 != 0) goto L_0x008c;
        r0 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r17);
        r3 = 205; // 0xcd float:2.87E-43 double:1.013E-321;
        r4 = "tmp unzip dir is null!";
        r0.setInstallErrorCode(r3, r4);
        r0 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r17);
        r2 = -521; // 0xfffffffffffffdf7 float:NaN double:NaN;
        goto L_0x0029;
        r9 = -523; // 0xfffffffffffffdf5 float:NaN double:NaN;
        r10 = 1;
        com.tencent.smtt.utils.FileUtil.a(r8);
        if (r19 == 0) goto L_0x0097;
        com.tencent.smtt.utils.FileUtil.a(r8, r10);
        r11 = r18;
        r0 = com.tencent.smtt.utils.FileUtil.a(r11, r8);
        if (r0 == 0) goto L_0x00a3;
        r0 = r1.a(r8, r2);
        if (r19 == 0) goto L_0x00d6;
        r11 = r8.list();
        r12 = 0;
        r13 = r11.length;
        if (r12 >= r13) goto L_0x00c6;
        r13 = new java.io.File;
        r14 = r11[r12];
        r13.<init>(r8, r14);
        r14 = r13.getName();
        r15 = ".dex";
        r14 = r14.endsWith(r15);
        if (r14 == 0) goto L_0x00c3;
        r13.delete();
        r12 = r12 + 1;
        goto L_0x00aa;
        r11 = s(r17);
        r12 = new java.io.File;
        r13 = "x5.tbs";
        r12.<init>(r11, r13);
        r12.delete();
        goto L_0x00d6;
        if (r0 != 0) goto L_0x00fd;
        com.tencent.smtt.utils.FileUtil.b(r8);
        r11 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r17);
        r12 = -522; // 0xfffffffffffffdf6 float:NaN double:NaN;
        r11.setInstallInterruptCode(r12);
        r11 = new java.lang.StringBuilder;
        r11.<init>();
        r12 = "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#1! exist:";
        r11.append(r12);
        r12 = r8.exists();
        r11.append(r12);
        r11 = r11.toString();
        com.tencent.smtt.utils.TbsLog.e(r6, r11);
        goto L_0x010f;
        r1.g(r2, r10);
        if (r19 == 0) goto L_0x010f;
        r11 = r16.p(r17);
        com.tencent.smtt.utils.FileUtil.a(r11, r10);
        r8.renameTo(r11);
        com.tencent.smtt.sdk.TbsShareManager.b(r17);
        com.tencent.smtt.utils.TbsLog.i(r6, r5);
        return r0;
        r0 = move-exception;
        goto L_0x01be;
    L_0x0116:
        r0 = move-exception;
        r11 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r17);
        r11.setInstallInterruptCode(r9);
        r2 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r17);
        r9 = 207; // 0xcf float:2.9E-43 double:1.023E-321;
        r2.setInstallErrorCode(r9, r0);
        if (r8 == 0) goto L_0x0130;
        r0 = r8.exists();
        if (r0 == 0) goto L_0x0130;
        goto L_0x0131;
        r10 = 0;
        if (r10 == 0) goto L_0x0166;
        if (r8 == 0) goto L_0x0166;
        com.tencent.smtt.utils.FileUtil.b(r8);
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r3);
        r2 = r8.exists();
        r0.append(r2);
        r0 = r0.toString();
        com.tencent.smtt.utils.TbsLog.e(r6, r0);
        goto L_0x0166;
        r0 = move-exception;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r4);
        r0 = android.util.Log.getStackTraceString(r0);
        r2.append(r0);
        r0 = r2.toString();
        com.tencent.smtt.utils.TbsLog.e(r6, r0);
        com.tencent.smtt.utils.TbsLog.i(r6, r5);
        return r7;
    L_0x016a:
        r0 = move-exception;
        r11 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r17);
        r11.setInstallInterruptCode(r9);
        r2 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r17);
        r9 = 206; // 0xce float:2.89E-43 double:1.02E-321;
        r2.setInstallErrorCode(r9, r0);
        if (r8 == 0) goto L_0x0184;
        r0 = r8.exists();
        if (r0 == 0) goto L_0x0184;
        goto L_0x0185;
        r10 = 0;
        if (r10 == 0) goto L_0x01ba;
        if (r8 == 0) goto L_0x01ba;
        com.tencent.smtt.utils.FileUtil.b(r8);
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r3);
        r2 = r8.exists();
        r0.append(r2);
        r0 = r0.toString();
        com.tencent.smtt.utils.TbsLog.e(r6, r0);
        goto L_0x01ba;
        r0 = move-exception;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r4);
        r0 = android.util.Log.getStackTraceString(r0);
        r2.append(r0);
        r0 = r2.toString();
        com.tencent.smtt.utils.TbsLog.e(r6, r0);
        com.tencent.smtt.utils.TbsLog.i(r6, r5);
        return r7;
        com.tencent.smtt.utils.TbsLog.i(r6, r5);
        goto L_0x01c3;
        throw r0;
        goto L_0x01c2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.a(android.content.Context, java.io.File, boolean):boolean");
    }

    static boolean a(Context context, String str) {
        String str2;
        File file = new File(QbSdk.getTbsFolderDir(context), str);
        String str3 = "TbsInstaller";
        if (!file.exists()) {
            str2 = "TbsInstaller-isPrepareTbsCore, #1";
        } else if (new File(file, "tbs.conf").exists()) {
            TbsLog.i(str3, "TbsInstaller-isPrepareTbsCore, #3");
            return true;
        } else {
            str2 = "TbsInstaller-isPrepareTbsCore, #2";
        }
        TbsLog.i(str3, str2);
        return false;
    }

    private boolean a(File file, Context context) {
        Properties properties;
        boolean z;
        Exception exception;
        StringBuilder stringBuilder;
        File[] listFiles;
        String a;
        String str;
        String property;
        String str2;
        StringBuilder stringBuilder2;
        boolean z2;
        Throwable th;
        String str3 = "1";
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("finalCheckForTbsCoreValidity - ");
        stringBuilder3.append(file);
        stringBuilder3.append(", ");
        stringBuilder3.append(context);
        String stringBuilder4 = stringBuilder3.toString();
        String str4 = "TbsInstaller";
        TbsLog.i(str4, stringBuilder4);
        BufferedInputStream bufferedInputStream = null;
        try {
            File file2 = new File(file, str3);
            properties = new Properties();
            try {
                if (file2.exists()) {
                    InputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2));
                    try {
                        properties.load(bufferedInputStream2);
                        bufferedInputStream = bufferedInputStream2;
                        z = true;
                    } catch (Exception e) {
                        InputStream inputStream = bufferedInputStream2;
                        exception = e;
                        bufferedInputStream = inputStream;
                        try {
                            exception.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            z = true;
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("finalCheckForTbsCoreValidity - need_check:");
                            stringBuilder.append(z);
                            TbsLog.i(str4, stringBuilder.toString());
                            if (z) {
                                listFiles = file.listFiles();
                                for (File file3 : listFiles) {
                                    if (!file3.getName().endsWith(".prof")) {
                                        a = a.a(file3);
                                        str = "";
                                        property = properties.getProperty(file3.getName(), str);
                                        str2 = ")";
                                        if (property.equals(str)) {
                                        }
                                        stringBuilder2 = new StringBuilder();
                                        stringBuilder2.append("md5_check_failure for (");
                                        stringBuilder2.append(file3.getName());
                                        stringBuilder2.append(str2);
                                        stringBuilder2.append(" targetMd5:");
                                        stringBuilder2.append(property);
                                        stringBuilder2.append(", realMd5:");
                                        stringBuilder2.append(a);
                                        TbsLog.e(str4, stringBuilder2.toString());
                                        z2 = false;
                                        break;
                                    }
                                }
                            }
                            z2 = true;
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("finalCheckForTbsCoreValidity - md5_check_success:");
                            stringBuilder.append(z2);
                            TbsLog.i(str4, stringBuilder.toString());
                            if (z) {
                            }
                            TbsLog.i(str4, "finalCheckForTbsCoreValidity success!");
                            return true;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e22) {
                                    e22.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        throw th;
                    }
                }
                z = false;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e222) {
                        e222.printStackTrace();
                    }
                }
            } catch (Exception e3) {
                exception = e3;
                exception.printStackTrace();
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                z = true;
                stringBuilder = new StringBuilder();
                stringBuilder.append("finalCheckForTbsCoreValidity - need_check:");
                stringBuilder.append(z);
                TbsLog.i(str4, stringBuilder.toString());
                if (z) {
                    listFiles = file.listFiles();
                    for (File file32 : listFiles) {
                        if (!file32.getName().endsWith(".prof")) {
                            a = a.a(file32);
                            str = "";
                            property = properties.getProperty(file32.getName(), str);
                            str2 = ")";
                            if (property.equals(str)) {
                            }
                            stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("md5_check_failure for (");
                            stringBuilder2.append(file32.getName());
                            stringBuilder2.append(str2);
                            stringBuilder2.append(" targetMd5:");
                            stringBuilder2.append(property);
                            stringBuilder2.append(", realMd5:");
                            stringBuilder2.append(a);
                            TbsLog.e(str4, stringBuilder2.toString());
                            z2 = false;
                            break;
                        }
                    }
                }
                z2 = true;
                stringBuilder = new StringBuilder();
                stringBuilder.append("finalCheckForTbsCoreValidity - md5_check_success:");
                stringBuilder.append(z2);
                TbsLog.i(str4, stringBuilder.toString());
                if (z) {
                }
                TbsLog.i(str4, "finalCheckForTbsCoreValidity success!");
                return true;
            }
        } catch (Exception e4) {
            exception = e4;
            properties = null;
            exception.printStackTrace();
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
            z = true;
            stringBuilder = new StringBuilder();
            stringBuilder.append("finalCheckForTbsCoreValidity - need_check:");
            stringBuilder.append(z);
            TbsLog.i(str4, stringBuilder.toString());
            if (z) {
                listFiles = file.listFiles();
                for (File file322 : listFiles) {
                    if (!file322.getName().endsWith(".prof")) {
                        a = a.a(file322);
                        str = "";
                        property = properties.getProperty(file322.getName(), str);
                        str2 = ")";
                        if (property.equals(str)) {
                        }
                        stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("md5_check_failure for (");
                        stringBuilder2.append(file322.getName());
                        stringBuilder2.append(str2);
                        stringBuilder2.append(" targetMd5:");
                        stringBuilder2.append(property);
                        stringBuilder2.append(", realMd5:");
                        stringBuilder2.append(a);
                        TbsLog.e(str4, stringBuilder2.toString());
                        z2 = false;
                        break;
                    }
                }
            }
            z2 = true;
            stringBuilder = new StringBuilder();
            stringBuilder.append("finalCheckForTbsCoreValidity - md5_check_success:");
            stringBuilder.append(z2);
            TbsLog.i(str4, stringBuilder.toString());
            if (z) {
            }
            TbsLog.i(str4, "finalCheckForTbsCoreValidity success!");
            return true;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append("finalCheckForTbsCoreValidity - need_check:");
        stringBuilder.append(z);
        TbsLog.i(str4, stringBuilder.toString());
        if (z) {
            listFiles = file.listFiles();
            for (File file3222 : listFiles) {
                if (!(str3.equals(file3222.getName()) || file3222.getName().endsWith(ShareConstants.DEX_SUFFIX))) {
                    if (!("tbs.conf".equals(file3222.getName()) || file3222.isDirectory())) {
                        if (!file3222.getName().endsWith(".prof")) {
                            a = a.a(file3222);
                            str = "";
                            property = properties.getProperty(file3222.getName(), str);
                            str2 = ")";
                            if (property.equals(str) || !property.equals(a)) {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("md5_check_failure for (");
                                stringBuilder2.append(file3222.getName());
                                stringBuilder2.append(str2);
                                stringBuilder2.append(" targetMd5:");
                                stringBuilder2.append(property);
                                stringBuilder2.append(", realMd5:");
                                stringBuilder2.append(a);
                                TbsLog.e(str4, stringBuilder2.toString());
                                z2 = false;
                                break;
                            }
                            StringBuilder stringBuilder5 = new StringBuilder();
                            stringBuilder5.append("md5_check_success for (");
                            stringBuilder5.append(file3222.getName());
                            stringBuilder5.append(str2);
                            TbsLog.i(str4, stringBuilder5.toString());
                        }
                    }
                }
            }
        }
        z2 = true;
        stringBuilder = new StringBuilder();
        stringBuilder.append("finalCheckForTbsCoreValidity - md5_check_success:");
        stringBuilder.append(z2);
        TbsLog.i(str4, stringBuilder.toString());
        if (z || z2) {
            TbsLog.i(str4, "finalCheckForTbsCoreValidity success!");
            return true;
        }
        TbsLog.e(str4, "finalCheckForTbsCoreValidity - Verify failed after unzipping!");
        return false;
    }

    @TargetApi(11)
    private void b(Context context, String str, int i) {
        Throwable th;
        Throwable th2;
        Object obj;
        o oVar = this;
        Context context2 = context;
        String str2 = str;
        int i2 = i;
        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-501);
        boolean c = c(context);
        boolean z = true;
        Boolean valueOf = Boolean.valueOf(true);
        String str3 = "TbsInstaller";
        if (c) {
            TbsLog.i(str3, "isTbsLocalInstalled --> no installation!", true);
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-502);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-installTbsCoreInThread tbsApkPath=");
        stringBuilder.append(str2);
        TbsLog.i(str3, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-installTbsCoreInThread tbsCoreTargetVer=");
        stringBuilder.append(i2);
        TbsLog.i(str3, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-continueInstallTbsCore currentProcessName=");
        stringBuilder.append(context.getApplicationInfo().processName);
        TbsLog.i(str3, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-installTbsCoreInThread currentProcessId=");
        stringBuilder.append(Process.myPid());
        TbsLog.i(str3, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-installTbsCoreInThread currentThreadName=");
        stringBuilder.append(Thread.currentThread().getName());
        TbsLog.i(str3, stringBuilder.toString());
        String str4 = "tbs_preloadx5_check_cfg_file";
        if ((VERSION.SDK_INT >= 11 ? context2.getSharedPreferences(str4, 4) : context2.getSharedPreferences(str4, 0)).getInt("tbs_precheck_disable_version", -1) == i2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("TbsInstaller-installTbsCoreInThread -- version:");
            stringBuilder.append(i2);
            stringBuilder.append(" is disabled by preload_x5_check!");
            TbsLog.e(str3, stringBuilder.toString());
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-503);
        } else if (!FileUtil.b(context)) {
            long a = p.a();
            long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-504);
            r0 = TbsLogReport.getInstance(context);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("rom is not enough when installing tbs core! curAvailROM=");
            stringBuilder2.append(a);
            stringBuilder2.append(",minReqRom=");
            stringBuilder2.append(downloadMinFreeSpace);
            r0.setInstallErrorCode((int) ErrorCode.ROM_NOT_ENOUGH, stringBuilder2.toString());
        } else if (t(context)) {
            c = j.tryLock();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("TbsInstaller-installTbsCoreInThread locked =");
            stringBuilder3.append(c);
            TbsLog.i(str3, stringBuilder3.toString());
            if (c) {
                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-507);
                i.lock();
                int c2 = m.a(context).c("copy_core_ver");
                int b = m.a(context).b();
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("TbsInstaller-installTbsCoreInThread tbsCoreCopyVer =");
                stringBuilder4.append(c2);
                TbsLog.i(str3, stringBuilder4.toString());
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("TbsInstaller-installTbsCoreInThread tbsCoreInstallVer =");
                stringBuilder5.append(b);
                TbsLog.i(str3, stringBuilder5.toString());
                stringBuilder5 = new StringBuilder();
                stringBuilder5.append("TbsInstaller-installTbsCoreInThread tbsCoreTargetVer =");
                stringBuilder5.append(i2);
                TbsLog.i(str3, stringBuilder5.toString());
                if ((b > 0 && i2 > b) || (c2 > 0 && i2 > c2)) {
                    try {
                        o(context);
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        obj = null;
                        try {
                            i.unlock();
                            j.unlock();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        try {
                            b();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        if (obj != null) {
                            QbSdk.m.onInstallFinish(ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
                        }
                        throw th2;
                    }
                }
                try {
                    Object obj2;
                    int c3;
                    int i3;
                    int c4 = m.a(context).c();
                    c2 = i(context);
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("TbsInstaller-installTbsCoreInThread installStatus1=");
                    stringBuilder6.append(c4);
                    TbsLog.i(str3, stringBuilder6.toString());
                    stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("TbsInstaller-installTbsCoreInThread tbsCoreInstalledVer=");
                    stringBuilder6.append(c2);
                    TbsLog.i(str3, stringBuilder6.toString());
                    if (c4 >= 0 && c4 < 2) {
                        TbsLog.i(str3, "TbsInstaller-installTbsCoreInThread -- retry.....", true);
                        obj2 = 1;
                    } else if (c4 != 3 || c2 < 0 || (i2 <= c2 && i2 != 88888888)) {
                        obj2 = null;
                    } else {
                        o(context);
                        TbsLog.i(str3, "TbsInstaller-installTbsCoreInThread -- update TBS.....", true);
                        obj2 = null;
                        c4 = -1;
                    }
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-508);
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("TbsInstaller-installTbsCoreInThread installStatus2=");
                    stringBuilder3.append(c4);
                    TbsLog.i(str3, stringBuilder3.toString());
                    String str5 = "apk path is null!";
                    String str6 = "install_apk_path";
                    String str7;
                    if (c4 < 1) {
                        String d;
                        TbsLog.i(str3, "STEP 2/2 begin installation.....", true);
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-509);
                        if (obj2 != null) {
                            int c5 = m.a(context).c("unzip_retry_num");
                            if (c5 > 10) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(201, "exceed unzip retry num!");
                                E(context);
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-510);
                                try {
                                    i.unlock();
                                    j.unlock();
                                } catch (Exception e22) {
                                    e22.printStackTrace();
                                }
                                try {
                                    b();
                                } catch (Exception e222) {
                                    e222.printStackTrace();
                                }
                                return;
                            }
                            m.a(context).b(c5 + 1);
                        }
                        if (str2 == null) {
                            d = m.a(context).d(str6);
                            if (d == null) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(202, str5);
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-511);
                                try {
                                    i.unlock();
                                    j.unlock();
                                } catch (Exception e2222) {
                                    e2222.printStackTrace();
                                }
                                try {
                                    b();
                                } catch (Exception e22222) {
                                    e22222.printStackTrace();
                                }
                                return;
                            }
                        }
                        d = str2;
                        stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("TbsInstaller-installTbsCoreInThread apkPath =");
                        stringBuilder3.append(d);
                        TbsLog.i(str3, stringBuilder3.toString());
                        c3 = c(context2, d);
                        if (c3 == 0) {
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-512);
                            TbsLogReport.getInstance(context).setInstallErrorCode(203, "apk version is 0!");
                            try {
                                i.unlock();
                                j.unlock();
                            } catch (Exception e222222) {
                                e222222.printStackTrace();
                            }
                            try {
                                b();
                            } catch (Exception e2222222) {
                                e2222222.printStackTrace();
                            }
                            return;
                        }
                        m.a(context).a(str6, d);
                        m.a(context).c(c3, 0);
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-548);
                        if (TbsDownloader.a(context)) {
                            if (!a(context2, new File(d), true)) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(207, "unzipTbsApk failed", EventType.TYPE_INSTALL_DECOUPLE);
                                try {
                                    i.unlock();
                                    j.unlock();
                                } catch (Exception e22222222) {
                                    e22222222.printStackTrace();
                                }
                                try {
                                    b();
                                } catch (Exception e222222222) {
                                    e222222222.printStackTrace();
                                }
                                return;
                            }
                        } else if (!a(context2, new File(d))) {
                            TbsLogReport.getInstance(context).setInstallErrorCode(207, "unzipTbsApk failed");
                            try {
                                i.unlock();
                                j.unlock();
                            } catch (Exception e2222222222) {
                                e2222222222.printStackTrace();
                            }
                            try {
                                b();
                            } catch (Exception e22222222222) {
                                e22222222222.printStackTrace();
                            }
                            return;
                        }
                        if (obj2 != null) {
                            int b2 = m.a(context).b("unlzma_status");
                            if (b2 > 5) {
                                TbsLogReport.getInstance(context).setInstallErrorCode((int) ErrorCode.EXCEED_LZMA_RETRY_NUM, "exceed unlzma retry num!");
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-553);
                                E(context);
                                l.c(context);
                                TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsConfigKey.KEY_NEEDDOWNLOAD, valueOf);
                                TbsDownloadConfig.getInstance(context).mSyncMap.put(TbsConfigKey.KEY_FULL_PACKAGE, valueOf);
                                TbsDownloadConfig.getInstance(context).commit();
                                try {
                                    i.unlock();
                                    j.unlock();
                                } catch (Exception e222222222222) {
                                    e222222222222.printStackTrace();
                                }
                                try {
                                    b();
                                } catch (Exception e2222222222222) {
                                    e2222222222222.printStackTrace();
                                }
                                return;
                            }
                            m.a(context).d(b2 + 1);
                        }
                        TbsLog.i(str3, "unlzma begin");
                        i3 = TbsDownloadConfig.getInstance().mPreferences.getInt(TbsConfigKey.KEY_RESPONSECODE, 0);
                        if (i(context) != 0) {
                            Object a2 = QbSdk.a(context2, "can_unlzma", null);
                            boolean booleanValue = (a2 == null || !(a2 instanceof Boolean)) ? false : ((Boolean) a2).booleanValue();
                            if (booleanValue) {
                                TbsLogReport instance;
                                Bundle bundle = new Bundle();
                                bundle.putInt("responseCode", i3);
                                if (TbsDownloader.a(context)) {
                                    str7 = "unzip_temp_path";
                                    d = p(context).getAbsolutePath();
                                } else {
                                    str7 = "unzip_temp_path";
                                    d = f(context2, 0).getAbsolutePath();
                                }
                                bundle.putString(str7, d);
                                Object a3 = QbSdk.a(context2, "unlzma", bundle);
                                if (a3 == null) {
                                    TbsLog.i(str3, "unlzma return null");
                                    instance = TbsLogReport.getInstance(context);
                                    d = "unlzma is null";
                                } else {
                                    if (a3 instanceof Boolean) {
                                        if (((Boolean) a3).booleanValue()) {
                                            TbsLog.i(str3, "unlzma success");
                                        } else {
                                            TbsLog.i(str3, "unlzma return false");
                                            instance = TbsLogReport.getInstance(context);
                                            d = "unlzma return false";
                                        }
                                    } else if (!(a3 instanceof Bundle)) {
                                        if (a3 instanceof Throwable) {
                                            StringBuilder stringBuilder7 = new StringBuilder();
                                            stringBuilder7.append("unlzma failure because Throwable");
                                            stringBuilder7.append(Log.getStackTraceString((Throwable) a3));
                                            TbsLog.i(str3, stringBuilder7.toString());
                                            TbsLogReport.getInstance(context).setInstallErrorCode((int) ErrorCode.UNLZMA_FAIURE, (Throwable) a3);
                                        }
                                        a3 = null;
                                        if (a3 == null) {
                                            try {
                                                i.unlock();
                                                j.unlock();
                                            } catch (Exception e22222222222222) {
                                                e22222222222222.printStackTrace();
                                            }
                                            try {
                                                b();
                                            } catch (Exception e222222222222222) {
                                                e222222222222222.printStackTrace();
                                            }
                                            return;
                                        }
                                    }
                                    a3 = 1;
                                    if (a3 == null) {
                                        i.unlock();
                                        j.unlock();
                                        b();
                                        return;
                                    }
                                }
                                instance.setInstallErrorCode((int) ErrorCode.UNLZMA_FAIURE, d);
                                a3 = null;
                                if (a3 == null) {
                                    i.unlock();
                                    j.unlock();
                                    b();
                                    return;
                                }
                            }
                        }
                        TbsLog.i(str3, "unlzma finished");
                        m.a(context).c(c3, 1);
                        i3 = 2;
                    } else {
                        if (TbsDownloader.a(context)) {
                            if (str2 == null) {
                                str7 = m.a(context).d(str6);
                                if (str7 == null) {
                                    TbsLogReport.getInstance(context).setInstallErrorCode(202, str5);
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-511);
                                    try {
                                        i.unlock();
                                        j.unlock();
                                    } catch (Exception e2222222222222222) {
                                        e2222222222222222.printStackTrace();
                                    }
                                    try {
                                        b();
                                    } catch (Exception e22222222222222222) {
                                        e22222222222222222.printStackTrace();
                                    }
                                    return;
                                }
                            }
                            str7 = str2;
                            a(context2, new File(str7), true);
                        }
                        i3 = 2;
                        c3 = 0;
                    }
                    if (c4 < i3) {
                        if (obj2 != null) {
                            c2 = m.a(context).c("dexopt_retry_num");
                            if (c2 > 10) {
                                TbsLogReport.getInstance(context).setInstallErrorCode(208, "exceed dexopt retry num!");
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-514);
                                E(context);
                                try {
                                    i.unlock();
                                    j.unlock();
                                } catch (Exception e222222222222222222) {
                                    e222222222222222222.printStackTrace();
                                }
                                try {
                                    b();
                                } catch (Exception e2222222222222222222) {
                                    e2222222222222222222.printStackTrace();
                                }
                                return;
                            }
                            m.a(context).a(c2 + 1);
                        }
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-549);
                        if (j(context2, 0)) {
                            SharedPreferences sharedPreferences;
                            int u;
                            m.a(context).c(c3, 2);
                            TbsLog.i(str3, "STEP 2/2 installation completed! you can restart!", true);
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("STEP 2/2 installation completed! you can restart! version:");
                            stringBuilder.append(i2);
                            TbsLog.i(str3, stringBuilder.toString());
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-516);
                            if (VERSION.SDK_INT >= 11) {
                                sharedPreferences = context2.getSharedPreferences(str4, 4);
                                b = 0;
                            } else {
                                b = 0;
                                sharedPreferences = context2.getSharedPreferences(str4, 0);
                            }
                            Editor edit = sharedPreferences.edit();
                            edit.putInt("tbs_preload_x5_counter", b);
                            edit.putInt("tbs_preload_x5_recorder", b);
                            edit.putInt("tbs_preload_x5_version", i2);
                            edit.commit();
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-517);
                            if (i2 == 88888888) {
                                a(i2, str2, context2);
                            }
                            if (oVar.k) {
                                r0 = TbsLogReport.getInstance(context);
                                u = u(context);
                                str2 = "continueInstallWithout core success";
                            } else {
                                r0 = TbsLogReport.getInstance(context);
                                u = u(context);
                                str2 = "success";
                            }
                            r0.setInstallErrorCode(u, str2);
                        } else {
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-515);
                            try {
                                i.unlock();
                                j.unlock();
                            } catch (Exception e22222222222222222222) {
                                e22222222222222222222.printStackTrace();
                            }
                            try {
                                b();
                            } catch (Exception e222222222222222222222) {
                                e222222222222222222222.printStackTrace();
                            }
                            return;
                        }
                    } else if (c4 == 2) {
                        try {
                            QbSdk.m.onInstallFinish(200);
                        } catch (Throwable th4) {
                            th2 = th4;
                            obj = 1;
                            i.unlock();
                            j.unlock();
                            b();
                            if (obj != null) {
                                QbSdk.m.onInstallFinish(ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
                            }
                            throw th2;
                        }
                    } else {
                        z = false;
                    }
                    try {
                        i.unlock();
                        j.unlock();
                    } catch (Exception e2222222222222222222222) {
                        e2222222222222222222222.printStackTrace();
                    }
                    try {
                        b();
                    } catch (Exception e22222222222222222222222) {
                        e22222222222222222222222.printStackTrace();
                    }
                    if (z) {
                        QbSdk.m.onInstallFinish(ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
                    }
                } catch (Throwable th5) {
                    th4 = th5;
                    th2 = th4;
                    obj = null;
                    i.unlock();
                    j.unlock();
                    b();
                    if (obj != null) {
                        QbSdk.m.onInstallFinish(ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK);
                    }
                    throw th2;
                }
            }
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-519);
            b();
        } else {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-505);
        }
    }

    private boolean b(android.content.Context r11, java.io.File r12) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = "TbsInstaller";
        r1 = 0;
        r2 = new com.tencent.smtt.sdk.o$6;	 Catch:{ Exception -> 0x0060 }
        r2.<init>(r10);	 Catch:{ Exception -> 0x0060 }
        r2 = r12.listFiles(r2);	 Catch:{ Exception -> 0x0060 }
        r3 = r2.length;	 Catch:{ Exception -> 0x0060 }
        r4 = android.os.Build.VERSION.SDK_INT;	 Catch:{ Exception -> 0x0060 }
        r5 = 16;	 Catch:{ Exception -> 0x0060 }
        if (r4 >= r5) goto L_0x002a;	 Catch:{ Exception -> 0x0060 }
    L_0x0013:
        r4 = r11.getPackageName();	 Catch:{ Exception -> 0x0060 }
        if (r4 == 0) goto L_0x002a;	 Catch:{ Exception -> 0x0060 }
    L_0x0019:
        r4 = r11.getPackageName();	 Catch:{ Exception -> 0x0060 }
        r5 = "com.tencent.tbs";	 Catch:{ Exception -> 0x0060 }
        r4 = r4.equalsIgnoreCase(r5);	 Catch:{ Exception -> 0x0060 }
        if (r4 == 0) goto L_0x002a;
    L_0x0025:
        r4 = 5000; // 0x1388 float:7.006E-42 double:2.4703E-320;
        java.lang.Thread.sleep(r4);	 Catch:{ Exception -> 0x002a }
    L_0x002a:
        r4 = r11.getClassLoader();	 Catch:{ Exception -> 0x0060 }
        r5 = 0;	 Catch:{ Exception -> 0x0060 }
    L_0x002f:
        if (r5 >= r3) goto L_0x005e;	 Catch:{ Exception -> 0x0060 }
    L_0x0031:
        r6 = new java.lang.StringBuilder;	 Catch:{ Exception -> 0x0060 }
        r6.<init>();	 Catch:{ Exception -> 0x0060 }
        r7 = "jarFile: ";	 Catch:{ Exception -> 0x0060 }
        r6.append(r7);	 Catch:{ Exception -> 0x0060 }
        r7 = r2[r5];	 Catch:{ Exception -> 0x0060 }
        r7 = r7.getAbsolutePath();	 Catch:{ Exception -> 0x0060 }
        r6.append(r7);	 Catch:{ Exception -> 0x0060 }
        r6 = r6.toString();	 Catch:{ Exception -> 0x0060 }
        com.tencent.smtt.utils.TbsLog.i(r0, r6);	 Catch:{ Exception -> 0x0060 }
        r6 = new dalvik.system.DexClassLoader;	 Catch:{ Exception -> 0x0060 }
        r7 = r2[r5];	 Catch:{ Exception -> 0x0060 }
        r7 = r7.getAbsolutePath();	 Catch:{ Exception -> 0x0060 }
        r8 = r12.getAbsolutePath();	 Catch:{ Exception -> 0x0060 }
        r9 = 0;	 Catch:{ Exception -> 0x0060 }
        r6.<init>(r7, r8, r9, r4);	 Catch:{ Exception -> 0x0060 }
        r5 = r5 + 1;
        goto L_0x002f;
    L_0x005e:
        r11 = 1;
        return r11;
    L_0x0060:
        r12 = move-exception;
        r12.printStackTrace();
        r11 = com.tencent.smtt.sdk.TbsLogReport.getInstance(r11);
        r2 = 209; // 0xd1 float:2.93E-43 double:1.033E-321;
        r12 = r12.toString();
        r11.setInstallErrorCode(r2, r12);
        r11 = "TbsInstaller-doTbsDexOpt done";
        com.tencent.smtt.utils.TbsLog.i(r0, r11);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.b(android.content.Context, java.io.File):boolean");
    }

    private int c(Context context, Bundle bundle) {
        String str = "TbsInstaller";
        int i = 1;
        try {
            Bundle a = QbSdk.a(context, bundle);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("tpatch finished,ret is");
            stringBuilder.append(a);
            TbsLog.i(str, stringBuilder.toString());
            int i2 = a.getInt("patch_result");
            String str2 = "new_apk_location";
            TbsLogReport instance;
            if (i2 == 0) {
                String string = bundle.getString(str2);
                int i3 = bundle.getInt("new_core_ver");
                i2 = a(new File(string));
                String str3 = ",patchVersion=";
                String str4 = "version=";
                if (i3 != i2) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("version not equals!!!");
                    stringBuilder2.append(i3);
                    stringBuilder2.append("patchVersion:");
                    stringBuilder2.append(i2);
                    TbsLog.i(str, stringBuilder2.toString());
                    instance = TbsLogReport.getInstance(context);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str4);
                    stringBuilder.append(i3);
                    stringBuilder.append(str3);
                    stringBuilder.append(i2);
                    instance.setInstallErrorCode(240, stringBuilder.toString());
                    return 1;
                }
                File file = new File(bundle.getString("backup_apk"));
                String a2 = b.a(context, true, file);
                if ("3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a".equals(a2)) {
                    int i4;
                    string = "";
                    if (TbsDownloader.a(context)) {
                        TbsLog.i(str, "Tpatch decouple success!");
                        instance = TbsLogReport.getInstance(context);
                        i4 = ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS;
                    } else {
                        TbsLog.i(str, "Tpatch success!");
                        instance = TbsLogReport.getInstance(context);
                        i4 = ErrorCode.TPATCH_INSTALL_SUCCESS;
                    }
                    instance.setInstallErrorCode(i4, string);
                    i = 0;
                } else {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("tpatch sig not equals!!!");
                    stringBuilder3.append(file);
                    stringBuilder3.append("signature:");
                    stringBuilder3.append(a2);
                    TbsLog.i(str, stringBuilder3.toString());
                    instance = TbsLogReport.getInstance(context);
                    stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(str4);
                    stringBuilder3.append(i3);
                    stringBuilder3.append(str3);
                    stringBuilder3.append(i2);
                    instance.setInstallErrorCode((int) ErrorCode.TPATCH_BACKUP_NOT_VALID, stringBuilder3.toString());
                    FileUtil.b(file);
                    return 0;
                }
            }
            Object string2 = bundle.getString(str2);
            if (!TextUtils.isEmpty(string2)) {
                FileUtil.b(new File(string2));
            }
            instance = TbsLogReport.getInstance(context);
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("tpatch fail,patch error_code=");
            stringBuilder4.append(i2);
            instance.setInstallErrorCode(i2, stringBuilder4.toString());
        } catch (Throwable e) {
            e.printStackTrace();
            TbsLogReport instance2 = TbsLogReport.getInstance(context);
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append("patch exception");
            stringBuilder5.append(Log.getStackTraceString(e));
            instance2.setInstallErrorCode((int) ErrorCode.DECOUPLE_TPATCH_FAIL, stringBuilder5.toString());
        }
        return i;
    }

    private boolean c(Context context, File file) {
        try {
            File file2 = new File(file, "tbs_sdk_extension_dex.jar");
            File file3 = new File(file, "tbs_sdk_extension_dex.dex");
            DexClassLoader dexClassLoader = new DexClassLoader(file2.getAbsolutePath(), file.getAbsolutePath(), null, context.getClassLoader());
            Object a = d.a(context, file3.getAbsolutePath());
            if (TextUtils.isEmpty(a)) {
                TbsLogReport.getInstance(context).setInstallErrorCode((int) ErrorCode.DEXOAT_EXCEPTION, "can not find oat command");
                return false;
            }
            for (File file4 : file.listFiles(new FileFilter(this) {
                final /* synthetic */ o a;

                {
                    this.a = r1;
                }

                public boolean accept(File file) {
                    return file.getName().endsWith(ShareConstants.JAR_SUFFIX);
                }
            })) {
                String substring = file4.getName().substring(0, file4.getName().length() - 4);
                String replaceAll = a.replaceAll("tbs_sdk_extension_dex", substring);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("/system/bin/dex2oat ");
                stringBuilder.append(replaceAll);
                stringBuilder.append(" --dex-location=");
                stringBuilder.append(a().q(context));
                stringBuilder.append(File.separator);
                stringBuilder.append(substring);
                stringBuilder.append(ShareConstants.JAR_SUFFIX);
                Runtime.getRuntime().exec(stringBuilder.toString()).waitFor();
            }
            return true;
        } catch (Throwable e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode((int) ErrorCode.DEXOAT_EXCEPTION, e);
            return false;
        }
    }

    private synchronized boolean c(Context context, boolean z) {
        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch");
        boolean z2 = false;
        try {
            if (!t(context)) {
                return false;
            }
            boolean tryLock = i.tryLock();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TbsInstaller-enableTbsCoreFromTpatch Locked =");
            stringBuilder.append(tryLock);
            TbsLog.i("TbsInstaller", stringBuilder.toString());
            if (tryLock) {
                int b = m.a(context).b("tpatch_status");
                int a = a(false, context);
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("TbsInstaller-enableTbsCoreFromTpatch copyStatus =");
                stringBuilder2.append(b);
                TbsLog.i("TbsInstaller", stringBuilder2.toString());
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer =");
                stringBuilder2.append(a);
                TbsLog.i("TbsInstaller", stringBuilder2.toString());
                if (b == 1) {
                    if (a == 0) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer = 0", true);
                    } else if (z) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer != 0", true);
                    }
                    y(context);
                    z2 = true;
                }
                i.unlock();
            }
            b();
        } catch (Throwable th) {
            TbsLogReport.getInstance(context).setInstallErrorCode(215, th.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("TbsInstaller::enableTbsCoreFromTpatch exception:");
            stringBuilder3.append(Log.getStackTraceString(th));
            QbSdk.a(context, stringBuilder3.toString());
        }
        return z2;
    }

    private synchronized boolean d(Context context, boolean z) {
        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy");
        boolean z2 = false;
        try {
            if (!t(context)) {
                return false;
            }
            boolean tryLock = i.tryLock();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TbsInstaller-enableTbsCoreFromCopy Locked =");
            stringBuilder.append(tryLock);
            TbsLog.i("TbsInstaller", stringBuilder.toString());
            if (tryLock) {
                int b = m.a(context).b("copy_status");
                int a = a(false, context);
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("TbsInstaller-enableTbsCoreFromCopy copyStatus =");
                stringBuilder2.append(b);
                TbsLog.i("TbsInstaller", stringBuilder2.toString());
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer =");
                stringBuilder2.append(a);
                TbsLog.i("TbsInstaller", stringBuilder2.toString());
                if (b == 1) {
                    if (a == 0) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer = 0", true);
                    } else if (z) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer != 0", true);
                    }
                    z(context);
                    z2 = true;
                }
                i.unlock();
            }
            b();
        } catch (Throwable th) {
            TbsLogReport.getInstance(context).setInstallErrorCode(215, th.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("TbsInstaller::enableTbsCoreFromCopy exception:");
            stringBuilder3.append(Log.getStackTraceString(th));
            QbSdk.a(context, stringBuilder3.toString());
        }
        return z2;
    }

    private boolean e(android.content.Context r2, java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = 0;
        r2 = r2.getPackageManager();	 Catch:{ NameNotFoundException -> 0x000a }
        r2 = r2.getPackageInfo(r3, r0);	 Catch:{ NameNotFoundException -> 0x000a }
        goto L_0x000b;
    L_0x000a:
        r2 = 0;
    L_0x000b:
        if (r2 == 0) goto L_0x000f;
    L_0x000d:
        r2 = 1;
        return r2;
    L_0x000f:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.e(android.content.Context, java.lang.String):boolean");
    }

    private synchronized boolean e(Context context, boolean z) {
        if (context != null) {
            if (TbsConfig.APP_WX.equals(context.getApplicationContext().getApplicationInfo().packageName)) {
                TbsLogReport.getInstance(context).setInstallErrorCode((int) ErrorCode.INSTALL_FROM_UNZIP, ConstantUtils.PLACEHOLDER_STR_ONE);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-enableTbsCoreFromUnzip canRenameTmpDir =");
        stringBuilder.append(z);
        TbsLog.i("TbsInstaller", stringBuilder.toString());
        TbsLog.i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #1 ");
        boolean z2 = false;
        try {
            if (!t(context)) {
                return false;
            }
            TbsLog.i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #2 ");
            boolean tryLock = i.tryLock();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TbsInstaller-enableTbsCoreFromUnzip locked=");
            stringBuilder2.append(tryLock);
            TbsLog.i("TbsInstaller", stringBuilder2.toString());
            if (tryLock) {
                int c = m.a(context).c();
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("TbsInstaller-enableTbsCoreFromUnzip installStatus=");
                stringBuilder2.append(c);
                TbsLog.i("TbsInstaller", stringBuilder2.toString());
                int a = a(false, context);
                if (c == 2) {
                    TbsLog.i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #4 ");
                    if (a == 0) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer = 0", false);
                    } else if (z) {
                        TbsLog.i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer != 0", false);
                    }
                    x(context);
                    z2 = true;
                }
                i.unlock();
            }
            b();
        } catch (Exception e) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("TbsInstaller::enableTbsCoreFromUnzip Exception: ");
            stringBuilder.append(e);
            QbSdk.a(context, stringBuilder.toString());
            e.printStackTrace();
        } catch (Throwable th) {
            i.unlock();
        }
        return z2;
    }

    private synchronized boolean f(Context context, boolean z) {
        return false;
    }

    private void g(Context context, boolean z) {
        if (context == null) {
            TbsLogReport.getInstance(context).setInstallErrorCode(225, "setTmpFolderCoreToRead context is null");
            return;
        }
        try {
            File file = new File(QbSdk.getTbsFolderDir(context), "tmp_folder_core_to_read.conf");
            if (!z) {
                FileUtil.b(file);
            } else if (!file.exists()) {
                file.createNewFile();
            }
        } catch (Exception e) {
            TbsLogReport instance = TbsLogReport.getInstance(context);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("setTmpFolderCoreToRead Exception message is ");
            stringBuilder.append(e.getMessage());
            stringBuilder.append(" Exception cause is ");
            stringBuilder.append(e.getCause());
            instance.setInstallErrorCode(225, stringBuilder.toString());
        }
    }

    private void h(Context context, int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("proceedTpatchStatus,result=");
        stringBuilder.append(i);
        TbsLog.i("TbsInstaller", stringBuilder.toString());
        if (i == 0) {
            if (TbsDownloader.a(context)) {
                i(context, 6);
            } else {
                g(context, true);
                m.a(context).b(TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0), 1);
            }
        }
        QbSdk.setTBSInstallingStatus(false);
    }

    private void i(Context context, int i) {
        File f = a().f(context, i);
        a().g(context, true);
        File p = p(context);
        FileUtil.a(p, true);
        f.renameTo(p);
        TbsShareManager.b(context);
    }

    private boolean j(Context context, int i) {
        File f;
        Object obj;
        boolean z;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-doTbsDexOpt start - dirMode: ");
        stringBuilder.append(i);
        String str = "TbsInstaller";
        TbsLog.i(str, stringBuilder.toString());
        boolean z2 = false;
        if (i != 0) {
            if (i == 1) {
                f = f(context, 1);
            } else if (i != 2) {
                try {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("doDexoptOrDexoat mode error: ");
                    stringBuilder2.append(i);
                    TbsLog.e(str, stringBuilder2.toString());
                    return false;
                } catch (Exception e) {
                    e.printStackTrace();
                    TbsLogReport.getInstance(context).setInstallErrorCode((int) ErrorCode.DEXOPT_EXCEPTION, e.toString());
                }
            } else {
                f = q(context);
            }
        } else if (TbsDownloader.a(context)) {
            return true;
        } else {
            f = f(context, 0);
        }
        try {
            String property = System.getProperty("java.vm.version");
            if (property != null && property.startsWith("2")) {
                obj = 1;
                Object obj2 = VERSION.SDK_INT != 23 ? 1 : null;
                z = TbsDownloadConfig.getInstance(context).mPreferences.getBoolean(TbsConfigKey.KEY_STOP_PRE_OAT, false);
                if (!(obj == null || obj2 == null || z)) {
                    z2 = true;
                }
                if (!z2 && c(context, f)) {
                    TbsLog.i(str, "doTbsDexOpt -- doDexoatForArtVm");
                    return true;
                } else if (obj == null) {
                    TbsLog.i(str, "doTbsDexOpt -- is ART mode, skip!");
                    TbsLog.i(str, "TbsInstaller-doTbsDexOpt done");
                    return true;
                } else {
                    TbsLog.i(str, "doTbsDexOpt -- doDexoptForDavlikVM");
                    return b(context, f);
                }
            }
        } catch (Throwable th) {
            TbsLogReport.getInstance(context).setInstallErrorCode((int) ErrorCode.DEXOAT_EXCEPTION, th);
        }
        obj = null;
        if (VERSION.SDK_INT != 23) {
        }
        z = TbsDownloadConfig.getInstance(context).mPreferences.getBoolean(TbsConfigKey.KEY_STOP_PRE_OAT, false);
        z2 = true;
        if (!z2) {
        }
        if (obj == null) {
            TbsLog.i(str, "doTbsDexOpt -- doDexoptForDavlikVM");
            return b(context, f);
        }
        TbsLog.i(str, "doTbsDexOpt -- is ART mode, skip!");
        TbsLog.i(str, "TbsInstaller-doTbsDexOpt done");
        return true;
    }

    static File s(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_private");
        return (file.isDirectory() || file.mkdir()) ? file : null;
    }

    private int u(Context context) {
        Object obj = 1;
        if (m.a(context).d() != 1) {
            obj = null;
        }
        boolean a = TbsDownloader.a(context);
        return obj != null ? a ? ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS : ErrorCode.INCRUPDATE_INSTALL_SUCCESS : a ? ErrorCode.DECOUPLE_INSTLL_SUCCESS : 200;
    }

    private static boolean v(android.content.Context r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 1;
        r1 = "TbsInstaller";
        if (r4 != 0) goto L_0x000b;
    L_0x0005:
        r4 = "TbsInstaller-getTmpFolderCoreToRead, #1";
    L_0x0007:
        com.tencent.smtt.utils.TbsLog.i(r1, r4);
        return r0;
    L_0x000b:
        r4 = com.tencent.smtt.sdk.QbSdk.getTbsFolderDir(r4);	 Catch:{ Exception -> 0x0029 }
        r2 = new java.io.File;	 Catch:{ Exception -> 0x0029 }
        r3 = "tmp_folder_core_to_read.conf";	 Catch:{ Exception -> 0x0029 }
        r2.<init>(r4, r3);	 Catch:{ Exception -> 0x0029 }
        r4 = r2.exists();	 Catch:{ Exception -> 0x0029 }
        if (r4 == 0) goto L_0x0022;	 Catch:{ Exception -> 0x0029 }
    L_0x001c:
        r4 = "TbsInstaller-getTmpFolderCoreToRead, #2";	 Catch:{ Exception -> 0x0029 }
        com.tencent.smtt.utils.TbsLog.i(r1, r4);	 Catch:{ Exception -> 0x0029 }
        return r0;	 Catch:{ Exception -> 0x0029 }
    L_0x0022:
        r4 = "TbsInstaller-getTmpFolderCoreToRead, #3";	 Catch:{ Exception -> 0x0029 }
        com.tencent.smtt.utils.TbsLog.i(r1, r4);	 Catch:{ Exception -> 0x0029 }
        r4 = 0;
        return r4;
    L_0x0029:
        r4 = "TbsInstaller-getTmpFolderCoreToRead, #4";
        goto L_0x0007;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.v(android.content.Context):boolean");
    }

    private boolean w(android.content.Context r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = "TbsInstaller";
        r1 = "Tbsinstaller getTbsCoreRenameFileLock #1 ";
        com.tencent.smtt.utils.TbsLog.i(r0, r1);
        r1 = 1;
        r2 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance();	 Catch:{ all -> 0x0011 }
        r2 = r2.getTbsCoreLoadRenameFileLockEnable();	 Catch:{ all -> 0x0011 }
        goto L_0x0012;
    L_0x0011:
        r2 = 1;
    L_0x0012:
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Tbsinstaller getTbsCoreRenameFileLock #2  enabled is ";
        r3.append(r4);
        r3.append(r2);
        r3 = r3.toString();
        com.tencent.smtt.utils.TbsLog.i(r0, r3);
        if (r2 != 0) goto L_0x0031;
    L_0x0028:
        r2 = com.tencent.smtt.sdk.w.a();
        r6 = r2.b(r6);
        goto L_0x0035;
    L_0x0031:
        r6 = com.tencent.smtt.utils.FileUtil.f(r6);
    L_0x0035:
        l = r6;
        r6 = l;
        if (r6 != 0) goto L_0x0042;
    L_0x003b:
        r6 = "getTbsCoreRenameFileLock## failed!";
        com.tencent.smtt.utils.TbsLog.i(r0, r6);
        r6 = 0;
        return r6;
    L_0x0042:
        r6 = "Tbsinstaller getTbsCoreRenameFileLock true ";
        com.tencent.smtt.utils.TbsLog.i(r0, r6);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.w(android.content.Context):boolean");
    }

    private void x(Context context) {
        String str = "TbsInstaller";
        TbsLog.i(str, "TbsInstaller--generateNewTbsCoreFromUnzip");
        if (w(context)) {
            try {
                A(context);
                B(context);
                TbsLog.i(str, "after renameTbsCoreShareDir");
                if (TbsShareManager.isThirdPartyApp(context)) {
                    TbsLog.i(str, "is thirdapp and not chmod");
                } else {
                    TbsLog.i(str, "prepare to shareTbsCore");
                    TbsShareManager.a(context);
                }
                m.a(context).a(0);
                m.a(context).b(0);
                m.a(context).d(0);
                m.a(context).a("incrupdate_retry_num", 0);
                m.a(context).c(0, 3);
                m.a(context).a("");
                m.a(context).a("tpatch_num", 0);
                m.a(context).c(-1);
                if (!TbsShareManager.isThirdPartyApp(context)) {
                    int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                    if (i <= 0 || i == a().h(context) || i != a().i(context)) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("TbsInstaller--generateNewTbsCoreFromUnzip #1 deCoupleCoreVersion is ");
                        stringBuilder.append(i);
                        stringBuilder.append(" getTbsCoreShareDecoupleCoreVersion is ");
                        stringBuilder.append(a().h(context));
                        stringBuilder.append(" getTbsCoreInstalledVerInNolock is ");
                        stringBuilder.append(a().i(context));
                        TbsLog.i(str, stringBuilder.toString());
                    } else {
                        n(context);
                    }
                }
                if (TbsShareManager.isThirdPartyApp(context)) {
                    TbsShareManager.writeCoreInfoForThirdPartyApp(context, m(context), true);
                }
                a.set(Integer.valueOf(0));
                o = 0;
            } catch (Throwable th) {
                th.printStackTrace();
                TbsLogReport instance = TbsLogReport.getInstance(context);
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("exception when renameing from unzip:");
                stringBuilder2.append(th.toString());
                instance.setInstallErrorCode((int) ErrorCode.RENAME_EXCEPTION, stringBuilder2.toString());
                TbsLog.e(str, "TbsInstaller--generateNewTbsCoreFromUnzip Exception", true);
            }
            g(context);
            return;
        }
        TbsLog.i(str, "get rename fileLock#4 ## failed!");
    }

    private void y(Context context) {
        String str = "TbsInstaller";
        TbsLog.i(str, "TbsInstaller--generateNewTbsCoreFromTpatch");
        if (w(context)) {
            try {
                A(context);
                D(context);
                TbsShareManager.a(context);
                m.a(context).b(0, -1);
                m.a(context).a("tpatch_num", 0);
                a.set(Integer.valueOf(0));
            } catch (Exception e) {
                e.printStackTrace();
                TbsLogReport instance = TbsLogReport.getInstance(context);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("exception when renameing from tpatch:");
                stringBuilder.append(e.toString());
                instance.setInstallErrorCode((int) ErrorCode.TPATCH_ENABLE_EXCEPTION, stringBuilder.toString());
            }
            g(context);
            return;
        }
        TbsLog.i(str, "get rename fileLock#4 ## failed!");
    }

    private void z(Context context) {
        String str = "TbsInstaller";
        TbsLog.i(str, "TbsInstaller--generateNewTbsCoreFromCopy");
        if (w(context)) {
            try {
                A(context);
                C(context);
                TbsShareManager.a(context);
                m.a(context).a(0, 3);
                m.a(context).a("tpatch_num", 0);
                if (!TbsShareManager.isThirdPartyApp(context)) {
                    int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                    if (i <= 0 || i == a().h(context) || i != a().i(context)) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("TbsInstaller--generateNewTbsCoreFromCopy #1 deCoupleCoreVersion is ");
                        stringBuilder.append(i);
                        stringBuilder.append(" getTbsCoreShareDecoupleCoreVersion is ");
                        stringBuilder.append(a().h(context));
                        stringBuilder.append(" getTbsCoreInstalledVerInNolock is ");
                        stringBuilder.append(a().i(context));
                        TbsLog.i(str, stringBuilder.toString());
                    } else {
                        n(context);
                    }
                }
                a.set(Integer.valueOf(0));
            } catch (Exception e) {
                e.printStackTrace();
                TbsLogReport instance = TbsLogReport.getInstance(context);
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("exception when renameing from copy:");
                stringBuilder2.append(e.toString());
                instance.setInstallErrorCode((int) ErrorCode.RENAME_EXCEPTION, stringBuilder2.toString());
            }
            g(context);
            return;
        }
        TbsLog.i(str, "get rename fileLock#4 ## failed!");
    }

    int a(java.io.File r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.o.a(java.io.File):int
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = 0;
        r1 = 0;
        r2 = "TbsInstaller";
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "TbsInstaller--getTbsVersion  tbsShareDir is ";
        r3.append(r4);
        r3.append(r6);
        r3 = r3.toString();
        com.tencent.smtt.utils.TbsLog.i(r2, r3);
        r2 = new java.io.File;
        r3 = "tbs.conf";
        r2.<init>(r6, r3);
        r6 = r2.exists();
        if (r6 != 0) goto L_0x0026;
        return r0;
        r6 = new java.util.Properties;
        r6.<init>();
        r3 = new java.io.FileInputStream;
        r3.<init>(r2);
        r2 = new java.io.BufferedInputStream;
        r2.<init>(r3);
        r6.load(r2);
        r2.close();
        r1 = "tbs_core_version";
        r6 = r6.getProperty(r1);
        if (r6 != 0) goto L_0x0047;
        r2.close();
        return r0;
        r6 = java.lang.Integer.parseInt(r6);
        r2.close();
        return r6;
        r6 = move-exception;
        r1 = r2;
        goto L_0x0055;
        r1 = r2;
        goto L_0x005c;
        r6 = move-exception;
        if (r1 == 0) goto L_0x005a;
        r1.close();
        throw r6;
        if (r1 == 0) goto L_0x0061;
        r1.close();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.a(java.io.File):int");
    }

    int a(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.o.a(java.lang.String):int
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = 0;
        if (r5 != 0) goto L_0x0004;
        return r0;
        r1 = 0;
        r2 = new java.io.File;
        r2.<init>(r5);
        r5 = new java.io.File;
        r3 = "tbs.conf";
        r5.<init>(r2, r3);
        r2 = r5.exists();
        if (r2 != 0) goto L_0x0018;
        return r0;
        r2 = new java.util.Properties;
        r2.<init>();
        r3 = new java.io.FileInputStream;
        r3.<init>(r5);
        r5 = new java.io.BufferedInputStream;
        r5.<init>(r3);
        r2.load(r5);
        r5.close();
        r1 = "tbs_core_version";
        r1 = r2.getProperty(r1);
        if (r1 != 0) goto L_0x0039;
        r5.close();
        return r0;
        r0 = java.lang.Integer.parseInt(r1);
        r5.close();
        return r0;
        r0 = move-exception;
        r1 = r5;
        goto L_0x0047;
        r1 = r5;
        goto L_0x004e;
        r0 = move-exception;
        if (r1 == 0) goto L_0x004c;
        r1.close();
        throw r0;
        if (r1 == 0) goto L_0x0053;
        r1.close();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.a(java.lang.String):int");
    }

    public int a(boolean z, Context context) {
        if (z || ((Integer) a.get()).intValue() <= 0) {
            a.set(Integer.valueOf(i(context)));
        }
        return ((Integer) a.get()).intValue();
    }

    File a(Context context, int i, boolean z) {
        String str;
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("type=");
        stringBuilder.append(i);
        stringBuilder.append("needMakeDir=");
        stringBuilder.append(z);
        stringBuilder.append("folder=");
        stringBuilder.append(str);
        String stringBuilder2 = stringBuilder.toString();
        String str2 = "TbsInstaller";
        TbsLog.i(str2, stringBuilder2);
        File file = new File(tbsFolderDir, str);
        if (!file.isDirectory()) {
            if (!z) {
                stringBuilder2 = "getCoreDir,no need mkdir";
            } else if (!file.mkdir()) {
                stringBuilder2 = "getCoreDir,mkdir false";
            }
            TbsLog.i(str2, stringBuilder2);
            return null;
        }
        return file;
    }

    public void a(Context context, int i) {
        g(context, true);
        m.a(context).c(i, 2);
    }

    void a(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (context != null) {
            Object obj = new Object[]{context, bundle};
            Message message = new Message();
            message.what = 3;
            message.obj = obj;
            m.sendMessage(message);
        }
    }

    void a(Context context, File file, int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unzipTbsCoreToThirdAppTmp,ctx=");
        stringBuilder.append(context);
        stringBuilder.append("File=");
        stringBuilder.append(file);
        stringBuilder.append("coreVersion=");
        stringBuilder.append(i);
        TbsLog.i("TbsInstaller", stringBuilder.toString());
        if (file == null) {
            return;
        }
        if (context != null) {
            Object obj = new Object[]{context, file, Integer.valueOf(i)};
            Message message = new Message();
            message.what = 4;
            message.obj = obj;
            m.sendMessage(message);
        }
    }

    void a(Context context, String str, int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-installTbsCore tbsApkPath=");
        stringBuilder.append(str);
        String str2 = "TbsInstaller";
        TbsLog.i(str2, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-installTbsCore tbsCoreTargetVer=");
        stringBuilder.append(i);
        TbsLog.i(str2, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-continueInstallTbsCore currentProcessName=");
        stringBuilder.append(context.getApplicationInfo().processName);
        TbsLog.i(str2, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-installTbsCore currentProcessId=");
        stringBuilder.append(Process.myPid());
        TbsLog.i(str2, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-installTbsCore currentThreadName=");
        stringBuilder.append(Thread.currentThread().getName());
        TbsLog.i(str2, stringBuilder.toString());
        Object obj = new Object[]{context, str, Integer.valueOf(i)};
        Message message = new Message();
        message.what = 1;
        message.obj = obj;
        m.sendMessage(message);
    }

    void a(Context context, boolean z) {
        boolean z2 = true;
        if (z) {
            this.k = true;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-continueInstallTbsCore currentProcessName=");
        stringBuilder.append(context.getApplicationInfo().processName);
        String str = "TbsInstaller";
        TbsLog.i(str, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-continueInstallTbsCore currentProcessId=");
        stringBuilder.append(Process.myPid());
        TbsLog.i(str, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-continueInstallTbsCore currentThreadName=");
        stringBuilder.append(Thread.currentThread().getName());
        TbsLog.i(str, stringBuilder.toString());
        if (t(context)) {
            int c;
            String d;
            int c2;
            int b;
            int tryLock = i.tryLock();
            if (tryLock == true) {
                try {
                    c = m.a(context).c();
                    tryLock = m.a(context).b();
                    d = m.a(context).d("install_apk_path");
                    c2 = m.a(context).c("copy_core_ver");
                    b = m.a(context).b("copy_status");
                } finally {
                    c = i;
                    c.unlock();
                }
            } else {
                d = null;
                c = -1;
                tryLock = 0;
                c2 = 0;
                b = -1;
            }
            b();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TbsInstaller-continueInstallTbsCore installStatus=");
            stringBuilder2.append(c);
            TbsLog.i(str, stringBuilder2.toString());
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TbsInstaller-continueInstallTbsCore tbsCoreInstallVer=");
            stringBuilder2.append(tryLock);
            TbsLog.i(str, stringBuilder2.toString());
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TbsInstaller-continueInstallTbsCore tbsApkPath=");
            stringBuilder2.append(d);
            TbsLog.i(str, stringBuilder2.toString());
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TbsInstaller-continueInstallTbsCore tbsCoreCopyVer=");
            stringBuilder2.append(c2);
            TbsLog.i(str, stringBuilder2.toString());
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TbsInstaller-continueInstallTbsCore copyStatus=");
            stringBuilder2.append(b);
            TbsLog.i(str, stringBuilder2.toString());
            if (TbsShareManager.isThirdPartyApp(context)) {
                c(context, TbsShareManager.a(context, false));
            } else {
                int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsConfigKey.KEY_RESPONSECODE, 0);
                if (!(i == 1 || i == 2)) {
                    if (i != 4) {
                        z2 = false;
                    }
                }
                if (!(z2 || i == 0 || i == 5)) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("operation", 10001);
                    a(context, bundle);
                }
                if (c > -1 && c < 2) {
                    a(context, d, tryLock);
                }
                if (b == 0) {
                    b(context, c2);
                }
            }
        }
    }

    public synchronized boolean a(final Context context, final Context context2) {
        TbsLog.i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp");
        if (p) {
            return true;
        }
        p = true;
        new Thread(this) {
            final /* synthetic */ o c;

            public void run() {
                String str = "TbsInstaller";
                TbsLog.i(str, "TbsInstaller--quickDexOptForThirdPartyApp thread start");
                try {
                    File file;
                    if (context2 == null) {
                        file = new File(TbsShareManager.getHostCorePathAppDefined());
                    } else {
                        o oVar;
                        Context context;
                        if (!TbsShareManager.isThirdPartyApp(context)) {
                            oVar = this.c;
                            context = context2;
                        } else if (TbsShareManager.c(context) == null || !TbsShareManager.c(context).contains("decouple")) {
                            oVar = this.c;
                            context = context2;
                        } else {
                            file = this.c.p(context2);
                        }
                        file = oVar.q(context);
                    }
                    File q = this.c.q(context);
                    int i = VERSION.SDK_INT;
                    if (i != 19 && i < 21) {
                        FileUtil.a(file, q, new FileFilter(this) {
                            final /* synthetic */ AnonymousClass4 a;

                            {
                                this.a = r1;
                            }

                            public boolean accept(File file) {
                                return file.getName().endsWith(ShareConstants.DEX_SUFFIX);
                            }
                        });
                    }
                    FileUtil.a(file, q, new FileFilter(this) {
                        final /* synthetic */ AnonymousClass4 a;

                        {
                            this.a = r1;
                        }

                        public boolean accept(File file) {
                            return file.getName().endsWith("tbs.conf");
                        }
                    });
                    TbsLog.i(str, "TbsInstaller--quickDexOptForThirdPartyApp thread done");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.start();
        return true;
    }

    public boolean a(Context context, File[] fileArr) {
        return false;
    }

    android.content.Context b(android.content.Context r3, java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = 0;
        r1 = r3.getPackageName();	 Catch:{ Exception -> 0x0018 }
        if (r1 == r4) goto L_0x0012;	 Catch:{ Exception -> 0x0018 }
    L_0x0007:
        r1 = com.tencent.smtt.sdk.TbsPVConfig.getInstance(r3);	 Catch:{ Exception -> 0x0018 }
        r1 = r1.isEnableNoCoreGray();	 Catch:{ Exception -> 0x0018 }
        if (r1 == 0) goto L_0x0012;	 Catch:{ Exception -> 0x0018 }
    L_0x0011:
        return r0;	 Catch:{ Exception -> 0x0018 }
    L_0x0012:
        r1 = 2;	 Catch:{ Exception -> 0x0018 }
        r3 = r3.createPackageContext(r4, r1);	 Catch:{ Exception -> 0x0018 }
        return r3;
    L_0x0018:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.b(android.content.Context, java.lang.String):android.content.Context");
    }

    File b(Context context, Context context2) {
        File file = new File(QbSdk.getTbsFolderDir(context2), "core_share");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        TbsLog.i("TbsInstaller", "getTbsCoreShareDir,mkdir false");
        return null;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    synchronized void b() {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = r3.e;	 Catch:{ all -> 0x005a }
        if (r0 > 0) goto L_0x0030;
    L_0x0005:
        r0 = "TbsInstaller";
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x005a }
        r1.<init>();	 Catch:{ all -> 0x005a }
        r2 = "releaseTbsInstallingFileLock currentTbsFileLockStackCount=";
        r1.append(r2);	 Catch:{ all -> 0x005a }
        r2 = r3.e;	 Catch:{ all -> 0x005a }
        r1.append(r2);	 Catch:{ all -> 0x005a }
        r2 = "call stack:";
        r1.append(r2);	 Catch:{ all -> 0x005a }
        r2 = new java.lang.Throwable;	 Catch:{ all -> 0x005a }
        r2.<init>();	 Catch:{ all -> 0x005a }
        r2 = android.util.Log.getStackTraceString(r2);	 Catch:{ all -> 0x005a }
        r1.append(r2);	 Catch:{ all -> 0x005a }
        r1 = r1.toString();	 Catch:{ all -> 0x005a }
        com.tencent.smtt.utils.TbsLog.i(r0, r1);	 Catch:{ all -> 0x005a }
        monitor-exit(r3);
        return;
    L_0x0030:
        r0 = r3.e;	 Catch:{ all -> 0x005a }
        r1 = 1;
        if (r0 <= r1) goto L_0x0043;
    L_0x0035:
        r0 = "TbsInstaller";
        r2 = "releaseTbsInstallingFileLock with skip";
        com.tencent.smtt.utils.TbsLog.i(r0, r2);	 Catch:{ all -> 0x005a }
        r0 = r3.e;	 Catch:{ all -> 0x005a }
        r0 = r0 - r1;
        r3.e = r0;	 Catch:{ all -> 0x005a }
        monitor-exit(r3);
        return;
    L_0x0043:
        r0 = r3.e;	 Catch:{ all -> 0x005a }
        if (r0 != r1) goto L_0x0058;
    L_0x0047:
        r0 = "TbsInstaller";
        r1 = "releaseTbsInstallingFileLock without skip";
        com.tencent.smtt.utils.TbsLog.i(r0, r1);	 Catch:{ all -> 0x005a }
        r0 = r3.f;	 Catch:{ all -> 0x005a }
        r1 = r3.g;	 Catch:{ all -> 0x005a }
        com.tencent.smtt.utils.FileUtil.a(r0, r1);	 Catch:{ all -> 0x005a }
        r0 = 0;
        r3.e = r0;	 Catch:{ all -> 0x005a }
    L_0x0058:
        monitor-exit(r3);
        return;
    L_0x005a:
        r0 = move-exception;
        monitor-exit(r3);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.b():void");
    }

    public void b(Context context) {
        g(context, true);
        m.a(context).c(h(context), 2);
    }

    void b(Context context, Bundle bundle) {
        TbsLogReport instance;
        Throwable e;
        Bundle bundle2;
        boolean a;
        TbsLogReport instance2;
        StringBuilder stringBuilder;
        int i;
        StringBuilder stringBuilder2;
        String stringBuilder3;
        int i2;
        o oVar = this;
        Context context2 = context;
        Bundle bundle3 = bundle;
        String str = "decouple incrUpdate fail! patch ret=";
        String str2 = "incrUpdate fail! patch ret=";
        String str3 = "TbsInstaller-installLocalTesCoreExInThread PATCH_FAIL";
        String str4 = "TbsInstaller-installLocalTesCoreExInThread PATCH_NONEEDPATCH";
        String str5 = TbsConfigKey.KEY_NEEDDOWNLOAD;
        String str6 = "incrupdate_retry_num";
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("TbsInstaller installLocalTbsCoreExInThreadthread ");
        stringBuilder4.append(Thread.currentThread().getName());
        stringBuilder4.append(Log.getStackTraceString(new Throwable()));
        String str7 = "TbsInstaller";
        TbsLog.i(str7, stringBuilder4.toString());
        if (c(context)) {
            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-539);
            return;
        }
        TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread");
        if (bundle3 != null) {
            if (context2 != null) {
                if (!FileUtil.b(context)) {
                    long a2 = p.a();
                    long downloadMinFreeSpace = TbsDownloadConfig.getInstance(context).getDownloadMinFreeSpace();
                    instance = TbsLogReport.getInstance(context);
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("rom is not enough when patching tbs core! curAvailROM=");
                    stringBuilder5.append(a2);
                    stringBuilder5.append(",minReqRom=");
                    stringBuilder5.append(downloadMinFreeSpace);
                    instance.setInstallErrorCode((int) ErrorCode.ROM_NOT_ENOUGH, stringBuilder5.toString());
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-540);
                } else if (t(context)) {
                    boolean tryLock = j.tryLock();
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append("TbsInstaller-installLocalTesCoreExInThread locked=");
                    stringBuilder6.append(tryLock);
                    TbsLog.i(str7, stringBuilder6.toString());
                    if (tryLock) {
                        int i3 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsConfigKey.KEY_RESPONSECODE, 0);
                        int i4;
                        StringBuilder stringBuilder7;
                        try {
                            QbSdk.setTBSInstallingStatus(true);
                            int c;
                            String string;
                            if (i3 == 5) {
                                try {
                                    c = c(context, bundle);
                                    if (c == 1) {
                                        try {
                                            m.a(context).a("tpatch_num", m.a(context).c("tpatch_num") + 1);
                                        } catch (Exception e2) {
                                            e = e2;
                                            i4 = c;
                                            bundle2 = null;
                                            try {
                                                stringBuilder6 = new StringBuilder();
                                                stringBuilder6.append("installLocalTbsCoreExInThread exception:");
                                                stringBuilder6.append(Log.getStackTraceString(e));
                                                TbsLog.i(str7, stringBuilder6.toString());
                                                e.printStackTrace();
                                            } catch (Throwable th) {
                                                e = th;
                                                j.unlock();
                                                b();
                                                if (i3 != 5) {
                                                    if (i4 == 0) {
                                                        TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                        m.a(context).a(str6, 0);
                                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                        m.a(context).c(0, -1);
                                                        m.a(context).c(1);
                                                        str = bundle2.getString("apk_path");
                                                        l.a(new File(str), context2);
                                                        b(context2, str, bundle2.getInt("tbs_core_ver"));
                                                        if (TbsDownloader.a(context)) {
                                                            m.a(context).c(-1);
                                                        }
                                                    } else if (i4 == 2) {
                                                        TbsLog.i(str7, str4);
                                                    } else {
                                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                        TbsLog.i(str7, str3);
                                                        TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                        TbsDownloadConfig.getInstance(context).commit();
                                                        a = TbsDownloader.a(context);
                                                        instance2 = TbsLogReport.getInstance(context);
                                                        if (a) {
                                                            stringBuilder = new StringBuilder();
                                                            stringBuilder.append(str);
                                                            stringBuilder.append(i4);
                                                            str = stringBuilder.toString();
                                                            i = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                        } else {
                                                            stringBuilder2 = new StringBuilder();
                                                            stringBuilder2.append(str2);
                                                            stringBuilder2.append(i4);
                                                            str = stringBuilder2.toString();
                                                            i = 217;
                                                        }
                                                        instance2.setInstallErrorCode(i, str);
                                                    }
                                                    QbSdk.setTBSInstallingStatus(false);
                                                    throw e;
                                                }
                                                h(context2, i4);
                                                return;
                                            }
                                            try {
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                j.unlock();
                                                b();
                                                if (i3 != 5) {
                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                    TbsLog.i(str7, str3);
                                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                    TbsDownloadConfig.getInstance(context).commit();
                                                    if (TbsDownloader.a(context)) {
                                                        instance = TbsLogReport.getInstance(context);
                                                        stringBuilder7 = new StringBuilder();
                                                        stringBuilder7.append(str);
                                                        stringBuilder7.append(1);
                                                        stringBuilder3 = stringBuilder7.toString();
                                                        i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                    } else {
                                                        instance = TbsLogReport.getInstance(context);
                                                        stringBuilder7 = new StringBuilder();
                                                        stringBuilder7.append(str2);
                                                        stringBuilder7.append(1);
                                                        stringBuilder3 = stringBuilder7.toString();
                                                        i2 = 217;
                                                    }
                                                    instance.setInstallErrorCode(i2, stringBuilder3);
                                                    QbSdk.setTBSInstallingStatus(false);
                                                }
                                                h(context2, 1);
                                                return;
                                            } catch (Throwable th2) {
                                                e = th2;
                                                i4 = 1;
                                                j.unlock();
                                                b();
                                                if (i3 != 5) {
                                                    h(context2, i4);
                                                    return;
                                                }
                                                if (i4 == 0) {
                                                    TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                    m.a(context).a(str6, 0);
                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                    m.a(context).c(0, -1);
                                                    m.a(context).c(1);
                                                    str = bundle2.getString("apk_path");
                                                    l.a(new File(str), context2);
                                                    b(context2, str, bundle2.getInt("tbs_core_ver"));
                                                    if (TbsDownloader.a(context)) {
                                                        m.a(context).c(-1);
                                                    }
                                                } else if (i4 == 2) {
                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                    TbsLog.i(str7, str3);
                                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                    TbsDownloadConfig.getInstance(context).commit();
                                                    a = TbsDownloader.a(context);
                                                    instance2 = TbsLogReport.getInstance(context);
                                                    if (a) {
                                                        stringBuilder = new StringBuilder();
                                                        stringBuilder.append(str);
                                                        stringBuilder.append(i4);
                                                        str = stringBuilder.toString();
                                                        i = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                    } else {
                                                        stringBuilder2 = new StringBuilder();
                                                        stringBuilder2.append(str2);
                                                        stringBuilder2.append(i4);
                                                        str = stringBuilder2.toString();
                                                        i = 217;
                                                    }
                                                    instance2.setInstallErrorCode(i, str);
                                                } else {
                                                    TbsLog.i(str7, str4);
                                                }
                                                QbSdk.setTBSInstallingStatus(false);
                                                throw e;
                                            }
                                        } catch (Throwable th3) {
                                            e = th3;
                                            i4 = c;
                                            bundle2 = null;
                                            j.unlock();
                                            b();
                                            if (i3 != 5) {
                                                h(context2, i4);
                                                return;
                                            }
                                            if (i4 == 0) {
                                                TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                m.a(context).a(str6, 0);
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                m.a(context).c(0, -1);
                                                m.a(context).c(1);
                                                str = bundle2.getString("apk_path");
                                                l.a(new File(str), context2);
                                                b(context2, str, bundle2.getInt("tbs_core_ver"));
                                                if (TbsDownloader.a(context)) {
                                                    m.a(context).c(-1);
                                                }
                                            } else if (i4 == 2) {
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                TbsLog.i(str7, str3);
                                                TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                TbsDownloadConfig.getInstance(context).commit();
                                                a = TbsDownloader.a(context);
                                                instance2 = TbsLogReport.getInstance(context);
                                                if (a) {
                                                    stringBuilder = new StringBuilder();
                                                    stringBuilder.append(str);
                                                    stringBuilder.append(i4);
                                                    str = stringBuilder.toString();
                                                    i = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                } else {
                                                    stringBuilder2 = new StringBuilder();
                                                    stringBuilder2.append(str2);
                                                    stringBuilder2.append(i4);
                                                    str = stringBuilder2.toString();
                                                    i = 217;
                                                }
                                                instance2.setInstallErrorCode(i, str);
                                            } else {
                                                TbsLog.i(str7, str4);
                                            }
                                            QbSdk.setTBSInstallingStatus(false);
                                            throw e;
                                        }
                                    }
                                    j.unlock();
                                    b();
                                    if (i3 == 5) {
                                        h(context2, c);
                                        return;
                                    }
                                    if (c == 0) {
                                        TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                        m.a(context).a(str6, 0);
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                        m.a(context).c(0, -1);
                                        m.a(context).c(1);
                                        Bundle bundle4 = null;
                                        string = bundle4.getString("apk_path");
                                        l.a(new File(string), context2);
                                        b(context2, string, bundle4.getInt("tbs_core_ver"));
                                        if (TbsDownloader.a(context)) {
                                            m.a(context).c(-1);
                                        }
                                    } else if (c == 2) {
                                        TbsLog.i(str7, str4);
                                    } else {
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                        TbsLog.i(str7, str3);
                                        TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                        TbsDownloadConfig.getInstance(context).commit();
                                        if (TbsDownloader.a(context)) {
                                            instance = TbsLogReport.getInstance(context);
                                            stringBuilder7 = new StringBuilder();
                                            stringBuilder7.append(str);
                                            stringBuilder7.append(c);
                                            stringBuilder3 = stringBuilder7.toString();
                                            i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                        } else {
                                            instance = TbsLogReport.getInstance(context);
                                            stringBuilder7 = new StringBuilder();
                                            stringBuilder7.append(str2);
                                            stringBuilder7.append(c);
                                            stringBuilder3 = stringBuilder7.toString();
                                            i2 = 217;
                                        }
                                        instance.setInstallErrorCode(i2, stringBuilder3);
                                    }
                                    QbSdk.setTBSInstallingStatus(false);
                                    return;
                                } catch (Exception e3) {
                                    e = e3;
                                    bundle2 = null;
                                    i4 = 2;
                                    stringBuilder6 = new StringBuilder();
                                    stringBuilder6.append("installLocalTbsCoreExInThread exception:");
                                    stringBuilder6.append(Log.getStackTraceString(e));
                                    TbsLog.i(str7, stringBuilder6.toString());
                                    e.printStackTrace();
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                    TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                    j.unlock();
                                    b();
                                    if (i3 != 5) {
                                        h(context2, 1);
                                        return;
                                    }
                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                    TbsLog.i(str7, str3);
                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                    TbsDownloadConfig.getInstance(context).commit();
                                    if (TbsDownloader.a(context)) {
                                        instance = TbsLogReport.getInstance(context);
                                        stringBuilder7 = new StringBuilder();
                                        stringBuilder7.append(str);
                                        stringBuilder7.append(1);
                                        stringBuilder3 = stringBuilder7.toString();
                                        i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                    } else {
                                        instance = TbsLogReport.getInstance(context);
                                        stringBuilder7 = new StringBuilder();
                                        stringBuilder7.append(str2);
                                        stringBuilder7.append(1);
                                        stringBuilder3 = stringBuilder7.toString();
                                        i2 = 217;
                                    }
                                    instance.setInstallErrorCode(i2, stringBuilder3);
                                    QbSdk.setTBSInstallingStatus(false);
                                } catch (Throwable th4) {
                                    e = th4;
                                    bundle2 = null;
                                    i4 = 2;
                                    j.unlock();
                                    b();
                                    if (i3 != 5) {
                                        if (i4 == 0) {
                                            TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                            m.a(context).a(str6, 0);
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                            m.a(context).c(0, -1);
                                            m.a(context).c(1);
                                            str = bundle2.getString("apk_path");
                                            l.a(new File(str), context2);
                                            b(context2, str, bundle2.getInt("tbs_core_ver"));
                                            if (TbsDownloader.a(context)) {
                                                m.a(context).c(-1);
                                            }
                                        } else if (i4 == 2) {
                                            TbsLog.i(str7, str4);
                                        } else {
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                            TbsLog.i(str7, str3);
                                            TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                            TbsDownloadConfig.getInstance(context).commit();
                                            a = TbsDownloader.a(context);
                                            instance2 = TbsLogReport.getInstance(context);
                                            if (a) {
                                                stringBuilder2 = new StringBuilder();
                                                stringBuilder2.append(str2);
                                                stringBuilder2.append(i4);
                                                str = stringBuilder2.toString();
                                                i = 217;
                                            } else {
                                                stringBuilder = new StringBuilder();
                                                stringBuilder.append(str);
                                                stringBuilder.append(i4);
                                                str = stringBuilder.toString();
                                                i = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                            }
                                            instance2.setInstallErrorCode(i, str);
                                        }
                                        QbSdk.setTBSInstallingStatus(false);
                                        throw e;
                                    }
                                    h(context2, i4);
                                    return;
                                }
                            }
                            if (i(context) > 0) {
                                if (m.a(context).d() != 1) {
                                    Object obj;
                                    Object string2;
                                    Object string3;
                                    File s;
                                    TbsLogReport instance3;
                                    StringBuilder stringBuilder8;
                                    StringBuilder stringBuilder9;
                                    if (!(i3 == 1 || i3 == 2)) {
                                        if (i3 != 4) {
                                            obj = null;
                                            if (obj == null && i3 != 0) {
                                                c = m.a(context).c(str6);
                                                if (c <= 5) {
                                                    TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread exceed incrupdate num");
                                                    obj = bundle3.getString("old_apk_location");
                                                    string2 = bundle3.getString("new_apk_location");
                                                    string3 = bundle3.getString("diff_file_location");
                                                    if (!TextUtils.isEmpty(obj)) {
                                                        FileUtil.b(new File(obj));
                                                    }
                                                    if (!TextUtils.isEmpty(string2)) {
                                                        FileUtil.b(new File(string2));
                                                    }
                                                    if (!TextUtils.isEmpty(string3)) {
                                                        FileUtil.b(new File(string3));
                                                    }
                                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                    TbsDownloadConfig.getInstance(context).commit();
                                                    TbsLogReport.getInstance(context).setInstallErrorCode(224, "incrUpdate exceed retry max num");
                                                    j.unlock();
                                                    b();
                                                    if (i3 != 5) {
                                                        h(context2, 2);
                                                        return;
                                                    }
                                                    TbsLog.i(str7, str4);
                                                    QbSdk.setTBSInstallingStatus(false);
                                                    return;
                                                }
                                                m.a(context).a(str6, c + 1);
                                                s = s(context);
                                                if (s != null && new File(s, "x5.tbs").exists()) {
                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-550);
                                                    bundle2 = QbSdk.a(context, bundle);
                                                    if (bundle2 != null) {
                                                        try {
                                                            instance3 = TbsLogReport.getInstance(context);
                                                            stringBuilder8 = new StringBuilder();
                                                            stringBuilder8.append("result null : ");
                                                            stringBuilder8.append(bundle3.getInt("new_core_ver"));
                                                            instance3.setInstallErrorCode((int) ErrorCode.INCR_ERROR_DETAIL, stringBuilder8.toString());
                                                            i4 = 1;
                                                            j.unlock();
                                                            b();
                                                            if (i3 == 5) {
                                                                h(context2, i4);
                                                                return;
                                                            }
                                                            if (i4 == 0) {
                                                                TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                                m.a(context).a(str6, 0);
                                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                                m.a(context).c(0, -1);
                                                                m.a(context).c(1);
                                                                string = bundle2.getString("apk_path");
                                                                l.a(new File(string), context2);
                                                                b(context2, string, bundle2.getInt("tbs_core_ver"));
                                                                if (TbsDownloader.a(context)) {
                                                                    m.a(context).c(-1);
                                                                }
                                                            } else if (i4 == 2) {
                                                                TbsLog.i(str7, str4);
                                                            } else {
                                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                                TbsLog.i(str7, str3);
                                                                TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                                TbsDownloadConfig.getInstance(context).commit();
                                                                if (TbsDownloader.a(context)) {
                                                                    instance = TbsLogReport.getInstance(context);
                                                                    stringBuilder7 = new StringBuilder();
                                                                    stringBuilder7.append(str);
                                                                    stringBuilder7.append(i4);
                                                                    stringBuilder3 = stringBuilder7.toString();
                                                                    i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                                } else {
                                                                    instance = TbsLogReport.getInstance(context);
                                                                    stringBuilder7 = new StringBuilder();
                                                                    stringBuilder7.append(str2);
                                                                    stringBuilder7.append(i4);
                                                                    stringBuilder3 = stringBuilder7.toString();
                                                                    i2 = 217;
                                                                }
                                                                instance.setInstallErrorCode(i2, stringBuilder3);
                                                            }
                                                            QbSdk.setTBSInstallingStatus(false);
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            i4 = 1;
                                                            stringBuilder6 = new StringBuilder();
                                                            stringBuilder6.append("installLocalTbsCoreExInThread exception:");
                                                            stringBuilder6.append(Log.getStackTraceString(e));
                                                            TbsLog.i(str7, stringBuilder6.toString());
                                                            e.printStackTrace();
                                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                            TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                            j.unlock();
                                                            b();
                                                            if (i3 != 5) {
                                                                h(context2, 1);
                                                                return;
                                                            }
                                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                            TbsLog.i(str7, str3);
                                                            TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                            TbsDownloadConfig.getInstance(context).commit();
                                                            if (TbsDownloader.a(context)) {
                                                                instance = TbsLogReport.getInstance(context);
                                                                stringBuilder7 = new StringBuilder();
                                                                stringBuilder7.append(str);
                                                                stringBuilder7.append(1);
                                                                stringBuilder3 = stringBuilder7.toString();
                                                                i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                            } else {
                                                                instance = TbsLogReport.getInstance(context);
                                                                stringBuilder7 = new StringBuilder();
                                                                stringBuilder7.append(str2);
                                                                stringBuilder7.append(1);
                                                                stringBuilder3 = stringBuilder7.toString();
                                                                i2 = 217;
                                                            }
                                                            instance.setInstallErrorCode(i2, stringBuilder3);
                                                            QbSdk.setTBSInstallingStatus(false);
                                                        }
                                                    }
                                                    try {
                                                        i4 = bundle2.getInt("patch_result");
                                                        if (i4 != 0) {
                                                            try {
                                                                instance3 = TbsLogReport.getInstance(context);
                                                                stringBuilder9 = new StringBuilder();
                                                                stringBuilder9.append("result ");
                                                                stringBuilder9.append(i4);
                                                                stringBuilder9.append(" : ");
                                                                stringBuilder9.append(bundle3.getInt("new_core_ver"));
                                                                instance3.setInstallErrorCode((int) ErrorCode.INCR_ERROR_DETAIL, stringBuilder9.toString());
                                                            } catch (Exception e5) {
                                                                e = e5;
                                                                stringBuilder6 = new StringBuilder();
                                                                stringBuilder6.append("installLocalTbsCoreExInThread exception:");
                                                                stringBuilder6.append(Log.getStackTraceString(e));
                                                                TbsLog.i(str7, stringBuilder6.toString());
                                                                e.printStackTrace();
                                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                                TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                                j.unlock();
                                                                b();
                                                                if (i3 != 5) {
                                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                                    TbsLog.i(str7, str3);
                                                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                                    TbsDownloadConfig.getInstance(context).commit();
                                                                    if (TbsDownloader.a(context)) {
                                                                        instance = TbsLogReport.getInstance(context);
                                                                        stringBuilder7 = new StringBuilder();
                                                                        stringBuilder7.append(str2);
                                                                        stringBuilder7.append(1);
                                                                        stringBuilder3 = stringBuilder7.toString();
                                                                        i2 = 217;
                                                                    } else {
                                                                        instance = TbsLogReport.getInstance(context);
                                                                        stringBuilder7 = new StringBuilder();
                                                                        stringBuilder7.append(str);
                                                                        stringBuilder7.append(1);
                                                                        stringBuilder3 = stringBuilder7.toString();
                                                                        i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                                    }
                                                                    instance.setInstallErrorCode(i2, stringBuilder3);
                                                                    QbSdk.setTBSInstallingStatus(false);
                                                                }
                                                                h(context2, 1);
                                                                return;
                                                            }
                                                        }
                                                        j.unlock();
                                                        b();
                                                        if (i3 == 5) {
                                                            if (i4 == 0) {
                                                                TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                                m.a(context).a(str6, 0);
                                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                                m.a(context).c(0, -1);
                                                                m.a(context).c(1);
                                                                string = bundle2.getString("apk_path");
                                                                l.a(new File(string), context2);
                                                                b(context2, string, bundle2.getInt("tbs_core_ver"));
                                                                if (TbsDownloader.a(context)) {
                                                                    m.a(context).c(-1);
                                                                }
                                                            } else if (i4 == 2) {
                                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                                TbsLog.i(str7, str3);
                                                                TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                                TbsDownloadConfig.getInstance(context).commit();
                                                                if (TbsDownloader.a(context)) {
                                                                    instance = TbsLogReport.getInstance(context);
                                                                    stringBuilder7 = new StringBuilder();
                                                                    stringBuilder7.append(str2);
                                                                    stringBuilder7.append(i4);
                                                                    stringBuilder3 = stringBuilder7.toString();
                                                                    i2 = 217;
                                                                } else {
                                                                    instance = TbsLogReport.getInstance(context);
                                                                    stringBuilder7 = new StringBuilder();
                                                                    stringBuilder7.append(str);
                                                                    stringBuilder7.append(i4);
                                                                    stringBuilder3 = stringBuilder7.toString();
                                                                    i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                                }
                                                                instance.setInstallErrorCode(i2, stringBuilder3);
                                                            } else {
                                                                TbsLog.i(str7, str4);
                                                            }
                                                            QbSdk.setTBSInstallingStatus(false);
                                                        } else {
                                                            h(context2, i4);
                                                            return;
                                                        }
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                        i4 = 2;
                                                        stringBuilder6 = new StringBuilder();
                                                        stringBuilder6.append("installLocalTbsCoreExInThread exception:");
                                                        stringBuilder6.append(Log.getStackTraceString(e));
                                                        TbsLog.i(str7, stringBuilder6.toString());
                                                        e.printStackTrace();
                                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                                                        TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                                                        j.unlock();
                                                        b();
                                                        if (i3 != 5) {
                                                            h(context2, 1);
                                                            return;
                                                        }
                                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                        TbsLog.i(str7, str3);
                                                        TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                        TbsDownloadConfig.getInstance(context).commit();
                                                        if (TbsDownloader.a(context)) {
                                                            instance = TbsLogReport.getInstance(context);
                                                            stringBuilder7 = new StringBuilder();
                                                            stringBuilder7.append(str);
                                                            stringBuilder7.append(1);
                                                            stringBuilder3 = stringBuilder7.toString();
                                                            i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                        } else {
                                                            instance = TbsLogReport.getInstance(context);
                                                            stringBuilder7 = new StringBuilder();
                                                            stringBuilder7.append(str2);
                                                            stringBuilder7.append(1);
                                                            stringBuilder3 = stringBuilder7.toString();
                                                            i2 = 217;
                                                        }
                                                        instance.setInstallErrorCode(i2, stringBuilder3);
                                                        QbSdk.setTBSInstallingStatus(false);
                                                    } catch (Throwable th5) {
                                                        e = th5;
                                                        i4 = 2;
                                                        j.unlock();
                                                        b();
                                                        if (i3 != 5) {
                                                            if (i4 == 0) {
                                                                TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                                m.a(context).a(str6, 0);
                                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                                m.a(context).c(0, -1);
                                                                m.a(context).c(1);
                                                                str = bundle2.getString("apk_path");
                                                                l.a(new File(str), context2);
                                                                b(context2, str, bundle2.getInt("tbs_core_ver"));
                                                                if (TbsDownloader.a(context)) {
                                                                    m.a(context).c(-1);
                                                                }
                                                            } else if (i4 == 2) {
                                                                TbsLog.i(str7, str4);
                                                            } else {
                                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                                TbsLog.i(str7, str3);
                                                                TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                                TbsDownloadConfig.getInstance(context).commit();
                                                                a = TbsDownloader.a(context);
                                                                instance2 = TbsLogReport.getInstance(context);
                                                                if (a) {
                                                                    stringBuilder2 = new StringBuilder();
                                                                    stringBuilder2.append(str2);
                                                                    stringBuilder2.append(i4);
                                                                    str = stringBuilder2.toString();
                                                                    i = 217;
                                                                } else {
                                                                    stringBuilder = new StringBuilder();
                                                                    stringBuilder.append(str);
                                                                    stringBuilder.append(i4);
                                                                    str = stringBuilder.toString();
                                                                    i = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                                }
                                                                instance2.setInstallErrorCode(i, str);
                                                            }
                                                            QbSdk.setTBSInstallingStatus(false);
                                                            throw e;
                                                        }
                                                        h(context2, i4);
                                                        return;
                                                    }
                                                }
                                            }
                                            bundle2 = null;
                                            i4 = 2;
                                            j.unlock();
                                            b();
                                            if (i3 == 5) {
                                                h(context2, i4);
                                                return;
                                            }
                                            if (i4 == 0) {
                                                TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                m.a(context).a(str6, 0);
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                m.a(context).c(0, -1);
                                                m.a(context).c(1);
                                                string = bundle2.getString("apk_path");
                                                l.a(new File(string), context2);
                                                b(context2, string, bundle2.getInt("tbs_core_ver"));
                                                if (TbsDownloader.a(context)) {
                                                    m.a(context).c(-1);
                                                }
                                            } else if (i4 == 2) {
                                                TbsLog.i(str7, str4);
                                            } else {
                                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                TbsLog.i(str7, str3);
                                                TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                TbsDownloadConfig.getInstance(context).commit();
                                                if (TbsDownloader.a(context)) {
                                                    instance = TbsLogReport.getInstance(context);
                                                    stringBuilder7 = new StringBuilder();
                                                    stringBuilder7.append(str);
                                                    stringBuilder7.append(i4);
                                                    stringBuilder3 = stringBuilder7.toString();
                                                    i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                } else {
                                                    instance = TbsLogReport.getInstance(context);
                                                    stringBuilder7 = new StringBuilder();
                                                    stringBuilder7.append(str2);
                                                    stringBuilder7.append(i4);
                                                    stringBuilder3 = stringBuilder7.toString();
                                                    i2 = 217;
                                                }
                                                instance.setInstallErrorCode(i2, stringBuilder3);
                                            }
                                            QbSdk.setTBSInstallingStatus(false);
                                        }
                                    }
                                    obj = 1;
                                    c = m.a(context).c(str6);
                                    if (c <= 5) {
                                        m.a(context).a(str6, c + 1);
                                        s = s(context);
                                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-550);
                                        bundle2 = QbSdk.a(context, bundle);
                                        if (bundle2 != null) {
                                            i4 = bundle2.getInt("patch_result");
                                            if (i4 != 0) {
                                                instance3 = TbsLogReport.getInstance(context);
                                                stringBuilder9 = new StringBuilder();
                                                stringBuilder9.append("result ");
                                                stringBuilder9.append(i4);
                                                stringBuilder9.append(" : ");
                                                stringBuilder9.append(bundle3.getInt("new_core_ver"));
                                                instance3.setInstallErrorCode((int) ErrorCode.INCR_ERROR_DETAIL, stringBuilder9.toString());
                                            }
                                            j.unlock();
                                            b();
                                            if (i3 == 5) {
                                                if (i4 == 0) {
                                                    TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                                    m.a(context).a(str6, 0);
                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                                    m.a(context).c(0, -1);
                                                    m.a(context).c(1);
                                                    string = bundle2.getString("apk_path");
                                                    l.a(new File(string), context2);
                                                    b(context2, string, bundle2.getInt("tbs_core_ver"));
                                                    if (TbsDownloader.a(context)) {
                                                        m.a(context).c(-1);
                                                    }
                                                } else if (i4 == 2) {
                                                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                                    TbsLog.i(str7, str3);
                                                    TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                                    TbsDownloadConfig.getInstance(context).commit();
                                                    if (TbsDownloader.a(context)) {
                                                        instance = TbsLogReport.getInstance(context);
                                                        stringBuilder7 = new StringBuilder();
                                                        stringBuilder7.append(str2);
                                                        stringBuilder7.append(i4);
                                                        stringBuilder3 = stringBuilder7.toString();
                                                        i2 = 217;
                                                    } else {
                                                        instance = TbsLogReport.getInstance(context);
                                                        stringBuilder7 = new StringBuilder();
                                                        stringBuilder7.append(str);
                                                        stringBuilder7.append(i4);
                                                        stringBuilder3 = stringBuilder7.toString();
                                                        i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                                    }
                                                    instance.setInstallErrorCode(i2, stringBuilder3);
                                                } else {
                                                    TbsLog.i(str7, str4);
                                                }
                                                QbSdk.setTBSInstallingStatus(false);
                                            } else {
                                                h(context2, i4);
                                                return;
                                            }
                                        }
                                        instance3 = TbsLogReport.getInstance(context);
                                        stringBuilder8 = new StringBuilder();
                                        stringBuilder8.append("result null : ");
                                        stringBuilder8.append(bundle3.getInt("new_core_ver"));
                                        instance3.setInstallErrorCode((int) ErrorCode.INCR_ERROR_DETAIL, stringBuilder8.toString());
                                        i4 = 1;
                                        j.unlock();
                                        b();
                                        if (i3 == 5) {
                                            h(context2, i4);
                                            return;
                                        }
                                        if (i4 == 0) {
                                            TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                            m.a(context).a(str6, 0);
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                            m.a(context).c(0, -1);
                                            m.a(context).c(1);
                                            string = bundle2.getString("apk_path");
                                            l.a(new File(string), context2);
                                            b(context2, string, bundle2.getInt("tbs_core_ver"));
                                            if (TbsDownloader.a(context)) {
                                                m.a(context).c(-1);
                                            }
                                        } else if (i4 == 2) {
                                            TbsLog.i(str7, str4);
                                        } else {
                                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                            TbsLog.i(str7, str3);
                                            TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                            TbsDownloadConfig.getInstance(context).commit();
                                            if (TbsDownloader.a(context)) {
                                                instance = TbsLogReport.getInstance(context);
                                                stringBuilder7 = new StringBuilder();
                                                stringBuilder7.append(str);
                                                stringBuilder7.append(i4);
                                                stringBuilder3 = stringBuilder7.toString();
                                                i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                            } else {
                                                instance = TbsLogReport.getInstance(context);
                                                stringBuilder7 = new StringBuilder();
                                                stringBuilder7.append(str2);
                                                stringBuilder7.append(i4);
                                                stringBuilder3 = stringBuilder7.toString();
                                                i2 = 217;
                                            }
                                            instance.setInstallErrorCode(i2, stringBuilder3);
                                        }
                                        QbSdk.setTBSInstallingStatus(false);
                                    } else {
                                        TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread exceed incrupdate num");
                                        obj = bundle3.getString("old_apk_location");
                                        string2 = bundle3.getString("new_apk_location");
                                        string3 = bundle3.getString("diff_file_location");
                                        if (TextUtils.isEmpty(obj)) {
                                            FileUtil.b(new File(obj));
                                        }
                                        if (TextUtils.isEmpty(string2)) {
                                            FileUtil.b(new File(string2));
                                        }
                                        if (TextUtils.isEmpty(string3)) {
                                            FileUtil.b(new File(string3));
                                        }
                                        TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                        TbsDownloadConfig.getInstance(context).commit();
                                        TbsLogReport.getInstance(context).setInstallErrorCode(224, "incrUpdate exceed retry max num");
                                        j.unlock();
                                        b();
                                        if (i3 != 5) {
                                            TbsLog.i(str7, str4);
                                            QbSdk.setTBSInstallingStatus(false);
                                            return;
                                        }
                                        h(context2, 2);
                                        return;
                                    }
                                }
                            }
                            QbSdk.setTBSInstallingStatus(false);
                            j.unlock();
                            b();
                            if (i3 == 5) {
                                h(context2, 2);
                                return;
                            }
                            TbsLog.i(str7, str4);
                            QbSdk.setTBSInstallingStatus(false);
                            return;
                        } catch (Exception e7) {
                            e = e7;
                            bundle2 = null;
                            i4 = 2;
                            stringBuilder6 = new StringBuilder();
                            stringBuilder6.append("installLocalTbsCoreExInThread exception:");
                            stringBuilder6.append(Log.getStackTraceString(e));
                            TbsLog.i(str7, stringBuilder6.toString());
                            e.printStackTrace();
                            TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-543);
                            TbsLogReport.getInstance(context).setInstallErrorCode(218, e.toString());
                            j.unlock();
                            b();
                            if (i3 != 5) {
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                TbsLog.i(str7, str3);
                                TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                TbsDownloadConfig.getInstance(context).commit();
                                if (TbsDownloader.a(context)) {
                                    instance = TbsLogReport.getInstance(context);
                                    stringBuilder7 = new StringBuilder();
                                    stringBuilder7.append(str2);
                                    stringBuilder7.append(1);
                                    stringBuilder3 = stringBuilder7.toString();
                                    i2 = 217;
                                } else {
                                    instance = TbsLogReport.getInstance(context);
                                    stringBuilder7 = new StringBuilder();
                                    stringBuilder7.append(str);
                                    stringBuilder7.append(1);
                                    stringBuilder3 = stringBuilder7.toString();
                                    i2 = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                }
                                instance.setInstallErrorCode(i2, stringBuilder3);
                                QbSdk.setTBSInstallingStatus(false);
                            }
                            h(context2, 1);
                            return;
                        } catch (Throwable th6) {
                            e = th6;
                            bundle2 = null;
                            i4 = 2;
                            j.unlock();
                            b();
                            if (i3 != 5) {
                                h(context2, i4);
                                return;
                            }
                            if (i4 == 0) {
                                TbsLog.i(str7, "TbsInstaller-installLocalTesCoreExInThread PATCH_SUCCESS");
                                m.a(context).a(str6, 0);
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-544);
                                m.a(context).c(0, -1);
                                m.a(context).c(1);
                                str = bundle2.getString("apk_path");
                                l.a(new File(str), context2);
                                b(context2, str, bundle2.getInt("tbs_core_ver"));
                                if (TbsDownloader.a(context)) {
                                    m.a(context).c(-1);
                                }
                            } else if (i4 == 2) {
                                TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-546);
                                TbsLog.i(str7, str3);
                                TbsDownloadConfig.getInstance(context).mSyncMap.put(str5, Boolean.valueOf(true));
                                TbsDownloadConfig.getInstance(context).commit();
                                a = TbsDownloader.a(context);
                                instance2 = TbsLogReport.getInstance(context);
                                if (a) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(str);
                                    stringBuilder.append(i4);
                                    str = stringBuilder.toString();
                                    i = ErrorCode.DECOUPLE_INCURUPDATE_FAIL;
                                } else {
                                    stringBuilder2 = new StringBuilder();
                                    stringBuilder2.append(str2);
                                    stringBuilder2.append(i4);
                                    str = stringBuilder2.toString();
                                    i = 217;
                                }
                                instance2.setInstallErrorCode(i, str);
                            } else {
                                TbsLog.i(str7, str4);
                            }
                            QbSdk.setTBSInstallingStatus(false);
                            throw e;
                        }
                    }
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-547);
                    b();
                } else {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-541);
                }
            }
        }
    }

    public void b(Context context, File file, int i) {
        FileOutputStream b = FileUtil.b(context, true, "core_unzip.lock");
        FileLock a = FileUtil.a(context, b);
        String str = "TbsInstaller";
        if (a != null) {
            TbsLog.i(str, "unzipTbsCoreToThirdAppTmpInThread #1");
            boolean a2 = a(context, file, false);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unzipTbsCoreToThirdAppTmpInThread result is ");
            stringBuilder.append(a2);
            TbsLog.i(str, stringBuilder.toString());
            if (a2) {
                a().a(context, i);
            }
            FileUtil.a(a, b);
            return;
        }
        TbsLog.i(str, "can not get Core unzip FileLock,skip!!!");
    }

    void b(Context context, boolean z) {
        if (!QbSdk.b) {
            String str = "TbsInstaller";
            if (VERSION.SDK_INT < 8) {
                TbsLog.e(str, "android version < 2.1 no need install X5 core", true);
                return;
            }
            TbsLog.i(str, "Tbsinstaller installTbsCoreIfNeeded #1 ");
            if (TbsShareManager.isThirdPartyApp(context)) {
                String str2 = "remove_old_core";
                if (m.a(context).b(str2) == 1 && z) {
                    try {
                        FileUtil.b(a().q(context));
                        TbsLog.i(str, "thirdAPP success--> delete old core_share Directory");
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    m.a(context).a(str2, 0);
                }
            }
            if (v(context)) {
                String str3;
                TbsLog.i(str, "Tbsinstaller installTbsCoreIfNeeded #2 ");
                if (a(context, "core_unzip_tmp")) {
                    if (e(context, z)) {
                        str3 = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromUnzip!!";
                    }
                    if (!a(context, "core_share_backup_tmp")) {
                        if (f(context, z)) {
                            str3 = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromBackup!!";
                        }
                    }
                    if (!a(context, "core_copy_tmp")) {
                        if (d(context, z)) {
                            str3 = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromCopy!!";
                        }
                    }
                    if (!a(context, "tpatch_tmp")) {
                        if (c(context, z)) {
                            str3 = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromTpatch!!";
                        }
                    }
                    TbsLog.i(str, "TbsInstaller-installTbsCoreIfNeeded, error !!", true);
                    return;
                }
                if (!a(context, "core_share_backup_tmp")) {
                    if (f(context, z)) {
                        str3 = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromBackup!!";
                    }
                }
                if (!a(context, "core_copy_tmp")) {
                    if (d(context, z)) {
                        str3 = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromCopy!!";
                    }
                }
                if (!a(context, "tpatch_tmp")) {
                    if (c(context, z)) {
                        str3 = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromTpatch!!";
                    }
                }
                TbsLog.i(str, "TbsInstaller-installTbsCoreIfNeeded, error !!", true);
                return;
                TbsLog.i(str, str3, true);
            }
        }
    }

    boolean b(Context context, int i) {
        if (TbsDownloader.getOverSea(context)) {
            return false;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-installLocalTbsCore targetTbsCoreVer=");
        stringBuilder.append(i);
        String str = "TbsInstaller";
        TbsLog.i(str, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-continueInstallTbsCore currentProcessName=");
        stringBuilder.append(context.getApplicationInfo().processName);
        TbsLog.i(str, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-installLocalTbsCore currentProcessId=");
        stringBuilder.append(Process.myPid());
        TbsLog.i(str, stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller-installLocalTbsCore currentThreadName=");
        stringBuilder.append(Thread.currentThread().getName());
        TbsLog.i(str, stringBuilder.toString());
        if (d(context, i) != null) {
            Object obj = new Object[]{d(context, i), context, Integer.valueOf(i)};
            Message message = new Message();
            message.what = 2;
            message.obj = obj;
            m.sendMessage(message);
            return true;
        }
        TbsLog.i(str, "TbsInstaller--installLocalTbsCore copy from null");
        return false;
    }

    int c(Context context, String str) {
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 0);
        return packageArchiveInfo != null ? packageArchiveInfo.versionCode : 0;
    }

    File c(Context context, Context context2) {
        File file = new File(QbSdk.getTbsFolderDir(context2), "core_share_decouple");
        return (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) ? file : null;
    }

    void c(Context context, int i) {
        String str = "TbsInstaller";
        TbsLog.i(str, "TbsInstaller-installTbsCoreForThirdPartyApp");
        if (i > 0) {
            int i2 = i(context);
            if (i2 != i) {
                Context e = TbsShareManager.e(context);
                if (e == null) {
                    if (TbsShareManager.getHostCorePathAppDefined() == null) {
                        if (i2 <= 0) {
                            TbsLog.i(str, "TbsInstaller--installTbsCoreForThirdPartyApp hostContext == null");
                            QbSdk.a(context, "TbsInstaller::installTbsCoreForThirdPartyApp forceSysWebViewInner #2");
                        }
                    }
                }
                TbsLog.i(str, "TbsInstaller--quickDexOptForThirdPartyApp hostContext != null");
                a(context, e);
            }
        }
    }

    boolean c(Context context) {
        BufferedInputStream bufferedInputStream;
        boolean booleanValue;
        Throwable th;
        File file = new File(q(context), "tbs.conf");
        boolean z = false;
        if (!file.exists()) {
            return false;
        }
        Properties properties = new Properties();
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream);
                booleanValue = Boolean.valueOf(properties.getProperty("tbs_local_installation", "false")).booleanValue();
                if (booleanValue) {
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
                            }
                            return booleanValue;
                        } catch (Throwable th3) {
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
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("TBS_LOCAL_INSTALLATION is:");
                stringBuilder.append(booleanValue);
                stringBuilder.append(" expired=");
                stringBuilder.append(z);
                TbsLog.i("TbsInstaller", stringBuilder.toString());
                booleanValue &= z ^ 1;
                try {
                    bufferedInputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th4) {
                th = th4;
                booleanValue = false;
                th.printStackTrace();
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                return booleanValue;
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = null;
            booleanValue = false;
            th.printStackTrace();
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
            return booleanValue;
        }
        return booleanValue;
    }

    public Context d(Context context, int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TbsInstaller--getTbsCoreHostContext tbsCoreTargetVer=");
        stringBuilder.append(i);
        String str = "TbsInstaller";
        TbsLog.i(str, stringBuilder.toString());
        if (i <= 0) {
            return null;
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        for (int i2 = 0; i2 < coreProviderAppList.length; i2++) {
            if (!context.getPackageName().equalsIgnoreCase(coreProviderAppList[i2])) {
                if (e(context, coreProviderAppList[i2])) {
                    Context b = b(context, coreProviderAppList[i2]);
                    if (b == null) {
                        continue;
                    } else if (f(b)) {
                        int i3 = i(b);
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("TbsInstaller-getTbsCoreHostContext hostTbsCoreVer=");
                        stringBuilder2.append(i3);
                        TbsLog.i(str, stringBuilder2.toString());
                        if (i3 != 0 && i3 == i) {
                            StringBuilder stringBuilder3 = new StringBuilder();
                            stringBuilder3.append("TbsInstaller-getTbsCoreHostContext targetApp=");
                            stringBuilder3.append(coreProviderAppList[i2]);
                            TbsLog.i(str, stringBuilder3.toString());
                            return b;
                        }
                    } else {
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append("TbsInstaller--getTbsCoreHostContext ");
                        stringBuilder4.append(coreProviderAppList[i2]);
                        stringBuilder4.append(" illegal signature go on next");
                        TbsLog.e(str, stringBuilder4.toString());
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    public java.lang.String d(android.content.Context r1, java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.o.d(android.content.Context, java.lang.String):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = android.text.TextUtils.isEmpty(r5);
        r1 = 0;
        if (r0 == 0) goto L_0x0008;
        return r1;
        r4 = r3.q(r4);
        r0 = new java.io.File;
        r2 = "tbs.conf";
        r0.<init>(r4, r2);
        r4 = r0.exists();
        if (r4 != 0) goto L_0x001a;
        return r1;
        r4 = new java.util.Properties;
        r4.<init>();
        r2 = new java.io.FileInputStream;
        r2.<init>(r0);
        r0 = new java.io.BufferedInputStream;
        r0.<init>(r2);
        r4.load(r0);
        r0.close();
        r4 = r4.getProperty(r5);
        r0.close();
        return r4;
        r4 = move-exception;
        r1 = r0;
        goto L_0x003d;
        goto L_0x0044;
    L_0x003c:
        r4 = move-exception;
        if (r1 == 0) goto L_0x0042;
        r1.close();
        throw r4;
    L_0x0043:
        r0 = r1;
        if (r0 == 0) goto L_0x0049;
        r0.close();
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.d(android.content.Context, java.lang.String):java.lang.String");
    }

    public void d(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.o.d(android.content.Context):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r6 = r5.q(r6);
        r0 = new java.io.File;
        r1 = "tbs.conf";
        r0.<init>(r6, r1);
        r6 = new java.util.Properties;
        r6.<init>();
        r1 = 0;
        r2 = new java.io.FileInputStream;
        r2.<init>(r0);
        r3 = new java.io.BufferedInputStream;
        r3.<init>(r2);
        r6.load(r3);
        r2 = new java.io.FileOutputStream;
        r2.<init>(r0);
        r0 = new java.io.BufferedOutputStream;
        r0.<init>(r2);
        r2 = "tbs_local_installation";
        r4 = "false";
        r6.setProperty(r2, r4);
        r6.store(r0, r1);
        r0.close();
        r3.close();
        goto L_0x0048;
        r1 = r0;
        goto L_0x003e;
        goto L_0x003e;
    L_0x003d:
        r3 = r1;
        if (r1 == 0) goto L_0x0045;
        r1.close();
        goto L_0x0045;
        if (r3 == 0) goto L_0x0048;
        goto L_0x0035;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.d(android.content.Context):void");
    }

    int e(Context context, int i) {
        return a(f(context, i));
    }

    public boolean e(android.content.Context r10) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r9 = this;
        r0 = 0;
        r1 = new java.io.File;	 Catch:{ Exception -> 0x0047 }
        r2 = 4;	 Catch:{ Exception -> 0x0047 }
        r2 = com.tencent.smtt.utils.FileUtil.a(r10, r2);	 Catch:{ Exception -> 0x0047 }
        r3 = 1;	 Catch:{ Exception -> 0x0047 }
        r4 = com.tencent.smtt.sdk.TbsDownloader.getBackupFileName(r3);	 Catch:{ Exception -> 0x0047 }
        r1.<init>(r2, r4);	 Catch:{ Exception -> 0x0047 }
        r2 = a();	 Catch:{ Exception -> 0x0047 }
        r4 = 2;	 Catch:{ Exception -> 0x0047 }
        r2 = r2.f(r10, r4);	 Catch:{ Exception -> 0x0047 }
        com.tencent.smtt.utils.FileUtil.a(r2);	 Catch:{ Exception -> 0x0047 }
        com.tencent.smtt.utils.FileUtil.a(r2, r3);	 Catch:{ Exception -> 0x0047 }
        com.tencent.smtt.utils.FileUtil.a(r1, r2);	 Catch:{ Exception -> 0x0047 }
        r1 = r2.list();	 Catch:{ Exception -> 0x0047 }
        r5 = 0;	 Catch:{ Exception -> 0x0047 }
    L_0x0027:
        r6 = r1.length;	 Catch:{ Exception -> 0x0047 }
        if (r5 >= r6) goto L_0x0043;	 Catch:{ Exception -> 0x0047 }
    L_0x002a:
        r6 = new java.io.File;	 Catch:{ Exception -> 0x0047 }
        r7 = r1[r5];	 Catch:{ Exception -> 0x0047 }
        r6.<init>(r2, r7);	 Catch:{ Exception -> 0x0047 }
        r7 = r6.getName();	 Catch:{ Exception -> 0x0047 }
        r8 = ".dex";	 Catch:{ Exception -> 0x0047 }
        r7 = r7.endsWith(r8);	 Catch:{ Exception -> 0x0047 }
        if (r7 == 0) goto L_0x0040;	 Catch:{ Exception -> 0x0047 }
    L_0x003d:
        r6.delete();	 Catch:{ Exception -> 0x0047 }
    L_0x0040:
        r5 = r5 + 1;	 Catch:{ Exception -> 0x0047 }
        goto L_0x0027;	 Catch:{ Exception -> 0x0047 }
    L_0x0043:
        r9.i(r10, r4);	 Catch:{ Exception -> 0x0047 }
        return r3;
    L_0x0047:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.e(android.content.Context):boolean");
    }

    File f(Context context, int i) {
        return a(context, i, true);
    }

    boolean f(android.content.Context r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = com.tencent.smtt.sdk.TbsShareManager.getHostCorePathAppDefined();
        r1 = 1;
        if (r0 == 0) goto L_0x0008;
    L_0x0007:
        return r1;
    L_0x0008:
        r0 = 0;
        r2 = r7.getPackageManager();	 Catch:{ Exception -> 0x00b0 }
        r3 = r7.getPackageName();	 Catch:{ Exception -> 0x00b0 }
        r4 = 64;	 Catch:{ Exception -> 0x00b0 }
        r2 = r2.getPackageInfo(r3, r4);	 Catch:{ Exception -> 0x00b0 }
        r2 = r2.signatures;	 Catch:{ Exception -> 0x00b0 }
        r2 = r2[r0];	 Catch:{ Exception -> 0x00b0 }
        r3 = r7.getPackageName();	 Catch:{ Exception -> 0x00b0 }
        r4 = "com.tencent.mtt";	 Catch:{ Exception -> 0x00b0 }
        r3 = r3.equals(r4);	 Catch:{ Exception -> 0x00b0 }
        r4 = "3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a";
        if (r3 == 0) goto L_0x0034;
    L_0x0029:
        r7 = r2.toCharsString();	 Catch:{ Exception -> 0x00b0 }
        r7 = r7.equals(r4);	 Catch:{ Exception -> 0x00b0 }
        if (r7 != 0) goto L_0x00af;	 Catch:{ Exception -> 0x00b0 }
    L_0x0033:
        return r0;	 Catch:{ Exception -> 0x00b0 }
    L_0x0034:
        r3 = r7.getPackageName();	 Catch:{ Exception -> 0x00b0 }
        r5 = "com.tencent.mm";	 Catch:{ Exception -> 0x00b0 }
        r3 = r3.equals(r5);	 Catch:{ Exception -> 0x00b0 }
        if (r3 == 0) goto L_0x004d;	 Catch:{ Exception -> 0x00b0 }
    L_0x0040:
        r7 = r2.toCharsString();	 Catch:{ Exception -> 0x00b0 }
        r2 = "308202eb30820254a00302010202044d36f7a4300d06092a864886f70d01010505003081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e74301e170d3131303131393134333933325a170d3431303131313134333933325a3081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e7430819f300d06092a864886f70d010101050003818d0030818902818100c05f34b231b083fb1323670bfbe7bdab40c0c0a6efc87ef2072a1ff0d60cc67c8edb0d0847f210bea6cbfaa241be70c86daf56be08b723c859e52428a064555d80db448cdcacc1aea2501eba06f8bad12a4fa49d85cacd7abeb68945a5cb5e061629b52e3254c373550ee4e40cb7c8ae6f7a8151ccd8df582d446f39ae0c5e930203010001300d06092a864886f70d0101050500038181009c8d9d7f2f908c42081b4c764c377109a8b2c70582422125ce545842d5f520aea69550b6bd8bfd94e987b75a3077eb04ad341f481aac266e89d3864456e69fba13df018acdc168b9a19dfd7ad9d9cc6f6ace57c746515f71234df3a053e33ba93ece5cd0fc15f3e389a3f365588a9fcb439e069d3629cd7732a13fff7b891499";	 Catch:{ Exception -> 0x00b0 }
        r7 = r7.equals(r2);	 Catch:{ Exception -> 0x00b0 }
        if (r7 != 0) goto L_0x00af;	 Catch:{ Exception -> 0x00b0 }
    L_0x004c:
        return r0;	 Catch:{ Exception -> 0x00b0 }
    L_0x004d:
        r3 = r7.getPackageName();	 Catch:{ Exception -> 0x00b0 }
        r5 = "com.tencent.mobileqq";	 Catch:{ Exception -> 0x00b0 }
        r3 = r3.equals(r5);	 Catch:{ Exception -> 0x00b0 }
        if (r3 == 0) goto L_0x0066;	 Catch:{ Exception -> 0x00b0 }
    L_0x0059:
        r7 = r2.toCharsString();	 Catch:{ Exception -> 0x00b0 }
        r2 = "30820253308201bca00302010202044bbb0361300d06092a864886f70d0101050500306d310e300c060355040613054368696e61310f300d06035504080c06e58c97e4baac310f300d06035504070c06e58c97e4baac310f300d060355040a0c06e885bee8aeaf311b3019060355040b0c12e697a0e7babfe4b89ae58aa1e7b3bbe7bb9f310b30090603550403130251513020170d3130303430363039343831375a180f32323834303132303039343831375a306d310e300c060355040613054368696e61310f300d06035504080c06e58c97e4baac310f300d06035504070c06e58c97e4baac310f300d060355040a0c06e885bee8aeaf311b3019060355040b0c12e697a0e7babfe4b89ae58aa1e7b3bbe7bb9f310b300906035504031302515130819f300d06092a864886f70d010101050003818d0030818902818100a15e9756216f694c5915e0b529095254367c4e64faeff07ae13488d946615a58ddc31a415f717d019edc6d30b9603d3e2a7b3de0ab7e0cf52dfee39373bc472fa997027d798d59f81d525a69ecf156e885fd1e2790924386b2230cc90e3b7adc95603ddcf4c40bdc72f22db0f216a99c371d3bf89cba6578c60699e8a0d536950203010001300d06092a864886f70d01010505000381810094a9b80e80691645dd42d6611775a855f71bcd4d77cb60a8e29404035a5e00b21bcc5d4a562482126bd91b6b0e50709377ceb9ef8c2efd12cc8b16afd9a159f350bb270b14204ff065d843832720702e28b41491fbc3a205f5f2f42526d67f17614d8a974de6487b2c866efede3b4e49a0f916baa3c1336fd2ee1b1629652049";	 Catch:{ Exception -> 0x00b0 }
        r7 = r7.equals(r2);	 Catch:{ Exception -> 0x00b0 }
        if (r7 != 0) goto L_0x00af;	 Catch:{ Exception -> 0x00b0 }
    L_0x0065:
        return r0;	 Catch:{ Exception -> 0x00b0 }
    L_0x0066:
        r3 = r7.getPackageName();	 Catch:{ Exception -> 0x00b0 }
        r5 = "com.tencent.tbs";	 Catch:{ Exception -> 0x00b0 }
        r3 = r3.equals(r5);	 Catch:{ Exception -> 0x00b0 }
        if (r3 == 0) goto L_0x007d;	 Catch:{ Exception -> 0x00b0 }
    L_0x0072:
        r7 = r2.toCharsString();	 Catch:{ Exception -> 0x00b0 }
        r7 = r7.equals(r4);	 Catch:{ Exception -> 0x00b0 }
        if (r7 != 0) goto L_0x00af;	 Catch:{ Exception -> 0x00b0 }
    L_0x007c:
        return r0;	 Catch:{ Exception -> 0x00b0 }
    L_0x007d:
        r3 = r7.getPackageName();	 Catch:{ Exception -> 0x00b0 }
        r4 = "com.qzone";	 Catch:{ Exception -> 0x00b0 }
        r3 = r3.equals(r4);	 Catch:{ Exception -> 0x00b0 }
        if (r3 == 0) goto L_0x0096;	 Catch:{ Exception -> 0x00b0 }
    L_0x0089:
        r7 = r2.toCharsString();	 Catch:{ Exception -> 0x00b0 }
        r2 = "308202ad30820216a00302010202044c26cea2300d06092a864886f70d010105050030819a310b3009060355040613023836311530130603550408130c4265696a696e672043697479311530130603550407130c4265696a696e67204369747931263024060355040a131d515a6f6e65205465616d206f662054656e63656e7420436f6d70616e7931183016060355040b130f54656e63656e7420436f6d70616e79311b301906035504031312416e64726f696420515a6f6e65205465616d301e170d3130303632373034303830325a170d3335303632313034303830325a30819a310b3009060355040613023836311530130603550408130c4265696a696e672043697479311530130603550407130c4265696a696e67204369747931263024060355040a131d515a6f6e65205465616d206f662054656e63656e7420436f6d70616e7931183016060355040b130f54656e63656e7420436f6d70616e79311b301906035504031312416e64726f696420515a6f6e65205465616d30819f300d06092a864886f70d010101050003818d003081890281810082d6aca037a9843fbbe88b6dd19f36e9c24ce174c1b398f3a529e2a7fe02de99c27539602c026edf96ad8d43df32a85458bca1e6fbf11958658a7d6751a1d9b782bf43a8c19bd1c06bdbfd94c0516326ae3cf638ac42bb470580e340c46e6f306a772c1ef98f10a559edf867f3f31fe492808776b7bd953b2cba2d2b2d66a44f0203010001300d06092a864886f70d0101050500038181006003b04a8a8c5be9650f350cda6896e57dd13e6e83e7f891fc70f6a3c2eaf75cfa4fc998365deabbd1b9092159edf4b90df5702a0d101f8840b5d4586eb92a1c3cd19d95fbc1c2ac956309eda8eef3944baf08c4a49d3b9b3ffb06bc13dab94ecb5b8eb74e8789aa0ba21cb567f538bbc59c2a11e6919924a24272eb79251677";	 Catch:{ Exception -> 0x00b0 }
        r7 = r7.equals(r2);	 Catch:{ Exception -> 0x00b0 }
        if (r7 != 0) goto L_0x00af;	 Catch:{ Exception -> 0x00b0 }
    L_0x0095:
        return r0;	 Catch:{ Exception -> 0x00b0 }
    L_0x0096:
        r7 = r7.getPackageName();	 Catch:{ Exception -> 0x00b0 }
        r3 = "com.tencent.qqpimsecure";	 Catch:{ Exception -> 0x00b0 }
        r7 = r7.equals(r3);	 Catch:{ Exception -> 0x00b0 }
        if (r7 == 0) goto L_0x00af;	 Catch:{ Exception -> 0x00b0 }
    L_0x00a2:
        r7 = r2.toCharsString();	 Catch:{ Exception -> 0x00b0 }
        r2 = "30820239308201a2a00302010202044c96f48f300d06092a864886f70d01010505003060310b300906035504061302434e310b300906035504081302474431123010060355040713094775616e677a686f753110300e060355040a130754656e63656e74310b3009060355040b130233473111300f0603550403130857696c736f6e57753020170d3130303932303035343334335a180f32303635303632333035343334335a3060310b300906035504061302434e310b300906035504081302474431123010060355040713094775616e677a686f753110300e060355040a130754656e63656e74310b3009060355040b130233473111300f0603550403130857696c736f6e577530819f300d06092a864886f70d010101050003818d0030818902818100b56e79dbb1185a79e52d792bb3d0bb3da8010d9b87da92ec69f7dc5ad66ab6bfdff2a6a1ed285dd2358f28b72a468be7c10a2ce30c4c27323ed4edcc936080e5bedc2cbbca0b7e879c08a631182793f44bb3ea284179b263410c298e5f6831032c9702ba4a74e2ccfc9ef857f12201451602fc8e774ac59d6398511586c83d1d0203010001300d06092a864886f70d0101050500038181002475615bb65b8d8786b890535802948840387d06b1692ff3ea47ef4c435719ba1865b81e6bfa6293ce31747c3cd6b34595b485cc1563fd90107ba5845c28b95c79138f0dec288940395bc10f92f2b69d8dc410999deb38900974ce9984b678030edfba8816582f56160d87e38641288d8588d2a31e20b89f223d788dd35cc9c8";	 Catch:{ Exception -> 0x00b0 }
        r7 = r7.equals(r2);	 Catch:{ Exception -> 0x00b0 }
        if (r7 != 0) goto L_0x00af;
    L_0x00ae:
        return r0;
    L_0x00af:
        return r1;
    L_0x00b0:
        r7 = "TbsInstaller";
        r1 = "TbsInstaller-installLocalTbsCore getPackageInfo fail";
        com.tencent.smtt.utils.TbsLog.i(r7, r1);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.f(android.content.Context):boolean");
    }

    public void g(android.content.Context r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance();	 Catch:{ all -> 0x0009 }
        r0 = r0.getTbsCoreLoadRenameFileLockEnable();	 Catch:{ all -> 0x0009 }
        goto L_0x000a;
    L_0x0009:
        r0 = 1;
    L_0x000a:
        if (r0 != 0) goto L_0x000d;
    L_0x000c:
        goto L_0x0014;
    L_0x000d:
        r0 = l;
        if (r0 == 0) goto L_0x0014;
    L_0x0011:
        com.tencent.smtt.utils.FileUtil.a(r2, r0);
    L_0x0014:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.g(android.content.Context):void");
    }

    boolean g(Context context, int i) {
        String str = "TbsInstaller";
        boolean z = false;
        try {
            File q;
            String str2;
            boolean isThirdPartyApp = TbsShareManager.isThirdPartyApp(context);
            if (!isThirdPartyApp) {
                q = q(context);
            } else if (TbsShareManager.j(context)) {
                q = new File(TbsShareManager.c(context));
                if (q.getAbsolutePath().contains(TbsConfig.APP_DEMO)) {
                    return true;
                }
            } else {
                TbsLog.e(str, "321");
                return false;
            }
            if (q != null) {
                Long[][] lArr = n;
                int length = lArr.length;
                int i2 = 0;
                while (i2 < length) {
                    Long[] lArr2 = lArr[i2];
                    if (i == lArr2[0].intValue()) {
                        File file = new File(q, "libmttwebview.so");
                        if (file.exists() && file.length() == lArr2[1].longValue()) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("check so success: ");
                            stringBuilder.append(i);
                            stringBuilder.append("; file: ");
                            stringBuilder.append(file);
                            TbsLog.d(str, stringBuilder.toString());
                            z = true;
                            return z;
                        }
                        if (!isThirdPartyApp) {
                            FileUtil.b(QbSdk.getTbsFolderDir(context));
                        }
                        a.set(Integer.valueOf(0));
                        str2 = "322";
                    } else {
                        i2++;
                    }
                }
                z = true;
                return z;
            }
            str2 = "323";
            TbsLog.e(str, str2);
        } catch (Throwable th) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ISTBSCORELEGAL exception getMessage is ");
            stringBuilder2.append(th.getMessage());
            TbsLog.e(str, stringBuilder2.toString());
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("ISTBSCORELEGAL exception getCause is ");
            stringBuilder2.append(th.getCause());
            TbsLog.e(str, stringBuilder2.toString());
        }
        return z;
    }

    int h(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.o.h(android.content.Context):int
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = 0;
        r1 = 0;
        r5 = r4.p(r5);
        r2 = new java.io.File;
        r3 = "tbs.conf";
        r2.<init>(r5, r3);
        r5 = r2.exists();
        if (r5 != 0) goto L_0x0014;
        return r0;
        r5 = new java.util.Properties;
        r5.<init>();
        r3 = new java.io.FileInputStream;
        r3.<init>(r2);
        r2 = new java.io.BufferedInputStream;
        r2.<init>(r3);
        r5.load(r2);
        r2.close();
        r1 = "tbs_core_version";
        r5 = r5.getProperty(r1);
        if (r5 != 0) goto L_0x0035;
        r2.close();
        return r0;
        r5 = java.lang.Integer.parseInt(r5);
        r2.close();
        return r5;
        r5 = move-exception;
        r1 = r2;
        goto L_0x0043;
        r1 = r2;
        goto L_0x004a;
        r5 = move-exception;
        if (r1 == 0) goto L_0x0048;
        r1.close();
        throw r5;
        if (r1 == 0) goto L_0x004f;
        r1.close();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.h(android.content.Context):int");
    }

    int i(Context context) {
        StringBuilder stringBuilder;
        Exception e;
        StringBuilder stringBuilder2;
        Throwable th;
        String str = "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=";
        String str2 = "TbsInstaller";
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(q(context), "tbs.conf");
            if (!file.exists()) {
                return 0;
            }
            Properties properties = new Properties();
            InputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                properties.load(bufferedInputStream2);
                bufferedInputStream2.close();
                String property = properties.getProperty("tbs_core_version");
                if (property == null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e2) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(e2.toString());
                        TbsLog.i(str2, stringBuilder.toString());
                    }
                    return 0;
                }
                int parseInt = Integer.parseInt(property);
                if (o == 0) {
                    o = parseInt;
                }
                try {
                    bufferedInputStream2.close();
                } catch (IOException e3) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(e3.toString());
                    TbsLog.i(str2, stringBuilder.toString());
                }
                return parseInt;
            } catch (Exception e4) {
                e = e4;
                bufferedInputStream = bufferedInputStream2;
                try {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("TbsInstaller--getTbsCoreInstalledVerInNolock Exception=");
                    stringBuilder2.append(e.toString());
                    TbsLog.i(str2, stringBuilder2.toString());
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e22) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str);
                            stringBuilder.append(e22.toString());
                            TbsLog.i(str2, stringBuilder.toString());
                        }
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e32) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str);
                            stringBuilder.append(e32.toString());
                            TbsLog.i(str2, stringBuilder.toString());
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TbsInstaller--getTbsCoreInstalledVerInNolock Exception=");
            stringBuilder2.append(e.toString());
            TbsLog.i(str2, stringBuilder2.toString());
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
            return 0;
        }
    }

    int j(Context context) {
        int i = o;
        return i != 0 ? i : i(context);
    }

    void k(Context context) {
        if (o == 0) {
            o = i(context);
        }
    }

    boolean l(Context context) {
        return new File(q(context), "tbs.conf").exists();
    }

    int m(Context context) {
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2;
        Throwable th;
        Exception e;
        StringBuilder stringBuilder3;
        String str = "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=";
        String str2 = "TbsRenameLock.unlock exception: ";
        if (!t(context)) {
            return -1;
        }
        boolean tryLock = i.tryLock();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("TbsInstaller--getTbsCoreInstalledVerWithLock locked=");
        stringBuilder4.append(tryLock);
        String str3 = "TbsInstaller";
        TbsLog.i(str3, stringBuilder4.toString());
        if (tryLock) {
            BufferedInputStream bufferedInputStream = null;
            try {
                File file = new File(q(context), "tbs.conf");
                if (file.exists()) {
                    Properties properties = new Properties();
                    InputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                    try {
                        properties.load(bufferedInputStream2);
                        bufferedInputStream2.close();
                        String property = properties.getProperty("tbs_core_version");
                        if (property == null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e2) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str);
                                stringBuilder.append(e2.toString());
                                TbsLog.i(str3, stringBuilder.toString());
                            }
                            try {
                                if (i.isHeldByCurrentThread()) {
                                    i.unlock();
                                }
                            } catch (Throwable th2) {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append(str2);
                                stringBuilder2.append(th2);
                                TbsLog.e(str3, stringBuilder2.toString());
                            }
                            b();
                            return 0;
                        }
                        a.set(Integer.valueOf(Integer.parseInt(property)));
                        int intValue = ((Integer) a.get()).intValue();
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e3) {
                            stringBuilder4 = new StringBuilder();
                            stringBuilder4.append(str);
                            stringBuilder4.append(e3.toString());
                            TbsLog.i(str3, stringBuilder4.toString());
                        }
                        try {
                            if (i.isHeldByCurrentThread()) {
                                i.unlock();
                            }
                        } catch (Throwable th3) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(str2);
                            stringBuilder.append(th3);
                            TbsLog.e(str3, stringBuilder.toString());
                        }
                        b();
                        return intValue;
                    } catch (Exception e4) {
                        e = e4;
                        bufferedInputStream = bufferedInputStream2;
                        try {
                            stringBuilder3 = new StringBuilder();
                            stringBuilder3.append("TbsInstaller--getTbsCoreInstalledVerWithLock Exception=");
                            stringBuilder3.append(e.toString());
                            TbsLog.i(str3, stringBuilder3.toString());
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e22) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(str);
                                    stringBuilder.append(e22.toString());
                                    TbsLog.i(str3, stringBuilder.toString());
                                }
                            }
                            try {
                                if (i.isHeldByCurrentThread()) {
                                    i.unlock();
                                }
                            } catch (Throwable th22) {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append(str2);
                                stringBuilder2.append(th22);
                                TbsLog.e(str3, stringBuilder2.toString());
                            }
                            b();
                            return 0;
                        } catch (Throwable th4) {
                            th22 = th4;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e32) {
                                    stringBuilder4 = new StringBuilder();
                                    stringBuilder4.append(str);
                                    stringBuilder4.append(e32.toString());
                                    TbsLog.i(str3, stringBuilder4.toString());
                                }
                            }
                            try {
                                if (i.isHeldByCurrentThread()) {
                                    i.unlock();
                                }
                            } catch (Throwable th32) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str2);
                                stringBuilder.append(th32);
                                TbsLog.e(str3, stringBuilder.toString());
                            }
                            b();
                            throw th22;
                        }
                    } catch (Throwable th5) {
                        th22 = th5;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        if (i.isHeldByCurrentThread()) {
                            i.unlock();
                        }
                        b();
                        throw th22;
                    }
                }
                try {
                    if (i.isHeldByCurrentThread()) {
                        i.unlock();
                    }
                } catch (Throwable th222) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str2);
                    stringBuilder2.append(th222);
                    TbsLog.e(str3, stringBuilder2.toString());
                }
                b();
                return 0;
            } catch (Exception e5) {
                e = e5;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("TbsInstaller--getTbsCoreInstalledVerWithLock Exception=");
                stringBuilder3.append(e.toString());
                TbsLog.i(str3, stringBuilder3.toString());
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (i.isHeldByCurrentThread()) {
                    i.unlock();
                }
                b();
                return 0;
            }
        }
        b();
        return 0;
    }

    public boolean n(android.content.Context r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = "TbsInstaller";
        r1 = "TbsInstaller--coreShareCopyToDecouple #0";
        com.tencent.smtt.utils.TbsLog.i(r0, r1);
        r1 = r5.q(r6);
        r2 = r5.p(r6);
        r3 = 1;
        com.tencent.smtt.utils.FileUtil.a(r2, r3);	 Catch:{ Exception -> 0x0024 }
        r4 = new com.tencent.smtt.sdk.o$5;	 Catch:{ Exception -> 0x0024 }
        r4.<init>(r5);	 Catch:{ Exception -> 0x0024 }
        com.tencent.smtt.utils.FileUtil.a(r1, r2, r4);	 Catch:{ Exception -> 0x0024 }
        com.tencent.smtt.sdk.TbsShareManager.b(r6);	 Catch:{ Exception -> 0x0024 }
        r6 = "TbsInstaller--coreShareCopyToDecouple success!!!";
        com.tencent.smtt.utils.TbsLog.i(r0, r6);
        return r3;
    L_0x0024:
        r6 = 0;
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.o.n(android.content.Context):boolean");
    }

    void o(Context context) {
        TbsLog.i("TbsInstaller", "TbsInstaller--cleanStatusAndTmpDir");
        m.a(context).a(0);
        m.a(context).b(0);
        m.a(context).d(0);
        m.a(context).a("incrupdate_retry_num", 0);
        if (!TbsDownloader.a(context)) {
            m.a(context).c(0, -1);
            m.a(context).a("");
            m.a(context).a("copy_retry_num", 0);
            m.a(context).c(-1);
            m.a(context).a(0, -1);
            FileUtil.a(f(context, 0), true);
            FileUtil.a(f(context, 1), true);
        }
    }

    File p(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share_decouple");
        return (file.isDirectory() || file.mkdir()) ? file : null;
    }

    File q(Context context) {
        return b(null, context);
    }

    File r(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "share");
        return (file.isDirectory() || file.mkdir()) ? file : null;
    }

    synchronized boolean t(Context context) {
        if (this.e > 0) {
            TbsLog.i("TbsInstaller", "getTbsInstallingFileLock success,is cached= true");
            this.e++;
            return true;
        }
        this.g = FileUtil.b(context, true, "tbslock.txt");
        if (this.g != null) {
            this.f = FileUtil.a(context, this.g);
            if (this.f == null) {
                TbsLog.i("TbsInstaller", "getTbsInstallingFileLock tbsFileLockFileLock == null");
                return false;
            }
            TbsLog.i("TbsInstaller", "getTbsInstallingFileLock success,is cached= false");
            this.e++;
            return true;
        }
        TbsLog.i("TbsInstaller", "getTbsInstallingFileLock get install fos failed");
        return false;
    }
}
