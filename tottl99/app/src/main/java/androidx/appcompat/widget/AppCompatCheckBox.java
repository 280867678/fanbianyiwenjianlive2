package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.core.widget.AbstractC0498j;
import p006b.p007a.C0845a;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p038l.AbstractC1130u;

/* loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox implements AbstractC0498j, AbstractC1130u {

    /* renamed from: a */
    private final C0227f f765a;

    /* renamed from: b */
    private final C0225e f766b;

    /* renamed from: c */
    private final C0248n f767c;

    public AppCompatCheckBox(Context context) {
        this(context, null);
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0845a.f4243s);
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(C0224d0.m1149b(context), attributeSet, i);
        C0211b0.m1097a(this, getContext());
        C0227f c0227f = new C0227f(this);
        this.f765a = c0227f;
        c0227f.mo1686e(attributeSet, i);
        C0225e c0225e = new C0225e(this);
        this.f766b = c0225e;
        c0225e.mo1675e(attributeSet, i);
        C0248n c0248n = new C0248n(this);
        this.f767c = c0248n;
        c0248n.mo1801m(attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0225e c0225e = this.f766b;
        if (c0225e != null) {
            c0225e.mo1672b();
        }
        C0248n c0248n = this.f767c;
        if (c0248n != null) {
            c0248n.mo1791b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        C0227f c0227f = this.f765a;
        return c0227f != null ? c0227f.mo1683b(compoundPaddingLeft) : compoundPaddingLeft;
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public ColorStateList getSupportBackgroundTintList() {
        C0225e c0225e = this.f766b;
        if (c0225e != null) {
            return c0225e.mo1673c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0225e c0225e = this.f766b;
        if (c0225e != null) {
            return c0225e.mo1674d();
        }
        return null;
    }

    @Override // androidx.core.widget.AbstractC0498j
    public ColorStateList getSupportButtonTintList() {
        C0227f c0227f = this.f765a;
        if (c0227f != null) {
            return c0227f.mo1684c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0227f c0227f = this.f765a;
        if (c0227f != null) {
            return c0227f.mo1685d();
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0225e c0225e = this.f766b;
        if (c0225e != null) {
            c0225e.mo1676f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0225e c0225e = this.f766b;
        if (c0225e != null) {
            c0225e.mo1677g(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(C0855a.m4860d(getContext(), i));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0227f c0227f = this.f765a;
        if (c0227f != null) {
            c0227f.mo1687f();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0225e c0225e = this.f766b;
        if (c0225e != null) {
            c0225e.mo1679i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0225e c0225e = this.f766b;
        if (c0225e != null) {
            c0225e.mo1680j(mode);
        }
    }

    @Override // androidx.core.widget.AbstractC0498j
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0227f c0227f = this.f765a;
        if (c0227f != null) {
            c0227f.mo1688g(colorStateList);
        }
    }

    @Override // androidx.core.widget.AbstractC0498j
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0227f c0227f = this.f765a;
        if (c0227f != null) {
            c0227f.mo1689h(mode);
        }
    }
}
