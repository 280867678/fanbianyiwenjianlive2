package com.niming.weipa.utils;

import android.content.Context;
import com.bumptech.glide.Glide;
import java.io.File;
import java.text.DecimalFormat;

/* renamed from: com.niming.weipa.utils.p */
/* loaded from: classes2.dex */
public class GlideUtils {
    /* renamed from: a */
    public static void m6398a(Context context) {
        Glide.m25507b(context).m25496h();
    }

    /* renamed from: b */
    public static long m6396b(Context context) {
        return m6397a(Glide.m25522a(context));
    }

    /* renamed from: c */
    public static String m6395c(Context context) {
        double a;
        if (m6397a(Glide.m25522a(context)) / 1024 > 1024.0d) {
            DecimalFormat decimalFormat = new DecimalFormat("0.0#");
            return decimalFormat.format(a / 1024.0d) + "M";
        }
        DecimalFormat decimalFormat2 = new DecimalFormat("0.0#");
        return decimalFormat2.format(a) + "KB";
    }

    /* renamed from: a */
    public static long m6397a(File file) {
        File[] listFiles;
        long j;
        long j2;
        int i = 0;
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                j = i;
                j2 = m6397a(file2);
            } else {
                j = i;
                j2 = file2.length();
            }
            i = (int) (j + j2);
        }
        return i;
    }

    /* renamed from: d */
    public static void m6394d(Context context) {
        Glide.m25507b(context).m25497g();
    }
}
