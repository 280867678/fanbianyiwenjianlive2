package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import p006b.p007a.C0863a;
import p006b.p007a.p014o.AbstractC0894b;
import p006b.p028g.p038l.C1112f;

/* renamed from: androidx.appcompat.app.f */
/* loaded from: classes.dex */
public class DialogC0093f extends Dialog implements AbstractC0067c {

    /* renamed from: a */
    private AbstractC0068d f329a;

    /* renamed from: b */
    private final C1112f.AbstractC1113a f330b = new C0094a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.app.f$a */
    /* loaded from: classes.dex */
    public class C0094a implements C1112f.AbstractC1113a {
        C0094a() {
            DialogC0093f.this = r1;
        }

        @Override // p006b.p028g.p038l.C1112f.AbstractC1113a
        /* renamed from: D */
        public boolean mo21757D(KeyEvent keyEvent) {
            return DialogC0093f.this.m26309c(keyEvent);
        }
    }

    public DialogC0093f(Context context, int i) {
        super(context, m26310b(context, i));
        AbstractC0068d m26311a = m26311a();
        m26311a.mo26402E(m26310b(context, i));
        m26311a.mo26345q(null);
    }

    /* renamed from: b */
    private static int m26310b(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(C0863a.f4215A, typedValue, true);
            return typedValue.resourceId;
        }
        return i;
    }

    /* renamed from: a */
    public AbstractC0068d m26311a() {
        if (this.f329a == null) {
            this.f329a = AbstractC0068d.m26414h(this, this);
        }
        return this.f329a;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m26311a().mo26367d(view, layoutParams);
    }

    /* renamed from: c */
    boolean m26309c(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: d */
    public boolean m26308d(int i) {
        return m26311a().mo26329z(i);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m26311a().mo26343r();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C1112f.m21759e(this.f330b, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) m26311a().mo26360i(i);
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: h */
    public void mo26307h(AbstractC0894b abstractC0894b) {
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m26311a().mo26349o();
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: j */
    public void mo26306j(AbstractC0894b abstractC0894b) {
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        m26311a().mo26351n();
        super.onCreate(bundle);
        m26311a().mo26345q(bundle);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        m26311a().mo26333w();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        m26311a().mo26410A(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        m26311a().mo26408B(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m26311a().mo26406C(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        m26311a().mo26400F(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m26311a().mo26400F(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: y */
    public AbstractC0894b mo26305y(AbstractC0894b.AbstractC0895a abstractC0895a) {
        return null;
    }
}
