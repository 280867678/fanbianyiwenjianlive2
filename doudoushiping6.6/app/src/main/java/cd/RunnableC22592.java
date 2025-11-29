package cd;

import android.support.p022v7.widget.SearchView;

/* renamed from: cd.̖̙̗̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22592 implements Runnable {

    /* renamed from: ̖̖̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ SearchView f68464;

    public RunnableC22592(SearchView searchView) {
        this.f68464 = searchView;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f68464.̗̗̗̗̙̗̖ != null && (this.f68464.̗̗̗̗̙̗̖ instanceof View$OnClickListenerC22623)) {
            this.f68464.̗̗̗̗̙̗̖.changeCursor(null);
        }
    }
}
