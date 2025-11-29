package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.QbSdk;
import java.io.File;
import java.io.FileFilter;

/* renamed from: com.tencent.smtt.utils.l */
public class C4755l {
    /* renamed from: a */
    public static boolean m3100a(Context context) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return m3102b(context);
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m3101a(File file) {
        try {
            return !C4735e.m3035b(file);
        } catch (Throwable th) {
            Log.e("TbsCheckUtils", "isOatFileBroken exception: " + th);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m3102b(Context context) {
        try {
            if (Build.VERSION.SDK_INT >= 21) {
                if (Build.VERSION.SDK_INT <= 25) {
                    File c = m3103c(context);
                    if (c == null) {
                        return true;
                    }
                    File[] listFiles = c.listFiles(new FileFilter() {
                        /* class com.tencent.smtt.utils.C4755l.C47561 */

                        public boolean accept(File file) {
                            String name = file.getName();
                            return !TextUtils.isEmpty(name) && name.endsWith(".dex");
                        }
                    });
                    for (File file : listFiles) {
                        if (file.isFile()) {
                            if (file.exists()) {
                                if (m3101a(file)) {
                                    TbsLog.m2980w("TbsCheckUtils", "" + file + " is invalid --> check failed!");
                                    file.delete();
                                    return false;
                                }
                                TbsLog.m2975i("TbsCheckUtils", "" + file + " #4 check success!");
                            }
                        }
                    }
                    TbsLog.m2975i("TbsCheckUtils", "checkTbsValidity -->#5 check ok!");
                    return true;
                }
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: c */
    private static File m3103c(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share");
        if (!file.isDirectory() || !file.exists()) {
            return null;
        }
        return file;
    }
}
