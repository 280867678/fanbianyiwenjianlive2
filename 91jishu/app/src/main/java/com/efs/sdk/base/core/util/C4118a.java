package com.efs.sdk.base.core.util;

import android.content.Context;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.util.a */
/* loaded from: classes.dex */
public class C4118a {

    /* renamed from: a */
    private static String f15293a = "efs";

    /* renamed from: b */
    private static File f15294b;

    /* renamed from: a */
    public static File m12560a(Context context) {
        File dir = context.getDir(f15293a, 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return dir;
    }

    /* renamed from: a */
    public static File m12559a(Context context, String str) {
        return new File(m12552g(context, str), "efs_cst");
    }

    /* renamed from: a */
    public static void m12558a(String str) {
        f15293a = str;
    }

    /* renamed from: b */
    public static File m12557b(Context context, String str) {
        return new File(m12552g(context, str), "efs_config");
    }

    /* renamed from: c */
    public static File m12556c(Context context, String str) {
        return new File(m12552g(context, str), "efs_flow");
    }

    /* renamed from: d */
    public static File m12555d(Context context, String str) {
        File file = new File(m12552g(context, str), "ready");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: e */
    public static File m12554e(Context context, String str) {
        File file = new File(m12555d(context, str), String.valueOf(C4133d.m12514a()));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: f */
    public static File m12553f(Context context, String str) {
        File file = new File(m12552g(context, str), "upload");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* renamed from: g */
    private static File m12552g(Context context, String str) {
        if (f15294b == null) {
            synchronized (C4118a.class) {
                if (f15294b == null) {
                    f15294b = m12560a(context);
                }
            }
        }
        File file = new File(f15294b, str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
