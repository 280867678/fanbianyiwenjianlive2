package p067e.blankj.utilcode.util;

import android.content.pm.PackageManager;
import android.support.annotation.NonNull;
import com.blankj.utilcode.util.Utils;

/* renamed from: e.b.a.b.a */
/* loaded from: classes.dex */
public final class AppUtils {
    /* renamed from: a */
    public static boolean m10413a(@NonNull String str) {
        if (str != null) {
            try {
                return Utils.m21318c().getPackageManager().getApplicationInfo(str, 0) != null;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return false;
            }
        } else {
            throw new NullPointerException("Argument 'pkgName' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }
}
