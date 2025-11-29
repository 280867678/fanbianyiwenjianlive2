package ren.yale.android.cachewebviewlib.p357b;

import android.content.Context;
import android.content.pm.PackageManager;

/* compiled from: AppUtils.java */
/* renamed from: ren.yale.android.cachewebviewlib.b.a */
/* loaded from: classes2.dex */
public class C7622a {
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
