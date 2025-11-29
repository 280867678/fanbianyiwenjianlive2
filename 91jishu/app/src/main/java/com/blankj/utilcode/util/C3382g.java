package com.blankj.utilcode.util;

import android.os.Build;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;

/* renamed from: com.blankj.utilcode.util.g */
/* loaded from: classes.dex */
public final class C3382g {

    /* renamed from: a */
    private static final String f13730a = System.getProperty("line.separator");

    /* renamed from: a */
    public static boolean m14385a(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* renamed from: b */
    public static boolean m14384b(String str) {
        return m14385a(m14382d(str));
    }

    /* renamed from: c */
    public static boolean m14383c(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!m14385a(file.getParentFile())) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: d */
    public static File m14382d(String str) {
        if (C3376c0.m14435A(str)) {
            return null;
        }
        return new File(str);
    }

    /* renamed from: e */
    public static long m14381e(String str) {
        long blockSize;
        long availableBlocks;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        StatFs statFs = new StatFs(str);
        if (Build.VERSION.SDK_INT >= 18) {
            blockSize = statFs.getBlockSizeLong();
            availableBlocks = statFs.getAvailableBlocksLong();
        } else {
            blockSize = statFs.getBlockSize();
            availableBlocks = statFs.getAvailableBlocks();
        }
        return blockSize * availableBlocks;
    }
}
