package a.b.i;

import a.b.a;
import a.h.b.g;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* loaded from: classes.dex */
public class h extends CheckedTextView {

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f356c = {16843016};

    /* renamed from: b  reason: collision with root package name */
    public final y f357b;

    public h(Context context, AttributeSet attributeSet) {
        super(u0.a(context), attributeSet, 16843720);
        y yVar = new y(this);
        this.f357b = yVar;
        yVar.e(attributeSet, 16843720);
        yVar.b();
        x0 q = x0.q(getContext(), attributeSet, f356c, 16843720, 0);
        setCheckMarkDrawable(q.g(0));
        q.f490b.recycle();
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        y yVar = this.f357b;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        a.h(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(a.b.d.a.a.b(getContext(), i));
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(g.g0(this, callback));
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y yVar = this.f357b;
        if (yVar != null) {
            yVar.f(context, i);
        }
    }
}
