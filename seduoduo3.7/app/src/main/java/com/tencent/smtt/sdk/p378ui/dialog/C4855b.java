package com.tencent.smtt.sdk.p378ui.dialog;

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
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.b */
/* loaded from: classes2.dex */
public class C4855b {

    /* renamed from: a */
    public Context f33644a;

    /* renamed from: b */
    public ResolveInfo f33645b;

    /* renamed from: c */
    public Drawable f33646c;

    /* renamed from: d */
    public String f33647d;

    /* renamed from: e */
    public String f33648e;

    /* renamed from: f */
    public String f33649f;

    /* renamed from: g */
    public boolean f33650g;

    /* renamed from: h */
    public boolean f33651h;

    /* renamed from: i */
    public String f33652i;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C4855b(android.content.Context r3, int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.f33647d = r0
            r2.f33648e = r0
            r1 = 0
            r2.f33650g = r1
            r2.f33651h = r1
            r2.f33652i = r0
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
            android.graphics.drawable.Drawable r4 = com.tencent.smtt.sdk.p378ui.dialog.C4861e.m7749a(r4)
        L26:
            android.content.Context r3 = r3.getApplicationContext()
            r2.f33644a = r3
            r2.f33645b = r0
            r2.f33649f = r0
            r2.f33646c = r4
            r2.f33647d = r6
            r3 = 1
            r2.f33650g = r3
            r2.f33652i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.p378ui.dialog.C4855b.<init>(android.content.Context, int, java.lang.String, java.lang.String):void");
    }

    public C4855b(Context context, ResolveInfo resolveInfo) {
        this.f33647d = "";
        this.f33648e = "";
        this.f33650g = false;
        this.f33651h = false;
        this.f33652i = "";
        this.f33644a = context.getApplicationContext();
        this.f33645b = resolveInfo;
        this.f33646c = null;
        this.f33647d = null;
        this.f33649f = null;
    }

    public C4855b(Context context, Drawable drawable, String str, String str2, String str3) {
        this.f33647d = "";
        this.f33648e = "";
        this.f33650g = false;
        this.f33651h = false;
        this.f33652i = "";
        this.f33644a = context.getApplicationContext();
        this.f33645b = null;
        this.f33646c = drawable;
        this.f33647d = str;
        this.f33649f = str2;
        this.f33651h = true;
        this.f33648e = str3;
    }

    /* renamed from: a */
    public static Drawable m7782a(Context context, String str) {
        if (TbsConfig.APP_QB.equals(str)) {
            try {
                return C4861e.m7749a("application_icon");
            } catch (Throwable th) {
                Log.e(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR, "getApkIcon Error:" + Log.getStackTraceString(th));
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
    public Drawable m7783a() {
        Drawable drawable = this.f33646c;
        if (drawable != null) {
            return drawable;
        }
        Drawable a = m7782a(this.f33644a, m7775d());
        if (a != null) {
            return a;
        }
        ResolveInfo resolveInfo = this.f33645b;
        return resolveInfo != null ? resolveInfo.loadIcon(this.f33644a.getPackageManager()) : this.f33646c;
    }

    /* renamed from: a */
    public void m7781a(ResolveInfo resolveInfo) {
        this.f33645b = resolveInfo;
    }

    /* renamed from: a */
    public void m7780a(Drawable drawable) {
        this.f33646c = drawable;
    }

    /* renamed from: a */
    public void m7779a(String str) {
        this.f33648e = str;
    }

    /* renamed from: a */
    public void m7778a(boolean z) {
        this.f33651h = z;
    }

    /* renamed from: b */
    public String m7777b() {
        ResolveInfo resolveInfo = this.f33645b;
        return resolveInfo != null ? resolveInfo.loadLabel(this.f33644a.getPackageManager()).toString() : this.f33647d;
    }

    /* renamed from: c */
    public ResolveInfo m7776c() {
        return this.f33645b;
    }

    /* renamed from: d */
    public String m7775d() {
        ResolveInfo resolveInfo = this.f33645b;
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        String str = this.f33649f;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public boolean m7774e() {
        return this.f33650g;
    }

    /* renamed from: f */
    public boolean m7773f() {
        return this.f33651h;
    }

    /* renamed from: g */
    public String m7772g() {
        return this.f33652i;
    }

    /* renamed from: h */
    public String m7771h() {
        return this.f33648e;
    }
}
