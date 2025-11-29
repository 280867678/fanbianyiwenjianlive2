package cd;

import android.support.p022v7.widget.ActionBarOverlayLayout;

/* renamed from: cd.̗̖̙̙̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22782 implements Runnable {

    /* renamed from: ̗̙̗̖̗̙̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActionBarOverlayLayout f68917;

    public RunnableC22782(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.f68917 = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f68917.̗̙̖̖̖̖();
        ActionBarOverlayLayout actionBarOverlayLayout = this.f68917;
        actionBarOverlayLayout.̗̖̗̙̙̗̙ = actionBarOverlayLayout.̗̖̗̖̖̖̙.animate().translationY(-this.f68917.̗̖̗̖̖̖̙.getHeight()).setListener(this.f68917.̗̙̗̙̙̙̖);
    }
}
