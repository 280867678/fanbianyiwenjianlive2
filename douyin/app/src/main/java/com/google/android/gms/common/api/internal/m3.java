package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class m3 implements t1 {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ j3 f5853a;

    private m3(j3 j3Var) {
        this.f5853a = j3Var;
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void a(@Nullable Bundle bundle) {
        Lock lock;
        Lock lock2;
        lock = this.f5853a.o;
        lock.lock();
        try {
            this.f5853a.m = ConnectionResult.O0;
            this.f5853a.f();
        } finally {
            lock2 = this.f5853a.o;
            lock2.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ m3(j3 j3Var, k3 k3Var) {
        this(j3Var);
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void a(@NonNull ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        lock = this.f5853a.o;
        lock.lock();
        try {
            this.f5853a.m = connectionResult;
            this.f5853a.f();
        } finally {
            lock2 = this.f5853a.o;
            lock2.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.t1
    public final void a(int i, boolean z) {
        Lock lock;
        Lock lock2;
        boolean z2;
        f1 f1Var;
        lock = this.f5853a.o;
        lock.lock();
        try {
            z2 = this.f5853a.n;
            if (z2) {
                this.f5853a.n = false;
                this.f5853a.a(i, z);
                return;
            }
            this.f5853a.n = true;
            f1Var = this.f5853a.f;
            f1Var.g(i);
        } finally {
            lock2 = this.f5853a.o;
            lock2.unlock();
        }
    }
}
