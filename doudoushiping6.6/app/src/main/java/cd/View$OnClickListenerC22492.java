package cd;

import android.app.Activity;
import android.view.View;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̗̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnClickListenerC22492 implements View.OnClickListener {
    private int action;

    /* renamed from: ̖̖̙̙̗̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22493 f68289;

    /* renamed from: ̖̖̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    private Activity f68290;

    /* renamed from: ̖̙̙̙̙̗̖  reason: not valid java name and contains not printable characters */
    private String f68291;

    /* renamed from: ̙̖̖̙̖̗̙  reason: not valid java name and contains not printable characters */
    private AlertDialogC22379 f68292;

    public View$OnClickListenerC22492(C22493 r1, String str, int i, Activity activity, AlertDialogC22379 r5) {
        this.f68289 = r1;
        this.f68291 = str;
        this.action = i;
        this.f68290 = activity;
        this.f68292 = r5;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (this.action) {
            case 1:
                C22375.m72681(this.f68290, this.f68291);
                break;
            case 2:
                C22361.m69630(this.f68290, this.f68291);
                break;
            case 3:
                System.exit(0);
                break;
            case 4:
                new C23040(this.f68290).m73461(CryptoBox.decrypt("A83504E0C4D94844A73DAD92F0AFB5AC")).m73458(this.f68291).m73457(CryptoBox.decrypt("8C8CB738F2CD708D")).m73462().m73453();
                break;
        }
        this.f68289.f68294 = true;
        if (this.f68292.isCancelable()) {
            this.f68292.dismiss();
        }
        this.f68289.m72887();
    }
}
