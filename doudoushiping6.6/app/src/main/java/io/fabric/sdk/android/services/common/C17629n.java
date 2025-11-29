package io.fabric.sdk.android.services.common;

import android.content.Context;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import java.lang.reflect.Method;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.services.common.n */
/* loaded from: classes.dex */
public final class C17629n implements AbstractC17628m {

    /* renamed from: a */
    private static final String f55964a = "com.google.firebase.FirebaseApp";

    /* renamed from: b */
    private static final String f55965b = "getInstance";

    /* renamed from: c */
    private static final String f55966c = "isDataCollectionDefaultEnabled";

    /* renamed from: d */
    private final Method f55967d;

    /* renamed from: e */
    private final Object f55968e;

    /* renamed from: a */
    public static AbstractC17628m m17799a(Context context) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass(f55964a);
            return new C17629n(loadClass, loadClass.getDeclaredMethod(f55965b, new Class[0]).invoke(loadClass, new Object[0]));
        } catch (ClassNotFoundException unused) {
            C17558d.m18063i().mo18001a(C17558d.f55732a, "Could not find class: com.google.firebase.FirebaseApp");
            return null;
        } catch (NoSuchMethodException e) {
            AbstractC17571l i = C17558d.m18063i();
            i.mo18001a(C17558d.f55732a, "Could not find method: " + e.getMessage());
            return null;
        } catch (Exception e2) {
            C17558d.m18063i().mo18000a(C17558d.f55732a, "Unexpected error loading FirebaseApp instance.", e2);
            return null;
        }
    }

    private C17629n(Class cls, Object obj) throws NoSuchMethodException {
        this.f55968e = obj;
        this.f55967d = cls.getDeclaredMethod(f55966c, new Class[0]);
    }

    @Override // io.fabric.sdk.android.services.common.AbstractC17628m
    /* renamed from: a */
    public boolean mo17800a() {
        try {
            return ((Boolean) this.f55967d.invoke(this.f55968e, new Object[0])).booleanValue();
        } catch (Exception e) {
            C17558d.m18063i().mo18000a(C17558d.f55732a, "Cannot check isDataCollectionDefaultEnabled on FirebaseApp.", e);
            return false;
        }
    }
}
