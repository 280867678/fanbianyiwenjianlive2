package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.widget.AbstractC0511l;
import p006b.p028g.p038l.AbstractC1148u;

/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView implements AbstractC1148u, AbstractC0511l {

    /* renamed from: a */
    private final C0236e f775a;

    /* renamed from: b */
    private final C0247i f776b;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(C0235d0.m25758b(context), attributeSet, i);
        C0222b0.m25798a(this, getContext());
        C0236e c0236e = new C0236e(this);
        this.f775a = c0236e;
        c0236e.m25753e(attributeSet, i);
        C0247i c0247i = new C0247i(this);
        this.f776b = c0247i;
        c0247i.m25679f(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0236e c0236e = this.f775a;
        if (c0236e != null) {
            c0236e.m25756b();
        }
        C0247i c0247i = this.f776b;
        if (c0247i != null) {
            c0247i.m25683b();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public ColorStateList getSupportBackgroundTintList() {
        C0236e c0236e = this.f775a;
        if (c0236e != null) {
            return c0236e.m25755c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0236e c0236e = this.f775a;
        if (c0236e != null) {
            return c0236e.m25754d();
        }
        return null;
    }

    @Override // androidx.core.widget.AbstractC0511l
    public ColorStateList getSupportImageTintList() {
        C0247i c0247i = this.f776b;
        if (c0247i != null) {
            return c0247i.m25682c();
        }
        return null;
    }

    @Override // androidx.core.widget.AbstractC0511l
    public PorterDuff.Mode getSupportImageTintMode() {
        C0247i c0247i = this.f776b;
        if (c0247i != null) {
            return c0247i.m25681d();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f776b.m25680e() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0236e c0236e = this.f775a;
        if (c0236e != null) {
            c0236e.m25752f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0236e c0236e = this.f775a;
        if (c0236e != null) {
            c0236e.m25751g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0247i c0247i = this.f776b;
        if (c0247i != null) {
            c0247i.m25683b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        C0247i c0247i = this.f776b;
        if (c0247i != null) {
            c0247i.m25683b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C0247i c0247i = this.f776b;
        if (c0247i != null) {
            c0247i.m25678g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0247i c0247i = this.f776b;
        if (c0247i != null) {
            c0247i.m25683b();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0236e c0236e = this.f775a;
        if (c0236e != null) {
            c0236e.m25749i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0236e c0236e = this.f775a;
        if (c0236e != null) {
            c0236e.m25748j(mode);
        }
    }

    @Override // androidx.core.widget.AbstractC0511l
    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0247i c0247i = this.f776b;
        if (c0247i != null) {
            c0247i.m25677h(colorStateList);
        }
    }

    @Override // androidx.core.widget.AbstractC0511l
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0247i c0247i = this.f776b;
        if (c0247i != null) {
            c0247i.m25676i(mode);
        }
    }
}
