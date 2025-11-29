package cd;

import android.support.p022v7.widget.DropDownListView;

/* renamed from: cd.̖̙̙̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22628 implements Runnable {

    /* renamed from: ̗̗̙̗̖̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ DropDownListView f68517;

    private RunnableC22628(DropDownListView dropDownListView) {
        this.f68517 = dropDownListView;
    }

    @Override // java.lang.Runnable
    public void run() {
        DropDownListView.̗(this.f68517, null);
        this.f68517.drawableStateChanged();
    }

    public void cancel() {
        DropDownListView.̗(this.f68517, null);
        this.f68517.removeCallbacks(this);
    }

    /* renamed from: ̗̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    public void m72973() {
        this.f68517.post(this);
    }
}
