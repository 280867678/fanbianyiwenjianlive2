package com.google.android.material.internal;

import android.graphics.drawable.Drawable;
import android.view.ViewGroupOverlay;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class ViewGroupOverlayApi18 implements ViewGroupOverlayImpl {

    /* renamed from: a */
    public final ViewGroupOverlay f23104a;

    @Override // com.google.android.material.internal.ViewOverlayImpl
    /* renamed from: a */
    public void mo20484a(@NonNull Drawable drawable) {
        this.f23104a.add(drawable);
    }

    @Override // com.google.android.material.internal.ViewOverlayImpl
    /* renamed from: b */
    public void mo20483b(@NonNull Drawable drawable) {
        this.f23104a.remove(drawable);
    }
}
