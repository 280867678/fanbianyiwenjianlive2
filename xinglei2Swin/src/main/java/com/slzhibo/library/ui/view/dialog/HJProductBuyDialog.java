package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.OnHJProductCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.RxViewUtils;

public class HJProductBuyDialog extends BaseDialogFragment {
    private OnHJProductCallback onHJProductCallback;

    public double getWidthScale() {
        return 0.0d;
    }

    public static HJProductBuyDialog newInstance(OnHJProductCallback onHJProductCallback) {
        Bundle bundle = new Bundle();
        Fragment hJProductBuyDialog = new HJProductBuyDialog();
        hJProductBuyDialog.setArguments(bundle);
        hJProductBuyDialog.setOnHJProductCallback(onHJProductCallback);
        return hJProductBuyDialog;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_hj_product_buy;
    }

    protected void initView(View view) {
        view.findViewById(R.id.iv_close).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                HJProductBuyDialog.this.dismiss();
            }
        });
        view.findViewById(R.id.tv_think).setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                HJProductBuyDialog.this.dismiss();
            }
        });
        RxViewUtils.getInstance().throttleFirst(view.findViewById(R.id.iv_buy), 500, new -$$Lambda$HJProductBuyDialog$0kS58AE2Q6oYgj1y47c22tHQA-Q());
    }

    public /* synthetic */ void lambda$initView$0$HJProductBuyDialog(Object obj) {
        if (this.onHJProductCallback != null) {
            dismiss();
            this.onHJProductCallback.onBuyProductClickListener();
        }
    }

    public void setOnHJProductCallback(OnHJProductCallback onHJProductCallback) {
        this.onHJProductCallback = onHJProductCallback;
    }
}
