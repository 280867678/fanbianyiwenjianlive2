package cd;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.cloudinject.feature.App;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̗̗̙̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnClickListenerC22504 implements View.OnClickListener {
    private int action;
    private Context mContext;

    /* renamed from: ̖̙̙̙̙̗̖  reason: not valid java name and contains not printable characters */
    private String f68327;

    /* renamed from: ̙̖̙̖̖̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22506 f68328;

    public View$OnClickListenerC22504(C22506 r1, String str, int i, Context context) {
        this.f68328 = r1;
        this.f68327 = str;
        this.action = i;
        this.mContext = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (this.action) {
            case 0:
                C22361.m69630(App.getContext(), this.f68327);
                return;
            case 1:
                C22375.m72681(App.getContext(), this.f68327);
                return;
            case 2:
                Context context = App.getContext();
                C22361.m69630(context, CryptoBox.decrypt("805DC61EDA235195735FE6997D63C1417D38820AE9BFCA2D0FAE09C2953C63C22E5DC81493039CCE") + this.f68327 + CryptoBox.decrypt("4D3F65F5ECC02D476B33A5FD0F8DF4AB5F257421ADA891333F04A3D48C4178BE"));
                return;
            case 3:
                C22368.m72669(this.f68327);
                Toast.makeText(App.getContext(), CryptoBox.decrypt("9717D0C529424CB872339577454CCE1D"), 0).show();
                return;
            default:
                return;
        }
    }
}
