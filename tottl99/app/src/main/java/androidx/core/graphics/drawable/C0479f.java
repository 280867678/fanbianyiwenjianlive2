package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.core.graphics.drawable.f */
/* loaded from: classes.dex */
public final class C0479f extends Drawable.ConstantState {

    /* renamed from: a */
    int f2833a;

    /* renamed from: b */
    Drawable.ConstantState f2834b;

    /* renamed from: c */
    ColorStateList f2835c;

    /* renamed from: d */
    PorterDuff.Mode f2836d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0479f(C0479f c0479f) {
        this.f2835c = null;
        this.f2836d = C0477d.f2825a;
        if (c0479f != null) {
            this.f2833a = c0479f.f2833a;
            this.f2834b = c0479f.f2834b;
            this.f2835c = c0479f.f2835c;
            this.f2836d = c0479f.f2836d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo2749a() {
        return this.f2834b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.f2833a;
        Drawable.ConstantState constantState = this.f2834b;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return Build.VERSION.SDK_INT >= 21 ? new C0478e(this, resources) : new C0477d(this, resources);
    }
}
