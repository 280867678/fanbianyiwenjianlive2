package com.seven.movie.commonres.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;

public class WithDrawMoneyDialog {
    private Dialog bottomDialog;
    private Context context;
    private float costMoney;
    private float intoMoney;
    private OnClickListener onClickListener;
    private RelativeLayout rl_shut;
    private TextView tv_application_with;
    private TextView tv_confirm;
    private TextView tv_cost;
    private TextView tv_price;
    private float withMoney;

    public WithDrawMoneyDialog(Context context) {
        this.context = context;
        initData();
    }

    public void initData() {
        this.bottomDialog = new Dialog(this.context, R$style.Dialog_base);
        View inflate = LayoutInflater.from(this.context).inflate(R$layout.dialog_bottom_withdraw, null);
        this.bottomDialog.setContentView(inflate);
        initView(inflate);
        this.bottomDialog.getWindow().setGravity(80);
        this.bottomDialog.getWindow().setWindowAnimations(R$style.dialogWindowAnim);
    }

    public void initView(View view) {
        this.tv_application_with = (TextView) view.findViewById(R$id.tv_application_with);
        this.tv_cost = (TextView) view.findViewById(R$id.tv_cost);
        this.tv_price = (TextView) view.findViewById(R$id.tv_price);
        this.tv_confirm = (TextView) view.findViewById(R$id.tv_confirm);
        String str = "+%.2f元";
        this.tv_application_with.setText(String.format(str, new Object[]{Float.valueOf(this.withMoney)}));
        this.tv_cost.setText(String.format("-%.2f元", new Object[]{Float.valueOf(this.costMoney)}));
        this.tv_price.setText(String.format(str, new Object[]{Float.valueOf(this.intoMoney)}));
        this.rl_shut = (RelativeLayout) view.findViewById(R$id.rl_shut);
        this.rl_shut.setOnClickListener(new -$$Lambda$WithDrawMoneyDialog$7vzrN705nLti5xAdw3ZOJJYo1io());
        this.tv_confirm.setOnClickListener(new -$$Lambda$WithDrawMoneyDialog$4wNYXJNU3je0VePkJTrJysLL9C4());
    }

    public /* synthetic */ void lambda$initView$0$WithDrawMoneyDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$WithDrawMoneyDialog(View view) {
        OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void show() {
        Dialog dialog = this.bottomDialog;
        if (dialog != null) {
            if (dialog.isShowing()) {
                this.bottomDialog.dismiss();
            }
            this.bottomDialog.show();
        }
    }

    public void dismiss() {
        Dialog dialog = this.bottomDialog;
        if (dialog != null && dialog.isShowing()) {
            this.bottomDialog.dismiss();
        }
    }

    public void setText(int i, int i2, int i3) {
        this.withMoney = (float) i;
        this.costMoney = (float) i2;
        this.intoMoney = (float) i3;
        TextView textView = this.tv_application_with;
        Object[] objArr = new Object[1];
        double d = (double) i;
        Double.isNaN(d);
        objArr[0] = Double.valueOf(d / 100.0d);
        i = "+%.2f元";
        textView.setText(String.format(i, objArr));
        textView = this.tv_cost;
        objArr = new Object[1];
        double d2 = (double) i2;
        Double.isNaN(d2);
        objArr[0] = Double.valueOf(d2 / 100.0d);
        textView.setText(String.format("-%.2f元", objArr));
        i2 = this.tv_price;
        Object[] objArr2 = new Object[1];
        double d3 = (double) i3;
        Double.isNaN(d3);
        objArr2[0] = Double.valueOf(d3 / 100.0d);
        i2.setText(String.format(i, objArr2));
    }

    public int getWithMoney() {
        return (int) this.withMoney;
    }
}
