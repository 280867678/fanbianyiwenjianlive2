package cd;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

@AbstractC22935(24)
/* renamed from: cd.̖̗̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22508 extends Drawable.ConstantState {

    /* renamed from: ̖̙̖̗̙̗  reason: not valid java name and contains not printable characters */
    private final Drawable.ConstantState f68336;

    public C22508(Drawable.ConstantState constantState) {
        this.f68336 = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        C22499 r0 = new C22499();
        r0.f67949 = this.f68336.newDrawable();
        r0.f67949.setCallback(r0.f68310);
        return r0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        C22499 r0 = new C22499();
        r0.f67949 = this.f68336.newDrawable(resources);
        r0.f67949.setCallback(r0.f68310);
        return r0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C22499 r0 = new C22499();
        r0.f67949 = this.f68336.newDrawable(resources, theme);
        r0.f67949.setCallback(r0.f68310);
        return r0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        return this.f68336.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f68336.getChangingConfigurations();
    }
}
