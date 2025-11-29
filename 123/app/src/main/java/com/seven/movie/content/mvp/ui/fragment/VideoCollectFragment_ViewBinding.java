package com.seven.movie.content.mvp.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.content.R;

/* loaded from: classes11.dex */
public class VideoCollectFragment_ViewBinding implements Unbinder {
    private VideoCollectFragment target;

    @UiThread
    public VideoCollectFragment_ViewBinding(VideoCollectFragment videoCollectFragment, View view) {
        this.target = videoCollectFragment;
        videoCollectFragment.helvEditView = (HEditListView) Utils.findRequiredViewAsType(view, R.id.helv_view, "field 'helvEditView'", HEditListView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        VideoCollectFragment videoCollectFragment = this.target;
        if (videoCollectFragment != null) {
            this.target = null;
            videoCollectFragment.helvEditView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
