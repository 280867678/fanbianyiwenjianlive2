package a.b.i;

import a.h.j.l;
import a.h.k.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class n extends ImageView implements l, g {

    /* renamed from: b  reason: collision with root package name */
    public final e f409b;

    /* renamed from: c  reason: collision with root package name */
    public final m f410c;

    public n(Context context, AttributeSet attributeSet, int i) {
        super(u0.a(context), attributeSet, i);
        e eVar = new e(this);
        this.f409b = eVar;
        eVar.d(attributeSet, i);
        m mVar = new m(this);
        this.f410c = mVar;
        mVar.c(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f409b;
        if (eVar != null) {
            eVar.a();
        }
        m mVar = this.f410c;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // a.h.j.l
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f409b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // a.h.j.l
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f409b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // a.h.k.g
    public ColorStateList getSupportImageTintList() {
        v0 v0Var;
        m mVar = this.f410c;
        if (mVar == null || (v0Var = mVar.f407b) == null) {
            return null;
        }
        return v0Var.f464a;
    }

    @Override // a.h.k.g
    public PorterDuff.Mode getSupportImageTintMode() {
        v0 v0Var;
        m mVar = this.f410c;
        if (mVar == null || (v0Var = mVar.f407b) == null) {
            return null;
        }
        return v0Var.f465b;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f410c.b() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f409b;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f409b;
        if (eVar != null) {
            eVar.f(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m mVar = this.f410c;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m mVar = this.f410c;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        m mVar = this.f410c;
        if (mVar != null) {
            mVar.d(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m mVar = this.f410c;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f409b;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f409b;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // a.h.k.g
    public void setSupportImageTintList(ColorStateList colorStateList) {
        m mVar = this.f410c;
        if (mVar != null) {
            mVar.e(colorStateList);
        }
    }

    @Override // a.h.k.g
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        m mVar = this.f410c;
        if (mVar != null) {
            mVar.f(mode);
        }
    }
}
