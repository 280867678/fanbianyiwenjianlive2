package com.niming.weipa.p298ui.search.p311a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.search.view.FinallySearchItemView;

/* renamed from: com.niming.weipa.ui.search.a.c */
/* loaded from: classes2.dex */
public class FinallySearchAdapter extends BaseAdapter<VideoInfo2> {

    /* renamed from: a */
    AbstractC6290a f31918a;

    /* compiled from: FinallySearchAdapter.java */
    /* renamed from: com.niming.weipa.ui.search.a.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6290a {
        /* renamed from: a */
        void mo7401a(VideoInfo2 videoInfo2, int i);
    }

    public FinallySearchAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new FinallySearchItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo2 videoInfo2) {
        if (view instanceof FinallySearchItemView) {
            FinallySearchItemView finallySearchItemView = (FinallySearchItemView) view;
            finallySearchItemView.setVideoItemViewListener(new FinallySearchItemView.AbstractC6347a() { // from class: com.niming.weipa.ui.search.a.c.1
                @Override // com.niming.weipa.p298ui.search.view.FinallySearchItemView.AbstractC6347a
                /* renamed from: a */
                public void mo7203a(VideoInfo2 videoInfo22) {
                    if (FinallySearchAdapter.this.f31918a != null) {
                        FinallySearchAdapter.this.f31918a.mo7401a(videoInfo22, i);
                    }
                }
            });
            finallySearchItemView.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void m7437a(AbstractC6290a aVar) {
        this.f31918a = aVar;
    }
}
