package cd;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: cd.̗̖̗̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22740 {
    private final View mView;

    /* renamed from: ̗̖̗̗̙̗̖  reason: not valid java name and contains not printable characters */
    private C22553 f68837;

    /* renamed from: ̗̖̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    private int f68838 = -1;

    /* renamed from: ̗̗̖̖̖̙̙  reason: not valid java name and contains not printable characters */
    private final C22666 f68839 = C22666.m73003();

    /* renamed from: ̗̗̖̖̙̙̗  reason: not valid java name and contains not printable characters */
    private C22553 f68840;

    /* renamed from: ̗̗̙̖̖̙̗  reason: not valid java name and contains not printable characters */
    private C22553 f68841;

    public C22740(View view) {
        this.mView = view;
    }

    /* renamed from: ̗ */
    public void m69134(AttributeSet attributeSet, int i) {
        C22558 r4 = C22558.m69313(this.mView.getContext(), attributeSet, C22830.ViewBackgroundHelper, i, 0);
        try {
            if (r4.hasValue(C22830.ViewBackgroundHelper_android_background)) {
                this.f68838 = r4.getResourceId(C22830.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateList = this.f68839.m73005(this.mView.getContext(), this.f68838);
                if (colorStateList != null) {
                    m69135(colorStateList);
                }
            }
            if (r4.hasValue(C22830.ViewBackgroundHelper_backgroundTint)) {
                ViewCompat.setBackgroundTintList(this.mView, r4.getColorStateList(C22830.ViewBackgroundHelper_backgroundTint));
            }
            if (r4.hasValue(C22830.ViewBackgroundHelper_backgroundTintMode)) {
                ViewCompat.setBackgroundTintMode(this.mView, C22702.m69174(r4.getInt(C22830.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            r4.recycle();
        }
    }

    /* renamed from: ̙̗̙̖  reason: not valid java name and contains not printable characters */
    public void m73141(int i) {
        this.f68838 = i;
        C22666 r0 = this.f68839;
        m69135(r0 != null ? r0.m73005(this.mView.getContext(), i) : null);
        m73140();
    }

    /* renamed from: ̙̙ */
    public void m69132(Drawable drawable) {
        this.f68838 = -1;
        m69135(null);
        m73140();
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (this.f68841 == null) {
            this.f68841 = new C22553();
        }
        C22553 r0 = this.f68841;
        r0.f68396 = colorStateList;
        r0.f68395 = true;
        m73140();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C22553 r0 = this.f68841;
        if (r0 != null) {
            return r0.f68396;
        }
        return null;
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f68841 == null) {
            this.f68841 = new C22553();
        }
        C22553 r0 = this.f68841;
        r0.mTintMode = mode;
        r0.f68394 = true;
        m73140();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C22553 r0 = this.f68841;
        if (r0 != null) {
            return r0.mTintMode;
        }
        return null;
    }

    /* renamed from: ̗̖̙̙̗̖  reason: not valid java name and contains not printable characters */
    public void m73140() {
        Drawable background = this.mView.getBackground();
        if (background == null) {
            return;
        }
        if (!m73139() || !m69133(background)) {
            C22553 r1 = this.f68841;
            if (r1 != null) {
                C22666.m69243(background, r1, this.mView.getDrawableState());
                return;
            }
            C22553 r12 = this.f68840;
            if (r12 != null) {
                C22666.m69243(background, r12, this.mView.getDrawableState());
            }
        }
    }

    /* renamed from: ̗ */
    void m69135(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f68840 == null) {
                this.f68840 = new C22553();
            }
            C22553 r0 = this.f68840;
            r0.f68396 = colorStateList;
            r0.f68395 = true;
        } else {
            this.f68840 = null;
        }
        m73140();
    }

    /* renamed from: ̗̙̖̖̙̖  reason: not valid java name and contains not printable characters */
    private boolean m73139() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f68840 != null : i == 21;
    }

    /* renamed from: ̙̗ */
    private boolean m69133(@AbstractC22905 Drawable drawable) {
        if (this.f68837 == null) {
            this.f68837 = new C22553();
        }
        C22553 r0 = this.f68837;
        r0.clear();
        ColorStateList backgroundTintList = ViewCompat.getBackgroundTintList(this.mView);
        if (backgroundTintList != null) {
            r0.f68395 = true;
            r0.f68396 = backgroundTintList;
        }
        PorterDuff.Mode backgroundTintMode = ViewCompat.getBackgroundTintMode(this.mView);
        if (backgroundTintMode != null) {
            r0.f68394 = true;
            r0.mTintMode = backgroundTintMode;
        }
        if (!r0.f68395 && !r0.f68394) {
            return false;
        }
        C22666.m69243(drawable, r0, this.mView.getDrawableState());
        return true;
    }
}
