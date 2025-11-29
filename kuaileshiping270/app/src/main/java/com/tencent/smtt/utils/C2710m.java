package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import androidx.multidex.MultiDexExtractor;
import com.tencent.smtt.sdk.QbSdk;
import java.io.File;
import java.io.FileFilter;

/* renamed from: com.tencent.smtt.utils.m */
/* loaded from: classes4.dex */
public class C2710m {
    /* renamed from: a */
    public static boolean m85a(Context context) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return m83b(context);
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m84a(File file) {
        try {
            return !C2688e.m147b(file);
        } catch (Throwable th) {
            String str = "isOatFileBroken exception: " + th;
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m83b(Context context) {
        File c;
        File[] listFiles;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (Build.VERSION.SDK_INT < 21 || Build.VERSION.SDK_INT > 25 || (c = m82c(context)) == null) {
            return true;
        }
        for (File file : c.listFiles(new FileFilter() { // from class: com.tencent.smtt.utils.m.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                String name = file2.getName();
                return !TextUtils.isEmpty(name) && name.endsWith(MultiDexExtractor.DEX_SUFFIX);
            }
        })) {
            if (file.isFile() && file.exists()) {
                if (m84a(file)) {
                    TbsLog.m208w("TbsCheckUtils", "" + file + " is invalid --> check failed!");
                    file.delete();
                    return false;
                }
                TbsLog.m215i("TbsCheckUtils", "" + file + " #4 check success!");
            }
        }
        TbsLog.m215i("TbsCheckUtils", "checkTbsValidity -->#5 check ok!");
        return true;
    }

    /* renamed from: c */
    public static File m82c(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share");
        if (!file.isDirectory() || !file.exists()) {
            return null;
        }
        return file;
    }
}
