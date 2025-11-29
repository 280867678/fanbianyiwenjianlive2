package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.p025v4.view.TintableBackgroundView;
import android.support.p025v4.widget.TintableImageSourceView;
import android.support.p036v7.p037a.C0512a;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* renamed from: android.support.v7.widget.o */
/* loaded from: classes.dex */
public class AppCompatImageButton extends ImageButton implements TintableBackgroundView, TintableImageSourceView {

    /* renamed from: a */
    private final AppCompatBackgroundHelper f4294a;

    /* renamed from: b */
    private final AppCompatImageHelper f4295b;

    public AppCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0512a.C0513a.imageButtonStyle);
    }

    public AppCompatImageButton(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m22016a(context), attributeSet, i);
        this.f4294a = new AppCompatBackgroundHelper(this);
        this.f4294a.m21794a(attributeSet, i);
        this.f4295b = new AppCompatImageHelper(this);
        this.f4295b.m21740a(attributeSet, i);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.f4295b.m21744a(i);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        AppCompatImageHelper pVar = this.f4295b;
        if (pVar != null) {
            pVar.m21737d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        AppCompatImageHelper pVar = this.f4295b;
        if (pVar != null) {
            pVar.m21737d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        AppCompatImageHelper pVar = this.f4295b;
        if (pVar != null) {
            pVar.m21737d();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper gVar = this.f4294a;
        if (gVar != null) {
            gVar.m21798a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper gVar = this.f4294a;
        if (gVar != null) {
            gVar.m21795a(drawable);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper gVar = this.f4294a;
        if (gVar != null) {
            gVar.m21797a(colorStateList);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper gVar = this.f4294a;
        if (gVar != null) {
            return gVar.m21799a();
        }
        return null;
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper gVar = this.f4294a;
        if (gVar != null) {
            gVar.m21796a(mode);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper gVar = this.f4294a;
        if (gVar != null) {
            return gVar.m21793b();
        }
        return null;
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public void setSupportImageTintList(ColorStateList colorStateList) {
        AppCompatImageHelper pVar = this.f4295b;
        if (pVar != null) {
            pVar.m21743a(colorStateList);
        }
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public ColorStateList getSupportImageTintList() {
        AppCompatImageHelper pVar = this.f4295b;
        if (pVar != null) {
            return pVar.m21739b();
        }
        return null;
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        AppCompatImageHelper pVar = this.f4295b;
        if (pVar != null) {
            pVar.m21742a(mode);
        }
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public PorterDuff.Mode getSupportImageTintMode() {
        AppCompatImageHelper pVar = this.f4295b;
        if (pVar != null) {
            return pVar.m21738c();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper gVar = this.f4294a;
        if (gVar != null) {
            gVar.m21790c();
        }
        AppCompatImageHelper pVar = this.f4295b;
        if (pVar != null) {
            pVar.m21737d();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f4295b.m21745a() && super.hasOverlappingRendering();
    }
}
