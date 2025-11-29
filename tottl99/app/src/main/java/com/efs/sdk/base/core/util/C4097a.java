package com.efs.sdk.base.core.util;

import android.content.Context;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.util.a */
/* loaded from: classes.dex */
public class C4097a {

    /* renamed from: a */
    private static String f15282a = "efs";

    /* renamed from: b */
    private static File f15283b;

    /* renamed from: a */
    public static File m17875a(Context context) {
        File dir = context.getDir(f15282a, 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    /* renamed from: a */
    public static File m17876a(Context context, String str) {
        return new File(m17883g(context, str), "efs_cst");
    }

    /* renamed from: a */
    public static void m17877a(String str) {
        f15282a = str;
    }

    /* renamed from: b */
    public static File m17878b(Context context, String str) {
        return new File(m17883g(context, str), "efs_config");
    }

    /* renamed from: c */
    public static File m17879c(Context context, String str) {
        return new File(m17883g(context, str), "efs_flow");
    }

    /* renamed from: d */
    public static File m17880d(Context context, String str) {
        File file = new File(m17883g(context, str), "ready");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: e */
    public static File m17881e(Context context, String str) {
        File file = new File(m17880d(context, str), String.valueOf(C4112d.m17922a()));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: f */
    public static File m17882f(Context context, String str) {
        File file = new File(m17883g(context, str), "upload");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: g */
    private static File m17883g(Context context, String str) {
        if (f15283b == null) {
            synchronized (C4097a.class) {
                if (f15283b == null) {
                    f15283b = m17875a(context);
                }
            }
        }
        File file = new File(f15283b, str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
