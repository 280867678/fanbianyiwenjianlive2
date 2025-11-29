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
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import org.apache.commons.cli.HelpFormatter;

/* loaded from: classes10.dex */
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
        super(context, C4053R.C4061style.Dialog_base);
    }

    public ViewEquityDialog(@NonNull Context context, int i) {
        super(context, C4053R.C4061style.Dialog_base);
        this.status = i;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_view_equity);
        getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
        setCanceledOnTouchOutside(true);
        initView();
    }

    public void initView() {
        this.tvEquity = (TextView) findViewById(C4053R.C4058id.tv_equity);
        this.tvTitle1 = (TextView) findViewById(C4053R.C4058id.tv_title1);
        this.tvTitle2 = (TextView) findViewById(C4053R.C4058id.tv_title2);
        this.tvTitle3 = (TextView) findViewById(C4053R.C4058id.tv_title3);
        this.tvTitle4 = (TextView) findViewById(C4053R.C4058id.tv_title4);
        this.mLlayout = (LinearLayout) findViewById(C4053R.C4058id.ll_layout);
        this.rlBg = (RelativeLayout) findViewById(C4053R.C4058id.rl_bg);
        this.tvEquityFiveLevel = (TextView) findViewById(C4053R.C4058id.tv_equity_five_level);
        setVipText();
        setTitleText();
        if (!TextUtils.isEmpty(this.money)) {
            setMoney(this.money);
        } else if (SessionManager.getDefault().getSessionSysConfig().getLevelRateOne() == 0.0f || SessionManager.getDefault().getSessionSysConfig().getLevelRateOne() == 0.0d) {
            setMoney(HelpFormatter.DEFAULT_LONG_OPT_PREFIX);
        } else {
            setMoney(MoneyUtils.getRealMoney(SessionManager.getDefault().getSessionSysConfig().getLevelRateOne()) + "");
        }
        this.mLlayout.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$ViewEquityDialog$xTAoLel7Le9aBvKvOT_midp7XCc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEquityDialog.this.lambda$initView$0$ViewEquityDialog(view);
            }
        });
        int i = this.status;
        if (i == 1) {
            setVipText();
            this.rlBg.setBackgroundResource(C4053R.mipmap.pop_vip_bg_short);
            this.tvEquityFiveLevel.setVisibility(8);
        } else if (i == 3) {
            setPromotionText();
            this.rlBg.setBackgroundResource(C4053R.mipmap.pop_vip_bg_short);
            this.tvEquityFiveLevel.setVisibility(8);
        } else {
            setPromotionText();
            this.rlBg.setBackgroundResource(C4053R.mipmap.pop_vip_bg_long);
            this.tvEquityFiveLevel.setVisibility(8);
        }
    }

    public /* synthetic */ void lambda$initView$0$ViewEquityDialog(View view) {
        dismiss();
    }

    public void setVipText() {
        TextView textView = this.tvEquity;
        if (textView != null) {
            textView.setText(Html.fromHtml("购买期间享有<font color='#FF9F4B'>VIP</font>权益"));
        }
    }

    public void setPromotionText() {
        TextView textView = this.tvEquity;
        if (textView != null) {
            textView.setText(Html.fromHtml("永久享有所有<font color='#FF9F4B'>VIP</font>权益"));
        }
    }

    public void setTitleText() {
        TextView textView = this.tvTitle1;
        if (textView != null) {
            textView.setText(Html.fromHtml("<font color='#FF9F4B'>◆</font> 无限观影次数"));
        }
        TextView textView2 = this.tvTitle2;
        if (textView2 != null) {
            textView2.setText(Html.fromHtml("<font color='#FF9F4B'>◆</font> 超清画质随意切换"));
        }
        TextView textView3 = this.tvTitle3;
        if (textView3 != null) {
            textView3.setText(Html.fromHtml("<font color='#FF9F4B'>◆</font> 缓存离线任意看"));
        }
        TextView textView4 = this.tvTitle4;
        if (textView4 != null) {
            textView4.setText(Html.fromHtml("<font color='#FF9F4B'>◆</font> 倍速播放"));
        }
    }

    public void setMoney(String str) {
        this.money = str;
        String str2 = "独享五级代理推广分成权益\n单次推广最高分成 <font color='#FF9F4B'>" + str + "</font> 元";
        TextView textView = this.tvEquityFiveLevel;
        if (textView != null) {
            textView.setText(Html.fromHtml(str2));
        }
    }
}
