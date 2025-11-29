package com.google.android.gms.common.p190e;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C2972v;

@KeepForSdk
/* renamed from: com.google.android.gms.common.e.a */
/* loaded from: classes.dex */
public class C2773a {

    /* renamed from: a */
    private static Context f19323a;

    /* renamed from: b */
    private static Boolean f19324b;

    @KeepForSdk
    /* renamed from: a */
    public static synchronized boolean m19182a(Context context) {
        synchronized (C2773a.class) {
            Context applicationContext = context.getApplicationContext();
            if (f19323a == null || f19324b == null || f19323a != applicationContext) {
                f19324b = null;
                if (C2972v.m18396n()) {
                    f19324b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
                } else {
                    try {
                        context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                        f19324b = true;
                    } catch (ClassNotFoundException unused) {
                        f19324b = false;
                    }
                }
                f19323a = applicationContext;
                return f19324b.booleanValue();
            }
            return f19324b.booleanValue();
        }
    }
}
