package com.tencent.smtt.sdk.p107ui.dialog;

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

/* renamed from: com.tencent.smtt.sdk.ui.dialog.b */
public class C4703b {

    /* renamed from: a */
    private Context f2621a;

    /* renamed from: b */
    private ResolveInfo f2622b;

    /* renamed from: c */
    private Drawable f2623c;

    /* renamed from: d */
    private String f2624d = "";

    /* renamed from: e */
    private String f2625e = "";

    /* renamed from: f */
    private String f2626f;

    /* renamed from: g */
    private boolean f2627g = false;

    /* renamed from: h */
    private boolean f2628h = false;

    /* renamed from: i */
    private String f2629i = "";

    /* JADX WARNING: Removed duplicated region for block: B:7:0x0021  */
    C4703b(Context context, int i, String str, String str2) {
        Drawable drawable;
        if (i != -1) {
            try {
                drawable = context.getResources().getDrawable(i);
            } catch (Exception unused) {
            }
            drawable = drawable == null ? C4709e.m2822a("application_icon") : drawable;
            this.f2621a = context.getApplicationContext();
            this.f2622b = null;
            this.f2626f = null;
            this.f2623c = drawable;
            this.f2624d = str2;
            this.f2627g = true;
            this.f2629i = str;
        }
        drawable = null;
        if (drawable == null) {
        }
        this.f2621a = context.getApplicationContext();
        this.f2622b = null;
        this.f2626f = null;
        this.f2623c = drawable;
        this.f2624d = str2;
        this.f2627g = true;
        this.f2629i = str;
    }

    C4703b(Context context, ResolveInfo resolveInfo) {
        this.f2621a = context.getApplicationContext();
        this.f2622b = resolveInfo;
        this.f2623c = null;
        this.f2624d = null;
        this.f2626f = null;
    }

    C4703b(Context context, Drawable drawable, String str, String str2, String str3) {
        this.f2621a = context.getApplicationContext();
        this.f2622b = null;
        this.f2623c = drawable;
        this.f2624d = str;
        this.f2626f = str2;
        this.f2628h = true;
        this.f2625e = str3;
    }

    /* renamed from: a */
    public static Drawable m2788a(Context context, String str) {
        if (TbsConfig.APP_QB.equals(str)) {
            try {
                return C4709e.m2822a("application_icon");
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
            } catch (Exception e) {
                Log.e("sdk", "e = " + e);
                return null;
            }
        }
    }

    /* renamed from: a */
    public Drawable mo52459a() {
        Drawable drawable = this.f2623c;
        if (drawable != null) {
            return drawable;
        }
        Drawable a = m2788a(this.f2621a, mo52466d());
        if (a != null) {
            return a;
        }
        ResolveInfo resolveInfo = this.f2622b;
        return resolveInfo != null ? resolveInfo.loadIcon(this.f2621a.getPackageManager()) : this.f2623c;
    }

    /* renamed from: a */
    public void mo52460a(ResolveInfo resolveInfo) {
        this.f2622b = resolveInfo;
    }

    /* renamed from: a */
    public void mo52461a(Drawable drawable) {
        this.f2623c = drawable;
    }

    /* renamed from: a */
    public void mo52462a(String str) {
        this.f2625e = str;
    }

    /* renamed from: a */
    public void mo52463a(boolean z) {
        this.f2628h = z;
    }

    /* renamed from: b */
    public String mo52464b() {
        ResolveInfo resolveInfo = this.f2622b;
        return resolveInfo != null ? resolveInfo.loadLabel(this.f2621a.getPackageManager()).toString() : this.f2624d;
    }

    /* renamed from: c */
    public ResolveInfo mo52465c() {
        return this.f2622b;
    }

    /* renamed from: d */
    public String mo52466d() {
        ResolveInfo resolveInfo = this.f2622b;
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        String str = this.f2626f;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public boolean mo52467e() {
        return this.f2627g;
    }

    /* renamed from: f */
    public boolean mo52468f() {
        return this.f2628h;
    }

    /* renamed from: g */
    public String mo52469g() {
        return this.f2629i;
    }

    /* renamed from: h */
    public String mo52470h() {
        return this.f2625e;
    }
}
