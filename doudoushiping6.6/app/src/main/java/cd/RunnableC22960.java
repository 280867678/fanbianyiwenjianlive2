package cd;

import android.support.p022v7.app.AlertController;
import android.view.View;

/* renamed from: cd.̗̙̗̗̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22960 implements Runnable {

    /* renamed from: ̖̗̖̖̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertController f69635;

    /* renamed from: ̖̗̖̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View f69636;

    /* renamed from: ̙̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View f69637;

    public RunnableC22960(AlertController alertController, View view, View view2) {
        this.f69635 = alertController;
        this.f69636 = view;
        this.f69637 = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertController.̗(this.f69635.̙̙̗̗̙̖, this.f69636, this.f69637);
    }
}
