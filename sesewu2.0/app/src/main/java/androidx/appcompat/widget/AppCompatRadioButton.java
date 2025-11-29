package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.qq.ssw6.R;
import tencent.p333k.AppCompatResources;
import tencent.p488p.AppCompatBackgroundHelper;
import tencent.p488p.AppCompatCompoundButtonHelper;
import tencent.p488p.AppCompatTextHelper;
import tencent.p488p.ThemeUtils;
import tencent.p488p.TintContextWrapper;

/* loaded from: classes.dex */
public class AppCompatRadioButton extends RadioButton {

    /* renamed from: a */
    public final AppCompatCompoundButtonHelper f266a;

    /* renamed from: b */
    public final AppCompatBackgroundHelper f267b;

    /* renamed from: c */
    public final AppCompatTextHelper f268c;

    public AppCompatRadioButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper eVar = this.f267b;
        if (eVar != null) {
            eVar.m5213a();
        }
        AppCompatTextHelper oVar = this.f268c;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        AppCompatCompoundButtonHelper fVar = this.f266a;
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper eVar = this.f267b;
        if (eVar != null) {
            return eVar.m5212b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper eVar = this.f267b;
        if (eVar != null) {
            return eVar.m5211c();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        AppCompatCompoundButtonHelper fVar = this.f266a;
        if (fVar != null) {
            return fVar.f16697b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        AppCompatCompoundButtonHelper fVar = this.f266a;
        if (fVar != null) {
            return fVar.f16698c;
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper eVar = this.f267b;
        if (eVar != null) {
            eVar.m5209e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper eVar = this.f267b;
        if (eVar != null) {
            eVar.m5208f(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        AppCompatCompoundButtonHelper fVar = this.f266a;
        if (fVar == null) {
            return;
        }
        if (fVar.f16701f) {
            fVar.f16701f = false;
            return;
        }
        fVar.f16701f = true;
        fVar.m5199a();
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper eVar = this.f267b;
        if (eVar != null) {
            eVar.m5206h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper eVar = this.f267b;
        if (eVar != null) {
            eVar.m5205i(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        AppCompatCompoundButtonHelper fVar = this.f266a;
        if (fVar != null) {
            fVar.f16697b = colorStateList;
            fVar.f16699d = true;
            fVar.m5199a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        AppCompatCompoundButtonHelper fVar = this.f266a;
        if (fVar != null) {
            fVar.f16698c = mode;
            fVar.f16700e = true;
            fVar.m5199a();
        }
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintContextWrapper.m5177a(context);
        ThemeUtils.m5197a(this, getContext());
        AppCompatCompoundButtonHelper fVar = new AppCompatCompoundButtonHelper(this);
        this.f266a = fVar;
        fVar.m5198b(attributeSet, i);
        AppCompatBackgroundHelper eVar = new AppCompatBackgroundHelper(this);
        this.f267b = eVar;
        eVar.m5210d(attributeSet, i);
        AppCompatTextHelper oVar = new AppCompatTextHelper(this);
        this.f268c = oVar;
        oVar.m5142e(attributeSet, i);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(AppCompatResources.m7561a(getContext(), i));
    }
}
