package com.niming.weipa.p298ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.framework.widget.XTextView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.NumericFormatUtils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.discovered.widget.CommonVideoItemView */
/* loaded from: classes2.dex */
public class CommonVideoItemView extends BaseView<VideoInfo2> {

    /* renamed from: a */
    public ImageView f29520a;

    /* renamed from: b */
    TextView f29521b;

    /* renamed from: c */
    XTextView f29522c;

    /* renamed from: d */
    AbstractC5345a f29523d;

    /* renamed from: com.niming.weipa.ui.discovered.widget.CommonVideoItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5345a {
        /* renamed from: a */
        void mo7149a(VideoInfo2 videoInfo2);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_common_video;
    }

    public CommonVideoItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f29522c = (XTextView) findViewById(R.id.tv_title);
        this.f29521b = (TextView) findViewById(R.id.tv_like_num);
        this.f29520a = (ImageView) findViewById(R.id.iv_cover);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f29522c.setText(((VideoInfo2) this.data).getTitle());
        TextView textView = this.f29521b;
        textView.setText(NumericFormatUtils.m6673a(((VideoInfo2) this.data).getLike() + ""));
        ImageLoaderUtils.m11504c(this.context.getApplicationContext(), ((VideoInfo2) this.data).getCover(), this.f29520a);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC5345a aVar = this.f29523d;
        if (aVar != null) {
            aVar.mo7149a((VideoInfo2) this.data);
        }
    }

    public void setVideoItemViewListener(AbstractC5345a aVar) {
        this.f29523d = aVar;
    }
}
