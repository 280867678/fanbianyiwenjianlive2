package com.tencent.tinker.lib.patch;

import com.tencent.tinker.commons.util.IOHelper;
import com.tencent.tinker.lib.util.TinkerLog;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public class BasePatchInternal {
    protected static final String ARKHOT_META_FILE = "assets/arkHot_meta.txt";
    protected static final String DEX_META_FILE = "assets/dex_meta.txt";
    protected static final String DEX_OPTIMIZE_PATH = "odex";
    protected static final String DEX_PATH = "dex";
    protected static final int MAX_EXTRACT_ATTEMPTS = 2;
    protected static final String RES_META_FILE = "assets/res_meta.txt";
    protected static final String SO_META_FILE = "assets/so_meta.txt";
    protected static final String SO_PATH = "lib";
    protected static final String TAG = "Tinker.BasePatchInternal";
    protected static final int TYPE_ARKHOT_SO = 8;
    protected static final int TYPE_CLASS_N_DEX = 7;
    protected static final int TYPE_DEX = 3;
    protected static final int TYPE_LIBRARY = 5;
    protected static final int TYPE_RESOURCE = 6;

    public static int getMetaCorruptedCode(int i) {
        if (i == 3) {
            return -3;
        }
        if (i == 5) {
            return -4;
        }
        return i == 6 ? -8 : 0;
    }

    public static boolean extract(ZipFile zipFile, ZipEntry zipEntry, File file, String str, boolean z) throws IOException {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        boolean z2;
        int i = 0;
        boolean z3 = false;
        while (i < 2 && !z3) {
            i++;
            TinkerLog.m26426i(TAG, "try Extracting " + file.getPath(), new Object[0]);
            BufferedOutputStream bufferedOutputStream = null;
            try {
                bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file));
                    try {
                        byte[] bArr = new byte[16384];
                        while (true) {
                            int read = bufferedInputStream.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            bufferedOutputStream2.write(bArr, 0, read);
                        }
                        IOHelper.closeQuietly(bufferedOutputStream2);
                        IOHelper.closeQuietly(bufferedInputStream);
                        if (str == null) {
                            z2 = true;
                        } else if (z) {
                            z2 = SharePatchFileUtil.verifyDexFileMd5(file, str);
                        } else {
                            z2 = SharePatchFileUtil.verifyFileMd5(file, str);
                        }
                        TinkerLog.m26426i(TAG, "isExtractionSuccessful: %b", Boolean.valueOf(z2));
                        if (!z2 && (!file.delete() || file.exists())) {
                            TinkerLog.m26427e(TAG, "Failed to delete corrupted dex " + file.getPath(), new Object[0]);
                        }
                        z3 = z2;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = bufferedOutputStream2;
                        IOHelper.closeQuietly(bufferedOutputStream);
                        IOHelper.closeQuietly(bufferedInputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = null;
            }
        }
        return z3;
    }
}
