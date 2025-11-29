package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3058g;
import com.google.android.gms.tasks.C4190l;

/* renamed from: com.google.android.gms.common.api.internal.cx */
/* loaded from: classes.dex */
public final class C3029cx<ResultT> extends AbstractC3006ca {

    /* renamed from: a */
    private final AbstractC3083w<C2917a.AbstractC2919b, ResultT> f21118a;

    /* renamed from: b */
    private final C4190l<ResultT> f21119b;

    /* renamed from: c */
    private final AbstractC3081u f21120c;

    public C3029cx(int i, AbstractC3083w<C2917a.AbstractC2919b, ResultT> wVar, C4190l<ResultT> lVar, AbstractC3081u uVar) {
        super(i);
        this.f21119b = lVar;
        this.f21118a = wVar;
        this.f21120c = uVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final void mo22192a(C3058g.C3059a<?> aVar) throws DeadObjectException {
        Status b;
        try {
            this.f21118a.mo21957a(aVar.m22039b(), this.f21119b);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            b = AbstractC2978ba.m22253b(e2);
            mo22191a(b);
        } catch (RuntimeException e3) {
            mo22189a(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final void mo22191a(@NonNull Status status) {
        this.f21119b.m18148b(this.f21120c.mo16690a(status));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final void mo22189a(@NonNull RuntimeException runtimeException) {
        this.f21119b.m18148b(runtimeException);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final void mo22190a(@NonNull C2952ab abVar, boolean z) {
        abVar.m22337a(this.f21119b, z);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3006ca
    @Nullable
    /* renamed from: b */
    public final Feature[] mo22188b(C3058g.C3059a<?> aVar) {
        return this.f21118a.m21958a();
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3006ca
    /* renamed from: c */
    public final boolean mo22187c(C3058g.C3059a<?> aVar) {
        return this.f21118a.m21956b();
    }
}
