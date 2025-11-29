package com.efs.sdk.base.core.util;

import android.content.Context;
import java.io.File;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static String f1234a = "efs";

    /* renamed from: b  reason: collision with root package name */
    private static File f1235b;

    public static void a(String str) {
        f1234a = str;
    }

    public static File a(Context context) {
        File dir = context.getDir(f1234a, 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    private static File g(Context context, String str) {
        if (f1235b == null) {
            synchronized (a.class) {
                if (f1235b == null) {
                    f1235b = a(context);
                }
            }
        }
        File file = new File(f1235b, str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File a(Context context, String str) {
        return new File(g(context, str), "efs_cst");
    }

    public static File b(Context context, String str) {
        return new File(g(context, str), "efs_config");
    }

    public static File c(Context context, String str) {
        return new File(g(context, str), "efs_flow");
    }

    public static File d(Context context, String str) {
        File file = new File(g(context, str), "ready");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File e(Context context, String str) {
        File file = new File(d(context, str), String.valueOf(ProcessUtil.myPid()));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File f(Context context, String str) {
        File file = new File(g(context, str), "upload");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
