package com.crashlytics.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import io.fabric.sdk.android.services.common.IdManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.crashlytics.android.core.a */
/* loaded from: classes2.dex */
public class C4185a {

    /* renamed from: a */
    public final String f12258a;

    /* renamed from: b */
    public final String f12259b;

    /* renamed from: c */
    public final String f12260c;

    /* renamed from: d */
    public final String f12261d;

    /* renamed from: e */
    public final String f12262e;

    /* renamed from: f */
    public final String f12263f;

    /* renamed from: a */
    public static C4185a m56597a(Context context, IdManager idManager, String str, String str2) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String i = idManager.m17851i();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        return new C4185a(str, str2, i, packageName, Integer.toString(packageInfo.versionCode), packageInfo.versionName == null ? IdManager.f55882c : packageInfo.versionName);
    }

    C4185a(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f12258a = str;
        this.f12259b = str2;
        this.f12260c = str3;
        this.f12261d = str4;
        this.f12262e = str5;
        this.f12263f = str6;
    }
}
