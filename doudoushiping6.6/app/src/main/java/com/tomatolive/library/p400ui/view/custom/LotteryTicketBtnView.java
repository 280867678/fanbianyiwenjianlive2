package com.tomatolive.library.p400ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.blankj.utilcode.util.C3697q;
import com.tomatolive.library.C14375R;

/* renamed from: com.tomatolive.library.ui.view.custom.LotteryTicketBtnView */
/* loaded from: classes5.dex */
public class LotteryTicketBtnView extends RelativeLayout {
    private ImageView ivSmallTicket;
    private ImageView ivTicket;
    private LinearLayout llLotteryBtnBg;
    private TextView tvTicketName;

    public LotteryTicketBtnView(Context context) {
        super(context);
        initView(context);
    }

    public LotteryTicketBtnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        inflate(context, C14375R.C14379layout.fq_layout_lottery_btn_view, this);
        this.ivTicket = (ImageView) findViewById(C14375R.C14378id.iv_ticket);
        this.ivSmallTicket = (ImageView) findViewById(C14375R.C14378id.iv_small_ticket);
        this.tvTicketName = (TextView) findViewById(C14375R.C14378id.tv_ticket_name);
        this.llLotteryBtnBg = (LinearLayout) findViewById(C14375R.C14378id.ll_lottery_btn_bg);
        initTicketBtnBg(false);
    }

    public void setTicketName(String str) {
        this.tvTicketName.setText(str);
    }

    public void setItemSelected(boolean z) {
        int i = 0;
        this.ivTicket.setVisibility(z ? 0 : 4);
        ImageView imageView = this.ivSmallTicket;
        if (z) {
            i = 4;
        }
        imageView.setVisibility(i);
        this.llLotteryBtnBg.setSelected(z);
    }

    public void initTicketBtnBg(boolean z) {
        this.llLotteryBtnBg.setBackgroundResource(z ? C14375R.C14377drawable.fq_shape_lottery_btn_full_bg : C14375R.C14377drawable.fq_shape_lottery_btn_bg);
        this.llLotteryBtnBg.setPadding(C3697q.m58303a(16.0f), C3697q.m58303a(4.5f), C3697q.m58303a(20.0f), C3697q.m58303a(4.5f));
    }
}
