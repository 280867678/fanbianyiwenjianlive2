package tencent.p090c7;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import tencent.p310j7.C2601b;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.f */
/* loaded from: classes.dex */
public class C1259f {

    /* renamed from: a */
    public static boolean f6604a = false;

    /* renamed from: b */
    public static boolean f6605b = false;

    /* renamed from: c */
    public static final AtomicBoolean f6606c = new AtomicBoolean();

    static {
        new AtomicBoolean();
    }

    /* renamed from: a */
    public static boolean m9498a(Context context) {
        try {
            if (!f6605b) {
                PackageInfo packageInfo = C2601b.m7801a(context).f11596a.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                C1260g.m9497a(context);
                if (packageInfo == null || C1260g.m9494d(packageInfo, false) || !C1260g.m9494d(packageInfo, true)) {
                    f6604a = false;
                } else {
                    f6604a = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);
        } finally {
            f6605b = true;
        }
        return f6604a || !"user".equals(Build.TYPE);
    }
}
