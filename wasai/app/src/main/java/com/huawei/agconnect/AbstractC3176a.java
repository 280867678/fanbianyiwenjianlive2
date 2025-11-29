package com.huawei.agconnect;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.core.p302a.C3189a;

/* renamed from: com.huawei.agconnect.a */
/* loaded from: classes.dex */
public abstract class AbstractC3176a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a */
    private static AbstractC3176a f15242a;

    /* renamed from: a */
    public static synchronized void m9484a(Context context) {
        synchronized (AbstractC3176a.class) {
            Log.i("AGConnectInstance", "AGConnectInstance#initialize");
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (f15242a == null) {
                f15242a = new C3189a(context);
            }
        }
    }
}
