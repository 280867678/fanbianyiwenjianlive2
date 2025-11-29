package com.danikula.videocache;

import android.content.Context;
import android.os.Environment;
import com.umeng.socialize.net.dplus.p431a.C16399a;
import java.io.File;
import org.slf4j.AbstractC21529c;
import org.slf4j.C21530d;

/* renamed from: com.danikula.videocache.u */
/* loaded from: classes2.dex */
final class C4482u {

    /* renamed from: a */
    private static final AbstractC21529c f13091a = C21530d.m1120a("StorageUtils");

    /* renamed from: b */
    private static final String f13092b = "video";

    C4482u() {
    }

    /* renamed from: a */
    public static File m55584a(Context context) {
        return new File(m55583a(context, true), "video");
    }

    /* renamed from: a */
    private static File m55583a(Context context, boolean z) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File b = (!z || !"mounted".equals(str)) ? null : m55582b(context);
        if (b == null) {
            b = context.getCacheDir();
        }
        if (b != null) {
            return b;
        }
        String str2 = C16399a.f51338a + context.getPackageName() + "/cache/";
        f13091a.warn("Can't define system cache directory! '" + str2 + "%s' will be used.");
        return new File(str2);
    }

    /* renamed from: b */
    private static File m55582b(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        f13091a.warn("Unable to create external cache directory");
        return null;
    }
}
