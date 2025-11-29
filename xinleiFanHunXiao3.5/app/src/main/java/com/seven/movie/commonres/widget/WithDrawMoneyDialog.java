package com.seven.movie.commonres.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonservice.utils.MoneyUtils;
import org.apache.commons.cli.HelpFormatter;
import org.slf4j.Marker;

/* loaded from: classes10.dex */
public class WithDrawMoneyDialog {
    private Dialog bottomDialog;
    private Context context;
    private float costMoney;
    private float intoMoney;
    private ImageView iv_cost;
    private ImageView iv_price;
    private TextView iv_price_title;
    private ImageView iv_usdt;
    private View.OnClickListener onClickListener;
    private RelativeLayout rl_shut;
    private RelativeLayout rl_usdt;
    private int status;
    private TextView tv_application_with;
    private TextView tv_confirm;
    private TextView tv_cost;
    private TextView tv_price;
    private TextView tv_usdt;
    private float usdtCostMoney;
    private float usdtIntoMoney;
    private float usdtWithMoney;
    private float withMoney;

    public WithDrawMoneyDialog(Context context) {
        this.context = context;
        initData();
    }

    public void initData() {
        this.bottomDialog = new Dialog(this.context, C4053R.C4061style.Dialog_base);
        View inflate = LayoutInflater.from(this.context).inflate(C4053R.C4060layout.dialog_bottom_withdraw, (ViewGroup) null);
        this.bottomDialog.setContentView(inflate);
        initView(inflate);
        this.bottomDialog.getWindow().setGravity(80);
        this.bottomDialog.getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
    }

    public void initView(View view) {
        this.tv_application_with = (TextView) view.findViewById(C4053R.C4058id.tv_application_with);
        this.tv_cost = (TextView) view.findViewById(C4053R.C4058id.tv_cost);
        this.tv_price = (TextView) view.findViewById(C4053R.C4058id.tv_price);
        this.tv_confirm = (TextView) view.findViewById(C4053R.C4058id.tv_confirm);
        this.rl_shut = (RelativeLayout) view.findViewById(C4053R.C4058id.rl_shut);
        this.rl_usdt = (RelativeLayout) view.findViewById(C4053R.C4058id.rl_usdt);
        this.iv_cost = (ImageView) view.findViewById(C4053R.C4058id.iv_cost);
        this.iv_price = (ImageView) view.findViewById(C4053R.C4058id.iv_price);
        this.iv_usdt = (ImageView) view.findViewById(C4053R.C4058id.iv_usdt);
        this.iv_price_title = (TextView) view.findViewById(C4053R.C4058id.iv_price_title);
        this.tv_usdt = (TextView) view.findViewById(C4053R.C4058id.tv_usdt);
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
        this.rl_usdt.setVisibility(8);
        this.iv_usdt.setVisibility(8);
        this.iv_cost.setVisibility(8);
        this.iv_price.setVisibility(8);
        this.iv_price_title.setText("预计到账");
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

    public void setUsdtText(int i, double d, double d2) {
        this.withMoney = i;
        this.iv_usdt.setVisibility(0);
        this.iv_cost.setVisibility(0);
        this.iv_price.setVisibility(0);
        this.rl_usdt.setVisibility(0);
        this.iv_price_title.setText("预计到账USDT");
        TextView textView = this.tv_application_with;
        double d3 = i;
        Double.isNaN(d3);
        textView.setText(String.format("+ ¥%.2f", Double.valueOf(d3 / 100.0d)));
        this.tv_usdt.setText(MoneyUtils.formatNumberBig2(d));
        this.tv_cost.setText(HelpFormatter.DEFAULT_OPT_PREFIX + MoneyUtils.formatNumberBig2(d2));
        Double sub = MoneyUtils.sub(d, d2);
        this.tv_price.setText(Marker.ANY_NON_NULL_MARKER + MoneyUtils.formatNumberBig2(sub.doubleValue()));
    }

    public int getWithMoney() {
        return (int) this.withMoney;
    }
}
