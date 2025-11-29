package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2695g;
import com.google.android.gms.tasks.C3827l;

/* renamed from: com.google.android.gms.common.api.internal.cw */
/* loaded from: classes.dex */
public final class C2665cw extends AbstractC2663cu<Void> {

    /* renamed from: b */
    private final AbstractC2712p<C2554a.AbstractC2556b, ?> f19090b;

    /* renamed from: c */
    private final AbstractC2723y<C2554a.AbstractC2556b, ?> f19091c;

    public C2665cw(C2637bw bwVar, C3827l<Void> lVar) {
        super(3, lVar);
        this.f19090b = bwVar.f19041a;
        this.f19091c = bwVar.f19042b;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2663cu, com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo19605a(@NonNull C2589ab abVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2663cu
    /* renamed from: d */
    public final void mo19601d(C2695g.C2696a<?> aVar) throws RemoteException {
        this.f19090b.mo19392a(aVar.m19454b(), this.f19088a);
        if (this.f19090b.m19393a() != null) {
            aVar.m19448c().put(this.f19090b.m19393a(), new C2637bw(this.f19090b, this.f19091c));
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2643ca
    @Nullable
    /* renamed from: b */
    public final Feature[] mo19603b(C2695g.C2696a<?> aVar) {
        return this.f19090b.m19390c();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2643ca
    /* renamed from: c */
    public final boolean mo19602c(C2695g.C2696a<?> aVar) {
        return this.f19090b.m19389d();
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
