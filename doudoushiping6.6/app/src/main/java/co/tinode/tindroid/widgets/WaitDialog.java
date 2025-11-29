package co.tinode.tindroid.widgets;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import co.tinode.tindroid.C1528R;

/* loaded from: classes2.dex */
public class WaitDialog extends Dialog {
    public WaitDialog(@AbstractC0208af Context context) {
        super(context, C1528R.style.ui_dialogwait);
    }

    public WaitDialog(@AbstractC0208af Context context, int i) {
        super(context, i);
    }

    public WaitDialog(@AbstractC0208af Context context, boolean z, @AbstractC0209ag DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    public void hideDialog() {
        dismiss();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1528R.C1532layout.ui_layout_waitdialog);
        setCancelable(true);
        setCanceledOnTouchOutside(false);
    }

    public void showDialog() {
        show();
    }
}
