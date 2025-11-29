package com.google.firebase.components;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public final class g<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final String f7035c = "ComponentDiscovery";

    /* renamed from: d  reason: collision with root package name */
    private static final String f7036d = "com.google.firebase.components.ComponentRegistrar";
    private static final String e = "com.google.firebase.components:";

    /* renamed from: a  reason: collision with root package name */
    private final T f7037a;

    /* renamed from: b  reason: collision with root package name */
    private final c<T> f7038b;

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* loaded from: classes.dex */
    private static class b implements c<Context> {
        private b() {
        }

        private static Bundle b(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w(g.f7035c, "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, ComponentDiscoveryService.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w(g.f7035c, "ComponentDiscoveryService has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w(g.f7035c, "Application info not found.");
                return null;
            }
        }

        public List<String> a(Context context) {
            Bundle b2 = b(context);
            if (b2 == null) {
                Log.w(g.f7035c, "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (String str : b2.keySet()) {
                if (g.f7036d.equals(b2.get(str)) && str.startsWith(g.e)) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }
    }

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @VisibleForTesting
    /* loaded from: classes.dex */
    interface c<T> {
        List<String> a(T t);
    }

    @VisibleForTesting
    g(T t, c<T> cVar) {
        this.f7037a = t;
        this.f7038b = cVar;
    }

    public static g<Context> a(Context context) {
        return new g<>(context, new b());
    }

    public List<i> a() {
        return a(this.f7038b.a(this.f7037a));
    }

    private static List<i> a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            try {
                Class<?> cls = Class.forName(str);
                if (!i.class.isAssignableFrom(cls)) {
                    Log.w(f7035c, String.format("Class %s is not an instance of %s", str, f7036d));
                } else {
                    arrayList.add((i) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                }
            } catch (ClassNotFoundException e2) {
                Log.w(f7035c, String.format("Class %s is not an found.", str), e2);
            } catch (IllegalAccessException e3) {
                Log.w(f7035c, String.format("Could not instantiate %s.", str), e3);
            } catch (InstantiationException e4) {
                Log.w(f7035c, String.format("Could not instantiate %s.", str), e4);
            } catch (NoSuchMethodException e5) {
                Log.w(f7035c, String.format("Could not instantiate %s", str), e5);
            } catch (InvocationTargetException e6) {
                Log.w(f7035c, String.format("Could not instantiate %s", str), e6);
            }
        }
        return arrayList;
    }
}
