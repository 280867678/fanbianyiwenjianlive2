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
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.C4876b;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import dalvik.system.DexClassLoader;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.util.Properties;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.tencent.smtt.sdk.m */
/* loaded from: classes2.dex */
public class C4828m {

    /* renamed from: d */
    public static C4828m f33562d;

    /* renamed from: f */
    public FileLock f33571f;

    /* renamed from: g */
    public FileOutputStream f33572g;

    /* renamed from: i */
    public static final ReentrantLock f33563i = new ReentrantLock();

    /* renamed from: j */
    public static final Lock f33564j = new ReentrantLock();

    /* renamed from: l */
    public static FileLock f33565l = null;

    /* renamed from: a */
    public static ThreadLocal<Integer> f33559a = new ThreadLocal<Integer>() { // from class: com.tencent.smtt.sdk.m.1
        /* renamed from: a */
        public Integer initialValue() {
            return 0;
        }
    };

    /* renamed from: m */
    public static Handler f33566m = null;

    /* renamed from: n */
    public static final Long[][] f33567n = {new Long[]{44006L, 39094008L}, new Long[]{44005L, 39094008L}, new Long[]{43910L, 38917816L}, new Long[]{44027L, 39094008L}, new Long[]{44028L, 39094008L}, new Long[]{44029L, 39094008L}, new Long[]{44030L, 39094008L}, new Long[]{44032L, 39094008L}, new Long[]{44033L, 39094008L}, new Long[]{44034L, 39094008L}, new Long[]{43909L, 38917816L}};

    /* renamed from: b */
    public static boolean f33560b = false;

    /* renamed from: c */
    public static final FileFilter f33561c = new FileFilter() { // from class: com.tencent.smtt.sdk.m.2
        @Override // java.io.FileFilter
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

    /* renamed from: o */
    public static int f33568o = 0;

    /* renamed from: p */
    public static boolean f33569p = false;

    /* renamed from: e */
    public int f33570e = 0;

    /* renamed from: h */
    public boolean f33573h = false;

    /* renamed from: k */
    public boolean f33574k = false;

    public C4828m() {
        if (f33566m == null) {
            f33566m = new Handler(HandlerThreadC4827l.m7955a().getLooper()) { // from class: com.tencent.smtt.sdk.m.3
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    QbSdk.setTBSInstallingStatus(true);
                    int i = message.what;
                    if (i == 1) {
                        TbsLog.m7612i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE");
                        Object[] objArr = (Object[]) message.obj;
                        C4828m.this.m7920b((Context) objArr[0], (String) objArr[1], ((Integer) objArr[2]).intValue());
                    } else if (i == 2) {
                        TbsLog.m7612i("TbsInstaller", "TbsInstaller--handleMessage--MSG_COPY_TBS_CORE");
                        Object[] objArr2 = (Object[]) message.obj;
                        C4828m.this.m7943a((Context) objArr2[0], (Context) objArr2[1], ((Integer) objArr2[2]).intValue());
                    } else if (i == 3) {
                        TbsLog.m7612i("TbsInstaller", "TbsInstaller--handleMessage--MSG_INSTALL_TBS_CORE_EX");
                        Object[] objArr3 = (Object[]) message.obj;
                        C4828m.this.m7924b((Context) objArr3[0], (Bundle) objArr3[1]);
                    } else if (i == 4) {
                        TbsLog.m7612i("TbsInstaller", "TbsInstaller--handleMessage--MSG_UNZIP_TBS_CORE");
                        Object[] objArr4 = (Object[]) message.obj;
                        C4828m.this.m7922b((Context) objArr4[0], (File) objArr4[1], ((Integer) objArr4[2]).intValue());
                        QbSdk.setTBSInstallingStatus(false);
                        super.handleMessage(message);
                    }
                }
            };
        }
    }

