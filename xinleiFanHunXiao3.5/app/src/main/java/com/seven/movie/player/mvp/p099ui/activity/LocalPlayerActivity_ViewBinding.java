package com.seven.movie.player.mvp.p099ui.activity;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.p099ui.widget.player.HVideoViewNew;

/* renamed from: com.seven.movie.player.mvp.ui.activity.LocalPlayerActivity_ViewBinding */
/* loaded from: classes3.dex */
public class LocalPlayerActivity_ViewBinding implements Unbinder {
    private LocalPlayerActivity target;

    @UiThread
    public LocalPlayerActivity_ViewBinding(LocalPlayerActivity localPlayerActivity) {
        this(localPlayerActivity, localPlayerActivity.getWindow().getDecorView());
    }

    @UiThread
    public LocalPlayerActivity_ViewBinding(LocalPlayerActivity localPlayerActivity, View view) {
        this.target = localPlayerActivity;
        localPlayerActivity.hVideoView = (HVideoViewNew) Utils.findRequiredViewAsType(view, C5255R.C5260id.h_video_view, "field 'hVideoView'", HVideoViewNew.class);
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
