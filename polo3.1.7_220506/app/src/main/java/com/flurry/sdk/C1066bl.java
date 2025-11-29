package com.flurry.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Locale;

/* renamed from: com.flurry.sdk.bl */
/* loaded from: classes.dex */
public final class C1066bl {

    /* renamed from: c */
    public static C1066bl f2419c;

    /* renamed from: a */
    public String f2420a;

    /* renamed from: b */
    public String f2421b = String.format(Locale.getDefault(), "Flurry_Android_%d_%d.%d.%d%s%s", Integer.valueOf((int) TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02), 12, 11, 0, "", "");

    /* renamed from: d */
    public String f2422d;

    /* renamed from: a */
    public static synchronized C1066bl m19789a() {
        C1066bl blVar;
        synchronized (C1066bl.class) {
            if (f2419c == null) {
                f2419c = new C1066bl();
            }
            blVar = f2419c;
        }
        return blVar;
    }

    /* renamed from: b */
    public static int m19786b(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return 0;
        }
        try {
            return packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    /* renamed from: c */
    public static String m19785c() {
        try {
            Context a = C1038b.m19815a();
            PackageInfo packageInfo = a.getPackageManager().getPackageInfo(a.getPackageName(), 0);
            if (packageInfo.versionName != null) {
                return packageInfo.versionName;
            }
            return packageInfo.versionCode != 0 ? Integer.toString(packageInfo.versionCode) : "Unknown";
        } catch (Throwable th) {
            C1150cy.m19608a(6, "VersionProvider", "", th);
            return "Unknown";
        }
    }

    /* renamed from: a */
    public static String m19788a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        try {
            return packageManager.getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "unknown";
        }
    }

    /* renamed from: b */
    public final synchronized String m19787b() {
        if (!TextUtils.isEmpty(this.f2420a)) {
            return this.f2420a;
        } else if (!TextUtils.isEmpty(this.f2422d)) {
            return this.f2422d;
        } else {
            this.f2422d = m19785c();
            return this.f2422d;
        }
    }
}
