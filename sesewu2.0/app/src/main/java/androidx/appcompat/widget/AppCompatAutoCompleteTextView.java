package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import com.qq.ssw6.R;
import tencent.p147e0.AppOpsManagerCompat;
import tencent.p271i.C2347a;
import tencent.p333k.AppCompatResources;
import tencent.p488p.AppCompatBackgroundHelper;
import tencent.p488p.AppCompatTextHelper;
import tencent.p488p.ThemeUtils;
import tencent.p488p.TintContextWrapper;
import tencent.p488p.TintTypedArray;

/* loaded from: classes.dex */
public class AppCompatAutoCompleteTextView extends AutoCompleteTextView {

    /* renamed from: c */
    public static final int[] f245c = {16843126};

    /* renamed from: a */
    public final AppCompatBackgroundHelper f246a;

    /* renamed from: b */
    public final AppCompatTextHelper f247b;

    public AppCompatAutoCompleteTextView(Context context) {
        this(context, null);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper eVar = this.f246a;
        if (eVar != null) {
            eVar.m5213a();
        }
        AppCompatTextHelper oVar = this.f247b;
        if (oVar != null) {
            oVar.m5145b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper eVar = this.f246a;
        if (eVar != null) {
            return eVar.m5212b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper eVar = this.f246a;
        if (eVar != null) {
            return eVar.m5211c();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        C2347a.m8218a(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper eVar = this.f246a;
        if (eVar != null) {
            eVar.m5209e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper eVar = this.f246a;
        if (eVar != null) {
            eVar.m5208f(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AppOpsManagerCompat.m9008J(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(AppCompatResources.m7561a(getContext(), i));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper eVar = this.f246a;
        if (eVar != null) {
            eVar.m5206h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper eVar = this.f246a;
        if (eVar != null) {
            eVar.m5205i(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper oVar = this.f247b;
        if (oVar != null) {
            oVar.m5141f(context, i);
        }
    }

    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TintContextWrapper.m5177a(context);
        ThemeUtils.m5197a(this, getContext());
        TintTypedArray r = TintTypedArray.m5157r(getContext(), attributeSet, f245c, i, 0);
        if (r.m5159p(0)) {
            setDropDownBackgroundDrawable(r.m5168g(0));
        }
        r.f16731b.recycle();
        AppCompatBackgroundHelper eVar = new AppCompatBackgroundHelper(this);
        this.f246a = eVar;
        eVar.m5210d(attributeSet, i);
        AppCompatTextHelper oVar = new AppCompatTextHelper(this);
        this.f247b = oVar;
        oVar.m5142e(attributeSet, i);
        oVar.m5145b();
    }
}
