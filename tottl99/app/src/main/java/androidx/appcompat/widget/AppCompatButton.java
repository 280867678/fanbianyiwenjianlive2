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
import androidx.core.widget.AbstractC0489b;
import androidx.core.widget.AbstractC0499k;
import androidx.core.widget.C0496i;
import p006b.p007a.C0845a;
import p006b.p028g.p038l.AbstractC1130u;

/* loaded from: classes.dex */
public class AppCompatButton extends Button implements AbstractC1130u, AbstractC0489b, AbstractC0499k {

    /* renamed from: a */
    private final C0225e f763a;

    /* renamed from: b */
    private final C0248n f764b;

    public AppCompatButton(Context context) {
        this(context, null);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0845a.f4242r);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(C0224d0.m1149b(context), attributeSet, i);
        C0211b0.m1097a(this, getContext());
        C0225e c0225e = new C0225e(this);
        this.f763a = c0225e;
        c0225e.mo1675e(attributeSet, i);
        C0248n c0248n = new C0248n(this);
        this.f764b = c0248n;
        c0248n.mo1801m(attributeSet, i);
        c0248n.mo1791b();
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0225e c0225e = this.f763a;
        if (c0225e != null) {
            c0225e.mo1672b();
        }
        C0248n c0248n = this.f764b;
        if (c0248n != null) {
            c0248n.mo1791b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC0489b.f2904E) {
            return super.getAutoSizeMaxTextSize();
        }
        C0248n c0248n = this.f764b;
        if (c0248n == null) {
            return -1;
        }
        return c0248n.mo1793e();
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AbstractC0489b.f2904E) {
            return super.getAutoSizeMinTextSize();
        }
        C0248n c0248n = this.f764b;
        if (c0248n == null) {
            return -1;
        }
        return c0248n.mo1794f();
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AbstractC0489b.f2904E) {
            return super.getAutoSizeStepGranularity();
        }
        C0248n c0248n = this.f764b;
        if (c0248n == null) {
            return -1;
        }
        return c0248n.mo1795g();
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC0489b.f2904E) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0248n c0248n = this.f764b;
        return c0248n != null ? c0248n.mo1796h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC0489b.f2904E) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0248n c0248n = this.f764b;
        if (c0248n == null) {
            return 0;
        }
        return c0248n.mo1797i();
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public ColorStateList getSupportBackgroundTintList() {
        C0225e c0225e = this.f763a;
        if (c0225e != null) {
            return c0225e.mo1673c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0225e c0225e = this.f763a;
        if (c0225e != null) {
            return c0225e.mo1674d();
        }
        return null;
    }

    /* renamed from: getSupportCompoundDrawablesTintList */
    public ColorStateList m33022xbd5e68ea() {
        return this.f764b.mo1798j();
    }

    /* renamed from: getSupportCompoundDrawablesTintMode */
    public PorterDuff.Mode m33021xbd5ef1ef() {
        return this.f764b.mo1799k();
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
        C0248n c0248n = this.f764b;
        if (c0248n != null) {
            c0248n.mo1803o(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C0248n c0248n = this.f764b;
        if (c0248n == null || AbstractC0489b.f2904E || !c0248n.mo1800l()) {
            return;
        }
        this.f764b.mo1792c();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (AbstractC0489b.f2904E) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C0248n c0248n = this.f764b;
        if (c0248n == null) {
            return;
        }
        c0248n.mo1807s(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (AbstractC0489b.f2904E) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C0248n c0248n = this.f764b;
        if (c0248n == null) {
            return;
        }
        c0248n.mo1808t(iArr, i);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (AbstractC0489b.f2904E) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C0248n c0248n = this.f764b;
        if (c0248n == null) {
            return;
        }
        c0248n.mo1809u(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0225e c0225e = this.f763a;
        if (c0225e != null) {
            c0225e.mo1676f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0225e c0225e = this.f763a;
        if (c0225e != null) {
            c0225e.mo1677g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0496i.m2710s(this, callback));
    }

    public void setSupportAllCaps(boolean z) {
        C0248n c0248n = this.f764b;
        if (c0248n != null) {
            c0248n.mo1806r(z);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0225e c0225e = this.f763a;
        if (c0225e != null) {
            c0225e.mo1679i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0225e c0225e = this.f763a;
        if (c0225e != null) {
            c0225e.mo1680j(mode);
        }
    }

    @Override // androidx.core.widget.AbstractC0499k
    /* renamed from: setSupportCompoundDrawablesTintList */
    public void mo33011x8f8765f6(ColorStateList colorStateList) {
        this.f764b.mo1810v(colorStateList);
        this.f764b.mo1791b();
    }

    @Override // androidx.core.widget.AbstractC0499k
    /* renamed from: setSupportCompoundDrawablesTintMode */
    public void mo33010x8f87eefb(PorterDuff.Mode mode) {
        this.f764b.mo1811w(mode);
        this.f764b.mo1791b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0248n c0248n = this.f764b;
        if (c0248n != null) {
            c0248n.mo1805q(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (AbstractC0489b.f2904E) {
            super.setTextSize(i, f);
            return;
        }
        C0248n c0248n = this.f764b;
        if (c0248n == null) {
            return;
        }
        c0248n.mo1812z(i, f);
    }
}
