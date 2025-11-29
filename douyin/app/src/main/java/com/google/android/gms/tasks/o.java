package com.google.android.gms.tasks;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
final class o extends a {

    /* renamed from: a  reason: collision with root package name */
    private final i0<Void> f6738a = new i0<>();

    @Override // com.google.android.gms.tasks.a
    public final boolean a() {
        return this.f6738a.d();
    }

    public final void b() {
        this.f6738a.b((i0<Void>) null);
    }

    @Override // com.google.android.gms.tasks.a
    public final a a(@NonNull h hVar) {
        this.f6738a.a(new p(this, hVar));
        return this;
    }
}
