package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.p025v4.view.TintableBackgroundView;
import android.support.p025v4.widget.TextViewCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* renamed from: android.support.v7.widget.f */
/* loaded from: classes.dex */
public class AppCompatAutoCompleteTextView extends AutoCompleteTextView implements TintableBackgroundView {

    /* renamed from: a */
    private static final int[] f4257a = {16843126};

    /* renamed from: b */
    private final AppCompatBackgroundHelper f4258b;

    /* renamed from: c */
    private final AppCompatTextHelper f4259c;

    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0512a.C0513a.autoCompleteTextViewStyle);
    }

    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m22016a(context), attributeSet, i);
        TintTypedArray a = TintTypedArray.m22005a(getContext(), attributeSet, f4257a, i, 0);
        if (a.m21994g(0)) {
            setDropDownBackgroundDrawable(a.m22012a(0));
        }
        a.m22013a();
        this.f4258b = new AppCompatBackgroundHelper(this);
        this.f4258b.m21794a(attributeSet, i);
        this.f4259c = new AppCompatTextHelper(this);
        this.f4259c.m21705a(attributeSet, i);
        this.f4259c.m21713a();
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(AppCompatResources.m23187b(getContext(), i));
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        AppCompatBackgroundHelper gVar = this.f4258b;
        if (gVar != null) {
            gVar.m21798a(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        AppCompatBackgroundHelper gVar = this.f4258b;
        if (gVar != null) {
            gVar.m21795a(drawable);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        AppCompatBackgroundHelper gVar = this.f4258b;
        if (gVar != null) {
            gVar.m21797a(colorStateList);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public ColorStateList getSupportBackgroundTintList() {
        AppCompatBackgroundHelper gVar = this.f4258b;
        if (gVar != null) {
            return gVar.m21799a();
        }
        return null;
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        AppCompatBackgroundHelper gVar = this.f4258b;
        if (gVar != null) {
            gVar.m21796a(mode);
        }
    }

    @Override // android.support.p025v4.view.TintableBackgroundView
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        AppCompatBackgroundHelper gVar = this.f4258b;
        if (gVar != null) {
            return gVar.m21793b();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatBackgroundHelper gVar = this.f4258b;
        if (gVar != null) {
            gVar.m21790c();
        }
        AppCompatTextHelper zVar = this.f4259c;
        if (zVar != null) {
            zVar.m21713a();
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper zVar = this.f4259c;
        if (zVar != null) {
            zVar.m21709a(context, i);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return AppCompatHintHelper.m21746a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m23461a(this, callback));
    }
}
