package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.core.widget.C0496i;
import p006b.p007a.p008k.p009a.C0855a;

/* loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView {

    /* renamed from: a */
    private static final int[] f768a = {16843016};

    /* renamed from: b */
    private final C0248n f769b;

    public AppCompatCheckedTextView(Context context) {
        this(context, null);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 16843720);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i) {
        super(C0224d0.m1149b(context), attributeSet, i);
        C0211b0.m1097a(this, getContext());
        C0248n c0248n = new C0248n(this);
        this.f769b = c0248n;
        c0248n.mo1801m(attributeSet, i);
        c0248n.mo1791b();
        C0231g0 m1193v = C0231g0.m1193v(getContext(), attributeSet, f768a, i, 0);
        setCheckMarkDrawable(m1193v.mo1706g(0));
        m1193v.mo1719w();
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0248n c0248n = this.f769b;
        if (c0248n != null) {
            c0248n.mo1791b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0232h.m1214a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(C0855a.m4860d(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0496i.m2710s(this, callback));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0248n c0248n = this.f769b;
        if (c0248n != null) {
            c0248n.mo1805q(context, i);
        }
    }
}
