package com.crashlytics.android.core;

import android.content.Context;
import android.os.Bundle;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.crashlytics.android.core.v */
/* loaded from: classes2.dex */
class C4304v implements AbstractC4223b {

    /* renamed from: a */
    private static final String f12583a = "crash";

    /* renamed from: b */
    private static final String f12584b = "com.google.android.gms.measurement.AppMeasurement";

    /* renamed from: c */
    private static final String f12585c = "com.google.android.gms.measurement.AppMeasurement$OnEventListener";

    /* renamed from: d */
    private static final String f12586d = "getInstance";

    /* renamed from: e */
    private static final String f12587e = "registerOnMeasurementEventListener";

    /* renamed from: f */
    private static final String f12588f = "name";

    /* renamed from: g */
    private static final String f12589g = "parameters";

    /* renamed from: h */
    private final C4287m f12590h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC4223b m56268a(C4287m mVar) {
        return new C4304v(mVar);
    }

    private C4304v(C4287m mVar) {
        this.f12590h = mVar;
    }

    @Override // com.crashlytics.android.core.AbstractC4223b
    /* renamed from: a */
    public boolean mo56269a() {
        Class<?> a = m56263a(f12584b);
        if (a == null) {
            C17558d.m18063i().mo17995d(C4287m.f12538a, "Firebase Analytics is not present; you will not see automatic logging of events before a crash occurs.");
            return false;
        }
        Object a2 = m56265a(a);
        if (a2 != null) {
            return m56264a(a, a2, f12587e);
        }
        C17558d.m18063i().mo17995d(C4287m.f12538a, "Could not create an instance of Firebase Analytics.");
        return false;
    }

    /* renamed from: a */
    private Class<?> m56263a(String str) {
        try {
            return this.f12590h.m18028u().getClassLoader().loadClass(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private Object m56265a(Class<?> cls) {
        try {
            return cls.getDeclaredMethod(f12586d, Context.class).invoke(cls, this.f12590h.m18028u());
        } catch (Exception e) {
            C17558d.m18063i().mo18000a(C4287m.f12538a, "Could not get instance of com.google.android.gms.measurement.AppMeasurement", e);
            return null;
        }
    }

    /* renamed from: a */
    private boolean m56264a(Class<?> cls, Object obj, String str) {
        Class<?> a = m56263a(f12585c);
        if (a == null) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Could not get class com.google.android.gms.measurement.AppMeasurement$OnEventListener");
            return false;
        }
        try {
            cls.getDeclaredMethod(str, a).invoke(obj, m56260b(a));
            return true;
        } catch (IllegalAccessException e) {
            AbstractC17571l i = C17558d.m18063i();
            i.mo17994d(C4287m.f12538a, "Cannot access method: " + str, e);
            return false;
        } catch (NoSuchMethodException e2) {
            AbstractC17571l i2 = C17558d.m18063i();
            i2.mo17994d(C4287m.f12538a, "Expected method missing: " + str, e2);
            return false;
        } catch (InvocationTargetException e3) {
            AbstractC17571l i3 = C17558d.m18063i();
            i3.mo17994d(C4287m.f12538a, "Cannot invoke method: " + str, e3);
            return false;
        }
    }

    /* renamed from: b */
    private Object m56260b(Class cls) {
        return Proxy.newProxyInstance(this.f12590h.m18028u().getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.crashlytics.android.core.v.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                if (objArr.length == 4) {
                    String str = (String) objArr[0];
                    String str2 = (String) objArr[1];
                    Bundle bundle = (Bundle) objArr[2];
                    if (str == null || str.equals("crash")) {
                        return null;
                    }
                    C4304v.m56261b(C4304v.this.f12590h, str2, bundle);
                    return null;
                }
                throw new RuntimeException("Unexpected AppMeasurement.OnEventListener signature");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m56261b(C4287m mVar, String str, Bundle bundle) {
        try {
            mVar.m56320a("$A$:" + m56262a(str, bundle));
        } catch (JSONException unused) {
            AbstractC17571l i = C17558d.m18063i();
            i.mo17995d(C4287m.f12538a, "Unable to serialize Firebase Analytics event; " + str);
        }
    }

    /* renamed from: a */
    private static String m56262a(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put(f12589g, jSONObject2);
        return jSONObject.toString();
    }
}
