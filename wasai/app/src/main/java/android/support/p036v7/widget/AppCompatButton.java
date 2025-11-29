package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.TintableBackgroundView;
import android.support.p025v4.widget.AutoSizeableTextView;
import android.support.p025v4.widget.TextViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* renamed from: android.support.v7.widget.h */
/* loaded from: classes.dex */
public class AppCompatButton extends Button implements TintableBackgroundView, AutoSizeableTextView {

    /* renamed from: b */
    private final AppCompatBackgroundHelper f4266b;

    /* renamed from: c */
    private final AppCompatTextHelper f4267c;

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0512a.C0513a.buttonStyle);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m22016a(context), attributeSet, i);
        this.f4266b = new AppCompatBackgroundHelper(this);
        this.f4266b.m21794a(attributeSet, i);
        this.f4267c = new AppCompatTextHelper(this);
        this.f4267c.m21705a(attributeSet, i);
        this.f4267c.m21713a();
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper gVar = this.f4266b;
        if (gVar != null) {
            gVar.m21798a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper gVar = this.f4266b;
        if (gVar != null) {
            gVar.m21795a(drawable);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper gVar = this.f4266b;
        if (gVar != null) {
            gVar.m21797a(colorStateList);
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper gVar = this.f4266b;
        if (gVar != null) {
            return gVar.m21799a();
        }
        return null;
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper gVar = this.f4266b;
        if (gVar != null) {
            gVar.m21796a(mode);
        }
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper gVar = this.f4266b;
        if (gVar != null) {
            return gVar.m21793b();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper gVar = this.f4266b;
        if (gVar != null) {
            gVar.m21790c();
        }
        AppCompatTextHelper zVar = this.f4267c;
        if (zVar != null) {
            zVar.m21713a();
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper zVar = this.f4267c;
        if (zVar != null) {
            zVar.m21709a(context, i);
        }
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        AppCompatTextHelper zVar = this.f4267c;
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
        AppCompatTextHelper zVar = this.f4267c;
        if (zVar != null) {
            zVar.m21711a(i, f);
        }
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (this.f4267c != null && !f2534a && this.f4267c.m21698c()) {
            this.f4267c.m21700b();
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (f2534a) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        AppCompatTextHelper zVar = this.f4267c;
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
        AppCompatTextHelper zVar = this.f4267c;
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
        AppCompatTextHelper zVar = this.f4267c;
        if (zVar != null) {
            zVar.m21701a(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (f2534a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        AppCompatTextHelper zVar = this.f4267c;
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
        AppCompatTextHelper zVar = this.f4267c;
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
        AppCompatTextHelper zVar = this.f4267c;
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
        AppCompatTextHelper zVar = this.f4267c;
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
        AppCompatTextHelper zVar = this.f4267c;
        if (zVar != null) {
            return zVar.m21693h();
        }
        return new int[0];
    }

    public void setSupportAllCaps(boolean z) {
        AppCompatTextHelper zVar = this.f4267c;
        if (zVar != null) {
            zVar.m21703a(z);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m23461a(this, callback));
    }
}
