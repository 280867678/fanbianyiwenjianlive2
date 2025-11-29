package com.tencent.smtt.utils;

import android.content.Context;
import android.os.Build.VERSION;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;
import com.tencent.smtt.sdk.QbSdk;
import java.io.File;
import java.io.FileFilter;

public class l {
    public static boolean a(Context context) {
        return Looper.getMainLooper() != Looper.myLooper() ? b(context) : true;
    }

    private static boolean a(File file) {
        try {
            if (!e.b(file)) {
                return true;
            }
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("isOatFileBroken exception: ");
            stringBuilder.append(th);
            Log.e("TbsCheckUtils", stringBuilder.toString());
        }
        return false;
    }

    public static boolean b(Context context) {
        String str = "TbsCheckUtils";
        try {
            if (VERSION.SDK_INT >= 21) {
                if (VERSION.SDK_INT <= 25) {
                    File c = c(context);
                    if (c == null) {
                        return true;
                    }
                    for (File file : c.listFiles(new FileFilter() {
                        public boolean accept(File file) {
                            Object name = file.getName();
                            return !TextUtils.isEmpty(name) && name.endsWith(ShareConstants.DEX_SUFFIX);
                        }
                    })) {
                        if (file.isFile()) {
                            if (file.exists()) {
                                String str2 = "";
                                if (a(file)) {
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append(str2);
                                    stringBuilder.append(file);
                                    stringBuilder.append(" is invalid --> check failed!");
                                    TbsLog.w(str, stringBuilder.toString());
                                    file.delete();
                                    return false;
                                }
                                StringBuilder stringBuilder2 = new StringBuilder();
                                stringBuilder2.append(str2);
                                stringBuilder2.append(file);
                                stringBuilder2.append(" #4 check success!");
                                TbsLog.i(str, stringBuilder2.toString());
                            }
                        }
                    }
                    TbsLog.i(str, "checkTbsValidity -->#5 check ok!");
                    return true;
                }
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static File c(Context context) {
        File file = new File(QbSdk.getTbsFolderDir(context), "core_share");
        if (file.isDirectory()) {
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }
}
