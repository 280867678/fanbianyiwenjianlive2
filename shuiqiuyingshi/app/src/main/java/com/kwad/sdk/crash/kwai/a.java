package com.kwad.sdk.crash.kwai;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static Context f3573a;

    /* renamed from: b  reason: collision with root package name */
    private static String f3574b;

    public static File a() {
        File file = !TextUtils.isEmpty(f3574b) ? new File(f3574b) : new File(a(f3573a), "kwad_ex");
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private static File a(Context context) {
        File file = null;
        if (Build.VERSION.SDK_INT >= 29) {
            return new File(context.getExternalFilesDir(null).getAbsolutePath());
        }
        if (Build.VERSION.SDK_INT >= 24) {
            file = context.getDataDir();
        }
        if (file == null) {
            file = new File(Environment.getDataDirectory().getPath() + "/data/" + context.getPackageName());
            if (!file.exists()) {
                return new File("/data/data/" + context.getPackageName());
            }
        }
        return file;
    }

    public static void a(Context context, String str) {
        f3573a = context;
        f3574b = str;
    }

    public static boolean a(File file) {
        if (file == null) {
            return false;
        }
        return file.exists() || file.mkdirs();
    }

    public static File b() {
        return new File(a(), "java_crash/dump");
    }

    public static File c() {
        return new File(a(), "anr_log/dump");
    }

    public static File d() {
        return new File(a(), "native_crash_log/dump");
    }
}
