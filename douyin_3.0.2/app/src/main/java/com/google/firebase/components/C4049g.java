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
/* loaded from: classes.dex */
public final class C4049g<T> {

    /* renamed from: a */
    private static final String f23016a = "ComponentDiscovery";

    /* renamed from: b */
    private static final String f23017b = "com.google.firebase.components.ComponentRegistrar";

    /* renamed from: c */
    private static final String f23018c = "com.google.firebase.components:";

    /* renamed from: d */
    private final T f23019d;

    /* renamed from: e */
    private final AbstractC4052b<T> f23020e;

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    @VisibleForTesting
    /* renamed from: com.google.firebase.components.g$b */
    /* loaded from: classes.dex */
    interface AbstractC4052b<T> {
        /* renamed from: a */
        List<String> mo14157a(T t);
    }

    /* renamed from: a */
    public static C4049g<Context> m14161a(Context context) {
        return new C4049g<>(context, new C4051a());
    }

    @VisibleForTesting
    C4049g(T t, AbstractC4052b<T> bVar) {
        this.f23019d = t;
        this.f23020e = bVar;
    }

    /* renamed from: a */
    public List<AbstractC4054i> m14162a() {
        return m14160a(this.f23020e.mo14157a(this.f23019d));
    }

    /* renamed from: a */
    private static List<AbstractC4054i> m14160a(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            try {
                Class<?> cls = Class.forName(str);
                if (!AbstractC4054i.class.isAssignableFrom(cls)) {
                    Log.w(f23016a, String.format("Class %s is not an instance of %s", str, f23017b));
                } else {
                    arrayList.add((AbstractC4054i) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                }
            } catch (ClassNotFoundException e) {
                Log.w(f23016a, String.format("Class %s is not an found.", str), e);
            } catch (IllegalAccessException e2) {
                Log.w(f23016a, String.format("Could not instantiate %s.", str), e2);
            } catch (InstantiationException e3) {
                Log.w(f23016a, String.format("Could not instantiate %s.", str), e3);
            } catch (NoSuchMethodException e4) {
                Log.w(f23016a, String.format("Could not instantiate %s", str), e4);
            } catch (InvocationTargetException e5) {
                Log.w(f23016a, String.format("Could not instantiate %s", str), e5);
            }
        }
        return arrayList;
    }

    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.components.g$a */
    /* loaded from: classes.dex */
    private static class C4051a implements AbstractC4052b<Context> {
        private C4051a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public List<String> mo14157a(Context context) {
            Bundle b = m14158b(context);
            if (b == null) {
                Log.w(C4049g.f23016a, "Could not retrieve metadata, returning empty list of registrars.");
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (String str : b.keySet()) {
                if (C4049g.f23017b.equals(b.get(str)) && str.startsWith(C4049g.f23018c)) {
                    arrayList.add(str.substring(31));
                }
            }
            return arrayList;
        }

        /* renamed from: b */
        private static Bundle m14158b(Context context) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w(C4049g.f23016a, "Context has no PackageManager.");
                    return null;
                }
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, ComponentDiscoveryService.class), 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                Log.w(C4049g.f23016a, "ComponentDiscoveryService has no service info.");
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w(C4049g.f23016a, "Application info not found.");
                return null;
            }
        }
    }
}
