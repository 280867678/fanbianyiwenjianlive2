package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.core.widget.C0507i;
import p006b.p007a.p008k.p009a.C0881a;

/* loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView {

    /* renamed from: a */
    private static final int[] f768a = {16843016};

    /* renamed from: b */
    private final C0259n f769b;

    public AppCompatCheckedTextView(Context context) {
        this(context, null);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16843720);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i) {
        super(C0235d0.m26793b(context), attributeSet, i);
        C0222b0.m26833a(this, getContext());
        C0259n c0259n = new C0259n(this);
        this.f769b = c0259n;
        c0259n.m26661m(attributeSet, i);
        c0259n.m26672b();
        C0242g0 m26735v = C0242g0.m26735v(getContext(), attributeSet, f768a, i, 0);
        setCheckMarkDrawable(m26735v.m26750g(0));
        m26735v.m26734w();
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0259n c0259n = this.f769b;
        if (c0259n != null) {
            c0259n.m26672b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0243h.m26733a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(C0881a.m23785d(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0507i.m25455s(this, callback));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0259n c0259n = this.f769b;
        if (c0259n != null) {
            c0259n.m26657q(context, i);
        }
    }
}
