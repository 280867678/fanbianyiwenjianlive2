package com.niming.weipa.p274ui.profile.p281a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p274ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.widget.VideoItemView;

/* renamed from: com.niming.weipa.ui.profile.a.i */
/* loaded from: classes2.dex */
public class ProfileLikeAdapter extends BaseEmptyAdapter<VideoInfo2> {

    /* renamed from: c */
    AbstractC5218a f28252c;

    /* compiled from: ProfileLikeAdapter.java */
    /* renamed from: com.niming.weipa.ui.profile.a.i$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5218a {
        /* renamed from: a */
        void mo7314a(VideoInfo2 videoInfo2, int i);
    }

    public ProfileLikeAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new VideoItemView(context);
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
            ((CommonVideoEmptyItemView) view).setData("快去点亮您喜歡的大咪咪～～");
        } else if (view instanceof VideoItemView) {
            VideoItemView videoItemView = (VideoItemView) view;
            videoItemView.setVideoItemViewListener(new VideoItemView.AbstractC5546a() { // from class: com.niming.weipa.ui.profile.a.i.1
                @Override // com.niming.weipa.widget.VideoItemView.AbstractC5546a
                /* renamed from: a */
                public void mo6248a(VideoInfo2 videoInfo22) {
                    if (ProfileLikeAdapter.this.f28252c != null) {
                        ProfileLikeAdapter.this.f28252c.mo7314a(videoInfo22, i);
                    }
                }
            });
            videoItemView.setData(videoInfo2);
        }
    }

    /* renamed from: a */
    public void m7443a(AbstractC5218a aVar) {
        this.f28252c = aVar;
    }
}
