package android.support.p019v4.content.p020pm;

import android.content.pm.PackageInfo;
import android.os.Build;
import android.support.annotation.AbstractC0208af;

/* renamed from: android.support.v4.content.pm.PackageInfoCompat */
/* loaded from: classes3.dex */
public final class PackageInfoCompat {
    public static long getLongVersionCode(@AbstractC0208af PackageInfo packageInfo) {
        if (Build.VERSION.SDK_INT >= 28) {
            return packageInfo.getLongVersionCode();
        }
        return packageInfo.versionCode;
    }

    private PackageInfoCompat() {
    }
}
