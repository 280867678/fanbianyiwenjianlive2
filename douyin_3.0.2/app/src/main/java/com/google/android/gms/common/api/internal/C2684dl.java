package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.dl */
/* loaded from: classes.dex */
public final class C2684dl implements AbstractC2634bt {

    /* renamed from: a */
    private final /* synthetic */ C2682dj f19140a;

    private C2684dl(C2682dj djVar) {
        this.f19140a = djVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2634bt
    /* renamed from: a */
    public final void mo19546a(@Nullable Bundle bundle) {
        Lock lock;
        Lock lock2;
        lock = this.f19140a.f19137m;
        lock.lock();
        try {
            this.f19140a.m19566a(bundle);
            this.f19140a.f19134j = ConnectionResult.f18781w;
            this.f19140a.m19554d();
        } finally {
            lock2 = this.f19140a.f19137m;
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2634bt
    /* renamed from: a */
    public final void mo19545a(@NonNull ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        lock = this.f19140a.f19137m;
        lock.lock();
        try {
            this.f19140a.f19134j = connectionResult;
            this.f19140a.m19554d();
        } finally {
            lock2 = this.f19140a.f19137m;
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2634bt
    /* renamed from: a */
    public final void mo19547a(int i, boolean z) {
        Lock lock;
        Lock lock2;
        boolean z2;
        ConnectionResult connectionResult;
        ConnectionResult connectionResult2;
        C2620bf bfVar;
        lock = this.f19140a.f19137m;
        lock.lock();
        try {
            z2 = this.f19140a.f19136l;
            if (!z2) {
                connectionResult = this.f19140a.f19135k;
                if (connectionResult != null) {
                    connectionResult2 = this.f19140a.f19135k;
                    if (connectionResult2.m19899b()) {
                        this.f19140a.f19136l = true;
                        bfVar = this.f19140a.f19129e;
                        bfVar.mo19467a(i);
                        return;
                    }
                }
            }
            this.f19140a.f19136l = false;
            this.f19140a.m19568a(i, z);
        } finally {
            lock2 = this.f19140a.f19137m;
            lock2.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C2684dl(C2682dj djVar, RunnableC2683dk dkVar) {
        this(djVar);
    }
}
