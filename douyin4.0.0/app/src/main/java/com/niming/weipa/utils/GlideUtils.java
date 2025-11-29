package com.niming.weipa.utils;

import android.content.Context;
import com.bumptech.glide.Glide;
import java.io.File;
import java.text.DecimalFormat;

/* renamed from: com.niming.weipa.utils.r */
/* loaded from: classes2.dex */
public class GlideUtils {
    /* renamed from: a */
    public static void m6450a(Context context) {
        Glide.m28640b(context).m28629h();
    }

    /* renamed from: b */
    public static long m6448b(Context context) {
        return m6449a(Glide.m28655a(context));
    }

    /* renamed from: c */
    public static String m6447c(Context context) {
        double a;
        if (m6449a(Glide.m28655a(context)) / 1024 > 1024.0d) {
            DecimalFormat decimalFormat = new DecimalFormat("0.0#");
            return decimalFormat.format(a / 1024.0d) + "M";
        }
        DecimalFormat decimalFormat2 = new DecimalFormat("0.0#");
        return decimalFormat2.format(a) + "KB";
    }

    /* renamed from: a */
    public static long m6449a(File file) {
        File[] listFiles;
        long j;
        long j2;
        int i = 0;
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                j = i;
                j2 = m6449a(file2);
            } else {
                j = i;
                j2 = file2.length();
            }
            i = (int) (j + j2);
        }
        return i;
    }

    /* renamed from: d */
    public static void m6446d(Context context) {
        Glide.m28640b(context).m28630g();
    }
}
