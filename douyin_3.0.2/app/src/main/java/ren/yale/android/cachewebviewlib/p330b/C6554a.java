package ren.yale.android.cachewebviewlib.p330b;

import android.content.Context;
import android.content.pm.PackageManager;

/* compiled from: AppUtils.java */
/* renamed from: ren.yale.android.cachewebviewlib.b.a */
/* loaded from: classes2.dex */
public class C6554a {
    /* renamed from: a */
    public static int m564a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }
}
