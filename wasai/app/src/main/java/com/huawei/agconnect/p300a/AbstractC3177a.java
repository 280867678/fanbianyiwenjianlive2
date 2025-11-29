package com.huawei.agconnect.p300a;

import android.content.Context;
import com.huawei.agconnect.p300a.p301a.C3178a;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.huawei.agconnect.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC3177a {

    /* renamed from: a */
    private static final Map<String, AbstractC3177a> f15243a = new HashMap();

    /* renamed from: b */
    private static final Object f15244b = new Object();

    /* renamed from: a */
    public static AbstractC3177a m9483a(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return m9482a(context, context.getPackageName());
    }

    /* renamed from: a */
    public static AbstractC3177a m9482a(Context context, String str) {
        AbstractC3177a aVar;
        synchronized (f15244b) {
            aVar = f15243a.get(str);
            if (aVar == null) {
                aVar = new C3178a(context, str);
                f15243a.put(str, aVar);
            }
        }
        return aVar;
    }

    /* renamed from: a */
    public abstract String mo9478a(String str);

    /* renamed from: a */
    public abstract void mo9479a(InputStream inputStream);
}
