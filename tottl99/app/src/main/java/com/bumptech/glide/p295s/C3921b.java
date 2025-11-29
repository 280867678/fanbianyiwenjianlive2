package com.bumptech.glide.p295s;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3519g;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.bumptech.glide.s.b */
/* loaded from: classes.dex */
public final class C3921b {

    /* renamed from: a */
    private static final ConcurrentMap<String, AbstractC3519g> f14941a = new ConcurrentHashMap();

    /* renamed from: a */
    private static PackageInfo m17400a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }

    /* renamed from: b */
    private static String m17401b(PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    /* renamed from: c */
    public static AbstractC3519g m17402c(Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, AbstractC3519g> concurrentMap = f14941a;
        AbstractC3519g abstractC3519g = concurrentMap.get(packageName);
        if (abstractC3519g == null) {
            AbstractC3519g m17403d = m17403d(context);
            AbstractC3519g putIfAbsent = concurrentMap.putIfAbsent(packageName, m17403d);
            return putIfAbsent == null ? m17403d : putIfAbsent;
        }
        return abstractC3519g;
    }

    /* renamed from: d */
    private static AbstractC3519g m17403d(Context context) {
        return new C3923d(m17401b(m17400a(context)));
    }
}
