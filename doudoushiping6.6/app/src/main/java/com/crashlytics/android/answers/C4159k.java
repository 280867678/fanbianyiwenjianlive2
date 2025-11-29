package com.crashlytics.android.answers;

import android.content.Context;
import android.os.Bundle;
import java.lang.reflect.Method;

/* renamed from: com.crashlytics.android.answers.k */
/* loaded from: classes2.dex */
public class C4159k implements AbstractC4169s {

    /* renamed from: a */
    private static final String f12162a = "logEventInternal";

    /* renamed from: b */
    private static final String f12163b = "com.google.android.gms.measurement.AppMeasurement";

    /* renamed from: c */
    private static final String f12164c = "getInstance";

    /* renamed from: d */
    private final Method f12165d;

    /* renamed from: e */
    private final Object f12166e;

    /* renamed from: a */
    public static AbstractC4169s m56768a(Context context) {
        Object a;
        Method b;
        Class b2 = m56766b(context);
        if (b2 == null || (a = m56767a(context, b2)) == null || (b = m56765b(context, b2)) == null) {
            return null;
        }
        return new C4159k(a, b);
    }

    /* renamed from: b */
    private static Class m56766b(Context context) {
        try {
            return context.getClassLoader().loadClass(f12163b);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static Object m56767a(Context context, Class cls) {
        try {
            return cls.getDeclaredMethod(f12164c, Context.class).invoke(cls, context);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static Method m56765b(Context context, Class cls) {
        try {
            return cls.getDeclaredMethod(f12162a, String.class, String.class, Bundle.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public C4159k(Object obj, Method method) {
        this.f12166e = obj;
        this.f12165d = method;
    }

    @Override // com.crashlytics.android.answers.AbstractC4169s
    /* renamed from: a */
    public void mo56748a(String str, Bundle bundle) {
        mo56747a("fab", str, bundle);
    }

    @Override // com.crashlytics.android.answers.AbstractC4169s
    /* renamed from: a */
    public void mo56747a(String str, String str2, Bundle bundle) {
        try {
            this.f12165d.invoke(this.f12166e, str, str2, bundle);
        } catch (Exception unused) {
        }
    }
}
