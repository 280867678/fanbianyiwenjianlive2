package com.niming.weipa.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.utils.NumericFormatUtils;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class VideoItemView extends BaseView<VideoInfo2> {
    private ImageView o0;
    private TextView p0;
    a q0;

    /* loaded from: classes2.dex */
    public interface a {
        void a(VideoInfo2 videoInfo2);
    }

    public VideoItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_video;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (ImageView) findViewById(R.id.iv_cover);
        this.p0 = (TextView) findViewById(R.id.tv_like_num);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar = this.q0;
        if (aVar != null) {
            aVar.a((VideoInfo2) this.data);
        }
    }

    public void setVideoItemViewListener(a aVar) {
        this.q0 = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView textView = this.p0;
        StringBuilder sb = new StringBuilder();
        sb.append(((VideoInfo2) this.data).getLike() < 0 ? 0 : ((VideoInfo2) this.data).getLike());
        sb.append("");
        textView.setText(NumericFormatUtils.a(sb.toString()));
        com.niming.weipa.c.a.b(this.context.getApplicationContext(), ((VideoInfo2) this.data).getCover(), this.o0);
    }
}
