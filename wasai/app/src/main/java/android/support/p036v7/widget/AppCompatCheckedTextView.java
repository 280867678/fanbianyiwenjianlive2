package android.support.p036v7.widget;

import android.content.Context;
import android.support.p025v4.widget.TextViewCompat;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* renamed from: android.support.v7.widget.j */
/* loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView {

    /* renamed from: a */
    private static final int[] f4269a = {16843016};

    /* renamed from: b */
    private final AppCompatTextHelper f4270b;

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16843720);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i) {
        super(TintContextWrapper.m22016a(context), attributeSet, i);
        this.f4270b = new AppCompatTextHelper(this);
        this.f4270b.m21705a(attributeSet, i);
        this.f4270b.m21713a();
        TintTypedArray a = TintTypedArray.m22005a(getContext(), attributeSet, f4269a, i, 0);
        setCheckMarkDrawable(a.m22012a(0));
        a.m22013a();
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(AppCompatResources.m23187b(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        AppCompatTextHelper zVar = this.f4270b;
        if (zVar != null) {
            zVar.m21709a(context, i);
        }
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        AppCompatTextHelper zVar = this.f4270b;
        if (zVar != null) {
            zVar.m21713a();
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
