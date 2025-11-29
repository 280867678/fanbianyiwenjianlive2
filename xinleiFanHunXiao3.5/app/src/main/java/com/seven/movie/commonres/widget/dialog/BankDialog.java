package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import java.util.List;

/* loaded from: classes10.dex */
public class BankDialog extends Dialog {
    public String bankName;
    public List<BankInfop> mBankInfops;
    public CallBack onCallBack;
    public BankInfop selectedBankInfo;
    public TextView tvTile;
    public WheelView wvBank;

    /* loaded from: classes10.dex */
    public interface CallBack {
        void onSelect(BankInfop bankInfop);
    }

    public BankDialog(@NonNull Context context) {
        super(context, C4053R.C4061style.dialog_wallet);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_bank);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 80;
        window.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        initView();
    }

    private void initView() {
        this.wvBank = (WheelView) findViewById(C4053R.C4058id.wv_address_bank);
        this.tvTile = (TextView) findViewById(C4053R.C4058id.tv_title);
        TextView textView = this.tvTile;
        List<BankInfop> list = this.mBankInfops;
        textView.setText((list == null || list.size() <= 0) ? "" : this.mBankInfops.get(0).getBankName());
        this.wvBank.setOffset(2);
        this.wvBank.setWidth((int) DeviceUtils.getScreenWidth(getContext()));
        this.wvBank.setOnWheelViewListener(new WheelView.OnWheelViewListener<BankInfop>() { // from class: com.seven.movie.commonres.widget.dialog.BankDialog.1
            public void onSelected(int i, BankInfop bankInfop) {
                BankDialog.this.bankName = bankInfop.getBankName();
                BankDialog bankDialog = BankDialog.this;
                bankDialog.tvTile.setText(bankDialog.bankName);
                BankDialog.this.selectedBankInfo = bankInfop;
            }

            public String setText(BankInfop bankInfop) {
                return bankInfop != null ? bankInfop.getBankName() : "";
            }
        });
        List<BankInfop> list2 = this.mBankInfops;
        if (list2 != null && list2.size() > 0) {
            this.wvBank.setItems(this.mBankInfops);
            this.selectedBankInfo = this.mBankInfops.get(0);
            this.tvTile.setText(this.mBankInfops.get(0).getBankName());
            this.bankName = this.mBankInfops.get(0).getBankName();
        }
        findViewById(C4053R.C4058id.tv_address_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$BankDialog$xsD26kMsi3yXovLwC456doSppcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankDialog.this.lambda$initView$0$BankDialog(view);
            }
        });
        findViewById(C4053R.C4058id.tv_address_ok).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$BankDialog$ehjEFP_83b67AwWMmAqgsslWrus
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankDialog.this.lambda$initView$1$BankDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$BankDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$BankDialog(View view) {
        CallBack callBack = this.onCallBack;
        if (callBack != null) {
            BankInfop bankInfop = this.selectedBankInfo;
            if (bankInfop != null) {
                callBack.onSelect(bankInfop);
            }
            dismiss();
        }
    }

    public void setData(List<BankInfop> list) {
        this.mBankInfops = list;
        WheelView wheelView = this.wvBank;
        if (wheelView != null) {
            wheelView.setItems(list);
            this.bankName = list.get(0).getBankName();
            this.tvTile.setText((list == null || list.size() <= 0) ? "" : list.get(0).getBankName());
        }
    }

    public void setOnCallBack(CallBack callBack) {
        this.onCallBack = callBack;
    }
}
