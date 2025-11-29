package android.support.p036v7.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.support.p025v4.widget.ImageViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.util.AttributeSet;
import android.widget.ImageView;

/* renamed from: android.support.v7.widget.p */
/* loaded from: classes.dex */
public class AppCompatImageHelper {

    /* renamed from: a */
    private final ImageView f4296a;

    /* renamed from: b */
    private TintInfo f4297b;

    /* renamed from: c */
    private TintInfo f4298c;

    /* renamed from: d */
    private TintInfo f4299d;

    public AppCompatImageHelper(ImageView imageView) {
        this.f4296a = imageView;
    }

    /* renamed from: a */
    public void m21740a(AttributeSet attributeSet, int i) {
        int g;
        TintTypedArray a = TintTypedArray.m22005a(this.f4296a.getContext(), attributeSet, C0512a.C0522j.AppCompatImageView, i, 0);
        try {
            Drawable drawable = this.f4296a.getDrawable();
            if (!(drawable != null || (g = a.m21993g(C0512a.C0522j.AppCompatImageView_srcCompat, -1)) == -1 || (drawable = AppCompatResources.m23187b(this.f4296a.getContext(), g)) == null)) {
                this.f4296a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                DrawableUtils.m22303a(drawable);
            }
            if (a.m21994g(C0512a.C0522j.AppCompatImageView_tint)) {
                ImageViewCompat.m23479a(this.f4296a, a.m21998e(C0512a.C0522j.AppCompatImageView_tint));
            }
            if (a.m21994g(C0512a.C0522j.AppCompatImageView_tintMode)) {
                ImageViewCompat.m23478a(this.f4296a, DrawableUtils.m22304a(a.m22010a(C0512a.C0522j.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            a.m22013a();
        }
    }

    /* renamed from: a */
    public void m21744a(int i) {
        if (i != 0) {
            Drawable b = AppCompatResources.m23187b(this.f4296a.getContext(), i);
            if (b != null) {
                DrawableUtils.m22303a(b);
            }
            this.f4296a.setImageDrawable(b);
        } else {
            this.f4296a.setImageDrawable(null);
        }
        m21737d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m21745a() {
        return Build.VERSION.SDK_INT < 21 || !(this.f4296a.getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21743a(ColorStateList colorStateList) {
        if (this.f4298c == null) {
            this.f4298c = new TintInfo();
        }
        TintInfo boVar = this.f4298c;
        boVar.f4126a = colorStateList;
        boVar.f4129d = true;
        m21737d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ColorStateList m21739b() {
        TintInfo boVar = this.f4298c;
        if (boVar != null) {
            return boVar.f4126a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21742a(PorterDuff.Mode mode) {
        if (this.f4298c == null) {
            this.f4298c = new TintInfo();
        }
        TintInfo boVar = this.f4298c;
        boVar.f4127b = mode;
        boVar.f4128c = true;
        m21737d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public PorterDuff.Mode m21738c() {
        TintInfo boVar = this.f4298c;
        if (boVar != null) {
            return boVar.f4127b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m21737d() {
        Drawable drawable = this.f4296a.getDrawable();
        if (drawable != null) {
            DrawableUtils.m22303a(drawable);
        }
        if (drawable == null) {
            return;
        }
        if (!m21736e() || !m21741a(drawable)) {
            TintInfo boVar = this.f4298c;
            if (boVar != null) {
                AppCompatDrawableManager.m21765a(drawable, boVar, this.f4296a.getDrawableState());
                return;
            }
            TintInfo boVar2 = this.f4297b;
            if (boVar2 != null) {
                AppCompatDrawableManager.m21765a(drawable, boVar2, this.f4296a.getDrawableState());
            }
        }
    }

    /* renamed from: e */
    private boolean m21736e() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f4297b != null : i == 21;
    }

    /* renamed from: a */
    private boolean m21741a(Drawable drawable) {
        if (this.f4299d == null) {
            this.f4299d = new TintInfo();
        }
        TintInfo boVar = this.f4299d;
        boVar.m22014a();
        ColorStateList a = ImageViewCompat.m23480a(this.f4296a);
        if (a != null) {
            boVar.f4129d = true;
            boVar.f4126a = a;
        }
        PorterDuff.Mode b = ImageViewCompat.m23477b(this.f4296a);
        if (b != null) {
            boVar.f4128c = true;
            boVar.f4127b = b;
        }
        if (!boVar.f4129d && !boVar.f4128c) {
            return false;
        }
        AppCompatDrawableManager.m21765a(drawable, boVar, this.f4296a.getDrawableState());
        return true;
    }
}
