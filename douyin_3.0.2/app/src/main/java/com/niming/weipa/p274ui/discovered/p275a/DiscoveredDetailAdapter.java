package com.niming.weipa.p274ui.discovered.p275a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p274ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p274ui.discovered.widget.DiscoverSortOtherTypeViewItem;

/* renamed from: com.niming.weipa.ui.discovered.a.e */
/* loaded from: classes2.dex */
public class DiscoveredDetailAdapter extends BaseEmptyAdapter<VideoInfo2> {

    /* renamed from: c */
    AbstractC4884a f27148c;

    /* compiled from: DiscoveredDetailAdapter.java */
    /* renamed from: com.niming.weipa.ui.discovered.a.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4884a {
        /* renamed from: a */
        void mo8697a(VideoInfo2 videoInfo2, int i);
    }

    public DiscoveredDetailAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new DiscoverSortOtherTypeViewItem(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6651b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo2 videoInfo2) {
        if (!(view instanceof CommonVideoEmptyItemView) && (view instanceof DiscoverSortOtherTypeViewItem)) {
            DiscoverSortOtherTypeViewItem discoverSortOtherTypeViewItem = (DiscoverSortOtherTypeViewItem) view;
            discoverSortOtherTypeViewItem.setVideoItemViewListener(new DiscoverSortOtherTypeViewItem.AbstractC4892b() { // from class: com.niming.weipa.ui.discovered.a.e.1
                @Override // com.niming.weipa.p274ui.discovered.widget.DiscoverSortOtherTypeViewItem.AbstractC4892b
                /* renamed from: a */
                public void mo8667a(VideoInfo2 videoInfo22) {
                    if (DiscoveredDetailAdapter.this.f27148c != null) {
                        DiscoveredDetailAdapter.this.f27148c.mo8697a(videoInfo22, i);
                    }
                }
            });
            discoverSortOtherTypeViewItem.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void m8698a(AbstractC4884a aVar) {
        this.f27148c = aVar;
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull BaseViewHolder cVar) {
        super.onViewRecycled(cVar);
        if (cVar.f6243a instanceof DiscoverSortOtherTypeViewItem) {
            DiscoverSortOtherTypeViewItem discoverSortOtherTypeViewItem = (DiscoverSortOtherTypeViewItem) cVar.f6243a;
            GlideApp.m9644c(getContext()).m25347a((View) discoverSortOtherTypeViewItem.f27193a);
            GlideApp.m9644c(getContext()).m25347a((View) discoverSortOtherTypeViewItem.f27194b);
        }
    }
}
