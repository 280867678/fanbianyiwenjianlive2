package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import java.lang.Thread;

/* compiled from: DynamicExceptionHandler.java */
/* renamed from: com.b.ac */
/* loaded from: classes.dex */
public final class C2513ac implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private static C2513ac f12402a;

    /* renamed from: b */
    private Thread.UncaughtExceptionHandler f12403b = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: c */
    private Context f12404c;

    /* renamed from: d */
    private C2651dn f12405d;

    private C2513ac(Context context, C2651dn dnVar) {
        this.f12404c = context.getApplicationContext();
        this.f12405d = dnVar;
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized C2513ac m12571a(Context context, C2651dn dnVar) {
        C2513ac acVar;
        synchronized (C2513ac.class) {
            if (f12402a == null) {
                f12402a = new C2513ac(context, dnVar);
            }
            acVar = f12402a;
        }
        return acVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        C2674p pVar;
        Context context;
        String str;
        String a = C2653do.m11723a(th);
        try {
            if (!TextUtils.isEmpty(a)) {
                if ((a.contains("amapdynamic") || a.contains("admic")) && a.contains("com.amap.api")) {
                    C2674p pVar2 = new C2674p(this.f12404c, C2514ad.m12570b());
                    if (a.contains("loc")) {
                        C2510aa.m12585a(pVar2, this.f12404c, "loc");
                    }
                    if (a.contains("navi")) {
                        C2510aa.m12585a(pVar2, this.f12404c, "navi");
                    }
                    if (a.contains("sea")) {
                        C2510aa.m12585a(pVar2, this.f12404c, "sea");
                    }
                    if (a.contains("2dmap")) {
                        C2510aa.m12585a(pVar2, this.f12404c, "2dmap");
                    }
                    if (a.contains("3dmap")) {
                        C2510aa.m12585a(pVar2, this.f12404c, "3dmap");
                    }
                } else {
                    if (a.contains("com.autonavi.aps.amapapi.offline")) {
                        pVar = new C2674p(this.f12404c, C2514ad.m12570b());
                        context = this.f12404c;
                        str = "OfflineLocation";
                    } else if (a.contains("com.data.carrier_v4")) {
                        pVar = new C2674p(this.f12404c, C2514ad.m12570b());
                        context = this.f12404c;
                        str = "Collection";
                    } else {
                        if (!a.contains("com.autonavi.aps.amapapi.httpdns") && !a.contains("com.autonavi.httpdns")) {
                            if (a.contains("com.amap.api.aiunet")) {
                                pVar = new C2674p(this.f12404c, C2514ad.m12570b());
                                context = this.f12404c;
                                str = "aiu";
                            } else if (a.contains("com.amap.co") || a.contains("com.amap.opensdk.co") || a.contains("com.amap.location")) {
                                pVar = new C2674p(this.f12404c, C2514ad.m12570b());
                                context = this.f12404c;
                                str = "co";
                            }
                        }
                        pVar = new C2674p(this.f12404c, C2514ad.m12570b());
                        context = this.f12404c;
                        str = "HttpDNS";
                    }
                    C2510aa.m12585a(pVar, context, str);
                }
            }
        } catch (Throwable th2) {
            C2660h.m11693a(th2, "DynamicExceptionHandler", "uncaughtException");
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f12403b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
