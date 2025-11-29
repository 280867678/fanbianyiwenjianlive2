package p063c.p089d.p090a.p093l;

import android.os.Build;
import android.os.Environment;
import android.util.Log;
import com.basics.frame.base.ApplicationC3387b;
import java.io.File;
import java.io.FileInputStream;
import java.text.DecimalFormat;

/* renamed from: c.d.a.l.n */
/* loaded from: classes.dex */
public class C1483n {
    /* renamed from: a */
    public static double m21667a(long j, int i) {
        double d;
        double d2;
        double d3;
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        if (i != 1) {
            if (i == 2) {
                d2 = j;
                d3 = 1024.0d;
            } else if (i == 3) {
                d2 = j;
                d3 = 1048576.0d;
            } else if (i != 4) {
                return 0.0d;
            } else {
                d2 = j;
                d3 = 1.073741824E9d;
            }
            d = d2 / d3;
        } else {
            d = j;
        }
        return Double.parseDouble(decimalFormat.format(d));
    }

    /* renamed from: b */
    public static String m21666b() {
        return (Build.VERSION.SDK_INT < 29 ? Environment.getExternalStorageDirectory() : ApplicationC3387b.f13696a.getExternalFilesDir("file")).getAbsolutePath();
    }

    /* renamed from: c */
    public static String m21665c() {
        String str = C1477i.f6869a;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdir();
        }
        return str;
    }

    /* renamed from: d */
    public static long m21664d(File file) {
        if (file.exists()) {
            return new FileInputStream(file).available();
        }
        file.createNewFile();
        Log.e("获取文件大小", "文件不存在!");
        return 0L;
    }

    /* renamed from: e */
    public static String m21663e() {
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
    }
}
