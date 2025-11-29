package p067e.p157g.p158a;

import android.content.Context;
import android.os.Environment;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.p016db.DBHelper;
import java.io.File;

/* renamed from: e.g.a.q */
/* loaded from: classes.dex */
public final class StorageUtils {
    /* renamed from: a */
    public static File m8876a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File a = (!z || !"mounted".equals(str)) ? null : m8877a(context);
        if (a == null) {
            a = context.getCacheDir();
        }
        if (a != null) {
            return a;
        }
        String str2 = "/data/data/" + context.getPackageName() + "/cache/";
        HttpProxyCacheDebuger.m8956c("Can't define system cache directory! '" + str2 + "%s' will be used.");
        return new File(str2);
    }

    /* renamed from: b */
    public static File m8875b(Context context) {
        return new File(m8876a(context, true), com.shuyu.gsyvideoplayer.utils.StorageUtils.INDIVIDUAL_DIR_NAME);
    }

    /* renamed from: a */
    public static File m8877a(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), CacheEntity.DATA), context.getPackageName()), DBHelper.TABLE_CACHE);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        HttpProxyCacheDebuger.m8956c("Unable to create external cache directory");
        return null;
    }
}
