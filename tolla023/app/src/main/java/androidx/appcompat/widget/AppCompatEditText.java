package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.core.widget.C0507i;
import p006b.p007a.C0871a;
import p006b.p028g.p038l.AbstractC1156u;

/* loaded from: classes.dex */
public class AppCompatEditText extends EditText implements AbstractC1156u {

    /* renamed from: a */
    private final C0236e f770a;

    /* renamed from: b */
    private final C0259n f771b;

    /* renamed from: c */
    private final C0257m f772c;

    public AppCompatEditText(Context context) {
        this(context, null);
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0871a.f4202C);
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet, int i) {
        super(C0235d0.m26793b(context), attributeSet, i);
        C0222b0.m26833a(this, getContext());
        C0236e c0236e = new C0236e(this);
        this.f770a = c0236e;
        c0236e.m26788e(attributeSet, i);
        C0259n c0259n = new C0259n(this);
        this.f771b = c0259n;
        c0259n.m26661m(attributeSet, i);
        c0259n.m26672b();
        this.f772c = new C0257m(this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0236e c0236e = this.f770a;
        if (c0236e != null) {
            c0236e.m26791b();
        }
        C0259n c0259n = this.f771b;
        if (c0259n != null) {
            c0259n.m26672b();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public ColorStateList getSupportBackgroundTintList() {
        C0236e c0236e = this.f770a;
        if (c0236e != null) {
            return c0236e.m26790c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0236e c0236e = this.f770a;
        if (c0236e != null) {
            return c0236e.m26789d();
        }
        return null;
    }

    @Override // android.widget.EditText, android.widget.TextView
    /* renamed from: getText */
    public Editable mo27601getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0257m c0257m;
        return (Build.VERSION.SDK_INT >= 28 || (c0257m = this.f772c) == null) ? super.getTextClassifier() : c0257m.m26680a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0243h.m26733a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0236e c0236e = this.f770a;
        if (c0236e != null) {
            c0236e.m26787f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0236e c0236e = this.f770a;
        if (c0236e != null) {
            c0236e.m26786g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0507i.m25455s(this, callback));
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0236e c0236e = this.f770a;
        if (c0236e != null) {
            c0236e.m26784i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0236e c0236e = this.f770a;
        if (c0236e != null) {
            c0236e.m26783j(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0259n c0259n = this.f771b;
        if (c0259n != null) {
            c0259n.m26657q(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0257m c0257m;
        if (Build.VERSION.SDK_INT >= 28 || (c0257m = this.f772c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0257m.m26679b(textClassifier);
        }
    }
}
