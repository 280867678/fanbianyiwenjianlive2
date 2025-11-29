package p063c.p064a.p065a.p066a.p070d;

import android.app.Application;
import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.template.ILogger;
import p063c.p064a.p065a.p066a.p069c.C1375b;

/* renamed from: c.a.a.a.d.a */
/* loaded from: classes.dex */
public final class C1377a {

    /* renamed from: a */
    private static volatile C1377a f6450a = null;

    /* renamed from: b */
    private static volatile boolean f6451b = false;

    /* renamed from: c */
    public static ILogger f6452c;

    private C1377a() {
    }

    /* renamed from: b */
    public static boolean m20853b() {
        return C1378b.m20841h();
    }

    /* renamed from: c */
    public static C1377a m20852c() {
        if (f6451b) {
            if (f6450a == null) {
                synchronized (C1377a.class) {
                    if (f6450a == null) {
                        f6450a = new C1377a();
                    }
                }
            }
            return f6450a;
        }
        throw new C1375b("ARouter::Init::Invoke init(context) first!");
    }

    /* renamed from: d */
    public static void m20851d(Application application) {
        if (!f6451b) {
            ILogger iLogger = C1378b.f6453a;
            f6452c = iLogger;
            iLogger.info(ILogger.defaultTag, "ARouter init start.");
            f6451b = C1378b.m20838k(application);
            if (f6451b) {
                C1378b.m20844e();
            }
            C1378b.f6453a.info(ILogger.defaultTag, "ARouter init over.");
        }
    }

    /* renamed from: a */
    public Postcard m20854a(String str) {
        return C1378b.m20839j().m20843f(str);
    }

    /* renamed from: e */
    public Object m20850e(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        return C1378b.m20839j().m20837l(context, postcard, i, navigationCallback);
    }

    /* renamed from: f */
    public <T> T m20849f(Class<? extends T> cls) {
        return (T) C1378b.m20839j().m20836m(cls);
    }
}
