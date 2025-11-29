package com.niming.weipa.p274ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.framework.widget.XTextView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.utils.NumericFormatUtils;

/* renamed from: com.niming.weipa.ui.discovered.widget.CommonVideoItemView */
/* loaded from: classes2.dex */
public class CommonVideoItemView extends BaseView<VideoInfo2> {

    /* renamed from: a */
    public ImageView f27174a;

    /* renamed from: b */
    TextView f27175b;

    /* renamed from: c */
    XTextView f27176c;

    /* renamed from: d */
    AbstractC4890a f27177d;

    /* renamed from: com.niming.weipa.ui.discovered.widget.CommonVideoItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4890a {
        /* renamed from: a */
        void mo6849a(VideoInfo2 videoInfo2);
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
        this.f27176c = (XTextView) findViewById(R.id.tv_title);
        this.f27175b = (TextView) findViewById(R.id.tv_like_num);
        this.f27174a = (ImageView) findViewById(R.id.iv_cover);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.f27176c.setText(((VideoInfo2) this.data).getTitle());
        TextView textView = this.f27175b;
        textView.setText(NumericFormatUtils.m6498a(((VideoInfo2) this.data).getLike() + ""));
        ImageLoaderUtils.m9148c(this.context.getApplicationContext(), ((VideoInfo2) this.data).getCover(), this.f27174a);
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC4890a aVar = this.f27177d;
        if (aVar != null) {
            aVar.mo6849a((VideoInfo2) this.data);
        }
    }

    public void setVideoItemViewListener(AbstractC4890a aVar) {
        this.f27177d = aVar;
    }
}
