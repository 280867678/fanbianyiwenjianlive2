package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.internal.C3058g;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.common.api.internal.bp */
/* loaded from: classes.dex */
final class RunnableC2993bp implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ ConnectionResult f21060a;

    /* renamed from: b */
    private final /* synthetic */ C3058g.C3061c f21061b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2993bp(C3058g.C3061c cVar, ConnectionResult connectionResult) {
        this.f21061b = cVar;
        this.f21060a = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3031cz czVar;
        C2917a.AbstractC2929f fVar;
        C3031cz czVar2;
        C2917a.AbstractC2929f fVar2;
        if (this.f21060a.m22484b()) {
            this.f21061b.f21241f = true;
            fVar = this.f21061b.f21237b;
            if (fVar.mo18223d()) {
                this.f21061b.m22011a();
                return;
            }
            try {
                fVar2 = this.f21061b.f21237b;
                fVar2.m22434a(null, Collections.emptySet());
            } catch (SecurityException e) {
                Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
                Map map = C3058g.this.f21216m;
                czVar2 = this.f21061b.f21238c;
                ((C3058g.C3059a) map.get(czVar2)).mo22050a(new ConnectionResult(10));
            }
        } else {
            Map map2 = C3058g.this.f21216m;
            czVar = this.f21061b.f21238c;
            ((C3058g.C3059a) map2.get(czVar)).mo22050a(this.f21060a);
        }
    }
}
