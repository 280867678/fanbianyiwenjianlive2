package com.seven.movie.player.mvp.ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew;

/* loaded from: classes2.dex */
public class LocalPlayerActivity_ViewBinding implements Unbinder {
    private LocalPlayerActivity target;

    @UiThread
    public LocalPlayerActivity_ViewBinding(LocalPlayerActivity localPlayerActivity) {
        this(localPlayerActivity, localPlayerActivity.getWindow().getDecorView());
    }

    @UiThread
    public LocalPlayerActivity_ViewBinding(LocalPlayerActivity localPlayerActivity, View view) {
        this.target = localPlayerActivity;
        localPlayerActivity.hVideoView = (HVideoViewNew) Utils.findRequiredViewAsType(view, R.id.h_video_view, "field 'hVideoView'", HVideoViewNew.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        LocalPlayerActivity localPlayerActivity = this.target;
        if (localPlayerActivity != null) {
            this.target = null;
            localPlayerActivity.hVideoView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
