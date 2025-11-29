package p063c.p064a.p065a.p066a.p070d;

import android.app.Application;
import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.template.ILogger;
import p063c.p064a.p065a.p066a.p069c.C1357b;

/* renamed from: c.a.a.a.d.a */
/* loaded from: classes.dex */
public final class C1359a {

    /* renamed from: a */
    private static volatile C1359a f6444a = null;

    /* renamed from: b */
    private static volatile boolean f6445b = false;

    /* renamed from: c */
    public static ILogger f6446c;

    private C1359a() {
    }

    /* renamed from: b */
    public static boolean m7176b() {
        return C1360b.m7187h();
    }

    /* renamed from: c */
    public static C1359a m7177c() {
        if (f6445b) {
            if (f6444a == null) {
                synchronized (C1359a.class) {
                    if (f6444a == null) {
                        f6444a = new C1359a();
                    }
                }
            }
            return f6444a;
        }
        throw new C1357b("ARouter::Init::Invoke init(context) first!");
    }

    /* renamed from: d */
    public static void m7178d(Application application) {
        if (!f6445b) {
            ILogger iLogger = C1360b.f6447a;
            f6446c = iLogger;
            iLogger.info(ILogger.defaultTag, "ARouter init start.");
            f6445b = C1360b.m7190k(application);
            if (f6445b) {
                C1360b.m7186e();
            }
            C1360b.f6447a.info(ILogger.defaultTag, "ARouter init over.");
        }
    }

    /* renamed from: a */
    public Postcard mo6679a(String str) {
        return C1360b.m7189j().mo6682f(str);
    }

    /* renamed from: e */
    public Object mo6680e(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        return C1360b.m7189j().mo6684l(context, postcard, i, navigationCallback);
    }

    /* renamed from: f */
    public <T> T mo6681f(Class<? extends T> cls) {
        return (T) C1360b.m7189j().mo6685m(cls);
    }
}
