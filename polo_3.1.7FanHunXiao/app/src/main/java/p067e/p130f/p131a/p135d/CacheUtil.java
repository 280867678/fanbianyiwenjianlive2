package p067e.p130f.p131a.p135d;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.math.BigDecimal;

/* renamed from: e.f.a.d.d */
/* loaded from: classes.dex */
public class CacheUtil {
    /* renamed from: a */
    public static String m9217a(double d) {
        double d2 = d / 1024.0d;
        if (d2 < 1.0d) {
            return d + "B";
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

    /* renamed from: b */
    public static String m9214b(Context context) {
        try {
            long b = m9213b(context.getCacheDir());
            if (Environment.getExternalStorageState().equals("mounted")) {
                b += m9213b(context.getExternalCacheDir());
            }
            return m9217a(b);
        } catch (Exception e) {
            e.printStackTrace();
            return "0.00M";
        }
    }

    /* renamed from: b */
    public static long m9213b(File file) throws Exception {
        long j;
        long j2 = 0;
        try {
            File[] listFiles = file.listFiles();
            if (listFiles != null && listFiles.length > 0) {
                for (File file2 : listFiles) {
                    if (file2.isDirectory()) {
                        j = m9213b(file2);
                    } else {
                        j = file2.length();
                    }
                    j2 += j;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return j2;
    }

    /* renamed from: a */
    public static void m9216a(Context context) {
        m9215a(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            m9215a(context.getExternalCacheDir());
        }
    }

    /* renamed from: a */
    public static void m9215a(File file) {
        if (file != null) {
            try {
                if (file.isDirectory()) {
                    String[] list = file.list();
                    if (list != null && list.length > 0) {
                        for (String str : list) {
                            m9215a(new File(file, str));
                        }
                    }
                } else if (file.isFile()) {
                    file.delete();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
