package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.internal.AbstractC2852e;
import com.google.android.gms.common.internal.C2793aa;
import java.lang.ref.WeakReference;
import java.util.concurrent.locks.Lock;

/* renamed from: com.google.android.gms.common.api.internal.am */
/* loaded from: classes.dex */
final class C2600am implements AbstractC2852e.AbstractC2855c {

    /* renamed from: a */
    private final WeakReference<C2598ak> f18956a;

    /* renamed from: b */
    private final C2554a<?> f18957b;

    /* renamed from: c */
    private final boolean f18958c;

    public C2600am(C2598ak akVar, C2554a<?> aVar, boolean z) {
        this.f18956a = new WeakReference<>(akVar);
        this.f18957b = aVar;
        this.f18958c = z;
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e.AbstractC2855c
    /* renamed from: a */
    public final void mo18944a(@NonNull ConnectionResult connectionResult) {
        C2620bf bfVar;
        Lock lock;
        Lock lock2;
        boolean b;
        boolean d;
        C2598ak akVar = this.f18956a.get();
        if (akVar != null) {
            Looper myLooper = Looper.myLooper();
            bfVar = akVar.f18934a;
            C2793aa.m19045a(myLooper == bfVar.f19012f.mo19644c(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
            lock = akVar.f18935b;
            lock.lock();
            try {
                b = akVar.m19731b(0);
                if (b) {
                    if (!connectionResult.m19899b()) {
                        akVar.m19729b(connectionResult, this.f18957b, this.f18958c);
                    }
                    d = akVar.m19724d();
                    if (d) {
                        akVar.m19722e();
                    }
                }
            } finally {
                lock2 = akVar.f18935b;
                lock2.unlock();
            }
        }
    }
}
