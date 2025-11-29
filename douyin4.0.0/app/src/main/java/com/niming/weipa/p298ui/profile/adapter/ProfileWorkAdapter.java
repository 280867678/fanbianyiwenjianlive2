package com.niming.weipa.p298ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.profile.widget.PostVideoItemView;
import com.niming.weipa.p298ui.profile.widget.VideoWorkItemView;
import com.niming.weipa.utils.L;

/* renamed from: com.niming.weipa.ui.profile.adapter.n */
/* loaded from: classes2.dex */
public class ProfileWorkAdapter extends BaseEmptyAdapter<VideoInfo2> {

    /* renamed from: c */
    AbstractC6052a f31344c;

    /* compiled from: ProfileWorkAdapter.java */
    /* renamed from: com.niming.weipa.ui.profile.adapter.n$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6052a {
        /* renamed from: a */
        void mo8140a(PostWork postWork, int i);

        /* renamed from: a */
        void mo8139a(VideoInfo2 videoInfo2, int i);

        /* renamed from: b */
        void mo8138b(VideoInfo2 videoInfo2, int i);
    }

    public ProfileWorkAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6830a(Context context, int i, ViewGroup viewGroup) {
        return new PostVideoItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6827b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo2 videoInfo2) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        } else if (view instanceof PostVideoItemView) {
            PostVideoItemView postVideoItemView = (PostVideoItemView) view;
            postVideoItemView.setPostVideoItemViewListener(new PostVideoItemView.AbstractC6146a() { // from class: com.niming.weipa.ui.profile.adapter.n.1
                @Override // com.niming.weipa.p298ui.profile.widget.PostVideoItemView.AbstractC6146a
                /* renamed from: a */
                public void mo7943a(VideoInfo2 videoInfo22) {
                    if (ProfileWorkAdapter.this.f31344c != null) {
                        ProfileWorkAdapter.this.f31344c.mo8139a(videoInfo22, i);
                    }
                }

                @Override // com.niming.weipa.p298ui.profile.widget.PostVideoItemView.AbstractC6146a
                /* renamed from: b */
                public void mo7942b(VideoInfo2 videoInfo22) {
                    if (ProfileWorkAdapter.this.f31344c != null) {
                        ProfileWorkAdapter.this.f31344c.mo8138b(videoInfo22, i);
                    }
                }
            });
            postVideoItemView.setData(videoInfo2);
        } else {
            boolean z = view instanceof VideoWorkItemView;
        }
    }

    /* renamed from: a */
    public void m8312a(AbstractC6052a aVar) {
        this.f31344c = aVar;
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull BaseViewHolder cVar) {
        super.onViewRecycled(cVar);
        if (cVar.itemView instanceof PostVideoItemView) {
            PostVideoItemView postVideoItemView = (PostVideoItemView) cVar.itemView;
            if (postVideoItemView.f31561a != null) {
                L.m6439a("onViewRecycled", "onViewRecycled");
                GlideApp.m12024c(getContext()).m28480a((View) postVideoItemView.f31561a);
            }
        }
    }
}
