package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.hotfix.p082tk.shareutil.ShareConstants;
import com.tencent.smtt.sdk.QbSdk;
import java.io.File;
import java.io.FileFilter;

/* renamed from: com.tencent.smtt.utils.l */
/* loaded from: classes12.dex */
public class C8650l {
    /* renamed from: a */
    public static boolean m407a(Context context) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return m405b(context);
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m406a(File file) {
        try {
            return !C8630e.m460b(file);
        } catch (Throwable th) {
            Log.e("TbsCheckUtils", "isOatFileBroken exception: " + th);
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m405b(Context context) {
        File c;
        File[] listFiles;
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (Build.VERSION.SDK_INT < 21 || Build.VERSION.SDK_INT > 25 || (c = m404c(context)) == null) {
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
                if (m406a(file)) {
                    TbsLog.m516w("TbsCheckUtils", "" + file + " is invalid --> check failed!");
                    file.delete();
                    return false;
                }
                TbsLog.m521i("TbsCheckUtils", "" + file + " #4 check success!");
            }
        }
        TbsLog.m521i("TbsCheckUtils", "checkTbsValidity -->#5 check ok!");
        return true;
    }

    /* renamed from: c */
    private static File m404c(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share");
        if (!file.isDirectory() || !file.exists()) {
            return null;
        }
        return file;
    }
}
