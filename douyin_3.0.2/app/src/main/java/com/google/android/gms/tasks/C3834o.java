package com.google.android.gms.tasks;

import androidx.annotation.NonNull;

/* renamed from: com.google.android.gms.tasks.o */
/* loaded from: classes.dex */
final class C3834o extends AbstractC3803a {

    /* renamed from: a */
    private final C3812ai<Void> f21648a = new C3812ai<>();

    @Override // com.google.android.gms.tasks.AbstractC3803a
    /* renamed from: a */
    public final boolean mo15543a() {
        return this.f21648a.mo15591a();
    }

    @Override // com.google.android.gms.tasks.AbstractC3803a
    /* renamed from: a */
    public final AbstractC3803a mo15542a(@NonNull AbstractC3823h hVar) {
        this.f21648a.mo15582a(new C3835p(this, hVar));
        return this;
    }

    /* renamed from: b */
    public final void m15541b() {
        this.f21648a.m15604b((C3812ai<Void>) null);
    }
}
