package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.core.widget.AbstractC0509j;
import p006b.p007a.C0863a;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p038l.AbstractC1148u;

/* loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox implements AbstractC0509j, AbstractC1148u {

    /* renamed from: a */
    private final C0238f f765a;

    /* renamed from: b */
    private final C0236e f766b;

    /* renamed from: c */
    private final C0259n f767c;

    public AppCompatCheckBox(Context context) {
        this(context, null);
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0863a.f4249s);
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(C0235d0.m25758b(context), attributeSet, i);
        C0222b0.m25798a(this, getContext());
        C0238f c0238f = new C0238f(this);
        this.f765a = c0238f;
        c0238f.m25741e(attributeSet, i);
        C0236e c0236e = new C0236e(this);
        this.f766b = c0236e;
        c0236e.m25753e(attributeSet, i);
        C0259n c0259n = new C0259n(this);
        this.f767c = c0259n;
        c0259n.m25626m(attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            c0236e.m25756b();
        }
        C0259n c0259n = this.f767c;
        if (c0259n != null) {
            c0259n.m25637b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        C0238f c0238f = this.f765a;
        return c0238f != null ? c0238f.m25744b(compoundPaddingLeft) : compoundPaddingLeft;
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public ColorStateList getSupportBackgroundTintList() {
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            return c0236e.m25755c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            return c0236e.m25754d();
        }
        return null;
    }

    @Override // androidx.core.widget.AbstractC0509j
    public ColorStateList getSupportButtonTintList() {
        C0238f c0238f = this.f765a;
        if (c0238f != null) {
            return c0238f.m25743c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0238f c0238f = this.f765a;
        if (c0238f != null) {
            return c0238f.m25742d();
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            c0236e.m25752f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            c0236e.m25751g(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(C0873a.m22740d(getContext(), i));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0238f c0238f = this.f765a;
        if (c0238f != null) {
            c0238f.m25740f();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            c0236e.m25749i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            c0236e.m25748j(mode);
        }
    }

    @Override // androidx.core.widget.AbstractC0509j
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0238f c0238f = this.f765a;
        if (c0238f != null) {
            c0238f.m25739g(colorStateList);
        }
    }

    @Override // androidx.core.widget.AbstractC0509j
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0238f c0238f = this.f765a;
        if (c0238f != null) {
            c0238f.m25738h(mode);
        }
    }
}
