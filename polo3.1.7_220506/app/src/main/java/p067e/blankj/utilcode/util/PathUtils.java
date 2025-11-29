package p067e.blankj.utilcode.util;

import android.os.Environment;
import com.blankj.utilcode.util.Utils;
import java.io.File;

/* renamed from: e.b.a.b.k */
/* loaded from: classes.dex */
public class PathUtils {
    /* renamed from: a */
    public static String m10258a() {
        return m10255c() ? "" : m10257a(Utils.m21318c().getExternalCacheDir());
    }

    /* renamed from: b */
    public static String m10256b() {
        return m10255c() ? "" : m10257a(Utils.m21318c().getExternalFilesDir(null));
    }

    /* renamed from: c */
    public static boolean m10255c() {
        return !"mounted".equals(Environment.getExternalStorageState());
    }

    /* renamed from: a */
    public static String m10257a(File file) {
        return file == null ? "" : file.getAbsolutePath();
    }
}
