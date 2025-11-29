package cd;

import android.support.p022v7.app.AlertController;
import android.view.View;

/* renamed from: cd.̗̙̗̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class RunnableC22965 implements Runnable {

    /* renamed from: ̖̗̖̖̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertController f69679;

    /* renamed from: ̖̗̖̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View f69680;

    /* renamed from: ̙̖̗̗̗̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ View f69681;

    public RunnableC22965(AlertController alertController, View view, View view2) {
        this.f69679 = alertController;
        this.f69680 = view;
        this.f69681 = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertController.̗(this.f69679.̖̙̗̙̖̖, this.f69680, this.f69681);
    }
}
