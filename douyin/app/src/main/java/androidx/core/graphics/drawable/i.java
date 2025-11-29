package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WrappedDrawableState.java */
/* loaded from: classes.dex */
public final class i extends Drawable.ConstantState {

    /* renamed from: a  reason: collision with root package name */
    int f898a;

    /* renamed from: b  reason: collision with root package name */
    Drawable.ConstantState f899b;

    /* renamed from: c  reason: collision with root package name */
    ColorStateList f900c;

    /* renamed from: d  reason: collision with root package name */
    PorterDuff.Mode f901d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(@Nullable i iVar) {
        this.f900c = null;
        this.f901d = g.u0;
        if (iVar != null) {
            this.f898a = iVar.f898a;
            this.f899b = iVar.f899b;
            this.f900c = iVar.f900c;
            this.f901d = iVar.f901d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.f899b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i = this.f898a;
        Drawable.ConstantState constantState = this.f899b;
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
            return new h(this, resources);
        }
        return new g(this, resources);
    }
}
