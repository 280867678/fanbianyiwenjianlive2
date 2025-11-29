package com.niming.weipa.p274ui.series.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.model.VideoInfo;

/* renamed from: com.niming.weipa.ui.series.widget.SeriesDetailItemView */
/* loaded from: classes2.dex */
public class SeriesDetailItemView extends BaseView<VideoInfo> {

    /* renamed from: a */
    AbstractC5368a f28689a;

    /* renamed from: com.niming.weipa.ui.series.widget.SeriesDetailItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5368a {
        /* renamed from: a */
        void mo6847a(VideoInfo videoInfo);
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
        AbstractC5368a aVar = this.f28689a;
        if (aVar != null) {
            aVar.mo6847a((VideoInfo) this.data);
        }
    }

    public void setSeriesDetailItemViewListener(AbstractC5368a aVar) {
        this.f28689a = aVar;
    }
}
