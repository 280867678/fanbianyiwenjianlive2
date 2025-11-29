package com.niming.weipa.p298ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.widget.VideoItemView;

/* renamed from: com.niming.weipa.ui.profile.adapter.k */
/* loaded from: classes2.dex */
public class ProfileLikeAdapter extends BaseEmptyAdapter<VideoInfo2> {

    /* renamed from: c */
    AbstractC6047a f31337c;

    /* compiled from: ProfileLikeAdapter.java */
    /* renamed from: com.niming.weipa.ui.profile.adapter.k$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6047a {
        /* renamed from: a */
        void m8323a(VideoInfo2 videoInfo2, int i);
    }

    public ProfileLikeAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6830a(Context context, int i, ViewGroup viewGroup) {
        return new VideoItemView(context);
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
            ((CommonVideoEmptyItemView) view).setData("快去点亮您喜歡的大咪咪～～");
        } else if (view instanceof VideoItemView) {
            VideoItemView videoItemView = (VideoItemView) view;
            videoItemView.setVideoItemViewListener(new VideoItemView.AbstractC6602a() { // from class: com.niming.weipa.ui.profile.adapter.k.1
                @Override // com.niming.weipa.widget.VideoItemView.AbstractC6602a
                /* renamed from: a */
                public void mo6221a(VideoInfo2 videoInfo22) {
                    if (ProfileLikeAdapter.this.f31337c != null) {
                        ProfileLikeAdapter.this.f31337c.m8323a(videoInfo22, i);
                    }
                }
            });
            videoItemView.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void m8324a(AbstractC6047a aVar) {
        this.f31337c = aVar;
    }
}
