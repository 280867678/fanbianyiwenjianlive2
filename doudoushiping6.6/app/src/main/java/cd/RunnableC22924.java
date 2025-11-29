package cd;

import android.support.v7.app.AppCompatDelegateImplV9;

/* renamed from: cd.̗̙̖̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22924 implements Runnable {

    /* renamed from: ̖̗̗̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AppCompatDelegateImplV9 f69594;

    public RunnableC22924(AppCompatDelegateImplV9 appCompatDelegateImplV9) {
        this.f69594 = appCompatDelegateImplV9;
    }

    @Override // java.lang.Runnable
    public void run() {
        if ((this.f69594.̖̗̗̙̗̙ & 1) != 0) {
            this.f69594.̖̖̙̗(0);
        }
        if ((this.f69594.̖̗̗̙̗̙ & 4096) != 0) {
            this.f69594.̖̖̙̗(108);
        }
        AppCompatDelegateImplV9 appCompatDelegateImplV9 = this.f69594;
        appCompatDelegateImplV9.̖̗̗̖̗̙ = false;
        appCompatDelegateImplV9.̖̗̗̙̗̙ = 0;
    }
}
