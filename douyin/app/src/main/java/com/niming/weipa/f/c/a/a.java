package com.niming.weipa.f.c.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.ui.series.widget.SeriesDetailItemView;

/* compiled from: SeriesDetailAdapter.java */
/* loaded from: classes2.dex */
public class a extends com.niming.baseadapter.a<VideoInfo> {
    b o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SeriesDetailAdapter.java */
    /* renamed from: com.niming.weipa.f.c.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0294a implements SeriesDetailItemView.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8432a;

        C0294a(int i) {
            this.f8432a = i;
        }

        @Override // com.niming.weipa.ui.series.widget.SeriesDetailItemView.a
        public void a(VideoInfo videoInfo) {
            b bVar = a.this.o0;
            if (bVar != null) {
                bVar.a(videoInfo, this.f8432a);
            }
        }
    }

    /* compiled from: SeriesDetailAdapter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(VideoInfo videoInfo, int i);
    }

    public a(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoInfo videoInfo) {
        if (view instanceof SeriesDetailItemView) {
            SeriesDetailItemView seriesDetailItemView = (SeriesDetailItemView) view;
            seriesDetailItemView.setSeriesDetailItemViewListener(new C0294a(i));
            seriesDetailItemView.setData(videoInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new SeriesDetailItemView(context);
    }

    public void a(b bVar) {
        this.o0 = bVar;
    }
}
