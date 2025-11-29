package com.tencent.smtt.sdk.p059ui.dialog;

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
/* loaded from: classes2.dex */
public class C3766b {

    /* renamed from: a */
    public Context f11276a;

    /* renamed from: b */
    public ResolveInfo f11277b;

    /* renamed from: c */
    public Drawable f11278c;

    /* renamed from: d */
    public String f11279d;

    /* renamed from: e */
    public String f11280e;

    /* renamed from: f */
    public String f11281f;

    /* renamed from: g */
    public boolean f11282g;

    /* renamed from: h */
    public boolean f11283h;

    /* renamed from: i */
    public String f11284i;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3766b(Context context, int i, String str, String str2) {
        Drawable drawable;
        this.f11279d = "";
        this.f11280e = "";
        this.f11282g = false;
        this.f11283h = false;
        this.f11284i = "";
        if (i != -1) {
            try {
                drawable = context.getResources().getDrawable(i);
            } catch (Exception unused) {
            }
            drawable = drawable == null ? C3772e.m11483a("application_icon") : drawable;
            this.f11276a = context.getApplicationContext();
            this.f11277b = null;
            this.f11281f = null;
            this.f11278c = drawable;
            this.f11279d = str2;
            this.f11282g = true;
            this.f11284i = str;
        }
        drawable = null;
        if (drawable == null) {
        }
        this.f11276a = context.getApplicationContext();
        this.f11277b = null;
        this.f11281f = null;
        this.f11278c = drawable;
        this.f11279d = str2;
        this.f11282g = true;
        this.f11284i = str;
    }

    public C3766b(Context context, ResolveInfo resolveInfo) {
        this.f11279d = "";
        this.f11280e = "";
        this.f11282g = false;
        this.f11283h = false;
        this.f11284i = "";
        this.f11276a = context.getApplicationContext();
        this.f11277b = resolveInfo;
        this.f11278c = null;
        this.f11279d = null;
        this.f11281f = null;
    }

    public C3766b(Context context, Drawable drawable, String str, String str2, String str3) {
        this.f11279d = "";
        this.f11280e = "";
        this.f11282g = false;
        this.f11283h = false;
        this.f11284i = "";
        this.f11276a = context.getApplicationContext();
        this.f11277b = null;
        this.f11278c = drawable;
        this.f11279d = str;
        this.f11281f = str2;
        this.f11283h = true;
        this.f11280e = str3;
    }

    /* renamed from: a */
    public static Drawable m11516a(Context context, String str) {
        if (TbsConfig.APP_QB.equals(str)) {
            try {
                return C3772e.m11483a("application_icon");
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
    public Drawable m11517a() {
        Drawable drawable = this.f11278c;
        if (drawable != null) {
            return drawable;
        }
        Drawable a = m11516a(this.f11276a, m11509d());
        if (a != null) {
            return a;
        }
        ResolveInfo resolveInfo = this.f11277b;
        return resolveInfo != null ? resolveInfo.loadIcon(this.f11276a.getPackageManager()) : this.f11278c;
    }

    /* renamed from: a */
    public void m11515a(ResolveInfo resolveInfo) {
        this.f11277b = resolveInfo;
    }

    /* renamed from: a */
    public void m11514a(Drawable drawable) {
        this.f11278c = drawable;
    }

    /* renamed from: a */
    public void m11513a(String str) {
        this.f11280e = str;
    }

    /* renamed from: a */
    public void m11512a(boolean z) {
        this.f11283h = z;
    }

    /* renamed from: b */
    public String m11511b() {
        ResolveInfo resolveInfo = this.f11277b;
        return resolveInfo != null ? resolveInfo.loadLabel(this.f11276a.getPackageManager()).toString() : this.f11279d;
    }

    /* renamed from: c */
    public ResolveInfo m11510c() {
        return this.f11277b;
    }

    /* renamed from: d */
    public String m11509d() {
        ResolveInfo resolveInfo = this.f11277b;
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        String str = this.f11281f;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public boolean m11508e() {
        return this.f11282g;
    }

    /* renamed from: f */
    public boolean m11507f() {
        return this.f11283h;
    }

    /* renamed from: g */
    public String m11506g() {
        return this.f11284i;
    }

    /* renamed from: h */
    public String m11505h() {
        return this.f11280e;
    }
}
