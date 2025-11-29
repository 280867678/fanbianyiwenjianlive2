package com.seven.movie.commonres.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.seven.movie.commonres.R;

/* loaded from: classes10.dex */
public class WithDrawMoneyDialog {
    private Dialog bottomDialog;
    private Context context;
    private float costMoney;
    private float intoMoney;
    private View.OnClickListener onClickListener;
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
        this.bottomDialog = new Dialog(this.context, R.style.Dialog_base);
        View inflate = LayoutInflater.from(this.context).inflate(R.layout.dialog_bottom_withdraw, (ViewGroup) null);
        this.bottomDialog.setContentView(inflate);
        initView(inflate);
        this.bottomDialog.getWindow().setGravity(80);
        this.bottomDialog.getWindow().setWindowAnimations(R.style.dialogWindowAnim);
    }

    public void initView(View view) {
        this.tv_application_with = (TextView) view.findViewById(R.id.tv_application_with);
        this.tv_cost = (TextView) view.findViewById(R.id.tv_cost);
        this.tv_price = (TextView) view.findViewById(R.id.tv_price);
        this.tv_confirm = (TextView) view.findViewById(R.id.tv_confirm);
        this.tv_application_with.setText(String.format("+%.2f元", Float.valueOf(this.withMoney)));
        this.tv_cost.setText(String.format("-%.2f元", Float.valueOf(this.costMoney)));
        this.tv_price.setText(String.format("+%.2f元", Float.valueOf(this.intoMoney)));
        this.rl_shut = (RelativeLayout) view.findViewById(R.id.rl_shut);
        this.rl_shut.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$WithDrawMoneyDialog$7vzrN705nLti5xAdw3ZOJJYo1io
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WithDrawMoneyDialog.this.lambda$initView$0$WithDrawMoneyDialog(view2);
            }
        });
        this.tv_confirm.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$WithDrawMoneyDialog$4wNYXJNU3je0VePkJTrJysLL9C4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WithDrawMoneyDialog.this.lambda$initView$1$WithDrawMoneyDialog(view2);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$WithDrawMoneyDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$WithDrawMoneyDialog(View view) {
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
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
        this.withMoney = i;
        this.costMoney = i2;
        this.intoMoney = i3;
        TextView textView = this.tv_application_with;
        double d = i;
        Double.isNaN(d);
        textView.setText(String.format("+%.2f元", Double.valueOf(d / 100.0d)));
        TextView textView2 = this.tv_cost;
        double d2 = i2;
        Double.isNaN(d2);
        textView2.setText(String.format("-%.2f元", Double.valueOf(d2 / 100.0d)));
        TextView textView3 = this.tv_price;
        double d3 = i3;
        Double.isNaN(d3);
        textView3.setText(String.format("+%.2f元", Double.valueOf(d3 / 100.0d)));
    }

    public int getWithMoney() {
        return (int) this.withMoney;
    }
}
