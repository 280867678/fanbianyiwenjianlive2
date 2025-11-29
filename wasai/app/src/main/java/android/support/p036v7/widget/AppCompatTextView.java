package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p025v4.p032e.PrecomputedTextCompat;
import android.support.p025v4.view.TintableBackgroundView;
import android.support.p025v4.widget.AutoSizeableTextView;
import android.support.p025v4.widget.TextViewCompat;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: android.support.v7.widget.AppCompatTextView */
/* loaded from: classes.dex */
public class AppCompatTextView extends TextView implements TintableBackgroundView, AutoSizeableTextView {
    private final AppCompatBackgroundHelper mBackgroundTintHelper;
    private Future<PrecomputedTextCompat> mPrecomputedTextFuture;
    private final AppCompatTextHelper mTextHelper;

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842884);
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m22016a(context), attributeSet, i);
        this.mBackgroundTintHelper = new AppCompatBackgroundHelper(this);
        this.mBackgroundTintHelper.m21794a(attributeSet, i);
        this.mTextHelper = new AppCompatTextHelper(this);
        this.mTextHelper.m21705a(attributeSet, i);
        this.mTextHelper.m21713a();
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            gVar.m21798a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            gVar.m21795a(drawable);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            gVar.m21797a(colorStateList);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            return gVar.m21799a();
        }
        return null;
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            gVar.m21796a(mode);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            return gVar.m21793b();
        }
        return null;
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            zVar.m21709a(context, i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper gVar = this.mBackgroundTintHelper;
        if (gVar != null) {
            gVar.m21790c();
        }
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            zVar.m21713a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            zVar.m21702a(z, i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        if (f2534a) {
            super.setTextSize(i, f);
            return;
        }
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            zVar.m21711a(i, f);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (this.mTextHelper != null && !f2534a && this.mTextHelper.m21698c()) {
            this.mTextHelper.m21700b();
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (f2534a) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            zVar.m21712a(i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (f2534a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            zVar.m21710a(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) throws IllegalArgumentException {
        if (f2534a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            zVar.m21701a(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (f2534a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            return zVar.m21697d();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (f2534a) {
            return super.getAutoSizeStepGranularity();
        }
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            return zVar.m21696e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (f2534a) {
            return super.getAutoSizeMinTextSize();
        }
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            return zVar.m21695f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (f2534a) {
            return super.getAutoSizeMaxTextSize();
        }
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            return zVar.m21694g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (f2534a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        AppCompatTextHelper zVar = this.mTextHelper;
        if (zVar != null) {
            return zVar.m21693h();
        }
        return new int[0];
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return AppCompatHintHelper.m21746a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setFirstBaselineToTopHeight(i);
        } else {
            TextViewCompat.m23457b(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            super.setLastBaselineToBottomHeight(i);
        } else {
            TextViewCompat.m23455c(this, i);
        }
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return TextViewCompat.m23458b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return TextViewCompat.m23456c(this);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        TextViewCompat.m23453d(this, i);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m23461a(this, callback));
    }

    public PrecomputedTextCompat.C0342a getTextMetricsParamsCompat() {
        return TextViewCompat.m23454d(this);
    }

    public void setTextMetricsParamsCompat(PrecomputedTextCompat.C0342a aVar) {
        TextViewCompat.m23463a(this, aVar);
    }

    public void setPrecomputedText(PrecomputedTextCompat bVar) {
        TextViewCompat.m23462a(this, bVar);
    }

    private void consumeTextFutureAndSetBlocking() {
        Future<PrecomputedTextCompat> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                TextViewCompat.m23462a(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        consumeTextFutureAndSetBlocking();
        return super.getText();
    }

    public void setTextFuture(Future<PrecomputedTextCompat> future) {
        this.mPrecomputedTextFuture = future;
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        consumeTextFutureAndSetBlocking();
        super.onMeasure(i, i2);
    }
}
