package tencent.p302j;

import android.app.Dialog;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import tencent.p426n.ActionMode;
import tencent.p458o0.KeyEventDispatcher;
import tencent.p643u.C5537c;

/* renamed from: tencent.j.n */
/* loaded from: classes.dex */
public class AppCompatDialog extends Dialog implements AppCompatCallback {

    /* renamed from: a */
    public AppCompatDelegate f11083a;

    /* renamed from: b */
    public final KeyEventDispatcher.AbstractC3599a f11084b;

    /* compiled from: AppCompatDialog.java */
    /* renamed from: tencent.j.n$a */
    /* loaded from: classes.dex */
    public class C2519a implements KeyEventDispatcher.AbstractC3599a {
        public C2519a() {
        }

        @Override // tencent.p458o0.KeyEventDispatcher.AbstractC3599a
        /* renamed from: c */
        public boolean mo6562c(KeyEvent keyEvent) {
            return AppCompatDialog.this.m7995b(keyEvent);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AppCompatDialog(android.content.Context r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 2130968932(0x7f040164, float:1.7546532E38)
            if (r6 != 0) goto L15
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L16
        L15:
            r2 = r6
        L16:
            r4.<init>(r5, r2)
            tencent.j.n$a r2 = new tencent.j.n$a
            r2.<init>()
            r4.f11084b = r2
            tencent.j.h r2 = r4.m7996a()
            if (r6 != 0) goto L34
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L34:
            r2.mo8005y(r6)
            r5 = 0
            r2.mo8017l(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p302j.AppCompatDialog.<init>(android.content.Context, int):void");
    }

    /* renamed from: a */
    public AppCompatDelegate m7996a() {
        if (this.f11083a == null) {
            C5537c<WeakReference<AppCompatDelegate>> cVar = AppCompatDelegate.f11008a;
            this.f11083a = new AppCompatDelegateImpl(getContext(), getWindow(), this, this);
        }
        return this.f11083a;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m7996a().mo8026c(view, layoutParams);
    }

    /* renamed from: b */
    public boolean m7995b(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: c */
    public boolean m7994c(int i) {
        return m7996a().mo8010t(i);
    }

    @Override // tencent.p302j.AppCompatCallback
    /* renamed from: d */
    public void mo7993d(ActionMode aVar) {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        m7996a().mo8016m();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return KeyEventDispatcher.m6563b(this.f11084b, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // tencent.p302j.AppCompatCallback
    /* renamed from: f */
    public void mo7992f(ActionMode aVar) {
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i) {
        return (T) m7996a().mo8024e(i);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        m7996a().mo8019j();
    }

    @Override // tencent.p302j.AppCompatCallback
    /* renamed from: k */
    public ActionMode mo7991k(ActionMode.AbstractC3324a aVar) {
        return null;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        m7996a().mo8020i();
        super.onCreate(bundle);
        m7996a().mo8017l(bundle);
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        m7996a().mo8011r();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        m7996a().mo8009u(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        m7996a().mo8004z(charSequence);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        m7996a().mo8008v(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m7996a().mo8007w(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        m7996a().mo8004z(getContext().getString(i));
    }
}
