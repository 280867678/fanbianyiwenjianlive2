package com.niming.weipa.p298ui.discovered.p301a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.discovered.widget.DiscoverSortOtherTypeViewItem;

/* renamed from: com.niming.weipa.ui.discovered.a.d */
/* loaded from: classes2.dex */
public class DiscoveredDetailAdapter extends BaseEmptyAdapter<VideoInfo2> {

    /* renamed from: c */
    AbstractC5329a f29468c;

    /* compiled from: DiscoveredDetailAdapter.java */
    /* renamed from: com.niming.weipa.ui.discovered.a.d$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5329a {
        /* renamed from: a */
        void m10944a(VideoInfo2 videoInfo2, int i);
    }

    public DiscoveredDetailAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6830a(Context context, int i, ViewGroup viewGroup) {
        return new DiscoverSortOtherTypeViewItem(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6827b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo2 videoInfo2) {
        if (!(view instanceof CommonVideoEmptyItemView) && (view instanceof DiscoverSortOtherTypeViewItem)) {
            DiscoverSortOtherTypeViewItem discoverSortOtherTypeViewItem = (DiscoverSortOtherTypeViewItem) view;
            discoverSortOtherTypeViewItem.setVideoItemViewListener(new DiscoverSortOtherTypeViewItem.AbstractC5347b() { // from class: com.niming.weipa.ui.discovered.a.d.1
                @Override // com.niming.weipa.p298ui.discovered.widget.DiscoverSortOtherTypeViewItem.AbstractC5347b
                /* renamed from: a */
                public void mo10877a(VideoInfo2 videoInfo22) {
                    if (DiscoveredDetailAdapter.this.f29468c != null) {
                        DiscoveredDetailAdapter.this.f29468c.m10944a(videoInfo22, i);
                    }
                }
            });
            discoverSortOtherTypeViewItem.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void m10945a(AbstractC5329a aVar) {
        this.f29468c = aVar;
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull BaseViewHolder cVar) {
        super.onViewRecycled(cVar);
        if (cVar.itemView instanceof DiscoverSortOtherTypeViewItem) {
            DiscoverSortOtherTypeViewItem discoverSortOtherTypeViewItem = (DiscoverSortOtherTypeViewItem) cVar.itemView;
            GlideApp.m12024c(getContext()).m28480a((View) discoverSortOtherTypeViewItem.f29533a);
            GlideApp.m12024c(getContext()).m28480a((View) discoverSortOtherTypeViewItem.f29534b);
        }
    }
}
