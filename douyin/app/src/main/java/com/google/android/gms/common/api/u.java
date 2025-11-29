package com.google.android.gms.common.api;

import com.google.android.gms.common.api.k;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class u implements k.a {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ b f5924a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(b bVar) {
        this.f5924a = bVar;
    }

    @Override // com.google.android.gms.common.api.k.a
    public final void a(Status status) {
        Object obj;
        int i;
        boolean z;
        boolean z2;
        Status status2;
        k[] kVarArr;
        obj = this.f5924a.u;
        synchronized (obj) {
            if (!this.f5924a.c()) {
                if (status.b0()) {
                    this.f5924a.s = true;
                } else if (!status.d0()) {
                    this.f5924a.r = true;
                }
                b.b(this.f5924a);
                i = this.f5924a.q;
                if (i == 0) {
                    z = this.f5924a.s;
                    if (z) {
                        u.super.b();
                    } else {
                        z2 = this.f5924a.r;
                        if (z2) {
                            status2 = new Status(13);
                        } else {
                            status2 = Status.s0;
                        }
                        b bVar = this.f5924a;
                        kVarArr = this.f5924a.t;
                        bVar.a((b) new c(status2, kVarArr));
                    }
                }
            }
        }
    }
}
