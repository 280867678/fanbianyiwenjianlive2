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

/* renamed from: com.flurry.sdk.ee */
/* loaded from: classes.dex */
public final class C1208ee {

    /* renamed from: a */
    public static String f2762a;

    /* renamed from: a */
    public static String m19497a(Context context) {
        String str = f2762a;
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
            f2762a = null;
        } else if (arrayList.size() == 1) {
            f2762a = (String) arrayList.get(0);
        } else if (!TextUtils.isEmpty(str2) && !m19496a(context, intent) && arrayList.contains(str2)) {
            f2762a = str2;
        } else if (arrayList.contains("com.android.chrome")) {
            f2762a = "com.android.chrome";
        } else if (arrayList.contains("com.chrome.beta")) {
            f2762a = "com.chrome.beta";
        } else if (arrayList.contains("com.chrome.dev")) {
            f2762a = "com.chrome.dev";
        } else if (arrayList.contains("com.google.android.apps.chrome")) {
            f2762a = "com.google.android.apps.chrome";
        }
        return f2762a;
    }

    /* renamed from: a */
    public static boolean m19496a(Context context, Intent intent) {
        List<ResolveInfo> queryIntentActivities;
        try {
            queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 64);
        } catch (RuntimeException unused) {
            C1150cy.m19609a(6, "CustomTabsPackageHelper", "Runtime exception while getting specialized handlers");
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
