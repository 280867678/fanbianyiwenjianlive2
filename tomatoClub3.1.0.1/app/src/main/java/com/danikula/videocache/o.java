package com.danikula.videocache;

import android.content.Context;
import android.os.Environment;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.io.File;
import org.slf4j.b;
import org.slf4j.c;

/* compiled from: StorageUtils.java */
/* loaded from: classes.dex */
final class o {
    private static final b a = c.a("StorageUtils");

    private static File a(Context context, boolean z) {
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
        a.warn("Can't define system cache directory! '" + str2 + "%s' will be used.");
        return new File(str2);
    }

    public static File b(Context context) {
        return new File(a(context, true), "video");
    }

    private static File a(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), JThirdPlatFormInterface.KEY_DATA), context.getPackageName()), "files");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        a.warn("Unable to create external cache directory");
        return null;
    }
}
