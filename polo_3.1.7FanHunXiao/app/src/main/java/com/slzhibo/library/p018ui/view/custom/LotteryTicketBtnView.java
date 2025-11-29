package com.slzhibo.library.p018ui.view.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import p067e.p099b.p100a.p102b.ConvertUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.LotteryTicketBtnView */
/* loaded from: classes2.dex */
public class LotteryTicketBtnView extends RelativeLayout {

    /* renamed from: b */
    public ImageView f6288b;

    /* renamed from: c */
    public ImageView f6289c;

    /* renamed from: d */
    public TextView f6290d;

    /* renamed from: e */
    public LinearLayout f6291e;

    public LotteryTicketBtnView(Context context) {
        super(context);
        m16186a(context);
    }

    /* renamed from: a */
    public final void m16186a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_lottery_btn_view, this);
        this.f6288b = (ImageView) findViewById(R$id.iv_ticket);
        this.f6289c = (ImageView) findViewById(R$id.iv_small_ticket);
        this.f6290d = (TextView) findViewById(R$id.tv_ticket_name);
        this.f6291e = (LinearLayout) findViewById(R$id.ll_lottery_btn_bg);
        m16185a(false);
    }

    public void setItemSelected(boolean z) {
        int i = 0;
        this.f6288b.setVisibility(z ? 0 : 4);
        ImageView imageView = this.f6289c;
        if (z) {
            i = 4;
        }
        imageView.setVisibility(i);
        this.f6291e.setSelected(z);
    }

    public void setTicketName(String str) {
        this.f6290d.setText(str);
    }

    public LotteryTicketBtnView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m16186a(context);
    }

    /* renamed from: a */
    public void m16185a(boolean z) {
        this.f6291e.setBackgroundResource(z ? R$drawable.fq_shape_lottery_btn_full_bg : R$drawable.fq_shape_lottery_btn_bg);
        this.f6291e.setPadding(ConvertUtils.m10356a(16.0f), ConvertUtils.m10356a(4.5f), ConvertUtils.m10356a(20.0f), ConvertUtils.m10356a(4.5f));
    }
}
