package com.niming.weipa.ui.record_video.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoType;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class PostVideoTypeItemView extends BaseView<VideoType> {
    private TextView o0;
    a p0;

    /* loaded from: classes2.dex */
    public interface a {
        void a(PostVideoTypeItemView postVideoTypeItemView, VideoType videoType);
    }

    public PostVideoTypeItemView(Context context) {
        super(context);
    }

    public TextView getTvTag() {
        return this.o0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_post_video_type;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.o0 = (TextView) findViewById(R.id.tv_tag);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar = this.p0;
        if (aVar != null) {
            aVar.a(this, (VideoType) this.data);
        }
    }

    public void setPostVideoTypeItemViewListener(a aVar) {
        this.p0 = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.o0.setText(((VideoType) this.data).getTitle());
        this.o0.setSelected(((VideoType) this.data).isSelect());
        setOnClickListener(this);
    }
}
