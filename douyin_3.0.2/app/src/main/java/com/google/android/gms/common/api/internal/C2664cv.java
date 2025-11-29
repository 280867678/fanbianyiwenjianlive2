package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2669d;
import com.google.android.gms.common.api.internal.C2669d.AbstractC2670a;
import com.google.android.gms.common.api.internal.C2695g;

/* renamed from: com.google.android.gms.common.api.internal.cv */
/* loaded from: classes.dex */
public final class C2664cv<A extends C2669d.AbstractC2670a<? extends AbstractC2736p, C2554a.AbstractC2556b>> extends AbstractC2615ba {

    /* renamed from: a */
    private final A f19089a;

    public C2664cv(int i, A a) {
        super(i);
        this.f19089a = a;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final void mo19607a(C2695g.C2696a<?> aVar) throws DeadObjectException {
        try {
            this.f19089a.m19596a(aVar.m19454b());
        } catch (RuntimeException e) {
            mo19604a(e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final void mo19606a(@NonNull Status status) {
        this.f19089a.mo19592a(status);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final void mo19604a(@NonNull RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 2 + String.valueOf(localizedMessage).length());
        sb.append(simpleName);
        sb.append(": ");
        sb.append(localizedMessage);
        this.f19089a.mo19592a(new Status(10, sb.toString()));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final void mo19605a(@NonNull C2589ab abVar, boolean z) {
        abVar.m19754a(this.f19089a, z);
    }
}
