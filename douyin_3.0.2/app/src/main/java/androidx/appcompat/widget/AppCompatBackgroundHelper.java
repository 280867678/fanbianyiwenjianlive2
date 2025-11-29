package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.C0060R;
import androidx.core.view.ViewCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.d */
/* loaded from: classes.dex */
public class AppCompatBackgroundHelper {

    /* renamed from: a */
    private final View f1570a;

    /* renamed from: d */
    private TintInfo f1573d;

    /* renamed from: e */
    private TintInfo f1574e;

    /* renamed from: f */
    private TintInfo f1575f;

    /* renamed from: c */
    private int f1572c = -1;

    /* renamed from: b */
    private final AppCompatDrawableManager f1571b = AppCompatDrawableManager.m37683b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatBackgroundHelper(View view) {
        this.f1570a = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37706a(AttributeSet attributeSet, int i) {
        TintTypedArray a = TintTypedArray.m37787a(this.f1570a.getContext(), attributeSet, C0060R.styleable.ViewBackgroundHelper, i, 0);
        try {
            if (a.m37766j(C0060R.styleable.ViewBackgroundHelper_android_background)) {
                this.f1572c = a.m37769g(C0060R.styleable.ViewBackgroundHelper_android_background, -1);
                ColorStateList b = this.f1571b.m37682b(this.f1570a.getContext(), this.f1572c);
                if (b != null) {
                    m37704b(b);
                }
            }
            if (a.m37766j(C0060R.styleable.ViewBackgroundHelper_backgroundTint)) {
                ViewCompat.m35304a(this.f1570a, a.m37770g(C0060R.styleable.ViewBackgroundHelper_backgroundTint));
            }
            if (a.m37766j(C0060R.styleable.ViewBackgroundHelper_backgroundTintMode)) {
                ViewCompat.m35302a(this.f1570a, DrawableUtils.m37514a(a.m37795a(C0060R.styleable.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            a.m37776e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37710a(int i) {
        this.f1572c = i;
        AppCompatDrawableManager fVar = this.f1571b;
        m37704b(fVar != null ? fVar.m37682b(this.f1570a.getContext(), i) : null);
        m37702c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37707a(Drawable drawable) {
        this.f1572c = -1;
        m37704b((ColorStateList) null);
        m37702c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37709a(ColorStateList colorStateList) {
        if (this.f1574e == null) {
            this.f1574e = new TintInfo();
        }
        TintInfo adVar = this.f1574e;
        adVar.f1469a = colorStateList;
        adVar.f1472d = true;
        m37702c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ColorStateList m37711a() {
        TintInfo adVar = this.f1574e;
        if (adVar != null) {
            return adVar.f1469a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m37708a(PorterDuff.Mode mode) {
        if (this.f1574e == null) {
            this.f1574e = new TintInfo();
        }
        TintInfo adVar = this.f1574e;
        adVar.f1470b = mode;
        adVar.f1471c = true;
        m37702c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public PorterDuff.Mode m37705b() {
        TintInfo adVar = this.f1574e;
        if (adVar != null) {
            return adVar.f1470b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m37702c() {
        Drawable background = this.f1570a.getBackground();
        if (background == null) {
            return;
        }
        if (!m37701d() || !m37703b(background)) {
            TintInfo adVar = this.f1574e;
            if (adVar != null) {
                AppCompatDrawableManager.m37684a(background, adVar, this.f1570a.getDrawableState());
                return;
            }
            TintInfo adVar2 = this.f1573d;
            if (adVar2 != null) {
                AppCompatDrawableManager.m37684a(background, adVar2, this.f1570a.getDrawableState());
            }
        }
    }

    /* renamed from: b */
    void m37704b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1573d == null) {
                this.f1573d = new TintInfo();
            }
            TintInfo adVar = this.f1573d;
            adVar.f1469a = colorStateList;
            adVar.f1472d = true;
        } else {
            this.f1573d = null;
        }
        m37702c();
    }

    /* renamed from: d */
    private boolean m37701d() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1573d != null : i == 21;
    }

    /* renamed from: b */
    private boolean m37703b(@NonNull Drawable drawable) {
        if (this.f1575f == null) {
            this.f1575f = new TintInfo();
        }
        TintInfo adVar = this.f1575f;
        adVar.m37799a();
        ColorStateList Y = ViewCompat.m35325Y(this.f1570a);
        if (Y != null) {
            adVar.f1472d = true;
            adVar.f1469a = Y;
        }
        PorterDuff.Mode Z = ViewCompat.m35324Z(this.f1570a);
        if (Z != null) {
            adVar.f1471c = true;
            adVar.f1470b = Z;
        }
        if (!adVar.f1472d && !adVar.f1471c) {
            return false;
        }
        AppCompatDrawableManager.m37684a(drawable, adVar, this.f1570a.getDrawableState());
        return true;
    }
}
