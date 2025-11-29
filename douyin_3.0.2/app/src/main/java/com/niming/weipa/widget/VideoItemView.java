package com.niming.weipa.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.utils.NumericFormatUtils;

/* loaded from: classes2.dex */
public class VideoItemView extends BaseView<VideoInfo2> {

    /* renamed from: a */
    AbstractC5546a f29351a;

    /* renamed from: b */
    private ImageView f29352b;

    /* renamed from: c */
    private TextView f29353c;

    /* renamed from: com.niming.weipa.widget.VideoItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5546a {
        /* renamed from: a */
        void mo6248a(VideoInfo2 videoInfo2);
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
        this.f29352b = (ImageView) findViewById(R.id.iv_cover);
        this.f29353c = (TextView) findViewById(R.id.tv_like_num);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView textView = this.f29353c;
        StringBuilder sb = new StringBuilder();
        sb.append(((VideoInfo2) this.data).getLike() < 0 ? 0 : ((VideoInfo2) this.data).getLike());
        sb.append("");
        textView.setText(NumericFormatUtils.m6498a(sb.toString()));
        ImageLoaderUtils.m9148c(this.context.getApplicationContext(), ((VideoInfo2) this.data).getCover(), this.f29352b);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC5546a aVar = this.f29351a;
        if (aVar != null) {
            aVar.mo6248a((VideoInfo2) this.data);
        }
    }

    public void setVideoItemViewListener(AbstractC5546a aVar) {
        this.f29351a = aVar;
    }
}
