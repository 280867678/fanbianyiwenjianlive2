package com.niming.weipa.ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.discovered.widget.CommonVideoItemView;

/* compiled from: DiscoveredVideoAdapter.java */
/* loaded from: classes2.dex */
public class b extends com.niming.baseadapter.a<VideoInfo2> {
    AbstractC0300b o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredVideoAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements CommonVideoItemView.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8477a;

        a(int i) {
            this.f8477a = i;
        }

        @Override // com.niming.weipa.ui.discovered.widget.CommonVideoItemView.a
        public void a(VideoInfo2 videoInfo2) {
            AbstractC0300b bVar = b.this.o0;
            if (bVar != null) {
                bVar.a(videoInfo2, this.f8477a);
            }
        }
    }

    /* compiled from: DiscoveredVideoAdapter.java */
    /* renamed from: com.niming.weipa.ui.discovered.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0300b {
        void a(VideoInfo2 videoInfo2, int i);
    }

    public b(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoInfo2 videoInfo2) {
        if (view instanceof DiscoveredVideoItemView) {
            DiscoveredVideoItemView discoveredVideoItemView = (DiscoveredVideoItemView) view;
            discoveredVideoItemView.setVideoItemViewListener(new a(i));
            discoveredVideoItemView.setData(videoInfo2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new DiscoveredVideoItemView(context);
    }

    public void a(AbstractC0300b bVar) {
        this.o0 = bVar;
    }
}
