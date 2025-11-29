package com.niming.weipa.ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.framework.widget.XTextView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.utils.NumericFormatUtils;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class CommonVideoItemView extends BaseView<VideoInfo2> {
    public ImageView o0;
    TextView p0;
    XTextView q0;
    a r0;

    /* loaded from: classes2.dex */
    public interface a {
        void a(VideoInfo2 videoInfo2);
    }

    public CommonVideoItemView(Context context) {
        super(context);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_common_video;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.q0 = (XTextView) findViewById(R.id.tv_title);
        this.p0 = (TextView) findViewById(R.id.tv_like_num);
        this.o0 = (ImageView) findViewById(R.id.iv_cover);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar = this.r0;
        if (aVar != null) {
            aVar.a((VideoInfo2) this.data);
        }
    }

    public void setVideoItemViewListener(a aVar) {
        this.r0 = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        this.q0.setText(((VideoInfo2) this.data).getTitle());
        TextView textView = this.p0;
        textView.setText(NumericFormatUtils.a(((VideoInfo2) this.data).getLike() + ""));
        com.niming.weipa.c.a.b(this.context.getApplicationContext(), ((VideoInfo2) this.data).getCover(), this.o0);
        setOnClickListener(this);
    }
}
