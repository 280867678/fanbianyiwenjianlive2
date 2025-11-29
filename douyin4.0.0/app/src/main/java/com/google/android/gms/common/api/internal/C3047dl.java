package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.dl */
/* loaded from: classes.dex */
public final class C3047dl implements AbstractC2997bt {

    /* renamed from: a */
    private final /* synthetic */ C3045dj f21166a;

    private C3047dl(C3045dj djVar) {
        this.f21166a = djVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2997bt
    /* renamed from: a */
    public final void mo22131a(@Nullable Bundle bundle) {
        Lock lock;
        Lock lock2;
        lock = this.f21166a.f21163m;
        lock.lock();
        try {
            this.f21166a.m22151a(bundle);
            this.f21166a.f21160j = ConnectionResult.f20807w;
            this.f21166a.m22139d();
        } finally {
            lock2 = this.f21166a.f21163m;
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2997bt
    /* renamed from: a */
    public final void mo22130a(@NonNull ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        lock = this.f21166a.f21163m;
        lock.lock();
        try {
            this.f21166a.f21160j = connectionResult;
            this.f21166a.m22139d();
        } finally {
            lock2 = this.f21166a.f21163m;
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2997bt
    /* renamed from: a */
    public final void mo22132a(int i, boolean z) {
        Lock lock;
        Lock lock2;
        boolean z2;
        ConnectionResult connectionResult;
        ConnectionResult connectionResult2;
        C2983bf bfVar;
        lock = this.f21166a.f21163m;
        lock.lock();
        try {
            z2 = this.f21166a.f21162l;
            if (!z2) {
                connectionResult = this.f21166a.f21161k;
                if (connectionResult != null) {
                    connectionResult2 = this.f21166a.f21161k;
                    if (connectionResult2.m22484b()) {
                        this.f21166a.f21162l = true;
                        bfVar = this.f21166a.f21155e;
                        bfVar.mo22052a(i);
                        return;
                    }
                }
            }
            this.f21166a.f21162l = false;
            this.f21166a.m22153a(i, z);
        } finally {
            lock2 = this.f21166a.f21163m;
            lock2.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3047dl(C3045dj djVar, RunnableC3046dk dkVar) {
        this(djVar);
    }
}
