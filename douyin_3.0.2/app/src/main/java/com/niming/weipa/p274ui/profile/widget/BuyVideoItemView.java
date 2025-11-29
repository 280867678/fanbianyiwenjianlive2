package com.niming.weipa.p274ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.CoinsLabelLayout;
import java.text.DecimalFormat;

/* renamed from: com.niming.weipa.ui.profile.widget.BuyVideoItemView */
/* loaded from: classes2.dex */
public class BuyVideoItemView extends BaseView<VideoInfo> {

    /* renamed from: a */
    AbstractC5270a f28380a;

    /* renamed from: b */
    private DecimalFormat f28381b;

    /* renamed from: c */
    private TextView f28382c;

    /* renamed from: d */
    private RelativeLayout f28383d;

    /* renamed from: e */
    private ImageView f28384e;

    /* renamed from: f */
    private ImageView f28385f;

    /* renamed from: g */
    private ImageView f28386g;

    /* renamed from: h */
    private ImageView f28387h;

    /* renamed from: i */
    private TextView f28388i;

    /* renamed from: j */
    private CoinsLabelLayout f28389j;

    /* renamed from: com.niming.weipa.ui.profile.widget.BuyVideoItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5270a {
        /* renamed from: a */
        void mo7203a(VideoInfo videoInfo);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_post_work_video;
    }

    public BuyVideoItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28387h = (ImageView) findViewById(R.id.iv_cover);
        this.f28388i = (TextView) findViewById(R.id.tv_like_num);
        this.f28389j = (CoinsLabelLayout) findViewById(R.id.tv_coins);
        this.f28386g = (ImageView) findViewById(R.id.iv_like);
        this.f28382c = (TextView) findViewById(R.id.tv_progress);
        this.f28383d = (RelativeLayout) findViewById(R.id.rl_shadow);
        this.f28384e = (ImageView) findViewById(R.id.iv_delete);
        this.f28385f = (ImageView) findViewById(R.id.iv_status);
        setOnClickListener(this);
        this.f28381b = new DecimalFormat("0%");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (this.data != 0) {
            ImageLoaderUtils.m9148c(this.context.getApplicationContext(), ((VideoInfo) this.data).getCoverPath(), this.f28387h);
            int i = 0;
            if (((VideoInfo) this.data).getCoins() > 0) {
                CoinsLabelLayout coinsLabelLayout = this.f28389j;
                coinsLabelLayout.setContent(((VideoInfo) this.data).getCoins() + "金币");
                this.f28389j.setVisibility(0);
            } else {
                this.f28389j.setVisibility(4);
            }
            this.f28383d.setVisibility(8);
            this.f28382c.setVisibility(8);
            this.f28384e.setVisibility(8);
            this.f28385f.setVisibility(8);
            this.f28388i.setVisibility(0);
            this.f28386g.setVisibility(0);
            TextView textView = this.f28388i;
            StringBuilder sb = new StringBuilder();
            if (((VideoInfo) this.data).getRecommendCount() >= 0) {
                i = ((VideoInfo) this.data).getRecommendCount();
            }
            sb.append(i);
            sb.append("");
            textView.setText(NumericFormatUtils.m6498a(sb.toString()));
        }
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        AbstractC5270a aVar = this.f28380a;
        if (aVar != null) {
            aVar.mo7203a((VideoInfo) this.data);
        }
    }

    public void setPostVideoItemViewListener(AbstractC5270a aVar) {
        this.f28380a = aVar;
    }
}
