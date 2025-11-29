package com.flurry.sdk;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Locale;

/* loaded from: classes.dex */
public final class bl {

    /* renamed from: c  reason: collision with root package name */
    public static bl f1647c;

    /* renamed from: a  reason: collision with root package name */
    public String f1648a;

    /* renamed from: b  reason: collision with root package name */
    public String f1649b = String.format(Locale.getDefault(), "Flurry_Android_%d_%d.%d.%d%s%s", Integer.valueOf((int) TbsListener.ErrorCode.ERROR_TBSINSTALLER_ISTBSCORELEGAL_02), 12, 11, 0, "", "");

    /* renamed from: d  reason: collision with root package name */
    public String f1650d;

    public static synchronized bl a() {
        bl blVar;
        synchronized (bl.class) {
            if (f1647c == null) {
                f1647c = new bl();
            }
            blVar = f1647c;
        }
        return blVar;
    }

    public static int b(Context context) {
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

    public static String c() {
        try {
            Context a2 = b.a();
            PackageInfo packageInfo = a2.getPackageManager().getPackageInfo(a2.getPackageName(), 0);
            if (packageInfo.versionName != null) {
                return packageInfo.versionName;
            }
            return packageInfo.versionCode != 0 ? Integer.toString(packageInfo.versionCode) : "Unknown";
        } catch (Throwable th) {
            cy.a(6, "VersionProvider", "", th);
            return "Unknown";
        }
    }

    public static String a(Context context) {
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

    public final synchronized String b() {
        if (!TextUtils.isEmpty(this.f1648a)) {
            return this.f1648a;
        } else if (!TextUtils.isEmpty(this.f1650d)) {
            return this.f1650d;
        } else {
            this.f1650d = c();
            return this.f1650d;
        }
    }
}
