package com.niming.weipa.ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class FinallySearchEmptyView3 extends RelativeLayout {
    private Context o0;
    private ImageView p0;
    private TextView q0;
    private RelativeLayout r0;
    private RelativeLayout s0;
    private String t0;

    public FinallySearchEmptyView3(Context context) {
        this(context, null);
    }

    private void b() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_item_finally_search_null_v2, this);
        this.p0 = (ImageView) findViewById(R.id.iv_icon);
        this.r0 = (RelativeLayout) findViewById(R.id.rl_recommand_desc);
        this.q0 = (TextView) findViewById(R.id.tv_tip);
        this.s0 = (RelativeLayout) findViewById(R.id.rlNoContent);
        this.s0.setVisibility(8);
    }

    private void c() {
        this.q0.setText(this.t0);
    }

    public void a() {
        this.r0.setVisibility(4);
    }

    public void setData(String str) {
        this.t0 = str;
        c();
    }

    public FinallySearchEmptyView3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(boolean z) {
        if (z) {
            this.s0.setVisibility(0);
        } else {
            this.s0.setVisibility(8);
        }
    }

    public FinallySearchEmptyView3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        b();
    }
}
