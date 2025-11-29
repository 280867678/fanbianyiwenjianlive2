package a.b.i;

import a.b.a;
import a.h.b.g;
import a.h.j.l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class d extends AutoCompleteTextView implements l {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f329d = {16843126};

    /* renamed from: b  reason: collision with root package name */
    public final e f330b;

    /* renamed from: c  reason: collision with root package name */
    public final y f331c;

    public d(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
    }

    public d(Context context, AttributeSet attributeSet, int i) {
        super(u0.a(context), attributeSet, i);
        x0 q = x0.q(getContext(), attributeSet, f329d, i, 0);
        if (q.o(0)) {
            setDropDownBackgroundDrawable(q.g(0));
        }
        q.f490b.recycle();
        e eVar = new e(this);
        this.f330b = eVar;
        eVar.d(attributeSet, i);
        y yVar = new y(this);
        this.f331c = yVar;
        yVar.e(attributeSet, i);
        yVar.b();
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f330b;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f331c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // a.h.j.l
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f330b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // a.h.j.l
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f330b;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        a.h(onCreateInputConnection, editorInfo, this);
        return onCreateInputConnection;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        e eVar = this.f330b;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f330b;
        if (eVar != null) {
            eVar.f(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(g.g0(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(a.b.d.a.a.b(getContext(), i));
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f330b;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f330b;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y yVar = this.f331c;
        if (yVar != null) {
            yVar.f(context, i);
        }
    }
}
