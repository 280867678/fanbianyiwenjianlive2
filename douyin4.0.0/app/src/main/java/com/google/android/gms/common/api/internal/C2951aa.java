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
/* renamed from: com.google.android.gms.common.api.internal.aa */
/* loaded from: classes.dex */
public final class C2951aa implements AbstractC4183e<Map<C3031cz<?>, String>> {

    /* renamed from: a */
    private AbstractC3079s f20943a;

    /* renamed from: b */
    private final /* synthetic */ C3050do f20944b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2951aa(C3050do doVar, AbstractC3079s sVar) {
        this.f20944b = doVar;
        this.f20943a = sVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m22341a() {
        this.f20943a.m21960a();
    }

    @Override // com.google.android.gms.tasks.AbstractC4183e
    /* renamed from: a */
    public final void mo18178a(@NonNull AbstractC4189k<Map<C3031cz<?>, String>> kVar) {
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
        lock = this.f20944b.f21177f;
        lock.lock();
        try {
            z = this.f20944b.f21185n;
            if (!z) {
                this.f20943a.m21960a();
                return;
            }
            if (kVar.mo18158b()) {
                C3050do doVar = this.f20944b;
                map7 = this.f20944b.f21173b;
                doVar.f21187p = new ArrayMap(map7.size());
                map8 = this.f20944b.f21173b;
                for (C3049dn dnVar : map8.values()) {
                    map9 = this.f20944b.f21187p;
                    map9.put(dnVar.m22388d(), ConnectionResult.f20807w);
                }
            } else if (kVar.mo18153e() instanceof AvailabilityException) {
                AvailabilityException availabilityException = (AvailabilityException) kVar.mo18153e();
                z2 = this.f20944b.f21183l;
                if (z2) {
                    C3050do doVar2 = this.f20944b;
                    map3 = this.f20944b.f21173b;
                    doVar2.f21187p = new ArrayMap(map3.size());
                    map4 = this.f20944b.f21173b;
                    for (C3049dn dnVar2 : map4.values()) {
                        Object d = dnVar2.m22388d();
                        ConnectionResult connectionResult = availabilityException.getConnectionResult(dnVar2);
                        a = this.f20944b.m22121a(dnVar2, connectionResult);
                        if (a) {
                            map5 = this.f20944b.f21187p;
                            map5.put(d, new ConnectionResult(16));
                        } else {
                            map6 = this.f20944b.f21187p;
                            map6.put(d, connectionResult);
                        }
                    }
                } else {
                    this.f20944b.f21187p = availabilityException.zaj();
                }
            } else {
                Log.e("ConnectionlessGAC", "Unexpected availability exception", kVar.mo18153e());
                this.f20944b.f21187p = Collections.emptyMap();
            }
            if (this.f20944b.mo22102f()) {
                map = this.f20944b.f21186o;
                map2 = this.f20944b.f21187p;
                map.putAll(map2);
                k = this.f20944b.m22092k();
                if (k == null) {
                    this.f20944b.m22104e();
                    this.f20944b.m22094j();
                    condition = this.f20944b.f21180i;
                    condition.signalAll();
                }
            }
            this.f20943a.m21960a();
        } finally {
            lock2 = this.f20944b.f21177f;
            lock2.unlock();
        }
    }
}
