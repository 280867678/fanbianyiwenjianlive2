package androidx.core.p033os;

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
    public static final String f4917a = "unknown";

    /* renamed from: b */
    private static final String f4918b = "EnvironmentCompat";

    @NonNull
    /* renamed from: a */
    public static String m39296a(@NonNull File file) {
        if (Build.VERSION.SDK_INT >= 21) {
            return Environment.getExternalStorageState(file);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            return Environment.getStorageState(file);
        }
        try {
            return file.getCanonicalPath().startsWith(Environment.getExternalStorageDirectory().getCanonicalPath()) ? Environment.getExternalStorageState() : "unknown";
        } catch (IOException e) {
            Log.w(f4918b, "Failed to resolve canonical path: " + e);
            return "unknown";
        }
    }

    private EnvironmentCompat() {
    }
}
