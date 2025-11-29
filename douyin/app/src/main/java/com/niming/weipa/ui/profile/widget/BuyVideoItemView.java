package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.CoinsLabelLayout;
import com.wechat.zeroone_twenty_five_0125.R;
import java.text.DecimalFormat;

/* loaded from: classes2.dex */
public class BuyVideoItemView extends BaseView<VideoInfo> {
    private DecimalFormat o0;
    private TextView p0;
    private RelativeLayout q0;
    private ImageView r0;
    private ImageView s0;
    private ImageView t0;
    private ImageView u0;
    private TextView v0;
    private CoinsLabelLayout w0;
    a x0;

    /* loaded from: classes2.dex */
    public interface a {
        void a(VideoInfo videoInfo);
    }

    public BuyVideoItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_post_work_video;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.u0 = (ImageView) findViewById(R.id.iv_cover);
        this.v0 = (TextView) findViewById(R.id.tv_like_num);
        this.w0 = (CoinsLabelLayout) findViewById(R.id.tv_coins);
        this.t0 = (ImageView) findViewById(R.id.iv_like);
        this.p0 = (TextView) findViewById(R.id.tv_progress);
        this.q0 = (RelativeLayout) findViewById(R.id.rl_shadow);
        this.r0 = (ImageView) findViewById(R.id.iv_delete);
        this.s0 = (ImageView) findViewById(R.id.iv_status);
        setOnClickListener(this);
        this.o0 = new DecimalFormat("0%");
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        a aVar = this.x0;
        if (aVar != null) {
            aVar.a((VideoInfo) this.data);
        }
    }

    public void setPostVideoItemViewListener(a aVar) {
        this.x0 = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (this.data != 0) {
            com.niming.weipa.c.a.b(this.context.getApplicationContext(), ((VideoInfo) this.data).getCoverPath(), this.u0);
            int i = 0;
            if (((VideoInfo) this.data).getCoins() > 0) {
                CoinsLabelLayout coinsLabelLayout = this.w0;
                coinsLabelLayout.setContent(((VideoInfo) this.data).getCoins() + "金币");
                this.w0.setVisibility(0);
            } else {
                this.w0.setVisibility(4);
            }
            this.q0.setVisibility(8);
            this.p0.setVisibility(8);
            this.r0.setVisibility(8);
            this.s0.setVisibility(8);
            this.v0.setVisibility(0);
            this.t0.setVisibility(0);
            TextView textView = this.v0;
            StringBuilder sb = new StringBuilder();
            if (((VideoInfo) this.data).getRecommendCount() >= 0) {
                i = ((VideoInfo) this.data).getRecommendCount();
            }
            sb.append(i);
            sb.append("");
            textView.setText(NumericFormatUtils.a(sb.toString()));
        }
    }
}
