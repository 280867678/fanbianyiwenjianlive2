package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.a0;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class c implements p {
    private final Status o0;
    private final k<?>[] p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Status status, k<?>[] kVarArr) {
        this.o0 = status;
        this.p0 = kVarArr;
    }

    @Override // com.google.android.gms.common.api.p
    public final Status U() {
        return this.o0;
    }

    public final <R extends p> R a(d<R> dVar) {
        a0.a(dVar.f5747a < this.p0.length, "The result token does not belong to this batch");
        return (R) this.p0[dVar.f5747a].a(0L, TimeUnit.MILLISECONDS);
    }
}
