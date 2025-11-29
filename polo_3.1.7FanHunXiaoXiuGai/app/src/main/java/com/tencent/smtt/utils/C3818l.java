package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.support.multidex.MultiDexExtractor;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.QbSdk;
import java.io.File;
import java.io.FileFilter;

/* renamed from: com.tencent.smtt.utils.l */
/* loaded from: classes2.dex */
public class C3818l {
    /* renamed from: a */
    public static boolean m11220a(Context context) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return m11218b(context);
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m11219a(File file) {
        try {
            return !C3798e.m11273b(file);
        } catch (Throwable th) {
            Log.e("TbsCheckUtils", "isOatFileBroken exception: " + th);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m11218b(Context context) {
        File c;
        File[] listFiles;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (Build.VERSION.SDK_INT < 21 || Build.VERSION.SDK_INT > 25 || (c = m11217c(context)) == null) {
            return true;
        }
        for (File file : c.listFiles(new FileFilter() { // from class: com.tencent.smtt.utils.l.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                String name = file2.getName();
                return !TextUtils.isEmpty(name) && name.endsWith(MultiDexExtractor.DEX_SUFFIX);
            }
        })) {
            if (file.isFile() && file.exists()) {
                if (m11219a(file)) {
                    TbsLog.m11329w("TbsCheckUtils", "" + file + " is invalid --> check failed!");
                    file.delete();
                    return false;
                }
                TbsLog.m11334i("TbsCheckUtils", "" + file + " #4 check success!");
            }
        }
        TbsLog.m11334i("TbsCheckUtils", "checkTbsValidity -->#5 check ok!");
        return true;
    }

    /* renamed from: c */
    public static File m11217c(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share");
        if (!file.isDirectory() || !file.exists()) {
            return null;
        }
        return file;
    }
}
