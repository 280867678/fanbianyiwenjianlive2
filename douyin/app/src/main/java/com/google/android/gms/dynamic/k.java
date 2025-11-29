package com.google.android.gms.dynamic;

import android.os.Bundle;
import com.google.android.gms.dynamic.a;

/* loaded from: classes.dex */
final class k implements a.AbstractC0225a {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ Bundle f6136a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ a f6137b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(a aVar, Bundle bundle) {
        this.f6137b = aVar;
        this.f6136a = bundle;
    }

    @Override // com.google.android.gms.dynamic.a.AbstractC0225a
    public final void a(e eVar) {
        e eVar2;
        eVar2 = this.f6137b.f6124a;
        eVar2.b(this.f6136a);
    }

    @Override // com.google.android.gms.dynamic.a.AbstractC0225a
    public final int getState() {
        return 1;
    }
}
