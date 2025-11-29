package com.seven.movie.lvideo.mvp.ui.fragment;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonres.widget.SearchBtnView;
import com.seven.movie.lvideo.R;

/* loaded from: classes14.dex */
public class WorksListFragment_ViewBinding implements Unbinder {
    private WorksListFragment target;

    @UiThread
    public WorksListFragment_ViewBinding(WorksListFragment worksListFragment, View view) {
        this.target = worksListFragment;
        worksListFragment.helvEditView = (HEditListView) Utils.findRequiredViewAsType(view, R.id.helv_edit_view, "field 'helvEditView'", HEditListView.class);
        worksListFragment.rlContent = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.rl_content, "field 'rlContent'", LinearLayout.class);
        worksListFragment.tvUpdata = (TextView) Utils.findRequiredViewAsType(view, R.id.tv_updata, "field 'tvUpdata'", TextView.class);
        worksListFragment.searchBtnView = (SearchBtnView) Utils.findRequiredViewAsType(view, R.id.search_text, "field 'searchBtnView'", SearchBtnView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        WorksListFragment worksListFragment = this.target;
        if (worksListFragment != null) {
            this.target = null;
            worksListFragment.helvEditView = null;
            worksListFragment.rlContent = null;
            worksListFragment.tvUpdata = null;
            worksListFragment.searchBtnView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
