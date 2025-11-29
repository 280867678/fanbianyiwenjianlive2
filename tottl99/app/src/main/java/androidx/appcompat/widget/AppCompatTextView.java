package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.widget.AbstractC0489b;
import androidx.core.widget.AbstractC0499k;
import androidx.core.widget.C0496i;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p029d.C1004d;
import p006b.p028g.p036j.C1044c;
import p006b.p028g.p038l.AbstractC1130u;

/* loaded from: classes.dex */
public class AppCompatTextView extends TextView implements AbstractC1130u, AbstractC0499k, AbstractC0489b {

    /* renamed from: a */
    private final C0225e f814a;

    /* renamed from: b */
    private final C0248n f815b;

    /* renamed from: c */
    private final C0246m f816c;

    /* renamed from: d */
    private Future<C1044c> f817d;

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(C0224d0.m1149b(context), attributeSet, i);
        C0211b0.m1097a(this, getContext());
        C0225e c0225e = new C0225e(this);
        this.f814a = c0225e;
        c0225e.mo1675e(attributeSet, i);
        C0248n c0248n = new C0248n(this);
        this.f815b = c0248n;
        c0248n.mo1801m(attributeSet, i);
        c0248n.mo1791b();
        this.f816c = new C0246m(this);
    }

    /* renamed from: c */
    private void m892c() {
        Future<C1044c> future = this.f817d;
        if (future != null) {
            try {
                this.f817d = null;
                C0496i.m2707p(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0225e c0225e = this.f814a;
        if (c0225e != null) {
            c0225e.mo1672b();
        }
        C0248n c0248n = this.f815b;
        if (c0248n != null) {
            c0248n.mo1791b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC0489b.f2904E) {
            return super.getAutoSizeMaxTextSize();
        }
        C0248n c0248n = this.f815b;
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
        C0248n c0248n = this.f815b;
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
        C0248n c0248n = this.f815b;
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
        C0248n c0248n = this.f815b;
        return c0248n != null ? c0248n.mo1796h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC0489b.f2904E) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0248n c0248n = this.f815b;
        if (c0248n == null) {
            return 0;
        }
        return c0248n.mo1797i();
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return C0496i.m2693b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return C0496i.m2694c(this);
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public ColorStateList getSupportBackgroundTintList() {
        C0225e c0225e = this.f814a;
        if (c0225e != null) {
            return c0225e.mo1673c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0225e c0225e = this.f814a;
        if (c0225e != null) {
            return c0225e.mo1674d();
        }
        return null;
    }

    /* renamed from: getSupportCompoundDrawablesTintList */
    public ColorStateList m33020xbd5e68ea() {
        return this.f815b.mo1798j();
    }

    /* renamed from: getSupportCompoundDrawablesTintMode */
    public PorterDuff.Mode m33019xbd5ef1ef() {
        return this.f815b.mo1799k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m892c();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0246m c0246m;
        return (Build.VERSION.SDK_INT >= 28 || (c0246m = this.f816c) == null) ? super.getTextClassifier() : c0246m.mo1789a();
    }

    public C1044c.C1045a getTextMetricsParamsCompat() {
        return C0496i.m2698g(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0232h.m1214a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C0248n c0248n = this.f815b;
        if (c0248n != null) {
            c0248n.mo1803o(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        m892c();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C0248n c0248n = this.f815b;
        if (c0248n == null || AbstractC0489b.f2904E || !c0248n.mo1800l()) {
            return;
        }
        this.f815b.mo1792c();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (AbstractC0489b.f2904E) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C0248n c0248n = this.f815b;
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
        C0248n c0248n = this.f815b;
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
        C0248n c0248n = this.f815b;
        if (c0248n == null) {
            return;
        }
        c0248n.mo1809u(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0225e c0225e = this.f814a;
        if (c0225e != null) {
            c0225e.mo1676f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0225e c0225e = this.f814a;
        if (c0225e != null) {
            c0225e.mo1677g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0248n c0248n = this.f815b;
        if (c0248n != null) {
            c0248n.mo1804p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0248n c0248n = this.f815b;
        if (c0248n != null) {
            c0248n.mo1804p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable m4860d = i != 0 ? C0855a.m4860d(context, i) : null;
        Drawable m4860d2 = i2 != 0 ? C0855a.m4860d(context, i2) : null;
        Drawable m4860d3 = i3 != 0 ? C0855a.m4860d(context, i3) : null;
        if (i4 != 0) {
            drawable = C0855a.m4860d(context, i4);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(m4860d, m4860d2, m4860d3, drawable);
        C0248n c0248n = this.f815b;
        if (c0248n != null) {
            c0248n.mo1804p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0248n c0248n = this.f815b;
        if (c0248n != null) {
            c0248n.mo1804p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable m4860d = i != 0 ? C0855a.m4860d(context, i) : null;
        Drawable m4860d2 = i2 != 0 ? C0855a.m4860d(context, i2) : null;
        Drawable m4860d3 = i3 != 0 ? C0855a.m4860d(context, i3) : null;
        if (i4 != 0) {
            drawable = C0855a.m4860d(context, i4);
        }
        setCompoundDrawablesWithIntrinsicBounds(m4860d, m4860d2, m4860d3, drawable);
        C0248n c0248n = this.f815b;
        if (c0248n != null) {
            c0248n.mo1804p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0248n c0248n = this.f815b;
        if (c0248n != null) {
            c0248n.mo1804p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0496i.m2710s(this, callback));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i);
        } else {
            C0496i.m2704m(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i);
        } else {
            C0496i.m2705n(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        C0496i.m2706o(this, i);
    }

    public void setPrecomputedText(C1044c c1044c) {
        C0496i.m2707p(this, c1044c);
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0225e c0225e = this.f814a;
        if (c0225e != null) {
            c0225e.mo1679i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0225e c0225e = this.f814a;
        if (c0225e != null) {
            c0225e.mo1680j(mode);
        }
    }

    @Override // androidx.core.widget.AbstractC0499k
    /* renamed from: setSupportCompoundDrawablesTintList */
    public void mo33011x8f8765f6(ColorStateList colorStateList) {
        this.f815b.mo1810v(colorStateList);
        this.f815b.mo1791b();
    }

    @Override // androidx.core.widget.AbstractC0499k
    /* renamed from: setSupportCompoundDrawablesTintMode */
    public void mo33010x8f87eefb(PorterDuff.Mode mode) {
        this.f815b.mo1811w(mode);
        this.f815b.mo1791b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0248n c0248n = this.f815b;
        if (c0248n != null) {
            c0248n.mo1805q(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0246m c0246m;
        if (Build.VERSION.SDK_INT >= 28 || (c0246m = this.f816c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0246m.mo1790b(textClassifier);
        }
    }

    public void setTextFuture(Future<C1044c> future) {
        this.f817d = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C1044c.C1045a c1045a) {
        C0496i.m2709r(this, c1045a);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (AbstractC0489b.f2904E) {
            super.setTextSize(i, f);
            return;
        }
        C0248n c0248n = this.f815b;
        if (c0248n == null) {
            return;
        }
        c0248n.mo1812z(i, f);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        Typeface m5782a = (typeface == null || i <= 0) ? null : C1004d.m5782a(getContext(), typeface, i);
        if (m5782a != null) {
            typeface = m5782a;
        }
        super.setTypeface(typeface, i);
    }
}
