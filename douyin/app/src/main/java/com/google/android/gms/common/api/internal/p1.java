package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.g;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
final class p1 implements Runnable {
    private final /* synthetic */ ConnectionResult o0;
    private final /* synthetic */ g.c p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p1(g.c cVar, ConnectionResult connectionResult) {
        this.p0 = cVar;
        this.o0 = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z2 z2Var;
        a.f fVar;
        z2 z2Var2;
        a.f fVar2;
        if (this.o0.b0()) {
            this.p0.e = true;
            fVar = this.p0.f5815a;
            if (fVar.k()) {
                this.p0.a();
                return;
            }
            try {
                fVar2 = this.p0.f5815a;
                fVar2.a(null, Collections.emptySet());
            } catch (SecurityException e) {
                Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
                Map map = g.this.w0;
                z2Var2 = this.p0.f5816b;
                ((g.a) map.get(z2Var2)).a(new ConnectionResult(10));
            }
        } else {
            Map map2 = g.this.w0;
            z2Var = this.p0.f5816b;
            ((g.a) map2.get(z2Var)).a(this.o0);
        }
    }
}
