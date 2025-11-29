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

/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public Context f7160a;

    /* renamed from: b  reason: collision with root package name */
    public ResolveInfo f7161b;

    /* renamed from: c  reason: collision with root package name */
    public Drawable f7162c;

    /* renamed from: d  reason: collision with root package name */
    public String f7163d;

    /* renamed from: e  reason: collision with root package name */
    public String f7164e;

    /* renamed from: f  reason: collision with root package name */
    public String f7165f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f7166g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f7167h;

    /* renamed from: i  reason: collision with root package name */
    public String f7168i;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b(android.content.Context r3, int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.f7163d = r0
            r2.f7164e = r0
            r1 = 0
            r2.f7166g = r1
            r2.f7167h = r1
            r2.f7168i = r0
            r0 = 0
            r1 = -1
            if (r4 == r1) goto L_0x001d
            android.content.res.Resources r1 = r3.getResources()     // Catch: Exception -> 0x001d
            android.graphics.drawable.Drawable r4 = r1.getDrawable(r4)     // Catch: Exception -> 0x001d
            goto L_0x001e
        L_0x001d:
            r4 = r0
        L_0x001e:
            if (r4 != 0) goto L_0x0026
            java.lang.String r4 = "application_icon"
            android.graphics.drawable.Drawable r4 = com.tencent.smtt.sdk.ui.dialog.e.a(r4)
        L_0x0026:
            android.content.Context r3 = r3.getApplicationContext()
            r2.f7160a = r3
            r2.f7161b = r0
            r2.f7165f = r0
            r2.f7162c = r4
            r2.f7163d = r6
            r3 = 1
            r2.f7166g = r3
            r2.f7168i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.ui.dialog.b.<init>(android.content.Context, int, java.lang.String, java.lang.String):void");
    }

    public b(Context context, ResolveInfo resolveInfo) {
        this.f7163d = "";
        this.f7164e = "";
        this.f7166g = false;
        this.f7167h = false;
        this.f7168i = "";
        this.f7160a = context.getApplicationContext();
        this.f7161b = resolveInfo;
        this.f7162c = null;
        this.f7163d = null;
        this.f7165f = null;
    }

    public b(Context context, Drawable drawable, String str, String str2, String str3) {
        this.f7163d = "";
        this.f7164e = "";
        this.f7166g = false;
        this.f7167h = false;
        this.f7168i = "";
        this.f7160a = context.getApplicationContext();
        this.f7161b = null;
        this.f7162c = drawable;
        this.f7163d = str;
        this.f7165f = str2;
        this.f7167h = true;
        this.f7164e = str3;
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
        Drawable drawable = this.f7162c;
        if (drawable != null) {
            return drawable;
        }
        Drawable a2 = a(this.f7160a, d());
        if (a2 != null) {
            return a2;
        }
        ResolveInfo resolveInfo = this.f7161b;
        return resolveInfo != null ? resolveInfo.loadIcon(this.f7160a.getPackageManager()) : this.f7162c;
    }

    public void a(ResolveInfo resolveInfo) {
        this.f7161b = resolveInfo;
    }

    public void a(Drawable drawable) {
        this.f7162c = drawable;
    }

    public void a(String str) {
        this.f7164e = str;
    }

    public void a(boolean z) {
        this.f7167h = z;
    }

    public String b() {
        ResolveInfo resolveInfo = this.f7161b;
        return resolveInfo != null ? resolveInfo.loadLabel(this.f7160a.getPackageManager()).toString() : this.f7163d;
    }

    public ResolveInfo c() {
        return this.f7161b;
    }

    public String d() {
        ResolveInfo resolveInfo = this.f7161b;
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        String str = this.f7165f;
        return str == null ? "" : str;
    }

    public boolean e() {
        return this.f7166g;
    }

    public boolean f() {
        return this.f7167h;
    }

    public String g() {
        return this.f7168i;
    }

    public String h() {
        return this.f7164e;
    }
}
