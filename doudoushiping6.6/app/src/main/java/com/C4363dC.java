package com;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* compiled from: ۢۢۢۖۢۢۢۢۢۖۖۢۖۖۢۢۖۢۖۖۢۖۖۖۖۢۢۖۢۢ */
/* renamed from: com.dC */
/* loaded from: classes6.dex */
public final class C4363dC extends Drawable.ConstantState {

    /* renamed from: a */
    public final C5172gC f12801a;

    public C4363dC(C5172gC gCVar) {
        this.f12801a = gCVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new C4366dF(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new C4366dF(this);
    }
}
