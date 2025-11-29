package com.google.android.gms.common.api;

import com.google.android.gms.common.api.AbstractC3090k;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.u */
/* loaded from: classes.dex */
public final class C3104u implements AbstractC3090k.AbstractC3091a {

    /* renamed from: a */
    private final /* synthetic */ C2934b f21287a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3104u(C2934b bVar) {
        this.f21287a = bVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k.AbstractC3091a
    /* renamed from: a */
    public final void mo21617a(Status status) {
        Object obj;
        int i;
        boolean z;
        boolean z2;
        Status status2;
        AbstractC3090k[] kVarArr;
        obj = this.f21287a.f20862f;
        synchronized (obj) {
            if (!this.f21287a.mo21919e()) {
                if (status.m22449e()) {
                    this.f21287a.f20860d = true;
                } else if (!status.m22450d()) {
                    this.f21287a.f20859c = true;
                }
                C2934b.m22415b(this.f21287a);
                i = this.f21287a.f20858b;
                if (i == 0) {
                    z = this.f21287a.f20860d;
                    if (z) {
                        C3104u.super.mo21926a();
                    } else {
                        z2 = this.f21287a.f20859c;
                        if (z2) {
                            status2 = new Status(13);
                        } else {
                            status2 = Status.f20839a;
                        }
                        C2934b bVar = this.f21287a;
                        kVarArr = this.f21287a.f20861e;
                        bVar.m22353b((C2934b) new C2936c(status2, kVarArr));
                    }
                }
            }
        }
    }
}
