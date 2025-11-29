package com.seven.movie.lvideo.mvp.p093ui.fragment;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.lvideo.C4721R;

/* renamed from: com.seven.movie.lvideo.mvp.ui.fragment.LVHotFragment_ViewBinding */
/* loaded from: classes14.dex */
public class LVHotFragment_ViewBinding implements Unbinder {
    private LVHotFragment target;

    @UiThread
    public LVHotFragment_ViewBinding(LVHotFragment lVHotFragment, View view) {
        this.target = lVHotFragment;
        lVHotFragment.viewBottom = Utils.findRequiredView(view, C4721R.C4726id.view_bottom, "field 'viewBottom'");
        lVHotFragment.viewHotPadding = Utils.findRequiredView(view, C4721R.C4726id.v_hot_padding, "field 'viewHotPadding'");
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        LVHotFragment lVHotFragment = this.target;
        if (lVHotFragment != null) {
            this.target = null;
            lVHotFragment.viewBottom = null;
            lVHotFragment.viewHotPadding = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
