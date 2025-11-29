package com.bumptech.glide.p240f;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.bumptech.glide.load.Key;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.bumptech.glide.f.a */
/* loaded from: classes.dex */
public final class ApplicationVersionSignature {

    /* renamed from: a */
    private static final ConcurrentMap<String, Key> f13624a = new ConcurrentHashMap();

    /* renamed from: a */
    public static Key m11265a(Context context) {
        String packageName = context.getPackageName();
        Key gVar = f13624a.get(packageName);
        if (gVar != null) {
            return gVar;
        }
        Key b = m11263b(context);
        Key putIfAbsent = f13624a.putIfAbsent(packageName, b);
        return putIfAbsent == null ? b : putIfAbsent;
    }

    /* renamed from: b */
    private static Key m11263b(Context context) {
        return new ObjectKey(m11264a(m11262c(context)));
    }

    /* renamed from: a */
    private static String m11264a(PackageInfo packageInfo) {
        if (packageInfo != null) {
            return String.valueOf(packageInfo.versionCode);
        }
        return UUID.randomUUID().toString();
    }

    /* renamed from: c */
    private static PackageInfo m11262c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }
}
