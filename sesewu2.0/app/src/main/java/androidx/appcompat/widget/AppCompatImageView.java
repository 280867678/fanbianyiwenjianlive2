package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import tencent.p488p.AppCompatBackgroundHelper;
import tencent.p488p.AppCompatImageHelper;
import tencent.p488p.ThemeUtils;
import tencent.p488p.TintContextWrapper;
import tencent.p488p.TintInfo;

/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView {

    /* renamed from: a */
    public final AppCompatBackgroundHelper f261a;

    /* renamed from: b */
    public final AppCompatImageHelper f262b;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper eVar = this.f261a;
        if (eVar != null) {
            eVar.m5213a();
        }
        AppCompatImageHelper hVar = this.f262b;
        if (hVar != null) {
            hVar.m5182a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper eVar = this.f261a;
        if (eVar != null) {
            return eVar.m5212b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper eVar = this.f261a;
        if (eVar != null) {
            return eVar.m5211c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        TintInfo i0Var;
        AppCompatImageHelper hVar = this.f262b;
        if (hVar == null || (i0Var = hVar.f16719b) == null) {
            return null;
        }
        return i0Var.f16722a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        TintInfo i0Var;
        AppCompatImageHelper hVar = this.f262b;
        if (hVar == null || (i0Var = hVar.f16719b) == null) {
            return null;
        }
        return i0Var.f16723b;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return ((this.f262b.f16718a.getBackground() instanceof RippleDrawable) ^ true) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper eVar = this.f261a;
        if (eVar != null) {
            eVar.m5209e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper eVar = this.f261a;
        if (eVar != null) {
            eVar.m5208f(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        AppCompatImageHelper hVar = this.f262b;
        if (hVar != null) {
            hVar.m5182a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        AppCompatImageHelper hVar = this.f262b;
        if (hVar != null) {
            hVar.m5182a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        AppCompatImageHelper hVar = this.f262b;
        if (hVar != null) {
            hVar.m5180c(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        AppCompatImageHelper hVar = this.f262b;
        if (hVar != null) {
            hVar.m5182a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper eVar = this.f261a;
        if (eVar != null) {
            eVar.m5206h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper eVar = this.f261a;
        if (eVar != null) {
            eVar.m5205i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        AppCompatImageHelper hVar = this.f262b;
        if (hVar != null) {
            hVar.m5179d(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        AppCompatImageHelper hVar = this.f262b;
        if (hVar != null) {
            hVar.m5178e(mode);
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintContextWrapper.m5177a(context);
        ThemeUtils.m5197a(this, getContext());
        AppCompatBackgroundHelper eVar = new AppCompatBackgroundHelper(this);
        this.f261a = eVar;
        eVar.m5210d(attributeSet, i);
        AppCompatImageHelper hVar = new AppCompatImageHelper(this);
        this.f262b = hVar;
        hVar.m5181b(attributeSet, i);
    }
}
