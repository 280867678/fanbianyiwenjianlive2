package com.niming.weipa.utils;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* compiled from: PathConstraints.java */
/* loaded from: classes2.dex */
public class y {
    private y() {
    }

    public static String a(Context context) {
        String str;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            str = context.getExternalFilesDir("test").getAbsolutePath();
        } else {
            str = context.getFilesDir().getAbsolutePath();
        }
        String str2 = str + File.separator + "d_video" + File.separator + "DY_" + System.currentTimeMillis() + ".jpeg";
        File file = new File(str2);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        return str2;
    }

    public static String b(Context context) {
        String str;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            str = context.getExternalFilesDir("test").getAbsolutePath();
        } else {
            str = context.getFilesDir().getAbsolutePath();
        }
        String str2 = str + File.separator + "d_video" + File.separator + System.currentTimeMillis();
        File file = new File(str2);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        return str2;
    }

    public static String c(Context context) {
        String str;
        if ("mounted".equals(Environment.getExternalStorageState())) {
            str = context.getExternalFilesDir("test").getAbsolutePath();
        } else {
            str = context.getFilesDir().getAbsolutePath();
        }
        String str2 = str + File.separator + "d_video" + File.separator + "DY_" + System.currentTimeMillis() + ".mp4";
        File file = new File(str2);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        return str2;
    }

    public static String a(Context context, String str, String str2) {
        String str3 = str + File.separator + "DY_" + str2 + ".jpeg";
        File file = new File(str3);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        return str3;
    }
}
