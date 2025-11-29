package cd;

import android.support.p022v7.widget.AbsActionBarView;

/* renamed from: cd.̗̖̙̗̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22767 implements Runnable {

    /* renamed from: ̗̖̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AbsActionBarView f68901;

    public RunnableC22767(AbsActionBarView absActionBarView) {
        this.f68901 = absActionBarView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f68901.showOverflowMenu();
    }
}
