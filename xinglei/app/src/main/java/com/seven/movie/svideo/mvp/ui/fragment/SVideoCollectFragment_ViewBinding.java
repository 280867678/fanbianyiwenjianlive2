package com.seven.movie.svideo.mvp.ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.svideo.R;

/* loaded from: classes5.dex */
public class SVideoCollectFragment_ViewBinding implements Unbinder {
    private SVideoCollectFragment target;

    @UiThread
    public SVideoCollectFragment_ViewBinding(SVideoCollectFragment sVideoCollectFragment, View view) {
        this.target = sVideoCollectFragment;
        sVideoCollectFragment.helvEditView = (HEditListView) Utils.findRequiredViewAsType(view, R.id.helv_view, "field 'helvEditView'", HEditListView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SVideoCollectFragment sVideoCollectFragment = this.target;
        if (sVideoCollectFragment != null) {
            this.target = null;
            sVideoCollectFragment.helvEditView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
