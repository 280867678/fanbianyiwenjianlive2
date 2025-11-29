package j.a.i;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;

/* compiled from: SkinFileUtils.java */
/* loaded from: classes.dex */
public class d {
    private static String a(Context context) {
        File externalCacheDir;
        if (!Environment.getExternalStorageState().equals("mounted") || (externalCacheDir = context.getExternalCacheDir()) == null || (!externalCacheDir.exists() && !externalCacheDir.mkdirs())) {
            return context.getCacheDir().getAbsolutePath();
        }
        return externalCacheDir.getAbsolutePath();
    }

    public static String b(Context context) {
        File file = new File(a(context), c.SKIN_DEPLOY_PATH);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public static boolean a(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }
}
