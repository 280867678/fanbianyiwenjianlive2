package com.seven.movie.cachemovie.mvp.p065ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.cachemovie.C3850R;
import com.seven.movie.common.view.HEditListView;

/* renamed from: com.seven.movie.cachemovie.mvp.ui.fragment.DownloadingFragment_ViewBinding */
/* loaded from: classes9.dex */
public class DownloadingFragment_ViewBinding implements Unbinder {
    private DownloadingFragment target;

    @UiThread
    public DownloadingFragment_ViewBinding(DownloadingFragment downloadingFragment, View view) {
        this.target = downloadingFragment;
        downloadingFragment.helvEditView = (HEditListView) Utils.findRequiredViewAsType(view, C3850R.C3855id.helv_edit_view, "field 'helvEditView'", HEditListView.class);
        downloadingFragment.rlContent = (LinearLayout) Utils.findRequiredViewAsType(view, C3850R.C3855id.rl_content, "field 'rlContent'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        DownloadingFragment downloadingFragment = this.target;
        if (downloadingFragment != null) {
            this.target = null;
            downloadingFragment.helvEditView = null;
            downloadingFragment.rlContent = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
