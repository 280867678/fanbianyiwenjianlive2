package com.niming.weipa.f.c.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.discovered.widget.CommonVideoItemView;

/* compiled from: SeriesDetailV2Adapter.java */
/* loaded from: classes2.dex */
public class b extends com.niming.baseadapter.b<VideoInfo2> {
    AbstractC0295b q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SeriesDetailV2Adapter.java */
    /* loaded from: classes2.dex */
    public class a implements CommonVideoItemView.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8434a;

        a(int i) {
            this.f8434a = i;
        }

        @Override // com.niming.weipa.ui.discovered.widget.CommonVideoItemView.a
        public void a(VideoInfo2 videoInfo2) {
            AbstractC0295b bVar = b.this.q0;
            if (bVar != null) {
                bVar.a(videoInfo2, this.f8434a);
            }
        }
    }

    /* compiled from: SeriesDetailV2Adapter.java */
    /* renamed from: com.niming.weipa.f.c.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface AbstractC0295b {
        void a(VideoInfo2 videoInfo2, int i);
    }

    public b(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoItemView(context);
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoInfo2 videoInfo2) {
        if (!(view instanceof CommonVideoEmptyItemView) && (view instanceof CommonVideoItemView)) {
            CommonVideoItemView commonVideoItemView = (CommonVideoItemView) view;
            commonVideoItemView.setVideoItemViewListener(new a(i));
            commonVideoItemView.setData(videoInfo2);
        }
    }

    public void a(AbstractC0295b bVar) {
        this.q0 = bVar;
    }
}
