package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* renamed from: com.google.android.material.internal.q */
/* loaded from: classes.dex */
class C4960q implements AbstractC4961r {

    /* renamed from: a */
    private final ViewOverlay f19121a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4960q(View view) {
        this.f19121a = view.getOverlay();
    }

    @Override // com.google.android.material.internal.AbstractC4961r
    /* renamed from: a */
    public void mo10206a(Drawable drawable) {
        this.f19121a.add(drawable);
    }

    @Override // com.google.android.material.internal.AbstractC4961r
    /* renamed from: b */
    public void mo10205b(Drawable drawable) {
        this.f19121a.remove(drawable);
    }
}
