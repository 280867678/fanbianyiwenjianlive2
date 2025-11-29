package com.google.android.gms.internal.base;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
final class i extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    int f6160a;

    /* renamed from: b  reason: collision with root package name */
    int f6161b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(i iVar) {
        if (iVar != null) {
            this.f6160a = iVar.f6160a;
            this.f6161b = iVar.f6161b;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f6160a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new e(this);
    }
}
