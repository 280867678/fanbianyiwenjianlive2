package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* renamed from: com.google.android.material.internal.q */
/* loaded from: classes.dex */
class C4863q implements AbstractC4864r {

    /* renamed from: a */
    private final ViewOverlay f18935a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4863q(View view) {
        this.f18935a = view.getOverlay();
    }

    @Override // com.google.android.material.internal.AbstractC4864r
    /* renamed from: a */
    public void mo17582a(Drawable drawable) {
        this.f18935a.add(drawable);
    }

    @Override // com.google.android.material.internal.AbstractC4864r
    /* renamed from: b */
    public void mo17583b(Drawable drawable) {
        this.f18935a.remove(drawable);
    }
}
