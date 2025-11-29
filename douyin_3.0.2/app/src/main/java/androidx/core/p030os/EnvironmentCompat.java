package androidx.core.p030os;

import android.os.Build;
import android.os.Environment;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;

/* renamed from: androidx.core.os.d */
/* loaded from: classes.dex */
public final class EnvironmentCompat {

    /* renamed from: a */
    public static final String f3543a = "unknown";

    /* renamed from: b */
    private static final String f3544b = "EnvironmentCompat";

    /* renamed from: a */
    public static String m35524a(@NonNull File file) {
        if (Build.VERSION.SDK_INT >= 19) {
            return Environment.getStorageState(file);
        }
        try {
            return file.getCanonicalPath().startsWith(Environment.getExternalStorageDirectory().getCanonicalPath()) ? Environment.getExternalStorageState() : "unknown";
        } catch (IOException e) {
            Log.w(f3544b, "Failed to resolve canonical path: " + e);
            return "unknown";
        }
    }

    private EnvironmentCompat() {
    }
}
