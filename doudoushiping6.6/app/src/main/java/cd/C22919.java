package cd;

import android.app.UiModeManager;
import android.content.Context;
import android.view.Window;
import rxc.internal.operators.CryptoBox;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC22935(23)
/* renamed from: cd.̗̙̖̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22919 extends C22915 {

    /* renamed from: ̖̗̖̗̙̖  reason: not valid java name and contains not printable characters */
    private final UiModeManager f69586;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22919(Context context, Window window, AbstractC22982 r3) {
        super(context, window, r3);
        this.f69586 = (UiModeManager) context.getSystemService(CryptoBox.decrypt("5F0A18113D649BEF"));
    }

    @Override // cd.C22915
    /* renamed from: ̗ */
    Window.Callback mo68787(Window.Callback callback) {
        return new C22925(this, callback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // cd.C22915
    /* renamed from: ̖̙̖̙ */
    public int mo73397(int i) {
        if (i == 0 && this.f69586.getNightMode() == 0) {
            return -1;
        }
        return super.mo73397(i);
    }
}
