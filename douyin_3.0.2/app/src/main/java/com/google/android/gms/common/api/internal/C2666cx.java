package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2695g;
import com.google.android.gms.tasks.C3827l;

/* renamed from: com.google.android.gms.common.api.internal.cx */
/* loaded from: classes.dex */
public final class C2666cx<ResultT> extends AbstractC2643ca {

    /* renamed from: a */
    private final AbstractC2720w<C2554a.AbstractC2556b, ResultT> f19092a;

    /* renamed from: b */
    private final C3827l<ResultT> f19093b;

    /* renamed from: c */
    private final AbstractC2718u f19094c;

    public C2666cx(int i, AbstractC2720w<C2554a.AbstractC2556b, ResultT> wVar, C3827l<ResultT> lVar, AbstractC2718u uVar) {
        super(i);
        this.f19093b = lVar;
        this.f19092a = wVar;
        this.f19094c = uVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final void mo19607a(C2695g.C2696a<?> aVar) throws DeadObjectException {
        Status b;
        try {
            this.f19092a.mo19372a(aVar.m19454b(), this.f19093b);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            b = AbstractC2615ba.m19668b(e2);
            mo19606a(b);
        } catch (RuntimeException e3) {
            mo19604a(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final void mo19606a(@NonNull Status status) {
        this.f19093b.m15563b(this.f19094c.mo14105a(status));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final void mo19604a(@NonNull RuntimeException runtimeException) {
        this.f19093b.m15563b(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2615ba
    /* renamed from: a */
    public final void mo19605a(@NonNull C2589ab abVar, boolean z) {
        abVar.m19752a(this.f19093b, z);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2643ca
    @Nullable
    /* renamed from: b */
    public final Feature[] mo19603b(C2695g.C2696a<?> aVar) {
        return this.f19092a.m19373a();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2643ca
    /* renamed from: c */
    public final boolean mo19602c(C2695g.C2696a<?> aVar) {
        return this.f19092a.m19371b();
    }
}
