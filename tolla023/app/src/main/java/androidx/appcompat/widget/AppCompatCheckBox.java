package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.core.widget.AbstractC0509j;
import p006b.p007a.C0871a;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p038l.AbstractC1156u;

/* loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox implements AbstractC0509j, AbstractC1156u {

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
        this(context, attributeSet, C0871a.f4234s);
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i) {
        super(C0235d0.m26793b(context), attributeSet, i);
        C0222b0.m26833a(this, getContext());
        C0238f c0238f = new C0238f(this);
        this.f765a = c0238f;
        c0238f.m26776e(attributeSet, i);
        C0236e c0236e = new C0236e(this);
        this.f766b = c0236e;
        c0236e.m26788e(attributeSet, i);
        C0259n c0259n = new C0259n(this);
        this.f767c = c0259n;
        c0259n.m26661m(attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            c0236e.m26791b();
        }
        C0259n c0259n = this.f767c;
        if (c0259n != null) {
            c0259n.m26672b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        C0238f c0238f = this.f765a;
        return c0238f != null ? c0238f.m26779b(compoundPaddingLeft) : compoundPaddingLeft;
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public ColorStateList getSupportBackgroundTintList() {
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            return c0236e.m26790c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            return c0236e.m26789d();
        }
        return null;
    }

    @Override // androidx.core.widget.AbstractC0509j
    public ColorStateList getSupportButtonTintList() {
        C0238f c0238f = this.f765a;
        if (c0238f != null) {
            return c0238f.m26778c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0238f c0238f = this.f765a;
        if (c0238f != null) {
            return c0238f.m26777d();
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            c0236e.m26787f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            c0236e.m26786g(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(C0881a.m23785d(getContext(), i));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0238f c0238f = this.f765a;
        if (c0238f != null) {
            c0238f.m26775f();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            c0236e.m26784i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0236e c0236e = this.f766b;
        if (c0236e != null) {
            c0236e.m26783j(mode);
        }
    }

    @Override // androidx.core.widget.AbstractC0509j
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0238f c0238f = this.f765a;
        if (c0238f != null) {
            c0238f.m26774g(colorStateList);
        }
    }

    @Override // androidx.core.widget.AbstractC0509j
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0238f c0238f = this.f765a;
        if (c0238f != null) {
            c0238f.m26773h(mode);
        }
    }
}
