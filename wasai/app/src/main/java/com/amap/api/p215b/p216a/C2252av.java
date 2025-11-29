package com.amap.api.p215b.p216a;

import android.content.Context;
import android.text.TextUtils;
import java.lang.Thread;

/* compiled from: DynamicExceptionHandler.java */
/* renamed from: com.amap.api.b.a.av */
/* loaded from: classes.dex */
public class C2252av implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private static C2252av f11049a;

    /* renamed from: b */
    private Thread.UncaughtExceptionHandler f11050b = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: c */
    private Context f11051c;

    /* renamed from: d */
    private C2366r f11052d;

    private C2252av(Context context, C2366r rVar) {
        this.f11051c = context.getApplicationContext();
        this.f11052d = rVar;
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized C2252av m13552a(Context context, C2366r rVar) {
        C2252av avVar;
        synchronized (C2252av.class) {
            if (f11049a == null) {
                f11049a = new C2252av(context, rVar);
            }
            avVar = f11049a;
        }
        return avVar;
    }

    /* renamed from: a */
    void m13551a(Throwable th) {
        String a = C2369s.m13084a(th);
        try {
            if (TextUtils.isEmpty(a)) {
                return;
            }
            if ((a.contains("amapdynamic") || a.contains("admic")) && a.contains("com.amap.api")) {
                C2236aj ajVar = new C2236aj(this.f11051c, C2253aw.m13546c());
                if (a.contains("loc")) {
                    C2249au.m13562a(ajVar, this.f11051c, "loc");
                }
                if (a.contains("navi")) {
                    C2249au.m13562a(ajVar, this.f11051c, "navi");
                }
                if (a.contains("sea")) {
                    C2249au.m13562a(ajVar, this.f11051c, "sea");
                }
                if (a.contains("2dmap")) {
                    C2249au.m13562a(ajVar, this.f11051c, "2dmap");
                }
                if (a.contains("3dmap")) {
                    C2249au.m13562a(ajVar, this.f11051c, "3dmap");
                }
            } else if (a.contains("com.autonavi.aps.amapapi.offline")) {
                C2249au.m13562a(new C2236aj(this.f11051c, C2253aw.m13546c()), this.f11051c, "OfflineLocation");
            } else if (a.contains("com.data.carrier_v4")) {
                C2249au.m13562a(new C2236aj(this.f11051c, C2253aw.m13546c()), this.f11051c, "Collection");
            } else {
                if (!a.contains("com.autonavi.aps.amapapi.httpdns") && !a.contains("com.autonavi.httpdns")) {
                    if (a.contains("com.amap.api.aiunet")) {
                        C2249au.m13562a(new C2236aj(this.f11051c, C2253aw.m13546c()), this.f11051c, "aiu");
                        return;
                    } else if (a.contains("com.amap.co") || a.contains("com.amap.opensdk.co") || a.contains("com.amap.location")) {
                        C2249au.m13562a(new C2236aj(this.f11051c, C2253aw.m13546c()), this.f11051c, "co");
                        return;
                    } else {
                        return;
                    }
                }
                C2249au.m13562a(new C2236aj(this.f11051c, C2253aw.m13546c()), this.f11051c, "HttpDNS");
            }
        } catch (Throwable th2) {
            C2222ab.m13687a(th2, "DynamicExceptionHandler", "uncaughtException");
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m13551a(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f11050b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
