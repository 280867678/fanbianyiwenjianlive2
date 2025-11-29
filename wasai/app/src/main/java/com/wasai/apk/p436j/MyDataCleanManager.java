package com.wasai.apk.p436j;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.math.BigDecimal;

/* renamed from: com.wasai.apk.j.m */
/* loaded from: classes2.dex */
public class MyDataCleanManager {
    /* renamed from: a */
    public static String m3844a(Context context) throws Exception {
        long b = m3841b(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            b += m3841b(context.getExternalCacheDir());
        }
        return m3845a(b);
    }

    /* renamed from: b */
    public static void m3842b(Context context) {
        m3843a(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            m3843a(context.getExternalCacheDir());
            context.deleteDatabase("webview.db");
            context.deleteDatabase("webviewCache.db");
        }
    }

    /* renamed from: a */
    private static boolean m3843a(File file) {
        if (file != null && file.isDirectory()) {
            for (String str : file.list()) {
                if (!m3843a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file != null && file.delete();
    }

    /* renamed from: b */
    private static long m3841b(File file) throws Exception {
        File[] listFiles;
        long j = 0;
        try {
            for (File file2 : file.listFiles()) {
                if (file2.isDirectory()) {
                    j += m3841b(file2);
                } else {
                    j += file2.length();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return j;
    }

    /* renamed from: a */
    private static String m3845a(double d) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return d + "Byte";
        }
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            BigDecimal bigDecimal = new BigDecimal(Double.toString(d2));
            return bigDecimal.setScale(2, 4).toPlainString() + "KB";
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            BigDecimal bigDecimal2 = new BigDecimal(Double.toString(d3));
            return bigDecimal2.setScale(2, 4).toPlainString() + "MB";
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            BigDecimal bigDecimal3 = new BigDecimal(Double.toString(d4));
            return bigDecimal3.setScale(2, 4).toPlainString() + "GB";
        }
        BigDecimal bigDecimal4 = new BigDecimal(d5);
        return bigDecimal4.setScale(2, 4).toPlainString() + "TB";
    }
}
