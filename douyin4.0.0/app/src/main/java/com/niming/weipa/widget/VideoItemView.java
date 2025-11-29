package com.niming.weipa.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.NumericFormatUtils;
import com.wechat.gogogo_0423.R;

/* loaded from: classes2.dex */
public class VideoItemView extends BaseView<VideoInfo2> {

    /* renamed from: a */
    AbstractC6602a f32938a;

    /* renamed from: b */
    private ImageView f32939b;

    /* renamed from: c */
    private TextView f32940c;

    /* renamed from: com.niming.weipa.widget.VideoItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6602a {
        /* renamed from: a */
        void mo6221a(VideoInfo2 videoInfo2);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_video;
    }

    public VideoItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f32939b = (ImageView) findViewById(R.id.iv_cover);
        this.f32940c = (TextView) findViewById(R.id.tv_like_num);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView textView = this.f32940c;
        StringBuilder sb = new StringBuilder();
        sb.append(((VideoInfo2) this.data).getLike() < 0 ? 0 : ((VideoInfo2) this.data).getLike());
        sb.append("");
        textView.setText(NumericFormatUtils.m6673a(sb.toString()));
        ImageLoaderUtils.m11504c(this.context.getApplicationContext(), ((VideoInfo2) this.data).getCover(), this.f32939b);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC6602a aVar = this.f32938a;
        if (aVar != null) {
            aVar.mo6221a((VideoInfo2) this.data);
        }
    }

    public void setVideoItemViewListener(AbstractC6602a aVar) {
        this.f32938a = aVar;
    }
}
