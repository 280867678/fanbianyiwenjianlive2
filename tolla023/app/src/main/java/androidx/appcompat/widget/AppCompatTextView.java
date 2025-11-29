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
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p029d.C1030d;
import p006b.p028g.p036j.C1070c;
import p006b.p028g.p038l.AbstractC1156u;

/* loaded from: classes.dex */
public class AppCompatTextView extends TextView implements AbstractC1156u, AbstractC0510k, AbstractC0500b {

    /* renamed from: a */
    private final C0236e f814a;

    /* renamed from: b */
    private final C0259n f815b;

    /* renamed from: c */
    private final C0257m f816c;

    /* renamed from: d */
    private Future<C1070c> f817d;

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(C0235d0.m26793b(context), attributeSet, i);
        C0222b0.m26833a(this, getContext());
        C0236e c0236e = new C0236e(this);
        this.f814a = c0236e;
        c0236e.m26788e(attributeSet, i);
        C0259n c0259n = new C0259n(this);
        this.f815b = c0259n;
        c0259n.m26661m(attributeSet, i);
        c0259n.m26672b();
        this.f816c = new C0257m(this);
    }

    /* renamed from: c */
    private void m27022c() {
        Future<C1070c> future = this.f817d;
        if (future != null) {
            try {
                this.f817d = null;
                C0507i.m25458p(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            c0236e.m26791b();
        }
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m26672b();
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
        return c0259n.m26669e();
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
        return c0259n.m26668f();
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
        return c0259n.m26667g();
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC0500b.f2904E) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0259n c0259n = this.f815b;
        return c0259n != null ? c0259n.m26666h() : new int[0];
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
        return c0259n.m26665i();
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return C0507i.m25472b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return C0507i.m25471c(this);
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public ColorStateList getSupportBackgroundTintList() {
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            return c0236e.m26790c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            return c0236e.m26789d();
        }
        return null;
    }

    /* renamed from: getSupportCompoundDrawablesTintList */
    public ColorStateList m27021xbd5e68ea() {
        return this.f815b.m26664j();
    }

    /* renamed from: getSupportCompoundDrawablesTintMode */
    public PorterDuff.Mode m27020xbd5ef1ef() {
        return this.f815b.m26663k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m27022c();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0257m c0257m;
        return (Build.VERSION.SDK_INT >= 28 || (c0257m = this.f816c) == null) ? super.getTextClassifier() : c0257m.m26680a();
    }

    public C1070c.C1071a getTextMetricsParamsCompat() {
        return C0507i.m25467g(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0243h.m26733a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m26659o(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        m27022c();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C0259n c0259n = this.f815b;
        if (c0259n == null || AbstractC0500b.f2904E || !c0259n.m26662l()) {
            return;
        }
        this.f815b.m26671c();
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
        c0259n.m26655s(i, i2, i3, i4);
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
        c0259n.m26654t(iArr, i);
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
        c0259n.m26653u(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            c0236e.m26787f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            c0236e.m26786g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m26658p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m26658p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable m23785d = i != 0 ? C0881a.m23785d(context, i) : null;
        Drawable m23785d2 = i2 != 0 ? C0881a.m23785d(context, i2) : null;
        Drawable m23785d3 = i3 != 0 ? C0881a.m23785d(context, i3) : null;
        if (i4 != 0) {
            drawable = C0881a.m23785d(context, i4);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(m23785d, m23785d2, m23785d3, drawable);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m26658p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m26658p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable m23785d = i != 0 ? C0881a.m23785d(context, i) : null;
        Drawable m23785d2 = i2 != 0 ? C0881a.m23785d(context, i2) : null;
        Drawable m23785d3 = i3 != 0 ? C0881a.m23785d(context, i3) : null;
        if (i4 != 0) {
            drawable = C0881a.m23785d(context, i4);
        }
        setCompoundDrawablesWithIntrinsicBounds(m23785d, m23785d2, m23785d3, drawable);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m26658p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m26658p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0507i.m25455s(this, callback));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i);
        } else {
            C0507i.m25461m(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i);
        } else {
            C0507i.m25460n(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        C0507i.m25459o(this, i);
    }

    public void setPrecomputedText(C1070c c1070c) {
        C0507i.m25458p(this, c1070c);
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            c0236e.m26784i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0236e c0236e = this.f814a;
        if (c0236e != null) {
            c0236e.m26783j(mode);
        }
    }

    @Override // androidx.core.widget.AbstractC0510k
    /* renamed from: setSupportCompoundDrawablesTintList */
    public void mo25448x8f8765f6(ColorStateList colorStateList) {
        this.f815b.m26652v(colorStateList);
        this.f815b.m26672b();
    }

    @Override // androidx.core.widget.AbstractC0510k
    /* renamed from: setSupportCompoundDrawablesTintMode */
    public void mo25447x8f87eefb(PorterDuff.Mode mode) {
        this.f815b.m26651w(mode);
        this.f815b.m26672b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0259n c0259n = this.f815b;
        if (c0259n != null) {
            c0259n.m26657q(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0257m c0257m;
        if (Build.VERSION.SDK_INT >= 28 || (c0257m = this.f816c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0257m.m26679b(textClassifier);
        }
    }

    public void setTextFuture(Future<C1070c> future) {
        this.f817d = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C1070c.C1071a c1071a) {
        C0507i.m25456r(this, c1071a);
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
        c0259n.m26648z(i, f);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        Typeface m23048a = (typeface == null || i <= 0) ? null : C1030d.m23048a(getContext(), typeface, i);
        if (m23048a != null) {
            typeface = m23048a;
        }
        super.setTypeface(typeface, i);
    }
}
