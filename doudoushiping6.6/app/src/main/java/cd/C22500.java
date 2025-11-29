package cd;

import com.cloudinject.CustomDialog;
import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;

@Dex2C
/* renamed from: cd.̖̗̗̙̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22500 {

    /* renamed from: ̙̖̖̙̖̗̗  reason: not valid java name and contains not printable characters */
    private static C22500 f68316;

    /* renamed from: ̖̖̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    private boolean f68317 = false;

    /* renamed from: ̗̗̙̖̖̗  reason: not valid java name and contains not printable characters */
    public static C22500 m72896() {
        if (f68316 == null) {
            f68316 = new C22500();
        }
        return f68316;
    }

    /* renamed from: ̗ */
    public void m69359(C22466 r2) {
        if (!this.f68317) {
            this.f68317 = true;
            CustomDialog.m57181(App.m73469(), r2.m72837());
        }
    }
}
