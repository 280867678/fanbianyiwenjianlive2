package com.vivo.push.p421d;

import android.content.Context;
import com.vivo.push.p424g.C4596ad;
import com.vivo.push.p424g.C4598s;
import java.lang.reflect.Method;

/* renamed from: com.vivo.push.d.c */
/* loaded from: classes2.dex */
public final class ConfigManagerFactory {

    /* renamed from: a */
    private static volatile ConfigManagerFactory f19138a;

    /* renamed from: b */
    private IConfigManager f19139b;

    private ConfigManagerFactory() {
    }

    /* renamed from: a */
    public static synchronized ConfigManagerFactory m5306a() {
        ConfigManagerFactory cVar;
        synchronized (ConfigManagerFactory.class) {
            if (f19138a == null) {
                f19138a = new ConfigManagerFactory();
            }
            cVar = f19138a;
        }
        return cVar;
    }

    /* renamed from: a */
    public final IConfigManager m5305a(Context context) {
        IConfigManager eVar = this.f19139b;
        if (eVar != null) {
            return eVar;
        }
        try {
            String str = C4596ad.m5217a(context) ? "com.vivo.push.cache.ServerConfigManagerImpl" : "com.vivo.push.cache.ClientConfigManagerImpl";
            Method method = Class.forName(str).getMethod("getInstance", Context.class);
            C4598s.m5122d("ConfigManagerFactory", "createConfig success is ".concat(String.valueOf(str)));
            this.f19139b = (IConfigManager) method.invoke(null, context);
            return this.f19139b;
        } catch (Exception e) {
            e.printStackTrace();
            C4598s.m5125b("ConfigManagerFactory", "createConfig error", e);
            return null;
        }
    }
}
