package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import java.lang.Thread;

/* renamed from: com.amap.api.a.a.hr */
/* loaded from: classes.dex */
public class DynamicExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private static DynamicExceptionHandler f10093a;

    /* renamed from: b */
    private Thread.UncaughtExceptionHandler f10094b = Thread.getDefaultUncaughtExceptionHandler();

    /* renamed from: c */
    private Context f10095c;

    /* renamed from: d */
    private SDKInfo f10096d;

    private DynamicExceptionHandler(Context context, SDKInfo glVar) {
        this.f10095c = context.getApplicationContext();
        this.f10096d = glVar;
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static synchronized DynamicExceptionHandler m14675a(Context context, SDKInfo glVar) {
        DynamicExceptionHandler hrVar;
        synchronized (DynamicExceptionHandler.class) {
            if (f10093a == null) {
                f10093a = new DynamicExceptionHandler(context, glVar);
            }
            hrVar = f10093a;
        }
        return hrVar;
    }

    /* renamed from: a */
    void m14674a(Throwable th) {
        String a = C2109gm.m14881a(th);
        try {
            if (TextUtils.isEmpty(a)) {
                return;
            }
            if ((a.contains("amapdynamic") || a.contains("admic")) && a.contains("com.amap.api")) {
                DBOperation heVar = new DBOperation(this.f10095c, DynamicFileDBCreator.m14673a());
                if (a.contains("loc")) {
                    DexFileManager.m14685a(heVar, this.f10095c, "loc");
                }
                if (a.contains("navi")) {
                    DexFileManager.m14685a(heVar, this.f10095c, "navi");
                }
                if (a.contains("sea")) {
                    DexFileManager.m14685a(heVar, this.f10095c, "sea");
                }
                if (a.contains("2dmap")) {
                    DexFileManager.m14685a(heVar, this.f10095c, "2dmap");
                }
                if (a.contains("3dmap")) {
                    DexFileManager.m14685a(heVar, this.f10095c, "3dmap");
                }
            } else if (a.contains("com.autonavi.aps.amapapi.offline")) {
                DexFileManager.m14685a(new DBOperation(this.f10095c, DynamicFileDBCreator.m14673a()), this.f10095c, "OfflineLocation");
            } else if (a.contains("com.data.carrier_v4")) {
                DexFileManager.m14685a(new DBOperation(this.f10095c, DynamicFileDBCreator.m14673a()), this.f10095c, "Collection");
            } else {
                if (!a.contains("com.autonavi.aps.amapapi.httpdns") && !a.contains("com.autonavi.httpdns")) {
                    if (a.contains("com.amap.api.aiunet")) {
                        DexFileManager.m14685a(new DBOperation(this.f10095c, DynamicFileDBCreator.m14673a()), this.f10095c, "aiu");
                        return;
                    } else if (a.contains("com.amap.co") || a.contains("com.amap.opensdk.co") || a.contains("com.amap.location")) {
                        DexFileManager.m14685a(new DBOperation(this.f10095c, DynamicFileDBCreator.m14673a()), this.f10095c, "co");
                        return;
                    } else {
                        return;
                    }
                }
                DexFileManager.m14685a(new DBOperation(this.f10095c, DynamicFileDBCreator.m14673a()), this.f10095c, "HttpDNS");
            }
        } catch (Throwable th2) {
            BasicLogHandler.m14831a(th2, "DynamicExceptionHandler", "uncaughtException");
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m14674a(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f10094b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
