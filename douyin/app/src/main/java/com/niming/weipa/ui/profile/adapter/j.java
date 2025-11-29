package com.niming.weipa.ui.profile.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.ui.discovered.widget.CommonVideoEmptyItemView;
import com.niming.weipa.ui.profile.widget.BuyVideoItemView;

/* compiled from: ProfileBuyVideoAdapter.java */
/* loaded from: classes2.dex */
public class j extends com.niming.baseadapter.b<VideoInfo> {
    b q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProfileBuyVideoAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements BuyVideoItemView.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8968a;

        a(int i) {
            this.f8968a = i;
        }

        @Override // com.niming.weipa.ui.profile.widget.BuyVideoItemView.a
        public void a(VideoInfo videoInfo) {
            b bVar = j.this.q0;
            if (bVar != null) {
                bVar.a(videoInfo, this.f8968a);
            }
        }
    }

    /* compiled from: ProfileBuyVideoAdapter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(VideoInfo videoInfo, int i);
    }

    public j(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new BuyVideoItemView(context);
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
        return new CommonVideoEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VideoInfo videoInfo) {
        if (view instanceof CommonVideoEmptyItemView) {
            ((CommonVideoEmptyItemView) view).setData("你还没有购买视频～");
        } else if (view instanceof BuyVideoItemView) {
            BuyVideoItemView buyVideoItemView = (BuyVideoItemView) view;
            buyVideoItemView.setPostVideoItemViewListener(new a(i));
            buyVideoItemView.setData(videoInfo);
        }
    }

    public void a(b bVar) {
        this.q0 = bVar;
    }
}
