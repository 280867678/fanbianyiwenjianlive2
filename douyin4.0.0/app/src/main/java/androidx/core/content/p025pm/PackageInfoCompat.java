package androidx.core.content.p025pm;

import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.content.pm.b */
/* loaded from: classes.dex */
public final class PackageInfoCompat {
    /* renamed from: a */
    public static long m39707a(@NonNull PackageInfo packageInfo) {
        if (Build.VERSION.SDK_INT >= 28) {
            return packageInfo.getLongVersionCode();
        }
        return packageInfo.versionCode;
    }

    private PackageInfoCompat() {
    }
}
