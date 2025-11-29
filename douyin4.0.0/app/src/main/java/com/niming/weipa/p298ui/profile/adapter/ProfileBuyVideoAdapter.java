package com.niming.weipa.p298ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.p298ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.p298ui.profile.widget.BuyVideoItemView;

/* renamed from: com.niming.weipa.ui.profile.adapter.j */
/* loaded from: classes2.dex */
public class ProfileBuyVideoAdapter extends BaseEmptyAdapter<VideoInfo> {

    /* renamed from: c */
    AbstractC6045a f31334c;

    /* compiled from: ProfileBuyVideoAdapter.java */
    /* renamed from: com.niming.weipa.ui.profile.adapter.j$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6045a {
        /* renamed from: a */
        void m8326a(VideoInfo videoInfo, int i);
    }

    public ProfileBuyVideoAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6830a(Context context, int i, ViewGroup viewGroup) {
        return new BuyVideoItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6827b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, VideoInfo videoInfo) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("你还没有购买视频～");
        } else if (view instanceof BuyVideoItemView) {
            BuyVideoItemView buyVideoItemView = (BuyVideoItemView) view;
            buyVideoItemView.setPostVideoItemViewListener(new BuyVideoItemView.AbstractC6130a() { // from class: com.niming.weipa.ui.profile.adapter.j.1
                @Override // com.niming.weipa.p298ui.profile.widget.BuyVideoItemView.AbstractC6130a
                /* renamed from: a */
                public void mo8013a(VideoInfo videoInfo2) {
                    if (ProfileBuyVideoAdapter.this.f31334c != null) {
                        ProfileBuyVideoAdapter.this.f31334c.m8326a(videoInfo2, i);
                    }
                }
            });
            buyVideoItemView.setData(videoInfo);
        }
    }

    /* renamed from: a */
    public void m8327a(AbstractC6045a aVar) {
        this.f31334c = aVar;
    }
}
