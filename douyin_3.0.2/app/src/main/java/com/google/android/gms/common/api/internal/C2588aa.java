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
/* renamed from: com.google.android.gms.common.api.internal.aa */
/* loaded from: classes.dex */
public final class C2588aa implements AbstractC3820e<Map<C2668cz<?>, String>> {

    /* renamed from: a */
    private AbstractC2716s f18917a;

    /* renamed from: b */
    private final /* synthetic */ C2687do f18918b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2588aa(C2687do doVar, AbstractC2716s sVar) {
        this.f18918b = doVar;
        this.f18917a = sVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m19756a() {
        this.f18917a.m19375a();
    }

    @Override // com.google.android.gms.tasks.AbstractC3820e
    /* renamed from: a */
    public final void mo15593a(@NonNull AbstractC3826k<Map<C2668cz<?>, String>> kVar) {
        Lock lock;
        Lock lock2;
        boolean z;
        Map map;
        Map map2;
        ConnectionResult k;
        Condition condition;
        boolean z2;
        Map map3;
        Map map4;
        boolean a;
        Map map5;
        Map map6;
        Map map7;
        Map map8;
        Map map9;
        lock = this.f18918b.f19151f;
        lock.lock();
        try {
            z = this.f18918b.f19159n;
            if (!z) {
                this.f18917a.m19375a();
                return;
            }
            if (kVar.mo15573b()) {
                C2687do doVar = this.f18918b;
                map7 = this.f18918b.f19147b;
                doVar.f19161p = new ArrayMap(map7.size());
                map8 = this.f18918b.f19147b;
                for (C2686dn dnVar : map8.values()) {
                    map9 = this.f18918b.f19161p;
                    map9.put(dnVar.m19803d(), ConnectionResult.f18781w);
                }
            } else if (kVar.mo15568e() instanceof AvailabilityException) {
                AvailabilityException availabilityException = (AvailabilityException) kVar.mo15568e();
                z2 = this.f18918b.f19157l;
                if (z2) {
                    C2687do doVar2 = this.f18918b;
                    map3 = this.f18918b.f19147b;
                    doVar2.f19161p = new ArrayMap(map3.size());
                    map4 = this.f18918b.f19147b;
                    for (C2686dn dnVar2 : map4.values()) {
                        Object d = dnVar2.m19803d();
                        ConnectionResult connectionResult = availabilityException.getConnectionResult(dnVar2);
                        a = this.f18918b.m19536a(dnVar2, connectionResult);
                        if (a) {
                            map5 = this.f18918b.f19161p;
                            map5.put(d, new ConnectionResult(16));
                        } else {
                            map6 = this.f18918b.f19161p;
                            map6.put(d, connectionResult);
                        }
                    }
                } else {
                    this.f18918b.f19161p = availabilityException.zaj();
                }
            } else {
                Log.e("ConnectionlessGAC", "Unexpected availability exception", kVar.mo15568e());
                this.f18918b.f19161p = Collections.emptyMap();
            }
            if (this.f18918b.mo19517f()) {
                map = this.f18918b.f19160o;
                map2 = this.f18918b.f19161p;
                map.putAll(map2);
                k = this.f18918b.m19507k();
                if (k == null) {
                    this.f18918b.m19519e();
                    this.f18918b.m19509j();
                    condition = this.f18918b.f19154i;
                    condition.signalAll();
                }
            }
            this.f18917a.m19375a();
        } finally {
            lock2 = this.f18918b.f19151f;
            lock2.unlock();
        }
    }
}
