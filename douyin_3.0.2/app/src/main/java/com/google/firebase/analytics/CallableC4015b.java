package com.google.firebase.analytics;

import com.google.android.gms.internal.measurement.C3418mi;
import com.google.android.gms.measurement.internal.C3622fb;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.b */
/* loaded from: classes.dex */
final class CallableC4015b implements Callable<String> {

    /* renamed from: a */
    private final /* synthetic */ FirebaseAnalytics f22941a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC4015b(FirebaseAnalytics firebaseAnalytics) {
        this.f22941a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        String d;
        boolean z;
        String str;
        C3622fb fbVar;
        C3418mi miVar;
        d = this.f22941a.m14291d();
        if (d != null) {
            return d;
        }
        z = this.f22941a.f22851d;
        if (z) {
            miVar = this.f22941a.f22850c;
            str = miVar.m17253h();
        } else {
            fbVar = this.f22941a.f22849b;
            str = fbVar.m16321h().m16156c(120000L);
        }
        if (str != null) {
            this.f22941a.m14294b(str);
            return str;
        }
        throw new TimeoutException();
    }
}
