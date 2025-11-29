package com.flurry.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ee {

    /* renamed from: a  reason: collision with root package name */
    public static String f1960a;

    public static String a(Context context) {
        String str = f1960a;
        if (str != null) {
            return str;
        }
        PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com"));
        ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 0);
        String str2 = resolveActivity != null ? resolveActivity.activityInfo.packageName : null;
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        ArrayList arrayList = new ArrayList();
        for (ResolveInfo resolveInfo : queryIntentActivities) {
            Intent intent2 = new Intent();
            intent2.setAction("android.support.customtabs.action.CustomTabsService");
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            if (packageManager.resolveService(intent2, 0) != null) {
                arrayList.add(resolveInfo.activityInfo.packageName);
            }
        }
        if (arrayList.isEmpty()) {
            f1960a = null;
        } else if (arrayList.size() == 1) {
            f1960a = (String) arrayList.get(0);
        } else if (!TextUtils.isEmpty(str2) && !a(context, intent) && arrayList.contains(str2)) {
            f1960a = str2;
        } else if (arrayList.contains("com.android.chrome")) {
            f1960a = "com.android.chrome";
        } else if (arrayList.contains("com.chrome.beta")) {
            f1960a = "com.chrome.beta";
        } else if (arrayList.contains("com.chrome.dev")) {
            f1960a = "com.chrome.dev";
        } else if (arrayList.contains("com.google.android.apps.chrome")) {
            f1960a = "com.google.android.apps.chrome";
        }
        return f1960a;
    }

    public static boolean a(Context context, Intent intent) {
        List<ResolveInfo> queryIntentActivities;
        try {
            queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 64);
        } catch (RuntimeException unused) {
            cy.a(6, "CustomTabsPackageHelper", "Runtime exception while getting specialized handlers");
        }
        if (!(queryIntentActivities == null || queryIntentActivities.size() == 0)) {
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                IntentFilter intentFilter = resolveInfo.filter;
                if (!(intentFilter == null || intentFilter.countDataAuthorities() == 0 || intentFilter.countDataPaths() == 0 || resolveInfo.activityInfo == null)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
