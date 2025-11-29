package e.f.a.d;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.math.BigDecimal;

/* compiled from: CacheUtil.java */
/* loaded from: classes.dex */
public class d {
    public static String a(double d2) {
        double d3 = d2 / 1024.0d;
        if (d3 < 1.0d) {
            return d2 + "B";
        }
        double d4 = d3 / 1024.0d;
        if (d4 < 1.0d) {
            BigDecimal bigDecimal = new BigDecimal(Double.toString(d3));
            return bigDecimal.setScale(2, 4).toPlainString() + "KB";
        }
        double d5 = d4 / 1024.0d;
        if (d5 < 1.0d) {
            BigDecimal bigDecimal2 = new BigDecimal(Double.toString(d4));
            return bigDecimal2.setScale(2, 4).toPlainString() + "MB";
        }
        double d6 = d5 / 1024.0d;
        if (d6 < 1.0d) {
            BigDecimal bigDecimal3 = new BigDecimal(Double.toString(d5));
            return bigDecimal3.setScale(2, 4).toPlainString() + "GB";
        }
        BigDecimal bigDecimal4 = new BigDecimal(d6);
        return bigDecimal4.setScale(2, 4).toPlainString() + "TB";
    }

    public static String b(Context context) {
        try {
            long b2 = b(context.getCacheDir());
            if (Environment.getExternalStorageState().equals("mounted")) {
                b2 += b(context.getExternalCacheDir());
            }
            return a(b2);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "0.00M";
        }
    }

    public static long b(File file) throws Exception {
        long j;
        long j2 = 0;
        try {
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length > 0) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        j = b(file2);
                    } else {
                        j = file2.length();
                    }
                    j2 += j;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return j2;
    }

    public static void a(Context context) {
        a(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            a(context.getExternalCacheDir());
        }
    }

    public static void a(File file) {
        if (file != null) {
            try {
                if (file.isDirectory()) {
                    String[] list = file.list();
                    if (list != null && list.length > 0) {
                        for (String str : list) {
                            a(new File(file, str));
                        }
                    }
                } else if (file.isFile()) {
                    file.delete();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
