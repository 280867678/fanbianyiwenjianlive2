package com.google.firebase.analytics;

import com.google.android.gms.internal.measurement.C3781mi;
import com.google.android.gms.measurement.internal.C3985fb;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.b */
/* loaded from: classes2.dex */
final class CallableC4378b implements Callable<String> {

    /* renamed from: a */
    private final /* synthetic */ FirebaseAnalytics f24967a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CallableC4378b(FirebaseAnalytics firebaseAnalytics) {
        this.f24967a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        String d;
        boolean z;
        String str;
        C3985fb fbVar;
        C3781mi miVar;
        d = this.f24967a.m16876d();
        if (d != null) {
            return d;
        }
        z = this.f24967a.f24877d;
        if (z) {
            miVar = this.f24967a.f24876c;
            str = miVar.m19838h();
        } else {
            fbVar = this.f24967a.f24875b;
            str = fbVar.m18906h().m18741c(120000L);
        }
        if (str != null) {
            this.f24967a.m16879b(str);
            return str;
        }
        throw new TimeoutException();
    }
}
