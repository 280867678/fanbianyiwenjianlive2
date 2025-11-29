package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3058g;
import com.google.android.gms.common.api.internal.C3068l;
import com.google.android.gms.tasks.C4190l;

/* renamed from: com.google.android.gms.common.api.internal.cy */
/* loaded from: classes.dex */
public final class C3030cy extends AbstractC3026cu<Boolean> {

    /* renamed from: b */
    private final C3068l.C3069a<?> f21121b;

    public C3030cy(C3068l.C3069a<?> aVar, C4190l<Boolean> lVar) {
        super(4, lVar);
        this.f21121b = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3026cu, com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo22190a(@NonNull C2952ab abVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3026cu
    /* renamed from: d */
    public final void mo22186d(C3058g.C3059a<?> aVar) throws RemoteException {
        C3000bw remove = aVar.m22033c().remove(this.f21121b);
        if (remove != null) {
            remove.f21068b.mo21944a(aVar.m22039b(), this.f21114a);
            remove.f21067a.m21976b();
            return;
        }
        this.f21114a.m18147b((C4190l<T>) false);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3006ca
    @Nullable
    /* renamed from: b */
    public final Feature[] mo22188b(C3058g.C3059a<?> aVar) {
        C3000bw bwVar = aVar.m22033c().get(this.f21121b);
        if (bwVar == null) {
            return null;
        }
        return bwVar.f21067a.m21975c();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3006ca
    /* renamed from: c */
    public final boolean mo22187c(C3058g.C3059a<?> aVar) {
        C3000bw bwVar = aVar.m22033c().get(this.f21121b);
        return bwVar != null && bwVar.f21067a.m21974d();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3026cu, com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo22189a(@NonNull RuntimeException runtimeException) {
        super.mo22189a(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3026cu, com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo22191a(@NonNull Status status) {
        super.mo22191a(status);
    }
}
