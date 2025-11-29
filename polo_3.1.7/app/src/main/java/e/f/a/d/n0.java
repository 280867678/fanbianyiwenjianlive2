package e.f.a.d;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;

/* compiled from: VersionUtil.java */
/* loaded from: classes.dex */
public class n0 {

    /* renamed from: a  reason: collision with root package name */
    public static String f8728a;

    public static String a(Context context) {
        if (TextUtils.isEmpty(f8728a)) {
            try {
                f8728a = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return f8728a;
    }

    public static boolean b(Context context, String str) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        for (int i2 = 0; i2 < installedPackages.size(); i2++) {
            if (installedPackages.get(i2).packageName.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        String a2 = a(context);
        if (TextUtils.isEmpty(a2)) {
            return true;
        }
        return a2.equals(str);
    }

    public static void a(Context context, String str) {
        if (b(context, str)) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.DELETE");
            intent.setData(Uri.parse("package:" + str));
            context.startActivity(intent);
        }
    }
}
