package com.google.android.gms.common.api;

import com.google.android.gms.common.api.AbstractC2727k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.u */
/* loaded from: classes.dex */
public final class C2741u implements AbstractC2727k.AbstractC2728a {

    /* renamed from: a */
    private final /* synthetic */ C2571b f19261a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2741u(C2571b bVar) {
        this.f19261a = bVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k.AbstractC2728a
    /* renamed from: a */
    public final void mo19032a(Status status) {
        Object obj;
        int i;
        boolean z;
        boolean z2;
        Status status2;
        AbstractC2727k[] kVarArr;
        obj = this.f19261a.f18836f;
        synchronized (obj) {
            if (!this.f19261a.mo19334e()) {
                if (status.m19864e()) {
                    this.f19261a.f18834d = true;
                } else if (!status.m19865d()) {
                    this.f19261a.f18833c = true;
                }
                C2571b.m19830b(this.f19261a);
                i = this.f19261a.f18832b;
                if (i == 0) {
                    z = this.f19261a.f18834d;
                    if (z) {
                        C2741u.super.mo19341a();
                    } else {
                        z2 = this.f19261a.f18833c;
                        if (z2) {
                            status2 = new Status(13);
                        } else {
                            status2 = Status.f18813a;
                        }
                        C2571b bVar = this.f19261a;
                        kVarArr = this.f19261a.f18835e;
                        bVar.m19768b((C2571b) new C2573c(status2, kVarArr));
                    }
                }
            }
        }
    }
}
