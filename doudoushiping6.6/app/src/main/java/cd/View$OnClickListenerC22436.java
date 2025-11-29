package cd;

import android.app.Activity;
import android.view.View;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̖̖̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnClickListenerC22436 implements View.OnClickListener {
    private int action;

    /* renamed from: ̖̖̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    private Activity f68077;

    /* renamed from: ̖̙̙̙̙̗̖  reason: not valid java name and contains not printable characters */
    private String f68078;

    /* renamed from: ̙̖̖̙̖̗̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22431 f68079;

    public View$OnClickListenerC22436(C22431 r1, String str, int i, Activity activity) {
        this.f68079 = r1;
        this.f68078 = str;
        this.action = i;
        this.f68077 = activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (this.action) {
            case 1:
                C22375.m72681(this.f68077, this.f68078);
                return;
            case 2:
                C22361.m69630(this.f68077, this.f68078);
                return;
            case 3:
                System.exit(0);
                return;
            case 4:
                new C23040(this.f68077).m73461(CryptoBox.decrypt("A83504E0C4D94844A73DAD92F0AFB5AC")).m73458(this.f68078).m73457(CryptoBox.decrypt("8C8CB738F2CD708D")).m73462().m73453();
                return;
            default:
                return;
        }
    }
}
