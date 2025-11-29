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
import androidx.core.widget.C0496i;
import p006b.p007a.C0845a;
import p006b.p028g.p038l.AbstractC1130u;

/* loaded from: classes.dex */
public class AppCompatEditText extends EditText implements AbstractC1130u {

    /* renamed from: a */
    private final C0225e f770a;

    /* renamed from: b */
    private final C0248n f771b;

    /* renamed from: c */
    private final C0246m f772c;

    public AppCompatEditText(Context context) {
        this(context, null);
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C0845a.f4211C);
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet, int i) {
        super(C0224d0.m1149b(context), attributeSet, i);
        C0211b0.m1097a(this, getContext());
        C0225e c0225e = new C0225e(this);
        this.f770a = c0225e;
        c0225e.mo1675e(attributeSet, i);
        C0248n c0248n = new C0248n(this);
        this.f771b = c0248n;
        c0248n.mo1801m(attributeSet, i);
        c0248n.mo1791b();
        this.f772c = new C0246m(this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C0225e c0225e = this.f770a;
        if (c0225e != null) {
            c0225e.mo1672b();
        }
        C0248n c0248n = this.f771b;
        if (c0248n != null) {
            c0248n.mo1791b();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public ColorStateList getSupportBackgroundTintList() {
        C0225e c0225e = this.f770a;
        if (c0225e != null) {
            return c0225e.mo1673c();
        }
        return null;
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0225e c0225e = this.f770a;
        if (c0225e != null) {
            return c0225e.mo1674d();
        }
        return null;
    }

    @Override // android.widget.EditText, android.widget.TextView
    /* renamed from: getText */
    public Editable mo33031getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C0246m c0246m;
        return (Build.VERSION.SDK_INT >= 28 || (c0246m = this.f772c) == null) ? super.getTextClassifier() : c0246m.mo1789a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return C0232h.m1214a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0225e c0225e = this.f770a;
        if (c0225e != null) {
            c0225e.mo1676f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0225e c0225e = this.f770a;
        if (c0225e != null) {
            c0225e.mo1677g(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(C0496i.m2710s(this, callback));
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0225e c0225e = this.f770a;
        if (c0225e != null) {
            c0225e.mo1679i(colorStateList);
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0225e c0225e = this.f770a;
        if (c0225e != null) {
            c0225e.mo1680j(mode);
        }
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0248n c0248n = this.f771b;
        if (c0248n != null) {
            c0248n.mo1805q(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C0246m c0246m;
        if (Build.VERSION.SDK_INT >= 28 || (c0246m = this.f772c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c0246m.mo1790b(textClassifier);
        }
    }
}
