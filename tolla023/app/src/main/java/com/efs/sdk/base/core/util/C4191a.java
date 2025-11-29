package com.efs.sdk.base.core.util;

import android.content.Context;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.util.a */
/* loaded from: classes.dex */
public class C4191a {

    /* renamed from: a */
    private static String f15466a = "efs";

    /* renamed from: b */
    private static File f15467b;

    /* renamed from: a */
    public static File m13471a(Context context) {
        File dir = context.getDir(f15466a, 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    /* renamed from: a */
    public static File m13470a(Context context, String str) {
        return new File(m13463g(context, str), "efs_cst");
    }

    /* renamed from: a */
    public static void m13469a(String str) {
        f15466a = str;
    }

    /* renamed from: b */
    public static File m13468b(Context context, String str) {
        return new File(m13463g(context, str), "efs_config");
    }

    /* renamed from: c */
    public static File m13467c(Context context, String str) {
        return new File(m13463g(context, str), "efs_flow");
    }

    /* renamed from: d */
    public static File m13466d(Context context, String str) {
        File file = new File(m13463g(context, str), "ready");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: e */
    public static File m13465e(Context context, String str) {
        File file = new File(m13466d(context, str), String.valueOf(C4206d.m13425a()));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: f */
    public static File m13464f(Context context, String str) {
        File file = new File(m13463g(context, str), "upload");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: g */
    private static File m13463g(Context context, String str) {
        if (f15467b == null) {
            synchronized (C4191a.class) {
                if (f15467b == null) {
                    f15467b = m13471a(context);
                }
            }
        }
        File file = new File(f15467b, str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
