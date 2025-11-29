package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import org.apache.commons.cli.HelpFormatter;

public class ViewEquityDialog extends Dialog {
    public static final int STATUS_PROMOTION = 2;
    public static final int STATUS_SHUT_PROMOTION = 3;
    public static final int STATUS_VIP = 1;
    private LinearLayout mLlayout;
    private String money;
    private RelativeLayout rlBg;
    private int status;
    private TextView tvEquity;
    private TextView tvEquityFiveLevel;
    private TextView tvTitle1;
    private TextView tvTitle2;
    private TextView tvTitle3;
    private TextView tvTitle4;

    public ViewEquityDialog(@NonNull Context context) {
        super(context, R$style.Dialog_base);
    }

    public ViewEquityDialog(@NonNull Context context, int i) {
        super(context, R$style.Dialog_base);
        this.status = i;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_view_equity);
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        setCanceledOnTouchOutside(true);
        initView();
    }

    public void initView() {
        this.tvEquity = (TextView) findViewById(R$id.tv_equity);
        this.tvTitle1 = (TextView) findViewById(R$id.tv_title1);
        this.tvTitle2 = (TextView) findViewById(R$id.tv_title2);
        this.tvTitle3 = (TextView) findViewById(R$id.tv_title3);
        this.tvTitle4 = (TextView) findViewById(R$id.tv_title4);
        this.mLlayout = (LinearLayout) findViewById(R$id.ll_layout);
        this.rlBg = (RelativeLayout) findViewById(R$id.rl_bg);
        this.tvEquityFiveLevel = (TextView) findViewById(R$id.tv_equity_five_level);
        setVipText();
        setTitleText();
        if (TextUtils.isEmpty(this.money)) {
            if (SessionManager.getDefault().getSessionSysConfig().getLevelRateOne() != 0.0f) {
                if (((double) SessionManager.getDefault().getSessionSysConfig().getLevelRateOne()) != 0.0d) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(MoneyUtils.getRealMoney((double) SessionManager.getDefault().getSessionSysConfig().getLevelRateOne()));
                    stringBuilder.append("");
                    setMoney(stringBuilder.toString());
                }
            }
            setMoney(HelpFormatter.DEFAULT_LONG_OPT_PREFIX);
        } else {
            setMoney(this.money);
        }
        this.mLlayout.setOnClickListener(new -$$Lambda$ViewEquityDialog$xTAoLel7Le9aBvKvOT_midp7XCc());
        int i = this.status;
        if (i == 1) {
            setVipText();
            this.rlBg.setBackgroundResource(R$mipmap.pop_vip_bg_short);
            this.tvEquityFiveLevel.setVisibility(8);
        } else if (i == 3) {
            setPromotionText();
            this.rlBg.setBackgroundResource(R$mipmap.pop_vip_bg_short);
            this.tvEquityFiveLevel.setVisibility(8);
        } else {
            setPromotionText();
            this.rlBg.setBackgroundResource(R$mipmap.pop_vip_bg_long);
            this.tvEquityFiveLevel.setVisibility(8);
        }
    }

    public /* synthetic */ void lambda$initView$0$ViewEquityDialog(View view) {
        dismiss();
    }

    public void setVipText() {
        TextView textView = this.tvEquity;
        if (textView != null) {
            textView.setText(Html.fromHtml("购买期间享有<font color='#fdbd00'>VIP</font>权益"));
        }
    }

    public void setPromotionText() {
        TextView textView = this.tvEquity;
        if (textView != null) {
            textView.setText(Html.fromHtml("永久享有所有<font color='#fdbd00'>VIP</font>权益"));
        }
    }

    public void setTitleText() {
        TextView textView = this.tvTitle1;
        if (textView != null) {
            textView.setText(Html.fromHtml("<font color='#fdbd00'>◆</font> 无限观影次数"));
        }
        textView = this.tvTitle2;
        if (textView != null) {
            textView.setText(Html.fromHtml("<font color='#fdbd00'>◆</font> 超清画质随意切换"));
        }
        textView = this.tvTitle3;
        if (textView != null) {
            textView.setText(Html.fromHtml("<font color='#fdbd00'>◆</font> 缓存离线任意看"));
        }
        textView = this.tvTitle4;
        if (textView != null) {
            textView.setText(Html.fromHtml("<font color='#fdbd00'>◆</font> 倍速播放"));
        }
    }

    public void setMoney(String str) {
        this.money = str;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("独享五级代理推广分成权益\n单次推广最高分成 <font color='#fdbd00'>");
        stringBuilder.append(str);
        stringBuilder.append("</font> 元");
        str = stringBuilder.toString();
        TextView textView = this.tvEquityFiveLevel;
        if (textView != null) {
            textView.setText(Html.fromHtml(str));
        }
    }
}
