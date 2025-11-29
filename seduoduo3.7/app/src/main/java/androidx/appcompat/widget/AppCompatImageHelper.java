package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.C0072R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;

/* loaded from: classes.dex */
public class AppCompatImageHelper {
    @NonNull

    /* renamed from: a */
    public final ImageView f976a;

    /* renamed from: b */
    public TintInfo f977b;

    /* renamed from: c */
    public TintInfo f978c;

    /* renamed from: d */
    public TintInfo f979d;

    public AppCompatImageHelper(@NonNull ImageView imageView) {
        this.f976a = imageView;
    }

    /* renamed from: a */
    public void m42038a(AttributeSet attributeSet, int i) {
        int g;
        TintTypedArray a = TintTypedArray.m41679a(this.f976a.getContext(), attributeSet, C0072R.styleable.AppCompatImageView, i, 0);
        ImageView imageView = this.f976a;
        ViewCompat.m39649a(imageView, imageView.getContext(), C0072R.styleable.AppCompatImageView, attributeSet, a.m41687a(), i, 0);
        try {
            Drawable drawable = this.f976a.getDrawable();
            if (!(drawable != null || (g = a.m41665g(C0072R.styleable.AppCompatImageView_srcCompat, -1)) == -1 || (drawable = AppCompatResources.m42475c(this.f976a.getContext(), g)) == null)) {
                this.f976a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                DrawableUtils.m41918b(drawable);
            }
            if (a.m41666g(C0072R.styleable.AppCompatImageView_tint)) {
                ImageViewCompat.m39258a(this.f976a, a.m41686a(C0072R.styleable.AppCompatImageView_tint));
            }
            if (a.m41666g(C0072R.styleable.AppCompatImageView_tintMode)) {
                ImageViewCompat.m39257a(this.f976a, DrawableUtils.m41920a(a.m41671d(C0072R.styleable.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            a.m41678b();
        }
    }

    /* renamed from: b */
    public ColorStateList m42037b() {
        TintInfo tintInfo = this.f978c;
        if (tintInfo != null) {
            return tintInfo.f1348a;
        }
        return null;
    }

    /* renamed from: c */
    public PorterDuff.Mode m42036c() {
        TintInfo tintInfo = this.f978c;
        if (tintInfo != null) {
            return tintInfo.f1349b;
        }
        return null;
    }

    /* renamed from: d */
    public boolean m42035d() {
        return Build.VERSION.SDK_INT < 21 || !(this.f976a.getBackground() instanceof RippleDrawable);
    }

    /* renamed from: e */
    public final boolean m42034e() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f977b != null : i == 21;
    }

    /* renamed from: a */
    public void m42042a(int i) {
        if (i != 0) {
            Drawable c = AppCompatResources.m42475c(this.f976a.getContext(), i);
            if (c != null) {
                DrawableUtils.m41918b(c);
            }
            this.f976a.setImageDrawable(c);
        } else {
            this.f976a.setImageDrawable(null);
        }
        m42043a();
    }

    /* renamed from: a */
    public void m42041a(ColorStateList colorStateList) {
        if (this.f978c == null) {
            this.f978c = new TintInfo();
        }
        TintInfo tintInfo = this.f978c;
        tintInfo.f1348a = colorStateList;
        tintInfo.f1351d = true;
        m42043a();
    }

    /* renamed from: a */
    public void m42040a(PorterDuff.Mode mode) {
        if (this.f978c == null) {
            this.f978c = new TintInfo();
        }
        TintInfo tintInfo = this.f978c;
        tintInfo.f1349b = mode;
        tintInfo.f1350c = true;
        m42043a();
    }

    /* renamed from: a */
    public void m42043a() {
        Drawable drawable = this.f976a.getDrawable();
        if (drawable != null) {
            DrawableUtils.m41918b(drawable);
        }
        if (drawable == null) {
            return;
        }
        if (!m42034e() || !m42039a(drawable)) {
            TintInfo tintInfo = this.f978c;
            if (tintInfo != null) {
                AppCompatDrawableManager.m42056a(drawable, tintInfo, this.f976a.getDrawableState());
                return;
            }
            TintInfo tintInfo2 = this.f977b;
            if (tintInfo2 != null) {
                AppCompatDrawableManager.m42056a(drawable, tintInfo2, this.f976a.getDrawableState());
            }
        }
    }

    /* renamed from: a */
    public final boolean m42039a(@NonNull Drawable drawable) {
        if (this.f979d == null) {
            this.f979d = new TintInfo();
        }
        TintInfo tintInfo = this.f979d;
        tintInfo.m41688a();
        ColorStateList a = ImageViewCompat.m39259a(this.f976a);
        if (a != null) {
            tintInfo.f1351d = true;
            tintInfo.f1348a = a;
        }
        PorterDuff.Mode b = ImageViewCompat.m39256b(this.f976a);
        if (b != null) {
            tintInfo.f1350c = true;
            tintInfo.f1349b = b;
        }
        if (!tintInfo.f1351d && !tintInfo.f1350c) {
            return false;
        }
        AppCompatDrawableManager.m42056a(drawable, tintInfo, this.f976a.getDrawableState());
        return true;
    }
}
