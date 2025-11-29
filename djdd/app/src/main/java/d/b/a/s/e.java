package d.b.a.s;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import e.a.a.c.b;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ManifestParser.java */
@Deprecated
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b  reason: collision with root package name */
    private static final String f7124b = "ManifestParser";

    /* renamed from: c  reason: collision with root package name */
    private static final String f7125c = "GlideModule";

    /* renamed from: a  reason: collision with root package name */
    private final Context f7126a;

    public e(Context context) {
        this.f7126a = context;
    }

    public List<c> a() {
        if (Log.isLoggable(f7124b, 3)) {
            Log.d(f7124b, "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = this.f7126a.getPackageManager().getApplicationInfo(this.f7126a.getPackageName(), b.FILTER_TYPE_DUPLICATE_MERGE);
            if (applicationInfo.metaData == null) {
                if (Log.isLoggable(f7124b, 3)) {
                    Log.d(f7124b, "Got null app info metadata");
                }
                return arrayList;
            }
            if (Log.isLoggable(f7124b, 2)) {
                Log.v(f7124b, "Got app info metadata: " + applicationInfo.metaData);
            }
            for (String str : applicationInfo.metaData.keySet()) {
                if (f7125c.equals(applicationInfo.metaData.get(str))) {
                    arrayList.add(a(str));
                    if (Log.isLoggable(f7124b, 3)) {
                        Log.d(f7124b, "Loaded Glide module: " + str);
                    }
                }
            }
            if (Log.isLoggable(f7124b, 3)) {
                Log.d(f7124b, "Finished loading Glide modules");
            }
            return arrayList;
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e2);
        }
    }

    private static c a(String str) {
        try {
            Class<?> cls = Class.forName(str);
            Object obj = null;
            try {
                obj = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e2) {
                a(cls, e2);
            } catch (InstantiationException e3) {
                a(cls, e3);
            } catch (NoSuchMethodException e4) {
                a(cls, e4);
            } catch (InvocationTargetException e5) {
                a(cls, e5);
            }
            if (obj instanceof c) {
                return (c) obj;
            }
            throw new RuntimeException("Expected instanceof GlideModule, but found: " + obj);
        } catch (ClassNotFoundException e6) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e6);
        }
    }

    private static void a(Class<?> cls, Exception exc) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, exc);
    }
}
