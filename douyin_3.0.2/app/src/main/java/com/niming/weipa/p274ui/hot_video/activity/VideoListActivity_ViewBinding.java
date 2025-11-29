package com.niming.weipa.p274ui.hot_video.activity;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;

/* renamed from: com.niming.weipa.ui.hot_video.activity.VideoListActivity_ViewBinding */
/* loaded from: classes2.dex */
public class VideoListActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private VideoListActivity f27706b;

    @UiThread
    public VideoListActivity_ViewBinding(VideoListActivity videoListActivity) {
        this(videoListActivity, videoListActivity.getWindow().getDecorView());
    }

    @UiThread
    public VideoListActivity_ViewBinding(VideoListActivity videoListActivity, View view) {
        this.f27706b = videoListActivity;
        videoListActivity.fl_content = (FrameLayout) Utils.m30443b(view, R.id.fl_content, "field 'fl_content'", FrameLayout.class);
        videoListActivity.llTitle = (LinearLayout) Utils.m30443b(view, R.id.ll_title, "field 'llTitle'", LinearLayout.class);
        videoListActivity.flReturn = (FrameLayout) Utils.m30443b(view, R.id.back_button, "field 'flReturn'", FrameLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        VideoListActivity videoListActivity = this.f27706b;
        if (videoListActivity != null) {
            this.f27706b = null;
            videoListActivity.fl_content = null;
            videoListActivity.llTitle = null;
            videoListActivity.flReturn = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
