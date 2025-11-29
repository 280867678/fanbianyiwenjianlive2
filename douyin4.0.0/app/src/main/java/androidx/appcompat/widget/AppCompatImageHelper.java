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
import androidx.appcompat.C0060R;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.h */
/* loaded from: classes.dex */
public class AppCompatImageHelper {
    @NonNull

    /* renamed from: a */
    private final ImageView f1587a;

    /* renamed from: b */
    private TintInfo f1588b;

    /* renamed from: c */
    private TintInfo f1589c;

    /* renamed from: d */
    private TintInfo f1590d;

    public AppCompatImageHelper(@NonNull ImageView imageView) {
        this.f1587a = imageView;
    }

    /* renamed from: a */
    public void m42588a(AttributeSet attributeSet, int i) {
        int g;
        TintTypedArray a = TintTypedArray.m42708a(this.f1587a.getContext(), attributeSet, C0060R.styleable.AppCompatImageView, i, 0);
        ImageView imageView = this.f1587a;
        ViewCompat.m39072a(imageView, imageView.getContext(), C0060R.styleable.AppCompatImageView, attributeSet, a.m42719a(), i, 0);
        try {
            Drawable drawable = this.f1587a.getDrawable();
            if (!(drawable != null || (g = a.m42689g(C0060R.styleable.AppCompatImageView_srcCompat, -1)) == -1 || (drawable = AppCompatResources.m43834b(this.f1587a.getContext(), g)) == null)) {
                this.f1587a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                DrawableUtils.m42432b(drawable);
            }
            if (a.m42686j(C0060R.styleable.AppCompatImageView_tint)) {
                ImageViewCompat.m38178a(this.f1587a, a.m42690g(C0060R.styleable.AppCompatImageView_tint));
            }
            if (a.m42686j(C0060R.styleable.AppCompatImageView_tintMode)) {
                ImageViewCompat.m38177a(this.f1587a, DrawableUtils.m42434a(a.m42716a(C0060R.styleable.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            a.m42694f();
        }
    }

    /* renamed from: a */
    public void m42592a(int i) {
        if (i != 0) {
            Drawable b = AppCompatResources.m43834b(this.f1587a.getContext(), i);
            if (b != null) {
                DrawableUtils.m42432b(b);
            }
            this.f1587a.setImageDrawable(b);
        } else {
            this.f1587a.setImageDrawable(null);
        }
        m42584d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m42593a() {
        return Build.VERSION.SDK_INT < 21 || !(this.f1587a.getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42591a(ColorStateList colorStateList) {
        if (this.f1589c == null) {
            this.f1589c = new TintInfo();
        }
        TintInfo adVar = this.f1589c;
        adVar.f1463a = colorStateList;
        adVar.f1466d = true;
        m42584d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ColorStateList m42587b() {
        TintInfo adVar = this.f1589c;
        if (adVar != null) {
            return adVar.f1463a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42590a(PorterDuff.Mode mode) {
        if (this.f1589c == null) {
            this.f1589c = new TintInfo();
        }
        TintInfo adVar = this.f1589c;
        adVar.f1464b = mode;
        adVar.f1465c = true;
        m42584d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public PorterDuff.Mode m42585c() {
        TintInfo adVar = this.f1589c;
        if (adVar != null) {
            return adVar.f1464b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m42584d() {
        Drawable drawable = this.f1587a.getDrawable();
        if (drawable != null) {
            DrawableUtils.m42432b(drawable);
        }
        if (drawable == null) {
            return;
        }
        if (!m42583e() || !m42589a(drawable)) {
            TintInfo adVar = this.f1589c;
            if (adVar != null) {
                AppCompatDrawableManager.m42605a(drawable, adVar, this.f1587a.getDrawableState());
                return;
            }
            TintInfo adVar2 = this.f1588b;
            if (adVar2 != null) {
                AppCompatDrawableManager.m42605a(drawable, adVar2, this.f1587a.getDrawableState());
            }
        }
    }

    /* renamed from: b */
    void m42586b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1588b == null) {
                this.f1588b = new TintInfo();
            }
            TintInfo adVar = this.f1588b;
            adVar.f1463a = colorStateList;
            adVar.f1466d = true;
        } else {
            this.f1588b = null;
        }
        m42584d();
    }

    /* renamed from: e */
    private boolean m42583e() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1588b != null : i == 21;
    }

    /* renamed from: a */
    private boolean m42589a(@NonNull Drawable drawable) {
        if (this.f1590d == null) {
            this.f1590d = new TintInfo();
        }
        TintInfo adVar = this.f1590d;
        adVar.m42720a();
        ColorStateList a = ImageViewCompat.m38179a(this.f1587a);
        if (a != null) {
            adVar.f1466d = true;
            adVar.f1463a = a;
        }
        PorterDuff.Mode b = ImageViewCompat.m38176b(this.f1587a);
        if (b != null) {
            adVar.f1465c = true;
            adVar.f1464b = b;
        }
        if (!adVar.f1466d && !adVar.f1465c) {
            return false;
        }
        AppCompatDrawableManager.m42605a(drawable, adVar, this.f1587a.getDrawableState());
        return true;
    }
}
