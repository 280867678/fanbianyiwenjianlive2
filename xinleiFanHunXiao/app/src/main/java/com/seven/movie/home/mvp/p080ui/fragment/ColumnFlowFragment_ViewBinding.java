package com.seven.movie.home.mvp.p080ui.fragment;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.home.C4540R;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.ColumnFlowFragment_ViewBinding */
/* loaded from: classes12.dex */
public class ColumnFlowFragment_ViewBinding implements Unbinder {
    private ColumnFlowFragment target;

    @UiThread
    public ColumnFlowFragment_ViewBinding(ColumnFlowFragment columnFlowFragment, View view) {
        this.target = columnFlowFragment;
        columnFlowFragment.ivPromotionEnter = (ImageView) Utils.findRequiredViewAsType(view, C4540R.C4545id.iv_promotion_enter, "field 'ivPromotionEnter'", ImageView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ColumnFlowFragment columnFlowFragment = this.target;
        if (columnFlowFragment != null) {
            this.target = null;
            columnFlowFragment.ivPromotionEnter = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
