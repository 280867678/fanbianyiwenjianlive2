package com.android.volley.toolbox;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.http.AndroidHttpClient;
import android.os.Build;
import com.android.volley.C3109i;
import java.io.File;

/* renamed from: com.android.volley.toolbox.t */
/* loaded from: classes2.dex */
public class C3155t {

    /* renamed from: a */
    private static final String f9442a = "volley";

    /* renamed from: a */
    public static C3109i m61583a(Context context, AbstractC3135i iVar) {
        String str;
        File file = new File(context.getCacheDir(), f9442a);
        try {
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            str = packageName + "/" + packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            str = "volley/0";
        }
        if (iVar == null) {
            if (Build.VERSION.SDK_INT >= 9) {
                iVar = new C3136j();
            } else {
                iVar = new C3132g(AndroidHttpClient.newInstance(str));
            }
        }
        C3109i iVar2 = new C3109i(new C3128f(file), new C3124c(iVar));
        iVar2.m61720a();
        return iVar2;
    }

    /* renamed from: a */
    public static C3109i m61584a(Context context) {
        return m61583a(context, null);
    }
}
