package com.tencent.smtt.sdk.p129ui.dialog;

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
/* loaded from: classes12.dex */
public class C8598b {

    /* renamed from: a */
    private Context f3873a;

    /* renamed from: b */
    private ResolveInfo f3874b;

    /* renamed from: c */
    private Drawable f3875c;

    /* renamed from: d */
    private String f3876d;

    /* renamed from: e */
    private String f3877e;

    /* renamed from: f */
    private String f3878f;

    /* renamed from: g */
    private boolean f3879g;

    /* renamed from: h */
    private boolean f3880h;

    /* renamed from: i */
    private String f3881i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C8598b(android.content.Context r3, int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.f3876d = r0
            r2.f3877e = r0
            r1 = 0
            r2.f3879g = r1
            r2.f3880h = r1
            r2.f3881i = r0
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
            android.graphics.drawable.Drawable r4 = com.tencent.smtt.sdk.p129ui.dialog.C8604e.m670a(r4)
        L26:
            android.content.Context r3 = r3.getApplicationContext()
            r2.f3873a = r3
            r2.f3874b = r0
            r2.f3878f = r0
            r2.f3875c = r4
            r2.f3876d = r6
            r3 = 1
            r2.f3879g = r3
            r2.f3881i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.p129ui.dialog.C8598b.<init>(android.content.Context, int, java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8598b(Context context, ResolveInfo resolveInfo) {
        this.f3876d = "";
        this.f3877e = "";
        this.f3879g = false;
        this.f3880h = false;
        this.f3881i = "";
        this.f3873a = context.getApplicationContext();
        this.f3874b = resolveInfo;
        this.f3875c = null;
        this.f3876d = null;
        this.f3878f = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8598b(Context context, Drawable drawable, String str, String str2, String str3) {
        this.f3876d = "";
        this.f3877e = "";
        this.f3879g = false;
        this.f3880h = false;
        this.f3881i = "";
        this.f3873a = context.getApplicationContext();
        this.f3874b = null;
        this.f3875c = drawable;
        this.f3876d = str;
        this.f3878f = str2;
        this.f3880h = true;
        this.f3877e = str3;
    }

    /* renamed from: a */
    public static Drawable m703a(Context context, String str) {
        if (TbsConfig.APP_QB.equals(str)) {
            try {
                return C8604e.m670a("application_icon");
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
    public Drawable m704a() {
        Drawable drawable = this.f3875c;
        if (drawable != null) {
            return drawable;
        }
        Drawable a = m703a(this.f3873a, m696d());
        if (a != null) {
            return a;
        }
        ResolveInfo resolveInfo = this.f3874b;
        return resolveInfo != null ? resolveInfo.loadIcon(this.f3873a.getPackageManager()) : this.f3875c;
    }

    /* renamed from: a */
    public void m702a(ResolveInfo resolveInfo) {
        this.f3874b = resolveInfo;
    }

    /* renamed from: a */
    public void m701a(Drawable drawable) {
        this.f3875c = drawable;
    }

    /* renamed from: a */
    public void m700a(String str) {
        this.f3877e = str;
    }

    /* renamed from: a */
    public void m699a(boolean z) {
        this.f3880h = z;
    }

    /* renamed from: b */
    public String m698b() {
        ResolveInfo resolveInfo = this.f3874b;
        return resolveInfo != null ? resolveInfo.loadLabel(this.f3873a.getPackageManager()).toString() : this.f3876d;
    }

    /* renamed from: c */
    public ResolveInfo m697c() {
        return this.f3874b;
    }

    /* renamed from: d */
    public String m696d() {
        ResolveInfo resolveInfo = this.f3874b;
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        String str = this.f3878f;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public boolean m695e() {
        return this.f3879g;
    }

    /* renamed from: f */
    public boolean m694f() {
        return this.f3880h;
    }

    /* renamed from: g */
    public String m693g() {
        return this.f3881i;
    }

    /* renamed from: h */
    public String m692h() {
        return this.f3877e;
    }
}
