package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.a.a.a;
import androidx.core.view.ViewCompat;
import androidx.core.widget.e;

/* compiled from: AppCompatImageHelper.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class h {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImageView f256a;

    /* renamed from: b  reason: collision with root package name */
    private d0 f257b;

    /* renamed from: c  reason: collision with root package name */
    private d0 f258c;

    /* renamed from: d  reason: collision with root package name */
    private d0 f259d;

    public h(@NonNull ImageView imageView) {
        this.f256a = imageView;
    }

    private boolean e() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f257b != null : i == 21;
    }

    public void a(AttributeSet attributeSet, int i) {
        int g;
        f0 a2 = f0.a(this.f256a.getContext(), attributeSet, R.styleable.AppCompatImageView, i, 0);
        ImageView imageView = this.f256a;
        ViewCompat.a(imageView, imageView.getContext(), R.styleable.AppCompatImageView, attributeSet, a2.e(), i, 0);
        try {
            Drawable drawable = this.f256a.getDrawable();
            if (!(drawable != null || (g = a2.g(R.styleable.AppCompatImageView_srcCompat, -1)) == -1 || (drawable = a.c(this.f256a.getContext(), g)) == null)) {
                this.f256a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                p.b(drawable);
            }
            if (a2.j(R.styleable.AppCompatImageView_tint)) {
                e.a(this.f256a, a2.a(R.styleable.AppCompatImageView_tint));
            }
            if (a2.j(R.styleable.AppCompatImageView_tintMode)) {
                e.a(this.f256a, p.a(a2.d(R.styleable.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            a2.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ColorStateList colorStateList) {
        if (this.f258c == null) {
            this.f258c = new d0();
        }
        d0 d0Var = this.f258c;
        d0Var.f229a = colorStateList;
        d0Var.f232d = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PorterDuff.Mode c() {
        d0 d0Var = this.f258c;
        if (d0Var != null) {
            return d0Var.f230b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return Build.VERSION.SDK_INT < 21 || !(this.f256a.getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ColorStateList b() {
        d0 d0Var = this.f258c;
        if (d0Var != null) {
            return d0Var.f229a;
        }
        return null;
    }

    public void a(int i) {
        if (i != 0) {
            Drawable c2 = a.c(this.f256a.getContext(), i);
            if (c2 != null) {
                p.b(c2);
            }
            this.f256a.setImageDrawable(c2);
        } else {
            this.f256a.setImageDrawable(null);
        }
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(PorterDuff.Mode mode) {
        if (this.f258c == null) {
            this.f258c = new d0();
        }
        d0 d0Var = this.f258c;
        d0Var.f230b = mode;
        d0Var.f231c = true;
        a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        Drawable drawable = this.f256a.getDrawable();
        if (drawable != null) {
            p.b(drawable);
        }
        if (drawable == null) {
            return;
        }
        if (!e() || !a(drawable)) {
            d0 d0Var = this.f258c;
            if (d0Var != null) {
                f.a(drawable, d0Var, this.f256a.getDrawableState());
                return;
            }
            d0 d0Var2 = this.f257b;
            if (d0Var2 != null) {
                f.a(drawable, d0Var2, this.f256a.getDrawableState());
            }
        }
    }

    void a(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f257b == null) {
                this.f257b = new d0();
            }
            d0 d0Var = this.f257b;
            d0Var.f229a = colorStateList;
            d0Var.f232d = true;
        } else {
            this.f257b = null;
        }
        a();
    }

    private boolean a(@NonNull Drawable drawable) {
        if (this.f259d == null) {
            this.f259d = new d0();
        }
        d0 d0Var = this.f259d;
        d0Var.a();
        ColorStateList a2 = e.a(this.f256a);
        if (a2 != null) {
            d0Var.f232d = true;
            d0Var.f229a = a2;
        }
        PorterDuff.Mode b2 = e.b(this.f256a);
        if (b2 != null) {
            d0Var.f231c = true;
            d0Var.f230b = b2;
        }
        if (!d0Var.f232d && !d0Var.f231c) {
            return false;
        }
        f.a(drawable, d0Var, this.f256a.getDrawableState());
        return true;
    }
}
