package com.bumptech.glide.load.engine.p148c;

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
    private static final String f13579a = "GlideRuntimeCompat";

    /* renamed from: b */
    private static final String f13580b = "cpu[0-9]+";

    /* renamed from: c */
    private static final String f13581c = "/sys/devices/system/cpu/";

    private RuntimeCompat() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m28098a() {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        return Build.VERSION.SDK_INT < 17 ? Math.max(m28097b(), availableProcessors) : availableProcessors;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    private static int m28097b() {
        File[] fileArr;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            File file = new File(f13581c);
            final Pattern compile = Pattern.compile(f13580b);
            fileArr = file.listFiles(new FilenameFilter() { // from class: com.bumptech.glide.load.engine.c.b.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    return compile.matcher(str).matches();
                }
            });
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        } catch (Throwable th) {
            try {
                if (Log.isLoggable(f13579a, 6)) {
                    Log.e(f13579a, "Failed to calculate accurate cpu count", th);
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
