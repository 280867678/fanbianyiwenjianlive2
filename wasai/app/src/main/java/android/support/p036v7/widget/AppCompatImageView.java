package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.p025v4.view.TintableBackgroundView;
import android.support.p025v4.widget.TintableImageSourceView;
import android.util.AttributeSet;
import android.widget.ImageView;

/* renamed from: android.support.v7.widget.q */
/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView implements TintableBackgroundView, TintableImageSourceView {
    private final AppCompatBackgroundHelper mBackgroundTintHelper;
    private final AppCompatImageHelper mImageHelper;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m22016a(context), attributeSet, i);
        this.mBackgroundTintHelper = new AppCompatBackgroundHelper(this);
        this.mBackgroundTintHelper.m21794a(attributeSet, i);
        this.mImageHelper = new AppCompatImageHelper(this);
        this.mImageHelper.m21740a(attributeSet, i);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        AppCompatImageHelper pVar = this.mImageHelper;
        if (pVar != null) {
            pVar.m21744a(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        AppCompatImageHelper pVar = this.mImageHelper;
        if (pVar != null) {
            pVar.m21737d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        AppCompatImageHelper pVar = this.mImageHelper;
        if (pVar != null) {
            pVar.m21737d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        AppCompatImageHelper pVar = this.mImageHelper;
        if (pVar != null) {
            pVar.m21737d();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            gVar.m21798a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            gVar.m21795a(drawable);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            gVar.m21797a(colorStateList);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            return gVar.m21799a();
        }
        return null;
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            gVar.m21796a(mode);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            return gVar.m21793b();
        }
        return null;
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public void setSupportImageTintList(ColorStateList colorStateList) {
        AppCompatImageHelper pVar = this.mImageHelper;
        if (pVar != null) {
            pVar.m21743a(colorStateList);
        }
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public ColorStateList getSupportImageTintList() {
        AppCompatImageHelper pVar = this.mImageHelper;
        if (pVar != null) {
            return pVar.m21739b();
        }
        return null;
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        AppCompatImageHelper pVar = this.mImageHelper;
        if (pVar != null) {
            pVar.m21742a(mode);
        }
    }

    @Override // android.support.p025v4.widget.TintableImageSourceView
    public PorterDuff.Mode getSupportImageTintMode() {
        AppCompatImageHelper pVar = this.mImageHelper;
        if (pVar != null) {
            return pVar.m21738c();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            gVar.m21790c();
        }
        AppCompatImageHelper pVar = this.mImageHelper;
        if (pVar != null) {
            pVar.m21737d();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.mImageHelper.m21745a() && super.hasOverlappingRendering();
    }
}
