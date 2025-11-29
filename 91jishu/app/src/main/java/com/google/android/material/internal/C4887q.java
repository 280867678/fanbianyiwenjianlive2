package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* renamed from: com.google.android.material.internal.q */
/* loaded from: classes.dex */
class C4887q implements AbstractC4888r {

    /* renamed from: a */
    private final ViewOverlay f18948a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4887q(View view) {
        this.f18948a = view.getOverlay();
    }

    @Override // com.google.android.material.internal.AbstractC4888r
    /* renamed from: a */
    public void mo9296a(Drawable drawable) {
        this.f18948a.add(drawable);
    }

    @Override // com.google.android.material.internal.AbstractC4888r
    /* renamed from: b */
    public void mo9295b(Drawable drawable) {
        this.f18948a.remove(drawable);
    }
}
