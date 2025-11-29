package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import p006b.p007a.C0845a;
import p006b.p007a.p014o.AbstractC0876b;
import p006b.p028g.p038l.C1094f;

/* renamed from: androidx.appcompat.app.f */
/* loaded from: classes.dex */
public class DialogC0083f extends Dialog implements AbstractC0057c {

    /* renamed from: a */
    private AbstractC0058d f329a;

    /* renamed from: b */
    private final C1094f.AbstractC1095a f330b = new C0084a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.app.f$a */
    /* loaded from: classes.dex */
    public class C0084a implements C1094f.AbstractC1095a {
        C0084a() {
            DialogC0083f.this = r1;
        }

        @Override // p006b.p028g.p038l.C1094f.AbstractC1095a
        /* renamed from: D */
        public boolean mo382D(KeyEvent keyEvent) {
            return DialogC0083f.this.mo371c(keyEvent);
        }
    }

    public DialogC0083f(Context context, int i) {
        super(context, m354b(context, i));
        AbstractC0058d mo369a = mo369a();
        mo369a.mo277E(m354b(context, i));
        mo369a.mo289q(null);
    }

    /* renamed from: b */
    private static int m354b(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(C0845a.f4209A, typedValue, true);
            return typedValue.resourceId;
        }
        return i;
    }

    /* renamed from: a */
    public AbstractC0058d mo369a() {
        if (this.f329a == null) {
            this.f329a = AbstractC0058d.m203h(this, this);
        }
        return this.f329a;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        mo369a().mo279d(view, layoutParams);
    }

    /* renamed from: c */
    boolean mo371c(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: d */
    public boolean mo372d(int i) {
        return mo369a().mo296z(i);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        mo369a().mo290r();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C1094f.m6084e(this.f330b, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) mo369a().mo282i(i);
    }

    @Override // androidx.appcompat.app.AbstractC0057c
    /* renamed from: h */
    public void mo190h(AbstractC0876b abstractC0876b) {
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        mo369a().mo287o();
    }

    @Override // androidx.appcompat.app.AbstractC0057c
    /* renamed from: j */
    public void mo192j(AbstractC0876b abstractC0876b) {
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        mo369a().mo286n();
        super.onCreate(bundle);
        mo369a().mo289q(bundle);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        mo369a().mo295w();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        mo369a().mo273A(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        mo369a().mo274B(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        mo369a().mo275C(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        mo369a().mo278F(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        mo369a().mo278F(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0057c
    /* renamed from: y */
    public AbstractC0876b mo222y(AbstractC0876b.AbstractC0877a abstractC0877a) {
        return null;
    }
}
