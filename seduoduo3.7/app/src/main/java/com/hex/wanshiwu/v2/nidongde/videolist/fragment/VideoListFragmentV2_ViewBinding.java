package com.hex.wanshiwu.v2.nidongde.videolist.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videolist.fragment.VideoListFragmentV2_ViewBinding */
/* loaded from: classes2.dex */
public class VideoListFragmentV2_ViewBinding implements Unbinder {

    /* renamed from: a */
    public VideoListFragmentV2 f31578a;

    @UiThread
    public VideoListFragmentV2_ViewBinding(VideoListFragmentV2 videoListFragmentV2, View view) {
        this.f31578a = videoListFragmentV2;
        videoListFragmentV2.mRecyclerView = (RecyclerView) Utils.m36106b(view, R.id.recycle, "field 'mRecyclerView'", RecyclerView.class);
        videoListFragmentV2.mSwipeRefreshLayout = (SwipeRefreshLayout) Utils.m36106b(view, R.id.swipe_refresh_layout, "field 'mSwipeRefreshLayout'", SwipeRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    /* renamed from: a */
    public void mo8934a() {
        VideoListFragmentV2 videoListFragmentV2 = this.f31578a;
        if (videoListFragmentV2 != null) {
            this.f31578a = null;
            videoListFragmentV2.mRecyclerView = null;
            videoListFragmentV2.mSwipeRefreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
