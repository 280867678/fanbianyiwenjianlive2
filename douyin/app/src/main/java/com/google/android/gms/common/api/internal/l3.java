package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l3 implements t1 {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ j3 f5848a;

    private l3(j3 j3Var) {
        this.f5848a = j3Var;
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void a(@Nullable Bundle bundle) {
        Lock lock;
        Lock lock2;
        lock = this.f5848a.o;
        lock.lock();
        try {
            this.f5848a.a(bundle);
            this.f5848a.l = ConnectionResult.O0;
            this.f5848a.f();
        } finally {
            lock2 = this.f5848a.o;
            lock2.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ l3(j3 j3Var, k3 k3Var) {
        this(j3Var);
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void a(@NonNull ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        lock = this.f5848a.o;
        lock.lock();
        try {
            this.f5848a.l = connectionResult;
            this.f5848a.f();
        } finally {
            lock2 = this.f5848a.o;
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void a(int i, boolean z) {
        Lock lock;
        Lock lock2;
        boolean z2;
        ConnectionResult connectionResult;
        ConnectionResult connectionResult2;
        f1 f1Var;
        lock = this.f5848a.o;
        lock.lock();
        try {
            z2 = this.f5848a.n;
            if (!z2) {
                connectionResult = this.f5848a.m;
                if (connectionResult != null) {
                    connectionResult2 = this.f5848a.m;
                    if (connectionResult2.b0()) {
                        this.f5848a.n = true;
                        f1Var = this.f5848a.g;
                        f1Var.g(i);
                        return;
                    }
                }
            }
            this.f5848a.n = false;
            this.f5848a.a(i, z);
        } finally {
            lock2 = this.f5848a.o;
            lock2.unlock();
        }
    }
}
