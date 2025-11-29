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
/* loaded from: classes9.dex */
public class C8604b {

    /* renamed from: a */
    private Context f3871a;

    /* renamed from: b */
    private ResolveInfo f3872b;

    /* renamed from: c */
    private Drawable f3873c;

    /* renamed from: d */
    private String f3874d;

    /* renamed from: e */
    private String f3875e;

    /* renamed from: f */
    private String f3876f;

    /* renamed from: g */
    private boolean f3877g;

    /* renamed from: h */
    private boolean f3878h;

    /* renamed from: i */
    private String f3879i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C8604b(Context context, int i, String str, String str2) {
        Drawable drawable;
        this.f3874d = "";
        this.f3875e = "";
        this.f3877g = false;
        this.f3878h = false;
        this.f3879i = "";
        if (i != -1) {
            try {
                drawable = context.getResources().getDrawable(i);
            } catch (Exception unused) {
            }
            drawable = drawable == null ? C8610e.m543a("application_icon") : drawable;
            this.f3871a = context.getApplicationContext();
            this.f3872b = null;
            this.f3876f = null;
            this.f3873c = drawable;
            this.f3874d = str2;
            this.f3877g = true;
            this.f3879i = str;
        }
        drawable = null;
        if (drawable == null) {
        }
        this.f3871a = context.getApplicationContext();
        this.f3872b = null;
        this.f3876f = null;
        this.f3873c = drawable;
        this.f3874d = str2;
        this.f3877g = true;
        this.f3879i = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8604b(Context context, ResolveInfo resolveInfo) {
        this.f3874d = "";
        this.f3875e = "";
        this.f3877g = false;
        this.f3878h = false;
        this.f3879i = "";
        this.f3871a = context.getApplicationContext();
        this.f3872b = resolveInfo;
        this.f3873c = null;
        this.f3874d = null;
        this.f3876f = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8604b(Context context, Drawable drawable, String str, String str2, String str3) {
        this.f3874d = "";
        this.f3875e = "";
        this.f3877g = false;
        this.f3878h = false;
        this.f3879i = "";
        this.f3871a = context.getApplicationContext();
        this.f3872b = null;
        this.f3873c = drawable;
        this.f3874d = str;
        this.f3876f = str2;
        this.f3878h = true;
        this.f3875e = str3;
    }

    /* renamed from: a */
    public static Drawable m576a(Context context, String str) {
        if (TbsConfig.APP_QB.equals(str)) {
            try {
                return C8610e.m543a("application_icon");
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
    public Drawable m577a() {
        Drawable drawable = this.f3873c;
        if (drawable != null) {
            return drawable;
        }
        Drawable a = m576a(this.f3871a, m569d());
        if (a != null) {
            return a;
        }
        ResolveInfo resolveInfo = this.f3872b;
        return resolveInfo != null ? resolveInfo.loadIcon(this.f3871a.getPackageManager()) : this.f3873c;
    }

    /* renamed from: a */
    public void m575a(ResolveInfo resolveInfo) {
        this.f3872b = resolveInfo;
    }

    /* renamed from: a */
    public void m574a(Drawable drawable) {
        this.f3873c = drawable;
    }

    /* renamed from: a */
    public void m573a(String str) {
        this.f3875e = str;
    }

    /* renamed from: a */
    public void m572a(boolean z) {
        this.f3878h = z;
    }

    /* renamed from: b */
    public String m571b() {
        ResolveInfo resolveInfo = this.f3872b;
        return resolveInfo != null ? resolveInfo.loadLabel(this.f3871a.getPackageManager()).toString() : this.f3874d;
    }

    /* renamed from: c */
    public ResolveInfo m570c() {
        return this.f3872b;
    }

    /* renamed from: d */
    public String m569d() {
        ResolveInfo resolveInfo = this.f3872b;
        if (resolveInfo != null) {
            return resolveInfo.activityInfo.packageName;
        }
        String str = this.f3876f;
        return str == null ? "" : str;
    }

    /* renamed from: e */
    public boolean m568e() {
        return this.f3877g;
    }

    /* renamed from: f */
    public boolean m567f() {
        return this.f3878h;
    }

    /* renamed from: g */
    public String m566g() {
        return this.f3879i;
    }

    /* renamed from: h */
    public String m565h() {
        return this.f3875e;
    }
}
