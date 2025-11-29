package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.e;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
final class m0 implements e.c {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<k0> f5850a;

    /* renamed from: b  reason: collision with root package name */
    private final a<?> f5851b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f5852c;

    public m0(k0 k0Var, a<?> aVar, boolean z) {
        this.f5850a = new WeakReference<>(k0Var);
        this.f5851b = aVar;
        this.f5852c = z;
    }

    @Override // com.google.android.gms.common.internal.e.c
    public final void a(@NonNull ConnectionResult connectionResult) {
        f1 f1Var;
        Lock lock;
        Lock lock2;
        boolean a2;
        boolean b2;
        k0 k0Var = this.f5850a.get();
        if (k0Var != null) {
            Looper myLooper = Looper.myLooper();
            f1Var = k0Var.f5836a;
            a0.b(myLooper == f1Var.p.f(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
            lock = k0Var.f5837b;
            lock.lock();
            try {
                a2 = k0Var.a(0);
                if (a2) {
                    if (!connectionResult.b0()) {
                        k0Var.b(connectionResult, this.f5851b, this.f5852c);
                    }
                    b2 = k0Var.b();
                    if (b2) {
                        k0Var.c();
                    }
                }
            } finally {
                lock2 = k0Var.f5837b;
                lock2.unlock();
            }
        }
    }
}
