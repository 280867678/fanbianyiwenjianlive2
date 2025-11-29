package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager.LayoutParams;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.widget.WheelView;
import com.seven.movie.commonres.widget.WheelView.OnWheelViewListener;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import java.util.List;

public class BankDialog extends Dialog {
    public String bankName;
    public List<BankInfop> mBankInfops;
    public CallBack onCallBack;
    public BankInfop selectedBankInfo;
    public TextView tvTile;
    public WheelView wvBank;

    public interface CallBack {
        void onSelect(BankInfop bankInfop);
    }

    public BankDialog(@NonNull Context context) {
        super(context, R$style.dialog_wallet);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_bank);
        bundle = getWindow();
        LayoutParams attributes = bundle.getAttributes();
        attributes.width = -1;
        attributes.gravity = 80;
        bundle.setAttributes(attributes);
        setCanceledOnTouchOutside(true);
        initView();
    }

    private void initView() {
        this.wvBank = (WheelView) findViewById(R$id.wv_address_bank);
        this.tvTile = (TextView) findViewById(R$id.tv_title);
        TextView textView = this.tvTile;
        List list = this.mBankInfops;
        CharSequence bankName = (list == null || list.size() <= 0) ? "" : ((BankInfop) this.mBankInfops.get(0)).getBankName();
        textView.setText(bankName);
        this.wvBank.setOffset(2);
        this.wvBank.setWidth((int) DeviceUtils.getScreenWidth(getContext()));
        this.wvBank.setOnWheelViewListener(new OnWheelViewListener<BankInfop>() {
            public void onSelected(int i, BankInfop bankInfop) {
                BankDialog.this.bankName = bankInfop.getBankName();
                i = BankDialog.this;
                i.tvTile.setText(i.bankName);
                BankDialog.this.selectedBankInfo = bankInfop;
            }

            public String setText(BankInfop bankInfop) {
                return bankInfop != null ? bankInfop.getBankName() : "";
            }
        });
        List list2 = this.mBankInfops;
        if (list2 != null && list2.size() > 0) {
            this.wvBank.setItems(this.mBankInfops);
            this.selectedBankInfo = (BankInfop) this.mBankInfops.get(0);
            this.tvTile.setText(((BankInfop) this.mBankInfops.get(0)).getBankName());
            this.bankName = ((BankInfop) this.mBankInfops.get(0)).getBankName();
        }
        findViewById(R$id.tv_address_cancel).setOnClickListener(new -$$Lambda$BankDialog$xsD26kMsi3yXovLwC456doSppcg());
        findViewById(R$id.tv_address_ok).setOnClickListener(new -$$Lambda$BankDialog$ehjEFP_83b67AwWMmAqgsslWrus());
    }

    public /* synthetic */ void lambda$initView$0$BankDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$BankDialog(View view) {
        view = this.onCallBack;
        if (view != null) {
            BankInfop bankInfop = this.selectedBankInfo;
            if (bankInfop != null) {
                view.onSelect(bankInfop);
            }
            dismiss();
        }
    }

    public void setData(List<BankInfop> list) {
        this.mBankInfops = list;
        WheelView wheelView = this.wvBank;
        if (wheelView != null) {
            wheelView.setItems(list);
            this.bankName = ((BankInfop) list.get(0)).getBankName();
            TextView textView = this.tvTile;
            list = (list == null || list.size() <= 0) ? "" : ((BankInfop) list.get(0)).getBankName();
            textView.setText(list);
        }
    }

    public void setOnCallBack(CallBack callBack) {
        this.onCallBack = callBack;
    }
}
