package cd;

import android.support.p022v7.widget.ScrollingTabContainerView;
import android.view.View;

/* renamed from: cd.̖̙̙̙̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22661 implements Runnable {

    /* renamed from: ̗̗̗̙̗̖̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ScrollingTabContainerView f68566;

    /* renamed from: ̗̗̗̙̗̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View f68567;

    public RunnableC22661(ScrollingTabContainerView scrollingTabContainerView, View view) {
        this.f68566 = scrollingTabContainerView;
        this.f68567 = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f68566.smoothScrollTo(this.f68567.getLeft() - ((this.f68566.getWidth() - this.f68567.getWidth()) / 2), 0);
        this.f68566.̗̗̗̙̖̗̙ = null;
    }
}
