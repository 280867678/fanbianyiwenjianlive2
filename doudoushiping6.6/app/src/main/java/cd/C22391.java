package cd;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC22935(24)
/* renamed from: cd.̖̖̙̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22391 extends Drawable.ConstantState {

    /* renamed from: ̖̙̖̗̙̗  reason: not valid java name and contains not printable characters */
    private final Drawable.ConstantState f68001;

    public C22391(Drawable.ConstantState constantState) {
        this.f68001 = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        C22369 r0 = new C22369();
        r0.f67949 = (VectorDrawable) this.f68001.newDrawable();
        return r0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        C22369 r0 = new C22369();
        r0.f67949 = (VectorDrawable) this.f68001.newDrawable(resources);
        return r0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C22369 r0 = new C22369();
        r0.f67949 = (VectorDrawable) this.f68001.newDrawable(resources, theme);
        return r0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        return this.f68001.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f68001.getChangingConfigurations();
    }
}
