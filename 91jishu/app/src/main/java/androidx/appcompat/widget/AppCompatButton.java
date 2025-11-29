package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.core.widget.AbstractC0500b;
import androidx.core.widget.AbstractC0510k;
import androidx.core.widget.C0507i;
import p006b.p007a.C0863a;
import p006b.p028g.p038l.AbstractC1148u;

/* loaded from: classes.dex */
public class AppCompatButton extends Button implements AbstractC1148u, AbstractC0500b, AbstractC0510k {

    /* renamed from: a */
    private final C0236e f763a;

    /* renamed from: b */
    private final C0259n f764b;

    public AppCompatButton(Context context) {
        this(context, null);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0863a.f4248r);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(C0235d0.m25758b(context), attributeSet, i);
        C0222b0.m25798a(this, getContext());
        C0236e c0236e = new C0236e(this);
        this.f763a = c0236e;
        c0236e.m25753e(attributeSet, i);
        C0259n c0259n = new C0259n(this);
        this.f764b = c0259n;
        c0259n.m25626m(attributeSet, i);
        c0259n.m25637b();
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0236e c0236e = this.f763a;
        if (c0236e != null) {
            c0236e.m25756b();
        }
        C0259n c0259n = this.f764b;
        if (c0259n != null) {
            c0259n.m25637b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC0500b.f2904E) {
            return super.getAutoSizeMaxTextSize();
        }
        C0259n c0259n = this.f764b;
        if (c0259n == null) {
            return -1;
        }
        return c0259n.m25634e();
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AbstractC0500b.f2904E) {
            return super.getAutoSizeMinTextSize();
        }
        C0259n c0259n = this.f764b;
        if (c0259n == null) {
            return -1;
        }
        return c0259n.m25633f();
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AbstractC0500b.f2904E) {
            return super.getAutoSizeStepGranularity();
        }
        C0259n c0259n = this.f764b;
        if (c0259n == null) {
            return -1;
        }
        return c0259n.m25632g();
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC0500b.f2904E) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0259n c0259n = this.f764b;
        return c0259n != null ? c0259n.m25631h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC0500b.f2904E) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0259n c0259n = this.f764b;
        if (c0259n == null) {
            return 0;
        }
        return c0259n.m25630i();
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public ColorStateList getSupportBackgroundTintList() {
        C0236e c0236e = this.f763a;
        if (c0236e != null) {
            return c0236e.m25755c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0236e c0236e = this.f763a;
        if (c0236e != null) {
            return c0236e.m25754d();
        }
        return null;
    }

    /* renamed from: getSupportCompoundDrawablesTintList */
    public ColorStateList m26008xbd5e68ea() {
        return this.f764b.m25629j();
    }

    /* renamed from: getSupportCompoundDrawablesTintMode */
    public PorterDuff.Mode m26007xbd5ef1ef() {
        return this.f764b.m25628k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C0259n c0259n = this.f764b;
        if (c0259n != null) {
            c0259n.m25624o(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C0259n c0259n = this.f764b;
        if (c0259n == null || AbstractC0500b.f2904E || !c0259n.m25627l()) {
            return;
        }
        this.f764b.m25636c();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (AbstractC0500b.f2904E) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C0259n c0259n = this.f764b;
        if (c0259n == null) {
            return;
        }
        c0259n.m25620s(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (AbstractC0500b.f2904E) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C0259n c0259n = this.f764b;
        if (c0259n == null) {
            return;
        }
        c0259n.m25619t(iArr, i);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (AbstractC0500b.f2904E) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C0259n c0259n = this.f764b;
        if (c0259n == null) {
            return;
        }
        c0259n.m25618u(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0236e c0236e = this.f763a;
        if (c0236e != null) {
            c0236e.m25752f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0236e c0236e = this.f763a;
        if (c0236e != null) {
            c0236e.m25751g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0507i.m24420s(this, callback));
    }

    public void setSupportAllCaps(boolean z) {
        C0259n c0259n = this.f764b;
        if (c0259n != null) {
            c0259n.m25621r(z);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0236e c0236e = this.f763a;
        if (c0236e != null) {
            c0236e.m25749i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0236e c0236e = this.f763a;
        if (c0236e != null) {
            c0236e.m25748j(mode);
        }
    }

    @Override // androidx.core.widget.AbstractC0510k
    /* renamed from: setSupportCompoundDrawablesTintList */
    public void mo24413x8f8765f6(ColorStateList colorStateList) {
        this.f764b.m25617v(colorStateList);
        this.f764b.m25637b();
    }

    @Override // androidx.core.widget.AbstractC0510k
    /* renamed from: setSupportCompoundDrawablesTintMode */
    public void mo24412x8f87eefb(PorterDuff.Mode mode) {
        this.f764b.m25616w(mode);
        this.f764b.m25637b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0259n c0259n = this.f764b;
        if (c0259n != null) {
            c0259n.m25622q(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (AbstractC0500b.f2904E) {
            super.setTextSize(i, f);
            return;
        }
        C0259n c0259n = this.f764b;
        if (c0259n == null) {
            return;
        }
        c0259n.m25613z(i, f);
    }
}
