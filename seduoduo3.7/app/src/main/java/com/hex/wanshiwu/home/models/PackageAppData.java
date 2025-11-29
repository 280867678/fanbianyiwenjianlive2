package com.hex.wanshiwu.home.models;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import com.lody.virtual.remote.InstalledAppInfo;

/* loaded from: classes2.dex */
public class PackageAppData implements AppData {

    /* renamed from: a */
    public String f28643a;

    /* renamed from: b */
    public String f28644b;

    /* renamed from: c */
    public String f28645c;

    /* renamed from: d */
    public int f28646d;

    /* renamed from: e */
    public Drawable f28647e;

    /* renamed from: f */
    public boolean f28648f;

    /* renamed from: g */
    public boolean f28649g;

    /* renamed from: h */
    public boolean f28650h;

    public PackageAppData(Context context, InstalledAppInfo installedAppInfo) {
        try {
            this.f28643a = installedAppInfo.packageName;
            this.f28648f = !installedAppInfo.isLaunched(0);
            PackageInfo packageInfo = installedAppInfo.getPackageInfo(0);
            if (packageInfo != null) {
                this.f28645c = packageInfo.versionName;
                this.f28646d = packageInfo.versionCode;
            } else {
                this.f28645c = "";
            }
            m14853a(context, installedAppInfo.getApplicationInfo(installedAppInfo.getInstalledUsers()[0]));
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final void m14853a(Context context, ApplicationInfo applicationInfo) {
        if (applicationInfo != null) {
            PackageManager packageManager = context.getPackageManager();
            try {
                CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
                if (loadLabel != null) {
                    this.f28644b = loadLabel.toString();
                }
                this.f28647e = applicationInfo.loadIcon(packageManager);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public String getName() {
        return this.f28644b;
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public String getPackageName() {
        return this.f28643a;
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public boolean isInstalling() {
        return this.f28650h;
    }

    @Override // com.hex.wanshiwu.home.models.AppData
    public boolean isLoading() {
        return this.f28649g;
    }

    public String toString() {
        return "PackageAppData{packageName='" + this.f28643a + "', name='" + this.f28644b + "', versionName='" + this.f28645c + "', versionCode=" + this.f28646d + '}';
    }

    /* renamed from: a */
    public String m14854a() {
        return this.f28645c;
    }

    public PackageAppData(Context context, ApplicationInfo applicationInfo) {
        this.f28643a = applicationInfo.packageName;
        m14853a(context, applicationInfo);
    }
}
