package org.xutils.common.util;

import android.os.Environment;
import android.os.StatFs;
import com.gen.p172mh.webapps.listener.WebAppInformation;
import java.io.File;
import org.xutils.C21620x;

/* loaded from: classes.dex */
public class FileUtil {
    private FileUtil() {
    }

    public static File getCacheDir(String str) {
        File file;
        if (existsSdcard().booleanValue()) {
            File externalCacheDir = C21620x.app().getExternalCacheDir();
            if (externalCacheDir == null) {
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                file = new File(externalStorageDirectory, "Android/data/" + C21620x.app().getPackageName() + "/cache/" + str);
            } else {
                file = new File(externalCacheDir, str);
            }
        } else {
            file = new File(C21620x.app().getCacheDir(), str);
        }
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static boolean isDiskAvailable() {
        return getDiskAvailableSize() > WebAppInformation.maxCacheSize;
    }

    public static long getDiskAvailableSize() {
        if (!existsSdcard().booleanValue()) {
            return 0L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
        return statFs.getAvailableBlocks() * statFs.getBlockSize();
    }

    public static Boolean existsSdcard() {
        return Boolean.valueOf(Environment.getExternalStorageState().equals("mounted"));
    }

    public static long getFileOrDirSize(File file) {
        long j = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                j += getFileOrDirSize(file2);
            }
        }
        return j;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:14:0x0038
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public static boolean copy(java.lang.String r3, java.lang.String r4) {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r3)
            boolean r3 = r0.exists()
            r1 = 0
            if (r3 != 0) goto Ld
            return r1
        Ld:
            java.io.File r3 = new java.io.File
            r3.<init>(r4)
            org.xutils.common.util.IOUtil.deleteFileOrDir(r3)
            java.io.File r4 = r3.getParentFile()
            boolean r2 = r4.exists()
            if (r2 != 0) goto L25
            boolean r4 = r4.mkdirs()
            if (r4 == 0) goto L56
        L25:
            r4 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L47
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L47
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L40
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L40
            org.xutils.common.util.IOUtil.copy(r2, r0)     // Catch: java.lang.Throwable -> L3a
            r1 = 1
            org.xutils.common.util.IOUtil.closeQuietly(r2)
            goto L53
        L38:
            r3 = move-exception
            goto L3e
        L3a:
            r3 = move-exception
            goto L42
        L3c:
            r3 = move-exception
            r0 = r4
        L3e:
            r4 = r2
            goto L58
        L40:
            r3 = move-exception
            r0 = r4
        L42:
            r4 = r2
            goto L49
        L44:
            r3 = move-exception
            r0 = r4
            goto L58
        L47:
            r3 = move-exception
            r0 = r4
        L49:
            java.lang.String r2 = r3.getMessage()     // Catch: java.lang.Throwable -> L57
            org.xutils.common.util.LogUtil.m975d(r2, r3)     // Catch: java.lang.Throwable -> L57
            org.xutils.common.util.IOUtil.closeQuietly(r4)
        L53:
            org.xutils.common.util.IOUtil.closeQuietly(r0)
        L56:
            return r1
        L57:
            r3 = move-exception
        L58:
            org.xutils.common.util.IOUtil.closeQuietly(r4)
            org.xutils.common.util.IOUtil.closeQuietly(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xutils.common.util.FileUtil.copy(java.lang.String, java.lang.String):boolean");
    }
}
