package e.b.a.b;

import android.os.Environment;
import com.blankj.utilcode.util.Utils;
import java.io.File;

/* compiled from: PathUtils.java */
/* loaded from: classes.dex */
public class k {
    public static String a() {
        return c() ? "" : a(Utils.c().getExternalCacheDir());
    }

    public static String b() {
        return c() ? "" : a(Utils.c().getExternalFilesDir(null));
    }

    public static boolean c() {
        return !"mounted".equals(Environment.getExternalStorageState());
    }

    public static String a(File file) {
        return file == null ? "" : file.getAbsolutePath();
    }
}
