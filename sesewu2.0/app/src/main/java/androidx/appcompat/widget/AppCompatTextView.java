package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p241h0.C2220i;
import tencent.p241h0.TypefaceCompat;
import tencent.p271i.C2347a;
import tencent.p333k.AppCompatResources;
import tencent.p396m0.PrecomputedTextCompat;
import tencent.p488p.AppCompatBackgroundHelper;
import tencent.p488p.AppCompatTextClassifierHelper;
import tencent.p488p.AppCompatTextHelper;
import tencent.p488p.ThemeUtils;
import tencent.p488p.TintContextWrapper;
import tencent.p488p.TintInfo;
import tencent.p551r0.AutoSizeableTextView;

/* loaded from: classes.dex */
public class AppCompatTextView extends TextView implements AutoSizeableTextView {

    /* renamed from: a */
    public final AppCompatBackgroundHelper f291a;

    /* renamed from: b */
    public final AppCompatTextHelper f292b;

    /* renamed from: c */
    public final AppCompatTextClassifierHelper f293c;

    /* renamed from: d */
    public boolean f294d;

    /* renamed from: e */
    public Future<PrecomputedTextCompat> f295e;

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public final void m12505c() {
        Future<PrecomputedTextCompat> future = this.f295e;
        if (future != null) {
            try {
                this.f295e = null;
                PrecomputedTextCompat bVar = future.get();
                if (Build.VERSION.SDK_INT >= 29) {
                    Objects.requireNonNull(bVar);
                    setText((CharSequence) null);
                    return;
                }
                AppOpsManagerCompat.m8992p(this);
                Objects.requireNonNull(bVar);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper eVar = this.f291a;
        if (eVar != null) {
            eVar.m5213a();
        }
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AutoSizeableTextView.f18474E) {
            return super.getAutoSizeMaxTextSize();
        }
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            return Math.round(oVar.f16770i.f16789e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AutoSizeableTextView.f18474E) {
            return super.getAutoSizeMinTextSize();
        }
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            return Math.round(oVar.f16770i.f16788d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AutoSizeableTextView.f18474E) {
            return super.getAutoSizeStepGranularity();
        }
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            return Math.round(oVar.f16770i.f16787c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AutoSizeableTextView.f18474E) {
            return super.getAutoSizeTextAvailableSizes();
        }
        AppCompatTextHelper oVar = this.f292b;
        return oVar != null ? oVar.f16770i.f16790f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AutoSizeableTextView.f18474E) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            return oVar.f16770i.f16785a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper eVar = this.f291a;
        if (eVar != null) {
            return eVar.m5212b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper eVar = this.f291a;
        if (eVar != null) {
            return eVar.m5211c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        TintInfo i0Var = this.f292b.f16769h;
        if (i0Var != null) {
            return i0Var.f16722a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        TintInfo i0Var = this.f292b.f16769h;
        if (i0Var != null) {
            return i0Var.f16723b;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m12505c();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        AppCompatTextClassifierHelper nVar;
        if (Build.VERSION.SDK_INT >= 28 || (nVar = this.f293c) == null) {
            return super.getTextClassifier();
        }
        return nVar.m5147a();
    }

    public PrecomputedTextCompat.C3207a getTextMetricsParamsCompat() {
        return AppOpsManagerCompat.m8992p(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f292b.m5140g(this, onCreateInputConnection, editorInfo);
        C2347a.m8218a(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null && !AutoSizeableTextView.f18474E) {
            oVar.f16770i.m5128a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        m12505c();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null && !AutoSizeableTextView.f18474E && oVar.m5143d()) {
            this.f292b.f16770i.m5128a();
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (AutoSizeableTextView.f18474E) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            oVar.m5139h(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (AutoSizeableTextView.f18474E) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            oVar.m5138i(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (AutoSizeableTextView.f18474E) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            oVar.m5137j(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper eVar = this.f291a;
        if (eVar != null) {
            eVar.m5209e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper eVar = this.f291a;
        if (eVar != null) {
            eVar.m5208f(i);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AppOpsManagerCompat.m9008J(this, callback));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i);
        } else {
            AppOpsManagerCompat.m9015C(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i);
        } else {
            AppOpsManagerCompat.m9013E(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        AppOpsManagerCompat.m9012F(this, i);
    }

    public void setPrecomputedText(PrecomputedTextCompat bVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            Objects.requireNonNull(bVar);
            setText((CharSequence) null);
            return;
        }
        AppOpsManagerCompat.m8992p(this);
        Objects.requireNonNull(bVar);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper eVar = this.f291a;
        if (eVar != null) {
            eVar.m5206h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper eVar = this.f291a;
        if (eVar != null) {
            eVar.m5205i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f292b.m5136k(colorStateList);
        this.f292b.m5145b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f292b.m5135l(mode);
        this.f292b.m5145b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            oVar.m5141f(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        AppCompatTextClassifierHelper nVar;
        if (Build.VERSION.SDK_INT >= 28 || (nVar = this.f293c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            nVar.f16760b = textClassifier;
        }
    }

    public void setTextFuture(Future<PrecomputedTextCompat> future) {
        this.f295e = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(PrecomputedTextCompat.C3207a aVar) {
        TextDirectionHeuristic textDirectionHeuristic = aVar.f13623b;
        int i = 1;
        if (!(textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL || textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_LTR) {
                i = 6;
            } else if (textDirectionHeuristic == TextDirectionHeuristics.FIRSTSTRONG_RTL) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(aVar.f13622a);
        setBreakStrategy(aVar.f13624c);
        setHyphenationFrequency(aVar.f13625d);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        boolean z = AutoSizeableTextView.f18474E;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null && !z && !oVar.m5143d()) {
            oVar.f16770i.m5123f(i, f);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i) {
        if (!this.f294d) {
            Typeface typeface2 = null;
            if (typeface != null && i > 0) {
                Context context = getContext();
                C2220i iVar = TypefaceCompat.f10034a;
                if (context != null) {
                    typeface2 = Typeface.create(typeface, i);
                } else {
                    throw new IllegalArgumentException("Context cannot be null");
                }
            }
            this.f294d = true;
            if (typeface2 != null) {
                typeface = typeface2;
            }
            try {
                super.setTypeface(typeface, i);
            } finally {
                this.f294d = false;
            }
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintContextWrapper.m5177a(context);
        this.f294d = false;
        ThemeUtils.m5197a(this, getContext());
        AppCompatBackgroundHelper eVar = new AppCompatBackgroundHelper(this);
        this.f291a = eVar;
        eVar.m5210d(attributeSet, i);
        AppCompatTextHelper oVar = new AppCompatTextHelper(this);
        this.f292b = oVar;
        oVar.m5142e(attributeSet, i);
        oVar.m5145b();
        this.f293c = new AppCompatTextClassifierHelper(this);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable a = i != 0 ? AppCompatResources.m7561a(context, i) : null;
        Drawable a2 = i2 != 0 ? AppCompatResources.m7561a(context, i2) : null;
        Drawable a3 = i3 != 0 ? AppCompatResources.m7561a(context, i3) : null;
        if (i4 != 0) {
            drawable = AppCompatResources.m7561a(context, i4);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(a, a2, a3, drawable);
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable a = i != 0 ? AppCompatResources.m7561a(context, i) : null;
        Drawable a2 = i2 != 0 ? AppCompatResources.m7561a(context, i2) : null;
        Drawable a3 = i3 != 0 ? AppCompatResources.m7561a(context, i3) : null;
        if (i4 != 0) {
            drawable = AppCompatResources.m7561a(context, i4);
        }
        setCompoundDrawablesWithIntrinsicBounds(a, a2, a3, drawable);
        AppCompatTextHelper oVar = this.f292b;
        if (oVar != null) {
            oVar.m5145b();
        }
    }
}
