package e.g.a;

import android.content.Context;
import android.os.Environment;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.db.DBHelper;
import com.shuyu.gsyvideoplayer.utils.StorageUtils;
import java.io.File;

/* compiled from: StorageUtils.java */
/* loaded from: classes.dex */
public final class q {
    public static File a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File a2 = (!z || !"mounted".equals(str)) ? null : a(context);
        if (a2 == null) {
            a2 = context.getCacheDir();
        }
        if (a2 != null) {
            return a2;
        }
        String str2 = "/data/data/" + context.getPackageName() + "/cache/";
        f.c("Can't define system cache directory! '" + str2 + "%s' will be used.");
        return new File(str2);
    }

    public static File b(Context context) {
        return new File(a(context, true), StorageUtils.INDIVIDUAL_DIR_NAME);
    }

    public static File a(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), CacheEntity.DATA), context.getPackageName()), DBHelper.TABLE_CACHE);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        f.c("Unable to create external cache directory");
        return null;
    }
}
