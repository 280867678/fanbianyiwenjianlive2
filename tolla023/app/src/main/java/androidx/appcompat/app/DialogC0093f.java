package androidx.appcompat.app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import p006b.p007a.C0871a;
import p006b.p007a.p014o.AbstractC0902b;
import p006b.p028g.p038l.C1120f;

/* renamed from: androidx.appcompat.app.f */
/* loaded from: classes.dex */
public class DialogC0093f extends Dialog implements AbstractC0067c {

    /* renamed from: a */
    private AbstractC0068d f329a;

    /* renamed from: b */
    private final C1120f.AbstractC1121a f330b = new C0094a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.appcompat.app.f$a */
    /* loaded from: classes.dex */
    public class C0094a implements C1120f.AbstractC1121a {
        C0094a() {
            DialogC0093f.this = r1;
        }

        @Override // p006b.p028g.p038l.C1120f.AbstractC1121a
        /* renamed from: K */
        public boolean mo22802K(KeyEvent keyEvent) {
            return DialogC0093f.this.m27343c(keyEvent);
        }
    }

    public DialogC0093f(Context context, int i) {
        super(context, m27344b(context, i));
        AbstractC0068d m27345a = m27345a();
        m27345a.mo27437E(m27344b(context, i));
        m27345a.mo27380q(null);
    }

    /* renamed from: b */
    private static int m27344b(Context context, int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(C0871a.f4200A, typedValue, true);
            return typedValue.resourceId;
        }
        return i;
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: E */
    public AbstractC0902b mo27346E(AbstractC0902b.AbstractC0903a abstractC0903a) {
        return null;
    }

    /* renamed from: a */
    public AbstractC0068d m27345a() {
        if (this.f329a == null) {
            this.f329a = AbstractC0068d.m27449h(this, this);
        }
        return this.f329a;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m27345a().mo27402d(view, layoutParams);
    }

    /* renamed from: c */
    boolean m27343c(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: d */
    public boolean m27342d(int i) {
        return m27345a().mo27364z(i);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m27345a().mo27378r();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return C1120f.m22804e(this.f330b, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) m27345a().mo27395i(i);
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: i */
    public void mo27341i(AbstractC0902b abstractC0902b) {
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m27345a().mo27384o();
    }

    @Override // androidx.appcompat.app.AbstractC0067c
    /* renamed from: k */
    public void mo27340k(AbstractC0902b abstractC0902b) {
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        m27345a().mo27386n();
        super.onCreate(bundle);
        m27345a().mo27380q(bundle);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        m27345a().mo27368w();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        m27345a().mo27445A(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        m27345a().mo27443B(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m27345a().mo27441C(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        m27345a().mo27435F(getContext().getString(i));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m27345a().mo27435F(charSequence);
    }
}
