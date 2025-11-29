package a.b.i;

import a.b.a;
import a.h.j.l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class o extends MultiAutoCompleteTextView implements l {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f418d = {16843126};

    /* renamed from: b  reason: collision with root package name */
    public final e f419b;

    /* renamed from: c  reason: collision with root package name */
    public final y f420c;

    public o(Context context, AttributeSet attributeSet) {
        super(u0.a(context), attributeSet, R.attr.autoCompleteTextViewStyle);
        x0 q = x0.q(getContext(), attributeSet, f418d, R.attr.autoCompleteTextViewStyle, 0);
        if (q.o(0)) {
            setDropDownBackgroundDrawable(q.g(0));
        }
        q.f490b.recycle();
        e eVar = new e(this);
        this.f419b = eVar;
        eVar.d(attributeSet, R.attr.autoCompleteTextViewStyle);
        y yVar = new y(this);
        this.f420c = yVar;
        yVar.e(attributeSet, R.attr.autoCompleteTextViewStyle);
        yVar.b();
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        e eVar = this.f419b;
        if (eVar != null) {
            eVar.a();
        }
        y yVar = this.f420c;
        if (yVar != null) {
            yVar.b();
        }
    }

    @Override // a.h.j.l
    public ColorStateList getSupportBackgroundTintList() {
        e eVar = this.f419b;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    @Override // a.h.j.l
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        e eVar = this.f419b;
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
        e eVar = this.f419b;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        e eVar = this.f419b;
        if (eVar != null) {
            eVar.f(i);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(a.b.d.a.a.b(getContext(), i));
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        e eVar = this.f419b;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    @Override // a.h.j.l
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        e eVar = this.f419b;
        if (eVar != null) {
            eVar.i(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        y yVar = this.f420c;
        if (yVar != null) {
            yVar.f(context, i);
        }
    }
}
