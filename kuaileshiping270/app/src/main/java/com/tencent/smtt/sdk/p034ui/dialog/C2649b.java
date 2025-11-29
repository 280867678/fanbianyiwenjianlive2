package com.tencent.smtt.sdk.p034ui.dialog;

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
/* loaded from: classes4.dex */
public class C2649b {

    /* renamed from: a */
    public Context f1842a;

    /* renamed from: b */
    public ResolveInfo f1843b;

    /* renamed from: c */
    public Drawable f1844c;

    /* renamed from: d */
    public String f1845d;

    /* renamed from: e */
    public String f1846e;

    /* renamed from: f */
    public String f1847f;

    /* renamed from: g */
    public boolean f1848g;

    /* renamed from: h */
    public boolean f1849h;

    /* renamed from: i */
    public String f1850i;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C2649b(android.content.Context r3, int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.f1845d = r0
            r2.f1846e = r0
            r1 = 0
            r2.f1848g = r1
            r2.f1849h = r1
            r2.f1850i = r0
            r0 = 0
            r1 = -1
            if (r4 == r1) goto L1d
            android.content.res.Resources r1 = r3.getResources()     // Catch: java.lang.Exception -> L1d
            android.graphics.drawable.Drawable r4 = r1.getDrawable(r4)     // Catch: java.lang.Exception -> L1d
            goto L1e
        L1d:
            r4 = r0
        L1e:
            if (r4 != 0) goto L26
            java.lang.String r4 = "application_icon"
            android.graphics.drawable.Drawable r4 = com.tencent.smtt.sdk.p034ui.dialog.C2655e.m378a(r4)
        L26:
            android.content.Context r3 = r3.getApplicationContext()
            r2.f1842a = r3
            r2.f1843b = r0
            r2.f1847f = r0
            r2.f1844c = r4
            r2.f1845d = r6
            r3 = 1
            r2.f1848g = r3
            r2.f1850i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.p034ui.dialog.C2649b.<init>(android.content.Context, int, java.lang.String, java.lang.String):void");
    }

    public C2649b(Context context, ResolveInfo resolveInfo) {
        this.f1845d = "";
        this.f1846e = "";
        this.f1848g = false;
        this.f1849h = false;
        this.f1850i = "";
        this.f1842a = context.getApplicationContext();
        this.f1843b = resolveInfo;
        this.f1844c = null;
        this.f1845d = null;
        this.f1847f = null;
    }

    public C2649b(Context context, Drawable drawable, String str, String str2, String str3) {
        this.f1845d = "";
        this.f1846e = "";
        this.f1848g = false;
        this.f1849h = false;
        this.f1850i = "";
        this.f1842a = context.getApplicationContext();
        this.f1843b = null;
        this.f1844c = drawable;
        this.f1845d = str;
        this.f1847f = str2;
        this.f1849h = true;
        this.f1846e = str3;
    }

    /* renamed from: a */
    public static Drawable m411a(Context context, String str) {
        if (TbsConfig.APP_QB.equals(str)) {
            try {
                return C2655e.m378a("application_icon");
            } catch (Throwable th) {
                String str2 = "getApkIcon Error:" + Log.getStackTraceString(th);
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
                String str3 = "e = " + e;
                return null;
            }
        }
    }

    /* renamed from: a */
    public Drawable m412a() {
        Drawable drawable = this.f1844c;
        if (drawable != null) {
            return drawable;
        }
        Drawable a = m411a(this.f1842a, m404d());
        if (a != null) {
            return a;
        }
        ResolveInfo resolveInfo = this.f1843b;
        return resolveInfo != null ? resolveInfo.loadIcon(this.f1842a.getPackageManager()) : this.f1844c;
    }

    /* renamed from: a */
    public void m410a(ResolveInfo resolveInfo) {
        this.f1843b = resolveInfo;
    }

    /* renamed from: a */
    public void m409a(Drawable drawable) {
        this.f1844c = drawable;
    }

    /* renamed from: a */
    public void m408a(String str) {
        this.f1846e = str;
    }

    /* renamed from: a */
    public void m407a(boolean z) {
        this.f1849h = z;
    }

    /* renamed from: b */
    public String m406b() {
        ResolveInfo resolveInfo = this.f1843b;
        return resolveInfo != null ? resolveInfo.loadLabel(this.f1842a.getPackageManager()).toString() : this.f1845d;
    }

    /* renamed from: c */
    public ResolveInfo m405c() {
        return this.f1843b;
    }

    /* renamed from: d */
    public String m404d() {
        ResolveInfo resolveInfo = this.f1843b;
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        String str = this.f1847f;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public boolean m403e() {
        return this.f1848g;
    }

    /* renamed from: f */
    public boolean m402f() {
        return this.f1849h;
    }

    /* renamed from: g */
    public String m401g() {
        return this.f1850i;
    }

    /* renamed from: h */
    public String m400h() {
        return this.f1846e;
    }
}
