package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IInterface;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2581i;

@Deprecated
/* renamed from: com.google.android.gms.common.internal.w */
/* loaded from: classes.dex */
public abstract class AbstractC2897w<T extends IInterface> extends AbstractC2872k<T> {

    /* renamed from: j */
    private final C2873l f19590j;

    public AbstractC2897w(Context context, int i, C2865f fVar, AbstractC2581i.AbstractC2583b bVar, AbstractC2581i.AbstractC2584c cVar) {
        super(context, context.getMainLooper(), i, fVar);
        this.f19590j = new C2873l(context.getMainLooper(), this);
        this.f19590j.m18881a(bVar);
        this.f19590j.m18880a(cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: r */
    public void mo18680r() {
        this.f19590j.m18879b();
        super.mo18680r();
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e, com.google.android.gms.common.api.C2554a.AbstractC2566f
    /* renamed from: a */
    public void mo18690a() {
        this.f19590j.m18885a();
        super.mo18690a();
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: a */
    public void mo18688a(@NonNull T t) {
        super.mo18688a((AbstractC2897w<T>) t);
        this.f19590j.m18883a(m18954l_());
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: a */
    public void mo18689a(int i) {
        super.mo18689a(i);
        this.f19590j.m18884a(i);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2852e
    /* renamed from: a */
    public void mo18687a(ConnectionResult connectionResult) {
        super.mo18687a(connectionResult);
        this.f19590j.m18882a(connectionResult);
    }

    /* renamed from: a */
    public void m18686a(AbstractC2581i.AbstractC2583b bVar) {
        this.f19590j.m18881a(bVar);
    }

    /* renamed from: a */
    public void m18685a(AbstractC2581i.AbstractC2584c cVar) {
        this.f19590j.m18880a(cVar);
    }

    /* renamed from: b */
    public boolean m18684b(AbstractC2581i.AbstractC2583b bVar) {
        return this.f19590j.m18878b(bVar);
    }

    /* renamed from: c */
    public void m18682c(AbstractC2581i.AbstractC2583b bVar) {
        this.f19590j.m18875c(bVar);
    }

    /* renamed from: b */
    public boolean m18683b(AbstractC2581i.AbstractC2584c cVar) {
        return this.f19590j.m18877b(cVar);
    }

    /* renamed from: c */
    public void m18681c(AbstractC2581i.AbstractC2584c cVar) {
        this.f19590j.m18874c(cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC2872k, com.google.android.gms.common.internal.AbstractC2852e, com.google.android.gms.common.api.C2554a.AbstractC2566f
    /* renamed from: l */
    public int mo15637l() {
        return super.mo15637l();
    }
}
