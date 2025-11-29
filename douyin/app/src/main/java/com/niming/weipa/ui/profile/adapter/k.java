package com.niming.weipa.ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.widget.VideoItemView;

/* compiled from: ProfileLikeAdapter.java */
/* loaded from: classes2.dex */
public class k extends com.niming.baseadapter.b<VideoInfo2> {
    b q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileLikeAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements VideoItemView.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8970a;

        a(int i) {
            this.f8970a = i;
        }

        @Override // com.niming.weipa.widget.VideoItemView.a
        public void a(VideoInfo2 videoInfo2) {
            b bVar = k.this.q0;
            if (bVar != null) {
                bVar.a(videoInfo2, this.f8970a);
            }
        }
    }

    /* compiled from: ProfileLikeAdapter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(VideoInfo2 videoInfo2, int i);
    }

    public k(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new VideoItemView(context);
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoInfo2 videoInfo2) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("快去点亮您喜歡的大咪咪～～");
        } else if (view instanceof VideoItemView) {
            VideoItemView videoItemView = (VideoItemView) view;
            videoItemView.setVideoItemViewListener(new a(i));
            videoItemView.setData(videoInfo2);
        }
    }

    public void a(b bVar) {
        this.q0 = bVar;
    }
}
