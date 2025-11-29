package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.internal.C2695g;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.common.api.internal.bp */
/* loaded from: classes.dex */
final class RunnableC2630bp implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ ConnectionResult f19034a;

    /* renamed from: b */
    private final /* synthetic */ C2695g.C2698c f19035b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2630bp(C2695g.C2698c cVar, ConnectionResult connectionResult) {
        this.f19035b = cVar;
        this.f19034a = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2668cz czVar;
        C2554a.AbstractC2566f fVar;
        C2668cz czVar2;
        C2554a.AbstractC2566f fVar2;
        if (this.f19034a.m19899b()) {
            this.f19035b.f19215f = true;
            fVar = this.f19035b.f19211b;
            if (fVar.mo15638d()) {
                this.f19035b.m19426a();
                return;
            }
            try {
                fVar2 = this.f19035b.f19211b;
                fVar2.m19849a(null, Collections.emptySet());
            } catch (SecurityException e) {
                Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
                Map map = C2695g.this.f19190m;
                czVar2 = this.f19035b.f19212c;
                ((C2695g.C2696a) map.get(czVar2)).mo19465a(new ConnectionResult(10));
            }
        } else {
            Map map2 = C2695g.this.f19190m;
            czVar = this.f19035b.f19212c;
            ((C2695g.C2696a) map2.get(czVar)).mo19465a(this.f19034a);
        }
    }
}
