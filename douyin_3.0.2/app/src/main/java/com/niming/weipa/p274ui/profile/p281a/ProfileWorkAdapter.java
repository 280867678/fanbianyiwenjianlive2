package com.niming.weipa.p274ui.profile.p281a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.baseadapter.BaseViewHolder;
import com.niming.framework.image.GlideApp;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p274ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p274ui.profile.widget.PostVideoItemView;
import com.niming.weipa.p274ui.profile.widget.VideoWorkItemView;
import com.niming.weipa.utils.L;

/* renamed from: com.niming.weipa.ui.profile.a.j */
/* loaded from: classes2.dex */
public class ProfileWorkAdapter extends BaseEmptyAdapter<VideoInfo2> {

    /* renamed from: c */
    AbstractC5220a f28255c;

    /* compiled from: ProfileWorkAdapter.java */
    /* renamed from: com.niming.weipa.ui.profile.a.j$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5220a {
        /* renamed from: a */
        void mo7302a(PostWork postWork, int i);

        /* renamed from: a */
        void mo7301a(VideoInfo2 videoInfo2, int i);

        /* renamed from: b */
        void mo7300b(VideoInfo2 videoInfo2, int i);
    }

    public ProfileWorkAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new PostVideoItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6651b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo2 videoInfo2) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        } else if (view instanceof PostVideoItemView) {
            PostVideoItemView postVideoItemView = (PostVideoItemView) view;
            postVideoItemView.setPostVideoItemViewListener(new PostVideoItemView.AbstractC5281a() { // from class: com.niming.weipa.ui.profile.a.j.1
                @Override // com.niming.weipa.p274ui.profile.widget.PostVideoItemView.AbstractC5281a
                /* renamed from: a */
                public void mo7155a(VideoInfo2 videoInfo22) {
                    if (ProfileWorkAdapter.this.f28255c != null) {
                        ProfileWorkAdapter.this.f28255c.mo7301a(videoInfo22, i);
                    }
                }

                @Override // com.niming.weipa.p274ui.profile.widget.PostVideoItemView.AbstractC5281a
                /* renamed from: b */
                public void mo7154b(VideoInfo2 videoInfo22) {
                    if (ProfileWorkAdapter.this.f28255c != null) {
                        ProfileWorkAdapter.this.f28255c.mo7300b(videoInfo22, i);
                    }
                }
            });
            postVideoItemView.setData(videoInfo2);
        } else {
            boolean z = view instanceof VideoWorkItemView;
        }
    }

    /* renamed from: a */
    public void m7440a(AbstractC5220a aVar) {
        this.f28255c = aVar;
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull BaseViewHolder cVar) {
        super.onViewRecycled(cVar);
        if (cVar.f6243a instanceof PostVideoItemView) {
            PostVideoItemView postVideoItemView = (PostVideoItemView) cVar.f6243a;
            if (postVideoItemView.f28434a != null) {
                L.m6387a("onViewRecycled", "onViewRecycled");
                GlideApp.m9644c(getContext()).m25347a((View) postVideoItemView.f28434a);
            }
        }
    }
}
