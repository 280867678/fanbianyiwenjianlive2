package com.niming.weipa.ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.niming.baseadapter.c;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.profile.widget.PostVideoItemView;
import com.niming.weipa.ui.profile.widget.VideoWorkItemView;
import com.niming.weipa.utils.u;

/* compiled from: ProfileWorkAdapter.java */
/* loaded from: classes2.dex */
public class n extends com.niming.baseadapter.b<VideoInfo2> {
    b q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileWorkAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements PostVideoItemView.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8972a;

        a(int i) {
            this.f8972a = i;
        }

        @Override // com.niming.weipa.ui.profile.widget.PostVideoItemView.b
        public void a(VideoInfo2 videoInfo2) {
            b bVar = n.this.q0;
            if (bVar != null) {
                bVar.a(videoInfo2, this.f8972a);
            }
        }

        @Override // com.niming.weipa.ui.profile.widget.PostVideoItemView.b
        public void b(VideoInfo2 videoInfo2) {
            b bVar = n.this.q0;
            if (bVar != null) {
                bVar.b(videoInfo2, this.f8972a);
            }
        }
    }

    /* compiled from: ProfileWorkAdapter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(PostWork postWork, int i);

        void a(VideoInfo2 videoInfo2, int i);

        void b(VideoInfo2 videoInfo2, int i);
    }

    public n(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new PostVideoItemView(context);
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoInfo2 videoInfo2) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("空空乳液～");
        } else if (view instanceof PostVideoItemView) {
            PostVideoItemView postVideoItemView = (PostVideoItemView) view;
            postVideoItemView.setPostVideoItemViewListener(new a(i));
            postVideoItemView.setData(videoInfo2);
        } else {
            boolean z = view instanceof VideoWorkItemView;
        }
    }

    public void a(b bVar) {
        this.q0 = bVar;
    }

    /* renamed from: a */
    public void onViewRecycled(@NonNull c cVar) {
        super.onViewRecycled(cVar);
        View view = cVar.itemView;
        if (view instanceof PostVideoItemView) {
            PostVideoItemView postVideoItemView = (PostVideoItemView) view;
            if (postVideoItemView.t0 != null) {
                u.a("onViewRecycled", "onViewRecycled");
                com.niming.framework.image.a.c(getContext()).a((View) postVideoItemView.t0);
            }
        }
    }
}
