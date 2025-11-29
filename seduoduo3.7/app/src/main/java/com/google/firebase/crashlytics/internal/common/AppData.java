package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* loaded from: classes2.dex */
public class AppData {

    /* renamed from: a */
    public final String f26857a;

    /* renamed from: b */
    public final String f26858b;

    /* renamed from: c */
    public final String f26859c;

    /* renamed from: d */
    public final String f26860d;

    /* renamed from: e */
    public final String f26861e;

    /* renamed from: f */
    public final String f26862f;

    public AppData(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f26857a = str;
        this.f26858b = str2;
        this.f26859c = str3;
        this.f26860d = str4;
        this.f26861e = str5;
        this.f26862f = str6;
    }

    /* renamed from: a */
    public static AppData m16502a(Context context, IdManager idManager, String str, String str2) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String c = idManager.m16275c();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String num = Integer.toString(packageInfo.versionCode);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new AppData(str, str2, c, packageName, num, str3);
    }
}
