package com.google.firebase.analytics;

import com.google.android.gms.internal.measurement.ic;
import com.google.android.gms.measurement.internal.b5;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* loaded from: classes.dex */
final class c implements Callable<String> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ FirebaseAnalytics f7006a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(FirebaseAnalytics firebaseAnalytics) {
        this.f7006a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        String d2;
        boolean z;
        String str;
        b5 b5Var;
        ic icVar;
        d2 = this.f7006a.d();
        if (d2 != null) {
            return d2;
        }
        z = this.f7006a.f6983c;
        if (z) {
            icVar = this.f7006a.f6982b;
            str = icVar.h();
        } else {
            b5Var = this.f7006a.f6981a;
            str = b5Var.u().c(120000L);
        }
        if (str != null) {
            this.f7006a.b(str);
            return str;
        }
        throw new TimeoutException();
    }
}
