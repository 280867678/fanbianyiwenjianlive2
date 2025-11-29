package com.bumptech.glide.p139b;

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
    private static final String f12977a = "ManifestParser";

    /* renamed from: b */
    private static final String f12978b = "GlideModule";

    /* renamed from: c */
    private final Context f12979c;

    public ManifestParser(Context context) {
        this.f12979c = context;
    }

    /* renamed from: a */
    public List<GlideModule> m28662a() {
        if (Log.isLoggable(f12977a, 3)) {
            Log.d(f12977a, "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = this.f12979c.getPackageManager().getApplicationInfo(this.f12979c.getPackageName(), 128);
            if (applicationInfo.metaData == null) {
                if (Log.isLoggable(f12977a, 3)) {
                    Log.d(f12977a, "Got null app info metadata");
                }
                return arrayList;
            }
            if (Log.isLoggable(f12977a, 2)) {
                Log.v(f12977a, "Got app info metadata: " + applicationInfo.metaData);
            }
            for (String str : applicationInfo.metaData.keySet()) {
                if (f12978b.equals(applicationInfo.metaData.get(str))) {
                    arrayList.add(m28660a(str));
                    if (Log.isLoggable(f12977a, 3)) {
                        Log.d(f12977a, "Loaded Glide module: " + str);
                    }
                }
            }
            if (Log.isLoggable(f12977a, 3)) {
                Log.d(f12977a, "Finished loading Glide modules");
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e);
        }
    }

    /* renamed from: a */
    private static GlideModule m28660a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Object obj = null;
            try {
                obj = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e) {
                m28661a(cls, e);
            } catch (InstantiationException e2) {
                m28661a(cls, e2);
            } catch (NoSuchMethodException e3) {
                m28661a(cls, e3);
            } catch (InvocationTargetException e4) {
                m28661a(cls, e4);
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
    private static void m28661a(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }
}
