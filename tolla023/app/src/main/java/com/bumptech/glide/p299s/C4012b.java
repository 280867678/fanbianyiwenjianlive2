package com.bumptech.glide.p299s;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3610g;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.bumptech.glide.s.b */
/* loaded from: classes.dex */
public final class C4012b {

    /* renamed from: a */
    private static final ConcurrentMap<String, AbstractC3610g> f15120a = new ConcurrentHashMap();

    /* renamed from: a */
    private static PackageInfo m13911a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }

    /* renamed from: b */
    private static String m13910b(PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    /* renamed from: c */
    public static AbstractC3610g m13909c(Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, AbstractC3610g> concurrentMap = f15120a;
        AbstractC3610g abstractC3610g = concurrentMap.get(packageName);
        if (abstractC3610g == null) {
            AbstractC3610g m13908d = m13908d(context);
            AbstractC3610g putIfAbsent = concurrentMap.putIfAbsent(packageName, m13908d);
            return putIfAbsent == null ? m13908d : putIfAbsent;
        }
        return abstractC3610g;
    }

    /* renamed from: d */
    private static AbstractC3610g m13908d(Context context) {
        return new C4014d(m13910b(m13911a(context)));
    }
}
