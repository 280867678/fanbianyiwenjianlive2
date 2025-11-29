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
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.text.PrecomputedTextCompat;
import androidx.core.view.TintableBackgroundView;
import androidx.core.widget.AutoSizeableTextView;
import androidx.core.widget.TextViewCompat;
import androidx.core.widget.TintableCompoundDrawablesView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public class AppCompatTextView extends TextView implements TintableBackgroundView, AutoSizeableTextView, TintableCompoundDrawablesView {

    /* renamed from: a */
    private final AppCompatBackgroundHelper f1115a;

    /* renamed from: b */
    private final AppCompatTextHelper f1116b;

    /* renamed from: c */
    private final AppCompatTextClassifierHelper f1117c;
    @Nullable

    /* renamed from: e */
    private Future<PrecomputedTextCompat> f1118e;

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m37801a(context), attributeSet, i);
        this.f1115a = new AppCompatBackgroundHelper(this);
        this.f1115a.m37706a(attributeSet, i);
        this.f1116b = new AppCompatTextHelper(this);
        this.f1116b.m37632a(attributeSet, i);
        this.f1116b.m37627b();
        this.f1117c = new AppCompatTextClassifierHelper(this);
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper dVar = this.f1115a;
        if (dVar != null) {
            dVar.m37710a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper dVar = this.f1115a;
        if (dVar != null) {
            dVar.m37707a(drawable);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        AppCompatBackgroundHelper dVar = this.f1115a;
        if (dVar != null) {
            dVar.m37709a(colorStateList);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper dVar = this.f1115a;
        if (dVar != null) {
            return dVar.m37711a();
        }
        return null;
    }

    @Override // androidx.core.view.TintableBackgroundView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        AppCompatBackgroundHelper dVar = this.f1115a;
        if (dVar != null) {
            dVar.m37708a(mode);
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper dVar = this.f1115a;
        if (dVar != null) {
            return dVar.m37705b();
        }
        return null;
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37640a(context, i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper dVar = this.f1115a;
        if (dVar != null) {
            dVar.m37702c();
        }
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37627b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37629a(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (f4305d) {
            super.setTextSize(i, f);
            return;
        }
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37642a(i, f);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (this.f1116b != null && !f4305d && this.f1116b.m37624d()) {
            this.f1116b.m37625c();
        }
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (f4305d) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37643a(i);
        }
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (f4305d) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37641a(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithPresetSizes(@NonNull int[] iArr, int i) throws IllegalArgumentException {
        if (f4305d) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37628a(iArr, i);
        }
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    @SuppressLint({"WrongConstant"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeTextType() {
        if (f4305d) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            return lVar.m37623e();
        }
        return 0;
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeStepGranularity() {
        if (f4305d) {
            return super.getAutoSizeStepGranularity();
        }
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            return lVar.m37622f();
        }
        return -1;
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMinTextSize() {
        if (f4305d) {
            return super.getAutoSizeMinTextSize();
        }
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            return lVar.m37621g();
        }
        return -1;
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMaxTextSize() {
        if (f4305d) {
            return super.getAutoSizeMaxTextSize();
        }
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            return lVar.m37620h();
        }
        return -1;
    }

    @Override // android.widget.TextView, androidx.core.widget.AutoSizeableTextView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int[] getAutoSizeTextAvailableSizes() {
        if (f4305d) {
            return super.getAutoSizeTextAvailableSizes();
        }
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            return lVar.m37619i();
        }
        return new int[0];
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return AppCompatHintHelper.m37673a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(@IntRange(from = 0) @AbstractC0059Px int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i);
        } else {
            TextViewCompat.m34544c(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(@IntRange(from = 0) @AbstractC0059Px int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i);
        } else {
            TextViewCompat.m34542d(this, i);
        }
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return TextViewCompat.m34536i(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return TextViewCompat.m34535j(this);
    }

    @Override // android.widget.TextView
    public void setLineHeight(@IntRange(from = 0) @AbstractC0059Px int i) {
        TextViewCompat.m34540e(this, i);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m34546b(this, callback));
    }

    @NonNull
    public PrecomputedTextCompat.C0446a getTextMetricsParamsCompat() {
        return TextViewCompat.m34534k(this);
    }

    public void setTextMetricsParamsCompat(@NonNull PrecomputedTextCompat.C0446a aVar) {
        TextViewCompat.m34555a(this, aVar);
    }

    public void setPrecomputedText(@NonNull PrecomputedTextCompat dVar) {
        TextViewCompat.m34554a(this, dVar);
    }

    /* renamed from: a */
    private void m38065a() {
        Future<PrecomputedTextCompat> future = this.f1118e;
        if (future != null) {
            try {
                this.f1118e = null;
                TextViewCompat.m34554a(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m38065a();
        return super.getText();
    }

    @Override // android.widget.TextView
    @RequiresApi(api = 26)
    public void setTextClassifier(@Nullable TextClassifier textClassifier) {
        AppCompatTextClassifierHelper kVar;
        if (Build.VERSION.SDK_INT >= 28 || (kVar = this.f1117c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            kVar.m37645a(textClassifier);
        }
    }

    @Override // android.widget.TextView
    @NonNull
    @RequiresApi(api = 26)
    public TextClassifier getTextClassifier() {
        AppCompatTextClassifierHelper kVar;
        if (Build.VERSION.SDK_INT >= 28 || (kVar = this.f1117c) == null) {
            return super.getTextClassifier();
        }
        return kVar.m37646a();
    }

    public void setTextFuture(@Nullable Future<PrecomputedTextCompat> future) {
        this.f1118e = future;
        if (future != null) {
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        m38065a();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37644a();
        }
    }

    @Override // android.widget.TextView
    @RequiresApi(17)
    public void setCompoundDrawablesRelative(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37644a();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37644a();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable b = i != 0 ? AppCompatResources.m38901b(context, i) : null;
        Drawable b2 = i2 != 0 ? AppCompatResources.m38901b(context, i2) : null;
        Drawable b3 = i3 != 0 ? AppCompatResources.m38901b(context, i3) : null;
        if (i4 != 0) {
            drawable = AppCompatResources.m38901b(context, i4);
        }
        setCompoundDrawablesWithIntrinsicBounds(b, b2, b3, drawable);
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37644a();
        }
    }

    @Override // android.widget.TextView
    @RequiresApi(17)
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37644a();
        }
    }

    @Override // android.widget.TextView
    @RequiresApi(17)
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Drawable drawable = null;
        Drawable b = i != 0 ? AppCompatResources.m38901b(context, i) : null;
        Drawable b2 = i2 != 0 ? AppCompatResources.m38901b(context, i2) : null;
        Drawable b3 = i3 != 0 ? AppCompatResources.m38901b(context, i3) : null;
        if (i4 != 0) {
            drawable = AppCompatResources.m38901b(context, i4);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(b, b2, b3, drawable);
        AppCompatTextHelper lVar = this.f1116b;
        if (lVar != null) {
            lVar.m37644a();
        }
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1116b.m37618j();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f1116b.m37637a(colorStateList);
        this.f1116b.m37627b();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1116b.m37617k();
    }

    @Override // androidx.core.widget.TintableCompoundDrawablesView
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1116b.m37636a(mode);
        this.f1116b.m37627b();
    }

    @Override // android.widget.TextView
    public void setTypeface(@Nullable Typeface typeface, int i) {
        Typeface a = (typeface == null || i <= 0) ? null : TypefaceCompat.m35635a(getContext(), typeface, i);
        if (a != null) {
            typeface = a;
        }
        super.setTypeface(typeface, i);
    }
}
