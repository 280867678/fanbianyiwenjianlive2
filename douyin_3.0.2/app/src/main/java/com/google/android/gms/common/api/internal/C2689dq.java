package com.google.android.gms.common.api.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.tasks.AbstractC3820e;
import com.google.android.gms.tasks.AbstractC3826k;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.dq */
/* loaded from: classes.dex */
public final class C2689dq implements AbstractC3820e<Map<C2668cz<?>, String>> {

    /* renamed from: a */
    private final /* synthetic */ C2687do f19164a;

    private C2689dq(C2687do doVar) {
        this.f19164a = doVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC3820e
    /* renamed from: a */
    public final void mo15593a(@NonNull AbstractC3826k<Map<C2668cz<?>, String>> kVar) {
        Lock lock;
        Lock lock2;
        boolean z;
        Map map;
        ConnectionResult connectionResult;
        Condition condition;
        C2610aw awVar;
        ConnectionResult connectionResult2;
        Map map2;
        Map map3;
        ConnectionResult k;
        boolean z2;
        ConnectionResult k2;
        Map map4;
        Map map5;
        boolean a;
        Map map6;
        Map map7;
        Map map8;
        Map map9;
        Map map10;
        lock = this.f19164a.f19151f;
        lock.lock();
        try {
            z = this.f19164a.f19159n;
            if (z) {
                if (kVar.mo15573b()) {
                    C2687do doVar = this.f19164a;
                    map8 = this.f19164a.f19146a;
                    doVar.f19160o = new ArrayMap(map8.size());
                    map9 = this.f19164a.f19146a;
                    for (C2686dn dnVar : map9.values()) {
                        map10 = this.f19164a.f19160o;
                        map10.put(dnVar.m19803d(), ConnectionResult.f18781w);
                    }
                } else if (kVar.mo15568e() instanceof AvailabilityException) {
                    AvailabilityException availabilityException = (AvailabilityException) kVar.mo15568e();
                    z2 = this.f19164a.f19157l;
                    if (z2) {
                        C2687do doVar2 = this.f19164a;
                        map4 = this.f19164a.f19146a;
                        doVar2.f19160o = new ArrayMap(map4.size());
                        map5 = this.f19164a.f19146a;
                        for (C2686dn dnVar2 : map5.values()) {
                            Object d = dnVar2.m19803d();
                            ConnectionResult connectionResult3 = availabilityException.getConnectionResult(dnVar2);
                            a = this.f19164a.m19536a(dnVar2, connectionResult3);
                            if (a) {
                                map6 = this.f19164a.f19160o;
                                map6.put(d, new ConnectionResult(16));
                            } else {
                                map7 = this.f19164a.f19160o;
                                map7.put(d, connectionResult3);
                            }
                        }
                    } else {
                        this.f19164a.f19160o = availabilityException.zaj();
                    }
                    C2687do doVar3 = this.f19164a;
                    k2 = this.f19164a.m19507k();
                    doVar3.f19163r = k2;
                } else {
                    Log.e("ConnectionlessGAC", "Unexpected availability exception", kVar.mo15568e());
                    this.f19164a.f19160o = Collections.emptyMap();
                    this.f19164a.f19163r = new ConnectionResult(8);
                }
                map = this.f19164a.f19161p;
                if (map != null) {
                    map2 = this.f19164a.f19160o;
                    map3 = this.f19164a.f19161p;
                    map2.putAll(map3);
                    C2687do doVar4 = this.f19164a;
                    k = this.f19164a.m19507k();
                    doVar4.f19163r = k;
                }
                connectionResult = this.f19164a.f19163r;
                if (connectionResult == null) {
                    this.f19164a.m19519e();
                    this.f19164a.m19509j();
                } else {
                    this.f19164a.f19159n = false;
                    awVar = this.f19164a.f19150e;
                    connectionResult2 = this.f19164a.f19163r;
                    awVar.mo19545a(connectionResult2);
                }
                condition = this.f19164a.f19154i;
                condition.signalAll();
            }
        } finally {
            lock2 = this.f19164a.f19151f;
            lock2.unlock();
        }
    }
}
