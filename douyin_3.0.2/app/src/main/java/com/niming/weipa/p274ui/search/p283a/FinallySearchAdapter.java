package com.niming.weipa.p274ui.search.p283a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p274ui.search.view.FinallySearchItemView;

/* renamed from: com.niming.weipa.ui.search.a.c */
/* loaded from: classes2.dex */
public class FinallySearchAdapter extends BaseAdapter<VideoInfo2> {

    /* renamed from: a */
    AbstractC5297a f28508a;

    /* compiled from: FinallySearchAdapter.java */
    /* renamed from: com.niming.weipa.ui.search.a.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5297a {
        /* renamed from: a */
        void mo7066a(VideoInfo2 videoInfo2, int i);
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
            finallySearchItemView.setVideoItemViewListener(new FinallySearchItemView.AbstractC5341a() { // from class: com.niming.weipa.ui.search.a.c.1
                @Override // com.niming.weipa.p274ui.search.view.FinallySearchItemView.AbstractC5341a
                /* renamed from: a */
                public void mo6915a(VideoInfo2 videoInfo22) {
                    if (FinallySearchAdapter.this.f28508a != null) {
                        FinallySearchAdapter.this.f28508a.mo7066a(videoInfo22, i);
                    }
                }
            });
            finallySearchItemView.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void m7098a(AbstractC5297a aVar) {
        this.f28508a = aVar;
    }
}
