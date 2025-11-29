package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import tencent.p488p.AppCompatBackgroundHelper;
import tencent.p488p.AppCompatTextHelper;
import tencent.p488p.ThemeUtils;

/* loaded from: classes.dex */
public class AppCompatToggleButton extends ToggleButton {

    /* renamed from: a */
    public final AppCompatBackgroundHelper f296a;

    /* renamed from: b */
    public final AppCompatTextHelper f297b;

    public AppCompatToggleButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper eVar = this.f296a;
        if (eVar != null) {
            eVar.m5213a();
        }
        AppCompatTextHelper oVar = this.f297b;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper eVar = this.f296a;
        if (eVar != null) {
            return eVar.m5212b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper eVar = this.f296a;
        if (eVar != null) {
            return eVar.m5211c();
        }
        return null;
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper eVar = this.f296a;
        if (eVar != null) {
            eVar.m5209e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper eVar = this.f296a;
        if (eVar != null) {
            eVar.m5208f(i);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper eVar = this.f296a;
        if (eVar != null) {
            eVar.m5206h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper eVar = this.f296a;
        if (eVar != null) {
            eVar.m5205i(mode);
        }
    }

    public AppCompatToggleButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16842827);
    }

    public AppCompatToggleButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ThemeUtils.m5197a(this, getContext());
        AppCompatBackgroundHelper eVar = new AppCompatBackgroundHelper(this);
        this.f296a = eVar;
        eVar.m5210d(attributeSet, i);
        AppCompatTextHelper oVar = new AppCompatTextHelper(this);
        this.f297b = oVar;
        oVar.m5142e(attributeSet, i);
    }
}
