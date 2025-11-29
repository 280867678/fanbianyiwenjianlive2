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
/* renamed from: com.google.firebase.components.g */
/* loaded from: classes2.dex */
public final class C4412g<T> {

    /* renamed from: a */
    private static final String f25042a = "ComponentDiscovery";

    /* renamed from: b */
    private static final String f25043b = "com.google.firebase.components.ComponentRegistrar";

    /* renamed from: c */
    private static final String f25044c = "com.google.firebase.components:";

    /* renamed from: d */
    private final T f25045d;

    /* renamed from: e */
    private final AbstractC4415b<T> f25046e;

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @VisibleForTesting
    /* renamed from: com.google.firebase.components.g$b */
    /* loaded from: classes2.dex */
    interface AbstractC4415b<T> {
        /* renamed from: a */
        List<String> mo16742a(T t);
    }

    /* renamed from: a */
    public static C4412g<Context> m16746a(Context context) {
        return new C4412g<>(context, new C4414a());
    }

    @VisibleForTesting
    C4412g(T t, AbstractC4415b<T> bVar) {
        this.f25045d = t;
        this.f25046e = bVar;
    }

    /* renamed from: a */
    public List<AbstractC4417i> m16747a() {
        return m16745a(this.f25046e.mo16742a(this.f25045d));
    }

    /* renamed from: a */
    private static List<AbstractC4417i> m16745a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            try {
                Class<?> cls = Class.forName(str);
                if (!AbstractC4417i.class.isAssignableFrom(cls)) {
                    Log.w(f25042a, String.format("Class %s is not an instance of %s", str, f25043b));
                } else {
                    arrayList.add((AbstractC4417i) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                }
            } catch (ClassNotFoundException e) {
                Log.w(f25042a, String.format("Class %s is not an found.", str), e);
            } catch (IllegalAccessException e2) {
                Log.w(f25042a, String.format("Could not instantiate %s.", str), e2);
            } catch (InstantiationException e3) {
                Log.w(f25042a, String.format("Could not instantiate %s.", str), e3);
            } catch (NoSuchMethodException e4) {
                Log.w(f25042a, String.format("Could not instantiate %s", str), e4);
            } catch (InvocationTargetException e5) {
                Log.w(f25042a, String.format("Could not instantiate %s", str), e5);
            }
        }
        return arrayList;
    }

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.components.g$a */
    /* loaded from: classes2.dex */
    private static class C4414a implements AbstractC4415b<Context> {
        private C4414a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public List<String> mo16742a(Context context) {
            Bundle b = m16743b(context);
            if (b == null) {
                Log.w(C4412g.f25042a, "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (String str : b.keySet()) {
                if (C4412g.f25043b.equals(b.get(str)) && str.startsWith(C4412g.f25044c)) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        /* renamed from: b */
        private static Bundle m16743b(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w(C4412g.f25042a, "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, ComponentDiscoveryService.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w(C4412g.f25042a, "ComponentDiscoveryService has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w(C4412g.f25042a, "Application info not found.");
                return null;
            }
        }
    }
}
