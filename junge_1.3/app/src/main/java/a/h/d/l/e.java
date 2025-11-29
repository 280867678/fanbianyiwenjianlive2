package a.h.d.l;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* loaded from: classes.dex */
public final class e extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    public int f816a;

    /* renamed from: b  reason: collision with root package name */
    public Drawable.ConstantState f817b;

    /* renamed from: c  reason: collision with root package name */
    public ColorStateList f818c;

    /* renamed from: d  reason: collision with root package name */
    public PorterDuff.Mode f819d;

    public e(e eVar) {
        this.f818c = null;
        this.f819d = c.h;
        if (eVar != null) {
            this.f816a = eVar.f816a;
            this.f817b = eVar.f817b;
            this.f818c = eVar.f818c;
            this.f819d = eVar.f819d;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.f816a;
        Drawable.ConstantState constantState = this.f817b;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return Build.VERSION.SDK_INT >= 21 ? new d(this, resources) : new c(this, resources);
    }
}
