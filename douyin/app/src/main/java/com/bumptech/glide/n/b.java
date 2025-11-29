package com.bumptech.glide.n;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.c;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: ApplicationVersionSignature.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4173a = "AppVersionSignature";

    /* renamed from: b  reason: collision with root package name */
    private static final ConcurrentMap<String, c> f4174b = new ConcurrentHashMap();

    private b() {
    }

    @VisibleForTesting
    static void a() {
        f4174b.clear();
    }

    @NonNull
    public static c b(@NonNull Context context) {
        String packageName = context.getPackageName();
        c cVar = f4174b.get(packageName);
        if (cVar != null) {
            return cVar;
        }
        c c2 = c(context);
        c putIfAbsent = f4174b.putIfAbsent(packageName, c2);
        return putIfAbsent == null ? c2 : putIfAbsent;
    }

    @NonNull
    private static c c(@NonNull Context context) {
        return new e(a(a(context)));
    }

    @NonNull
    private static String a(@Nullable PackageInfo packageInfo) {
        if (packageInfo != null) {
            return String.valueOf(packageInfo.versionCode);
        }
        return UUID.randomUUID().toString();
    }

    @Nullable
    private static PackageInfo a(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(f4173a, "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }
}
