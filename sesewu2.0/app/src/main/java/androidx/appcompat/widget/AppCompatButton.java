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
import com.qq.ssw6.R;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p488p.AppCompatBackgroundHelper;
import tencent.p488p.AppCompatTextHelper;
import tencent.p488p.ThemeUtils;
import tencent.p488p.TintContextWrapper;
import tencent.p488p.TintInfo;
import tencent.p551r0.AutoSizeableTextView;

/* loaded from: classes.dex */
public class AppCompatButton extends Button implements AutoSizeableTextView {

    /* renamed from: a */
    public final AppCompatBackgroundHelper f248a;

    /* renamed from: b */
    public final AppCompatTextHelper f249b;

    public AppCompatButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper eVar = this.f248a;
        if (eVar != null) {
            eVar.m5213a();
        }
        AppCompatTextHelper oVar = this.f249b;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AutoSizeableTextView.f18474E) {
            return super.getAutoSizeMaxTextSize();
        }
        AppCompatTextHelper oVar = this.f249b;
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
        AppCompatTextHelper oVar = this.f249b;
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
        AppCompatTextHelper oVar = this.f249b;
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
        AppCompatTextHelper oVar = this.f249b;
        return oVar != null ? oVar.f16770i.f16790f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (AutoSizeableTextView.f18474E) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        AppCompatTextHelper oVar = this.f249b;
        if (oVar != null) {
            return oVar.f16770i.f16785a;
        }
        return 0;
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper eVar = this.f248a;
        if (eVar != null) {
            return eVar.m5212b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper eVar = this.f248a;
        if (eVar != null) {
            return eVar.m5211c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        TintInfo i0Var = this.f249b.f16769h;
        if (i0Var != null) {
            return i0Var.f16722a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        TintInfo i0Var = this.f249b.f16769h;
        if (i0Var != null) {
            return i0Var.f16723b;
        }
        return null;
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
        AppCompatTextHelper oVar = this.f249b;
        if (oVar != null && !AutoSizeableTextView.f18474E) {
            oVar.f16770i.m5128a();
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        AppCompatTextHelper oVar = this.f249b;
        if (oVar != null && !AutoSizeableTextView.f18474E && oVar.m5143d()) {
            this.f249b.f16770i.m5128a();
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (AutoSizeableTextView.f18474E) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        AppCompatTextHelper oVar = this.f249b;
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
        AppCompatTextHelper oVar = this.f249b;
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
        AppCompatTextHelper oVar = this.f249b;
        if (oVar != null) {
            oVar.m5137j(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper eVar = this.f248a;
        if (eVar != null) {
            eVar.m5209e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper eVar = this.f248a;
        if (eVar != null) {
            eVar.m5208f(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AppOpsManagerCompat.m9008J(this, callback));
    }

    public void setSupportAllCaps(boolean z) {
        AppCompatTextHelper oVar = this.f249b;
        if (oVar != null) {
            oVar.f16762a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper eVar = this.f248a;
        if (eVar != null) {
            eVar.m5206h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper eVar = this.f248a;
        if (eVar != null) {
            eVar.m5205i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.f249b.m5136k(colorStateList);
        this.f249b.m5145b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.f249b.m5135l(mode);
        this.f249b.m5145b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper oVar = this.f249b;
        if (oVar != null) {
            oVar.m5141f(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        boolean z = AutoSizeableTextView.f18474E;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        AppCompatTextHelper oVar = this.f249b;
        if (oVar != null && !z && !oVar.m5143d()) {
            oVar.f16770i.m5123f(i, f);
        }
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintContextWrapper.m5177a(context);
        ThemeUtils.m5197a(this, getContext());
        AppCompatBackgroundHelper eVar = new AppCompatBackgroundHelper(this);
        this.f248a = eVar;
        eVar.m5210d(attributeSet, i);
        AppCompatTextHelper oVar = new AppCompatTextHelper(this);
        this.f249b = oVar;
        oVar.m5142e(attributeSet, i);
        oVar.m5145b();
    }
}
