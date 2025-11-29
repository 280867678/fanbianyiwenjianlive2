package com.niming.weipa.p298ui.series.p312a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoItemView;

/* renamed from: com.niming.weipa.ui.series.a.b */
/* loaded from: classes2.dex */
public class SeriesDetailV2Adapter extends BaseEmptyAdapter<VideoInfo2> {

    /* renamed from: c */
    AbstractC6369a f32118c;

    /* compiled from: SeriesDetailV2Adapter.java */
    /* renamed from: com.niming.weipa.ui.series.a.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6369a {
        /* renamed from: a */
        void m7148a(VideoInfo2 videoInfo2, int i);
    }

    public SeriesDetailV2Adapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6830a(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6827b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo2 videoInfo2) {
        if (!(view instanceof CommonVideoEmptyItemView) && (view instanceof CommonVideoItemView)) {
            CommonVideoItemView commonVideoItemView = (CommonVideoItemView) view;
            commonVideoItemView.setVideoItemViewListener(new CommonVideoItemView.AbstractC5345a() { // from class: com.niming.weipa.ui.series.a.b.1
                @Override // com.niming.weipa.p298ui.discovered.widget.CommonVideoItemView.AbstractC5345a
                /* renamed from: a */
                public void mo7149a(VideoInfo2 videoInfo22) {
                    if (SeriesDetailV2Adapter.this.f32118c != null) {
                        SeriesDetailV2Adapter.this.f32118c.m7148a(videoInfo22, i);
                    }
                }
            });
            commonVideoItemView.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void m7150a(AbstractC6369a aVar) {
        this.f32118c = aVar;
    }
}
