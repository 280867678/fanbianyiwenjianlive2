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
public final class q3 implements e<Map<z2<?>, String>> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ o3 f5879a;

    private q3(o3 o3Var) {
        this.f5879a = o3Var;
    }

    @Override // com.google.android.gms.tasks.e
    public final void a(@NonNull k<Map<z2<?>, String>> kVar) {
        Lock lock;
        Lock lock2;
        boolean z;
        Map map;
        ConnectionResult connectionResult;
        Condition condition;
        w0 w0Var;
        ConnectionResult connectionResult2;
        Map map2;
        Map map3;
        ConnectionResult h;
        boolean z2;
        ConnectionResult h2;
        Map map4;
        Map map5;
        boolean a2;
        Map map6;
        Map map7;
        Map map8;
        Map map9;
        Map map10;
        lock = this.f5879a.h;
        lock.lock();
        try {
            z = this.f5879a.p;
            if (z) {
                if (kVar.e()) {
                    o3 o3Var = this.f5879a;
                    map8 = this.f5879a.f5862c;
                    o3Var.q = new a(map8.size());
                    map9 = this.f5879a.f5862c;
                    for (n3 n3Var : map9.values()) {
                        map10 = this.f5879a.q;
                        map10.put(n3Var.i(), ConnectionResult.O0);
                    }
                } else if (kVar.a() instanceof AvailabilityException) {
                    AvailabilityException availabilityException = (AvailabilityException) kVar.a();
                    z2 = this.f5879a.n;
                    if (z2) {
                        o3 o3Var2 = this.f5879a;
                        map4 = this.f5879a.f5862c;
                        o3Var2.q = new a(map4.size());
                        map5 = this.f5879a.f5862c;
                        for (n3 n3Var2 : map5.values()) {
                            Object i = n3Var2.i();
                            ConnectionResult connectionResult3 = availabilityException.getConnectionResult(n3Var2);
                            a2 = this.f5879a.a(n3Var2, connectionResult3);
                            if (a2) {
                                map6 = this.f5879a.q;
                                map6.put(i, new ConnectionResult(16));
                            } else {
                                map7 = this.f5879a.q;
                                map7.put(i, connectionResult3);
                            }
                        }
                    } else {
                        this.f5879a.q = availabilityException.zaj();
                    }
                    o3 o3Var3 = this.f5879a;
                    h2 = this.f5879a.h();
                    o3Var3.t = h2;
                } else {
                    Log.e("ConnectionlessGAC", "Unexpected availability exception", kVar.a());
                    this.f5879a.q = Collections.emptyMap();
                    this.f5879a.t = new ConnectionResult(8);
                }
                map = this.f5879a.r;
                if (map != null) {
                    map2 = this.f5879a.q;
                    map3 = this.f5879a.r;
                    map2.putAll(map3);
                    o3 o3Var4 = this.f5879a;
                    h = this.f5879a.h();
                    o3Var4.t = h;
                }
                connectionResult = this.f5879a.t;
                if (connectionResult == null) {
                    this.f5879a.f();
                    this.f5879a.g();
                } else {
                    this.f5879a.p = false;
                    w0Var = this.f5879a.g;
                    connectionResult2 = this.f5879a.t;
                    w0Var.a(connectionResult2);
                }
                condition = this.f5879a.k;
                condition.signalAll();
            }
        } finally {
            lock2 = this.f5879a.h;
            lock2.unlock();
        }
    }
}
