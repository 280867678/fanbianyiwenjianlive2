package com.niming.weipa.ui.discovered.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.niming.baseadapter.c;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.discovered.widget.DiscoverSortOtherTypeViewItem;

/* compiled from: DiscoveredDetailAdapter.java */
/* loaded from: classes2.dex */
public class d extends com.niming.baseadapter.b<VideoInfo2> {
    b q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscoveredDetailAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements DiscoverSortOtherTypeViewItem.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8456a;

        a(int i) {
            this.f8456a = i;
        }

        @Override // com.niming.weipa.ui.discovered.widget.DiscoverSortOtherTypeViewItem.b
        public void a(VideoInfo2 videoInfo2) {
            b bVar = d.this.q0;
            if (bVar != null) {
                bVar.a(videoInfo2, this.f8456a);
            }
        }
    }

    /* compiled from: DiscoveredDetailAdapter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(VideoInfo2 videoInfo2, int i);
    }

    public d(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new DiscoverSortOtherTypeViewItem(context);
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoInfo2 videoInfo2) {
        if (!(view instanceof CommonVideoEmptyItemView) && (view instanceof DiscoverSortOtherTypeViewItem)) {
            DiscoverSortOtherTypeViewItem discoverSortOtherTypeViewItem = (DiscoverSortOtherTypeViewItem) view;
            discoverSortOtherTypeViewItem.setVideoItemViewListener(new a(i));
            discoverSortOtherTypeViewItem.setData(videoInfo2);
        }
    }

    public void a(b bVar) {
        this.q0 = bVar;
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull c cVar) {
        super.onViewRecycled(cVar);
        View view = cVar.itemView;
        if (view instanceof DiscoverSortOtherTypeViewItem) {
            DiscoverSortOtherTypeViewItem discoverSortOtherTypeViewItem = (DiscoverSortOtherTypeViewItem) view;
            com.niming.framework.image.a.c(getContext()).a((View) discoverSortOtherTypeViewItem.o0);
            com.niming.framework.image.a.c(getContext()).a((View) discoverSortOtherTypeViewItem.q0);
        }
    }
}
