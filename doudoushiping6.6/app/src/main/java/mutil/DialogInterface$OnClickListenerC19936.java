package mutil;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.DialogInterface;

/* compiled from: 1PNKPG&KCNQI */
/* renamed from: mutil.　 */
/* loaded from: classes8.dex */
final class DialogInterface$OnClickListenerC19936 implements DialogInterface.OnClickListener {

    /* renamed from: 　 */
    final /* synthetic */ String f61150;

    /* renamed from: ︁ */
    final /* synthetic */ OnlineDialog f61151;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC19936(OnlineDialog onlineDialog, String str) {
        this.f61151 = onlineDialog;
        this.f61150 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Activity activity;
        activity = OnlineDialog.f61149;
        ((ClipboardManager) activity.getSystemService("clipboard")).setText(this.f61150);
    }
}
