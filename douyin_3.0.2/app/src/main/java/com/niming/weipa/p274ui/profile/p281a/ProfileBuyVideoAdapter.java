package com.niming.weipa.p274ui.profile.p281a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p274ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p274ui.profile.widget.BuyVideoItemView;

/* renamed from: com.niming.weipa.ui.profile.a.h */
/* loaded from: classes2.dex */
public class ProfileBuyVideoAdapter extends BaseEmptyAdapter<VideoInfo> {

    /* renamed from: c */
    AbstractC5216a f28249c;

    /* compiled from: ProfileBuyVideoAdapter.java */
    /* renamed from: com.niming.weipa.ui.profile.a.h$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5216a {
        /* renamed from: a */
        void mo7445a(VideoInfo videoInfo, int i);
    }

    public ProfileBuyVideoAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new BuyVideoItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6651b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo videoInfo) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("你还没有购买视频～");
        } else if (view instanceof BuyVideoItemView) {
            BuyVideoItemView buyVideoItemView = (BuyVideoItemView) view;
            buyVideoItemView.setPostVideoItemViewListener(new BuyVideoItemView.AbstractC5270a() { // from class: com.niming.weipa.ui.profile.a.h.1
                @Override // com.niming.weipa.p274ui.profile.widget.BuyVideoItemView.AbstractC5270a
                /* renamed from: a */
                public void mo7203a(VideoInfo videoInfo2) {
                    if (ProfileBuyVideoAdapter.this.f28249c != null) {
                        ProfileBuyVideoAdapter.this.f28249c.mo7445a(videoInfo2, i);
                    }
                }
            });
            buyVideoItemView.setData(videoInfo);
        }
    }

    /* renamed from: a */
    public void m7446a(AbstractC5216a aVar) {
        this.f28249c = aVar;
    }
}
