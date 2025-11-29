package com.seven.movie.user.mvp.p113ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.user.C5749R;

/* renamed from: com.seven.movie.user.mvp.ui.fragment.HistoryFragment_ViewBinding */
/* loaded from: classes6.dex */
public class HistoryFragment_ViewBinding implements Unbinder {
    private HistoryFragment target;

    @UiThread
    public HistoryFragment_ViewBinding(HistoryFragment historyFragment, View view) {
        this.target = historyFragment;
        historyFragment.helvEditView = (HEditListView) Utils.findRequiredViewAsType(view, C5749R.C5754id.helv_edit_view, "field 'helvEditView'", HEditListView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        HistoryFragment historyFragment = this.target;
        if (historyFragment != null) {
            this.target = null;
            historyFragment.helvEditView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
