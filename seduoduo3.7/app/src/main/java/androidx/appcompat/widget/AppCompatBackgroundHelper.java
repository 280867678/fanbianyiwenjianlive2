package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0072R;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class AppCompatBackgroundHelper {
    @NonNull

    /* renamed from: a */
    public final View f942a;

    /* renamed from: d */
    public TintInfo f945d;

    /* renamed from: e */
    public TintInfo f946e;

    /* renamed from: f */
    public TintInfo f947f;

    /* renamed from: c */
    public int f944c = -1;

    /* renamed from: b */
    public final AppCompatDrawableManager f943b = AppCompatDrawableManager.m42055b();

    public AppCompatBackgroundHelper(@NonNull View view) {
        this.f942a = view;
    }

    /* renamed from: a */
    public void m42075a(@Nullable AttributeSet attributeSet, int i) {
        TintTypedArray a = TintTypedArray.m41679a(this.f942a.getContext(), attributeSet, C0072R.styleable.ViewBackgroundHelper, i, 0);
        View view = this.f942a;
        ViewCompat.m39649a(view, view.getContext(), C0072R.styleable.ViewBackgroundHelper, attributeSet, a.m41687a(), i, 0);
        try {
            if (a.m41666g(C0072R.styleable.ViewBackgroundHelper_android_background)) {
                this.f944c = a.m41665g(C0072R.styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList b = this.f943b.m42054b(this.f942a.getContext(), this.f944c);
                if (b != null) {
                    m42078a(b);
                }
            }
            if (a.m41666g(C0072R.styleable.ViewBackgroundHelper_backgroundTint)) {
                ViewCompat.m39648a(this.f942a, a.m41686a(C0072R.styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (a.m41666g(C0072R.styleable.ViewBackgroundHelper_backgroundTintMode)) {
                ViewCompat.m39646a(this.f942a, DrawableUtils.m41920a(a.m41671d(C0072R.styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            a.m41678b();
        }
    }

    /* renamed from: b */
    public void m42072b(Drawable drawable) {
        this.f944c = -1;
        m42078a((ColorStateList) null);
        m42080a();
    }

    /* renamed from: c */
    public PorterDuff.Mode m42071c() {
        TintInfo tintInfo = this.f946e;
        if (tintInfo != null) {
            return tintInfo.f1349b;
        }
        return null;
    }

    /* renamed from: d */
    public final boolean m42070d() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f945d != null : i == 21;
    }

    /* renamed from: b */
    public void m42073b(ColorStateList colorStateList) {
        if (this.f946e == null) {
            this.f946e = new TintInfo();
        }
        TintInfo tintInfo = this.f946e;
        tintInfo.f1348a = colorStateList;
        tintInfo.f1351d = true;
        m42080a();
    }

    /* renamed from: b */
    public ColorStateList m42074b() {
        TintInfo tintInfo = this.f946e;
        if (tintInfo != null) {
            return tintInfo.f1348a;
        }
        return null;
    }

    /* renamed from: a */
    public void m42079a(int i) {
        this.f944c = i;
        AppCompatDrawableManager appCompatDrawableManager = this.f943b;
        m42078a(appCompatDrawableManager != null ? appCompatDrawableManager.m42054b(this.f942a.getContext(), i) : null);
        m42080a();
    }

    /* renamed from: a */
    public void m42077a(PorterDuff.Mode mode) {
        if (this.f946e == null) {
            this.f946e = new TintInfo();
        }
        TintInfo tintInfo = this.f946e;
        tintInfo.f1349b = mode;
        tintInfo.f1350c = true;
        m42080a();
    }

    /* renamed from: a */
    public void m42080a() {
        Drawable background = this.f942a.getBackground();
        if (background == null) {
            return;
        }
        if (!m42070d() || !m42076a(background)) {
            TintInfo tintInfo = this.f946e;
            if (tintInfo != null) {
                AppCompatDrawableManager.m42056a(background, tintInfo, this.f942a.getDrawableState());
                return;
            }
            TintInfo tintInfo2 = this.f945d;
            if (tintInfo2 != null) {
                AppCompatDrawableManager.m42056a(background, tintInfo2, this.f942a.getDrawableState());
            }
        }
    }

    /* renamed from: a */
    public void m42078a(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f945d == null) {
                this.f945d = new TintInfo();
            }
            TintInfo tintInfo = this.f945d;
            tintInfo.f1348a = colorStateList;
            tintInfo.f1351d = true;
        } else {
            this.f945d = null;
        }
        m42080a();
    }

    /* renamed from: a */
    public final boolean m42076a(@NonNull Drawable drawable) {
        if (this.f947f == null) {
            this.f947f = new TintInfo();
        }
        TintInfo tintInfo = this.f947f;
        tintInfo.m41688a();
        ColorStateList i = ViewCompat.m39601i(this.f942a);
        if (i != null) {
            tintInfo.f1351d = true;
            tintInfo.f1348a = i;
        }
        PorterDuff.Mode j = ViewCompat.m39599j(this.f942a);
        if (j != null) {
            tintInfo.f1350c = true;
            tintInfo.f1349b = j;
        }
        if (!tintInfo.f1351d && !tintInfo.f1350c) {
            return false;
        }
        AppCompatDrawableManager.m42056a(drawable, tintInfo, this.f942a.getDrawableState());
        return true;
    }
}
