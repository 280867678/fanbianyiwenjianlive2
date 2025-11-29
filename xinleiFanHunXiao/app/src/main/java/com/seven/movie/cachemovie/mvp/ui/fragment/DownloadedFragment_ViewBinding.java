package com.seven.movie.cachemovie.mvp.ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.cachemovie.R;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonres.recyclerview.PullToRefreshRecyclerView;

/* loaded from: classes9.dex */
public class DownloadedFragment_ViewBinding implements Unbinder {
    private DownloadedFragment target;

    @UiThread
    public DownloadedFragment_ViewBinding(DownloadedFragment downloadedFragment, View view) {
        this.target = downloadedFragment;
        downloadedFragment.ptrRecyclerView = (PullToRefreshRecyclerView) Utils.findRequiredViewAsType(view, R.id.ptr_recycler_view, "field 'ptrRecyclerView'", PullToRefreshRecyclerView.class);
        downloadedFragment.helvEditView = (HEditListView) Utils.findRequiredViewAsType(view, R.id.helv_edit_view, "field 'helvEditView'", HEditListView.class);
        downloadedFragment.rlContent = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.rl_content, "field 'rlContent'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        DownloadedFragment downloadedFragment = this.target;
        if (downloadedFragment != null) {
            this.target = null;
            downloadedFragment.ptrRecyclerView = null;
            downloadedFragment.helvEditView = null;
            downloadedFragment.rlContent = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
