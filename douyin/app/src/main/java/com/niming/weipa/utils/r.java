package com.niming.weipa.utils;

import android.content.Context;
import com.bumptech.glide.c;
import java.io.File;
import java.text.DecimalFormat;

/* compiled from: GlideUtils.java */
/* loaded from: classes2.dex */
public class r {
    public static void a(Context context) {
        c.a(context).a();
    }

    public static void b(Context context) {
        c.a(context).b();
    }

    public static long c(Context context) {
        return a(c.c(context));
    }

    public static String d(Context context) {
        double a2;
        if (a(c.c(context)) / 1024 > 1024.0d) {
            DecimalFormat decimalFormat = new DecimalFormat("0.0#");
            return decimalFormat.format(a2 / 1024.0d) + "M";
        }
        DecimalFormat decimalFormat2 = new DecimalFormat("0.0#");
        return decimalFormat2.format(a2) + "KB";
    }

    public static long a(File file) {
        File[] listFiles;
        long j;
        long j2;
        int i = 0;
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                j = i;
                j2 = a(file2);
            } else {
                j = i;
                j2 = file2.length();
            }
            i = (int) (j + j2);
        }
        return i;
    }
}
