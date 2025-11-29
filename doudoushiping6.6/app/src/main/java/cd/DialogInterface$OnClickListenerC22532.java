package cd;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import com.cloudinject.CustomDialog;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̙̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class DialogInterface$OnClickListenerC22532 implements DialogInterface.OnClickListener {

    /* renamed from: ̖̙̖̙̙̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ CustomDialog f68380;

    /* renamed from: ̖̙̖̙̙̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ String f68381;

    public DialogInterface$OnClickListenerC22532(CustomDialog customDialog, String str) {
        this.f68380 = customDialog;
        this.f68381 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Activity activity;
        activity = CustomDialog.f69783;
        ((ClipboardManager) activity.getSystemService(CryptoBox.decrypt("2DE9081F7D1FE6F61DD4DF4DBBC0D714"))).setText(this.f68381);
    }
}
