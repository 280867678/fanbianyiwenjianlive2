package com.seven.movie.home.mvp.p080ui.fragment;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.home.C4540R;

/* renamed from: com.seven.movie.home.mvp.ui.fragment.ColumnFragment_ViewBinding */
/* loaded from: classes12.dex */
public class ColumnFragment_ViewBinding implements Unbinder {
    private ColumnFragment target;

    @UiThread
    public ColumnFragment_ViewBinding(ColumnFragment columnFragment, View view) {
        this.target = columnFragment;
        columnFragment.ivPromotionEnter = (ImageView) Utils.findRequiredViewAsType(view, C4540R.C4545id.iv_promotion_enter, "field 'ivPromotionEnter'", ImageView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ColumnFragment columnFragment = this.target;
        if (columnFragment != null) {
            this.target = null;
            columnFragment.ivPromotionEnter = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
