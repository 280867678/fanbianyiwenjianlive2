package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import c.c.a.a.g.e;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.internal.f;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
final class t0 implements i.b, i.c {

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ k0 f5888c;

    private t0(k0 k0Var) {
        this.f5888c = k0Var;
    }

    @Override // com.google.android.gms.common.api.i.b
    public final void a(Bundle bundle) {
        f fVar;
        e eVar;
        Lock lock;
        Lock lock2;
        e eVar2;
        e eVar3;
        fVar = this.f5888c.r;
        if (fVar.m()) {
            lock = this.f5888c.f5837b;
            lock.lock();
            try {
                eVar2 = this.f5888c.k;
                if (eVar2 != null) {
                    eVar3 = this.f5888c.k;
                    eVar3.a(new r0(this.f5888c));
                }
            } finally {
                lock2 = this.f5888c.f5837b;
                lock2.unlock();
            }
        } else {
            eVar = this.f5888c.k;
            eVar.a(new r0(this.f5888c));
        }
    }

    @Override // com.google.android.gms.common.api.i.b
    public final void g(int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ t0(k0 k0Var, l0 l0Var) {
        this(k0Var);
    }

    @Override // com.google.android.gms.common.api.i.c
    public final void a(@NonNull ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        boolean a2;
        lock = this.f5888c.f5837b;
        lock.lock();
        try {
            a2 = this.f5888c.a(connectionResult);
            if (a2) {
                this.f5888c.e();
                this.f5888c.c();
            } else {
                this.f5888c.b(connectionResult);
            }
        } finally {
            lock2 = this.f5888c.f5837b;
            lock2.unlock();
        }
    }
}
