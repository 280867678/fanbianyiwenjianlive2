package com.google.firebase.analytics;

import com.google.android.gms.internal.measurement.zzag;
import java.util.concurrent.Callable;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
/* loaded from: classes2.dex */
public final class zzc implements Callable<String> {

    /* renamed from: a */
    public final /* synthetic */ FirebaseAnalytics f26761a;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        String a;
        zzag zzagVar;
        a = this.f26761a.m16664a();
        if (a != null) {
            return a;
        }
        zzagVar = this.f26761a.f26733b;
        String g = zzagVar.m24584g();
        this.f26761a.m16661a(g);
        return g;
    }
}
