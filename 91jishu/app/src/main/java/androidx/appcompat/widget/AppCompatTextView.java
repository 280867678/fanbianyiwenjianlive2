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
import androidx.core.widget.AbstractC0500b;
import androidx.core.widget.AbstractC0510k;
import androidx.core.widget.C0507i;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p029d.C1022d;
import p006b.p028g.p036j.C1062c;
import p006b.p028g.p038l.AbstractC1148u;

/* loaded from: classes.dex */
public class AppCompatTextView extends TextView implements AbstractC1148u, AbstractC0510k, AbstractC0500b {

    /* renamed from: a */
    private final C0236e f814a;

    /* renamed from: b */
    private final C0259n f815b;

    /* renamed from: c */
    private final C0257m f816c;

    /* renamed from: d */
    private Future<C1062c> f817d;

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(C0235d0.m25758b(context), attributeSet, i);
        C0222b0.m25798a(this, getContext());
        C0236e c0236e = new C0236e(this);
        this.f814a = c0236e;
        c0236e.m25753e(attributeSet, i);
        C0259n c0259n = new C0259n(this);
        this.f815b = c0259n;
        c0259n.m25626m(attributeSet, i);
        c0259n.m25637b();
        this.f816c = new C0257m(this);
    }

    /* renamed from: c */
    private void m25987c() {
        Future<C1062c> future = this.f817d;
        if (future != null) {
            try {
                this.f817d = null;
                C0507i.m24423p(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            c0236e.m25756b();
        }
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m25637b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC0500b.f2904E) {
            return super.getAutoSizeMaxTextSize();
        }
        C0259n c0259n = this.f815b;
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
        C0259n c0259n = this.f815b;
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
        C0259n c0259n = this.f815b;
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
        C0259n c0259n = this.f815b;
        return c0259n != null ? c0259n.m25631h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AbstractC0500b.f2904E) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0259n c0259n = this.f815b;
        if (c0259n == null) {
            return 0;
        }
        return c0259n.m25630i();
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return C0507i.m24437b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return C0507i.m24436c(this);
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public ColorStateList getSupportBackgroundTintList() {
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            return c0236e.m25755c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            return c0236e.m25754d();
        }
        return null;
    }

    /* renamed from: getSupportCompoundDrawablesTintList */
    public ColorStateList m25986xbd5e68ea() {
        return this.f815b.m25629j();
    }

    /* renamed from: getSupportCompoundDrawablesTintMode */
    public PorterDuff.Mode m25985xbd5ef1ef() {
        return this.f815b.m25628k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m25987c();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0257m c0257m;
        return (Build.VERSION.SDK_INT >= 28 || (c0257m = this.f816c) == null) ? super.getTextClassifier() : c0257m.m25645a();
    }

    public C1062c.C1063a getTextMetricsParamsCompat() {
        return C0507i.m24432g(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0243h.m25698a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m25624o(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        m25987c();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C0259n c0259n = this.f815b;
        if (c0259n == null || AbstractC0500b.f2904E || !c0259n.m25627l()) {
            return;
        }
        this.f815b.m25636c();
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (AbstractC0500b.f2904E) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C0259n c0259n = this.f815b;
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
        C0259n c0259n = this.f815b;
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
        C0259n c0259n = this.f815b;
        if (c0259n == null) {
            return;
        }
        c0259n.m25618u(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            c0236e.m25752f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            c0236e.m25751g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m25623p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m25623p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable m22740d = i != 0 ? C0873a.m22740d(context, i) : null;
        Drawable m22740d2 = i2 != 0 ? C0873a.m22740d(context, i2) : null;
        Drawable m22740d3 = i3 != 0 ? C0873a.m22740d(context, i3) : null;
        if (i4 != 0) {
            drawable = C0873a.m22740d(context, i4);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(m22740d, m22740d2, m22740d3, drawable);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m25623p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m25623p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable m22740d = i != 0 ? C0873a.m22740d(context, i) : null;
        Drawable m22740d2 = i2 != 0 ? C0873a.m22740d(context, i2) : null;
        Drawable m22740d3 = i3 != 0 ? C0873a.m22740d(context, i3) : null;
        if (i4 != 0) {
            drawable = C0873a.m22740d(context, i4);
        }
        setCompoundDrawablesWithIntrinsicBounds(m22740d, m22740d2, m22740d3, drawable);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m25623p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m25623p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0507i.m24420s(this, callback));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i);
        } else {
            C0507i.m24426m(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i);
        } else {
            C0507i.m24425n(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        C0507i.m24424o(this, i);
    }

    public void setPrecomputedText(C1062c c1062c) {
        C0507i.m24423p(this, c1062c);
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            c0236e.m25749i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            c0236e.m25748j(mode);
        }
    }

    @Override // androidx.core.widget.AbstractC0510k
    /* renamed from: setSupportCompoundDrawablesTintList */
    public void mo24413x8f8765f6(ColorStateList colorStateList) {
        this.f815b.m25617v(colorStateList);
        this.f815b.m25637b();
    }

    @Override // androidx.core.widget.AbstractC0510k
    /* renamed from: setSupportCompoundDrawablesTintMode */
    public void mo24412x8f87eefb(PorterDuff.Mode mode) {
        this.f815b.m25616w(mode);
        this.f815b.m25637b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m25622q(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0257m c0257m;
        if (Build.VERSION.SDK_INT >= 28 || (c0257m = this.f816c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0257m.m25644b(textClassifier);
        }
    }

    public void setTextFuture(Future<C1062c> future) {
        this.f817d = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C1062c.C1063a c1063a) {
        C0507i.m24421r(this, c1063a);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (AbstractC0500b.f2904E) {
            super.setTextSize(i, f);
            return;
        }
        C0259n c0259n = this.f815b;
        if (c0259n == null) {
            return;
        }
        c0259n.m25613z(i, f);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        Typeface m22003a = (typeface == null || i <= 0) ? null : C1022d.m22003a(getContext(), typeface, i);
        if (m22003a != null) {
            typeface = m22003a;
        }
        super.setTypeface(typeface, i);
    }
}
