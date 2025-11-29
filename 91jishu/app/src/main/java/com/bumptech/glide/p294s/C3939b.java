package com.bumptech.glide.p294s;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3537g;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.bumptech.glide.s.b */
/* loaded from: classes.dex */
public final class C3939b {

    /* renamed from: a */
    private static final ConcurrentMap<String, AbstractC3537g> f14947a = new ConcurrentHashMap();

    /* renamed from: a */
    private static PackageInfo m13000a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }

    /* renamed from: b */
    private static String m12999b(PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    /* renamed from: c */
    public static AbstractC3537g m12998c(Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, AbstractC3537g> concurrentMap = f14947a;
        AbstractC3537g abstractC3537g = concurrentMap.get(packageName);
        if (abstractC3537g == null) {
            AbstractC3537g m12997d = m12997d(context);
            AbstractC3537g putIfAbsent = concurrentMap.putIfAbsent(packageName, m12997d);
            return putIfAbsent == null ? m12997d : putIfAbsent;
        }
        return abstractC3537g;
    }

    /* renamed from: d */
    private static AbstractC3537g m12997d(Context context) {
        return new C3941d(m12999b(m13000a(context)));
    }
}
