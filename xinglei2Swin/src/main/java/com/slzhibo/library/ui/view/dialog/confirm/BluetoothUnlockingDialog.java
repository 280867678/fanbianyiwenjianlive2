package com.slzhibo.library.ui.view.dialog.confirm;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;

public class BluetoothUnlockingDialog extends BaseDialogFragment {
    private OnClickListener onClickListener;

    public static BluetoothUnlockingDialog newInstance(OnClickListener onClickListener) {
        BluetoothUnlockingDialog bluetoothUnlockingDialog = new BluetoothUnlockingDialog();
        bluetoothUnlockingDialog.setOnClickListener(onClickListener);
        return bluetoothUnlockingDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_ml_dialog_bluetooth_unlocking;
    }

    public void initView(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_sure);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_cancel);
        view.findViewById(R.id.tv_cancel).setOnClickListener(new -$$Lambda$BluetoothUnlockingDialog$aDRJyg9T6kdHQz1WGqxXB12ZbRw());
        textView.setOnClickListener(new -$$Lambda$BluetoothUnlockingDialog$4uo_hlbm6Lt_9fiUQqxMR2P8sac());
        textView2.setOnClickListener(new -$$Lambda$BluetoothUnlockingDialog$HC3bgISnEbX_dN2w-2fVYKjX-2c());
    }

    public /* synthetic */ void lambda$initView$0$BluetoothUnlockingDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$BluetoothUnlockingDialog(View view) {
        if (this.onClickListener != null) {
            dismiss();
            this.onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$2$BluetoothUnlockingDialog(View view) {
        dismiss();
    }

    public OnClickListener getOnClickListener() {
        return this.onClickListener;
    }

    private void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }
}
