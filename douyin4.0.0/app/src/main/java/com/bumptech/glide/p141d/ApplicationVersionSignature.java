package com.bumptech.glide.p141d;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.AbstractC2119c;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.bumptech.glide.d.b */
/* loaded from: classes.dex */
public final class ApplicationVersionSignature {

    /* renamed from: a */
    private static final String f13036a = "AppVersionSignature";

    /* renamed from: b */
    private static final ConcurrentMap<String, AbstractC2119c> f13037b = new ConcurrentHashMap();

    @NonNull
    /* renamed from: a */
    public static AbstractC2119c m28577a(@NonNull Context context) {
        String packageName = context.getPackageName();
        AbstractC2119c cVar = f13037b.get(packageName);
        if (cVar != null) {
            return cVar;
        }
        AbstractC2119c b = m28575b(context);
        AbstractC2119c putIfAbsent = f13037b.putIfAbsent(packageName, b);
        return putIfAbsent == null ? b : putIfAbsent;
    }

    @VisibleForTesting
    /* renamed from: a */
    static void m28578a() {
        f13037b.clear();
    }

    @NonNull
    /* renamed from: b */
    private static AbstractC2119c m28575b(@NonNull Context context) {
        return new ObjectKey(m28576a(m28574c(context)));
    }

    @NonNull
    /* renamed from: a */
    private static String m28576a(@Nullable PackageInfo packageInfo) {
        if (packageInfo != null) {
            return String.valueOf(packageInfo.versionCode);
        }
        return UUID.randomUUID().toString();
    }

    @Nullable
    /* renamed from: c */
    private static PackageInfo m28574c(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(f13036a, "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }

    private ApplicationVersionSignature() {
    }
}
