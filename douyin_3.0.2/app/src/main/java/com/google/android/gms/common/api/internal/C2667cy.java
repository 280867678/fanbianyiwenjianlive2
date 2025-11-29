package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2695g;
import com.google.android.gms.common.api.internal.C2705l;
import com.google.android.gms.tasks.C3827l;

/* renamed from: com.google.android.gms.common.api.internal.cy */
/* loaded from: classes.dex */
public final class C2667cy extends AbstractC2663cu<Boolean> {

    /* renamed from: b */
    private final C2705l.C2706a<?> f19095b;

    public C2667cy(C2705l.C2706a<?> aVar, C3827l<Boolean> lVar) {
        super(4, lVar);
        this.f19095b = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2663cu, com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo19605a(@NonNull C2589ab abVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2663cu
    /* renamed from: d */
    public final void mo19601d(C2695g.C2696a<?> aVar) throws RemoteException {
        C2637bw remove = aVar.m19448c().remove(this.f19095b);
        if (remove != null) {
            remove.f19042b.mo19359a(aVar.m19454b(), this.f19088a);
            remove.f19041a.m19391b();
            return;
        }
        this.f19088a.m15562b((C3827l<T>) false);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2643ca
    @Nullable
    /* renamed from: b */
    public final Feature[] mo19603b(C2695g.C2696a<?> aVar) {
        C2637bw bwVar = aVar.m19448c().get(this.f19095b);
        if (bwVar == null) {
            return null;
        }
        return bwVar.f19041a.m19390c();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2643ca
    /* renamed from: c */
    public final boolean mo19602c(C2695g.C2696a<?> aVar) {
        C2637bw bwVar = aVar.m19448c().get(this.f19095b);
        return bwVar != null && bwVar.f19041a.m19389d();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2663cu, com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo19604a(@NonNull RuntimeException runtimeException) {
        super.mo19604a(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2663cu, com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo19606a(@NonNull Status status) {
        super.mo19606a(status);
    }
}
