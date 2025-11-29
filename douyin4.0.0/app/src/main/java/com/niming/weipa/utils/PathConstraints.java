package com.niming.weipa.utils;

import android.content.Context;
import android.os.Environment;
import java.io.File;

/* renamed from: com.niming.weipa.utils.y */
/* loaded from: classes2.dex */
public class PathConstraints {
    private PathConstraints() {
    }

    /* renamed from: a */
    public static String m6402a(Context context) {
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

    /* renamed from: a */
    public static String m6401a(Context context, String str, String str2) {
        String str3 = str + File.separator + "DY_" + str2 + ".jpeg";
        File file = new File(str3);
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        return str3;
    }

    /* renamed from: b */
    public static String m6400b(Context context) {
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

    /* renamed from: c */
    public static String m6399c(Context context) {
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
}
