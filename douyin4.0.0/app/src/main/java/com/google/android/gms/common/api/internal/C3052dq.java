package com.google.android.gms.common.api.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.tasks.AbstractC4183e;
import com.google.android.gms.tasks.AbstractC4189k;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.dq */
/* loaded from: classes.dex */
public final class C3052dq implements AbstractC4183e<Map<C3031cz<?>, String>> {

    /* renamed from: a */
    private final /* synthetic */ C3050do f21190a;

    private C3052dq(C3050do doVar) {
        this.f21190a = doVar;
    }

    @Override // com.google.android.gms.tasks.AbstractC4183e
    /* renamed from: a */
    public final void mo18178a(@NonNull AbstractC4189k<Map<C3031cz<?>, String>> kVar) {
        Lock lock;
        Lock lock2;
        boolean z;
        Map map;
        ConnectionResult connectionResult;
        Condition condition;
        C2973aw awVar;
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
        lock = this.f21190a.f21177f;
        lock.lock();
        try {
            z = this.f21190a.f21185n;
            if (z) {
                if (kVar.mo18158b()) {
                    C3050do doVar = this.f21190a;
                    map8 = this.f21190a.f21172a;
                    doVar.f21186o = new ArrayMap(map8.size());
                    map9 = this.f21190a.f21172a;
                    for (C3049dn dnVar : map9.values()) {
                        map10 = this.f21190a.f21186o;
                        map10.put(dnVar.m22388d(), ConnectionResult.f20807w);
                    }
                } else if (kVar.mo18153e() instanceof AvailabilityException) {
                    AvailabilityException availabilityException = (AvailabilityException) kVar.mo18153e();
                    z2 = this.f21190a.f21183l;
                    if (z2) {
                        C3050do doVar2 = this.f21190a;
                        map4 = this.f21190a.f21172a;
                        doVar2.f21186o = new ArrayMap(map4.size());
                        map5 = this.f21190a.f21172a;
                        for (C3049dn dnVar2 : map5.values()) {
                            Object d = dnVar2.m22388d();
                            ConnectionResult connectionResult3 = availabilityException.getConnectionResult(dnVar2);
                            a = this.f21190a.m22121a(dnVar2, connectionResult3);
                            if (a) {
                                map6 = this.f21190a.f21186o;
                                map6.put(d, new ConnectionResult(16));
                            } else {
                                map7 = this.f21190a.f21186o;
                                map7.put(d, connectionResult3);
                            }
                        }
                    } else {
                        this.f21190a.f21186o = availabilityException.zaj();
                    }
                    C3050do doVar3 = this.f21190a;
                    k2 = this.f21190a.m22092k();
                    doVar3.f21189r = k2;
                } else {
                    Log.e("ConnectionlessGAC", "Unexpected availability exception", kVar.mo18153e());
                    this.f21190a.f21186o = Collections.emptyMap();
                    this.f21190a.f21189r = new ConnectionResult(8);
                }
                map = this.f21190a.f21187p;
                if (map != null) {
                    map2 = this.f21190a.f21186o;
                    map3 = this.f21190a.f21187p;
                    map2.putAll(map3);
                    C3050do doVar4 = this.f21190a;
                    k = this.f21190a.m22092k();
                    doVar4.f21189r = k;
                }
                connectionResult = this.f21190a.f21189r;
                if (connectionResult == null) {
                    this.f21190a.m22104e();
                    this.f21190a.m22094j();
                } else {
                    this.f21190a.f21185n = false;
                    awVar = this.f21190a.f21176e;
                    connectionResult2 = this.f21190a.f21189r;
                    awVar.mo22130a(connectionResult2);
                }
                condition = this.f21190a.f21180i;
                condition.signalAll();
            }
        } finally {
            lock2 = this.f21190a.f21177f;
            lock2.unlock();
        }
    }
}
