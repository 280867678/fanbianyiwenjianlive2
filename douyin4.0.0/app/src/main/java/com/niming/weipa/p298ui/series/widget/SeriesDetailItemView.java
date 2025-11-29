package com.niming.weipa.p298ui.series.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.series.widget.SeriesDetailItemView */
/* loaded from: classes2.dex */
public class SeriesDetailItemView extends BaseView<VideoInfo> {

    /* renamed from: a */
    AbstractC6370a f32121a;

    /* renamed from: com.niming.weipa.ui.series.widget.SeriesDetailItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6370a {
        /* renamed from: a */
        void mo7147a(VideoInfo videoInfo);
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_series;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
    }

    public SeriesDetailItemView(Context context) {
        super(context);
    }

    public SeriesDetailItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SeriesDetailItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC6370a aVar = this.f32121a;
        if (aVar != null) {
            aVar.mo7147a((VideoInfo) this.data);
        }
    }

    public void setSeriesDetailItemViewListener(AbstractC6370a aVar) {
        this.f32121a = aVar;
    }
}
