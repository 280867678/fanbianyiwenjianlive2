package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.widget.AbstractC0500l;
import p006b.p028g.p038l.AbstractC1130u;

/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView implements AbstractC1130u, AbstractC0500l {

    /* renamed from: a */
    private final C0225e f775a;

    /* renamed from: b */
    private final C0236i f776b;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(C0224d0.m1149b(context), attributeSet, i);
        C0211b0.m1097a(this, getContext());
        C0225e c0225e = new C0225e(this);
        this.f775a = c0225e;
        c0225e.mo1675e(attributeSet, i);
        C0236i c0236i = new C0236i(this);
        this.f776b = c0236i;
        c0236i.mo1763f(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0225e c0225e = this.f775a;
        if (c0225e != null) {
            c0225e.mo1672b();
        }
        C0236i c0236i = this.f776b;
        if (c0236i != null) {
            c0236i.mo1759b();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public ColorStateList getSupportBackgroundTintList() {
        C0225e c0225e = this.f775a;
        if (c0225e != null) {
            return c0225e.mo1673c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0225e c0225e = this.f775a;
        if (c0225e != null) {
            return c0225e.mo1674d();
        }
        return null;
    }

    @Override // androidx.core.widget.AbstractC0500l
    public ColorStateList getSupportImageTintList() {
        C0236i c0236i = this.f776b;
        if (c0236i != null) {
            return c0236i.mo1760c();
        }
        return null;
    }

    @Override // androidx.core.widget.AbstractC0500l
    public PorterDuff.Mode getSupportImageTintMode() {
        C0236i c0236i = this.f776b;
        if (c0236i != null) {
            return c0236i.mo1761d();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f776b.mo1762e() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0225e c0225e = this.f775a;
        if (c0225e != null) {
            c0225e.mo1676f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0225e c0225e = this.f775a;
        if (c0225e != null) {
            c0225e.mo1677g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0236i c0236i = this.f776b;
        if (c0236i != null) {
            c0236i.mo1759b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        C0236i c0236i = this.f776b;
        if (c0236i != null) {
            c0236i.mo1759b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C0236i c0236i = this.f776b;
        if (c0236i != null) {
            c0236i.mo1764g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0236i c0236i = this.f776b;
        if (c0236i != null) {
            c0236i.mo1759b();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0225e c0225e = this.f775a;
        if (c0225e != null) {
            c0225e.mo1679i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0225e c0225e = this.f775a;
        if (c0225e != null) {
            c0225e.mo1680j(mode);
        }
    }

    @Override // androidx.core.widget.AbstractC0500l
    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0236i c0236i = this.f776b;
        if (c0236i != null) {
            c0236i.mo1765h(colorStateList);
        }
    }

    @Override // androidx.core.widget.AbstractC0500l
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0236i c0236i = this.f776b;
        if (c0236i != null) {
            c0236i.mo1766i(mode);
        }
    }
}
