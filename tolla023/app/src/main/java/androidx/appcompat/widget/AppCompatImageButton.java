package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import androidx.core.widget.AbstractC0511l;
import p006b.p007a.C0871a;
import p006b.p028g.p038l.AbstractC1156u;

/* loaded from: classes.dex */
public class AppCompatImageButton extends ImageButton implements AbstractC1156u, AbstractC0511l {

    /* renamed from: a */
    private final C0236e f773a;

    /* renamed from: b */
    private final C0247i f774b;

    public AppCompatImageButton(Context context) {
        this(context, null);
    }

    public AppCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0871a.f4203D);
    }

    public AppCompatImageButton(Context context, AttributeSet attributeSet, int i) {
        super(C0235d0.m26793b(context), attributeSet, i);
        C0222b0.m26833a(this, getContext());
        C0236e c0236e = new C0236e(this);
        this.f773a = c0236e;
        c0236e.m26788e(attributeSet, i);
        C0247i c0247i = new C0247i(this);
        this.f774b = c0247i;
        c0247i.m26714f(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0236e c0236e = this.f773a;
        if (c0236e != null) {
            c0236e.m26791b();
        }
        C0247i c0247i = this.f774b;
        if (c0247i != null) {
            c0247i.m26718b();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public ColorStateList getSupportBackgroundTintList() {
        C0236e c0236e = this.f773a;
        if (c0236e != null) {
            return c0236e.m26790c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0236e c0236e = this.f773a;
        if (c0236e != null) {
            return c0236e.m26789d();
        }
        return null;
    }

    @Override // androidx.core.widget.AbstractC0511l
    public ColorStateList getSupportImageTintList() {
        C0247i c0247i = this.f774b;
        if (c0247i != null) {
            return c0247i.m26717c();
        }
        return null;
    }

    @Override // androidx.core.widget.AbstractC0511l
    public PorterDuff.Mode getSupportImageTintMode() {
        C0247i c0247i = this.f774b;
        if (c0247i != null) {
            return c0247i.m26716d();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f774b.m26715e() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0236e c0236e = this.f773a;
        if (c0236e != null) {
            c0236e.m26787f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0236e c0236e = this.f773a;
        if (c0236e != null) {
            c0236e.m26786g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0247i c0247i = this.f774b;
        if (c0247i != null) {
            c0247i.m26718b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        C0247i c0247i = this.f774b;
        if (c0247i != null) {
            c0247i.m26718b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.f774b.m26713g(i);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0247i c0247i = this.f774b;
        if (c0247i != null) {
            c0247i.m26718b();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0236e c0236e = this.f773a;
        if (c0236e != null) {
            c0236e.m26784i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0236e c0236e = this.f773a;
        if (c0236e != null) {
            c0236e.m26783j(mode);
        }
    }

    @Override // androidx.core.widget.AbstractC0511l
    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0247i c0247i = this.f774b;
        if (c0247i != null) {
            c0247i.m26712h(colorStateList);
        }
    }

    @Override // androidx.core.widget.AbstractC0511l
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0247i c0247i = this.f774b;
        if (c0247i != null) {
            c0247i.m26711i(mode);
        }
    }
}
