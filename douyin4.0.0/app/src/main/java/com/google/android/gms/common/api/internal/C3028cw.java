package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3058g;
import com.google.android.gms.tasks.C4190l;

/* renamed from: com.google.android.gms.common.api.internal.cw */
/* loaded from: classes.dex */
public final class C3028cw extends AbstractC3026cu<Void> {

    /* renamed from: b */
    private final AbstractC3075p<C2917a.AbstractC2919b, ?> f21116b;

    /* renamed from: c */
    private final AbstractC3086y<C2917a.AbstractC2919b, ?> f21117c;

    public C3028cw(C3000bw bwVar, C4190l<Void> lVar) {
        super(3, lVar);
        this.f21116b = bwVar.f21067a;
        this.f21117c = bwVar.f21068b;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3026cu, com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo22190a(@NonNull C2952ab abVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3026cu
    /* renamed from: d */
    public final void mo22186d(C3058g.C3059a<?> aVar) throws RemoteException {
        this.f21116b.mo21977a(aVar.m22039b(), this.f21114a);
        if (this.f21116b.m21978a() != null) {
            aVar.m22033c().put(this.f21116b.m21978a(), new C3000bw(this.f21116b, this.f21117c));
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3006ca
    @Nullable
    /* renamed from: b */
    public final Feature[] mo22188b(C3058g.C3059a<?> aVar) {
        return this.f21116b.m21975c();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3006ca
    /* renamed from: c */
    public final boolean mo22187c(C3058g.C3059a<?> aVar) {
        return this.f21116b.m21974d();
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
