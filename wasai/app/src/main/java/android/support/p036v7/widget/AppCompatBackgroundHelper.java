package android.support.p036v7.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p025v4.view.ViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.util.AttributeSet;
import android.view.View;

/* renamed from: android.support.v7.widget.g */
/* loaded from: classes.dex */
class AppCompatBackgroundHelper {

    /* renamed from: a */
    private final View f4260a;

    /* renamed from: d */
    private TintInfo f4263d;

    /* renamed from: e */
    private TintInfo f4264e;

    /* renamed from: f */
    private TintInfo f4265f;

    /* renamed from: c */
    private int f4262c = -1;

    /* renamed from: b */
    private final AppCompatDrawableManager f4261b = AppCompatDrawableManager.m21780a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatBackgroundHelper(View view) {
        this.f4260a = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21794a(AttributeSet attributeSet, int i) {
        TintTypedArray a = TintTypedArray.m22005a(this.f4260a.getContext(), attributeSet, C0512a.C0522j.ViewBackgroundHelper, i, 0);
        try {
            if (a.m21994g(C0512a.C0522j.ViewBackgroundHelper_android_background)) {
                this.f4262c = a.m21993g(C0512a.C0522j.ViewBackgroundHelper_android_background, -1);
                ColorStateList b = this.f4261b.m21759b(this.f4260a.getContext(), this.f4262c);
                if (b != null) {
                    m21792b(b);
                }
            }
            if (a.m21994g(C0512a.C0522j.ViewBackgroundHelper_backgroundTint)) {
                ViewCompat.m23695a(this.f4260a, a.m21998e(C0512a.C0522j.ViewBackgroundHelper_backgroundTint));
            }
            if (a.m21994g(C0512a.C0522j.ViewBackgroundHelper_backgroundTintMode)) {
                ViewCompat.m23694a(this.f4260a, DrawableUtils.m22304a(a.m22010a(C0512a.C0522j.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            a.m22013a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21798a(int i) {
        this.f4262c = i;
        AppCompatDrawableManager lVar = this.f4261b;
        m21792b(lVar != null ? lVar.m21759b(this.f4260a.getContext(), i) : null);
        m21790c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21795a(Drawable drawable) {
        this.f4262c = -1;
        m21792b((ColorStateList) null);
        m21790c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21797a(ColorStateList colorStateList) {
        if (this.f4264e == null) {
            this.f4264e = new TintInfo();
        }
        TintInfo boVar = this.f4264e;
        boVar.f4126a = colorStateList;
        boVar.f4129d = true;
        m21790c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ColorStateList m21799a() {
        TintInfo boVar = this.f4264e;
        if (boVar != null) {
            return boVar.f4126a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21796a(PorterDuff.Mode mode) {
        if (this.f4264e == null) {
            this.f4264e = new TintInfo();
        }
        TintInfo boVar = this.f4264e;
        boVar.f4127b = mode;
        boVar.f4128c = true;
        m21790c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public PorterDuff.Mode m21793b() {
        TintInfo boVar = this.f4264e;
        if (boVar != null) {
            return boVar.f4127b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m21790c() {
        Drawable background = this.f4260a.getBackground();
        if (background == null) {
            return;
        }
        if (!m21789d() || !m21791b(background)) {
            TintInfo boVar = this.f4264e;
            if (boVar != null) {
                AppCompatDrawableManager.m21765a(background, boVar, this.f4260a.getDrawableState());
                return;
            }
            TintInfo boVar2 = this.f4263d;
            if (boVar2 != null) {
                AppCompatDrawableManager.m21765a(background, boVar2, this.f4260a.getDrawableState());
            }
        }
    }

    /* renamed from: b */
    void m21792b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f4263d == null) {
                this.f4263d = new TintInfo();
            }
            TintInfo boVar = this.f4263d;
            boVar.f4126a = colorStateList;
            boVar.f4129d = true;
        } else {
            this.f4263d = null;
        }
        m21790c();
    }

    /* renamed from: d */
    private boolean m21789d() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f4263d != null : i == 21;
    }

    /* renamed from: b */
    private boolean m21791b(Drawable drawable) {
        if (this.f4265f == null) {
            this.f4265f = new TintInfo();
        }
        TintInfo boVar = this.f4265f;
        boVar.m22014a();
        ColorStateList s = ViewCompat.m23655s(this.f4260a);
        if (s != null) {
            boVar.f4129d = true;
            boVar.f4126a = s;
        }
        PorterDuff.Mode t = ViewCompat.m23654t(this.f4260a);
        if (t != null) {
            boVar.f4128c = true;
            boVar.f4127b = t;
        }
        if (!boVar.f4129d && !boVar.f4128c) {
            return false;
        }
        AppCompatDrawableManager.m21765a(drawable, boVar, this.f4260a.getDrawableState());
        return true;
    }
}
