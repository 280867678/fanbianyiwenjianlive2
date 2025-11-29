package com.niming.weipa.p298ui.record_video.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoType;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.record_video.widget.PostVideoTypeItemView */
/* loaded from: classes2.dex */
public class PostVideoTypeItemView extends BaseView<VideoType> {

    /* renamed from: a */
    AbstractC6278a f31895a;

    /* renamed from: b */
    private TextView f31896b;

    /* renamed from: com.niming.weipa.ui.record_video.widget.PostVideoTypeItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6278a {
        /* renamed from: a */
        void mo7467a(PostVideoTypeItemView postVideoTypeItemView, VideoType videoType);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_post_video_type;
    }

    public TextView getTvTag() {
        return this.f31896b;
    }

    public PostVideoTypeItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f31896b = (TextView) findViewById(R.id.tv_tag);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f31896b.setText(((VideoType) this.data).getTitle());
        this.f31896b.setSelected(((VideoType) this.data).isSelect());
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC6278a aVar = this.f31895a;
        if (aVar != null) {
            aVar.mo7467a(this, (VideoType) this.data);
        }
    }

    public void setPostVideoTypeItemViewListener(AbstractC6278a aVar) {
        this.f31895a = aVar;
    }
}
