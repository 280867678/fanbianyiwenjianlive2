package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.C0060R;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.d */
/* loaded from: classes.dex */
public class AppCompatBackgroundHelper {
    @NonNull

    /* renamed from: a */
    private final View f1564a;

    /* renamed from: d */
    private TintInfo f1567d;

    /* renamed from: e */
    private TintInfo f1568e;

    /* renamed from: f */
    private TintInfo f1569f;

    /* renamed from: c */
    private int f1566c = -1;

    /* renamed from: b */
    private final AppCompatDrawableManager f1565b = AppCompatDrawableManager.m42604b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatBackgroundHelper(@NonNull View view) {
        this.f1564a = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42626a(@Nullable AttributeSet attributeSet, int i) {
        TintTypedArray a = TintTypedArray.m42708a(this.f1564a.getContext(), attributeSet, C0060R.styleable.ViewBackgroundHelper, i, 0);
        View view = this.f1564a;
        ViewCompat.m39072a(view, view.getContext(), C0060R.styleable.ViewBackgroundHelper, attributeSet, a.m42719a(), i, 0);
        try {
            if (a.m42686j(C0060R.styleable.ViewBackgroundHelper_android_background)) {
                this.f1566c = a.m42689g(C0060R.styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList b = this.f1565b.m42603b(this.f1564a.getContext(), this.f1566c);
                if (b != null) {
                    m42624b(b);
                }
            }
            if (a.m42686j(C0060R.styleable.ViewBackgroundHelper_backgroundTint)) {
                ViewCompat.m39071a(this.f1564a, a.m42690g(C0060R.styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (a.m42686j(C0060R.styleable.ViewBackgroundHelper_backgroundTintMode)) {
                ViewCompat.m39069a(this.f1564a, DrawableUtils.m42434a(a.m42716a(C0060R.styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            a.m42694f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42630a(int i) {
        this.f1566c = i;
        AppCompatDrawableManager fVar = this.f1565b;
        m42624b(fVar != null ? fVar.m42603b(this.f1564a.getContext(), i) : null);
        m42622c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42627a(Drawable drawable) {
        this.f1566c = -1;
        m42624b((ColorStateList) null);
        m42622c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42629a(ColorStateList colorStateList) {
        if (this.f1568e == null) {
            this.f1568e = new TintInfo();
        }
        TintInfo adVar = this.f1568e;
        adVar.f1463a = colorStateList;
        adVar.f1466d = true;
        m42622c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ColorStateList m42631a() {
        TintInfo adVar = this.f1568e;
        if (adVar != null) {
            return adVar.f1463a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m42628a(PorterDuff.Mode mode) {
        if (this.f1568e == null) {
            this.f1568e = new TintInfo();
        }
        TintInfo adVar = this.f1568e;
        adVar.f1464b = mode;
        adVar.f1465c = true;
        m42622c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public PorterDuff.Mode m42625b() {
        TintInfo adVar = this.f1568e;
        if (adVar != null) {
            return adVar.f1464b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m42622c() {
        Drawable background = this.f1564a.getBackground();
        if (background == null) {
            return;
        }
        if (!m42621d() || !m42623b(background)) {
            TintInfo adVar = this.f1568e;
            if (adVar != null) {
                AppCompatDrawableManager.m42605a(background, adVar, this.f1564a.getDrawableState());
                return;
            }
            TintInfo adVar2 = this.f1567d;
            if (adVar2 != null) {
                AppCompatDrawableManager.m42605a(background, adVar2, this.f1564a.getDrawableState());
            }
        }
    }

    /* renamed from: b */
    void m42624b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1567d == null) {
                this.f1567d = new TintInfo();
            }
            TintInfo adVar = this.f1567d;
            adVar.f1463a = colorStateList;
            adVar.f1466d = true;
        } else {
            this.f1567d = null;
        }
        m42622c();
    }

    /* renamed from: d */
    private boolean m42621d() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1567d != null : i == 21;
    }

    /* renamed from: b */
    private boolean m42623b(@NonNull Drawable drawable) {
        if (this.f1569f == null) {
            this.f1569f = new TintInfo();
        }
        TintInfo adVar = this.f1569f;
        adVar.m42720a();
        ColorStateList aa = ViewCompat.m39041aa(this.f1564a);
        if (aa != null) {
            adVar.f1466d = true;
            adVar.f1463a = aa;
        }
        PorterDuff.Mode ab = ViewCompat.m39040ab(this.f1564a);
        if (ab != null) {
            adVar.f1465c = true;
            adVar.f1464b = ab;
        }
        if (!adVar.f1466d && !adVar.f1465c) {
            return false;
        }
        AppCompatDrawableManager.m42605a(drawable, adVar, this.f1564a.getDrawableState());
        return true;
    }
}
