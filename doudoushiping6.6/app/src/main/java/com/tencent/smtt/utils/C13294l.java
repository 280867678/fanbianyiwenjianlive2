package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;
import java.io.FileFilter;

/* renamed from: com.tencent.smtt.utils.l */
/* loaded from: classes2.dex */
public class C13294l {
    /* renamed from: a */
    public static boolean m26481a(Context context) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return m26479b(context);
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m26480a(File file) {
        try {
            return !C13274e.m26534b(file);
        } catch (Throwable th) {
            Log.e("TbsCheckUtils", "isOatFileBroken exception: " + th);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m26479b(Context context) {
        File c;
        File[] listFiles;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (Build.VERSION.SDK_INT < 21 || Build.VERSION.SDK_INT > 25 || (c = m26478c(context)) == null) {
            return true;
        }
        for (File file : c.listFiles(new FileFilter() { // from class: com.tencent.smtt.utils.l.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                String name = file2.getName();
                return !TextUtils.isEmpty(name) && name.endsWith(ShareConstants.DEX_SUFFIX);
            }
        })) {
            if (file.isFile() && file.exists()) {
                if (m26480a(file)) {
                    TbsLog.m26590w("TbsCheckUtils", "" + file + " is invalid --> check failed!");
                    file.delete();
                    return false;
                }
                TbsLog.m26595i("TbsCheckUtils", "" + file + " #4 check success!");
            }
        }
        TbsLog.m26595i("TbsCheckUtils", "checkTbsValidity -->#5 check ok!");
        return true;
    }

    /* renamed from: c */
    private static File m26478c(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share");
        if (!file.isDirectory() || !file.exists()) {
            return null;
        }
        return file;
    }
}
