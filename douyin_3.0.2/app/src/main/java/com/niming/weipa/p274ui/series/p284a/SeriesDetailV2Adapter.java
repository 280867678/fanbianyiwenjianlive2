package com.niming.weipa.p274ui.series.p284a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p274ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p274ui.discovered.widget.CommonVideoItemView;

/* renamed from: com.niming.weipa.ui.series.a.c */
/* loaded from: classes2.dex */
public class SeriesDetailV2Adapter extends BaseEmptyAdapter<VideoInfo2> {

    /* renamed from: c */
    AbstractC5367a f28686c;

    /* compiled from: SeriesDetailV2Adapter.java */
    /* renamed from: com.niming.weipa.ui.series.a.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5367a {
        /* renamed from: a */
        void mo6848a(VideoInfo2 videoInfo2, int i);
    }

    public SeriesDetailV2Adapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6651b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo2 videoInfo2) {
        if (!(view instanceof CommonVideoEmptyItemView) && (view instanceof CommonVideoItemView)) {
            CommonVideoItemView commonVideoItemView = (CommonVideoItemView) view;
            commonVideoItemView.setVideoItemViewListener(new CommonVideoItemView.AbstractC4890a() { // from class: com.niming.weipa.ui.series.a.c.1
                @Override // com.niming.weipa.p274ui.discovered.widget.CommonVideoItemView.AbstractC4890a
                /* renamed from: a */
                public void mo6849a(VideoInfo2 videoInfo22) {
                    if (SeriesDetailV2Adapter.this.f28686c != null) {
                        SeriesDetailV2Adapter.this.f28686c.mo6848a(videoInfo22, i);
                    }
                }
            });
            commonVideoItemView.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void m6850a(AbstractC5367a aVar) {
        this.f28686c = aVar;
    }
}
