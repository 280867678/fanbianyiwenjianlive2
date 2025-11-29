package com.ksad.download;

import android.content.Context;
import java.io.File;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a */
    public static boolean f1332a;

    /* renamed from: b */
    private static Context f1333b;
    private static File c;
    private static a d;

    public static Context a() {
        return f1333b;
    }

    public static void a(Context context) {
        f1333b = context.getApplicationContext();
    }

    public static void a(DownloadTask downloadTask, String str) {
        d.a(downloadTask, str);
    }

    public static void a(a aVar) {
        d = aVar;
    }

    public static void a(File file) {
        c = file;
    }

    public static File b() {
        return c;
    }
}
