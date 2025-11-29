package mutil;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.DialogInterface;

/* compiled from: 1PNKPG&KCNQI */
/* renamed from: mutil.　 */
/* loaded from: classes9.dex */
final class DialogInterface$OnClickListenerC2749 implements DialogInterface.OnClickListener {

    /* renamed from: 　 */
    final /* synthetic */ String f2176;

    /* renamed from: ︁ */
    final /* synthetic */ OnlineDialog f2177;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC2749(OnlineDialog onlineDialog, String str) {
        this.f2177 = onlineDialog;
        this.f2176 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Activity activity;
        activity = OnlineDialog.f2175;
        ((ClipboardManager) activity.getSystemService("clipboard")).setText(this.f2176);
    }
}
