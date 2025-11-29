package a.b.i;

import a.h.b.g;
import a.h.j.l;
import a.h.k.b;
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
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class f extends Button implements l, b {

    /* renamed from: b  reason: collision with root package name */
    public final e f343b;

    /* renamed from: c  reason: collision with root package name */
    public final y f344c;

    public f(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyle);
    }

    public f(Context context, AttributeSet attributeSet, int i) {
        super(u0.a(context), attributeSet, i);
        e eVar = new e(this);
        this.f343b = eVar;
        eVar.d(attributeSet, i);
        y yVar = new y(this);
        this.f344c = yVar;
        yVar.e(attributeSet, i);
        yVar.b();
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f343b;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f344c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (b.f963a) {
            return super.getAutoSizeMaxTextSize();
        }
        y yVar = this.f344c;
        if (yVar != null) {
            return Math.round(yVar.i.f302e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (b.f963a) {
            return super.getAutoSizeMinTextSize();
        }
        y yVar = this.f344c;
        if (yVar != null) {
            return Math.round(yVar.i.f301d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (b.f963a) {
            return super.getAutoSizeStepGranularity();
        }
        y yVar = this.f344c;
        if (yVar != null) {
            return Math.round(yVar.i.f300c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (b.f963a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        y yVar = this.f344c;
        return yVar != null ? yVar.i.f303f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (b.f963a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        y yVar = this.f344c;
        if (yVar != null) {
            return yVar.i.f298a;
        }
        return 0;
    }

    @Override // a.h.j.l
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f343b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // a.h.j.l
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f343b;
        if (eVar != null) {
            return eVar.c();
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
        y yVar = this.f344c;
        if (yVar != null && !b.f963a) {
            yVar.i.a();
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        y yVar = this.f344c;
        if (yVar != null && !b.f963a && yVar.d()) {
            this.f344c.i.a();
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (b.f963a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        y yVar = this.f344c;
        if (yVar != null) {
            yVar.g(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (b.f963a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        y yVar = this.f344c;
        if (yVar != null) {
            yVar.h(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (b.f963a) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        y yVar = this.f344c;
        if (yVar != null) {
            yVar.i(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f343b;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f343b;
        if (eVar != null) {
            eVar.f(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(g.g0(this, callback));
    }

    public void setSupportAllCaps(boolean z) {
        y yVar = this.f344c;
        if (yVar != null) {
            yVar.f492a.setAllCaps(z);
        }
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f343b;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f343b;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y yVar = this.f344c;
        if (yVar != null) {
            yVar.f(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f2) {
        boolean z = b.f963a;
        if (z) {
            super.setTextSize(i, f2);
            return;
        }
        y yVar = this.f344c;
        if (yVar != null && !z && !yVar.d()) {
            yVar.i.f(i, f2);
        }
    }
}
