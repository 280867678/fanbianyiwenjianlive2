package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.internal.AbstractC3215e;
import com.google.android.gms.common.internal.C3156aa;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;

/* renamed from: com.google.android.gms.common.api.internal.am */
/* loaded from: classes.dex */
final class C2963am implements AbstractC3215e.AbstractC3218c {

    /* renamed from: a */
    private final WeakReference<C2961ak> f20982a;

    /* renamed from: b */
    private final C2917a<?> f20983b;

    /* renamed from: c */
    private final boolean f20984c;

    public C2963am(C2961ak akVar, C2917a<?> aVar, boolean z) {
        this.f20982a = new WeakReference<>(akVar);
        this.f20983b = aVar;
        this.f20984c = z;
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e.AbstractC3218c
    /* renamed from: a */
    public final void mo21529a(@NonNull ConnectionResult connectionResult) {
        C2983bf bfVar;
        Lock lock;
        Lock lock2;
        boolean b;
        boolean d;
        C2961ak akVar = this.f20982a.get();
        if (akVar != null) {
            Looper myLooper = Looper.myLooper();
            bfVar = akVar.f20960a;
            C3156aa.m21630a(myLooper == bfVar.f21038f.mo22229c(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
            lock = akVar.f20961b;
            lock.lock();
            try {
                b = akVar.m22316b(0);
                if (b) {
                    if (!connectionResult.m22484b()) {
                        akVar.m22314b(connectionResult, this.f20983b, this.f20984c);
                    }
                    d = akVar.m22309d();
                    if (d) {
                        akVar.m22307e();
                    }
                }
            } finally {
                lock2 = akVar.f20961b;
                lock2.unlock();
            }
        }
    }
}
