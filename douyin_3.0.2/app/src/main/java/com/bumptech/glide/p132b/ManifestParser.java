package com.bumptech.glide.p132b;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

@Deprecated
/* renamed from: com.bumptech.glide.b.e */
/* loaded from: classes.dex */
public final class ManifestParser {

    /* renamed from: a */
    private static final String f11233a = "ManifestParser";

    /* renamed from: b */
    private static final String f11234b = "GlideModule";

    /* renamed from: c */
    private final Context f11235c;

    public ManifestParser(Context context) {
        this.f11235c = context;
    }

    /* renamed from: a */
    public List<GlideModule> m25529a() {
        if (Log.isLoggable(f11233a, 3)) {
            Log.d(f11233a, "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = this.f11235c.getPackageManager().getApplicationInfo(this.f11235c.getPackageName(), 128);
            if (applicationInfo.metaData == null) {
                if (Log.isLoggable(f11233a, 3)) {
                    Log.d(f11233a, "Got null app info metadata");
                }
                return arrayList;
            }
            if (Log.isLoggable(f11233a, 2)) {
                Log.v(f11233a, "Got app info metadata: " + applicationInfo.metaData);
            }
            for (String str : applicationInfo.metaData.keySet()) {
                if (f11234b.equals(applicationInfo.metaData.get(str))) {
                    arrayList.add(m25527a(str));
                    if (Log.isLoggable(f11233a, 3)) {
                        Log.d(f11233a, "Loaded Glide module: " + str);
                    }
                }
            }
            if (Log.isLoggable(f11233a, 3)) {
                Log.d(f11233a, "Finished loading Glide modules");
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e);
        }
    }

    /* renamed from: a */
    private static GlideModule m25527a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Object obj = null;
            try {
                obj = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e) {
                m25528a(cls, e);
            } catch (InstantiationException e2) {
                m25528a(cls, e2);
            } catch (NoSuchMethodException e3) {
                m25528a(cls, e3);
            } catch (InvocationTargetException e4) {
                m25528a(cls, e4);
            }
            if (obj instanceof GlideModule) {
                return (GlideModule) obj;
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + obj);
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    /* renamed from: a */
    private static void m25528a(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }
}
