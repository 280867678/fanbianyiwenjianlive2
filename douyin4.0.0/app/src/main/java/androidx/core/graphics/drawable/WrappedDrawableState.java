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
    int f4802a;

    /* renamed from: b */
    Drawable.ConstantState f4803b;

    /* renamed from: c */
    ColorStateList f4804c;

    /* renamed from: d */
    PorterDuff.Mode f4805d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public WrappedDrawableState(@Nullable WrappedDrawableState iVar) {
        this.f4804c = null;
        this.f4805d = WrappedDrawableApi14.f4793a;
        if (iVar != null) {
            this.f4802a = iVar.f4802a;
            this.f4803b = iVar.f4803b;
            this.f4804c = iVar.f4804c;
            this.f4805d = iVar.f4805d;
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
        int i = this.f4802a;
        Drawable.ConstantState constantState = this.f4803b;
        return i | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m39442a() {
        return this.f4803b != null;
    }
}
