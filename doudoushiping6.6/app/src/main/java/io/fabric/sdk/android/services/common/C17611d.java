package io.fabric.sdk.android.services.common;

import android.content.Context;
import io.fabric.sdk.android.C17558d;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: io.fabric.sdk.android.services.common.d */
/* loaded from: classes.dex */
public class C17611d implements AbstractC17616f {

    /* renamed from: a */
    private static final int f55928a = 0;

    /* renamed from: b */
    private static final String f55929b = "com.google.android.gms.common.GooglePlayServicesUtil";

    /* renamed from: c */
    private static final String f55930c = "isGooglePlayServicesAvailable";

    /* renamed from: d */
    private static final String f55931d = "com.google.android.gms.ads.identifier.AdvertisingIdClient";

    /* renamed from: e */
    private static final String f55932e = "com.google.android.gms.ads.identifier.AdvertisingIdClient$Info";

    /* renamed from: f */
    private static final String f55933f = "getAdvertisingIdInfo";

    /* renamed from: g */
    private static final String f55934g = "getId";

    /* renamed from: h */
    private static final String f55935h = "isLimitAdTrackingEnabled";

    /* renamed from: i */
    private final Context f55936i;

    public C17611d(Context context) {
        this.f55936i = context.getApplicationContext();
    }

    /* renamed from: a */
    boolean m17826a(Context context) {
        try {
            return ((Integer) Class.forName(f55929b).getMethod(f55930c, Context.class).invoke(null, context)).intValue() == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // io.fabric.sdk.android.services.common.AbstractC17616f
    /* renamed from: a */
    public C17608b mo17819a() {
        if (m17826a(this.f55936i)) {
            return new C17608b(m17825b(), m17824c());
        }
        return null;
    }

    /* renamed from: b */
    private String m17825b() {
        try {
            return (String) Class.forName(f55932e).getMethod(f55934g, new Class[0]).invoke(m17823d(), new Object[0]);
        } catch (Exception unused) {
            C17558d.m18063i().mo17995d(C17558d.f55732a, "Could not call getId on com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
            return null;
        }
    }

    /* renamed from: c */
    private boolean m17824c() {
        try {
            return ((Boolean) Class.forName(f55932e).getMethod(f55935h, new Class[0]).invoke(m17823d(), new Object[0])).booleanValue();
        } catch (Exception unused) {
            C17558d.m18063i().mo17995d(C17558d.f55732a, "Could not call isLimitAdTrackingEnabled on com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
            return false;
        }
    }

    /* renamed from: d */
    private Object m17823d() {
        try {
            return Class.forName(f55931d).getMethod(f55933f, Context.class).invoke(null, this.f55936i);
        } catch (Exception unused) {
            C17558d.m18063i().mo17995d(C17558d.f55732a, "Could not call getAdvertisingIdInfo on com.google.android.gms.ads.identifier.AdvertisingIdClient");
            return null;
        }
    }
}
