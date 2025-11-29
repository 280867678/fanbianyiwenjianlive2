package com.google.android.gms.internal.base;

import android.graphics.drawable.Drawable;

/* renamed from: com.google.android.gms.internal.base.i */
/* loaded from: classes.dex */
final class C3045i extends Drawable.ConstantState {

    /* renamed from: a */
    int f19892a;

    /* renamed from: b */
    int f19893b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3045i(C3045i iVar) {
        if (iVar != null) {
            this.f19892a = iVar.f19892a;
            this.f19893b = iVar.f19893b;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new C3041e(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f19892a;
    }
}
