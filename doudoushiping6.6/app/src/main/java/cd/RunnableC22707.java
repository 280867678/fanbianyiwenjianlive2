package cd;

import android.support.p022v7.widget.ActionMenuPresenter;
import android.view.View;

/* renamed from: cd.̗̖̗̖̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22707 implements Runnable {

    /* renamed from: ̗̖̗̖̖̙̖  reason: not valid java name and contains not printable characters */
    private C22712 f68741;

    /* renamed from: ̗̖̗̙̙̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActionMenuPresenter f68742;

    public RunnableC22707(ActionMenuPresenter actionMenuPresenter, C22712 r2) {
        this.f68742 = actionMenuPresenter;
        this.f68741 = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (ActionMenuPresenter.̗̗(this.f68742) != null) {
            ActionMenuPresenter.̗̖(this.f68742).m73219();
        }
        View view = (View) ActionMenuPresenter.̖̙(this.f68742);
        if (!(view == null || view.getWindowToken() == null || !this.f68741.m73160())) {
            this.f68742.̗̙̗̖̗̙̗ = this.f68741;
        }
        this.f68742.̗̙̗̙̗̙̙ = null;
    }
}
