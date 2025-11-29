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
import androidx.core.widget.ImageViewCompat;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.h */
/* loaded from: classes.dex */
public class AppCompatImageHelper {

    /* renamed from: a */
    private final ImageView f1593a;

    /* renamed from: b */
    private TintInfo f1594b;

    /* renamed from: c */
    private TintInfo f1595c;

    /* renamed from: d */
    private TintInfo f1596d;

    public AppCompatImageHelper(ImageView imageView) {
        this.f1593a = imageView;
    }

    /* renamed from: a */
    public void m37667a(AttributeSet attributeSet, int i) {
        int g;
        TintTypedArray a = TintTypedArray.m37787a(this.f1593a.getContext(), attributeSet, C0060R.styleable.AppCompatImageView, i, 0);
        try {
            Drawable drawable = this.f1593a.getDrawable();
            if (!(drawable != null || (g = a.m37769g(C0060R.styleable.AppCompatImageView_srcCompat, -1)) == -1 || (drawable = AppCompatResources.m38901b(this.f1593a.getContext(), g)) == null)) {
                this.f1593a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                DrawableUtils.m37512b(drawable);
            }
            if (a.m37766j(C0060R.styleable.AppCompatImageView_tint)) {
                ImageViewCompat.m34474a(this.f1593a, a.m37770g(C0060R.styleable.AppCompatImageView_tint));
            }
            if (a.m37766j(C0060R.styleable.AppCompatImageView_tintMode)) {
                ImageViewCompat.m34473a(this.f1593a, DrawableUtils.m37514a(a.m37795a(C0060R.styleable.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            a.m37776e();
        }
    }

    /* renamed from: a */
    public void m37671a(int i) {
        if (i != 0) {
            Drawable b = AppCompatResources.m38901b(this.f1593a.getContext(), i);
            if (b != null) {
                DrawableUtils.m37512b(b);
            }
            this.f1593a.setImageDrawable(b);
        } else {
            this.f1593a.setImageDrawable(null);
        }
        m37663d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m37672a() {
        return Build.VERSION.SDK_INT < 21 || !(this.f1593a.getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37670a(ColorStateList colorStateList) {
        if (this.f1595c == null) {
            this.f1595c = new TintInfo();
        }
        TintInfo adVar = this.f1595c;
        adVar.f1469a = colorStateList;
        adVar.f1472d = true;
        m37663d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ColorStateList m37666b() {
        TintInfo adVar = this.f1595c;
        if (adVar != null) {
            return adVar.f1469a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37669a(PorterDuff.Mode mode) {
        if (this.f1595c == null) {
            this.f1595c = new TintInfo();
        }
        TintInfo adVar = this.f1595c;
        adVar.f1470b = mode;
        adVar.f1471c = true;
        m37663d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public PorterDuff.Mode m37664c() {
        TintInfo adVar = this.f1595c;
        if (adVar != null) {
            return adVar.f1470b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m37663d() {
        Drawable drawable = this.f1593a.getDrawable();
        if (drawable != null) {
            DrawableUtils.m37512b(drawable);
        }
        if (drawable == null) {
            return;
        }
        if (!m37662e() || !m37668a(drawable)) {
            TintInfo adVar = this.f1595c;
            if (adVar != null) {
                AppCompatDrawableManager.m37684a(drawable, adVar, this.f1593a.getDrawableState());
                return;
            }
            TintInfo adVar2 = this.f1594b;
            if (adVar2 != null) {
                AppCompatDrawableManager.m37684a(drawable, adVar2, this.f1593a.getDrawableState());
            }
        }
    }

    /* renamed from: b */
    void m37665b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1594b == null) {
                this.f1594b = new TintInfo();
            }
            TintInfo adVar = this.f1594b;
            adVar.f1469a = colorStateList;
            adVar.f1472d = true;
        } else {
            this.f1594b = null;
        }
        m37663d();
    }

    /* renamed from: e */
    private boolean m37662e() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1594b != null : i == 21;
    }

    /* renamed from: a */
    private boolean m37668a(@NonNull Drawable drawable) {
        if (this.f1596d == null) {
            this.f1596d = new TintInfo();
        }
        TintInfo adVar = this.f1596d;
        adVar.m37799a();
        ColorStateList a = ImageViewCompat.m34475a(this.f1593a);
        if (a != null) {
            adVar.f1472d = true;
            adVar.f1469a = a;
        }
        PorterDuff.Mode b = ImageViewCompat.m34472b(this.f1593a);
        if (b != null) {
            adVar.f1471c = true;
            adVar.f1470b = b;
        }
        if (!adVar.f1472d && !adVar.f1471c) {
            return false;
        }
        AppCompatDrawableManager.m37684a(drawable, adVar, this.f1593a.getDrawableState());
        return true;
    }
}
