package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import p006b.p007a.C0845a;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p038l.AbstractC1130u;

/* renamed from: androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView */
/* loaded from: classes.dex */
public class C7844x1cc7b0d0 extends MultiAutoCompleteTextView implements AbstractC1130u {

    /* renamed from: a */
    private static final int[] f777a = {16843126};

    /* renamed from: b */
    private final C0225e f778b;

    /* renamed from: c */
    private final C0248n f779c;

    public C7844x1cc7b0d0(Context context) {
        this(context, null);
    }

    public C7844x1cc7b0d0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0845a.f4241q);
    }

    public C7844x1cc7b0d0(Context context, AttributeSet attributeSet, int i) {
        super(C0224d0.m1149b(context), attributeSet, i);
        C0211b0.m1097a(this, getContext());
        C0231g0 m1193v = C0231g0.m1193v(getContext(), attributeSet, f777a, i, 0);
        if (m1193v.mo1718s(0)) {
            setDropDownBackgroundDrawable(m1193v.mo1706g(0));
        }
        m1193v.mo1719w();
        C0225e c0225e = new C0225e(this);
        this.f778b = c0225e;
        c0225e.mo1675e(attributeSet, i);
        C0248n c0248n = new C0248n(this);
        this.f779c = c0248n;
        c0248n.mo1801m(attributeSet, i);
        c0248n.mo1791b();
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0225e c0225e = this.f778b;
        if (c0225e != null) {
            c0225e.mo1672b();
        }
        C0248n c0248n = this.f779c;
        if (c0248n != null) {
            c0248n.mo1791b();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public ColorStateList getSupportBackgroundTintList() {
        C0225e c0225e = this.f778b;
        if (c0225e != null) {
            return c0225e.mo1673c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0225e c0225e = this.f778b;
        if (c0225e != null) {
            return c0225e.mo1674d();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0232h.m1214a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0225e c0225e = this.f778b;
        if (c0225e != null) {
            c0225e.mo1676f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0225e c0225e = this.f778b;
        if (c0225e != null) {
            c0225e.mo1677g(i);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(C0855a.m4860d(getContext(), i));
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0225e c0225e = this.f778b;
        if (c0225e != null) {
            c0225e.mo1679i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0225e c0225e = this.f778b;
        if (c0225e != null) {
            c0225e.mo1680j(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0248n c0248n = this.f779c;
        if (c0248n != null) {
            c0248n.mo1805q(context, i);
        }
    }
}
