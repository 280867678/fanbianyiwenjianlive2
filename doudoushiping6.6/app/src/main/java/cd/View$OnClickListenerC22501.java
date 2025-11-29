package cd;

import android.app.Activity;
import android.app.AlertDialog;
import android.view.View;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̗̙̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnClickListenerC22501 implements View.OnClickListener {
    private int action;

    /* renamed from: ̖̖̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    private Activity f68318;

    /* renamed from: ̖̙̖̖̙̗̖  reason: not valid java name and contains not printable characters */
    private AlertDialog f68319;

    /* renamed from: ̖̙̙̙̙̗̖  reason: not valid java name and contains not printable characters */
    private String f68320;

    /* renamed from: ̙̖̖̖̗̖̙  reason: not valid java name and contains not printable characters */
    private C22467 f68321;

    /* renamed from: ̙̖̙̙̖̗̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22502 f68322;

    public View$OnClickListenerC22501(C22502 r1, C22467 r2, String str, int i, Activity activity, AlertDialog alertDialog) {
        this.f68322 = r1;
        this.f68320 = str;
        this.f68321 = r2;
        this.action = i;
        this.f68318 = activity;
        this.f68319 = alertDialog;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (this.action) {
            case 1:
                C22375.m72681(this.f68318, this.f68320);
                break;
            case 2:
                C22361.m69630(this.f68318, this.f68320);
                break;
            case 3:
                System.exit(0);
                break;
            case 4:
                new C23040(this.f68318).m73461(CryptoBox.decrypt("A83504E0C4D94844A73DAD92F0AFB5AC")).m73458(this.f68320).m73457(CryptoBox.decrypt("8C8CB738F2CD708D")).m73462().m73453();
                break;
        }
        C22489.m72880(C22357.m72639(this.f68321.getMessage()));
        this.f68322.f68324 = true;
        this.f68319.dismiss();
        this.f68322.m72898();
    }
}
