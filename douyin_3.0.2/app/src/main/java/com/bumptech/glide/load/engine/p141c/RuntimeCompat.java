package com.bumptech.glide.load.engine.p141c;

import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* renamed from: com.bumptech.glide.load.engine.c.b */
/* loaded from: classes.dex */
final class RuntimeCompat {

    /* renamed from: a */
    private static final String f11835a = "GlideRuntimeCompat";

    /* renamed from: b */
    private static final String f11836b = "cpu[0-9]+";

    /* renamed from: c */
    private static final String f11837c = "/sys/devices/system/cpu/";

    private RuntimeCompat() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m24965a() {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        return Build.VERSION.SDK_INT < 17 ? Math.max(m24964b(), availableProcessors) : availableProcessors;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    private static int m24964b() {
        File[] fileArr;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            File file = new File(f11837c);
            final Pattern compile = Pattern.compile(f11836b);
            fileArr = file.listFiles(new FilenameFilter() { // from class: com.bumptech.glide.load.engine.c.b.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    return compile.matcher(str).matches();
                }
            });
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        } catch (Throwable th) {
            try {
                if (Log.isLoggable(f11835a, 6)) {
                    Log.e(f11835a, "Failed to calculate accurate cpu count", th);
                }
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                fileArr = null;
            } catch (Throwable th2) {
                StrictMode.setThreadPolicy(allowThreadDiskReads);
                throw th2;
            }
        }
        return Math.max(1, fileArr != null ? fileArr.length : 0);
    }
}
