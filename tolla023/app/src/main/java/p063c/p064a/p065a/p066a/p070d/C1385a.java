package p063c.p064a.p065a.p066a.p070d;

import android.app.Application;
import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.template.ILogger;
import p063c.p064a.p065a.p066a.p069c.C1383b;

/* renamed from: c.a.a.a.d.a */
/* loaded from: classes.dex */
public final class C1385a {

    /* renamed from: a */
    private static volatile C1385a f6437a = null;

    /* renamed from: b */
    private static volatile boolean f6438b = false;

    /* renamed from: c */
    public static ILogger f6439c;

    private C1385a() {
    }

    /* renamed from: b */
    public static boolean m21898b() {
        return C1386b.m21886h();
    }

    /* renamed from: c */
    public static C1385a m21897c() {
        if (f6438b) {
            if (f6437a == null) {
                synchronized (C1385a.class) {
                    if (f6437a == null) {
                        f6437a = new C1385a();
                    }
                }
            }
            return f6437a;
        }
        throw new C1383b("ARouter::Init::Invoke init(context) first!");
    }

    /* renamed from: d */
    public static void m21896d(Application application) {
        if (!f6438b) {
            ILogger iLogger = C1386b.f6440a;
            f6439c = iLogger;
            iLogger.info(ILogger.defaultTag, "ARouter init start.");
            f6438b = C1386b.m21883k(application);
            if (f6438b) {
                C1386b.m21889e();
            }
            C1386b.f6440a.info(ILogger.defaultTag, "ARouter init over.");
        }
    }

    /* renamed from: a */
    public Postcard m21899a(String str) {
        return C1386b.m21884j().m21888f(str);
    }

    /* renamed from: e */
    public Object m21895e(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        return C1386b.m21884j().m21882l(context, postcard, i, navigationCallback);
    }

    /* renamed from: f */
    public <T> T m21894f(Class<? extends T> cls) {
        return (T) C1386b.m21884j().m21881m(cls);
    }
}
