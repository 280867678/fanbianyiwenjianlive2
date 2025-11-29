package android.support.p036v7.widget;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.widget.CompoundButtonCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* renamed from: android.support.v7.widget.k */
/* loaded from: classes.dex */
class AppCompatCompoundButtonHelper {

    /* renamed from: a */
    private final CompoundButton f4271a;

    /* renamed from: b */
    private ColorStateList f4272b = null;

    /* renamed from: c */
    private PorterDuff.Mode f4273c = null;

    /* renamed from: d */
    private boolean f4274d = false;

    /* renamed from: e */
    private boolean f4275e = false;

    /* renamed from: f */
    private boolean f4276f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AppCompatCompoundButtonHelper(CompoundButton compoundButton) {
        this.f4271a = compoundButton;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21784a(AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray obtainStyledAttributes = this.f4271a.getContext().obtainStyledAttributes(attributeSet, C0512a.C0522j.CompoundButton, i, 0);
        try {
            if (obtainStyledAttributes.hasValue(C0512a.C0522j.CompoundButton_android_button) && (resourceId = obtainStyledAttributes.getResourceId(C0512a.C0522j.CompoundButton_android_button, 0)) != 0) {
                this.f4271a.setButtonDrawable(AppCompatResources.m23187b(this.f4271a.getContext(), resourceId));
            }
            if (obtainStyledAttributes.hasValue(C0512a.C0522j.CompoundButton_buttonTint)) {
                CompoundButtonCompat.m23543a(this.f4271a, obtainStyledAttributes.getColorStateList(C0512a.C0522j.CompoundButton_buttonTint));
            }
            if (obtainStyledAttributes.hasValue(C0512a.C0522j.CompoundButton_buttonTintMode)) {
                CompoundButtonCompat.m23542a(this.f4271a, DrawableUtils.m22304a(obtainStyledAttributes.getInt(C0512a.C0522j.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21786a(ColorStateList colorStateList) {
        this.f4272b = colorStateList;
        this.f4274d = true;
        m21781d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ColorStateList m21788a() {
        return this.f4272b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21785a(PorterDuff.Mode mode) {
        this.f4273c = mode;
        this.f4275e = true;
        m21781d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public PorterDuff.Mode m21783b() {
        return this.f4273c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m21782c() {
        if (this.f4276f) {
            this.f4276f = false;
            return;
        }
        this.f4276f = true;
        m21781d();
    }

    /* renamed from: d */
    void m21781d() {
        Drawable a = CompoundButtonCompat.m23544a(this.f4271a);
        if (a == null) {
            return;
        }
        if (this.f4274d || this.f4275e) {
            Drawable mutate = DrawableCompat.m24188g(a).mutate();
            if (this.f4274d) {
                DrawableCompat.m24199a(mutate, this.f4272b);
            }
            if (this.f4275e) {
                DrawableCompat.m24196a(mutate, this.f4273c);
            }
            if (mutate.isStateful()) {
                mutate.setState(this.f4271a.getDrawableState());
            }
            this.f4271a.setButtonDrawable(mutate);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m21787a(int i) {
        Drawable a;
        return (Build.VERSION.SDK_INT >= 17 || (a = CompoundButtonCompat.m23544a(this.f4271a)) == null) ? i : i + a.getIntrinsicWidth();
    }
}
