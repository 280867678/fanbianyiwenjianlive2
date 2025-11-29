package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class WrappedDrawableState extends Drawable.ConstantState {

    /* renamed from: a */
    public int f3331a;

    /* renamed from: b */
    public Drawable.ConstantState f3332b;

    /* renamed from: c */
    public ColorStateList f3333c;

    /* renamed from: d */
    public PorterDuff.Mode f3334d;

    public WrappedDrawableState(@Nullable WrappedDrawableState wrappedDrawableState) {
        this.f3333c = null;
        this.f3334d = WrappedDrawableApi14.f3323a;
        if (wrappedDrawableState != null) {
            this.f3331a = wrappedDrawableState.f3331a;
            this.f3332b = wrappedDrawableState.f3332b;
            this.f3333c = wrappedDrawableState.f3333c;
            this.f3334d = wrappedDrawableState.f3334d;
        }
    }

    /* renamed from: a */
    public boolean m39917a() {
        return this.f3332b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.f3331a;
        Drawable.ConstantState constantState = this.f3332b;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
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
}
