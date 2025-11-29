package com.google.android.gms.internal.base;

import android.graphics.drawable.Drawable;

/* renamed from: com.google.android.gms.internal.base.i */
/* loaded from: classes.dex */
final class C3408i extends Drawable.ConstantState {

    /* renamed from: a */
    int f21918a;

    /* renamed from: b */
    int f21919b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3408i(C3408i iVar) {
        if (iVar != null) {
            this.f21918a = iVar.f21918a;
            this.f21919b = iVar.f21919b;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new C3404e(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f21918a;
    }
}
