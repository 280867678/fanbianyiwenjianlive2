package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;
import p006b.p007a.C0871a;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p038l.AbstractC1156u;

/* renamed from: androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView */
/* loaded from: classes.dex */
public class C0170x1cc7b0d0 extends MultiAutoCompleteTextView implements AbstractC1156u {

    /* renamed from: a */
    private static final int[] f777a = {16843126};

    /* renamed from: b */
    private final C0236e f778b;

    /* renamed from: c */
    private final C0259n f779c;

    public C0170x1cc7b0d0(Context context) {
        this(context, null);
    }

    public C0170x1cc7b0d0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0871a.f4232q);
    }

    public C0170x1cc7b0d0(Context context, AttributeSet attributeSet, int i) {
        super(C0235d0.m26793b(context), attributeSet, i);
        C0222b0.m26833a(this, getContext());
        C0242g0 m26735v = C0242g0.m26735v(getContext(), attributeSet, f777a, i, 0);
        if (m26735v.m26738s(0)) {
            setDropDownBackgroundDrawable(m26735v.m26750g(0));
        }
        m26735v.m26734w();
        C0236e c0236e = new C0236e(this);
        this.f778b = c0236e;
        c0236e.m26788e(attributeSet, i);
        C0259n c0259n = new C0259n(this);
        this.f779c = c0259n;
        c0259n.m26661m(attributeSet, i);
        c0259n.m26672b();
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0236e c0236e = this.f778b;
        if (c0236e != null) {
            c0236e.m26791b();
        }
        C0259n c0259n = this.f779c;
        if (c0259n != null) {
            c0259n.m26672b();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public ColorStateList getSupportBackgroundTintList() {
        C0236e c0236e = this.f778b;
        if (c0236e != null) {
            return c0236e.m26790c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0236e c0236e = this.f778b;
        if (c0236e != null) {
            return c0236e.m26789d();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0243h.m26733a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0236e c0236e = this.f778b;
        if (c0236e != null) {
            c0236e.m26787f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0236e c0236e = this.f778b;
        if (c0236e != null) {
            c0236e.m26786g(i);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(C0881a.m23785d(getContext(), i));
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0236e c0236e = this.f778b;
        if (c0236e != null) {
            c0236e.m26784i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0236e c0236e = this.f778b;
        if (c0236e != null) {
            c0236e.m26783j(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0259n c0259n = this.f779c;
        if (c0259n != null) {
            c0259n.m26657q(context, i);
        }
    }
}
