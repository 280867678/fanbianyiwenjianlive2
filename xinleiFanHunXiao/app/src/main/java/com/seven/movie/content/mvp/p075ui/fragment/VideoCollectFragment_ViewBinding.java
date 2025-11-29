package com.seven.movie.content.mvp.p075ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.content.C4386R;

/* renamed from: com.seven.movie.content.mvp.ui.fragment.VideoCollectFragment_ViewBinding */
/* loaded from: classes11.dex */
public class VideoCollectFragment_ViewBinding implements Unbinder {
    private VideoCollectFragment target;

    @UiThread
    public VideoCollectFragment_ViewBinding(VideoCollectFragment videoCollectFragment, View view) {
        this.target = videoCollectFragment;
        videoCollectFragment.helvEditView = (HEditListView) Utils.findRequiredViewAsType(view, C4386R.C4391id.helv_view, "field 'helvEditView'", HEditListView.class);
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
