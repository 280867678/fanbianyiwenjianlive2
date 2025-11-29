package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.signin.AbstractC3788e;
import java.util.concurrent.locks.Lock;

/* renamed from: com.google.android.gms.common.api.internal.at */
/* loaded from: classes.dex */
final class C2607at implements AbstractC2581i.AbstractC2583b, AbstractC2581i.AbstractC2584c {

    /* renamed from: c */
    private final /* synthetic */ C2598ak f18969c;

    private C2607at(C2598ak akVar) {
        this.f18969c = akVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
    /* renamed from: a */
    public final void mo19467a(int i) {
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
    /* renamed from: a */
    public final void mo19466a(Bundle bundle) {
        C2865f fVar;
        AbstractC3788e eVar;
        Lock lock;
        Lock lock2;
        AbstractC3788e eVar2;
        AbstractC3788e eVar3;
        fVar = this.f18969c.f18951r;
        if (fVar.m18918m()) {
            lock = this.f18969c.f18935b;
            lock.lock();
            try {
                eVar2 = this.f18969c.f18944k;
                if (eVar2 != null) {
                    eVar3 = this.f18969c.f18944k;
                    eVar3.mo15639a(new BinderC2605ar(this.f18969c));
                }
            } finally {
                lock2 = this.f18969c.f18935b;
                lock2.unlock();
            }
        } else {
            eVar = this.f18969c.f18944k;
            eVar.mo15639a(new BinderC2605ar(this.f18969c));
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2584c
    /* renamed from: a */
    public final void mo19465a(@NonNull ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        boolean a;
        lock = this.f18969c.f18935b;
        lock.lock();
        try {
            a = this.f18969c.m19739a(connectionResult);
            if (a) {
                this.f18969c.m19718g();
                this.f18969c.m19722e();
            } else {
                this.f18969c.m19730b(connectionResult);
            }
        } finally {
            lock2 = this.f18969c.f18935b;
            lock2.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C2607at(C2598ak akVar, RunnableC2599al alVar) {
        this(akVar);
    }
}
