package com.bumptech.glide.p134d;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Key;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.bumptech.glide.d.b */
/* loaded from: classes.dex */
public final class ApplicationVersionSignature {

    /* renamed from: a */
    private static final String f11292a = "AppVersionSignature";

    /* renamed from: b */
    private static final ConcurrentMap<String, Key> f11293b = new ConcurrentHashMap();

    @NonNull
    /* renamed from: a */
    public static Key m25444a(@NonNull Context context) {
        String packageName = context.getPackageName();
        Key cVar = f11293b.get(packageName);
        if (cVar != null) {
            return cVar;
        }
        Key b = m25442b(context);
        Key putIfAbsent = f11293b.putIfAbsent(packageName, b);
        return putIfAbsent == null ? b : putIfAbsent;
    }

    @VisibleForTesting
    /* renamed from: a */
    static void m25445a() {
        f11293b.clear();
    }

    @NonNull
    /* renamed from: b */
    private static Key m25442b(@NonNull Context context) {
        return new ObjectKey(m25443a(m25441c(context)));
    }

    @NonNull
    /* renamed from: a */
    private static String m25443a(@Nullable PackageInfo packageInfo) {
        if (packageInfo != null) {
            return String.valueOf(packageInfo.versionCode);
        }
        return UUID.randomUUID().toString();
    }

    @Nullable
    /* renamed from: c */
    private static PackageInfo m25441c(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(f11292a, "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }

    private ApplicationVersionSignature() {
    }
}
