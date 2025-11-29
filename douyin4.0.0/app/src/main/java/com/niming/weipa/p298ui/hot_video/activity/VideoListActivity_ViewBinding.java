package com.niming.weipa.p298ui.hot_video.activity;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.hot_video.activity.VideoListActivity_ViewBinding */
/* loaded from: classes2.dex */
public class VideoListActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private VideoListActivity f30673b;

    @UiThread
    public VideoListActivity_ViewBinding(VideoListActivity videoListActivity) {
        this(videoListActivity, videoListActivity.getWindow().getDecorView());
    }

    @UiThread
    public VideoListActivity_ViewBinding(VideoListActivity videoListActivity, View view) {
        this.f30673b = videoListActivity;
        videoListActivity.fl_content = (FrameLayout) Utils.m34300b(view, R.id.fl_content, "field 'fl_content'", FrameLayout.class);
        videoListActivity.llTitle = (LinearLayout) Utils.m34300b(view, R.id.ll_title, "field 'llTitle'", LinearLayout.class);
        videoListActivity.flReturn = (FrameLayout) Utils.m34300b(view, R.id.back_button, "field 'flReturn'", FrameLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        VideoListActivity videoListActivity = this.f30673b;
        if (videoListActivity != null) {
            this.f30673b = null;
            videoListActivity.fl_content = null;
            videoListActivity.llTitle = null;
            videoListActivity.flReturn = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
