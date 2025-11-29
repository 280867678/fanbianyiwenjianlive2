package com.tencent.smtt.sdk.ui.dialog;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import com.tencent.smtt.sdk.TbsConfig;
import java.io.BufferedInputStream;

public class b {
    private Context a;
    private ResolveInfo b;
    private Drawable c;
    private String d = "";
    private String e = "";
    private String f;
    private boolean g = false;
    private boolean h = false;
    private String i = "";

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0020  */
    b(Context context, int i2, String str, String str2) {
        Drawable drawable;
        if (i2 != -1) {
            try {
                drawable = context.getResources().getDrawable(i2);
            } catch (Exception unused) {
            }
            drawable = drawable == null ? e.a("application_icon") : drawable;
            this.a = context.getApplicationContext();
            this.b = null;
            this.f = null;
            this.c = drawable;
            this.d = str2;
            this.g = true;
            this.i = str;
        }
        drawable = null;
        if (drawable == null) {
        }
        this.a = context.getApplicationContext();
        this.b = null;
        this.f = null;
        this.c = drawable;
        this.d = str2;
        this.g = true;
        this.i = str;
    }

    b(Context context, ResolveInfo resolveInfo) {
        this.a = context.getApplicationContext();
        this.b = resolveInfo;
        this.c = null;
        this.d = null;
        this.f = null;
    }

    b(Context context, Drawable drawable, String str, String str2, String str3) {
        this.a = context.getApplicationContext();
        this.b = null;
        this.c = drawable;
        this.d = str;
        this.f = str2;
        this.h = true;
        this.e = str3;
    }

    public static Drawable a(Context context, String str) {
        if (TbsConfig.APP_QB.equals(str)) {
            try {
                return e.a("application_icon");
            } catch (Throwable th) {
                Log.e("error", "getApkIcon Error:" + Log.getStackTraceString(th));
                return null;
            }
        } else {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
                if (applicationInfo == null) {
                    return null;
                }
                Resources resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                TypedValue typedValue = new TypedValue();
                resourcesForApplication.getValue(applicationInfo.icon, typedValue, true);
                try {
                    return Drawable.createFromResourceStream(resourcesForApplication, typedValue, new BufferedInputStream(resourcesForApplication.getAssets().openNonAssetFd(typedValue.assetCookie, typedValue.string.toString()).createInputStream()), null);
                } catch (Exception unused) {
                    return null;
                }
            } catch (Exception e2) {
                Log.e("sdk", "e = " + e2);
                return null;
            }
        }
    }

    public Drawable a() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable;
        }
        Drawable a2 = a(this.a, d());
        if (a2 != null) {
            return a2;
        }
        ResolveInfo resolveInfo = this.b;
        return resolveInfo != null ? resolveInfo.loadIcon(this.a.getPackageManager()) : this.c;
    }

    public void a(ResolveInfo resolveInfo) {
        this.b = resolveInfo;
    }

    public void a(Drawable drawable) {
        this.c = drawable;
    }

    public void a(String str) {
        this.e = str;
    }

    public void a(boolean z) {
        this.h = z;
    }

    public String b() {
        ResolveInfo resolveInfo = this.b;
        return resolveInfo != null ? resolveInfo.loadLabel(this.a.getPackageManager()).toString() : this.d;
    }

    public ResolveInfo c() {
        return this.b;
    }

    public String d() {
        ResolveInfo resolveInfo = this.b;
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        String str = this.f;
        return str == null ? "" : str;
    }

    public boolean e() {
        return this.g;
    }

    public boolean f() {
        return this.h;
    }

    public String g() {
        return this.i;
    }

    public String h() {
        return this.e;
    }
}
