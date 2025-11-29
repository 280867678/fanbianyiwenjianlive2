package com.hex.wanshiwu.v2.nidongde.videoplay;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videoplay.VideoDetailsActivityV2_ViewBinding */
/* loaded from: classes2.dex */
public class VideoDetailsActivityV2_ViewBinding implements Unbinder {

    /* renamed from: a */
    public VideoDetailsActivityV2 f31611a;

    @UiThread
    public VideoDetailsActivityV2_ViewBinding(VideoDetailsActivityV2 videoDetailsActivityV2, View view) {
        this.f31611a = videoDetailsActivityV2;
        videoDetailsActivityV2.detailVideoPlayer = (StandardGSYVideoPlayer) Utils.m36106b(view, R.id.detail_video_player, "field 'detailVideoPlayer'", StandardGSYVideoPlayer.class);
        videoDetailsActivityV2.appBar = (AppBarLayout) Utils.m36106b(view, R.id.app_bar, "field 'appBar'", AppBarLayout.class);
        videoDetailsActivityV2.toolBarLayout = (CollapsingToolbarLayout) Utils.m36106b(view, R.id.toolbar_layout, "field 'toolBarLayout'", CollapsingToolbarLayout.class);
        videoDetailsActivityV2.mRecyclerView = (RecyclerView) Utils.m36106b(view, R.id.recycle, "field 'mRecyclerView'", RecyclerView.class);
        videoDetailsActivityV2.toolbar = (Toolbar) Utils.m36106b(view, R.id.toolbar, "field 'toolbar'", Toolbar.class);
        videoDetailsActivityV2.vipExpiredUI = Utils.m36108a(view, R.id.vip_expired_ui, "field 'vipExpiredUI'");
        videoDetailsActivityV2.goToChargeVipBtn = Utils.m36108a(view, R.id.go_to_charge_vip_btn, "field 'goToChargeVipBtn'");
    }

    @Override // butterknife.Unbinder
    @CallSuper
    /* renamed from: a */
    public void mo8934a() {
        VideoDetailsActivityV2 videoDetailsActivityV2 = this.f31611a;
        if (videoDetailsActivityV2 != null) {
            this.f31611a = null;
            videoDetailsActivityV2.detailVideoPlayer = null;
            videoDetailsActivityV2.appBar = null;
            videoDetailsActivityV2.toolBarLayout = null;
            videoDetailsActivityV2.mRecyclerView = null;
            videoDetailsActivityV2.toolbar = null;
            videoDetailsActivityV2.vipExpiredUI = null;
            videoDetailsActivityV2.goToChargeVipBtn = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
