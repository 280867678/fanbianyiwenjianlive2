package com.slzhibo.library.p018ui.view.emptyview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;

/* renamed from: com.slzhibo.library.ui.view.emptyview.LotteryTopEmptyView */
/* loaded from: classes2.dex */
public class LotteryTopEmptyView extends LinearLayout {

    /* renamed from: b */
    public int f7749b;

    /* renamed from: c */
    public Context f7750c;

    public LotteryTopEmptyView(Context context) {
        this(context, null, 43);
    }

    private String getEmptyText() {
        int i = this.f7749b;
        if (i == 43) {
            return this.f7750c.getString(R$string.fq_lottery_anchor_top_empty_tips);
        }
        if (i != 44) {
            return this.f7750c.getString(R$string.fq_text_list_empty);
        }
        return this.f7750c.getString(R$string.fq_lottery_user_top_empty_tips);
    }

    /* renamed from: a */
    public final void m14616a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_empty_view_lottery_top, this);
        TextView textView = (TextView) findViewById(R$id.tv_empty_btn);
        ImageView imageView = (ImageView) findViewById(R$id.iv_empty_img);
        ((TextView) findViewById(R$id.tv_empty_tips)).setText(getEmptyText());
        textView.setText(this.f7749b == 43 ? R$string.fq_lottery_goto : R$string.fq_lottery_me_try);
        imageView.setImageResource(this.f7749b == 43 ? R$drawable.fq_ic_empty_lottery_top_anchor : R$drawable.fq_ic_empty_lottery_top_user);
    }

    public void setOnEventListener(View.OnClickListener onClickListener) {
        findViewById(R$id.tv_empty_btn).setOnClickListener(onClickListener);
    }

    public LotteryTopEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 43);
    }

    public LotteryTopEmptyView(Context context, int i) {
        this(context, null, i);
    }

    public LotteryTopEmptyView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, 0, i);
    }

    public LotteryTopEmptyView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.f7750c = context;
        this.f7749b = i2;
        m14616a();
    }
}
