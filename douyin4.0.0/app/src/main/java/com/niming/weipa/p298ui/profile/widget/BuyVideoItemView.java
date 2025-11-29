package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.CoinsLabelLayout;
import com.wechat.gogogo_0423.R;
import java.text.DecimalFormat;

/* renamed from: com.niming.weipa.ui.profile.widget.BuyVideoItemView */
/* loaded from: classes2.dex */
public class BuyVideoItemView extends BaseView<VideoInfo> {

    /* renamed from: a */
    AbstractC6130a f31494a;

    /* renamed from: b */
    private DecimalFormat f31495b;

    /* renamed from: c */
    private TextView f31496c;

    /* renamed from: d */
    private RelativeLayout f31497d;

    /* renamed from: e */
    private ImageView f31498e;

    /* renamed from: f */
    private ImageView f31499f;

    /* renamed from: g */
    private ImageView f31500g;

    /* renamed from: h */
    private ImageView f31501h;

    /* renamed from: i */
    private TextView f31502i;

    /* renamed from: j */
    private CoinsLabelLayout f31503j;

    /* renamed from: com.niming.weipa.ui.profile.widget.BuyVideoItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6130a {
        /* renamed from: a */
        void mo8013a(VideoInfo videoInfo);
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
        this.f31501h = (ImageView) findViewById(R.id.iv_cover);
        this.f31502i = (TextView) findViewById(R.id.tv_like_num);
        this.f31503j = (CoinsLabelLayout) findViewById(R.id.tv_coins);
        this.f31500g = (ImageView) findViewById(R.id.iv_like);
        this.f31496c = (TextView) findViewById(R.id.tv_progress);
        this.f31497d = (RelativeLayout) findViewById(R.id.rl_shadow);
        this.f31498e = (ImageView) findViewById(R.id.iv_delete);
        this.f31499f = (ImageView) findViewById(R.id.iv_status);
        setOnClickListener(this);
        this.f31495b = new DecimalFormat("0%");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (this.data != 0) {
            ImageLoaderUtils.m11504c(this.context.getApplicationContext(), ((VideoInfo) this.data).getCoverPath(), this.f31501h);
            int i = 0;
            if (((VideoInfo) this.data).getCoins() > 0) {
                CoinsLabelLayout coinsLabelLayout = this.f31503j;
                coinsLabelLayout.setContent(((VideoInfo) this.data).getCoins() + "金币");
                this.f31503j.setVisibility(0);
            } else {
                this.f31503j.setVisibility(4);
            }
            this.f31497d.setVisibility(8);
            this.f31496c.setVisibility(8);
            this.f31498e.setVisibility(8);
            this.f31499f.setVisibility(8);
            this.f31502i.setVisibility(0);
            this.f31500g.setVisibility(0);
            TextView textView = this.f31502i;
            StringBuilder sb = new StringBuilder();
            if (((VideoInfo) this.data).getRecommendCount() >= 0) {
                i = ((VideoInfo) this.data).getRecommendCount();
            }
            sb.append(i);
            sb.append("");
            textView.setText(NumericFormatUtils.m6673a(sb.toString()));
        }
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        AbstractC6130a aVar = this.f31494a;
        if (aVar != null) {
            aVar.mo8013a((VideoInfo) this.data);
        }
    }

    public void setPostVideoItemViewListener(AbstractC6130a aVar) {
        this.f31494a = aVar;
    }
}