    /* renamed from: A */
    private void m7954A(Context context) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--deleteOldCore");
        FileUtil.m7642a(m7885q(context), false);
    }

    /* renamed from: B */
    private void m7953B(Context context) {
        int i;
        TbsLogReport tbsLogReport;
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--renameShareDir");
        File f = m7902f(context, 0);
        File q = m7885q(context);
        if (f == null || q == null) {
            TbsLog.m7612i("TbsInstaller", "renameTbsCoreShareDir return,tmpTbsCoreUnzipDir=" + f + "tbsSharePath=" + q);
            return;
        }
        boolean renameTo = f.renameTo(q);
        TbsLog.m7612i("TbsInstaller", "renameTbsCoreShareDir rename success=" + renameTo);
        if (context != null && TbsConfig.APP_WX.equals(context.getApplicationContext().getApplicationInfo().packageName)) {
            if (renameTo) {
                tbsLogReport = TbsLogReport.getInstance(context);
                i = TbsListener.ErrorCode.RENAME_SUCCESS;
            } else {
                tbsLogReport = TbsLogReport.getInstance(context);
                i = TbsListener.ErrorCode.RENAME_FAIL;
            }
            tbsLogReport.setInstallErrorCode(i, " ");
        }
        m7898g(context, false);
    }

    /* renamed from: C */
    private void m7952C(Context context) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--renameTbsCoreCopyDir");
        File f = m7902f(context, 1);
        File q = m7885q(context);
        if (f != null && q != null) {
            f.renameTo(q);
            m7898g(context, false);
        }
    }

    /* renamed from: D */
    private void m7951D(Context context) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--renameTbsTpatchCoreDir");
        File f = m7902f(context, 5);
        File q = m7885q(context);
        if (f != null && q != null) {
            f.renameTo(q);
            m7898g(context, false);
        }
    }

    /* renamed from: E */
    private void m7950E(Context context) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--clearNewTbsCore");
        File f = m7902f(context, 0);
        if (f != null) {
            FileUtil.m7642a(f, false);
        }
        C4826k.m7971a(context).m7961c(0, 5);
        C4826k.m7971a(context).m7962c(-1);
        QbSdk.m8199a(context, "TbsInstaller::clearNewTbsCore forceSysWebViewInner!");
    }

    /* renamed from: a */
    public static synchronized C4828m m7949a() {
        C4828m mVar;
        synchronized (C4828m.class) {
            if (f33562d == null) {
                synchronized (C4828m.class) {
                    if (f33562d == null) {
                        f33562d = new C4828m();
                    }
                }
            }
            mVar = f33562d;
        }
        return mVar;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:12:0x0074
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private void m7948a(int r6, java.lang.String r7, android.content.Context r8) {
        /*
            r5 = this;
            java.io.File r6 = new java.io.File
            r6.<init>(r7)
            r6.delete()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "Local tbs apk("
            r6.append(r0)
            r6.append(r7)
            java.lang.String r7 = ") is deleted!"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r7 = 1
            java.lang.String r0 = "TbsInstaller"
            com.tencent.smtt.utils.TbsLog.m7611i(r0, r6, r7)
            java.io.File r6 = com.tencent.smtt.sdk.QbSdk.getTbsFolderDir(r8)
            java.io.File r8 = new java.io.File
            java.lang.String r1 = "core_unzip_tmp"
            r8.<init>(r6, r1)
            boolean r6 = r8.canRead()
            if (r6 == 0) goto Laf
            java.io.File r6 = new java.io.File
            java.lang.String r1 = "tbs.conf"
            r6.<init>(r8, r1)
            java.util.Properties r8 = new java.util.Properties
            r8.<init>()
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L7f
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L7f
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L7f
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L7f
            r8.load(r3)     // Catch: java.lang.Throwable -> L7a
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L7a
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L7a
            java.io.BufferedOutputStream r6 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L7a
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = "tbs_local_installation"
            java.lang.String r4 = "true"
            r8.setProperty(r2, r4)     // Catch: java.lang.Throwable -> L77
            r8.store(r6, r1)     // Catch: java.lang.Throwable -> L77
            java.lang.String r8 = "TBS_LOCAL_INSTALLATION is set!"
            com.tencent.smtt.utils.TbsLog.m7611i(r0, r8, r7)     // Catch: java.lang.Throwable -> L77
            r6.close()     // Catch: java.io.IOException -> L6c
            goto L70
        L6c:
            r6 = move-exception
            r6.printStackTrace()
        L70:
            r3.close()     // Catch: java.io.IOException -> L94
            goto Laf
        L74:
            r7 = move-exception
            r1 = r6
            goto L9a
        L77:
            r7 = move-exception
            r1 = r6
            goto L81
        L7a:
            r7 = move-exception
            goto L81
        L7c:
            r7 = move-exception
            r3 = r1
            goto L9a
        L7f:
            r7 = move-exception
            r3 = r1
        L81:
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L99
            if (r1 == 0) goto L8e
            r1.close()     // Catch: java.io.IOException -> L8a
            goto L8e
        L8a:
            r6 = move-exception
            r6.printStackTrace()
        L8e:
            if (r3 == 0) goto Laf
            r3.close()     // Catch: java.io.IOException -> L94
            goto Laf
        L94:
            r6 = move-exception
            r6.printStackTrace()
            goto Laf
        L99:
            r7 = move-exception
        L9a:
            if (r1 == 0) goto La4
            r1.close()     // Catch: java.io.IOException -> La0
            goto La4
        La0:
            r6 = move-exception
            r6.printStackTrace()
        La4:
            if (r3 == 0) goto Lae
            r3.close()     // Catch: java.io.IOException -> Laa
            goto Lae
        Laa:
            r6 = move-exception
            r6.printStackTrace()
        Lae:
            throw r7
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4828m.m7948a(int, java.lang.String, android.content.Context):void");
    }

    /* renamed from: a */
    public static void m7947a(Context context) {
        String str;
        if (!m7880v(context)) {
            if (m7938a(context, "core_unzip_tmp")) {
                TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_TBS_UNZIP_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_UNZIP_FOLDER_NAME";
            } else if (m7938a(context, "core_share_backup_tmp")) {
                TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_BACKUP_TBSCORE_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_BACKUP_TBSCORE_FOLDER_NAME";
            } else if (m7938a(context, "core_copy_tmp")) {
                TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, new Throwable("TMP_TBS_COPY_FOLDER_NAME"));
                str = "TbsInstaller-UploadIfTempCoreExistConfError INFO_TEMP_CORE_EXIST_CONF_ERROR TMP_TBS_COPY_FOLDER_NAME";
            } else {
                return;
            }
            TbsLog.m7614e("TbsInstaller", str);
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
    @android.annotation.TargetApi(11)
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7943a(android.content.Context r22, android.content.Context r23, int r24) {
        /*
            Method dump skipped, instructions count: 1408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4828m.m7943a(android.content.Context, android.content.Context, int):void");
    }

    /* renamed from: a */
    private boolean m7941a(Context context, File file) {
        return m7939a(context, file, false);
    }

    /* renamed from: a */
    private boolean m7939a(Context context, File file, boolean z) {
        TbsDownloadConfig tbsDownloadConfig;
        int i;
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-unzipTbs start");
        if (!FileUtil.m7625c(file)) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.APK_INVALID, "apk is invalid!");
            tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
            i = -520;
        } else {
            try {
                File tbsFolderDir = QbSdk.getTbsFolderDir(context);
                File file2 = z ? new File(tbsFolderDir, "core_share_decouple") : new File(tbsFolderDir, "core_unzip_tmp");
                if (file2.exists() && !TbsDownloader.m8174a(context)) {
                    FileUtil.m7630b(file2);
                }
            } catch (Throwable th) {
                TbsLog.m7614e("TbsInstaller", "TbsInstaller-unzipTbs -- delete unzip folder if exists exception" + Log.getStackTraceString(th));
            }
            File f = z ? m7902f(context, 2) : m7902f(context, 0);
            if (f == null) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_DIR_ERROR, "tmp unzip dir is null!");
                tbsDownloadConfig = TbsDownloadConfig.getInstance(context);
                i = -521;
            } else {
                boolean z2 = true;
                try {
                    FileUtil.m7646a(f);
                    if (z) {
                        FileUtil.m7642a(f, true);
                    }
                    boolean a = FileUtil.m7645a(file, f);
                    if (a) {
                        a = m7931a(f, context);
                    }
                    if (z) {
                        for (String str : f.list()) {
                            File file3 = new File(f, str);
                            if (file3.getName().endsWith(".dex")) {
                                file3.delete();
                            }
                        }
                        try {
                            new File(m7883s(context), "x5.tbs").delete();
                        } catch (Exception unused) {
                        }
                    }
                    if (!a) {
                        FileUtil.m7630b(f);
                        TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-522);
                        TbsLog.m7614e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#1! exist:" + f.exists());
                    } else {
                        m7898g(context, true);
                        if (z) {
                            File p = m7886p(context);
                            FileUtil.m7642a(p, true);
                            f.renameTo(p);
                            TbsShareManager.m8102b(context);
                        }
                    }
                    return a;
                } catch (IOException e) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_IO_ERROR, e);
                    if (f == null || !f.exists()) {
                        z2 = false;
                    }
                    if (z2 && f != null) {
                        try {
                            FileUtil.m7630b(f);
                            TbsLog.m7614e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + f.exists());
                        } catch (Throwable th2) {
                            TbsLog.m7614e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:" + Log.getStackTraceString(th2));
                        }
                    }
                    return false;
                } catch (Exception e2) {
                    TbsDownloadConfig.getInstance(context).setInstallInterruptCode(-523);
                    TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, e2);
                    if (f == null || !f.exists()) {
                        z2 = false;
                    }
                    if (z2 && f != null) {
                        try {
                            FileUtil.m7630b(f);
                            TbsLog.m7614e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exist:" + f.exists());
                        } catch (Throwable th3) {
                            TbsLog.m7614e("TbsInstaller", "copyFileIfChanged -- delete tmpTbsCoreUnzipDir#2! exception:" + Log.getStackTraceString(th3));
                        }
                    }
                    return false;
                } finally {
                    TbsLog.m7612i("TbsInstaller", "TbsInstaller-unzipTbs done");
                }
            }
        }
        tbsDownloadConfig.setInstallInterruptCode(i);
        return false;
    }

    /* renamed from: a */
    public static boolean m7938a(Context context, String str) {
        String str2;
        File file = new File(QbSdk.getTbsFolderDir(context), str);
        if (!file.exists()) {
            str2 = "TbsInstaller-isPrepareTbsCore, #1";
        } else if (!new File(file, "tbs.conf").exists()) {
            str2 = "TbsInstaller-isPrepareTbsCore, #2";
        } else {
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-isPrepareTbsCore, #3");
            return true;
        }
        TbsLog.m7612i("TbsInstaller", str2);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m7931a(java.io.File r13, android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4828m.m7931a(java.io.File, android.content.Context):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:236:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @android.annotation.TargetApi(11)
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7920b(android.content.Context r18, java.lang.String r19, int r20) {
        /*
            Method dump skipped, instructions count: 1696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4828m.m7920b(android.content.Context, java.lang.String, int):void");
    }

    /* renamed from: b */
    private boolean m7923b(Context context, File file) {
        try {
            File[] listFiles = file.listFiles(new FileFilter() { // from class: com.tencent.smtt.sdk.m.6
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    return file2.getName().endsWith(".jar");
                }
            });
            int length = listFiles.length;
            if (Build.VERSION.SDK_INT < 16 && context.getPackageName() != null && context.getPackageName().equalsIgnoreCase(TbsConfig.APP_DEMO)) {
                try {
                    Thread.sleep(5000L);
                } catch (Exception unused) {
                }
            }
            ClassLoader classLoader = context.getClassLoader();
            for (int i = 0; i < length; i++) {
                TbsLog.m7612i("TbsInstaller", "jarFile: " + listFiles[i].getAbsolutePath());
                new DexClassLoader(listFiles[i].getAbsolutePath(), file.getAbsolutePath(), null, classLoader);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOPT_EXCEPTION, e.toString());
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
            return false;
        }
    }

    /* renamed from: c */
    private int m7915c(Context context, Bundle bundle) {
        TbsLogReport tbsLogReport;
        int i;
        try {
            Bundle a = QbSdk.m8200a(context, bundle);
            TbsLog.m7612i("TbsInstaller", "tpatch finished,ret is" + a);
            int i2 = a.getInt("patch_result");
            if (i2 == 0) {
                String string = bundle.getString("new_apk_location");
                int i3 = bundle.getInt("new_core_ver");
                int a2 = m7932a(new File(string));
                if (i3 != a2) {
                    TbsLog.m7612i("TbsInstaller", "version not equals!!!" + i3 + "patchVersion:" + a2);
                    TbsLogReport tbsLogReport2 = TbsLogReport.getInstance(context);
                    tbsLogReport2.setInstallErrorCode(TbsListener.ErrorCode.TPATCH_VERSION_FAILED, "version=" + i3 + ",patchVersion=" + a2);
                    return 1;
                }
                File file = new File(bundle.getString("backup_apk"));
                String a3 = C4876b.m7589a(context, true, file);
                if (!"3082023f308201a8a00302010202044c46914a300d06092a864886f70d01010505003064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f301e170d3130303732313036313835305a170d3430303731333036313835305a3064310b30090603550406130238363110300e060355040813074265696a696e673110300e060355040713074265696a696e673110300e060355040a130754656e63656e74310c300a060355040b13035753443111300f0603550403130873616d75656c6d6f30819f300d06092a864886f70d010101050003818d0030818902818100c209077044bd0d63ea00ede5b839914cabcc912a87f0f8b390877e0f7a2583f0d5933443c40431c35a4433bc4c965800141961adc44c9625b1d321385221fd097e5bdc2f44a1840d643ab59dc070cf6c4b4b4d98bed5cbb8046e0a7078ae134da107cdf2bfc9b440fe5cb2f7549b44b73202cc6f7c2c55b8cfb0d333a021f01f0203010001300d06092a864886f70d010105050003818100b007db9922774ef4ccfee81ba514a8d57c410257e7a2eba64bfa17c9e690da08106d32f637ac41fbc9f205176c71bde238c872c3ee2f8313502bee44c80288ea4ef377a6f2cdfe4d3653c145c4acfedbfbadea23b559d41980cc3cdd35d79a68240693739aabf5c5ed26148756cf88264226de394c8a24ac35b712b120d4d23a".equals(a3)) {
                    TbsLog.m7612i("TbsInstaller", "tpatch sig not equals!!!" + file + "signature:" + a3);
                    TbsLogReport tbsLogReport3 = TbsLogReport.getInstance(context);
                    tbsLogReport3.setInstallErrorCode(TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, "version=" + i3 + ",patchVersion=" + a2);
                    FileUtil.m7630b(file);
                    return 0;
                }
                if (TbsDownloader.m8174a(context)) {
                    TbsLog.m7612i("TbsInstaller", "Tpatch decouple success!");
                    tbsLogReport = TbsLogReport.getInstance(context);
                    i = TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS;
                } else {
                    TbsLog.m7612i("TbsInstaller", "Tpatch success!");
                    tbsLogReport = TbsLogReport.getInstance(context);
                    i = TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS;
                }
                tbsLogReport.setInstallErrorCode(i, "");
                return 0;
            }
            String string2 = bundle.getString("new_apk_location");
            if (!TextUtils.isEmpty(string2)) {
                FileUtil.m7630b(new File(string2));
            }
            TbsLogReport tbsLogReport4 = TbsLogReport.getInstance(context);
            tbsLogReport4.setInstallErrorCode(i2, "tpatch fail,patch error_code=" + i2);
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport tbsLogReport5 = TbsLogReport.getInstance(context);
            tbsLogReport5.setInstallErrorCode(TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, "patch exception" + Log.getStackTraceString(e));
            return 1;
        }
    }

    /* renamed from: c */
    private boolean m7914c(Context context, File file) {
        File[] listFiles;
        try {
            File file2 = new File(file, "tbs_sdk_extension_dex.jar");
            File file3 = new File(file, "tbs_sdk_extension_dex.dex");
            new DexClassLoader(file2.getAbsolutePath(), file.getAbsolutePath(), null, context.getClassLoader());
            String a = C4809c.m8043a(context, file3.getAbsolutePath());
            if (TextUtils.isEmpty(a)) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, "can not find oat command");
                return false;
            }
            for (File file4 : file.listFiles(new FileFilter() { // from class: com.tencent.smtt.sdk.m.7
                @Override // java.io.FileFilter
                public boolean accept(File file5) {
                    return file5.getName().endsWith(".jar");
                }
            })) {
                String substring = file4.getName().substring(0, file4.getName().length() - 4);
                Runtime.getRuntime().exec("/system/bin/dex2oat " + a.replaceAll("tbs_sdk_extension_dex", substring) + " --dex-location=" + m7949a().m7885q(context) + File.separator + substring + ".jar").waitFor();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.DEXOAT_EXCEPTION, e);
            return false;
        }
    }

    /* renamed from: c */
    private synchronized boolean m7912c(Context context, boolean z) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch");
        boolean z2 = false;
        if (!m7882t(context)) {
            return false;
        }
        boolean tryLock = f33563i.tryLock();
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch Locked =" + tryLock);
        if (tryLock) {
            int b = C4826k.m7971a(context).m7964b("tpatch_status");
            int a = m7929a(false, context);
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch copyStatus =" + b);
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer =" + a);
            if (b == 1) {
                if (a == 0) {
                    TbsLog.m7611i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer = 0", true);
                } else if (z) {
                    TbsLog.m7611i("TbsInstaller", "TbsInstaller-enableTbsCoreFromTpatch tbsCoreInstalledVer != 0", true);
                }
                m7877y(context);
                z2 = true;
            }
            f33563i.unlock();
        }
        m7928b();
        return z2;
    }

    /* renamed from: d */
    private synchronized boolean m7908d(Context context, boolean z) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy");
        boolean z2 = false;
        try {
        } catch (Throwable th) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.COPY_EXCEPTION, th.toString());
            QbSdk.m8199a(context, "TbsInstaller::enableTbsCoreFromCopy exception:" + Log.getStackTraceString(th));
        }
        if (!m7882t(context)) {
            return false;
        }
        boolean tryLock = f33563i.tryLock();
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy Locked =" + tryLock);
        if (tryLock) {
            int b = C4826k.m7971a(context).m7964b("copy_status");
            int a = m7929a(false, context);
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy copyStatus =" + b);
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer =" + a);
            if (b == 1) {
                if (a == 0) {
                    TbsLog.m7611i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer = 0", true);
                } else if (z) {
                    TbsLog.m7611i("TbsInstaller", "TbsInstaller-enableTbsCoreFromCopy tbsCoreInstalledVer != 0", true);
                }
                m7876z(context);
                z2 = true;
            }
            f33563i.unlock();
        }
        m7928b();
        return z2;
    }

    /* renamed from: e */
    private boolean m7905e(Context context, String str) {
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
    private synchronized boolean m7904e(Context context, boolean z) {
        if (context != null) {
            if (TbsConfig.APP_WX.equals(context.getApplicationContext().getApplicationInfo().packageName)) {
                TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.INSTALL_FROM_UNZIP, " ");
            }
        }
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip canRenameTmpDir =" + z);
        TbsLog.m7612i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #1 ");
        boolean z2 = false;
        try {
        } catch (Exception e) {
            QbSdk.m8199a(context, "TbsInstaller::enableTbsCoreFromUnzip Exception: " + e);
            e.printStackTrace();
        }
        if (!m7882t(context)) {
            return false;
        }
        TbsLog.m7612i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #2 ");
        boolean tryLock = f33563i.tryLock();
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip locked=" + tryLock);
        if (tryLock) {
            try {
                int c = C4826k.m7971a(context).m7963c();
                TbsLog.m7612i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip installStatus=" + c);
                int a = m7929a(false, context);
                if (c == 2) {
                    TbsLog.m7612i("TbsInstaller", "Tbsinstaller enableTbsCoreFromUnzip #4 ");
                    if (a == 0) {
                        TbsLog.m7611i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer = 0", false);
                    } else if (z) {
                        TbsLog.m7611i("TbsInstaller", "TbsInstaller-enableTbsCoreFromUnzip tbsCoreInstalledVer != 0", false);
                    }
                    m7878x(context);
                    z2 = true;
                }
                f33563i.unlock();
            } catch (Throwable th) {
                f33563i.unlock();
                throw th;
            }
        }
        m7928b();
        return z2;
    }

    /* renamed from: f */
    private synchronized boolean m7901f(Context context, boolean z) {
        return false;
    }

    /* renamed from: g */
    private void m7898g(Context context, boolean z) {
        if (context == null) {
            TbsLogReport.getInstance(context).setInstallErrorCode(TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, "setTmpFolderCoreToRead context is null");
            return;
        }
        try {
            File file = new File(QbSdk.getTbsFolderDir(context), "tmp_folder_core_to_read.conf");
            if (!z) {
                FileUtil.m7630b(file);
            } else if (!file.exists()) {
                file.createNewFile();
            }
        } catch (Exception e) {
            TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
            tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, "setTmpFolderCoreToRead Exception message is " + e.getMessage() + " Exception cause is " + e.getCause());
        }
    }

    /* renamed from: h */
    private void m7896h(Context context, int i) {
        TbsLog.m7612i("TbsInstaller", "proceedTpatchStatus,result=" + i);
        if (i == 0) {
            if (TbsDownloader.m8174a(context)) {
                m7894i(context, 6);
            } else {
                m7898g(context, true);
                C4826k.m7971a(context).m7965b(TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0), 1);
            }
        }
        QbSdk.setTBSInstallingStatus(false);
    }

    /* renamed from: i */
    private void m7894i(Context context, int i) {
        File f = m7949a().m7902f(context, i);
        m7949a().m7898g(context, true);
        File p = m7886p(context);
        FileUtil.m7642a(p, true);
        f.renameTo(p);
        TbsShareManager.m8102b(context);
    }

    /* renamed from: j */
    private boolean m7892j(Context context, int i) {
        File file;
        boolean z;
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-doTbsDexOpt start - dirMode: " + i);
        boolean z2 = false;
        try {
            if (i != 0) {
                if (i == 1) {
                    file = m7902f(context, 1);
                } else if (i != 2) {
                    TbsLog.m7614e("TbsInstaller", "doDexoptOrDexoat mode error: " + i);
                    return false;
                } else {
                    file = m7885q(context);
                }
            } else if (TbsDownloader.m8174a(context)) {
                return true;
            } else {
                file = m7902f(context, 0);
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
        if (z2 && m7914c(context, file)) {
            TbsLog.m7612i("TbsInstaller", "doTbsDexOpt -- doDexoatForArtVm");
            return true;
        } else if (z) {
            TbsLog.m7612i("TbsInstaller", "doTbsDexOpt -- is ART mode, skip!");
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-doTbsDexOpt done");
            return true;
        } else {
            TbsLog.m7612i("TbsInstaller", "doTbsDexOpt -- doDexoptForDavlikVM");
            return m7923b(context, file);
        }
    }

    /* renamed from: s */
    public static File m7883s(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_private");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* renamed from: u */
    private int m7881u(Context context) {
        boolean z = true;
        if (C4826k.m7971a(context).m7959d() != 1) {
            z = false;
        }
        boolean a = TbsDownloader.m8174a(context);
        if (z) {
            return a ? TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS : TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS;
        }
        if (a) {
            return TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS;
        }
        return 200;
    }

    /* renamed from: v */
    public static boolean m7880v(Context context) {
        String str;
        if (context == null) {
            str = "TbsInstaller-getTmpFolderCoreToRead, #1";
        } else {
            try {
                if (new File(QbSdk.getTbsFolderDir(context), "tmp_folder_core_to_read.conf").exists()) {
                    TbsLog.m7612i("TbsInstaller", "TbsInstaller-getTmpFolderCoreToRead, #2");
                    return true;
                }
                TbsLog.m7612i("TbsInstaller", "TbsInstaller-getTmpFolderCoreToRead, #3");
                return false;
            } catch (Exception unused) {
                str = "TbsInstaller-getTmpFolderCoreToRead, #4";
            }
        }
        TbsLog.m7612i("TbsInstaller", str);
        return true;
    }

    /* renamed from: w */
    private boolean m7879w(Context context) {
        boolean z;
        TbsLog.m7612i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock #1 ");
        try {
            z = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            z = true;
        }
        TbsLog.m7612i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock #2  enabled is " + z);
        f33565l = !z ? C4851u.m7803a().m7799b(context) : FileUtil.m7621f(context);
        if (f33565l == null) {
            TbsLog.m7612i("TbsInstaller", "getTbsCoreRenameFileLock## failed!");
            return false;
        }
        TbsLog.m7612i("TbsInstaller", "Tbsinstaller getTbsCoreRenameFileLock true ");
        return true;
    }

    /* renamed from: x */
    private void m7878x(Context context) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip");
        if (!m7879w(context)) {
            TbsLog.m7612i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m7954A(context);
            m7953B(context);
            TbsLog.m7612i("TbsInstaller", "after renameTbsCoreShareDir");
            if (!TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.m7612i("TbsInstaller", "prepare to shareTbsCore");
                TbsShareManager.m8106a(context);
            } else {
                TbsLog.m7612i("TbsInstaller", "is thirdapp and not chmod");
            }
            C4826k.m7971a(context).m7973a(0);
            C4826k.m7971a(context).m7966b(0);
            C4826k.m7971a(context).m7958d(0);
            C4826k.m7971a(context).m7969a("incrupdate_retry_num", 0);
            C4826k.m7971a(context).m7961c(0, 3);
            C4826k.m7971a(context).m7970a("");
            C4826k.m7971a(context).m7969a("tpatch_num", 0);
            C4826k.m7971a(context).m7962c(-1);
            if (!TbsShareManager.isThirdPartyApp(context)) {
                int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                if (i <= 0 || i == m7949a().m7897h(context) || i != m7949a().m7895i(context)) {
                    TbsLog.m7612i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip #1 deCoupleCoreVersion is " + i + " getTbsCoreShareDecoupleCoreVersion is " + m7949a().m7897h(context) + " getTbsCoreInstalledVerInNolock is " + m7949a().m7895i(context));
                } else {
                    m7888n(context);
                }
            }
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsShareManager.writeCoreInfoForThirdPartyApp(context, m7889m(context), true);
            }
            f33559a.set(0);
            f33568o = 0;
        } catch (Throwable th) {
            th.printStackTrace();
            TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
            tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.RENAME_EXCEPTION, "exception when renameing from unzip:" + th.toString());
            TbsLog.m7613e("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromUnzip Exception", true);
        }
        m7900g(context);
    }

    /* renamed from: y */
    private void m7877y(Context context) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromTpatch");
        if (!m7879w(context)) {
            TbsLog.m7612i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m7954A(context);
            m7951D(context);
            TbsShareManager.m8106a(context);
            C4826k.m7971a(context).m7965b(0, -1);
            C4826k.m7971a(context).m7969a("tpatch_num", 0);
            f33559a.set(0);
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
            tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, "exception when renameing from tpatch:" + e.toString());
        }
        m7900g(context);
    }

    /* renamed from: z */
    private void m7876z(Context context) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromCopy");
        if (!m7879w(context)) {
            TbsLog.m7612i("TbsInstaller", "get rename fileLock#4 ## failed!");
            return;
        }
        try {
            m7954A(context);
            m7952C(context);
            TbsShareManager.m8106a(context);
            C4826k.m7971a(context).m7972a(0, 3);
            C4826k.m7971a(context).m7969a("tpatch_num", 0);
            if (!TbsShareManager.isThirdPartyApp(context)) {
                int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                if (i <= 0 || i == m7949a().m7897h(context) || i != m7949a().m7895i(context)) {
                    TbsLog.m7612i("TbsInstaller", "TbsInstaller--generateNewTbsCoreFromCopy #1 deCoupleCoreVersion is " + i + " getTbsCoreShareDecoupleCoreVersion is " + m7949a().m7897h(context) + " getTbsCoreInstalledVerInNolock is " + m7949a().m7895i(context));
                } else {
                    m7888n(context);
                }
            }
            f33559a.set(0);
        } catch (Exception e) {
            e.printStackTrace();
            TbsLogReport tbsLogReport = TbsLogReport.getInstance(context);
            tbsLogReport.setInstallErrorCode(TbsListener.ErrorCode.RENAME_EXCEPTION, "exception when renameing from copy:" + e.toString());
        }
        m7900g(context);
    }

    /* renamed from: a */
    public int m7932a(File file) {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsVersion  tbsShareDir is " + file);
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
    public int m7930a(String str) {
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
    public int m7929a(boolean z, Context context) {
        if (z || f33559a.get().intValue() <= 0) {
            f33559a.set(Integer.valueOf(m7895i(context)));
        }
        return f33559a.get().intValue();
    }

    /* renamed from: a */
    public File m7945a(Context context, int i, boolean z) {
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
        TbsLog.m7612i("TbsInstaller", "type=" + i + "needMakeDir=" + z + "folder=" + str);
        File file = new File(tbsFolderDir, str);
        if (!file.isDirectory()) {
            if (!z) {
                str2 = "getCoreDir,no need mkdir";
            } else if (!file.mkdir()) {
                str2 = "getCoreDir,mkdir false";
            }
            TbsLog.m7612i("TbsInstaller", str2);
            return null;
        }
        return file;
    }

    /* renamed from: a */
    public void m7946a(Context context, int i) {
        m7898g(context, true);
        C4826k.m7971a(context).m7961c(i, 2);
    }

    /* renamed from: a */
    public void m7942a(Context context, Bundle bundle) {
        if (bundle != null && context != null) {
            Object[] objArr = {context, bundle};
            Message message = new Message();
            message.what = 3;
            message.obj = objArr;
            f33566m.sendMessage(message);
        }
    }

    /* renamed from: a */
    public void m7940a(Context context, File file, int i) {
        TbsLog.m7612i("TbsInstaller", "unzipTbsCoreToThirdAppTmp,ctx=" + context + "File=" + file + "coreVersion=" + i);
        if (file != null && context != null) {
            Object[] objArr = {context, file, Integer.valueOf(i)};
            Message message = new Message();
            message.what = 4;
            message.obj = objArr;
            f33566m.sendMessage(message);
        }
    }

    /* renamed from: a */
    public void m7937a(Context context, String str, int i) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-installTbsCore tbsApkPath=" + str);
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-installTbsCore tbsCoreTargetVer=" + i);
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-installTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-installTbsCore currentThreadName=" + Thread.currentThread().getName());
        Object[] objArr = {context, str, Integer.valueOf(i)};
        Message message = new Message();
        message.what = 1;
        message.obj = objArr;
        f33566m.sendMessage(message);
    }

    /* renamed from: a */
    public void m7936a(Context context, boolean z) {
        int c;
        int b;
        int c2;
        int b2;
        boolean z2 = true;
        if (z) {
            this.f33574k = true;
        }
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentThreadName=" + Thread.currentThread().getName());
        if (m7882t(context)) {
            String d = null;
            if (f33563i.tryLock()) {
                try {
                    c = C4826k.m7971a(context).m7963c();
                    b = C4826k.m7971a(context).m7967b();
                    d = C4826k.m7971a(context).m7957d("install_apk_path");
                    c2 = C4826k.m7971a(context).m7960c("copy_core_ver");
                    b2 = C4826k.m7971a(context).m7964b("copy_status");
                } finally {
                    f33563i.unlock();
                }
            } else {
                c = -1;
                b = 0;
                c2 = 0;
                b2 = -1;
            }
            m7928b();
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-continueInstallTbsCore installStatus=" + c);
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreInstallVer=" + b);
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsApkPath=" + d);
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-continueInstallTbsCore tbsCoreCopyVer=" + c2);
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-continueInstallTbsCore copyStatus=" + b2);
            if (TbsShareManager.isThirdPartyApp(context)) {
                m7917c(context, TbsShareManager.m8103a(context, false));
                return;
            }
            int i = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
            if (!(i == 1 || i == 2 || i == 4)) {
                z2 = false;
            }
            if (!(z2 || i == 0 || i == 5)) {
                Bundle bundle = new Bundle();
                bundle.putInt("operation", 10001);
                m7942a(context, bundle);
            }
            if (c > -1 && c < 2) {
                m7937a(context, d, b);
            }
            if (b2 == 0) {
                m7926b(context, c2);
            }
        }
    }

    /* renamed from: a */
    public synchronized boolean m7944a(final Context context, final Context context2) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp");
        if (f33569p) {
            return true;
        }
        f33569p = true;
        new Thread() { // from class: com.tencent.smtt.sdk.m.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                File file;
                C4828m mVar;
                Context context3;
                TbsLog.m7612i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp thread start");
                try {
                    if (context2 == null) {
                        file = new File(TbsShareManager.getHostCorePathAppDefined());
                    } else {
                        if (!TbsShareManager.isThirdPartyApp(context)) {
                            mVar = C4828m.this;
                            context3 = context2;
                        } else if (TbsShareManager.m8100c(context) == null || !TbsShareManager.m8100c(context).contains("decouple")) {
                            mVar = C4828m.this;
                            context3 = context2;
                        } else {
                            file = C4828m.this.m7886p(context2);
                        }
                        file = mVar.m7885q(context3);
                    }
                    File q = C4828m.this.m7885q(context);
                    int i = Build.VERSION.SDK_INT;
                    if (i != 19 && i < 21) {
                        FileUtil.m7644a(file, q, new FileFilter() { // from class: com.tencent.smtt.sdk.m.4.1
                            @Override // java.io.FileFilter
                            public boolean accept(File file2) {
                                return file2.getName().endsWith(".dex");
                            }
                        });
                    }
                    FileUtil.m7644a(file, q, new FileFilter() { // from class: com.tencent.smtt.sdk.m.4.2
                        @Override // java.io.FileFilter
                        public boolean accept(File file2) {
                            return file2.getName().endsWith("tbs.conf");
                        }
                    });
                    TbsLog.m7612i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp thread done");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }.start();
        return true;
    }

    /* renamed from: a */
    public boolean m7935a(Context context, File[] fileArr) {
        return false;
    }

    /* renamed from: b */
    public Context m7921b(Context context, String str) {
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
    public File m7925b(Context context, Context context2) {
        File file = new File(QbSdk.getTbsFolderDir(context2), "core_share");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        TbsLog.m7612i("TbsInstaller", "getTbsCoreShareDir,mkdir false");
        return null;
    }

    /* renamed from: b */
    public synchronized void m7928b() {
        if (this.f33570e <= 0) {
            TbsLog.m7612i("TbsInstaller", "releaseTbsInstallingFileLock currentTbsFileLockStackCount=" + this.f33570e + "call stack:" + Log.getStackTraceString(new Throwable()));
        } else if (this.f33570e > 1) {
            TbsLog.m7612i("TbsInstaller", "releaseTbsInstallingFileLock with skip");
            this.f33570e--;
        } else {
            if (this.f33570e == 1) {
                TbsLog.m7612i("TbsInstaller", "releaseTbsInstallingFileLock without skip");
                FileUtil.m7634a(this.f33571f, this.f33572g);
                this.f33570e = 0;
            }
        }
    }

    /* renamed from: b */
    public void m7927b(Context context) {
        m7898g(context, true);
        C4826k.m7971a(context).m7961c(m7897h(context), 2);
    }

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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7924b(android.content.Context r17, android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 1344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4828m.m7924b(android.content.Context, android.os.Bundle):void");
    }

    /* renamed from: b */
    public void m7919b(Context context, boolean z) {
        String str;
        if (!QbSdk.f33195b) {
            if (Build.VERSION.SDK_INT < 8) {
                TbsLog.m7613e("TbsInstaller", "android version < 2.1 no need install X5 core", true);
                return;
            }
            TbsLog.m7612i("TbsInstaller", "Tbsinstaller installTbsCoreIfNeeded #1 ");
            if (TbsShareManager.isThirdPartyApp(context) && C4826k.m7971a(context).m7964b("remove_old_core") == 1 && z) {
                try {
                    FileUtil.m7630b(m7949a().m7885q(context));
                    TbsLog.m7612i("TbsInstaller", "thirdAPP success--> delete old core_share Directory");
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                C4826k.m7971a(context).m7969a("remove_old_core", 0);
            }
            if (m7880v(context)) {
                TbsLog.m7612i("TbsInstaller", "Tbsinstaller installTbsCoreIfNeeded #2 ");
                if (m7938a(context, "core_unzip_tmp") && m7904e(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromUnzip!!";
                } else if (m7938a(context, "core_share_backup_tmp") && m7901f(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromBackup!!";
                } else if (m7938a(context, "core_copy_tmp") && m7908d(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromCopy!!";
                } else if (m7938a(context, "tpatch_tmp") && m7912c(context, z)) {
                    str = "TbsInstaller-installTbsCoreIfNeeded, enableTbsCoreFromTpatch!!";
                } else {
                    TbsLog.m7611i("TbsInstaller", "TbsInstaller-installTbsCoreIfNeeded, error !!", true);
                    return;
                }
                TbsLog.m7611i("TbsInstaller", str, true);
            }
        }
    }

    /* renamed from: b */
    public boolean m7926b(Context context, int i) {
        if (TbsDownloader.getOverSea(context)) {
            return false;
        }
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-installLocalTbsCore targetTbsCoreVer=" + i);
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-continueInstallTbsCore currentProcessName=" + context.getApplicationInfo().processName);
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentProcessId=" + Process.myPid());
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-installLocalTbsCore currentThreadName=" + Thread.currentThread().getName());
        Context d = m7910d(context, i);
        if (d != null) {
            Object[] objArr = {d, context, Integer.valueOf(i)};
            Message message = new Message();
            message.what = 2;
            message.obj = objArr;
            f33566m.sendMessage(message);
            return true;
        }
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--installLocalTbsCore copy from null");
        return false;
    }

    /* renamed from: b */
    public boolean m7922b(Context context, File file, int i) {
        TbsLog.m7612i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread #1");
        boolean a = m7939a(context, file, false);
        TbsLog.m7612i("TbsInstaller", "unzipTbsCoreToThirdAppTmpInThread result is " + a);
        if (a) {
            m7949a().m7946a(context, i);
        }
        return a;
    }

    /* renamed from: c */
    public int m7913c(Context context, String str) {
        PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 0);
        if (packageArchiveInfo != null) {
            return packageArchiveInfo.versionCode;
        }
        return 0;
    }

    /* renamed from: c */
    public File m7916c(Context context, Context context2) {
        File file = new File(QbSdk.getTbsFolderDir(context2), "core_share_decouple");
        if (file.isDirectory() || ((context != null && TbsShareManager.isThirdPartyApp(context)) || file.mkdir())) {
            return file;
        }
        return null;
    }

    /* renamed from: c */
    public void m7917c(Context context, int i) {
        int i2;
        TbsLog.m7612i("TbsInstaller", "TbsInstaller-installTbsCoreForThirdPartyApp");
        if (i > 0 && (i2 = m7895i(context)) != i) {
            Context e = TbsShareManager.m8096e(context);
            if (e != null || TbsShareManager.getHostCorePathAppDefined() != null) {
                TbsLog.m7612i("TbsInstaller", "TbsInstaller--quickDexOptForThirdPartyApp hostContext != null");
                m7944a(context, e);
            } else if (i2 <= 0) {
                TbsLog.m7612i("TbsInstaller", "TbsInstaller--installTbsCoreForThirdPartyApp hostContext == null");
                QbSdk.m8199a(context, "TbsInstaller::installTbsCoreForThirdPartyApp forceSysWebViewInner #2");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086 A[Catch: IOException -> 0x006f, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x006f, blocks: (B:15:0x006b, B:28:0x0086), top: B:38:0x0019 }] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m7918c(android.content.Context r10) {
        /*
            r9 = this;
            java.io.File r10 = r9.m7885q(r10)
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "tbs.conf"
            r0.<init>(r10, r1)
            boolean r10 = r0.exists()
            r1 = 0
            if (r10 != 0) goto L13
            return r1
        L13:
            java.util.Properties r10 = new java.util.Properties
            r10.<init>()
            r2 = 0
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L7f
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L7f
            java.io.BufferedInputStream r4 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L7f
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L7f
            r10.load(r4)     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = "tbs_local_installation"
            java.lang.String r3 = "false"
            java.lang.String r10 = r10.getProperty(r2, r3)     // Catch: java.lang.Throwable -> L79
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)     // Catch: java.lang.Throwable -> L79
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L79
            r2 = 1
            if (r10 == 0) goto L4a
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L74
            long r7 = r0.lastModified()     // Catch: java.lang.Throwable -> L74
            long r5 = r5 - r7
            r7 = 259200000(0xf731400, double:1.280618154E-315)
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 <= 0) goto L4a
            r1 = 1
        L4a:
            java.lang.String r0 = "TbsInstaller"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74
            r3.<init>()     // Catch: java.lang.Throwable -> L74
            java.lang.String r5 = "TBS_LOCAL_INSTALLATION is:"
            r3.append(r5)     // Catch: java.lang.Throwable -> L74
            r3.append(r10)     // Catch: java.lang.Throwable -> L74
            java.lang.String r5 = " expired="
            r3.append(r5)     // Catch: java.lang.Throwable -> L74
            r3.append(r1)     // Catch: java.lang.Throwable -> L74
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L74
            com.tencent.smtt.utils.TbsLog.m7612i(r0, r3)     // Catch: java.lang.Throwable -> L74
            r0 = r1 ^ 1
            r10 = r10 & r0
            r4.close()     // Catch: java.io.IOException -> L6f
            goto L89
        L6f:
            r0 = move-exception
            r0.printStackTrace()
            goto L89
        L74:
            r0 = move-exception
            r2 = r4
            goto L81
        L77:
            r10 = move-exception
            goto L8a
        L79:
            r0 = move-exception
            r2 = r4
            goto L80
        L7c:
            r10 = move-exception
            r4 = r2
            goto L8a
        L7f:
            r0 = move-exception
        L80:
            r10 = 0
        L81:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L7c
            if (r2 == 0) goto L89
            r2.close()     // Catch: java.io.IOException -> L6f
        L89:
            return r10
        L8a:
            if (r4 == 0) goto L94
            r4.close()     // Catch: java.io.IOException -> L90
            goto L94
        L90:
            r0 = move-exception
            r0.printStackTrace()
        L94:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4828m.m7918c(android.content.Context):boolean");
    }

    /* renamed from: d */
    public Context m7910d(Context context, int i) {
        Context b;
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreHostContext tbsCoreTargetVer=" + i);
        if (i <= 0) {
            return null;
        }
        String[] coreProviderAppList = TbsShareManager.getCoreProviderAppList();
        for (int i2 = 0; i2 < coreProviderAppList.length; i2++) {
            if (!context.getPackageName().equalsIgnoreCase(coreProviderAppList[i2]) && m7905e(context, coreProviderAppList[i2]) && (b = m7921b(context, coreProviderAppList[i2])) != null) {
                if (!m7903f(b)) {
                    TbsLog.m7614e("TbsInstaller", "TbsInstaller--getTbsCoreHostContext " + coreProviderAppList[i2] + " illegal signature go on next");
                } else {
                    int i3 = m7895i(b);
                    TbsLog.m7612i("TbsInstaller", "TbsInstaller-getTbsCoreHostContext hostTbsCoreVer=" + i3);
                    if (i3 != 0 && i3 == i) {
                        TbsLog.m7612i("TbsInstaller", "TbsInstaller-getTbsCoreHostContext targetApp=" + coreProviderAppList[i2]);
                        return b;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public String m7909d(Context context, String str) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        BufferedInputStream bufferedInputStream2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File file = new File(m7885q(context), "tbs.conf");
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

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:9:0x0039
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: d */
    public void m7911d(android.content.Context r6) {
        /*
            r5 = this;
            java.io.File r6 = r5.m7885q(r6)     // Catch: java.lang.Throwable -> L5c
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L5c
            java.lang.String r1 = "tbs.conf"
            r0.<init>(r6, r1)     // Catch: java.lang.Throwable -> L5c
            java.util.Properties r6 = new java.util.Properties     // Catch: java.lang.Throwable -> L5c
            r6.<init>()     // Catch: java.lang.Throwable -> L5c
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L51
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L51
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L51
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L51
            r6.load(r3)     // Catch: java.lang.Throwable -> L40
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L40
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L40
            java.io.BufferedOutputStream r0 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L40
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L40
            java.lang.String r2 = "tbs_local_installation"
            java.lang.String r4 = "false"
            r6.setProperty(r2, r4)     // Catch: java.lang.Throwable -> L3c
            r6.store(r0, r1)     // Catch: java.lang.Throwable -> L3c
            r0.close()     // Catch: java.io.IOException -> L35 java.lang.Throwable -> L5c
        L35:
            r3.close()     // Catch: java.lang.Throwable -> L5c
            goto L5c
        L39:
            r6 = move-exception
            r1 = r0
            goto L44
        L3c:
            r1 = r0
            goto L52
        L3e:
            r6 = move-exception
            goto L44
        L40:
            goto L52
        L42:
            r6 = move-exception
            r3 = r1
        L44:
            if (r1 == 0) goto L4b
            r1.close()     // Catch: java.io.IOException -> L4a
            goto L4b
        L4a:
        L4b:
            if (r3 == 0) goto L50
            r3.close()     // Catch: java.io.IOException -> L50
        L50:
            throw r6     // Catch: java.lang.Throwable -> L5c
        L51:
            r3 = r1
        L52:
            if (r1 == 0) goto L59
            r1.close()     // Catch: java.io.IOException -> L58
            goto L59
        L58:
        L59:
            if (r3 == 0) goto L5c
            goto L35
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.C4828m.m7911d(android.content.Context):void");
    }

    /* renamed from: e */
    public int m7906e(Context context, int i) {
        return m7932a(m7902f(context, i));
    }

    /* renamed from: e */
    public boolean m7907e(Context context) {
        try {
            File file = new File(FileUtil.m7652a(context, 4), TbsDownloader.getBackupFileName(true));
            File f = m7949a().m7902f(context, 2);
            FileUtil.m7646a(f);
            FileUtil.m7642a(f, true);
            FileUtil.m7645a(file, f);
            for (String str : f.list()) {
                File file2 = new File(f, str);
                if (file2.getName().endsWith(".dex")) {
                    file2.delete();
                }
            }
            m7894i(context, 2);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    public File m7902f(Context context, int i) {
        return m7945a(context, i, true);
    }

    /* renamed from: f */
    public boolean m7903f(Context context) {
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
            TbsLog.m7612i("TbsInstaller", "TbsInstaller-installLocalTbsCore getPackageInfo fail");
            return false;
        }
    }

    /* renamed from: g */
    public void m7900g(Context context) {
        boolean z;
        FileLock fileLock;
        try {
            z = TbsDownloadConfig.getInstance().getTbsCoreLoadRenameFileLockEnable();
        } catch (Throwable unused) {
            z = true;
        }
        if (z && (fileLock = f33565l) != null) {
            FileUtil.m7648a(context, fileLock);
        }
    }

    /* renamed from: g */
    public boolean m7899g(Context context, int i) {
        File file;
        String str;
        try {
            boolean isThirdPartyApp = TbsShareManager.isThirdPartyApp(context);
            if (!isThirdPartyApp) {
                file = m7885q(context);
            } else if (TbsShareManager.m8091j(context)) {
                file = new File(TbsShareManager.m8100c(context));
                if (file.getAbsolutePath().contains(TbsConfig.APP_DEMO)) {
                    return true;
                }
            } else {
                TbsLog.m7614e("TbsInstaller", "321");
                return false;
            }
            if (file != null) {
                Long[][] lArr = f33567n;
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
                                FileUtil.m7630b(QbSdk.getTbsFolderDir(context));
                            }
                            f33559a.set(0);
                            str = "322";
                        } else {
                            TbsLog.m7616d("TbsInstaller", "check so success: " + i + "; file: " + file2);
                        }
                    } else {
                        i2++;
                    }
                }
                return true;
            }
            str = "323";
            TbsLog.m7614e("TbsInstaller", str);
            return false;
        } catch (Throwable th) {
            TbsLog.m7614e("TbsInstaller", "ISTBSCORELEGAL exception getMessage is " + th.getMessage());
            TbsLog.m7614e("TbsInstaller", "ISTBSCORELEGAL exception getCause is " + th.getCause());
            return false;
        }
    }

    /* renamed from: h */
    public int m7897h(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(m7886p(context), "tbs.conf");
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

    /* renamed from: i */
    public int m7895i(Context context) {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(m7885q(context), "tbs.conf");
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
                            TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e2.toString());
                        }
                        return 0;
                    }
                    int parseInt = Integer.parseInt(property);
                    if (f33568o == 0) {
                        f33568o = parseInt;
                    }
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e3) {
                        TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e3.toString());
                    }
                    return parseInt;
                } catch (Exception e4) {
                    e = e4;
                    bufferedInputStream = bufferedInputStream2;
                    TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock Exception=" + e.toString());
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e5) {
                            TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e5.toString());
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
                            TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerInNolock IOException=" + e6.toString());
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

    /* renamed from: j */
    public int m7893j(Context context) {
        int i = f33568o;
        return i != 0 ? i : m7895i(context);
    }

    /* renamed from: k */
    public void m7891k(Context context) {
        if (f33568o == 0) {
            f33568o = m7895i(context);
        }
    }

    /* renamed from: l */
    public boolean m7890l(Context context) {
        return new File(m7885q(context), "tbs.conf").exists();
    }

    /* renamed from: m */
    public int m7889m(Context context) {
        Throwable th;
        Exception e;
        if (!m7882t(context)) {
            return -1;
        }
        boolean tryLock = f33563i.tryLock();
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock locked=" + tryLock);
        if (tryLock) {
            BufferedInputStream bufferedInputStream = null;
            try {
                try {
                    File file = new File(m7885q(context), "tbs.conf");
                    if (!file.exists()) {
                        try {
                            if (f33563i.isHeldByCurrentThread()) {
                                f33563i.unlock();
                            }
                        } catch (Throwable th2) {
                            TbsLog.m7614e("TbsInstaller", "TbsRenameLock.unlock exception: " + th2);
                        }
                        m7928b();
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
                                TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e2.toString());
                            }
                            try {
                                if (f33563i.isHeldByCurrentThread()) {
                                    f33563i.unlock();
                                }
                            } catch (Throwable th3) {
                                TbsLog.m7614e("TbsInstaller", "TbsRenameLock.unlock exception: " + th3);
                            }
                            m7928b();
                            return 0;
                        }
                        f33559a.set(Integer.valueOf(Integer.parseInt(property)));
                        int intValue = f33559a.get().intValue();
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException e3) {
                            TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e3.toString());
                        }
                        try {
                            if (f33563i.isHeldByCurrentThread()) {
                                f33563i.unlock();
                            }
                        } catch (Throwable th4) {
                            TbsLog.m7614e("TbsInstaller", "TbsRenameLock.unlock exception: " + th4);
                        }
                        m7928b();
                        return intValue;
                    } catch (Exception e4) {
                        e = e4;
                        bufferedInputStream = bufferedInputStream2;
                        TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock Exception=" + e.toString());
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e5) {
                                TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e5.toString());
                            }
                        }
                        try {
                            if (f33563i.isHeldByCurrentThread()) {
                                f33563i.unlock();
                            }
                        } catch (Throwable th5) {
                            TbsLog.m7614e("TbsInstaller", "TbsRenameLock.unlock exception: " + th5);
                        }
                        m7928b();
                        return 0;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e6) {
                                TbsLog.m7612i("TbsInstaller", "TbsInstaller--getTbsCoreInstalledVerWithLock IOException=" + e6.toString());
                            }
                        }
                        try {
                            if (f33563i.isHeldByCurrentThread()) {
                                f33563i.unlock();
                            }
                        } catch (Throwable th7) {
                            TbsLog.m7614e("TbsInstaller", "TbsRenameLock.unlock exception: " + th7);
                        }
                        m7928b();
                        throw th;
                    }
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } else {
            m7928b();
            return 0;
        }
    }

    /* renamed from: n */
    public boolean m7888n(Context context) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--coreShareCopyToDecouple #0");
        File q = m7885q(context);
        File p = m7886p(context);
        try {
            FileUtil.m7642a(p, true);
            FileUtil.m7644a(q, p, new FileFilter() { // from class: com.tencent.smtt.sdk.m.5
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    return !file.getName().endsWith(".dex") && !file.getName().endsWith(".jar_is_first_load_dex_flag_file");
                }
            });
            TbsShareManager.m8102b(context);
            TbsLog.m7612i("TbsInstaller", "TbsInstaller--coreShareCopyToDecouple success!!!");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: o */
    public void m7887o(Context context) {
        TbsLog.m7612i("TbsInstaller", "TbsInstaller--cleanStatusAndTmpDir");
        C4826k.m7971a(context).m7973a(0);
        C4826k.m7971a(context).m7966b(0);
        C4826k.m7971a(context).m7958d(0);
        C4826k.m7971a(context).m7969a("incrupdate_retry_num", 0);
        if (!TbsDownloader.m8174a(context)) {
            C4826k.m7971a(context).m7961c(0, -1);
            C4826k.m7971a(context).m7970a("");
            C4826k.m7971a(context).m7969a("copy_retry_num", 0);
            C4826k.m7971a(context).m7962c(-1);
            C4826k.m7971a(context).m7972a(0, -1);
            FileUtil.m7642a(m7902f(context, 0), true);
            FileUtil.m7642a(m7902f(context, 1), true);
        }
    }

    /* renamed from: p */
    public File m7886p(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share_decouple");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* renamed from: q */
    public File m7885q(Context context) {
        return m7925b((Context) null, context);
    }

    /* renamed from: r */
    public File m7884r(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "share");
        if (file.isDirectory() || file.mkdir()) {
            return file;
        }
        return null;
    }

    /* renamed from: t */
    public synchronized boolean m7882t(Context context) {
        if (this.f33570e > 0) {
            TbsLog.m7612i("TbsInstaller", "getTbsInstallingFileLock success,is cached= true");
            this.f33570e++;
            return true;
        }
        this.f33572g = FileUtil.m7631b(context, true, "tbslock.txt");
        if (this.f33572g != null) {
            this.f33571f = FileUtil.m7651a(context, this.f33572g);
            if (this.f33571f == null) {
                TbsLog.m7612i("TbsInstaller", "getTbsInstallingFileLock tbsFileLockFileLock == null");
                return false;
            }
            TbsLog.m7612i("TbsInstaller", "getTbsInstallingFileLock success,is cached= false");
            this.f33570e++;
            return true;
        }
        TbsLog.m7612i("TbsInstaller", "getTbsInstallingFileLock get install fos failed");
        return false;
    }
}
