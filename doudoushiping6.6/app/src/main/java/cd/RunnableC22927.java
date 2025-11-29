package cd;

import android.support.p019v4.view.ViewCompat;
import android.support.v7.app.AppCompatDelegateImplV9;

/* renamed from: cd.̗̙̖̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22927 implements Runnable {

    /* renamed from: ̖̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AppCompatDelegateImplV9 f69596;

    public RunnableC22927(AppCompatDelegateImplV9 appCompatDelegateImplV9) {
        this.f69596 = appCompatDelegateImplV9;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f69596.̖̗̖̗̗̗.showAtLocation(this.f69596.̖̗̖̗̗̙, 55, 0, 0);
        this.f69596.̖̗̖̙̙();
        if (this.f69596.̙̙̖̗̗()) {
            this.f69596.̖̗̖̗̗̙.setAlpha(0.0f);
            AppCompatDelegateImplV9 appCompatDelegateImplV9 = this.f69596;
            appCompatDelegateImplV9.̖̗̖̗̗̖ = ViewCompat.animate(appCompatDelegateImplV9.̖̗̖̗̗̙).alpha(1.0f);
            this.f69596.̖̗̖̗̗̖.setListener(new C22934(this));
            return;
        }
        this.f69596.̖̗̖̗̗̙.setAlpha(1.0f);
        this.f69596.̖̗̖̗̗̙.setVisibility(0);
    }
}
