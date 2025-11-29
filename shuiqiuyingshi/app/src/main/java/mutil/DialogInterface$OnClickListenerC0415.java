package mutil;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.DialogInterface;

/* compiled from: 1PNKPG&KCNQI */
/* renamed from: mutil.　  reason: contains not printable characters */
/* loaded from: classes8.dex */
final class DialogInterface$OnClickListenerC0415 implements DialogInterface.OnClickListener {

    /* renamed from: 　  reason: not valid java name and contains not printable characters */
    final /* synthetic */ String f734;

    /* renamed from: ︁  reason: not valid java name and contains not printable characters */
    final /* synthetic */ OnlineDialog f735;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogInterface$OnClickListenerC0415(OnlineDialog onlineDialog, String str) {
        this.f735 = onlineDialog;
        this.f734 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Activity activity;
        activity = OnlineDialog.f733;
        ((ClipboardManager) activity.getSystemService("clipboard")).setText(this.f734);
    }
}
