package com.google.android.gms.common.api.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import b.b.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.tasks.e;
import com.google.android.gms.tasks.k;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a0 implements e<Map<z2<?>, String>> {

    /* renamed from: a  reason: collision with root package name */
    private s f5776a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ o3 f5777b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(o3 o3Var, s sVar) {
        this.f5777b = o3Var;
        this.f5776a = sVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.f5776a.onComplete();
    }

    @Override // com.google.android.gms.tasks.e
    public final void a(@NonNull k<Map<z2<?>, String>> kVar) {
        Lock lock;
        Lock lock2;
        boolean z;
        Map map;
        Map map2;
        ConnectionResult h;
        Condition condition;
        boolean z2;
        Map map3;
        Map map4;
        boolean a2;
        Map map5;
        Map map6;
        Map map7;
        Map map8;
        Map map9;
        lock = this.f5777b.h;
        lock.lock();
        try {
            z = this.f5777b.p;
            if (!z) {
                this.f5776a.onComplete();
                return;
            }
            if (kVar.e()) {
                o3 o3Var = this.f5777b;
                map7 = this.f5777b.f5863d;
                o3Var.r = new a(map7.size());
                map8 = this.f5777b.f5863d;
                for (n3 n3Var : map8.values()) {
                    map9 = this.f5777b.r;
                    map9.put(n3Var.i(), ConnectionResult.O0);
                }
            } else if (kVar.a() instanceof AvailabilityException) {
                AvailabilityException availabilityException = (AvailabilityException) kVar.a();
                z2 = this.f5777b.n;
                if (z2) {
                    o3 o3Var2 = this.f5777b;
                    map3 = this.f5777b.f5863d;
                    o3Var2.r = new a(map3.size());
                    map4 = this.f5777b.f5863d;
                    for (n3 n3Var2 : map4.values()) {
                        Object i = n3Var2.i();
                        ConnectionResult connectionResult = availabilityException.getConnectionResult(n3Var2);
                        a2 = this.f5777b.a(n3Var2, connectionResult);
                        if (a2) {
                            map5 = this.f5777b.r;
                            map5.put(i, new ConnectionResult(16));
                        } else {
                            map6 = this.f5777b.r;
                            map6.put(i, connectionResult);
                        }
                    }
                } else {
                    this.f5777b.r = availabilityException.zaj();
                }
            } else {
                Log.e("ConnectionlessGAC", "Unexpected availability exception", kVar.a());
                this.f5777b.r = Collections.emptyMap();
            }
            if (this.f5777b.isConnected()) {
                map = this.f5777b.q;
                map2 = this.f5777b.r;
                map.putAll(map2);
                h = this.f5777b.h();
                if (h == null) {
                    this.f5777b.f();
                    this.f5777b.g();
                    condition = this.f5777b.k;
                    condition.signalAll();
                }
            }
            this.f5776a.onComplete();
        } finally {
            lock2 = this.f5777b.h;
            lock2.unlock();
        }
    }
}
