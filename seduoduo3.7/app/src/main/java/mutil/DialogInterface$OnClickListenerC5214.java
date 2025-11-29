package mutil;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.DialogInterface;

/* compiled from: 1PNKPG&KCNQI */
/* renamed from: mutil.　 */
/* loaded from: classes4.dex */
final class DialogInterface$OnClickListenerC5214 implements DialogInterface.OnClickListener {

    /* renamed from: 　 */
    final /* synthetic */ String f41098;

    /* renamed from: ︁ */
    final /* synthetic */ OnlineDialog f41099;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC5214(OnlineDialog onlineDialog, String str) {
        this.f41099 = onlineDialog;
        this.f41098 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Activity activity;
        activity = OnlineDialog.f41097;
        ((ClipboardManager) activity.getSystemService("clipboard")).setText(this.f41098);
    }
}
