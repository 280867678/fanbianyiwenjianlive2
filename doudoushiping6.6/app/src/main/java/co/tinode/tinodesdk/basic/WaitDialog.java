package co.tinode.tinodesdk.basic;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import co.tinode.tinodesdk.C1908R;

/* loaded from: classes2.dex */
public class WaitDialog extends Dialog {
    public WaitDialog(@AbstractC0208af Context context) {
        super(context, C1908R.style.jccoure_ui_dialogwait);
    }

    public WaitDialog(@AbstractC0208af Context context, int i) {
        super(context, i);
    }

    protected WaitDialog(@AbstractC0208af Context context, boolean z, @AbstractC0209ag DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1908R.C1912layout.jccore_ui_layout_waitdialog);
        setCancelable(true);
        setCanceledOnTouchOutside(false);
    }

    public void showDialog() {
        show();
    }

    public void hideDialog() {
        dismiss();
    }
}
