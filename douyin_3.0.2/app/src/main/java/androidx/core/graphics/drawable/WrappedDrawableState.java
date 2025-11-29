package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.core.graphics.drawable.i */
/* loaded from: classes.dex */
public final class WrappedDrawableState extends Drawable.ConstantState {

    /* renamed from: a */
    int f3441a;

    /* renamed from: b */
    Drawable.ConstantState f3442b;

    /* renamed from: c */
    ColorStateList f3443c;

    /* renamed from: d */
    PorterDuff.Mode f3444d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WrappedDrawableState(@Nullable WrappedDrawableState iVar) {
        this.f3443c = null;
        this.f3444d = WrappedDrawableApi14.f3432a;
        if (iVar != null) {
            this.f3441a = iVar.f3441a;
            this.f3442b = iVar.f3442b;
            this.f3443c = iVar.f3443c;
            this.f3444d = iVar.f3444d;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    @NonNull
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    @NonNull
    public Drawable newDrawable(@Nullable Resources resources) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new WrappedDrawableApi21(this, resources);
        }
        return new WrappedDrawableApi14(this, resources);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.f3441a;
        Drawable.ConstantState constantState = this.f3442b;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m35643a() {
        return this.f3442b != null;
    }
}
