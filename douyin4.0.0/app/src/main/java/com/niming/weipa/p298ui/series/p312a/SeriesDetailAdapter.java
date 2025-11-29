package com.niming.weipa.p298ui.series.p312a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p298ui.series.widget.SeriesDetailItemView;

/* renamed from: com.niming.weipa.ui.series.a.a */
/* loaded from: classes2.dex */
public class SeriesDetailAdapter extends BaseAdapter<VideoInfo> {

    /* renamed from: a */
    AbstractC6367a f32115a;

    /* compiled from: SeriesDetailAdapter.java */
    /* renamed from: com.niming.weipa.ui.series.a.a$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6367a {
        /* renamed from: a */
        void m7152a(VideoInfo videoInfo, int i);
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
            seriesDetailItemView.setSeriesDetailItemViewListener(new SeriesDetailItemView.AbstractC6370a() { // from class: com.niming.weipa.ui.series.a.a.1
                @Override // com.niming.weipa.p298ui.series.widget.SeriesDetailItemView.AbstractC6370a
                /* renamed from: a */
                public void mo7147a(VideoInfo videoInfo2) {
                    if (SeriesDetailAdapter.this.f32115a != null) {
                        SeriesDetailAdapter.this.f32115a.m7152a(videoInfo2, i);
                    }
                }
            });
            seriesDetailItemView.setData(videoInfo);
        }
    }

    /* renamed from: a */
    public void m7153a(AbstractC6367a aVar) {
        this.f32115a = aVar;
    }
}
