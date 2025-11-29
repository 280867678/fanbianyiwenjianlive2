package cd;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.p019v4.widget.ImageViewCompat;
import android.util.AttributeSet;
import android.widget.ImageView;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̖̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22674 {

    /* renamed from: ̗̖̗̗̖̗̗  reason: not valid java name and contains not printable characters */
    private C22553 f68616;

    /* renamed from: ̗̖̗̗̗̖̗  reason: not valid java name and contains not printable characters */
    private final ImageView f68617;

    /* renamed from: ̗̖̗̗̙̗̖  reason: not valid java name and contains not printable characters */
    private C22553 f68618;

    /* renamed from: ̗̗̖̖̙̖̗  reason: not valid java name and contains not printable characters */
    private C22553 f68619;

    public C22674(ImageView imageView) {
        this.f68617 = imageView;
    }

    /* renamed from: ̗ */
    public void m69225(AttributeSet attributeSet, int i) {
        int resourceId;
        C22558 r4 = C22558.m69313(this.f68617.getContext(), attributeSet, C22830.AppCompatImageView, i, 0);
        try {
            Drawable drawable = this.f68617.getDrawable();
            if (!(drawable != null || (resourceId = r4.getResourceId(C22830.AppCompatImageView_srcCompat, -1)) == -1 || (drawable = C22835.getDrawable(this.f68617.getContext(), resourceId)) == null)) {
                this.f68617.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C22702.m73088(drawable);
            }
            if (r4.hasValue(C22830.AppCompatImageView_tint)) {
                ImageViewCompat.setImageTintList(this.f68617, r4.getColorStateList(C22830.AppCompatImageView_tint));
            }
            if (r4.hasValue(C22830.AppCompatImageView_tintMode)) {
                ImageViewCompat.setImageTintMode(this.f68617, C22702.m69174(r4.getInt(C22830.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            r4.recycle();
        }
    }

    public void setImageResource(int i) {
        if (i != 0) {
            Drawable drawable = C22835.getDrawable(this.f68617.getContext(), i);
            if (drawable != null) {
                C22702.m73088(drawable);
            }
            this.f68617.setImageDrawable(drawable);
        } else {
            this.f68617.setImageDrawable(null);
        }
        m73020();
    }

    public boolean hasOverlappingRendering() {
        return Build.VERSION.SDK_INT < 21 || !(this.f68617.getBackground() instanceof RippleDrawable);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f68616 == null) {
            this.f68616 = new C22553();
        }
        C22553 r0 = this.f68616;
        r0.f68396 = colorStateList;
        r0.f68395 = true;
        m73020();
    }

    public ColorStateList getSupportImageTintList() {
        C22553 r0 = this.f68616;
        if (r0 != null) {
            return r0.f68396;
        }
        return null;
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f68616 == null) {
            this.f68616 = new C22553();
        }
        C22553 r0 = this.f68616;
        r0.mTintMode = mode;
        r0.f68394 = true;
        m73020();
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C22553 r0 = this.f68616;
        if (r0 != null) {
            return r0.mTintMode;
        }
        return null;
    }

    /* renamed from: ̗̖̖̗̙̙  reason: not valid java name and contains not printable characters */
    public void m73020() {
        Drawable drawable = this.f68617.getDrawable();
        if (drawable != null) {
            C22702.m73088(drawable);
        }
        if (drawable == null) {
            return;
        }
        if (!m73019() || !m69224(drawable)) {
            C22553 r1 = this.f68616;
            if (r1 != null) {
                C22666.m69243(drawable, r1, this.f68617.getDrawableState());
                return;
            }
            C22553 r12 = this.f68619;
            if (r12 != null) {
                C22666.m69243(drawable, r12, this.f68617.getDrawableState());
            }
        }
    }

    /* renamed from: ̖ */
    void m69226(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f68619 == null) {
                this.f68619 = new C22553();
            }
            C22553 r0 = this.f68619;
            r0.f68396 = colorStateList;
            r0.f68395 = true;
        } else {
            this.f68619 = null;
        }
        m73020();
    }

    /* renamed from: ̗̙̖̖̙̖  reason: not valid java name and contains not printable characters */
    private boolean m73019() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f68619 != null : i == 21;
    }

    /* renamed from: ̙̗ */
    private boolean m69224(@AbstractC22905 Drawable drawable) {
        if (this.f68618 == null) {
            this.f68618 = new C22553();
        }
        C22553 r0 = this.f68618;
        r0.clear();
        ColorStateList imageTintList = ImageViewCompat.getImageTintList(this.f68617);
        if (imageTintList != null) {
            r0.f68395 = true;
            r0.f68396 = imageTintList;
        }
        PorterDuff.Mode imageTintMode = ImageViewCompat.getImageTintMode(this.f68617);
        if (imageTintMode != null) {
            r0.f68394 = true;
            r0.mTintMode = imageTintMode;
        }
        if (!r0.f68395 && !r0.f68394) {
            return false;
        }
        C22666.m69243(drawable, r0, this.f68617.getDrawableState());
        return true;
    }
}
