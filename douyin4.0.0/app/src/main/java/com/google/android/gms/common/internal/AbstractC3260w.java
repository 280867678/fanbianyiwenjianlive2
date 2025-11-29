package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IInterface;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2944i;

@Deprecated
/* renamed from: com.google.android.gms.common.internal.w */
/* loaded from: classes.dex */
public abstract class AbstractC3260w<T extends IInterface> extends AbstractC3235k<T> {

    /* renamed from: j */
    private final C3236l f21616j;

    public AbstractC3260w(Context context, int i, C3228f fVar, AbstractC2944i.AbstractC2946b bVar, AbstractC2944i.AbstractC2947c cVar) {
        super(context, context.getMainLooper(), i, fVar);
        this.f21616j = new C3236l(context.getMainLooper(), this);
        this.f21616j.m21466a(bVar);
        this.f21616j.m21465a(cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: r */
    public void mo21265r() {
        this.f21616j.m21464b();
        super.mo21265r();
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e, com.google.android.gms.common.api.C2917a.AbstractC2929f
    /* renamed from: a */
    public void mo21275a() {
        this.f21616j.m21470a();
        super.mo21275a();
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: a */
    public void mo21273a(@NonNull T t) {
        super.mo21273a((AbstractC3260w<T>) t);
        this.f21616j.m21468a(m21539k_());
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: a */
    public void mo21274a(int i) {
        super.mo21274a(i);
        this.f21616j.m21469a(i);
    }

    @Override // com.google.android.gms.common.internal.AbstractC3215e
    /* renamed from: a */
    public void mo21272a(ConnectionResult connectionResult) {
        super.mo21272a(connectionResult);
        this.f21616j.m21467a(connectionResult);
    }

    /* renamed from: a */
    public void m21271a(AbstractC2944i.AbstractC2946b bVar) {
        this.f21616j.m21466a(bVar);
    }

    /* renamed from: a */
    public void m21270a(AbstractC2944i.AbstractC2947c cVar) {
        this.f21616j.m21465a(cVar);
    }

    /* renamed from: b */
    public boolean m21269b(AbstractC2944i.AbstractC2946b bVar) {
        return this.f21616j.m21463b(bVar);
    }

    /* renamed from: c */
    public void m21267c(AbstractC2944i.AbstractC2946b bVar) {
        this.f21616j.m21460c(bVar);
    }

    /* renamed from: b */
    public boolean m21268b(AbstractC2944i.AbstractC2947c cVar) {
        return this.f21616j.m21462b(cVar);
    }

    /* renamed from: c */
    public void m21266c(AbstractC2944i.AbstractC2947c cVar) {
        this.f21616j.m21459c(cVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC3235k, com.google.android.gms.common.internal.AbstractC3215e, com.google.android.gms.common.api.C2917a.AbstractC2929f
    /* renamed from: l */
    public int mo18222l() {
        return super.mo18222l();
    }
}
