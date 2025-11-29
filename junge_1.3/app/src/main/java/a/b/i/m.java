package a.b.i;

import a.b.b;
import a.b.d.a.a;
import a.h.k.g;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public final ImageView f406a;

    /* renamed from: b  reason: collision with root package name */
    public v0 f407b;

    /* renamed from: c  reason: collision with root package name */
    public v0 f408c;

    public m(ImageView imageView) {
        this.f406a = imageView;
    }

    public void a() {
        ColorStateList colorStateList;
        Drawable drawable = this.f406a.getDrawable();
        if (drawable != null) {
            e0.b(drawable);
        }
        if (drawable != null) {
            int i = Build.VERSION.SDK_INT;
            boolean z = true;
            if (i <= 21 && i == 21) {
                if (this.f408c == null) {
                    this.f408c = new v0();
                }
                v0 v0Var = this.f408c;
                PorterDuff.Mode mode = null;
                v0Var.f464a = null;
                v0Var.f467d = false;
                v0Var.f465b = null;
                v0Var.f466c = false;
                ImageView imageView = this.f406a;
                if (i >= 21) {
                    colorStateList = imageView.getImageTintList();
                } else {
                    colorStateList = imageView instanceof g ? ((g) imageView).getSupportImageTintList() : null;
                }
                if (colorStateList != null) {
                    v0Var.f467d = true;
                    v0Var.f464a = colorStateList;
                }
                ImageView imageView2 = this.f406a;
                if (i >= 21) {
                    mode = imageView2.getImageTintMode();
                } else if (imageView2 instanceof g) {
                    mode = ((g) imageView2).getSupportImageTintMode();
                }
                if (mode != null) {
                    v0Var.f466c = true;
                    v0Var.f465b = mode;
                }
                if (v0Var.f467d || v0Var.f466c) {
                    j.f(drawable, v0Var, this.f406a.getDrawableState());
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
            }
            v0 v0Var2 = this.f407b;
            if (v0Var2 != null) {
                j.f(drawable, v0Var2, this.f406a.getDrawableState());
            }
        }
    }

    public boolean b() {
        return Build.VERSION.SDK_INT < 21 || !(this.f406a.getBackground() instanceof RippleDrawable);
    }

    public void c(AttributeSet attributeSet, int i) {
        Drawable drawable;
        Drawable drawable2;
        int l;
        int i2 = Build.VERSION.SDK_INT;
        x0 q = x0.q(this.f406a.getContext(), attributeSet, b.f14f, i, 0);
        try {
            Drawable drawable3 = this.f406a.getDrawable();
            if (!(drawable3 != null || (l = q.l(1, -1)) == -1 || (drawable3 = a.b(this.f406a.getContext(), l)) == null)) {
                this.f406a.setImageDrawable(drawable3);
            }
            if (drawable3 != null) {
                e0.b(drawable3);
            }
            if (q.o(2)) {
                ImageView imageView = this.f406a;
                ColorStateList c2 = q.c(2);
                if (i2 >= 21) {
                    imageView.setImageTintList(c2);
                    if (!(i2 != 21 || (drawable2 = imageView.getDrawable()) == null || imageView.getImageTintList() == null)) {
                        if (drawable2.isStateful()) {
                            drawable2.setState(imageView.getDrawableState());
                        }
                        imageView.setImageDrawable(drawable2);
                    }
                } else if (imageView instanceof g) {
                    ((g) imageView).setSupportImageTintList(c2);
                }
            }
            if (q.o(3)) {
                ImageView imageView2 = this.f406a;
                PorterDuff.Mode d2 = e0.d(q.j(3, -1), null);
                if (i2 >= 21) {
                    imageView2.setImageTintMode(d2);
                    if (!(i2 != 21 || (drawable = imageView2.getDrawable()) == null || imageView2.getImageTintList() == null)) {
                        if (drawable.isStateful()) {
                            drawable.setState(imageView2.getDrawableState());
                        }
                        imageView2.setImageDrawable(drawable);
                    }
                } else if (imageView2 instanceof g) {
                    ((g) imageView2).setSupportImageTintMode(d2);
                }
            }
            q.f490b.recycle();
        } catch (Throwable th) {
            q.f490b.recycle();
            throw th;
        }
    }

    public void d(int i) {
        if (i != 0) {
            Drawable b2 = a.b(this.f406a.getContext(), i);
            if (b2 != null) {
                e0.b(b2);
            }
            this.f406a.setImageDrawable(b2);
        } else {
            this.f406a.setImageDrawable(null);
        }
        a();
    }

    public void e(ColorStateList colorStateList) {
        if (this.f407b == null) {
            this.f407b = new v0();
        }
        v0 v0Var = this.f407b;
        v0Var.f464a = colorStateList;
        v0Var.f467d = true;
        a();
    }

    public void f(PorterDuff.Mode mode) {
        if (this.f407b == null) {
            this.f407b = new v0();
        }
        v0 v0Var = this.f407b;
        v0Var.f465b = mode;
        v0Var.f466c = true;
        a();
    }
}
