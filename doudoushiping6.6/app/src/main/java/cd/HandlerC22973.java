package cd;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* renamed from: cd.̗̙̗̙̖̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class HandlerC22973 extends Handler {

    /* renamed from: ̖̗̙̗̙̗  reason: not valid java name and contains not printable characters */
    private static final int f69692 = 1;

    /* renamed from: ̙̗̖̖̖̗  reason: not valid java name and contains not printable characters */
    private WeakReference<DialogInterface> f69693;

    public HandlerC22973(DialogInterface dialogInterface) {
        this.f69693 = new WeakReference<>(dialogInterface);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            switch (i) {
                case -3:
                case -2:
                case -1:
                    ((DialogInterface.OnClickListener) message.obj).onClick(this.f69693.get(), message.what);
                    return;
                default:
                    return;
            }
        } else {
            ((DialogInterface) message.obj).dismiss();
        }
    }
}
