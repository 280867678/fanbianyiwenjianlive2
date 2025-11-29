package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.signin.AbstractC4151e;
import java.util.concurrent.locks.Lock;

/* renamed from: com.google.android.gms.common.api.internal.at */
/* loaded from: classes.dex */
final class C2970at implements AbstractC2944i.AbstractC2946b, AbstractC2944i.AbstractC2947c {

    /* renamed from: c */
    private final /* synthetic */ C2961ak f20995c;

    private C2970at(C2961ak akVar) {
        this.f20995c = akVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
    /* renamed from: a */
    public final void mo22052a(int i) {
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
    /* renamed from: a */
    public final void mo22051a(Bundle bundle) {
        C3228f fVar;
        AbstractC4151e eVar;
        Lock lock;
        Lock lock2;
        AbstractC4151e eVar2;
        AbstractC4151e eVar3;
        fVar = this.f20995c.f20977r;
        if (fVar.m21503m()) {
            lock = this.f20995c.f20961b;
            lock.lock();
            try {
                eVar2 = this.f20995c.f20970k;
                if (eVar2 != null) {
                    eVar3 = this.f20995c.f20970k;
                    eVar3.mo18224a(new BinderC2968ar(this.f20995c));
                }
            } finally {
                lock2 = this.f20995c.f20961b;
                lock2.unlock();
            }
        } else {
            eVar = this.f20995c.f20970k;
            eVar.mo18224a(new BinderC2968ar(this.f20995c));
        }
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2947c
    /* renamed from: a */
    public final void mo22050a(@NonNull ConnectionResult connectionResult) {
        Lock lock;
        Lock lock2;
        boolean a;
        lock = this.f20995c.f20961b;
        lock.lock();
        try {
            a = this.f20995c.m22324a(connectionResult);
            if (a) {
                this.f20995c.m22303g();
                this.f20995c.m22307e();
            } else {
                this.f20995c.m22315b(connectionResult);
            }
        } finally {
            lock2 = this.f20995c.f20961b;
            lock2.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C2970at(C2961ak akVar, RunnableC2962al alVar) {
        this(akVar);
    }
}
