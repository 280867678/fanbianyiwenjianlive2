package com.niming.weipa.ui.hot_video.activity;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class VideoListActivity_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private VideoListActivity f8785b;

    @UiThread
    public VideoListActivity_ViewBinding(VideoListActivity videoListActivity) {
        this(videoListActivity, videoListActivity.getWindow().getDecorView());
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        VideoListActivity videoListActivity = this.f8785b;
        if (videoListActivity != null) {
            this.f8785b = null;
            videoListActivity.fl_content = null;
            videoListActivity.llTitle = null;
            videoListActivity.flReturn = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }

    @UiThread
    public VideoListActivity_ViewBinding(VideoListActivity videoListActivity, View view) {
        this.f8785b = videoListActivity;
        videoListActivity.fl_content = (FrameLayout) e.c(view, R.id.fl_content, "field 'fl_content'", FrameLayout.class);
        videoListActivity.llTitle = (LinearLayout) e.c(view, R.id.ll_title, "field 'llTitle'", LinearLayout.class);
        videoListActivity.flReturn = (FrameLayout) e.c(view, R.id.back_button, "field 'flReturn'", FrameLayout.class);
    }
}
