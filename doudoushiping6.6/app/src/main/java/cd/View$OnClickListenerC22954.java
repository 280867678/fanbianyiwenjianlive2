package cd;

import android.os.Message;
import android.support.p022v7.app.AlertController;
import android.view.View;

/* renamed from: cd.̗̙̗̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnClickListenerC22954 implements View.OnClickListener {

    /* renamed from: ̖̗̖̖̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertController f69628;

    public View$OnClickListenerC22954(AlertController alertController) {
        this.f69628 = alertController;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Message message;
        if (view == this.f69628.̖̙̗̙̗̖ && this.f69628.̖̙̗̗̖̙ != null) {
            message = Message.obtain(this.f69628.̖̙̗̗̖̙);
        } else if (view != this.f69628.̖̗̙̙̗̙ || this.f69628.̙̖̗̖̗̙ == null) {
            message = (view != this.f69628.̖̗̙̖̙̖ || this.f69628.̖̗̖̖̙̙ == null) ? null : Message.obtain(this.f69628.̖̗̖̖̙̙);
        } else {
            message = Message.obtain(this.f69628.̙̖̗̖̗̙);
        }
        if (message != null) {
            message.sendToTarget();
        }
        this.f69628.mHandler.obtainMessage(1, this.f69628.̖̙̗̖̖̖).sendToTarget();
    }
}
