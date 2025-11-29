package com.bumptech.glide.l;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ManifestParser.java */
@Deprecated
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b  reason: collision with root package name */
    private static final String f3713b = "ManifestParser";

    /* renamed from: c  reason: collision with root package name */
    private static final String f3714c = "GlideModule";

    /* renamed from: a  reason: collision with root package name */
    private final Context f3715a;

    public e(Context context) {
        this.f3715a = context;
    }

    public List<c> a() {
        if (Log.isLoggable(f3713b, 3)) {
            Log.d(f3713b, "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = this.f3715a.getPackageManager().getApplicationInfo(this.f3715a.getPackageName(), 128);
            if (applicationInfo.metaData == null) {
                if (Log.isLoggable(f3713b, 3)) {
                    Log.d(f3713b, "Got null app info metadata");
                }
                return arrayList;
            }
            if (Log.isLoggable(f3713b, 2)) {
                Log.v(f3713b, "Got app info metadata: " + applicationInfo.metaData);
            }
            for (String str : applicationInfo.metaData.keySet()) {
                if (f3714c.equals(applicationInfo.metaData.get(str))) {
                    arrayList.add(a(str));
                    if (Log.isLoggable(f3713b, 3)) {
                        Log.d(f3713b, "Loaded Glide module: " + str);
                    }
                }
            }
            if (Log.isLoggable(f3713b, 3)) {
                Log.d(f3713b, "Finished loading Glide modules");
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e);
        }
    }

    private static c a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Object obj = null;
            try {
                obj = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e) {
                a(cls, e);
            } catch (InstantiationException e2) {
                a(cls, e2);
            } catch (NoSuchMethodException e3) {
                a(cls, e3);
            } catch (InvocationTargetException e4) {
                a(cls, e4);
            }
            if (obj instanceof c) {
                return (c) obj;
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + obj);
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    private static void a(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }
}
