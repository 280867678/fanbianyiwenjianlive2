package com.tencent.smtt.sdk.p394ui.dialog;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import com.tencent.smtt.sdk.TbsConfig;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.BufferedInputStream;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.b */
/* loaded from: classes5.dex */
public class C13242b {

    /* renamed from: a */
    private Context f46328a;

    /* renamed from: b */
    private ResolveInfo f46329b;

    /* renamed from: c */
    private Drawable f46330c;

    /* renamed from: d */
    private String f46331d;

    /* renamed from: e */
    private String f46332e;

    /* renamed from: f */
    private String f46333f;

    /* renamed from: g */
    private boolean f46334g;

    /* renamed from: h */
    private boolean f46335h;

    /* renamed from: i */
    private String f46336i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C13242b(android.content.Context r3, int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.f46331d = r0
            r2.f46332e = r0
            r1 = 0
            r2.f46334g = r1
            r2.f46335h = r1
            r2.f46336i = r0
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
            android.graphics.drawable.Drawable r4 = com.tencent.smtt.sdk.p394ui.dialog.C13248e.m26744a(r4)
        L26:
            android.content.Context r3 = r3.getApplicationContext()
            r2.f46328a = r3
            r2.f46329b = r0
            r2.f46333f = r0
            r2.f46330c = r4
            r2.f46331d = r6
            r3 = 1
            r2.f46334g = r3
            r2.f46336i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.p394ui.dialog.C13242b.<init>(android.content.Context, int, java.lang.String, java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C13242b(Context context, ResolveInfo resolveInfo) {
        this.f46331d = "";
        this.f46332e = "";
        this.f46334g = false;
        this.f46335h = false;
        this.f46336i = "";
        this.f46328a = context.getApplicationContext();
        this.f46329b = resolveInfo;
        this.f46330c = null;
        this.f46331d = null;
        this.f46333f = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C13242b(Context context, Drawable drawable, String str, String str2, String str3) {
        this.f46331d = "";
        this.f46332e = "";
        this.f46334g = false;
        this.f46335h = false;
        this.f46336i = "";
        this.f46328a = context.getApplicationContext();
        this.f46329b = null;
        this.f46330c = drawable;
        this.f46331d = str;
        this.f46333f = str2;
        this.f46335h = true;
        this.f46332e = str3;
    }

    /* renamed from: a */
    public static Drawable m26777a(Context context, String str) {
        if (TbsConfig.APP_QB.equals(str)) {
            try {
                return C13248e.m26744a("application_icon");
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
                Log.e(CommonUtils.f55853d, "e = " + e);
                return null;
            }
        }
    }

    /* renamed from: a */
    public Drawable m26778a() {
        Drawable drawable = this.f46330c;
        if (drawable != null) {
            return drawable;
        }
        Drawable a = m26777a(this.f46328a, m26770d());
        if (a != null) {
            return a;
        }
        ResolveInfo resolveInfo = this.f46329b;
        return resolveInfo != null ? resolveInfo.loadIcon(this.f46328a.getPackageManager()) : this.f46330c;
    }

    /* renamed from: a */
    public void m26776a(ResolveInfo resolveInfo) {
        this.f46329b = resolveInfo;
    }

    /* renamed from: a */
    public void m26775a(Drawable drawable) {
        this.f46330c = drawable;
    }

    /* renamed from: a */
    public void m26774a(String str) {
        this.f46332e = str;
    }

    /* renamed from: a */
    public void m26773a(boolean z) {
        this.f46335h = z;
    }

    /* renamed from: b */
    public String m26772b() {
        ResolveInfo resolveInfo = this.f46329b;
        return resolveInfo != null ? resolveInfo.loadLabel(this.f46328a.getPackageManager()).toString() : this.f46331d;
    }

    /* renamed from: c */
    public ResolveInfo m26771c() {
        return this.f46329b;
    }

    /* renamed from: d */
    public String m26770d() {
        ResolveInfo resolveInfo = this.f46329b;
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        String str = this.f46333f;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public boolean m26769e() {
        return this.f46334g;
    }

    /* renamed from: f */
    public boolean m26768f() {
        return this.f46335h;
    }

    /* renamed from: g */
    public String m26767g() {
        return this.f46336i;
    }

    /* renamed from: h */
    public String m26766h() {
        return this.f46332e;
    }
}
