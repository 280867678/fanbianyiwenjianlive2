package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.TintableBackgroundView;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;

/* renamed from: android.support.v7.widget.r */
/* loaded from: classes.dex */
public class AppCompatMultiAutoCompleteTextView extends MultiAutoCompleteTextView implements TintableBackgroundView {

    /* renamed from: a */
    private static final int[] f4300a = {16843126};

    /* renamed from: b */
    private final AppCompatBackgroundHelper f4301b;

    /* renamed from: c */
    private final AppCompatTextHelper f4302c;

    public AppCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0512a.C0513a.autoCompleteTextViewStyle);
    }

    public AppCompatMultiAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m22016a(context), attributeSet, i);
        TintTypedArray a = TintTypedArray.m22005a(getContext(), attributeSet, f4300a, i, 0);
        if (a.m21994g(0)) {
            setDropDownBackgroundDrawable(a.m22012a(0));
        }
        a.m22013a();
        this.f4301b = new AppCompatBackgroundHelper(this);
        this.f4301b.m21794a(attributeSet, i);
        this.f4302c = new AppCompatTextHelper(this);
        this.f4302c.m21705a(attributeSet, i);
        this.f4302c.m21713a();
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(AppCompatResources.m23187b(getContext(), i));
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper gVar = this.f4301b;
        if (gVar != null) {
            gVar.m21798a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper gVar = this.f4301b;
        if (gVar != null) {
            gVar.m21795a(drawable);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper gVar = this.f4301b;
        if (gVar != null) {
            gVar.m21797a(colorStateList);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper gVar = this.f4301b;
        if (gVar != null) {
            return gVar.m21799a();
        }
        return null;
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper gVar = this.f4301b;
        if (gVar != null) {
            gVar.m21796a(mode);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper gVar = this.f4301b;
        if (gVar != null) {
            return gVar.m21793b();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper gVar = this.f4301b;
        if (gVar != null) {
            gVar.m21790c();
        }
        AppCompatTextHelper zVar = this.f4302c;
        if (zVar != null) {
            zVar.m21713a();
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper zVar = this.f4302c;
        if (zVar != null) {
            zVar.m21709a(context, i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return AppCompatHintHelper.m21746a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }
}
