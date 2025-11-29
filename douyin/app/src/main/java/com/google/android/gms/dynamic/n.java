package com.google.android.gms.dynamic;

import com.google.android.gms.dynamic.a;

/* loaded from: classes.dex */
final class n implements a.AbstractC0225a {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ a f6142a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(a aVar) {
        this.f6142a = aVar;
    }

    @Override // com.google.android.gms.dynamic.a.AbstractC0225a
    public final void a(e eVar) {
        e eVar2;
        eVar2 = this.f6142a.f6124a;
        eVar2.onStart();
    }

    @Override // com.google.android.gms.dynamic.a.AbstractC0225a
    public final int getState() {
        return 4;
    }
}
