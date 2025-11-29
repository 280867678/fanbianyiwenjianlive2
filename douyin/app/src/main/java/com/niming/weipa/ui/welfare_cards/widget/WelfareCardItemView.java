package com.niming.weipa.ui.welfare_cards.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.c;
import com.niming.weipa.R;
import com.niming.weipa.model.WelfareCard;

/* loaded from: classes2.dex */
public class WelfareCardItemView extends RelativeLayout implements View.OnClickListener {
    public static final int x0 = 1;
    public static final int y0 = 2;
    public static final int z0 = 3;
    TextView o0;
    TextView p0;
    TextView q0;
    TextView r0;
    ConstraintLayout s0;
    private Context t0;
    private int u0;
    private WelfareCard v0;
    a w0;

    /* loaded from: classes2.dex */
    public interface a {
        void a(int i, WelfareCard welfareCard);
    }

    public WelfareCardItemView(Context context) {
        this(context, null);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.WelfareCardItemView);
        this.u0 = obtainStyledAttributes.getInt(0, 1);
        obtainStyledAttributes.recycle();
    }

    private void b() {
        int i = this.u0;
        if (i == 1) {
            this.s0.setBackground(c.c(this.t0, com.wechat.zeroone_twenty_five_0125.R.drawable.icon_welfare_bg));
            this.r0.setText("去推广");
            this.r0.setVisibility(0);
            this.q0.setText(this.v0.getRemark());
        } else if (i == 2) {
            this.s0.setBackground(c.c(this.t0, com.wechat.zeroone_twenty_five_0125.R.drawable.icon_welfare_bg));
            this.r0.setText("去使用");
            this.r0.setVisibility(0);
            this.q0.setText(String.format("有效期至%1$s", this.v0.getExpire()));
        } else if (i == 3) {
            if (this.v0.getStatus() == 2) {
                this.s0.setBackground(c.c(this.t0, com.wechat.zeroone_twenty_five_0125.R.drawable.icon_welfare_bg_had_used));
                this.r0.setVisibility(8);
            } else {
                this.s0.setBackground(c.c(this.t0, com.wechat.zeroone_twenty_five_0125.R.drawable.icon_welfare_bg_expiration));
                this.r0.setVisibility(8);
            }
            this.q0.setText(String.format("有效期至%1$s", this.v0.getExpire()));
        }
        this.o0.setText(this.v0.getDiscount());
        this.p0.setText(this.v0.getTitle());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        if (view.getId() == com.wechat.zeroone_twenty_five_0125.R.id.tv_use && (aVar = this.w0) != null) {
            aVar.a(this.u0, this.v0);
        }
    }

    public void setCardType(int i) {
        this.u0 = i;
    }

    public void setData(WelfareCard welfareCard) {
        this.v0 = welfareCard;
        b();
    }

    public void setWelfareCardItemViewListener(a aVar) {
        this.w0 = aVar;
    }

    public WelfareCardItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WelfareCardItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.t0 = context;
        a(context, attributeSet);
        a();
    }

    private void a() {
        LayoutInflater.from(this.t0).inflate(com.wechat.zeroone_twenty_five_0125.R.layout.view_item_welfare_card, this);
        this.s0 = (ConstraintLayout) findViewById(com.wechat.zeroone_twenty_five_0125.R.id.cl_root);
        this.o0 = (TextView) findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tv_zhe_value);
        this.p0 = (TextView) findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tv_title);
        this.q0 = (TextView) findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tv_desc);
        this.r0 = (TextView) findViewById(com.wechat.zeroone_twenty_five_0125.R.id.tv_use);
        this.r0.setOnClickListener(this);
    }
}
