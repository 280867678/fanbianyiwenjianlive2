package com.google.android.gms.tasks;

import androidx.annotation.NonNull;

/* renamed from: com.google.android.gms.tasks.o */
/* loaded from: classes.dex */
final class C4197o extends AbstractC4166a {

    /* renamed from: a */
    private final C4175ai<Void> f23674a = new C4175ai<>();

    @Override // com.google.android.gms.tasks.AbstractC4166a
    /* renamed from: a */
    public final boolean mo18128a() {
        return this.f23674a.mo18176a();
    }

    @Override // com.google.android.gms.tasks.AbstractC4166a
    /* renamed from: a */
    public final AbstractC4166a mo18127a(@NonNull AbstractC4186h hVar) {
        this.f23674a.mo18167a(new C4198p(this, hVar));
        return this;
    }

    /* renamed from: b */
    public final void m18126b() {
        this.f23674a.m18189b((C4175ai<Void>) null);
    }
}
