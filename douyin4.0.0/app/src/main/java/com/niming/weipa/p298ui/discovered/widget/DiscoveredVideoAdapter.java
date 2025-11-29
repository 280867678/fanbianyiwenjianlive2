package com.niming.weipa.p298ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoItemView;

/* renamed from: com.niming.weipa.ui.discovered.widget.b */
/* loaded from: classes2.dex */
public class DiscoveredVideoAdapter extends BaseAdapter<VideoInfo2> {

    /* renamed from: a */
    AbstractC5355a f29567a;

    /* compiled from: DiscoveredVideoAdapter.java */
    /* renamed from: com.niming.weipa.ui.discovered.widget.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5355a {
        /* renamed from: a */
        void m10854a(VideoInfo2 videoInfo2, int i);
    }

    public DiscoveredVideoAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new DiscoveredVideoItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo2 videoInfo2) {
        if (view instanceof DiscoveredVideoItemView) {
            DiscoveredVideoItemView discoveredVideoItemView = (DiscoveredVideoItemView) view;
            discoveredVideoItemView.setVideoItemViewListener(new CommonVideoItemView.AbstractC5345a() { // from class: com.niming.weipa.ui.discovered.widget.b.1
                @Override // com.niming.weipa.p298ui.discovered.widget.CommonVideoItemView.AbstractC5345a
                /* renamed from: a */
                public void mo7149a(VideoInfo2 videoInfo22) {
                    if (DiscoveredVideoAdapter.this.f29567a != null) {
                        DiscoveredVideoAdapter.this.f29567a.m10854a(videoInfo22, i);
                    }
                }
            });
            discoveredVideoItemView.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void m10855a(AbstractC5355a aVar) {
        this.f29567a = aVar;
    }
}
