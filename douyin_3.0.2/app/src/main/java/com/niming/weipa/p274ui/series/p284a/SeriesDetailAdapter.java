package com.niming.weipa.p274ui.series.p284a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p274ui.series.widget.SeriesDetailItemView;

/* renamed from: com.niming.weipa.ui.series.a.b */
/* loaded from: classes2.dex */
public class SeriesDetailAdapter extends BaseAdapter<VideoInfo> {

    /* renamed from: a */
    AbstractC5365a f28683a;

    /* compiled from: SeriesDetailAdapter.java */
    /* renamed from: com.niming.weipa.ui.series.a.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5365a {
        /* renamed from: a */
        void m6852a(VideoInfo videoInfo, int i);
    }

    public SeriesDetailAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new SeriesDetailItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo videoInfo) {
        if (view instanceof SeriesDetailItemView) {
            SeriesDetailItemView seriesDetailItemView = (SeriesDetailItemView) view;
            seriesDetailItemView.setSeriesDetailItemViewListener(new SeriesDetailItemView.AbstractC5368a() { // from class: com.niming.weipa.ui.series.a.b.1
                @Override // com.niming.weipa.p274ui.series.widget.SeriesDetailItemView.AbstractC5368a
                /* renamed from: a */
                public void mo6847a(VideoInfo videoInfo2) {
                    if (SeriesDetailAdapter.this.f28683a != null) {
                        SeriesDetailAdapter.this.f28683a.m6852a(videoInfo2, i);
                    }
                }
            });
            seriesDetailItemView.setData(videoInfo);
        }
    }

    /* renamed from: a */
    public void m6853a(AbstractC5365a aVar) {
        this.f28683a = aVar;
    }
}
